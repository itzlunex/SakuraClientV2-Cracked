package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.internal.C0868;
import com.sakura.util.C0314;
import com.sakura.events.Events;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_332;
import net.minecraft.class_640;

public class C0103 extends C0189 {
   private static final DateTimeFormatter f2897;
   private final C0314 tftDNBDnrPmy;
   // $FF: synthetic field
   private static final String[] f2970;
   // $FF: synthetic field
   private static final String f8274;
   // $FF: synthetic field
   private static final String f7073;
   // $FF: synthetic field
   private static final String f7969;
   // $FF: synthetic field
   private static final String f6602;
   // $FF: synthetic field
   private static final String f2043;
   // $FF: synthetic field
   private static final String f2872;
   // $FF: synthetic field
   private static final String f8174;
   // $FF: synthetic field
   private static final String f1191;
   // $FF: synthetic field
   private static final String f2490;
   // $FF: synthetic field
   private static final String f5946;
   // $FF: synthetic field
   private static final String f1216;
   // $FF: synthetic field
   private static final String f4317;
   // $FF: synthetic field
   private static final String f7208;
   // $FF: synthetic field
   private static final String f7929;
   // $FF: synthetic field
   private static final String f5064;
   // $FF: synthetic field
   private static final String f6797;
   // $FF: synthetic field
   private static final String f3663;
   // $FF: synthetic field
   private static final int f1893 = -1738002302;
   // $FF: synthetic field
   private static final int f0938 = -22282988;
   // $FF: synthetic field
   private static final String[] f1563 = new String[]{"Watermark", "A bar displaying the logo, player name, frame rate and server", "Elements", "User", "FPS", "Ping", "Server", "Time", "Biome", "Facing", "Memory", "\u0001 FPS", "\u0001 ms", "Singleplayer", "???", "\u0001 MB", "HH:mm"};
   // $FF: synthetic field
   private static final String f3033;
   // $FF: synthetic field
   private static final String f2145;
   // $FF: synthetic field
   private static final String f8501;
   // $FF: synthetic field
   private static final String f2249;
   // $FF: synthetic field
   private static final String f3402;
   // $FF: synthetic field
   private static final String f6433;
   // $FF: synthetic field
   private static final String f7098;
   // $FF: synthetic field
   private static final String f4686;
   // $FF: synthetic field
   private static final String f6447;
   // $FF: synthetic field
   private static final String f6969;
   // $FF: synthetic field
   private static final String f0827;
   // $FF: synthetic field
   private static final String f3859;
   // $FF: synthetic field
   private static final String f7309;
   // $FF: synthetic field
   private static final String f0720;
   // $FF: synthetic field
   private static final String f2439;
   // $FF: synthetic field
   private static final String f3661;
   // $FF: synthetic field
   private static final String f3166;

   public C0103() {
      super(f8274, f7073, C0574.a, 0.5F, 0.012F);
      this.tftDNBDnrPmy = (C0314)this.m1867(new C0314(f7969, List.of(f6602, f2043, f2872, f8174, f1191, f2490, f5946, f1216), new String[]{f6602, f2043, f8174}));
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      ArrayList var4 = new ArrayList();
      if (this.tftDNBDnrPmy.m0707(f6602)) {
         var4.add(new com_sakura_ROOT.modules.C0770(C0574.c, C0435.m0461(f2862.method_1548().method_1676())));
      }

      if (this.tftDNBDnrPmy.m0707(f2043)) {
         var4.add(new com_sakura_ROOT.modules.C0770(C0574.r, f2862.method_47599().makeConcatWithConstants<invokedynamic>(f2862.method_47599())));
      }

      if (this.tftDNBDnrPmy.m0707(f2872)) {
         int var5 = 0;
         if (f2862.method_1562() != null && f2862.field_1724 != null) {
            class_640 var6 = f2862.method_1562().method_2871(f2862.field_1724.method_5667());
            var5 = var6 != null ? var6.method_2959() : 0;
         }

         var4.add(new com_sakura_ROOT.modules.C0770(C0574.f, var5.makeConcatWithConstants<invokedynamic>(var5)));
      }

      if (this.tftDNBDnrPmy.m0707(f8174)) {
         String var13 = !f2862.method_1542() && f2862.method_1558() != null ? f2862.method_1558().field_3761 : f7929;
         var4.add(new com_sakura_ROOT.modules.C0770(C0574.d, var13));
      }

      if (this.tftDNBDnrPmy.m0707(f1191)) {
         var4.add(new com_sakura_ROOT.modules.C0770(C0574.B, LocalTime.now().format(f2897)));
      }

      if (this.tftDNBDnrPmy.m0707(f2490) && f2862.field_1687 != null && f2862.field_1724 != null) {
         String var14 = (String)f2862.field_1687.method_23753(f2862.field_1724.method_24515()).method_40230().map((var0) -> var0.method_29177().method_12832()).orElse(f5064);
         var4.add(new com_sakura_ROOT.modules.C0770(C0574.d, var14));
      }

      if (this.tftDNBDnrPmy.m0707(f5946) && f2862.field_1724 != null) {
         var4.add(new com_sakura_ROOT.modules.C0770(C0574.o, f2862.field_1724.method_5735().method_15434().toUpperCase(Locale.ROOT)));
      }

      if (this.tftDNBDnrPmy.m0707(f1216)) {
         Runtime var15 = Runtime.getRuntime();
         long var17 = (var15.totalMemory() - var15.freeMemory()) / 1024L / 1024L;
         var4.add(new com_sakura_ROOT.modules.C0770(C0574.x, var17.makeConcatWithConstants<invokedynamic>(var17)));
      }

      float var16 = 17.0F;
      float var18 = 0.0F;
      int var7 = Events.m1148().m2586(0.0F);
      m1758(var1, var18, 0.0F, var16, var16);
      C1039.m3243(var1, C0574.a, var18 + 3.5F, 3.5F, 10.0F, var7);
      var18 += var16 + 3.0F;

      for(int var8 = 0; var8 < var4.size(); ++var8) {
         com_sakura_ROOT.modules.C0770 var9 = (com_sakura_ROOT.modules.C0770)var4.get(var8);
         int var10 = Events.m1148().m2586((float)var8 * 0.15F);
         float var11 = C1039.m2190(var9.m1155(), 7.0F, false);
         float var12 = var11 + 23.0F;
         m1758(var1, var18, 0.0F, var12, var16);
         C1039.m3243(var1, var9.m0074(), var18 + 6.0F, 4.5F, 8.0F, C0067.m2644(var10, 224));
         C1039.m0299(var1, var9.m1155(), var18 + 17.0F, var16 / 2.0F, 7.0F, -1, false);
         var18 += var12 + 3.0F;
      }

      this.f4265 = var18 - 3.0F;
      this.f2740 = var16;
   }

   static {
      f3033 = f1563[0];
      f2145 = f1563[1];
      f8501 = f1563[2];
      f2249 = f1563[3];
      f3402 = f1563[4];
      f6433 = f1563[5];
      f7098 = f1563[6];
      f4686 = f1563[7];
      f6447 = f1563[8];
      f6969 = f1563[9];
      f0827 = f1563[10];
      f3859 = f1563[11];
      f7309 = f1563[12];
      f0720 = f1563[13];
      f2439 = f1563[14];
      f3661 = f1563[15];
      f3166 = f1563[16];
      f2970 = new String[]{f3033, f2145, f8501, f2249, f3402, f6433, f7098, f4686, f6447, f6969, f0827, f3859, f7309, f0720, f2439, f3661, f3166};
      f8274 = f2970[0];
      f7073 = f2970[1];
      f7969 = f2970[2];
      f6602 = f2970[3];
      f2043 = f2970[4];
      f2872 = f2970[5];
      f8174 = f2970[6];
      f1191 = f2970[7];
      f2490 = f2970[8];
      f5946 = f2970[9];
      f1216 = f2970[10];
      f4317 = f2970[11];
      f7208 = f2970[12];
      f7929 = f2970[13];
      f5064 = f2970[14];
      f6797 = f2970[15];
      f3663 = f2970[16];
      f2897 = DateTimeFormatter.ofPattern(f3663);
   }

   // $FF: synthetic method
   private static CallSite m0784(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f2970[var3] + var4;
   }

   // $FF: synthetic method
   private static int m0478(int var0) {
      return var0 ^ -1763608527;
   }

   // $FF: synthetic method
   private static int m1825(int var0) {
      return var0 ^ 987252262;
   }
}
