package com.sakura.gui;

import com.google.gson.JsonObject;
import com.sakura.config.ConfigPaths;
import com.sakura.worldutil.C0067;
import com.sakura.internal.C0656;
import com.sakura.events.Events;
import com.sakura.shaders.C1039;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_437;

public final class C0575 extends C0520 {
   private final class_437 f6046;
   private class_342 f2873;
   private class_342 f3503;
   private List f6379 = List.of();
   private final List f4014 = new ArrayList();
   private String f0144;
   private String f3447;
   private JsonObject f4660;
   private Runnable f4873;
   private String f3280;
   private int f8026;
   private long f2149;
   // $FF: synthetic field
   private static final String[] f3746;
   // $FF: synthetic field
   private static final String f4636;
   // $FF: synthetic field
   private static final String f5706;
   // $FF: synthetic field
   private static final String f8367;
   // $FF: synthetic field
   private static final String f4480;
   // $FF: synthetic field
   private static final String f6729;
   // $FF: synthetic field
   private static final String f4666;
   // $FF: synthetic field
   private static final String f2976;
   // $FF: synthetic field
   private static final String f7664;
   // $FF: synthetic field
   private static final String f1552;
   // $FF: synthetic field
   private static final String f4495;
   // $FF: synthetic field
   private static final String f7366;
   // $FF: synthetic field
   private static final String f4771;
   // $FF: synthetic field
   private static final String f3776;
   // $FF: synthetic field
   private static final String f4171;
   // $FF: synthetic field
   private static final String f2362;
   // $FF: synthetic field
   private static final String f4982;
   // $FF: synthetic field
   private static final String f3128;
   // $FF: synthetic field
   private static final String f6098;
   // $FF: synthetic field
   private static final String f4770;
   // $FF: synthetic field
   private static final String f6397;
   // $FF: synthetic field
   private static final String f5062;
   // $FF: synthetic field
   private static final String f2246;
   // $FF: synthetic field
   private static final String f6370;
   // $FF: synthetic field
   private static final String f6491;
   // $FF: synthetic field
   private static final String f6939;
   // $FF: synthetic field
   private static final String f6883;
   // $FF: synthetic field
   private static final String f3786;
   // $FF: synthetic field
   private static final String[] f2677 = new String[]{"Save a profile or share your current modules using Export Code.", "Search configurations", "Configuration name", "Configuration operation failed: {}", "Configurations", "Save, load and share your Sakura settings", "Save Config", "Load Preview", "Apply Preview", "Rename", "Delete", "Export Code", "Import Code", "Reset to Default", "Back", "Confirm", "Cancel", "Reset all module settings and keybinds?", "Default settings restored", "", "Delete \u0001?", "A configuration with that name already exists", "Configuration loaded", "Select a configuration first", "Overwrite \u0001?", "Configuration operation completed", "Error: \u0001"};
   // $FF: synthetic field
   private static final String f0014;
   // $FF: synthetic field
   private static final String f5382;
   // $FF: synthetic field
   private static final String f8110;
   // $FF: synthetic field
   private static final String f5955;
   // $FF: synthetic field
   private static final String f3829;
   // $FF: synthetic field
   private static final String f4726;
   // $FF: synthetic field
   private static final String f0424;
   // $FF: synthetic field
   private static final String f7341;
   // $FF: synthetic field
   private static final String f8124;
   // $FF: synthetic field
   private static final String f4596;
   // $FF: synthetic field
   private static final String f2952;
   // $FF: synthetic field
   private static final String f4593;
   // $FF: synthetic field
   private static final String f2599;
   // $FF: synthetic field
   private static final String f5445;
   // $FF: synthetic field
   private static final String f7598;
   // $FF: synthetic field
   private static final String f2243;
   // $FF: synthetic field
   private static final String f4061;
   // $FF: synthetic field
   private static final String f0851;
   // $FF: synthetic field
   private static final String f6940;
   // $FF: synthetic field
   private static final String f4226;
   // $FF: synthetic field
   private static final String f2653;
   // $FF: synthetic field
   private static final String f3851;
   // $FF: synthetic field
   private static final String f7016;
   // $FF: synthetic field
   private static final String f4838;
   // $FF: synthetic field
   private static final String f4815;
   // $FF: synthetic field
   private static final String f2434;
   // $FF: synthetic field
   private static final String f5356;

   public C0575(class_437 var1) {
      super(var1);
      this.f3447 = f4636;
      this.f2149 = System.nanoTime();
      this.f6046 = var1;
   }

   protected void method_25426() {
      this.f2873 = (class_342)this.method_37063(new C0095(this.field_22793, 0, 0, 100, 20, class_2561.method_43470(f5706)));
      this.f2873.method_1880(64);
      this.f2873.method_1863((var1) -> this.f8026 = 0);
      this.f3503 = (class_342)this.method_37063(new C0095(this.field_22793, 0, 0, 100, 20, class_2561.method_43470(f8367)));
      this.f3503.method_1880(64);
      if (this.f0144 != null) {
         this.f3503.method_1852(this.f0144);
      }

      this.m0662();
   }

   private void m0662() {
      ClientEvents.f6369.execute(() -> {
         try {
            List var1 = C0640.m2619();
            this.field_22787.execute(() -> this.f6379 = var1);
         } catch (Exception var2) {
            this.m1854(var2);
         }

      });
   }

   private void m1854(Exception var1) {
      Events.f4280.warn(f4480, var1.getMessage());
      this.field_22787.execute(() -> this.f3447 = var1.getMessage().makeConcatWithConstants<invokedynamic>(var1.getMessage()));
   }

   private void m2873(com_sakura_ROOT.gui.C0837 var1) {
      ClientEvents.f6369.execute(() -> {
         try {
            var1.m2218();
            this.field_22787.execute(() -> {
               this.m0662();
               this.f3447 = f6883;
            });
         } catch (Exception var3) {
            this.m1854(var3);
         }

      });
   }

   private void m0988(String var1, Runnable var2) {
      this.f3280 = var1;
      this.f4873 = var2;
   }

   private void m1375(class_332 var1, String var2, float var3, float var4, float var5, int var6) {
      C1039.m3188(var1, var2, var3, var4, var5, var6, false);
   }

   private void m3265(class_332 var1, String var2, int var3, int var4, int var5, Runnable var6, int var7, int var8) {
      boolean var9 = var7 >= var3 && var7 < var3 + var5 && var8 >= var4 && var8 < var4 + 22;
      C1039.m2876(var1, (float)var3, (float)var4, (float)var5, 22.0F, this.m2012(6.0F), var9 ? -14013904 : -14540249);
      this.m1375(var1, var2, (float)(var3 + 8), (float)(var4 + 8), 6.4F, -1);
      this.f4014.add(new com_sakura_ROOT.gui.C0528(var3, var4, var5, 22, var6));
   }

   protected void m0428(class_332 var1, int var2, int var3, float var4) {
      this.f4014.clear();
      this.m1559(var1, f6729, f4666);
      int var5 = Math.max(140, Math.min(200, (this.f2844 - 28) * 40 / 100));
      int var6 = this.f4488 + var5 + 16;
      int var7 = this.f2844 - var5 - 30;
      C1039.m2876(var1, (float)(this.f4488 + var5 + 8), (float)(this.f6858 + 42), 0.8F, (float)(this.f3796 - 62), 0.0F, 318767103);
      this.m1220(this.f2873, this.f4488 + 12, this.f6858 + 42, var5 - 10, var1, var2, var3);
      this.m1220(this.f3503, var6, this.f6858 + 42, var7, var1, var2, var3);
      List var8 = this.f6379.stream().filter((var1x) -> var1x.toLowerCase(Locale.ROOT).contains(this.f2873.method_1882().toLowerCase(Locale.ROOT))).toList();
      int var9 = Math.max(1, (this.f3796 - 110) / 24);
      this.f8026 = Math.max(0, Math.min(this.f8026, Math.max(0, var8.size() - var9)));

      for(int var10 = this.f8026; var10 < Math.min(var8.size(), this.f8026 + var9); ++var10) {
         String var11 = (String)var8.get(var10);
         int var12 = this.f6858 + 80 + (var10 - this.f8026) * 24;
         C1039.m2876(var1, (float)(this.f4488 + 12), (float)var12, (float)(var5 - 10), 22.0F, this.m2012(6.0F), var11.equals(this.f0144) ? C0067.m2644(this.m3166(), 44) : -14540249);
         this.m1375(var1, C1039.m2984(var11, (float)(var5 - 24), 6.6F, false), (float)(this.f4488 + 19), (float)(var12 + 8), 6.6F, var11.equals(this.f0144) ? this.m3166() : -1);
         this.f4014.add(new com_sakura_ROOT.gui.C0528(this.f4488 + 12, var12, var5 - 10, 22, () -> {
            this.f0144 = var11;
            this.f3503.method_1852(var11);
            this.f4660 = null;
         }));
      }

      if (var8.size() > var9) {
         float var14 = (float)(this.f3796 - 115);
         float var16 = Math.max(12.0F, var14 * (float)var9 / (float)var8.size());
         float var22 = (float)this.f8026 / (float)Math.max(1, var8.size() - var9) * (var14 - var16);
         C1039.m2876(var1, (float)(this.f4488 + var5 + 3), (float)(this.f6858 + 80) + var22, 2.0F, var16, 1.0F, this.m3166());
      }

      int var15 = (var7 - 8) / 2;
      int var17 = this.f6858 + 80;
      this.m3265(var1, f2976, var6, var17, var15, () -> {
         JsonObject var1 = C0640.m2450();
         String var2 = this.f3503.method_1882();

         try {
            Path var3 = C0640.m1275(var2);
            Runnable var4 = () -> this.m2873(() -> C0640.m0907(var3, var1));
            if (this.f6379.contains(var2)) {
               this.m0988(var2.makeConcatWithConstants<invokedynamic>(var2), var4);
            } else {
               var4.run();
            }
         } catch (Exception var5) {
            this.m1854(var5);
         }

      }, var2, var3);
      this.m3265(var1, this.f4660 == null ? f7664 : f1552, var6 + var15 + 8, var17, var15, () -> {
         if (this.f4660 != null) {
            try {
               C0640.m2442(this.f4660);
               this.f4660 = null;
               this.f3447 = f6370;
            } catch (Exception var2) {
               this.m1854(var2);
            }

         } else if (this.f0144 == null) {
            this.f3447 = f6491;
         } else {
            String var1 = this.f0144;
            ClientEvents.f6369.execute(() -> {
               try {
                  JsonObject var2 = C0640.m1419(C0640.m1275(var1));
                  this.field_22787.execute(() -> {
                     this.f4660 = var2;
                     this.f3447 = C0640.m0202(var2);
                  });
               } catch (Exception var3) {
                  this.m1854(var3);
               }

            });
         }
      }, var2, var3);
      var17 += 26;
      this.m3265(var1, f4495, var6, var17, var15, () -> {
         if (this.f0144 != null) {
            String var1 = this.f0144;
            String var2 = this.f3503.method_1882();
            this.m2873(() -> {
               Path var2x = C0640.m1275(var2);
               if (ConfigPaths.f7443.m0890(var2x)) {
                  throw new IOException(f2246);
               } else {
                  ConfigPaths.f7443.m1471(C0640.m1275(var1), var2x);
               }
            });
         }
      }, var2, var3);
      this.m3265(var1, f7366, var6 + var15 + 8, var17, var15, () -> {
         if (this.f0144 != null) {
            String var1 = this.f0144;
            this.m0988(var1.makeConcatWithConstants<invokedynamic>(var1), () -> this.m2873(() -> ConfigPaths.f7443.m1629(C0640.m1275(var1))));
         }

      }, var2, var3);
      var17 += 26;
      this.m3265(var1, f4771, var6, var17, var15, () -> {
         JsonObject var1 = C0640.m2450();
         ClientEvents.f6369.execute(() -> {
            try {
               String var2 = C0565.m2598(var1);
               this.field_22787.execute(() -> this.field_22787.method_1507(new C0497(this, true, var2)));
            } catch (Exception var3) {
               this.m1854(var3);
            }

         });
      }, var2, var3);
      this.m3265(var1, f3776, var6 + var15 + 8, var17, var15, () -> this.field_22787.method_1507(new C0497(this, false, f6397)), var2, var3);
      var17 += 26;
      this.m3265(var1, f4171, var6, var17, var7, () -> this.m0988(f6098, () -> {
            Events.m2115().m1753();
            Events.m2000();
            this.f3447 = f4770;
         }), var2, var3);
      var17 += 26;
      this.m3265(var1, f2362, var6, var17, var7, this::method_25419, var2, var3);
      String var23 = C1039.m2984(this.f3447, (float)(this.f2844 - 32), 6.5F, false);
      this.m1375(var1, var23, (float)(this.f4488 + 16), (float)(this.f6858 + this.f3796 - 10), 6.5F, -9803150);
      if (this.f4873 != null) {
         this.f4014.clear();
         var1.method_25294(this.f4488, this.f6858, this.f4488 + this.f2844, this.f6858 + this.f3796, -266527451);
         int var13 = this.f6858 + this.f3796 / 2 - 25;
         this.m1375(var1, this.f3280, (float)(this.f4488 + 24), (float)var13, 8.0F, -1);
         this.m3265(var1, f4982, this.f4488 + 24, var13 + 24, 100, () -> {
            Runnable var1 = this.f4873;
            this.f4873 = null;
            var1.run();
         }, var2, var3);
         this.m3265(var1, f3128, this.f4488 + 132, var13 + 24, 100, () -> this.f4873 = null, var2, var3);
      }

   }

   protected boolean m1511(class_11909 var1, boolean var2) {
      if (this.f4873 == null && this.m1976(var1, var2)) {
         return true;
      } else {
         for(com_sakura_ROOT.gui.C0528 var4 : List.copyOf(this.f4014)) {
            if (var4.m3161(var1.comp_4798(), var1.comp_4799())) {
               var4.run.run();
               return true;
            }
         }

         return false;
      }
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      this.f8026 -= (int)Math.signum(var7) * 3;
      return true;
   }

   public boolean method_25404(class_11908 var1) {
      if (this.f4873 != null) {
         if (var1.comp_4795() == 256) {
            this.f4873 = null;
         }

         return true;
      } else {
         return super.method_25404(var1);
      }
   }

   public boolean method_25400(class_11905 var1) {
      return this.f4873 != null || super.method_25400(var1);
   }

   public void method_25419() {
      this.field_22787.method_1507(this.f6046);
   }

   public boolean method_25421() {
      return false;
   }

   static {
      f0014 = f2677[0];
      f5382 = f2677[1];
      f8110 = f2677[2];
      f5955 = f2677[3];
      f3829 = f2677[4];
      f4726 = f2677[5];
      f0424 = f2677[6];
      f7341 = f2677[7];
      f8124 = f2677[8];
      f4596 = f2677[9];
      f2952 = f2677[10];
      f4593 = f2677[11];
      f2599 = f2677[12];
      f5445 = f2677[13];
      f7598 = f2677[14];
      f2243 = f2677[15];
      f4061 = f2677[16];
      f0851 = f2677[17];
      f6940 = f2677[18];
      f4226 = f2677[19];
      f2653 = f2677[20];
      f3851 = f2677[21];
      f7016 = f2677[22];
      f4838 = f2677[23];
      f4815 = f2677[24];
      f2434 = f2677[25];
      f5356 = f2677[26];
      f3746 = new String[]{f0014, f5382, f8110, f5955, f3829, f4726, f0424, f7341, f8124, f4596, f2952, f4593, f2599, f5445, f7598, f2243, f4061, f0851, f6940, f4226, f2653, f3851, f7016, f4838, f4815, f2434, f5356};
      f4636 = f3746[0];
      f5706 = f3746[1];
      f8367 = f3746[2];
      f4480 = f3746[3];
      f6729 = f3746[4];
      f4666 = f3746[5];
      f2976 = f3746[6];
      f7664 = f3746[7];
      f1552 = f3746[8];
      f4495 = f3746[9];
      f7366 = f3746[10];
      f4771 = f3746[11];
      f3776 = f3746[12];
      f4171 = f3746[13];
      f2362 = f3746[14];
      f4982 = f3746[15];
      f3128 = f3746[16];
      f6098 = f3746[17];
      f4770 = f3746[18];
      f6397 = f3746[19];
      f5062 = f3746[20];
      f2246 = f3746[21];
      f6370 = f3746[22];
      f6491 = f3746[23];
      f6939 = f3746[24];
      f6883 = f3746[25];
      f3786 = f3746[26];
   }

   // $FF: synthetic method
   private static CallSite m0919(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f3746[var3] + var4;
   }
}
