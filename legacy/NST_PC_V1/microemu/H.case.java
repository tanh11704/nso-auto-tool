public final class H extends RuntimeException {
   public H(String var1, int var2, String var3) {
      super("XML Parse Exception during parsing of " + (var1 == null ? "the XML definition" : "a " + var1 + " element") + " at line " + var2 + ": " + var3);
   }
}
