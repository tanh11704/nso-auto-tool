package javax.wireless.messaging;

import java.io.IOException;
import javax.microedition.io.Connection;

public interface MessageConnection extends Connection {
   Message receive() throws IOException;

   void send(Message var1) throws IOException;

   Message newMessage(String var1);
}
