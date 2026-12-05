package org.microemu.microedition.io;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.io.Connection;
import org.microemu.microedition.Implementation;

public interface ConnectorDelegate extends Implementation {
   Connection open(String var1);

   Connection open(String var1, int var2);

   Connection open(String var1, int var2, boolean var3);

   DataInputStream openDataInputStream(String var1);

   DataOutputStream openDataOutputStream(String var1);

   InputStream openInputStream(String var1);

   OutputStream openOutputStream(String var1);
}
