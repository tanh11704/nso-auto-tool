package javax.wireless.messaging;

import java.util.Date;

public interface Message {
   void setAddress(String var1);

   String getAddress();

   Date getTimestamp();
}
