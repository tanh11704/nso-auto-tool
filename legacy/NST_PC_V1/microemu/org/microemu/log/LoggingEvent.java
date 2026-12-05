package org.microemu.log;

public class LoggingEvent {
   public static final int DEBUG = 1;
   public static final int INFO = 2;
   public static final int WARN = 3;
   public static final int ERROR = 4;
   protected int level;
   protected String message;
   protected StackTraceElement location;
   protected boolean hasData;
   protected Object data;
   protected Throwable throwable;
   protected long eventTime;

   public LoggingEvent() {
      this.hasData = false;
      this.eventTime = System.currentTimeMillis();
   }

   public LoggingEvent(int var1, String var2, StackTraceElement var3, Throwable var4) {
      this();
      this.level = var1;
      this.message = var2;
      this.location = var3;
      this.throwable = var4;
   }

   public LoggingEvent(int var1, String var2, StackTraceElement var3, Throwable var4, Object var5) {
      this(var1, var2, var3, var4);
      this.setData(var5);
   }

   public Object getData() {
      return this.data;
   }

   public void setData(Object var1) {
      this.data = var1;
      this.hasData = true;
   }

   public boolean hasData() {
      return this.hasData;
   }

   public String getFormatedData() {
      if (this.hasData()) {
         return this.getData() == null ? "{null}" : this.getData().toString();
      } else {
         return "";
      }
   }

   public long getEventTime() {
      return this.eventTime;
   }

   public int getLevel() {
      return this.level;
   }

   public StackTraceElement getLocation() {
      return this.location;
   }

   public String getMessage() {
      return this.message;
   }

   public Throwable getThrowable() {
      return this.throwable;
   }
}
