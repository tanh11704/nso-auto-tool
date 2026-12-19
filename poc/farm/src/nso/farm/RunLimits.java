package nso.farm;

import java.time.*;
import java.util.*;

/** Time ranges in the daemon's civil timezone. The same account gets the same offsets after restart. */
final class RunLimits {
    static void validate(Map<String,Object> limits){
        Data.integer(limits,"maxHoursPerDay",0,24);Data.integer(limits,"jitterMinutes",0,30);
        var windows=(List<?>)limits.get("restWindows");
        if(windows.size()>24)throw new IllegalArgumentException("INVALID_REST_WINDOW");
        for(Object raw:windows){
            var row=Data.map(raw);
            int a=minute(row,"from"),b=minute(row,"to");
            if(row.size()!=2||a<0||b<0||a==b)throw new IllegalArgumentException("INVALID_REST_WINDOW");
        }
    }
    private static int minute(Map<String,Object> row,String key){
        return DailyQuestController.minuteOfDay(Data.str(row,key),"INVALID_REST_WINDOW");
    }
    static long until(Map<String,Object> limits,ZoneId zone,long now,long used,String key){
        var date=Instant.ofEpochMilli(now).atZone(zone).toLocalDate();
        int hours=Data.integer(limits,"maxHoursPerDay",0,24),jitter=Data.integer(limits,"jitterMinutes",0,30);
        if(hours>0&&used>=hours*3600000L)return date.plusDays(1).atStartOfDay(zone).toInstant().toEpochMilli();
        long end=0;
        for(Object raw:(List<?>)limits.get("restWindows")){
            var row=Data.map(raw);int a=minute(row,"from"),b=minute(row,"to");
            for(int offset=-2;offset<=1;offset++){
                var day=date.plusDays(offset);
                int shift=new Random(Objects.hash(key,day,a,b)).nextInt(2*jitter+1)-jitter;
                long start=day.atStartOfDay().plusMinutes(a+shift).atZone(zone).toInstant().toEpochMilli();
                long stop=day.plusDays(b<a?1:0).atStartOfDay().plusMinutes(b+shift).atZone(zone).toInstant().toEpochMilli();
                if(start<=now&&now<stop)end=Math.max(end,stop);
            }
        }
        return end;
    }
    static String account(Map<String,Object> profile){
        var account=Data.section(profile,"account");
        String user=Data.str(account,"username").strip().toLowerCase(Locale.ROOT);
        if(user.isEmpty())user=Data.str(profile,"slot");
        try{return HexFormat.of().formatHex(java.security.MessageDigest.getInstance("SHA-256").digest(
            (Data.str(account,"server")+"/"+user).getBytes(java.nio.charset.StandardCharsets.UTF_8)));}
        catch(java.security.NoSuchAlgorithmException impossible){throw new AssertionError(impossible);}
    }
}
