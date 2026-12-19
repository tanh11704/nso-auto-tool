package nso.farm;

import java.util.ArrayList;
import javax.microedition.lcdui.*;

/** One touch surface for all Auto screens. MIDP forms remain the model and own the commands. */
final class TouchPanel extends Canvas {
    private static final int DARK=0x211610, PANEL=0x372317, EDGE=0x97623b, GOLD=0xffce67,
        TEXT=0xffedc3, DIM=0xe2bc88, ACTIVE=0x724322, GREEN=0x345339, RED=0x7a3225;
    private final Font font=Font.getFont(Font.FACE_SYSTEM,Font.STYLE_PLAIN,Font.SIZE_SMALL);
    private final int line=font.getHeight()+2;
    private final AutoMenu owner;
    private Displayable page;
    private record Hit(int x,int y,int w,int h,String label,Runnable action){
        boolean has(int px,int py){return x<=px&&px<x+w&&y<=py&&py<y+h;}
    }
    private final ArrayList<Hit> hits=new ArrayList<>();
    private Hit pressed;
    private int downX,downY,start,offset,maxOffset,top,bottom,width,height;
    private boolean dragging,scrollable,grip,shift,symbols;
    private ChoiceGroup picker;
    private TextField editor;
    private final StringBuilder value=new StringBuilder();
    private int previousOffset,alertOffset;
    private String notice;
    private int version,pressedVersion;
    TouchPanel(AutoMenu owner){
        this.owner=owner;
        setFullScreenMode(true);
    }
    Displayable page(){return page;}
    int offset(){return offset;}
    @Override public String getTitle(){return page==null?"Auto":page.getTitle();}
    void open(Displayable model){
        page=model;notice=null;picker=null;clearEditor();offset=0;changed();
        if(owner.display.getCurrent()!=this)owner.display.setCurrent(this);
    }
    void close(){
        clearEditor();notice=null;picker=null;page=null;changed();
    }
    void message(String text){
        if(notice==null)alertOffset=offset;
        notice=text;offset=0;changed();
        if(owner.display.getCurrent()!=this)owner.display.setCurrent(this);
    }
    private void changed(){pressed=null;hits.clear();version++;repaint();}
    private void clearEditor(){
        editor=null;for(int i=0;i<value.length();i++)value.setCharAt(i,'\0');value.setLength(0);
    }
    private void dismiss(){
        if(notice!=null){notice=null;offset=alertOffset;if(page==null){owner.game();return;}}
        else {clearEditor();picker=null;offset=previousOffset;}
        changed();
    }
    private String fit(String text,int available){
        if(font.stringWidth(text)<=available)return text;
        int n=0,w=font.stringWidth("…");
        while(n<text.length()&&(w+=font.charWidth(text.charAt(n)))<=available)n++;
        return text.substring(0,n)+"…";
    }
    private java.util.List<String> wrap(String s,int max){
        var lines=new ArrayList<String>();
        for(String part:s.split("\n",-1)){
            int a=0;
            do{
                int b=a,w=0,space=-1;
                while(b<part.length()&&(w+=font.charWidth(part.charAt(b)))<=max){
                    if(part.charAt(b)==' ')space=b;b++;
                }
                if(b<part.length()&&space>a)b=space;
                if(b==a&&b<part.length())b++;
                lines.add(part.substring(a,b));a=b;
                while(a<part.length()&&part.charAt(a)==' ')a++;
            }while(a<part.length());
        }
        return lines;
    }
    private void box(Graphics g,int x,int y,int w,int h,int color,int edge){
        g.setColor(color);g.fillRoundRect(x,y,w,h,7,7);
        g.setColor(edge);g.drawRoundRect(x,y,w-1,h-1,7,7);
    }
    private void text(Graphics g,String label,int x,int y,int color){
        g.setColor(color);g.drawString(label,x,y,Graphics.LEFT|Graphics.TOP);
    }
    private void center(Graphics g,String label,int x,int y,int w,int h,int color){
        String s=fit(label,w-5);text(g,s,x+(w-font.stringWidth(s))/2,y+(h-line)/2+1,color);
    }
    private void button(Graphics g,String label,int x,int y,int w,int h,int color,Runnable action){
        Hit hit=new Hit(x,y,w,h,label,action);hits.add(hit);
        boolean on=pressed!=null&&pressed.has(x+w/2,y+h/2)&&!dragging;
        box(g,x,y,w,h,on?ACTIVE:color,on?GOLD:EDGE);
        center(g,label,x,y,w,h,TEXT);
    }
    private int paragraph(Graphics g,String value,int y){
        for(String s:wrap(value,width-22)){
            if(y+line>top&&y<bottom)text(g,s,10,y,TEXT);
            y+=line;
        }
        return y+7;
    }
    private int row(Graphics g,String label,String val,int y,boolean selected,Runnable action){
        var lines=wrap(label,width-38);
        int h=Math.max(38,lines.size()*line+(val==null?0:line+2)+12);
        if(y+h>top&&y<bottom){
            Hit hit=new Hit(5,Math.max(top,y),width-14,Math.min(bottom,y+h)-Math.max(top,y),label,action);
            hits.add(hit);
            boolean on=pressed!=null&&pressed.label.equals(label)&&pressed.y==hit.y&&!dragging;
            box(g,5,y,width-14,h,on?ACTIVE:selected?GREEN:PANEL,selected||on?GOLD:EDGE);
            int ty=y+(h-lines.size()*line-(val==null?0:line+2))/2;
            for(String s:lines){text(g,s,12,ty,val==null?TEXT:DIM);ty+=line;}
            if(val!=null)text(g,fit(val,width-40),12,ty+2,GOLD);
            text(g,selected?"✓":"›",width-24,y+(h-line)/2,GOLD);
        }
        return y+h+4;
    }
    private void command(Command cmd){
        var model=page;var listener=model.getCommandListener();
        if(listener!=null)listener.commandAction(cmd,model);
        repaint();
    }
    private void choose(ChoiceGroup group){
        if(group.size()==2&&"Tắt".equals(group.getString(0))&&"Bật".equals(group.getString(1))){
            group.setSelectedIndex(1-group.getSelectedIndex(),true);changed();return;
        }
        previousOffset=offset;offset=0;picker=group;changed();
    }
    private void edit(TextField field){
        previousOffset=offset;editor=field;value.append(field.getString());shift=symbols=false;changed();
    }
    private boolean hidden(){return (editor.getConstraints()&TextField.PASSWORD)!=0;}
    private static String mask(int length){return "•".repeat(Math.min(32,length));}
    private int body(Graphics g,java.util.List<Command> extra){
        int y=top+5-offset;
        if(notice!=null)return paragraph(g,notice,y);
        if(picker!=null){
            for(int i=0;i<picker.size();i++){
                int index=i;
                y=row(g,picker.getString(i),null,y,picker.getSelectedIndex()==i,()->{picker.setSelectedIndex(index,true);dismiss();});
            }
        }else if(page instanceof List menu){
            for(int i=0;i<menu.size();i++){
                int index=i;
                y=row(g,menu.getString(i),null,y,false,()->{
                    menu.setSelectedIndex(index,true);command(List.SELECT_COMMAND);
                });
            }
        }else if(page instanceof Form f){
            for(int i=0;i<f.size();i++){
                Item item=f.get(i);
                if(item instanceof StringItem s)y=paragraph(g,(s.getLabel()==null?"":s.getLabel()+" ")+s.getText(),y);
                else if(item instanceof ChoiceGroup group){
                    String v=group.getSelectedIndex()<0?"Chọn":group.getString(group.getSelectedIndex());
                    y=row(g,group.getLabel(),v,y,"Bật".equals(v),()->choose(group));
                }else if(item instanceof TextField tf){
                    String v=(tf.getConstraints()&TextField.PASSWORD)!=0?mask(tf.size()):tf.getString();
                    y=row(g,tf.getLabel(),v.isEmpty()?"Chạm để nhập":v,y,false,()->edit(tf));
                }
            }
        }
        for(Command c:extra)y=row(g,c.getLabel(),null,y,false,()->command(c));
        return y;
    }
    @Override public void paint(Graphics g){
        width=getWidth();height=getHeight();hits.clear();
        if(width<40||height<70)return;
        g.setFont(font);g.setColor(DARK);g.fillRect(0,0,width,height);
        if(page==null&&notice==null)return;
        top=Math.max(26,line+8);int foot=Math.max(32,Math.min(45,height/6));
        bottom=height-foot-3;
        String title=notice!=null?"Thông báo":editor!=null?editor.getLabel():picker!=null?picker.getLabel():getTitle();
        box(g,1,1,width-2,top-2,0x54301a,EDGE);center(g,title,0,0,width,top,GOLD);
        if(editor!=null&&notice==null){keyboard(g);return;}
        Command back=null,primary=null;var more=new ArrayList<Command>();
        if(notice==null&&picker==null){
            for(Object o:page.getCommands()){
                Command c=(Command)o;
                if(c==List.SELECT_COMMAND)continue;
                switch(c.getCommandType()){
                    case Command.BACK,Command.EXIT,Command.CANCEL -> back=c;
                    case Command.OK,Command.STOP -> primary=c;
                    default -> more.add(c);
                }
            }
        }
        g.setClip(0,top,width,bottom-top);
        int end=body(g,more);maxOffset=Math.max(0,end+offset-bottom+2);
        if(offset>maxOffset){offset=maxOffset;repaint();}
        if(maxOffset>0){
            int span=bottom-top,thumb=Math.max(12,span*span/(span+maxOffset));
            g.setColor(EDGE);g.fillRect(width-5,top,3,span);
            g.setColor(GOLD);g.fillRect(width-6,top+(span-thumb)*offset/maxOffset,5,thumb);
        }
        g.setClip(0,0,width,height);
        if(notice!=null||picker!=null){
            button(g,notice!=null?"Đóng":"Quay lại",3,bottom+2,width-6,foot-2,PANEL,this::dismiss);
        }else{
            Command left=back,right=primary;
            int split=right==null?width:width/2;
            button(g,left==null?"Về game":left.getLabel(),3,bottom+2,split-5,foot-2,PANEL,()->{
                if(left==null)owner.game();else command(left);
            });
            if(right!=null)button(g,right.getLabel(),split+2,bottom+2,width-split-5,foot-2,
                right.getCommandType()==Command.STOP?RED:GREEN,()->command(right));
        }
    }
    private boolean numeric(){return (editor.getConstraints()&TextField.CONSTRAINT_MASK)==TextField.NUMERIC;}
    private void keyboard(Graphics g){
        int topKeys=top+Math.max(24,line+7),h=height-topKeys;
        box(g,3,top,width-6,topKeys-top-1,PANEL,GOLD);
        String s=hidden()?mask(value.length()):value.toString();
        int first=s.length(),space=width-23;
        while(first>0&&(space-=font.charWidth(s.charAt(first-1)))>=0)first--;
        text(g,s.substring(first)+"|",9,top+(topKeys-top-line)/2,TEXT);
        String[] rows=numeric()?new String[]{"123","456","789","-0⌫"}:
            symbols?new String[]{"1234567890","!@#$%^&*()","-_=+[]{}:;","/.,?<>~|\\","'\"\u0060"}:
            new String[]{"1234567890","qwertyuiop","asdfghjkl","zxcvbnm.,","@_-/:"};
        int count=rows.length+2;
        for(int i=0;i<rows.length;i++){
            String chars=shift?rows[i].toUpperCase(java.util.Locale.ROOT):rows[i];
            String[] keys=new String[chars.length()];
            for(int k=0;k<keys.length;k++)keys[k]=chars.substring(k,k+1);
            keys(g,keys,topKeys+h*i/count,topKeys+h*(i+1)/count);
        }
        keys(g,numeric()?new String[]{"Xóa hết"}:new String[]{shift?"abc":"ABC",symbols?"Chữ":"#+=","Cách","⌫","Xóa"},topKeys+h*(count-2)/count,topKeys+h*(count-1)/count);
        keys(g,new String[]{"Hủy","Xong"},topKeys+h*(count-1)/count,height);
    }
    private void keys(Graphics g,String[] keys,int y,int end){
        for(int i=0;i<keys.length;i++){
            String key=keys[i];int x=width*i/keys.length;
            button(g,key,x+1,y+1,width*(i+1)/keys.length-x-2,end-y-2,key.equals("Xong")?GREEN:PANEL,()->input(key));
        }
    }
    private void input(String key){
        switch(key){
            case "Hủy" -> dismiss();
            case "Xong" -> {
                try{editor.setString(value.toString());dismiss();}
                catch(IllegalArgumentException bad){message("Giá trị không hợp lệ");}
            }
            case "abc","ABC" -> {shift=!shift;changed();}
            case "Chữ","#+=" -> {symbols=!symbols;changed();}
            case "⌫" -> {if(!value.isEmpty())value.deleteCharAt(value.length()-1);}
            case "Xóa","Xóa hết" -> value.setLength(0);
            default -> {
                if(value.length()<editor.getMaxSize()&&(!key.equals("-")||!numeric()||value.isEmpty()))
                    value.append(key.equals("Cách")?" ":key);
            }
        }
        repaint();
    }
    @Override public void pointerPressed(int x,int y){
        downX=x;downY=y;start=offset;dragging=false;pressed=null;pressedVersion=version;
        scrollable=(editor==null||notice!=null)&&y>=top&&y<bottom;
        grip=scrollable&&maxOffset>0&&x>=width-9;
        for(var h:hits)if(h.has(x,y)){pressed=h;break;}
        repaint();
    }
    @Override public void pointerDragged(int x,int y){
        if(pressedVersion!=version)return;
        if(Math.abs(x-downX)>6||Math.abs(y-downY)>6)dragging=true;
        if(scrollable&&(dragging||grip)){
            int next=grip?(y-top)*maxOffset/Math.max(1,bottom-top):start+downY-y;
            offset=Math.max(0,Math.min(maxOffset,next));repaint();
        }
    }
    @Override public void pointerReleased(int x,int y){
        if(pressedVersion!=version)return;
        pointerDragged(x,y);
        var hit=pressed;pressed=null;
        if(!dragging&&!grip&&hit!=null&&hit.has(x,y))hit.action.run();
        repaint();
    }
    @Override public void keyPressed(int key){
        if(editor!=null&&notice==null){
            if(key==10||key==13||key==-5)input("Xong");
            else if(key==8||key==127)input("⌫");
            else if(key>=32&&key<=126&&(!numeric()||Character.isDigit(key)||key=='-'))input(Character.toString(key));
            return;
        }
        int action;
        try{action=getGameAction(key);}catch(IllegalArgumentException e){return;}
        if(action==UP||action==DOWN){
            offset=Math.max(0,Math.min(maxOffset,offset+(action==UP?-3:3)*line));repaint();
        }
    }
    @Override public void keyRepeated(int key){keyPressed(key);}
    /** Paints off-screen and returns the centre of the first control with this label, or null. Used by tests. */
    int[] locate(String label){
        var image=Image.createImage(Math.max(1,getWidth()),Math.max(1,getHeight()));
        paint(image.getGraphics());
        for(var h:hits)if(h.label.equals(label))return new int[]{h.x+h.w/2,h.y+h.h/2};
        return null;
    }
    java.util.List<String> labels(){
        var out=new ArrayList<String>();for(var h:hits)out.add(h.label);return out;
    }
}
