package com.sakura.gui;

final class C0007 {
   private C0007() {
   }

   // $FF: synthetic method
   private static boolean m0258(int var0) {
      return var0 == (1694077571 ^ -1694077572) || var0 >= (2040255286 ^ 2040255254) && var0 <= (-1220058828 ^ -1220059032) || var0 >= -107 && var0 <= (-1595165387 ^ 1595165353);
   }

   static boolean m0457(int var0) {
      boolean var2 = false;
      int var1 = 45656;

      while(true) {
         switch (var1) {
            case 45656:
               var2 = m0258(var0);
               var1 = 97625;
               break;
            case 97625:
               return var2;
            default:
               throw new AssertionError();
         }
      }
   }
}
