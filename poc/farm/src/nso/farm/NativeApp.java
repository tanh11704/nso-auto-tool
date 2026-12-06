package nso.farm;

import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;
import java.util.List;
import javax.microedition.lcdui.*;
import org.microemu.MIDletBridge;
import nso.poc.common.Json;

/** HTML projection of the pinned PC client's actual UI, used only on the MIDP event queue.
 * Commands retain their original receiver and payload; clients never supply reflection names or opcodes. */
public final class NativeApp {
    private final LegacyAccess r;
    private final Map<Field,Object> managedSettings=new LinkedHashMap<>();
    private List<Object> managedParty;
    private boolean upgradePending;
    private String currentEntry="game";
    public NativeApp(LegacyAccess access) { r=access; }
    @FunctionalInterface private interface Action { void run() throws Exception; }
    @FunctionalInterface private interface Edit { void set(Object value) throws Exception; }
    private record Input(Map<String,Object> schema,Edit edit) {}
    private static final class View {
        final Map<String,Object> data=new LinkedHashMap<>();
        final Map<String,Action> actions=new LinkedHashMap<>();
        final Map<String,Input> inputs=new LinkedHashMap<>();
        final List<Object> identities=new ArrayList<>();
    }
    public static List<Map<String,String>> entries() {
        return List.of(entry("menu","Menu auto"),entry("automation","Tự động: hỗ trợ / nhặt / đánh quái"),entry("settings","Cài đặt app"),
            entry("upgrade","Đập đồ / nâng cấp"),entry("reputation","Danh vọng"),
            entry("pk-negative","PK âm"),entry("pk","PK người"),entry("pk-list","Danh sách PK"),
            entry("no-pk-list","Danh sách không PK"),entry("yen","Kích yên"),entry("skills","Cài skill"),
            entry("party","Auto nhóm"),entry("buff","Auto buff"),entry("cave","Hang động"),
            entry("auto-level","Auto 10 / 20"),entry("loot","Lọc đồ"),entry("messages","Chặn tin nhắn"),
            entry("schedule","Hẹn giờ ON/OFF"),entry("connection","Giữ kết nối"),
            entry("block-list","Chặn lời mời"),entry("priority-list","Danh sách ưu tiên"),
            entry("game","Màn hình game"));
    }
    private static Map<String,String> entry(String id,String label) { return Map.of("id",id,"label",label); }
    private Object get(String owner,String name,String type,Object obj)throws Exception { return r.get(owner,name,r.type(type),obj); }
    private void invoke(String owner,String name,Object receiver,Class<?> result,Class<?>[] types,Object... args)throws Exception {
        r.invoke(owner,name,result,receiver,types,args);
    }
    private void call(String owner,String name)throws Exception { invoke(owner,name,null,void.class,new Class<?>[0]); }
    public Map<String,Object> open(String entry)throws Exception {
        // Validate before changing the current screen.
        if(entries().stream().noneMatch(e->e.get("id").equals(entry)))throw new IllegalArgumentException("UNKNOWN_APP_ENTRY");
        requireUpgradeSettled();
        closeOverlay();
        Object scene=get("a","a","cq",null);
        if(r.type("bP").isInstance(scene))invoke("bP","ey",scene,void.class,new Class<?>[0]);
        Display.getDisplay(MIDletBridge.getCurrentMIDlet()).setCurrent((Displayable)get("cj","a","cj",null));
        switch(entry) {
            case "menu" -> call("n","R");
            case "settings" -> call("n","S");
            case "upgrade" -> {
                Object screen=r.invoke("bP","a",r.type("bP"),null,new Class<?>[0]);
                invoke("bP","aw",screen,void.class,new Class<?>[]{int.class},10);
                r.put("bP","dp",boolean.class,null,false);
            }
            case "reputation" -> {
                Object screen=r.invoke("bP","a",r.type("bP"),null,new Class<?>[0]);
                invoke("bP","dR",screen,void.class,new Class<?>[0]);
                r.put("bP","N",byte.class,null,(byte)1);
            }
            case "automation" -> {
                Object screen=r.invoke("bP","a",r.type("bP"),null,new Class<?>[0]);
                invoke("bP","aw",screen,void.class,new Class<?>[]{int.class},40);
            }
            case "auto-level" -> call("n","V");
            case "loot" -> call("n","U");
            case "messages" -> call("n","T");
            case "pk-negative" -> form("ac");
            case "pk" -> form("W");
            case "yen" -> form("I");
            case "cave" -> form("N");
            case "connection" -> form("X");
            case "skills","schedule" -> {
                String type=entry.equals("skills")?"V":"E";
                Displayable f=(Displayable)r.invoke(type,"a",r.type(type),null,new Class<?>[0]);
                Display.getDisplay(MIDletBridge.getCurrentMIDlet()).setCurrent(f);
            }
            case "party" -> call("D","bj");
            case "buff" -> call("C","bj");
            case "pk-list" -> list("M","bu");
            case "no-pk-list" -> list("L","bt");
            case "block-list" -> list("J","bq");
            case "priority-list" -> list("K","bs");
            default -> { }
        }
        currentEntry=entry;
        return snapshot();
    }
    private void form(String name)throws Exception {
        Display.getDisplay(MIDletBridge.getCurrentMIDlet()).setCurrent((Displayable)r.type(name).getConstructor().newInstance());
    }
    private void list(String name,String method)throws Exception {
        Object instance=r.invoke(name,"a",r.type(name),null,new Class<?>[0]);
        invoke(name,method,instance,void.class,new Class<?>[0]);
    }
    public void closeOverlay()throws Exception {
        r.put("a","a",r.type("ca"),null,null);
        Object menu=get("a","a","ci",null);
        if(menu!=null)r.put("ci","a",boolean.class,menu,false);
    }
    public Map<String,Object> snapshot()throws Exception {
        View view=describe();view.data.put("revision",revision(view));return view.data;
    }
    public Map<String,Object> operate(Map<String,Object> request)throws Exception {
        String op=Data.str(request,"op");
        if(op.equals("open"))return open(Data.str(request,"entry"));
        if(!Set.of("action","edit").contains(op))throw new IllegalArgumentException("INVALID_APP_OPERATION");
        View view=describe();
        if(!revision(view).equals(Data.str(request,"revision")))throw new IllegalStateException("APP_VIEW_CHANGED");
        Action action=op.equals("action")?view.actions.get(Data.str(request,"action")):null;
        if(op.equals("action")&&action==null)throw new IllegalArgumentException("INVALID_APP_ACTION");
        var values=Data.map(request.getOrDefault("values",Map.of()));
        // Preflight the complete edit before mutating any item.
        for(var e:values.entrySet()) {
            Input input=view.inputs.get(e.getKey());
            if(input==null)throw new IllegalArgumentException("INVALID_APP_INPUT");
            validate(input.schema,e.getValue());
        }
        // Text first: dynamic choice listeners can replace later items (e.g. invite/request party fields).
        for(boolean choices:new boolean[]{false,true})for(var e:values.entrySet()) {
            Input input=view.inputs.get(e.getKey());
            if(input.schema.get("type").equals("choice")!=choices)continue;
            Object before=input.schema.get(choices?"selected":"value");
            if(!Objects.equals(before,e.getValue()))input.edit.set(e.getValue());
        }
        if(action!=null)action.run();
        if(forgeActive()&&upgradeLoading())upgradePending=true;
        return snapshot();
    }
    private static void validate(Map<String,Object> field,Object value) {
        if(field.get("type").equals("choice")) {
            if(!(value instanceof List<?> flags)||flags.size()!=((List<?>)field.get("options")).size()
                ||flags.stream().anyMatch(v->!(v instanceof Boolean)))throw new IllegalArgumentException("INVALID_APP_CHOICE");
            if(!Boolean.TRUE.equals(field.get("multiple"))&&!flags.isEmpty()&&flags.stream().filter(Boolean.TRUE::equals).count()!=1)
                throw new IllegalArgumentException("INVALID_APP_CHOICE");
            if(field.get("maxSelected") instanceof Number max&&flags.stream().filter(Boolean.TRUE::equals).count()>max.intValue())throw new IllegalArgumentException("APP_UPGRADE_MATERIAL_LIMIT");
            if(field.get("exclusiveGroups") instanceof List<?> groups)for(Object group:groups) {
                int count=0;for(Object index:(List<?>)group)if(Boolean.TRUE.equals(flags.get(((Number)index).intValue())))count++;
                if(count>1)throw new IllegalArgumentException("APP_UPGRADE_INSURANCE_LIMIT");
            }
            if(field.get("locked") instanceof List<?> locked)for(Object index:locked)
                if(Boolean.TRUE.equals(flags.get(((Number)index).intValue()))&&!Boolean.TRUE.equals(((List<?>)field.get("selected")).get(((Number)index).intValue())))
                    throw new IllegalArgumentException("APP_RECOVERY_UNAVAILABLE");
        }else {
            if(!(value instanceof String s)||s.length()>((Number)field.get("maxLength")).intValue()
                ||Boolean.TRUE.equals(field.get("readOnly")))throw new IllegalArgumentException("INVALID_APP_TEXT");
            if(Boolean.TRUE.equals(field.get("numeric"))) {
                try {
                    int number=Integer.parseInt(s);
                    if(field.containsKey("min")&&number<((Number)field.get("min")).intValue()||field.containsKey("max")&&number>((Number)field.get("max")).intValue())throw new NumberFormatException();
                }catch(NumberFormatException e){throw new IllegalArgumentException("INVALID_APP_NUMBER");}
            }
        }
    }
    private static String revision(View view)throws Exception {
        StringBuilder data=new StringBuilder(Json.write(view.data));
        for(Object obj:view.identities)data.append(':').append(System.identityHashCode(obj));
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(data.toString().getBytes(StandardCharsets.UTF_8)));
    }
    private View describe()throws Exception {
        View view=new View();
        Displayable current=MIDletBridge.getMIDletAccess().getDisplayAccess().getCurrent();
        view.identities.add(current);
        view.data.put("title",Objects.toString(current.getTitle(),"App"));
        view.data.put("entry",currentEntry);
        view.data.put("kind","screen");
        view.data.put("fields",new ArrayList<>());view.data.put("actions",new ArrayList<>());
        if(forgeActive()) {
            ForgeModel model=new ForgeModel(r);
            view.data.put("upgradeContext",model.revision());view.data.put("quote",model.quote());
            upgradePending=upgradeLoading();
            view.data.put("upgradePending",upgradePending);
        }
        if(current instanceof Form form) {
            view.data.put("kind","form");
            for(int i=0;i<form.size();i++) {
                Item item=form.get(i);view.identities.add(item);
                if(item instanceof TextField text)text(view,"item-"+i,text.getLabel(),text.getString(),text.getMaxSize(),text.getConstraints(),v->text.setString((String)v));
                else if(item instanceof ChoiceGroup choice)choice(view,"item-"+i,choice.getLabel(),choice,choice.choiceType==Choice.MULTIPLE,flags->{
                    choice.setSelectedFlags(flags);
                    if(form instanceof ItemStateListener listener)listener.itemStateChanged(choice);
                });
                else if(item instanceof StringItem string)fields(view).add(Map.of("type","text","label",Objects.toString(item.getLabel(),""),"text",Objects.toString(string.getText(),"")));
            }
            commands(view,current);
        }else if(current instanceof TextBox box) {
            view.data.put("kind","form");text(view,"text",box.getTitle(),box.getString(),box.getMaxSize(),box.getConstraints(),v->box.setString((String)v));commands(view,current);
        }else if(current instanceof javax.microedition.lcdui.List list) {
            view.data.put("kind","form");choice(view,"list",list.getTitle(),list,false,list::setSelectedFlags);commands(view,current);
        }else if(current instanceof Alert alert) {
            fields(view).add(Map.of("type","text","label","","text",Objects.toString(alert.getString(),"")));commands(view,current);
        }else {
            Object popup=get("a","a","ca",null),menu=get("a","a","ci",null);
            if(popup!=null)popup(view,popup);
            else if(menu!=null&&(boolean)r.get("ci","a",boolean.class,menu)) {
                view.data.put("kind","menu");view.data.put("title","Menu app");view.identities.add(menu);
                for(Object item:r.list(get("ci","x","cu",menu)))nativeAction(view,item,()->{
                    r.put("ci","a",boolean.class,menu,false);nativeClick(item);
                });
            }else {
                Object screen=get("a","a","cq",null);
                if(forgeActive()){forge(view);closeForm(view);}
                else if(reputationActive()){reputation(view);closeForm(view);}
                else {
                    if((boolean)r.get("bP","dw",boolean.class,null))automation(view);
                    if(screen!=null)for(String name:List.of("aw","az","ay"))nativeAction(view,get("cq",name,"bZ",screen),null);
                }
            }
        }
        return view;
    }
    @SuppressWarnings("unchecked") private static List<Object> fields(View v) {return (List<Object>)v.data.get("fields");}
    @SuppressWarnings("unchecked") private static List<Object> actions(View v) {return (List<Object>)v.data.get("actions");}
    private void commands(View view,Displayable screen) {
        for(Object obj:screen.getCommands()) {
            Command command=(Command)obj;view.identities.add(command);
            String id="action-"+view.actions.size();
            actions(view).add(Map.of("id",id,"label",command.getLabel(),"commandType",command.getCommandType()));
            view.actions.put(id,()->{
                if(screen.getCommandListener()==null)throw new IllegalStateException("APP_ACTION_UNAVAILABLE");
                screen.getCommandListener().commandAction(command,screen);
            });
        }
    }
    private void text(View view,String id,String label,String value,int max,int constraints,Edit edit) {
        boolean password=(constraints&TextField.PASSWORD)!=0;
        Map<String,Object> schema=new LinkedHashMap<>();
        schema.put("id",id);schema.put("type","input");schema.put("label",Objects.toString(label,""));
        schema.put("value",password?"":value);schema.put("maxLength",max);schema.put("password",password);
        schema.put("numeric",(constraints&TextField.CONSTRAINT_MASK)==TextField.NUMERIC);
        schema.put("readOnly",(constraints&TextField.UNEDITABLE)!=0);
        fields(view).add(schema);view.inputs.put(id,new Input(schema,edit));
    }
    @FunctionalInterface private interface Flags {void set(boolean[] flags)throws Exception;}
    private void choice(View view,String id,String label,Choice choice,boolean multiple,Flags edit) {
        List<String> options=new ArrayList<>();List<Boolean> selected=new ArrayList<>();
        for(int i=0;i<choice.size();i++){options.add(choice.getString(i));selected.add(choice.isSelected(i));}
        Map<String,Object> schema=Map.of("id",id,"type","choice","label",Objects.toString(label,""),"options",options,"selected",selected,"multiple",multiple);
        fields(view).add(schema);view.inputs.put(id,new Input(schema,value->{
            List<?> flags=(List<?>)value;boolean[] bits=new boolean[flags.size()];for(int i=0;i<bits.length;i++)bits[i]=(boolean)flags.get(i);edit.set(bits);
        }));
    }
    private void nativeClick(Object item)throws Exception {invoke("bZ","hY",item,void.class,new Class<?>[0]);}
    private void nativeAction(View view,Object item,Action callback)throws Exception {
        if(item==null)return;
        String label=(String)r.get("bZ","u",String.class,item);
        if(label==null||label.isBlank()||(int)r.get("bZ","ca",int.class,item)<=0)return;
        view.identities.add(item);view.identities.add(get("bZ","a","cb",item));view.identities.add(r.get("bZ","h",Object.class,item));
        String id="action-"+view.actions.size();actions(view).add(Map.of("id",id,"label",label));
        view.actions.put(id,callback==null?()->nativeClick(item):callback);
    }
    private void popup(View view,Object popup)throws Exception {
        view.data.put("kind","dialog");view.identities.add(popup);
        List<String> captions=new ArrayList<>();
        for(Field field:popup.getClass().getDeclaredFields()) {
            if(java.lang.reflect.Modifier.isStatic(field.getModifiers()))continue;
            field.setAccessible(true);Object value=field.get(popup);
            if(field.getType()==String[].class&&value!=null)captions.addAll(Arrays.asList((String[])value));
        }
        view.data.put("title",captions.isEmpty()?"Nhập thông tin":String.join(" ",captions));
        for(Field field:popup.getClass().getDeclaredFields())if(field.getType()==r.type("cn")) {
            field.setAccessible(true);Object input=field.get(popup);if(input==null)continue;view.identities.add(input);
            String value=(String)r.invoke("cn","w",String.class,input,new Class<?>[0]);
            int max=(int)r.get("cn","g",int.class,input);
            int nativeType=(int)r.get("cn","k",int.class,input);
            text(view,field.getName(),"Nội dung"+(view.inputs.isEmpty()?"":" "+(view.inputs.size()+1)),value,max,nativeType==2?TextField.PASSWORD:TextField.ANY,
                v->invoke("cn","ah",input,void.class,new Class<?>[]{String.class},v));
        }
        for(String name:List.of("aw","b","a"))nativeAction(view,get("ca",name,"bZ",popup),null);
    }
    // PC bP's canvas-only automation page: exact row order from bP's paint and pointer handlers.
    // Use the same typed fields as pointer taps; the keyboard handler fl() has legacy fall-through cases.
    private static final List<String> AUTO_FLAGS=List.of("bq","br","bs","bt","bR","bP","bQ","bS","bT","bU","bV","bW","bO","bN","bX","bK","bM","bG","bH","bI","bJ","bL","cb","cc","bF","cd","bY","bZ","ca");
    private void automation(View view)throws Exception {
        view.data.put("kind","form");view.data.put("title","Tự động");
        String[] labels=(String[])r.get("bM","aW",String[].class,null);
        List<String> names=new ArrayList<>(Arrays.asList(Arrays.copyOf(labels,4)));
        names.addAll(List.of("Nhặt yên","Nhặt HP, MP","Nhặt đá","Luyện đá","Nhặt Trang bị","Nhặt VP nhiệm vụ","Nhặt SVC","Remap","Auto mua thức ăn","Tự sát hết MP","Auto Reconnect","Chuyển map hết boss","Săn TATL","Đánh quái thường","Đánh tinh anh","Đánh thủ lĩnh","Né PK","Đánh theo nhóm","Luyện TTTT","Luyện TTTC","Auto cổ lệnh","Auto mua cổ lệnh","Dùng phân thân","Cộng tiềm năng","Cộng kỹ năng"));
        List<Boolean> selected=new ArrayList<>();for(String flag:AUTO_FLAGS)selected.add((boolean)r.get("aM",flag,boolean.class,null));
        Map<String,Object> flags=new LinkedHashMap<>(Map.of("id","auto-flags","type","choice","label","Tính năng","options",names,"selected",selected,"multiple",true));
        if((byte)r.get("bP","O",byte.class,null)==1)flags.put("locked",List.of(0,1,2));
        fields(view).add(flags);view.inputs.put("auto-flags",new Input(flags,value->{
            List<?> bits=(List<?>)value;
            for(int i=0;i<bits.size();i++)if(!Objects.equals(selected.get(i),bits.get(i)))r.put("aM",AUTO_FLAGS.get(i),boolean.class,null,bits.get(i));
        }));
        for(String[] row:List.of(new String[]{"dn","Ngưỡng HP (%)"},new String[]{"do","Ngưỡng MP (%)"})){
            String id="auto-"+row[0];
            text(view,id,row[1],r.get("aM",row[0],int.class,null).toString(),3,TextField.NUMERIC,value->r.put("aM",row[0],int.class,null,Integer.parseInt((String)value)));
            view.inputs.get(id).schema.put("min",10);view.inputs.get(id).schema.put("max",90);
        }
        autoLevel(view,"dp","Cấp thức ăn",List.of(1,10,20,30,40,50,60,70,90));
        autoLevel(view,"eC","Cấp HP / MP nhặt",List.of(1,10,30,50,70));
        autoLevel(view,"eD","Cấp đá nhặt",List.of(1,2,3,4,5,6,7));
        autoLevel(view,"eE","Cấp đá luyện",List.of(5,6,7,8,9,10));
        autoLevel(view,"eF","Cấp trang bị nhặt",List.of(1,10,20,30,40,50,60));
        String id="action-"+view.actions.size();actions(view).add(Map.of("id",id,"label","Lưu cài đặt","commandType",Command.OK));
        view.actions.put(id,()->call("y","ap"));
    }
    private void autoLevel(View view,String field,String label,List<Integer> levels)throws Exception {
        int current=(int)r.get("aM",field,int.class,null);
        // Keep a value written by an earlier client visible until the user explicitly changes it.
        List<Integer> values=new ArrayList<>(levels);if(!values.contains(current))values.add(current);
        List<Boolean> flags=values.stream().map(v->v==current).toList();
        Map<String,Object> schema=Map.of("id","auto-"+field,"type","choice","label",label,"options",values.stream().map(v->"Cấp "+v).toList(),"selected",flags,"multiple",false);
        fields(view).add(schema);view.inputs.put("auto-"+field,new Input(schema,value->{
            int selected=((List<?>)value).indexOf(true);r.put("aM",field,int.class,null,values.get(selected));
        }));
    }
    private boolean forgeActive()throws Exception {return (boolean)r.get("bP","dn",boolean.class,null);}
    private boolean upgradeLoading()throws Exception {
        Object popup=get("a","a","ca",null);
        if(popup==null||!r.type("ck").isInstance(popup))return false;
        for(String name:List.of("aw","b","a"))if(get("ca",name,"bZ",popup)!=null)return false;
        return true;
    }
    private void requireUpgradeSettled()throws Exception {
        if(forgeActive()&&upgradeLoading())throw new IllegalStateException("APP_UPGRADE_PENDING");
        upgradePending=false;
    }
    private void choiceModel(View view,String id,String label,List<String> options,List<Boolean> selected,boolean multiple,Edit edit) {
        Map<String,Object> schema=new LinkedHashMap<>(Map.of("id",id,"type","choice","label",label,"options",options,"selected",selected,"multiple",multiple));
        fields(view).add(schema);view.inputs.put(id,new Input(schema,edit));
    }
    private void forge(View view)throws Exception {
        ForgeModel model=new ForgeModel(r);
        view.data.put("title","Đập đồ / nâng cấp");view.data.put("kind","upgrade");view.data.put("quote",model.quote());
        List<String> equipment=new ArrayList<>();equipment.add("Chưa chọn trang bị");equipment.addAll(model.equipment.stream().map(ForgeModel.Item::label).toList());
        choiceModel(view,"upgrade-equipment","Trang bị trong hành trang",equipment,model.equipmentFlags(),false,value->model.selectEquipment((List<?>)value));
        choiceModel(view,"upgrade-mode","Phương pháp",List.of("Thường — dùng yên / xu","Cẩn thận — thêm lượng"),List.of(!model.careful,model.careful),false,value->model.mode((List<?>)value));
        choiceModel(view,"upgrade-materials","Đá và bảo hiểm trong hành trang",model.resources.stream().map(ForgeModel.Item::label).toList(),model.materialFlags(),true,value->model.selectMaterials((List<?>)value));
        Map<String,Object> resources=view.inputs.get("upgrade-materials").schema;
        resources.put("maxSelected",model.materials==null?18:model.materials.length);
        List<Integer> insurance=new ArrayList<>();for(int i=0;i<model.resources.size();i++)if(model.resources.get(i).kind()==28)insurance.add(i);
        resources.put("exclusiveGroups",List.of(insurance));
        fields(view).add(Map.of("type","text","label","","text","Chọn vật phẩm chỉ đưa vào ô nâng cấp của client. Nút Nâng cấp gửi một lượt; các xác nhận khóa đồ và dư đá giữ theo game."));
        var quote=model.quote();
        boolean ready=model.target!=null&&Boolean.TRUE.equals(quote.get("quoteAvailable"))&&Boolean.TRUE.equals(quote.get("enoughMoney"))&&((Number)quote.get("stones")).intValue()>0;
        String id="action-"+view.actions.size();actions(view).add(Map.of("id",id,"label","Nâng cấp","commandType",Command.OK,"disabled",!ready));
        view.actions.put(id,()->{requireUpgradeSettled();new ForgeModel(r).submit();});
        id="action-"+view.actions.size();actions(view).add(Map.of("id",id,"label","Bỏ chọn vật phẩm","commandType",Command.CANCEL));
        view.actions.put(id,()->{open("upgrade");r.put("bP","dp",boolean.class,null,model.careful);});
    }
    private void closeForm(View view) {
        String id="action-"+view.actions.size();actions(view).add(Map.of("id",id,"label","Đóng form","commandType",Command.BACK));view.actions.put(id,()->open("game"));
    }
    private boolean reputationActive()throws Exception {
        return (boolean)r.get("bP","cR",boolean.class,null)&&(byte)r.get("bP","N",byte.class,null)==1
            &&(int)r.get("bP","fN",int.class,null)==0
            &&get("bP","j","aM",null)==r.invoke("aM","f",r.type("aM"),null,new Class<?>[0]);
    }
    private void reputation(View view)throws Exception {
        Object self=r.invoke("aM","f",r.type("aM"),null,new Class<?>[0]);
        String[] labels=(String[])r.get("bM","am",String[].class,null);
        view.data.put("kind","reputation");view.data.put("title","Danh vọng");
        fields(view).add(Map.of("type","text","label","Nhân vật","text",Objects.toString(r.get("aM","s",String.class,self),"")));
        String[] values={"cJ","cL","cN","cP","cR","cI","cK","cM","cO","cQ"};
        for(int i=0;i<values.length;i++)text(view,"reputation-"+i,labels[i+1],r.get("aM",values[i],int.class,self).toString(),11,TextField.NUMERIC|TextField.UNEDITABLE,value->{});
        for(var row:List.of(new String[]{"cH",labels[0]},new String[]{"cS",labels[11]},new String[]{"cT",labels[12]},new String[]{"cY",labels[16]}))
            text(view,"reputation-"+row[0],row[1]+(row[0].equals("cS")?"(/20)":""),r.get("aM",row[0],int.class,self).toString(),11,TextField.NUMERIC|TextField.UNEDITABLE,value->{});
        fields(view).add(Map.of("type","text","label","","text","Số liệu hiện có trong client. Yêu cầu cập nhật gửi lệnh đọc thông tin chính nhân vật; chờ phản hồi rồi Làm mới số liệu. Chưa xác định được chức năng tự làm nhiệm vụ danh vọng riêng trong bản PC."));
        String id="action-"+view.actions.size();actions(view).add(Map.of("id",id,"label","Làm mới số liệu","commandType",Command.SCREEN));view.actions.put(id,()->{});
        id="action-"+view.actions.size();actions(view).add(Map.of("id",id,"label","Yêu cầu cập nhật từ server","commandType",Command.SCREEN));
        view.actions.put(id,()->{
            Object service=r.invoke("bK","a",r.type("bK"),null,new Class<?>[0]);
            String name=(String)r.get("aM","s",String.class,self);
            r.invoke("bK","d",void.class,service,new Class<?>[]{String.class,int.class},name,0);
        });
    }
    /** Runtime settings are isolated from the website's managed profile while the app owns the session. */
    public void rememberManaged()throws Exception {
        managedSettings.clear();
        for(String name:AUTO_FLAGS)remember("aM",name,boolean.class);
        for(String name:List.of("dn","do","dp","eC","eD","eE","eF"))remember("aM",name,int.class);
        for(String name:List.of("at","au","ae","aC","aD","aE","am","ag","ad","ao","aA","az","aj","aw"))remember("B",name,boolean.class);
        for(String name:List.of("aF","aI","aL","at","aJ"))remember("B",name,int.class);
        for(String name:List.of("J","K","Q","R"))remember("B",name,long.class);
        for(String name:List.of("l","i"))remember("B",name,String.class);
        for(String[] item:List.of(new String[]{"I","aQ"},new String[]{"W","aV"},new String[]{"V","aU"},new String[]{"N","aR"},new String[]{"N","aS"}))remember(item[0],item[1],boolean.class);
        managedParty=r.list(get("B","g","cu",null));
    }
    private void remember(String owner,String name,Class<?> type)throws Exception {
        Field field=r.field(owner,name,type);managedSettings.put(field,field.get(null));
    }
    public void restoreManaged()throws Exception {
        for(var item:managedSettings.entrySet())item.getKey().set(null,item.getValue());
        if(managedParty!=null){
            Object party=get("B","g","cu",null);party.getClass().getMethod("removeAllElements").invoke(party);
            for(Object member:managedParty)party.getClass().getMethod("addElement",Object.class).invoke(party,member);
        }
        managedSettings.clear();managedParty=null;
    }
}
