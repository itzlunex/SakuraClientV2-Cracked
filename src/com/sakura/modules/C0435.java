package com.sakura.modules;

import com.sakura.internal.C0902;
import com.sakura.render.C0574;
import net.minecraft.class_310;

public class C0435 extends C0703 {
   public static C0435 f0061;
   // $FF: synthetic field
   private static final String[] f8080;
   // $FF: synthetic field
   private static final String f4879;
   // $FF: synthetic field
   private static final String f7667;
   // $FF: synthetic field
   private static final String ZZGPujfsjXEyvn;
   // $FF: synthetic field
   private static final int f0038 = 913339554;
   // $FF: synthetic field
   private static final int f6387 = -1879022955;
   // $FF: synthetic field
   private static final String[] f5112 = C0902.m0749("zWrcCO9XY7gQl3d7jNN/eFYBJqNJuhEoG2SAv0BaMGwHbNhMTD3GL0u9JDMIY5yvr8bBOCUhGXmmzNfmDRYKbFl77Jyj2YjCoiXqVJaUujW5zTETmIQGKH3tQxBGc0C7O5In8gSYTSpRQUtlBWgaMP9bB/d8pwDi3du5vaJksm38knkWfKQvF0E9GXFkekkbmxcrOKbk4I82mymCNscpLmpUBOwUpF3p");
   // $FF: synthetic field
   private static final String f7456;
   // $FF: synthetic field
   private static final String f5565;
   // $FF: synthetic field
   private static final String f8090;

   public C0435() {
      super(f4879, f7667, C0418.e, C0574.b);
      f0061 = this;
   }

   public static boolean m1451() {
      return f0061 != null && f0061.m1868();
   }

   public static String m0461(String var0) {
      if (m1451() && var0 != null) {
         class_310 var1 = class_310.method_1551();
         return var1.method_1548() != null && var0.equals(var1.method_1548().method_1676()) ? ZZGPujfsjXEyvn : var0;
      } else {
         return var0;
      }
   }

   static {
      f7456 = f5112[0];
      f5565 = f5112[1];
      f8090 = f5112[2];
      f8080 = new String[]{f7456, f5565, f8090};
      f4879 = f8080[0];
      f7667 = f8080[1];
      ZZGPujfsjXEyvn = f8080[2];
   }

   // $FF: synthetic method
   private static int m0345(int var0) {
      return var0 ^ -828568193;
   }

   // $FF: synthetic method
   private static int m0376(int var0) {
      return var0 ^ 905237659;
   }
}
