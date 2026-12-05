package javax.wireless.messaging;

public interface TextMessage extends Message {
   void setPayloadText(String var1);

   String getPayloadText();
}
