package com.sakura.modules;

import com.sakura.worldutil.C0039;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0687;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0003;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_332;

public class C0037 extends C0790 {
   private final C1004 f8298;
   private final C0365 f6137;
   private final C0365 f6971;
   private final C0365 f4206;
   private final C0365 f8369;
   private final C0918 f3367;
   private final C0918 f7254;
   private final C0918 f5130;
   private final C0918 f5092;
   private final C0702 f7525;
   private final C0702 f7724;
   private final List f3763;
   private Map f6536;
   private final Random f6127;
   // $FF: synthetic field
   private static final String[] f5202;
   // $FF: synthetic field
   private static final String f1352;
   // $FF: synthetic field
   private static final String f1298;
   // $FF: synthetic field
   private static final String f7373;
   // $FF: synthetic field
   private static final String f6851;
   // $FF: synthetic field
   private static final String f5085;
   // $FF: synthetic field
   private static final String f7012;
   // $FF: synthetic field
   private static final String f2089;
   // $FF: synthetic field
   private static final String f0750;
   // $FF: synthetic field
   private static final String f7653;
   // $FF: synthetic field
   private static final String f7350;
   // $FF: synthetic field
   private static final String f6573;
   // $FF: synthetic field
   private static final String f6596;
   // $FF: synthetic field
   private static final String f1624;
   // $FF: synthetic field
   private static final String f5217;
   // $FF: synthetic field
   private static final String f2515;
   // $FF: synthetic field
   private static final String f0869;
   // $FF: synthetic field
   private static final String f1093;
   // $FF: synthetic field
   private static final String f4011;
   // $FF: synthetic field
   private static final String f6790;
   // $FF: synthetic field
   private static final String f1016;
   // $FF: synthetic field
   private static final String f1715;
   // $FF: synthetic field
   private static final int f1582 = 546733451;
   // $FF: synthetic field
   private static final int f3444 = 1334691906;
   // $FF: synthetic field
   private static final int f7548 = -209463606;
   // $FF: synthetic field
   private static final String[] f5707 = C0003.m2238("MEPRzm9BJmKLsD5IWOi/p1D5qe8R3yBvJHRkJGo2rELEXdmmIthLj3ZebJUNKMmEaHc8QA/wb+Q7exBUKC1nO4RtKhfn8tVXAJpGnEGcXb0+rrLTCEXxb4sR1NfSqVJ/CmYkuwJj88yQXK9obEgvAOm5I/rVOy+dlZbo54QCtyyrszTZVuY1tzqd3dAvETcTG1uIXwwNmG/R631SZLMjVE9sfcNlrKi+b0qUDSVPSRk3mNR1kDCyaHZL9+mlCMmViCasisn5EaUGhqtA3VekPz5nppI+s6zXLisui8DpiIPcasqN6iRiYYQ4Hgx7P6HgA1ChJR3o9N2aCUtk4LxI2aW7x1zSkKhOIIkXltCl26eCgNMXwpH8fVVTHVAo3KeWtZDA0SaV6FnEOVU1amKIacZiDZc9I9cpt/nVTy0u2dCVkW2ex2GSWLmt9YSMuVSCiLq2mAi+JQPVJb1EQELR0YKSWxFwv2SQyeayx8l2YZFyjNF4sRY4ZEALQuwpyE2fHjs/pm28U+N2dT2iLEVzJTy4zGlI1nEjX0NBZ8u2tk48byiysrnma1PGwvIKin87oYXDpMzgefb962RJQoTFWhmkX66KH/ZKG5SPcq8a/9hgn3E4W9VLgnP9zCQ=");
   // $FF: synthetic field
   private static final String f4299;
   // $FF: synthetic field
   private static final String f0221;
   // $FF: synthetic field
   private static final String f1567;
   // $FF: synthetic field
   private static final String f3057;
   // $FF: synthetic field
   private static final String f3439;
   // $FF: synthetic field
   private static final String f8074;
   // $FF: synthetic field
   private static final String f6223;
   // $FF: synthetic field
   private static final String f1381;
   // $FF: synthetic field
   private static final String f7316;
   // $FF: synthetic field
   private static final String f5661;
   // $FF: synthetic field
   private static final String f3037;
   // $FF: synthetic field
   private static final String f0897;
   // $FF: synthetic field
   private static final String f7753;
   // $FF: synthetic field
   private static final String f8505;
   // $FF: synthetic field
   private static final String f2483;
   // $FF: synthetic field
   private static final String f5068;
   // $FF: synthetic field
   private static final String f0156;
   // $FF: synthetic field
   private static final String f1918;
   // $FF: synthetic field
   private static final String f7150;
   // $FF: synthetic field
   private static final String f0558;
   // $FF: synthetic field
   private static final String f2161;

   public C0037() {
      super(f1352, f1298, C0418.a, C0574.s);
      this.f8298 = (C1004)this.m1867(new C1004(f7373, f6851, new String[]{f6851, f5085, f7012}));
      this.f6137 = (C0365)this.m1867(new C0365(f2089, true));
      this.f6971 = (C0365)this.m1867(new C0365(f0750, false));
      this.f4206 = (C0365)this.m1867(new C0365(f7653, false));
      this.f8369 = (C0365)this.m1867(new C0365(f7350, false));
      this.f3367 = (C0918)this.m1867(new C0918(f6573, (double)1.0F, 0.4, (double)2.5F, 0.05, f6596));
      this.f7254 = (C0918)this.m1867(new C0918(f1624, 1.1, 0.4, (double)3.0F, 0.1, f5217));
      this.f5130 = (C0918)this.m1867(new C0918(f2515, (double)6.0F, (double)1.0F, (double)20.0F, (double)0.5F));
      this.f5092 = (C0918)this.m1867(new C0918(f0869, (double)24.0F, (double)4.0F, (double)64.0F, (double)1.0F));
      this.f7525 = (C0702)this.m1867(new C0702(f1093, -1, true));
      this.f7724 = (C0702)this.m1867(new C0702(f4011, -42386, false));
      this.f3763 = new ArrayList();
      this.f6536 = new HashMap();
      this.f6127 = new Random();
   }

   protected void m0250() {
      this.f3763.clear();
      this.f6536.clear();
   }

   public void m1252() {
      if (f2862.field_1687 != null && f2862.field_1724 != null) {
         double var1 = (double)this.f5092.m2298();
         HashMap var3 = new HashMap();
         class_238 var4 = f2862.field_1724.method_5829().method_1014(var1);

         for(class_1309 var6 : f2862.field_1687.method_8390(class_1309.class, var4, (var0) -> var0 != f2862.field_1724)) {
            float var7 = var6.method_6032() + var6.method_6067();
            var3.put(var6.method_5628(), var7);
            Float var8 = (Float)this.f6536.get(var6.method_5628());
            if (var8 != null) {
               float var9 = var8 - var7;
               if (!(var9 > 0.05F) || this.f6137.m0946() && !C0039.m0441(var6, 1500L)) {
                  if (var9 < -0.05F && this.f4206.m0946() && var6.method_5805() && (!this.f6137.m0946() || C0039.m0441(var6, 6000L))) {
                     this.m0838(var6, -var9, true);
                  }
               } else {
                  this.m0838(var6, var9, false);
               }
            }
         }

         this.f6536 = var3;
      }
   }

   private void m0838(class_1309 var1, float var2, boolean var3) {
      com_sakura_ROOT.modules.C0841 var4 = new com_sakura_ROOT.modules.C0841();
      var4.edjyjUCPnryBvirpt6KZ3D = var1.method_23317() + (this.f6127.nextDouble() - (double)0.5F) * (double)var1.method_17681() * 0.8;
      var4.Dy8AXpH7WihCoEijMVTheqCz = var1.method_23318() + (double)var1.method_17682() * 0.8;
      var4.HrwVa9Grcx8F9GR = var1.method_23321() + (this.f6127.nextDouble() - (double)0.5F) * (double)var1.method_17681() * 0.8;
      double var5 = this.f6127.nextDouble() * Math.PI * (double)2.0F;
      var4.pzxYHeDsHbzjJ = (float)Math.cos(var5) * 0.6F;
      var4.DwdWEcEJbaGx = (float)Math.sin(var5) * 0.6F;
      var4.EgtQcoChEMomzbQ = var2;
      var4.CCjyA8uFn7uVnxU = var3;
      var4.dSZMEbmPa4vFk = this.f6127.nextFloat();
      this.f3763.add(var4);

      while(this.f3763.size() > 60) {
         this.f3763.remove(0);
      }

   }

   private String m0211(float var1, boolean var2) {
      String var3;
      if (this.f6971.m0946()) {
         float var4 = var1 / 2.0F;
         String var10000 = Math.abs(var4 - (float)Math.round(var4)) < 0.05F ? String.valueOf(Math.round(var4)) : String.format(Locale.ROOT, f6790, var4);
         var3 = var10000.makeConcatWithConstants<invokedynamic>(var10000);
      } else {
         var3 = !(var1 >= 10.0F) && !(Math.abs(var1 - (float)Math.round(var1)) < 0.05F) ? String.format(Locale.ROOT, f6790, var1) : String.valueOf(Math.round(var1));
      }

      return var2 ? var3.makeConcatWithConstants<invokedynamic>(var3) : var3;
   }

   public void m1804(class_332 var1, float var2) {
      float var3 = C0705.m0619();
      float var4 = this.f7254.m2298();
      Iterator var5 = this.f3763.iterator();

      while(var5.hasNext()) {
         com_sakura_ROOT.modules.C0841 var6 = (com_sakura_ROOT.modules.C0841)var5.next();
         var6.aJJpaMPNPGBEXEqWBU5bFSdL += var3;
         float var7 = var6.aJJpaMPNPGBEXEqWBU5bFSdL / var4;
         if (var7 >= 1.0F) {
            var5.remove();
         } else {
            double var8 = var6.edjyjUCPnryBvirpt6KZ3D;
            double var10 = var6.Dy8AXpH7WihCoEijMVTheqCz;
            double var12 = var6.HrwVa9Grcx8F9GR;
            float var14 = 1.0F;
            String var15 = (String)this.f8298.m1445();
            byte var16 = -1;
            switch (var15.hashCode()) {
               case 67973692:
                  if (var15.equals(f5085)) {
                     var16 = 0;
                  }
                  break;
               case 1995629224:
                  if (var15.equals(f7012)) {
                     var16 = 1;
                  }
            }

            switch (var16) {
               case 0:
                  var10 += (double)C0138.m0862(var7) * 0.9;
                  break;
               case 1:
                  var8 += (double)(var6.pzxYHeDsHbzjJ * var7);
                  var12 += (double)(var6.DwdWEcEJbaGx * var7);
                  var10 += Math.sin((double)Math.min(1.0F, var7 * 1.3F) * Math.PI) * 0.7 - (double)var7 * 0.3;
                  break;
               default:
                  var10 += (double)C0138.m0862(var7) * 0.45;
                  var14 = 1.0F + 0.7F * (1.0F - C0138.m0862(Math.min(1.0F, var7 / 0.18F)));
            }

            float[] var25 = C0687.m0659(var8, var10, var12);
            if (var25 != null) {
               float var26 = Math.max(0.45F, Math.min(1.5F, 7.0F / Math.max(0.5F, var25[2])));
               boolean var17 = !var6.CCjyA8uFn7uVnxU && var6.EgtQcoChEMomzbQ >= this.f5130.m2298();
               float var18 = this.f3367.m2298() * var26 * var14 * (var17 ? 1.3F : 1.0F);
               float var19 = var7 > 0.6F ? 1.0F - (var7 - 0.6F) / 0.4F : 1.0F;
               int var20 = var6.CCjyA8uFn7uVnxU ? -8519768 : (var17 ? this.f7724.m2586(var6.dSZMEbmPa4vFk) : this.f7525.m2586(var6.dSZMEbmPa4vFk));
               String var21 = this.m0211(var6.EgtQcoChEMomzbQ, var6.CCjyA8uFn7uVnxU);
               var1.method_51448().pushMatrix();
               var1.method_51448().translate(var25[0], var25[1]);
               var1.method_51448().scale(var18, var18);
               C1039.m2397(var19);
               float var22 = 9.0F;
               if (this.f8369.m0946()) {
                  float var23 = C1039.m2190(var21, var22, true) + 10.0F;
                  C1039.m2876(var1, -var23 / 2.0F, -7.5F, var23, 15.0F, 5.0F, -1341124588);
               } else {
                  C1039.m0363(var1, var21, 0.7F, 0.7F, var22, -1879048192, true);
               }

               C1039.m0363(var1, var21, 0.0F, 0.0F, var22, var20, true);
               C1039.m0792();
               var1.method_51448().popMatrix();
            }
         }
      }

   }

   static {
      f4299 = f5707[0];
      f0221 = f5707[1];
      f1567 = f5707[2];
      f3057 = f5707[3];
      f3439 = f5707[4];
      f8074 = f5707[5];
      f6223 = f5707[6];
      f1381 = f5707[7];
      f7316 = f5707[8];
      f5661 = f5707[9];
      f3037 = f5707[10];
      f0897 = f5707[11];
      f7753 = f5707[12];
      f8505 = f5707[13];
      f2483 = f5707[14];
      f5068 = f5707[15];
      f0156 = f5707[16];
      f1918 = f5707[17];
      f7150 = f5707[18];
      f0558 = f5707[19];
      f2161 = f5707[20];
      f5202 = new String[]{f4299, f0221, f1567, f3057, f3439, f8074, f6223, f1381, f7316, f5661, f3037, f0897, f7753, f8505, f2483, f5068, f0156, f1918, f7150, f0558, f2161};
      f1352 = f5202[0];
      f1298 = f5202[1];
      f7373 = f5202[2];
      f6851 = f5202[3];
      f5085 = f5202[4];
      f7012 = f5202[5];
      f2089 = f5202[6];
      f0750 = f5202[7];
      f7653 = f5202[8];
      f7350 = f5202[9];
      f6573 = f5202[10];
      f6596 = f5202[11];
      f1624 = f5202[12];
      f5217 = f5202[13];
      f2515 = f5202[14];
      f0869 = f5202[15];
      f1093 = f5202[16];
      f4011 = f5202[17];
      f6790 = f5202[18];
      f1016 = f5202[19];
      f1715 = f5202[20];
   }

   // $FF: synthetic method
   private static CallSite m3189(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f5202[var3] + var4;
   }

   // $FF: synthetic method
   private static int m0745(int var0) {
      return var0 ^ 597030261;
   }

   // $FF: synthetic method
   private static int m0263(int var0) {
      return var0 ^ 948311124;
   }

   // $FF: synthetic method
   private static int m3346(int var0) {
      return var0 ^ 1694693859;
   }
}
