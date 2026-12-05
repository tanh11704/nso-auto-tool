package com.android.dx.cf.code;

import com.android.dx.cf.iface.MethodList;
import com.android.dx.dex.DexOptions;
import com.android.dx.rop.code.BasicBlock;
import com.android.dx.rop.code.BasicBlockList;
import com.android.dx.rop.code.Insn;
import com.android.dx.rop.code.InsnList;
import com.android.dx.rop.code.PlainCstInsn;
import com.android.dx.rop.code.PlainInsn;
import com.android.dx.rop.code.RegisterSpec;
import com.android.dx.rop.code.RegisterSpecList;
import com.android.dx.rop.code.Rop;
import com.android.dx.rop.code.RopMethod;
import com.android.dx.rop.code.Rops;
import com.android.dx.rop.code.SourcePosition;
import com.android.dx.rop.code.ThrowingCstInsn;
import com.android.dx.rop.code.ThrowingInsn;
import com.android.dx.rop.code.TranslationAdvice;
import com.android.dx.rop.cst.CstInteger;
import com.android.dx.rop.cst.CstType;
import com.android.dx.rop.type.StdTypeList;
import com.android.dx.rop.type.Type;
import com.android.dx.rop.type.TypeList;
import com.android.dx.util.Bits;
import com.android.dx.util.Hex;
import com.android.dx.util.IntList;
import defpackage.V0;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ropper {
    private static final int PARAM_ASSIGNMENT = -1;
    private static final int RETURN = -2;
    private static final int SPECIAL_LABEL_COUNT = 7;
    private static final int SYNCH_CATCH_1 = -6;
    private static final int SYNCH_CATCH_2 = -7;
    private static final int SYNCH_RETURN = -3;
    private static final int SYNCH_SETUP_1 = -4;
    private static final int SYNCH_SETUP_2 = -5;
    private final ByteBlockList blocks;
    private final CatchInfo[] catchInfos;
    private final ExceptionSetupLabelAllocator exceptionSetupLabelAllocator;
    private boolean hasSubroutines;
    private final RopperMachine machine;
    private final int maxLabel;
    private final int maxLocals;
    private final ConcreteMethod method;
    private final ArrayList<BasicBlock> result;
    private final ArrayList<IntList> resultSubroutines;
    private final Simulator sim;
    private final Frame[] startFrames;
    private final Subroutine[] subroutines;
    private boolean synchNeedsExceptionHandler;

    public class CatchInfo {
        private final Map<Type, ExceptionHandlerSetup> setups;

        private CatchInfo() {
            this.setups = new HashMap();
        }

        public ExceptionHandlerSetup getSetup(Type type) {
            ExceptionHandlerSetup exceptionHandlerSetup = this.setups.get(type);
            if (exceptionHandlerSetup != null) {
                return exceptionHandlerSetup;
            }
            ExceptionHandlerSetup exceptionHandlerSetup2 = new ExceptionHandlerSetup(type, Ropper.this.exceptionSetupLabelAllocator.getNextLabel());
            this.setups.put(type, exceptionHandlerSetup2);
            return exceptionHandlerSetup2;
        }

        public Collection<ExceptionHandlerSetup> getSetups() {
            return this.setups.values();
        }
    }

    public static class ExceptionHandlerSetup {
        private Type caughtType;
        private int label;

        public ExceptionHandlerSetup(Type type, int i) {
            this.caughtType = type;
            this.label = i;
        }

        public Type getCaughtType() {
            return this.caughtType;
        }

        public int getLabel() {
            return this.label;
        }
    }

    public class ExceptionSetupLabelAllocator extends LabelAllocator {
        int maxSetupLabel;

        public ExceptionSetupLabelAllocator() {
            super(Ropper.this.maxLabel);
            this.maxSetupLabel = Ropper.this.method.getCatches().size() + Ropper.this.maxLabel;
        }

        @Override // com.android.dx.cf.code.Ropper.LabelAllocator
        public int getNextLabel() {
            int i = this.nextAvailableLabel;
            if (i >= this.maxSetupLabel) {
                throw new IndexOutOfBoundsException();
            }
            this.nextAvailableLabel = i + 1;
            return i;
        }
    }

    public static class LabelAllocator {
        int nextAvailableLabel;

        public LabelAllocator(int i) {
            this.nextAvailableLabel = i;
        }

        public int getNextLabel() {
            int i = this.nextAvailableLabel;
            this.nextAvailableLabel = i + 1;
            return i;
        }
    }

    public class SubroutineInliner {
        private final LabelAllocator labelAllocator;
        private final ArrayList<IntList> labelToSubroutines;
        private final HashMap<Integer, Integer> origLabelToCopiedLabel = new HashMap<>();
        private int subroutineStart;
        private int subroutineSuccessor;
        private final BitSet workList;

        public SubroutineInliner(LabelAllocator labelAllocator, ArrayList<IntList> arrayList) {
            this.workList = new BitSet(Ropper.this.maxLabel);
            this.labelAllocator = labelAllocator;
            this.labelToSubroutines = arrayList;
        }

        private void copyBlock(int i, int i2) {
            IntList intListMakeImmutable;
            BasicBlock basicBlockLabelToBlock = Ropper.this.labelToBlock(i);
            IntList successors = basicBlockLabelToBlock.getSuccessors();
            int i3 = -1;
            if (Ropper.this.isSubroutineCaller(basicBlockLabelToBlock)) {
                intListMakeImmutable = IntList.makeImmutable(mapOrAllocateLabel(successors.get(0)), successors.get(1));
            } else {
                Subroutine subroutineSubroutineFromRetBlock = Ropper.this.subroutineFromRetBlock(i);
                if (subroutineSubroutineFromRetBlock == null) {
                    int primarySuccessor = basicBlockLabelToBlock.getPrimarySuccessor();
                    int size = successors.size();
                    IntList intList = new IntList(size);
                    for (int i4 = 0; i4 < size; i4++) {
                        int i5 = successors.get(i4);
                        int iMapOrAllocateLabel = mapOrAllocateLabel(i5);
                        intList.add(iMapOrAllocateLabel);
                        if (primarySuccessor == i5) {
                            i3 = iMapOrAllocateLabel;
                        }
                    }
                    intList.setImmutable();
                    intListMakeImmutable = intList;
                } else {
                    if (subroutineSubroutineFromRetBlock.startBlock != this.subroutineStart) {
                        StringBuilder sb = new StringBuilder("ret instruction returns to label ");
                        sb.append(Hex.u2(subroutineSubroutineFromRetBlock.startBlock));
                        sb.append(" expected: ");
                        throw new RuntimeException(V0.o(this.subroutineStart, sb));
                    }
                    intListMakeImmutable = IntList.makeImmutable(this.subroutineSuccessor);
                    i3 = this.subroutineSuccessor;
                }
            }
            Ropper ropper = Ropper.this;
            ropper.addBlock(new BasicBlock(i2, ropper.filterMoveReturnAddressInsns(basicBlockLabelToBlock.getInsns()), intListMakeImmutable, i3), this.labelToSubroutines.get(i2));
        }

        private boolean involvedInSubroutine(int i, int i2) {
            IntList intList = this.labelToSubroutines.get(i);
            return intList != null && intList.size() > 0 && intList.top() == i2;
        }

        private int mapOrAllocateLabel(int i) {
            Integer num = this.origLabelToCopiedLabel.get(Integer.valueOf(i));
            if (num != null) {
                return num.intValue();
            }
            if (!involvedInSubroutine(i, this.subroutineStart)) {
                return i;
            }
            int nextLabel = this.labelAllocator.getNextLabel();
            this.workList.set(i);
            this.origLabelToCopiedLabel.put(Integer.valueOf(i), Integer.valueOf(nextLabel));
            while (this.labelToSubroutines.size() <= nextLabel) {
                this.labelToSubroutines.add(null);
            }
            ArrayList<IntList> arrayList = this.labelToSubroutines;
            arrayList.set(nextLabel, arrayList.get(i));
            return nextLabel;
        }

        public void inlineSubroutineCalledFrom(BasicBlock basicBlock) {
            this.subroutineSuccessor = basicBlock.getSuccessors().get(0);
            int i = basicBlock.getSuccessors().get(1);
            this.subroutineStart = i;
            int iMapOrAllocateLabel = mapOrAllocateLabel(i);
            int iNextSetBit = this.workList.nextSetBit(0);
            while (iNextSetBit >= 0) {
                this.workList.clear(iNextSetBit);
                int iIntValue = this.origLabelToCopiedLabel.get(Integer.valueOf(iNextSetBit)).intValue();
                copyBlock(iNextSetBit, iIntValue);
                Ropper ropper = Ropper.this;
                if (ropper.isSubroutineCaller(ropper.labelToBlock(iNextSetBit))) {
                    Ropper.this.new SubroutineInliner(this.labelAllocator, this.labelToSubroutines).inlineSubroutineCalledFrom(Ropper.this.labelToBlock(iIntValue));
                }
                iNextSetBit = this.workList.nextSetBit(0);
            }
            Ropper.this.addOrReplaceBlockNoDelete(new BasicBlock(basicBlock.getLabel(), basicBlock.getInsns(), IntList.makeImmutable(iMapOrAllocateLabel), iMapOrAllocateLabel), this.labelToSubroutines.get(basicBlock.getLabel()));
        }
    }

    private Ropper(ConcreteMethod concreteMethod, TranslationAdvice translationAdvice, MethodList methodList, DexOptions dexOptions) {
        if (concreteMethod == null) {
            throw new NullPointerException("method == null");
        }
        if (translationAdvice == null) {
            throw new NullPointerException("advice == null");
        }
        this.method = concreteMethod;
        ByteBlockList byteBlockListIdentifyBlocks = BasicBlocker.identifyBlocks(concreteMethod);
        this.blocks = byteBlockListIdentifyBlocks;
        int maxLabel = byteBlockListIdentifyBlocks.getMaxLabel();
        this.maxLabel = maxLabel;
        int maxLocals = concreteMethod.getMaxLocals();
        this.maxLocals = maxLocals;
        RopperMachine ropperMachine = new RopperMachine(this, concreteMethod, translationAdvice, methodList);
        this.machine = ropperMachine;
        this.sim = new Simulator(ropperMachine, concreteMethod, dexOptions);
        Frame[] frameArr = new Frame[maxLabel];
        this.startFrames = frameArr;
        this.subroutines = new Subroutine[maxLabel];
        this.result = new ArrayList<>((byteBlockListIdentifyBlocks.size() * 2) + 10);
        this.resultSubroutines = new ArrayList<>((byteBlockListIdentifyBlocks.size() * 2) + 10);
        this.catchInfos = new CatchInfo[maxLabel];
        this.synchNeedsExceptionHandler = false;
        frameArr[0] = new Frame(maxLocals, concreteMethod.getMaxStack());
        this.exceptionSetupLabelAllocator = new ExceptionSetupLabelAllocator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addBlock(BasicBlock basicBlock, IntList intList) {
        if (basicBlock == null) {
            throw new NullPointerException("block == null");
        }
        this.result.add(basicBlock);
        intList.throwIfMutable();
        this.resultSubroutines.add(intList);
    }

    private void addExceptionSetupBlocks() {
        int length = this.catchInfos.length;
        for (int i = 0; i < length; i++) {
            CatchInfo catchInfo = this.catchInfos[i];
            if (catchInfo != null) {
                for (ExceptionHandlerSetup exceptionHandlerSetup : catchInfo.getSetups()) {
                    SourcePosition position = labelToBlock(i).getFirstInsn().getPosition();
                    InsnList insnList = new InsnList(2);
                    Rop ropOpMoveException = Rops.opMoveException(exceptionHandlerSetup.getCaughtType());
                    RegisterSpec registerSpecMake = RegisterSpec.make(this.maxLocals, exceptionHandlerSetup.getCaughtType());
                    RegisterSpecList registerSpecList = RegisterSpecList.EMPTY;
                    insnList.set(0, new PlainInsn(ropOpMoveException, position, registerSpecMake, registerSpecList));
                    insnList.set(1, new PlainInsn(Rops.GOTO, position, (RegisterSpec) null, registerSpecList));
                    insnList.setImmutable();
                    addBlock(new BasicBlock(exceptionHandlerSetup.getLabel(), insnList, IntList.makeImmutable(i), i), this.startFrames[i].getSubroutines());
                }
            }
        }
    }

    private boolean addOrReplaceBlock(BasicBlock basicBlock, IntList intList) {
        boolean z;
        if (basicBlock == null) {
            throw new NullPointerException("block == null");
        }
        int iLabelToResultIndex = labelToResultIndex(basicBlock.getLabel());
        if (iLabelToResultIndex < 0) {
            z = false;
        } else {
            removeBlockAndSpecialSuccessors(iLabelToResultIndex);
            z = true;
        }
        this.result.add(basicBlock);
        intList.throwIfMutable();
        this.resultSubroutines.add(intList);
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean addOrReplaceBlockNoDelete(BasicBlock basicBlock, IntList intList) {
        boolean z;
        if (basicBlock == null) {
            throw new NullPointerException("block == null");
        }
        int iLabelToResultIndex = labelToResultIndex(basicBlock.getLabel());
        if (iLabelToResultIndex < 0) {
            z = false;
        } else {
            this.result.remove(iLabelToResultIndex);
            this.resultSubroutines.remove(iLabelToResultIndex);
            z = true;
        }
        this.result.add(basicBlock);
        intList.throwIfMutable();
        this.resultSubroutines.add(intList);
        return z;
    }

    private void addReturnBlock() {
        Rop returnOp = this.machine.getReturnOp();
        if (returnOp == null) {
            return;
        }
        SourcePosition returnPosition = this.machine.getReturnPosition();
        int specialLabel = getSpecialLabel(-2);
        if (isSynchronized()) {
            InsnList insnList = new InsnList(1);
            insnList.set(0, new ThrowingInsn(Rops.MONITOR_EXIT, returnPosition, RegisterSpecList.make(getSynchReg()), StdTypeList.EMPTY));
            insnList.setImmutable();
            int specialLabel2 = getSpecialLabel(-3);
            addBlock(new BasicBlock(specialLabel, insnList, IntList.makeImmutable(specialLabel2), specialLabel2), IntList.EMPTY);
            specialLabel = specialLabel2;
        }
        InsnList insnList2 = new InsnList(1);
        TypeList sources = returnOp.getSources();
        insnList2.set(0, new PlainInsn(returnOp, returnPosition, (RegisterSpec) null, sources.size() == 0 ? RegisterSpecList.EMPTY : RegisterSpecList.make(RegisterSpec.make(0, sources.getType(0)))));
        insnList2.setImmutable();
        IntList intList = IntList.EMPTY;
        addBlock(new BasicBlock(specialLabel, insnList2, intList, -1), intList);
    }

    private void addSetupBlocks() {
        InsnList insnList;
        LocalVariableList localVariables = this.method.getLocalVariables();
        int i = 0;
        SourcePosition sourcePositionMakeSourcePosistion = this.method.makeSourcePosistion(0);
        StdTypeList parameterTypes = this.method.getEffectiveDescriptor().getParameterTypes();
        int size = parameterTypes.size();
        InsnList insnList2 = new InsnList(size + 1);
        int i2 = 0;
        int category = 0;
        while (i2 < size) {
            Type type = parameterTypes.get(i2);
            LocalVariableList.Item itemPcAndIndexToLocal = localVariables.pcAndIndexToLocal(i, category);
            insnList2.set(i2, new PlainCstInsn(Rops.opMoveParam(type), sourcePositionMakeSourcePosistion, itemPcAndIndexToLocal == null ? RegisterSpec.make(category, type) : RegisterSpec.makeLocalOptional(category, type, itemPcAndIndexToLocal.getLocalItem()), RegisterSpecList.EMPTY, CstInteger.make(category)));
            category += type.getCategory();
            i2++;
            i = 0;
        }
        Rop rop = Rops.GOTO;
        RegisterSpecList registerSpecList = RegisterSpecList.EMPTY;
        insnList2.set(size, new PlainInsn(rop, sourcePositionMakeSourcePosistion, (RegisterSpec) null, registerSpecList));
        insnList2.setImmutable();
        boolean zIsSynchronized = isSynchronized();
        int specialLabel = zIsSynchronized ? getSpecialLabel(-4) : 0;
        BasicBlock basicBlock = new BasicBlock(getSpecialLabel(-1), insnList2, IntList.makeImmutable(specialLabel), specialLabel);
        IntList intList = IntList.EMPTY;
        addBlock(basicBlock, intList);
        if (zIsSynchronized) {
            RegisterSpec synchReg = getSynchReg();
            if (isStatic()) {
                ThrowingCstInsn throwingCstInsn = new ThrowingCstInsn(Rops.CONST_OBJECT, sourcePositionMakeSourcePosistion, registerSpecList, StdTypeList.EMPTY, this.method.getDefiningClass());
                insnList = new InsnList(1);
                insnList.set(0, throwingCstInsn);
            } else {
                InsnList insnList3 = new InsnList(2);
                insnList3.set(0, new PlainCstInsn(Rops.MOVE_PARAM_OBJECT, sourcePositionMakeSourcePosistion, synchReg, registerSpecList, CstInteger.VALUE_0));
                insnList3.set(1, new PlainInsn(rop, sourcePositionMakeSourcePosistion, (RegisterSpec) null, registerSpecList));
                insnList = insnList3;
            }
            int specialLabel2 = getSpecialLabel(-5);
            insnList.setImmutable();
            addBlock(new BasicBlock(specialLabel, insnList, IntList.makeImmutable(specialLabel2), specialLabel2), intList);
            InsnList insnList4 = new InsnList(isStatic() ? 2 : 1);
            if (isStatic()) {
                insnList4.set(0, new PlainInsn(Rops.opMoveResultPseudo(synchReg), sourcePositionMakeSourcePosistion, synchReg, registerSpecList));
            }
            insnList4.set(isStatic() ? 1 : 0, new ThrowingInsn(Rops.MONITOR_ENTER, sourcePositionMakeSourcePosistion, RegisterSpecList.make(synchReg), StdTypeList.EMPTY));
            insnList4.setImmutable();
            addBlock(new BasicBlock(specialLabel2, insnList4, IntList.makeImmutable(0), 0), intList);
        }
    }

    private void addSynchExceptionHandlerBlock() {
        if (this.synchNeedsExceptionHandler) {
            SourcePosition sourcePositionMakeSourcePosistion = this.method.makeSourcePosistion(0);
            Type type = Type.THROWABLE;
            RegisterSpec registerSpecMake = RegisterSpec.make(0, type);
            InsnList insnList = new InsnList(2);
            insnList.set(0, new PlainInsn(Rops.opMoveException(type), sourcePositionMakeSourcePosistion, registerSpecMake, RegisterSpecList.EMPTY));
            Rop rop = Rops.MONITOR_EXIT;
            RegisterSpecList registerSpecListMake = RegisterSpecList.make(getSynchReg());
            StdTypeList stdTypeList = StdTypeList.EMPTY;
            insnList.set(1, new ThrowingInsn(rop, sourcePositionMakeSourcePosistion, registerSpecListMake, stdTypeList));
            insnList.setImmutable();
            int specialLabel = getSpecialLabel(-7);
            BasicBlock basicBlock = new BasicBlock(getSpecialLabel(-6), insnList, IntList.makeImmutable(specialLabel), specialLabel);
            IntList intList = IntList.EMPTY;
            addBlock(basicBlock, intList);
            InsnList insnList2 = new InsnList(1);
            insnList2.set(0, new ThrowingInsn(Rops.THROW, sourcePositionMakeSourcePosistion, RegisterSpecList.make(registerSpecMake), stdTypeList));
            insnList2.setImmutable();
            addBlock(new BasicBlock(specialLabel, insnList2, intList, -1), intList);
        }
    }

    public static RopMethod convert(ConcreteMethod concreteMethod, TranslationAdvice translationAdvice, MethodList methodList, DexOptions dexOptions) {
        try {
            Ropper ropper = new Ropper(concreteMethod, translationAdvice, methodList, dexOptions);
            ropper.doit();
            return ropper.getRopMethod();
        } catch (SimException e) {
            e.addContext("...while working on method " + concreteMethod.getNat().toHuman());
            throw e;
        }
    }

    private void deleteUnreachableBlocks() {
        final IntList intList = new IntList(this.result.size());
        this.resultSubroutines.clear();
        forEachNonSubBlockDepthFirst(getSpecialLabel(-1), new BasicBlock.Visitor() { // from class: com.android.dx.cf.code.Ropper.2
            @Override // com.android.dx.rop.code.BasicBlock.Visitor
            public void visitBlock(BasicBlock basicBlock) {
                intList.add(basicBlock.getLabel());
            }
        });
        intList.sort();
        for (int size = this.result.size() - 1; size >= 0; size--) {
            if (intList.indexOf(this.result.get(size).getLabel()) < 0) {
                this.result.remove(size);
            }
        }
    }

    private void doit() {
        int[] iArrMakeBitSet = Bits.makeBitSet(this.maxLabel);
        Bits.set(iArrMakeBitSet, 0);
        addSetupBlocks();
        setFirstFrame();
        while (true) {
            int iFindFirst = Bits.findFirst(iArrMakeBitSet, 0);
            if (iFindFirst < 0) {
                break;
            }
            Bits.clear(iArrMakeBitSet, iFindFirst);
            try {
                processBlock(this.blocks.labelToBlock(iFindFirst), this.startFrames[iFindFirst], iArrMakeBitSet);
            } catch (SimException e) {
                e.addContext("...while working on block " + Hex.u2(iFindFirst));
                throw e;
            }
        }
        addReturnBlock();
        addSynchExceptionHandlerBlock();
        addExceptionSetupBlocks();
        if (this.hasSubroutines) {
            inlineSubroutines();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InsnList filterMoveReturnAddressInsns(InsnList insnList) {
        int size = insnList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            if (insnList.get(i2).getOpcode() != Rops.MOVE_RETURN_ADDRESS) {
                i++;
            }
        }
        if (i == size) {
            return insnList;
        }
        InsnList insnList2 = new InsnList(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Insn insn = insnList.get(i4);
            if (insn.getOpcode() != Rops.MOVE_RETURN_ADDRESS) {
                insnList2.set(i3, insn);
                i3++;
            }
        }
        insnList2.setImmutable();
        return insnList2;
    }

    private void forEachNonSubBlockDepthFirst(int i, BasicBlock.Visitor visitor) {
        forEachNonSubBlockDepthFirst0(labelToBlock(i), visitor, new BitSet(this.maxLabel));
    }

    private void forEachNonSubBlockDepthFirst0(BasicBlock basicBlock, BasicBlock.Visitor visitor, BitSet bitSet) {
        int iLabelToResultIndex;
        visitor.visitBlock(basicBlock);
        bitSet.set(basicBlock.getLabel());
        IntList successors = basicBlock.getSuccessors();
        int size = successors.size();
        for (int i = 0; i < size; i++) {
            int i2 = successors.get(i);
            if (!bitSet.get(i2) && ((!isSubroutineCaller(basicBlock) || i <= 0) && (iLabelToResultIndex = labelToResultIndex(i2)) >= 0)) {
                forEachNonSubBlockDepthFirst0(this.result.get(iLabelToResultIndex), visitor, bitSet);
            }
        }
    }

    private int getAvailableLabel() {
        int minimumUnreservedLabel = getMinimumUnreservedLabel();
        Iterator<BasicBlock> it = this.result.iterator();
        while (it.hasNext()) {
            int label = it.next().getLabel();
            if (label >= minimumUnreservedLabel) {
                minimumUnreservedLabel = label + 1;
            }
        }
        return minimumUnreservedLabel;
    }

    private int getMinimumUnreservedLabel() {
        return this.method.getCatches().size() + this.maxLabel + 7;
    }

    private int getNormalRegCount() {
        return this.method.getMaxStack() + this.maxLocals;
    }

    private RopMethod getRopMethod() {
        int size = this.result.size();
        BasicBlockList basicBlockList = new BasicBlockList(size);
        for (int i = 0; i < size; i++) {
            basicBlockList.set(i, this.result.get(i));
        }
        basicBlockList.setImmutable();
        return new RopMethod(basicBlockList, getSpecialLabel(-1));
    }

    private int getSpecialLabel(int i) {
        return this.method.getCatches().size() + this.maxLabel + (i ^ (-1));
    }

    private RegisterSpec getSynchReg() {
        int normalRegCount = getNormalRegCount();
        if (normalRegCount < 1) {
            normalRegCount = 1;
        }
        return RegisterSpec.make(normalRegCount, Type.OBJECT);
    }

    private void inlineSubroutines() {
        final IntList intList = new IntList(4);
        forEachNonSubBlockDepthFirst(0, new BasicBlock.Visitor() { // from class: com.android.dx.cf.code.Ropper.1
            @Override // com.android.dx.rop.code.BasicBlock.Visitor
            public void visitBlock(BasicBlock basicBlock) {
                if (Ropper.this.isSubroutineCaller(basicBlock)) {
                    intList.add(basicBlock.getLabel());
                }
            }
        });
        int availableLabel = getAvailableLabel();
        ArrayList arrayList = new ArrayList(availableLabel);
        for (int i = 0; i < availableLabel; i++) {
            arrayList.add(null);
        }
        for (int i2 = 0; i2 < this.result.size(); i2++) {
            BasicBlock basicBlock = this.result.get(i2);
            if (basicBlock != null) {
                arrayList.set(basicBlock.getLabel(), this.resultSubroutines.get(i2));
            }
        }
        int size = intList.size();
        for (int i3 = 0; i3 < size; i3++) {
            new SubroutineInliner(new LabelAllocator(getAvailableLabel()), arrayList).inlineSubroutineCalledFrom(labelToBlock(intList.get(i3)));
        }
        deleteUnreachableBlocks();
    }

    private boolean isStatic() {
        return (this.method.getAccessFlags() & 8) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isSubroutineCaller(BasicBlock basicBlock) {
        IntList successors = basicBlock.getSuccessors();
        if (successors.size() < 2) {
            return false;
        }
        int i = successors.get(1);
        Subroutine[] subroutineArr = this.subroutines;
        return i < subroutineArr.length && subroutineArr[i] != null;
    }

    private boolean isSynchronized() {
        return (this.method.getAccessFlags() & 32) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BasicBlock labelToBlock(int i) {
        int iLabelToResultIndex = labelToResultIndex(i);
        if (iLabelToResultIndex >= 0) {
            return this.result.get(iLabelToResultIndex);
        }
        throw new IllegalArgumentException(V0.o(i, new StringBuilder("no such label ")));
    }

    private int labelToResultIndex(int i) {
        int size = this.result.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.result.get(i2).getLabel() == i) {
                return i2;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeAndWorkAsNecessary(int i, int i2, Subroutine subroutine, Frame frame, int[] iArr) {
        Frame[] frameArr = this.startFrames;
        Frame frame2 = frameArr[i];
        if (frame2 == null) {
            if (subroutine != null) {
                frameArr[i] = frame.makeNewSubroutineStartFrame(i, i2);
            } else {
                frameArr[i] = frame;
            }
            Bits.set(iArr, i);
            return;
        }
        Frame frameMergeWithSubroutineCaller = subroutine != null ? frame2.mergeWithSubroutineCaller(frame, subroutine.getStartBlock(), i2) : frame2.mergeWith(frame);
        if (frameMergeWithSubroutineCaller != frame2) {
            this.startFrames[i] = frameMergeWithSubroutineCaller;
            Bits.set(iArr, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0284  */
    /* JADX WARN: Code duplicated, block: B:101:0x0287  */
    /* JADX WARN: Code duplicated, block: B:99:0x0282 A[DONT_INVERT] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.android.dx.rop.code.Insn] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.android.dx.cf.code.Ropper$1, com.android.dx.rop.code.RegisterSpec] */
    private void processBlock(ByteBlock byteBlock, Frame frame, int[] iArr) {
        IntList intList;
        Subroutine subroutine;
        int size;
        IntList intListMutableCopy;
        int i;
        int i2;
        int i3;
        Insn insn;
        ?? r0;
        SourcePosition position;
        IntList intListMakeImmutable;
        ByteCatchList catches = byteBlock.getCatches();
        this.machine.startBlock(catches.toRopCatchList());
        Frame frameCopy = frame.copy();
        this.sim.simulate(byteBlock, frameCopy);
        frameCopy.setImmutable();
        int extraBlockCount = this.machine.getExtraBlockCount();
        ArrayList<Insn> insns = this.machine.getInsns();
        int size2 = insns.size();
        int size3 = catches.size();
        IntList successors = byteBlock.getSuccessors();
        Object obj = null;
        if (this.machine.hasJsr()) {
            int i4 = successors.get(1);
            Subroutine[] subroutineArr = this.subroutines;
            if (subroutineArr[i4] == null) {
                subroutineArr[i4] = new Subroutine(i4);
            }
            this.subroutines[i4].addCallerBlock(byteBlock.getLabel());
            intList = successors;
            subroutine = this.subroutines[i4];
            size = 1;
        } else if (this.machine.hasRet()) {
            int subroutineAddress = this.machine.getReturnAddress().getSubroutineAddress();
            Subroutine[] subroutineArr2 = this.subroutines;
            Subroutine subroutine2 = subroutineArr2[subroutineAddress];
            if (subroutine2 == null) {
                subroutineArr2[subroutineAddress] = new Subroutine(this, subroutineAddress, byteBlock.getLabel());
            } else {
                subroutine2.addRetBlock(byteBlock.getLabel());
            }
            IntList successors2 = this.subroutines[subroutineAddress].getSuccessors();
            this.subroutines[subroutineAddress].mergeToSuccessors(frameCopy, iArr);
            size = successors2.size();
            intList = successors2;
            subroutine = null;
        } else if (this.machine.wereCatchesUsed()) {
            intList = successors;
            subroutine = null;
            size = size3;
        } else {
            intList = successors;
            subroutine = null;
            size = 0;
        }
        int size4 = intList.size();
        int i5 = size;
        while (i5 < size4) {
            int i6 = intList.get(i5);
            try {
                int i7 = i5;
                int i8 = size4;
                IntList intList2 = intList;
                Object obj2 = obj;
                mergeAndWorkAsNecessary(i6, byteBlock.getLabel(), subroutine, frameCopy, iArr);
                i5 = i7 + 1;
                obj = obj2;
                intList = intList2;
                size4 = i8;
            } catch (SimException e) {
                e.addContext("...while merging to block " + Hex.u2(i6));
                throw e;
            }
        }
        int i9 = size4;
        IntList intList3 = intList;
        ?? r14 = obj;
        if (i9 == 0 && this.machine.returns()) {
            intListMutableCopy = IntList.makeImmutable(getSpecialLabel(-2));
            i = 1;
        } else {
            intListMutableCopy = intList3;
            i = i9;
        }
        if (i == 0) {
            i2 = -1;
        } else {
            int primarySuccessorIndex = this.machine.getPrimarySuccessorIndex();
            if (primarySuccessorIndex >= 0) {
                primarySuccessorIndex = intListMutableCopy.get(primarySuccessorIndex);
            }
            i2 = primarySuccessorIndex;
        }
        boolean z = isSynchronized() && this.machine.canThrow();
        if (z || size3 != 0) {
            IntList intList4 = new IntList(i);
            boolean z2 = false;
            int i10 = 0;
            while (i10 < size3) {
                ByteCatchList.Item item = catches.get(i10);
                CstType exceptionClass = item.getExceptionClass();
                int handlerPc = item.getHandlerPc();
                boolean z3 = z2 | (exceptionClass == CstType.OBJECT);
                try {
                    int i11 = i10;
                    IntList intList5 = intList4;
                    int i12 = i2;
                    mergeAndWorkAsNecessary(handlerPc, byteBlock.getLabel(), null, frameCopy.makeExceptionHandlerStartFrame(exceptionClass), iArr);
                    CatchInfo catchInfo = this.catchInfos[handlerPc];
                    if (catchInfo == null) {
                        catchInfo = new CatchInfo();
                        this.catchInfos[handlerPc] = catchInfo;
                    }
                    intList5.add(catchInfo.getSetup(exceptionClass.getClassType()).getLabel());
                    i10 = i11 + 1;
                    intList4 = intList5;
                    z2 = z3;
                    i2 = i12;
                } catch (SimException e2) {
                    e2.addContext("...while merging exception to block " + Hex.u2(handlerPc));
                    throw e2;
                }
            }
            IntList intList6 = intList4;
            int i13 = i2;
            if (z && !z2) {
                intList6.add(getSpecialLabel(-6));
                this.synchNeedsExceptionHandler = true;
                for (int i14 = (size2 - extraBlockCount) - 1; i14 < size2; i14++) {
                    Insn insn2 = insns.get(i14);
                    if (insn2.canThrow()) {
                        insns.set(i14, insn2.withAddedCatch(Type.OBJECT));
                    }
                }
            }
            i3 = i13;
            if (i3 >= 0) {
                intList6.add(i3);
            }
            intList6.setImmutable();
            intListMutableCopy = intList6;
        } else {
            i3 = i2;
        }
        int iIndexOf = intListMutableCopy.indexOf(i3);
        int i15 = i3;
        while (extraBlockCount > 0) {
            size2--;
            Insn insn3 = insns.get(size2);
            boolean z4 = insn3.getOpcode().getBranchingness() == 1;
            InsnList insnList = new InsnList(z4 ? 2 : 1);
            insnList.set(0, insn3);
            if (z4) {
                insnList.set(1, new PlainInsn(Rops.GOTO, insn3.getPosition(), (RegisterSpec) r14, RegisterSpecList.EMPTY));
                intListMakeImmutable = IntList.makeImmutable(i15);
            } else {
                intListMakeImmutable = intListMutableCopy;
            }
            insnList.setImmutable();
            int availableLabel = getAvailableLabel();
            addBlock(new BasicBlock(availableLabel, insnList, intListMakeImmutable, i15), frameCopy.getSubroutines());
            intListMutableCopy = intListMutableCopy.mutableCopy();
            intListMutableCopy.set(iIndexOf, availableLabel);
            intListMutableCopy.setImmutable();
            extraBlockCount--;
            i15 = availableLabel;
        }
        if (size2 == 0) {
            r0 = r14;
        } else {
            insn = insns.get(size2 - 1);
        }
        if (r0 != 0) {
            r0 = insn;
            if (r0.getOpcode().getBranchingness() == 1) {
                if (r0 == 0) {
                    position = SourcePosition.NO_INFO;
                } else {
                    position = r0.getPosition();
                }
                insns.add(new PlainInsn(Rops.GOTO, position, (RegisterSpec) r14, RegisterSpecList.EMPTY));
                size2++;
            }
        } else {
            if (r0 == 0) {
                position = SourcePosition.NO_INFO;
            } else {
                position = r0.getPosition();
            }
            insns.add(new PlainInsn(Rops.GOTO, position, (RegisterSpec) r14, RegisterSpecList.EMPTY));
            size2++;
        }
        InsnList insnList2 = new InsnList(size2);
        for (int i16 = 0; i16 < size2; i16++) {
            insnList2.set(i16, insns.get(i16));
        }
        insnList2.setImmutable();
        addOrReplaceBlock(new BasicBlock(byteBlock.getLabel(), insnList2, intListMutableCopy, i15), frameCopy.getSubroutines());
    }

    private void removeBlockAndSpecialSuccessors(int i) {
        int minimumUnreservedLabel = getMinimumUnreservedLabel();
        IntList successors = this.result.get(i).getSuccessors();
        int size = successors.size();
        this.result.remove(i);
        this.resultSubroutines.remove(i);
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = successors.get(i2);
            if (i3 >= minimumUnreservedLabel) {
                int iLabelToResultIndex = labelToResultIndex(i3);
                if (iLabelToResultIndex < 0) {
                    throw new RuntimeException(V0.o(i3, new StringBuilder("Invalid label ")));
                }
                removeBlockAndSpecialSuccessors(iLabelToResultIndex);
            }
        }
    }

    private void setFirstFrame() {
        this.startFrames[0].initializeWithParameters(this.method.getEffectiveDescriptor().getParameterTypes());
        this.startFrames[0].setImmutable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Subroutine subroutineFromRetBlock(int i) {
        for (int length = this.subroutines.length - 1; length >= 0; length--) {
            Subroutine subroutine = this.subroutines[length];
            if (subroutine != null && subroutine.retBlocks.get(i)) {
                return subroutine;
            }
        }
        return null;
    }

    public int getFirstTempStackReg() {
        int normalRegCount = getNormalRegCount();
        return isSynchronized() ? normalRegCount + 1 : normalRegCount;
    }

    public class Subroutine {
        private BitSet callerBlocks;
        private BitSet retBlocks;
        private int startBlock;

        public Subroutine(int i) {
            this.startBlock = i;
            this.retBlocks = new BitSet(Ropper.this.maxLabel);
            this.callerBlocks = new BitSet(Ropper.this.maxLabel);
            Ropper.this.hasSubroutines = true;
        }

        public void addCallerBlock(int i) {
            this.callerBlocks.set(i);
        }

        public void addRetBlock(int i) {
            this.retBlocks.set(i);
        }

        public int getStartBlock() {
            return this.startBlock;
        }

        public IntList getSuccessors() {
            IntList intList = new IntList(this.callerBlocks.size());
            int iNextSetBit = this.callerBlocks.nextSetBit(0);
            while (iNextSetBit >= 0) {
                intList.add(Ropper.this.labelToBlock(iNextSetBit).getSuccessors().get(0));
                iNextSetBit = this.callerBlocks.nextSetBit(iNextSetBit + 1);
            }
            intList.setImmutable();
            return intList;
        }

        public void mergeToSuccessors(Frame frame, int[] iArr) {
            int iNextSetBit = this.callerBlocks.nextSetBit(0);
            while (iNextSetBit >= 0) {
                int i = Ropper.this.labelToBlock(iNextSetBit).getSuccessors().get(0);
                Frame frameSubFrameForLabel = frame.subFrameForLabel(this.startBlock, iNextSetBit);
                if (frameSubFrameForLabel != null) {
                    Ropper.this.mergeAndWorkAsNecessary(i, -1, null, frameSubFrameForLabel, iArr);
                } else {
                    Bits.set(iArr, iNextSetBit);
                }
                iNextSetBit = this.callerBlocks.nextSetBit(iNextSetBit + 1);
            }
        }

        public Subroutine(Ropper ropper, int i, int i2) {
            this(i);
            addRetBlock(i2);
        }
    }
}
