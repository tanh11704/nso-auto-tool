package com.android.dx.dex.cf;

import com.android.dx.rop.code.RopMethod;
import com.android.dx.rop.code.TranslationAdvice;
import com.android.dx.ssa.Optimizer;
import defpackage.P5;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.EnumSet;
import java.util.HashSet;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class OptimizerOptions {
    private HashSet<String> dontOptimizeList;
    private HashSet<String> optimizeList;
    private boolean optimizeListsLoaded;

    private static HashSet<String> loadStringsFromFile(String str) {
        HashSet<String> hashSet = new HashSet<>();
        try {
            FileReader fileReader = new FileReader(str);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    fileReader.close();
                    return hashSet;
                }
                hashSet.add(line);
            }
        } catch (IOException e) {
            throw new RuntimeException(P5.l("Error with optimize list: ", str), e);
        }
    }

    public void compareOptimizerStep(RopMethod ropMethod, int i, boolean z, CfOptions cfOptions, TranslationAdvice translationAdvice, RopMethod ropMethod2) {
        EnumSet enumSetAllOf = EnumSet.allOf(Optimizer.OptionalStep.class);
        enumSetAllOf.remove(Optimizer.OptionalStep.CONST_COLLECTOR);
        RopMethod ropMethodOptimize = Optimizer.optimize(ropMethod, i, z, cfOptions.localInfo, translationAdvice, enumSetAllOf);
        int effectiveInstructionCount = ropMethod2.getBlocks().getEffectiveInstructionCount();
        int effectiveInstructionCount2 = ropMethodOptimize.getBlocks().getEffectiveInstructionCount();
        PrintStream printStream = System.err;
        Integer numValueOf = Integer.valueOf(ropMethod2.getBlocks().getRegCount());
        Integer numValueOf2 = Integer.valueOf(ropMethodOptimize.getBlocks().getRegCount());
        double regCount = (ropMethodOptimize.getBlocks().getRegCount() - ropMethod2.getBlocks().getRegCount()) / ropMethodOptimize.getBlocks().getRegCount();
        Double.isNaN(regCount);
        Double dValueOf = Double.valueOf(regCount * 100.0d);
        Integer numValueOf3 = Integer.valueOf(effectiveInstructionCount);
        Integer numValueOf4 = Integer.valueOf(effectiveInstructionCount2);
        double d = (effectiveInstructionCount2 - effectiveInstructionCount) / effectiveInstructionCount2;
        Double.isNaN(d);
        printStream.printf("optimize step regs:(%d/%d/%.2f%%) insns:(%d/%d/%.2f%%)\n", numValueOf, numValueOf2, dValueOf, numValueOf3, numValueOf4, Double.valueOf(d * 100.0d));
    }

    public void loadOptimizeLists(String str, String str2) {
        if (this.optimizeListsLoaded) {
            return;
        }
        if (str != null && str2 != null) {
            throw new RuntimeException("optimize and don't optimize lists  are mutually exclusive.");
        }
        if (str != null) {
            this.optimizeList = loadStringsFromFile(str);
        }
        if (str2 != null) {
            this.dontOptimizeList = loadStringsFromFile(str2);
        }
        this.optimizeListsLoaded = true;
    }

    public boolean shouldOptimize(String str) {
        HashSet<String> hashSet = this.optimizeList;
        if (hashSet != null) {
            return hashSet.contains(str);
        }
        HashSet<String> hashSet2 = this.dontOptimizeList;
        if (hashSet2 != null) {
            return !hashSet2.contains(str);
        }
        return true;
    }
}
