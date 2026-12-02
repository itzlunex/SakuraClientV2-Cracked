package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0213;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1046;
import com.sakura.events.Events;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import java.util.Random;
import net.minecraft.class_332;

public class C0028 extends C0116 {
   private final C1046 f7914;
   private final C0365 f4275;
   private final C0918 f5669;
   private final C0918 f4600;
   private final C0365 f2087;
   private final C0702 f7769;
   private final C1046 f8366;
   private final C0365 f6764;
   private final C0918 f5960;
   private final C0702 f8081;
   private final C1046 f3226;
   private final C0365 f2076;
   private final C0918 f6893;
   private final C1046 f1151;
   private final C0365 f7052;
   private final C0918 f3902;
   private final C0918 f2530;
   private final C0138 f6364;
   private final C0138 f6357;
   private int f1818;
   private float f0087;
   private float[] f6885;
   private float[] f7479;
   private float[] f4701;
   // $FF: synthetic field
   private static final String[] f6432;
   // $FF: synthetic field
   private static final String f7502;
   // $FF: synthetic field
   private static final String f4512;
   // $FF: synthetic field
   private static final String f8186;
   // $FF: synthetic field
   private static final String f6004;
   // $FF: synthetic field
   private static final String f7752;
   // $FF: synthetic field
   private static final String f2179;
   // $FF: synthetic field
   private static final String f5077;
   // $FF: synthetic field
   private static final String f0458;
   // $FF: synthetic field
   private static final String f1370;
   // $FF: synthetic field
   private static final String f8206;
   // $FF: synthetic field
   private static final String f0739;
   // $FF: synthetic field
   private static final String f3043;
   // $FF: synthetic field
   private static final String f1135;
   // $FF: synthetic field
   private static final String f1727;
   // $FF: synthetic field
   private static final String f5541;
   // $FF: synthetic field
   private static final int f0953 = -445064202;
   // $FF: synthetic field
   private static final String[] f0511 = C0213.m2286("Hlj0E5QEFHF6oNtc+aEnUrLPhhc/pywPescWi4v9X5buL+XVYHnDHAtiToIkeIS+u3LlOB08AmZYFdJMF5zquro5brITWypproKg8j0OsiN37wbrgxNF4c6CMuxQxgmZHCFkpHvz4g86zCP00kY98O/VX6KWlwvxr6Ohr3FNjE00EWPijmO2Hm0MW3Y7vlAC/r3+bWukrrVhCVLg4Tt7L4ZMvh+Kb3Mqr95sbV5giK2dLKe177VLXEu2z4PNBZ3pAXxfDpmDcTFirD088M2CeV0ay2Zl/VcwqtElFPffDfnvhHbpglF4yz8zLAixEYs+zCfrJcy7WtVy9IrNxP9NVerkuLaULWuCfLQYQliw0EdgiIeP2vN3pgQ4liYVyfqj7YEBkp9dVQo1aFBK7jG+0OWoJa3+6KogcL9QtGMtIYuLtb/cxM1Uu7utVKYMlR1+OuoLmZhi5ypYzBD/VATNQw5VdAOQAkDgCYtYhhoP32qvDosP/k6zM9otV9CTpdKXERRUN/GdeSCbu/FNY2XjzrwyFh1NOxkrq1UC3G5wjAEYg71ULlu/pQl8PTm3AX1/KIntBrq3");
   // $FF: synthetic field
   private static final String f2409;
   // $FF: synthetic field
   private static final String f3082;
   // $FF: synthetic field
   private static final String f4721;
   // $FF: synthetic field
   private static final String f4154;
   // $FF: synthetic field
   private static final String f2568;
   // $FF: synthetic field
   private static final String f7392;
   // $FF: synthetic field
   private static final String sHBXPCXeKjze;
   // $FF: synthetic field
   private static final String f8447;
   // $FF: synthetic field
   private static final String JQFaWXNDtsaa;
   // $FF: synthetic field
   private static final String f1659;
   // $FF: synthetic field
   private static final String f0873;
   // $FF: synthetic field
   private static final String f7527;
   // $FF: synthetic field
   private static final String f3327;
   // $FF: synthetic field
   private static final String f2467;
   // $FF: synthetic field
   private static final String f1838;

   public C0028() {
      super(f7502, f4512, C0418.d, C0574.B);
      this.f7914 = (C1046)this.m1867(new C1046(f8186));
      this.f4275 = (C0365)this.f7914.m1867(new C0365(f6004, true));
      this.f5669 = (C0918)this.f7914.m1867(new C0918(f7752, 0.16, 0.04, 0.4, 0.01));
      this.f4600 = (C0918)this.f7914.m1867(new C0918(f2179, 0.3, 0.05, (double)1.0F, 0.05));
      this.f2087 = (C0365)this.f7914.m1867(new C0365(f5077, true));
      this.f7769 = (C0702)this.f7914.m1867(new C0702(f0458, -4608513, true));
      this.f8366 = (C1046)this.m1867(new C1046(f1370));
      this.f6764 = (C0365)this.f8366.m1867(new C0365(f6004, true));
      this.f5960 = (C0918)this.f8366.m1867(new C0918(f2179, 0.55, 0.1, (double)1.0F, 0.05));
      this.f8081 = (C0702)this.f8366.m1867(new C0702(f0458, -52408, false));
      this.f3226 = (C1046)this.m1867(new C1046(f8206));
      this.f2076 = (C0365)this.f3226.m1867(new C0365(f6004, true));
      this.f6893 = (C0918)this.f3226.m1867(new C0918(f0739, (double)6.0F, (double)1.0F, (double)14.0F, (double)1.0F));
      this.f1151 = (C1046)this.m1867(new C1046(f3043));
      this.f7052 = (C0365)this.f1151.m1867(new C0365(f6004, true));
      this.f3902 = (C0918)this.f1151.m1867(new C0918(f1135, (double)6.5F, (double)3.0F, (double)20.0F, (double)0.5F, f1727));
      this.f2530 = (C0918)this.f1151.m1867(new C0918(f5541, (double)28.0F, (double)6.0F, (double)80.0F, (double)1.0F));
      this.f6364 = new C0138(0.0F, 4.0F);
      this.f6357 = new C0138(0.0F, 5.0F);
      this.f6885 = new float[0];
      this.f7479 = new float[0];
      this.f4701 = new float[0];
   }

   public boolean m1649() {
      return false;
   }

   public void m1252() {
      if (f2862.field_1724 != null) {
         int var1 = f2862.field_1724.field_6235;
         if (this.f6764.m0946() && var1 > this.f1818 && var1 >= f2862.field_1724.field_6254 - 1) {
            this.f0087 = 1.0F;
            this.f6364.m1337(1.0F);
         }

         this.f1818 = var1;
      }
   }

   public void m1804(class_332 var1, float var2) {
      if (f2862.field_1724 != null) {
         float var3 = (float)f2862.method_22683().method_4486();
         float var4 = (float)f2862.method_22683().method_4502();
         float var5 = C0705.m2298();
         if (this.f4275.m0946()) {
            float var6 = this.f2087.m0946() ? 0.75F + 0.25F * (float)Math.sin((double)var5 * 1.6) : 1.0F;
            float var7 = this.f4600.m2298() * var6;
            m1920(var1, var3, var4, this.f5669.m2298(), this.f7769.m2586(0.0F), this.f7769.m2586(0.25F), this.f7769.m2586(0.5F), this.f7769.m2586(0.75F), var7);
         }

         if (this.f6764.m0946()) {
            this.f0087 = this.f6364.m0264(0.0F);
            if (this.f0087 > 0.01F) {
               int var13 = this.f8081.m0222();
               m1920(var1, var3, var4, 0.22F, var13, var13, var13, var13, this.f0087 * this.f5960.m2298());
            }
         }

         if (this.f2076.m0946() && f2862.field_1724.method_5805()) {
            float var14 = f2862.field_1724.method_6032();
            if (var14 <= this.f6893.m2298()) {
               float var16 = 1.0F - var14 / Math.max(1.0F, this.f6893.m2298());
               float var8 = (float)Math.pow(Math.max((double)0.0F, Math.sin((double)(var5 * (4.0F + var16 * 3.0F)))), (double)4.0F);
               int var9 = -54724;
               m1920(var1, var3, var4, 0.18F + 0.08F * var16, var9, var9, var9, var9, (0.18F + 0.35F * var16) * (0.5F + 0.5F * var8));
            }
         }

         if (this.f7052.m0946()) {
            double var15 = f2862.field_1724.method_23317() - f2862.field_1724.field_6014;
            double var17 = f2862.field_1724.method_23321() - f2862.field_1724.field_5969;
            float var10 = (float)Math.sqrt(var15 * var15 + var17 * var17) * 20.0F;
            float var11 = C0138.m3138((var10 - this.f3902.m2298()) / 4.0F);
            float var12 = this.f6357.m0264(var11);
            if (var12 > 0.01F) {
               this.m1758(var1, var3, var4, var12, var5);
            }
         }

      }
   }

   private static void m1920(class_332 var0, float var1, float var2, float var3, int var4, int var5, int var6, int var7, float var8) {
      float var9 = var2 * var3;
      float var10 = var1 * var3 * 0.75F;
      C1039.m2916(var0, 0.0F, 0.0F, var1, var9, 0.0F, C0067.m0399(var4, var8), C0067.m2644(var4, 0));
      C1039.m2916(var0, 0.0F, var2 - var9, var1, var9, 0.0F, C0067.m2644(var6, 0), C0067.m0399(var6, var8));
      C1039.m1211(var0, 0.0F, 0.0F, var10, var2, 0.0F, C0067.m0399(var7, var8), C0067.m2644(var7, 0));
      C1039.m1211(var0, var1 - var10, 0.0F, var10, var2, 0.0F, C0067.m2644(var5, 0), C0067.m0399(var5, var8));
   }

   private void m1758(class_332 var1, float var2, float var3, float var4, float var5) {
      int var6 = this.f2530.m1886();
      if (this.f6885.length != var6) {
         Random var7 = new Random(77L);
         this.f6885 = new float[var6];
         this.f7479 = new float[var6];
         this.f4701 = new float[var6];

         for(int var8 = 0; var8 < var6; ++var8) {
            this.f6885[var8] = (float)((double)var7.nextFloat() * Math.PI * (double)2.0F);
            this.f7479[var8] = var7.nextFloat();
            this.f4701[var8] = 0.5F + var7.nextFloat() * 0.8F;
         }
      }

      float var16 = var2 / 2.0F;
      float var17 = var3 / 2.0F;
      float var9 = (float)Math.sqrt((double)(var16 * var16 + var17 * var17));
      int var10 = C0067.m0957(-1, Events.m1148().m0222(), 0.35F);

      for(int var11 = 0; var11 < var6; ++var11) {
         float var12 = (this.f7479[var11] + var5 * (1.6F + this.f4701[var11])) % 1.0F;
         float var13 = var9 * (1.05F - var12 * 0.45F);
         float var14 = var9 * 0.22F * this.f4701[var11];
         float var15 = var4 * (float)Math.sin((double)var12 * Math.PI) * 0.55F;
         if (!(var15 < 0.01F)) {
            var1.method_51448().pushMatrix();
            var1.method_51448().translate(var16, var17);
            var1.method_51448().rotate(this.f6885[var11]);
            C1039.m1211(var1, var13 - var14, -0.6F, var14, 1.2F, 0.6F, C0067.m2644(var10, 0), C0067.m0399(var10, var15));
            var1.method_51448().popMatrix();
         }
      }

   }

   static {
      f2409 = f0511[0];
      f3082 = f0511[1];
      f4721 = f0511[2];
      f4154 = f0511[3];
      f2568 = f0511[4];
      f7392 = f0511[5];
      sHBXPCXeKjze = f0511[6];
      f8447 = f0511[7];
      JQFaWXNDtsaa = f0511[8];
      f1659 = f0511[9];
      f0873 = f0511[10];
      f7527 = f0511[11];
      f3327 = f0511[12];
      f2467 = f0511[13];
      f1838 = f0511[14];
      f6432 = new String[]{f2409, f3082, f4721, f4154, f2568, f7392, sHBXPCXeKjze, f8447, JQFaWXNDtsaa, f1659, f0873, f7527, f3327, f2467, f1838};
      f7502 = f6432[0];
      f4512 = f6432[1];
      f8186 = f6432[2];
      f6004 = f6432[3];
      f7752 = f6432[4];
      f2179 = f6432[5];
      f5077 = f6432[6];
      f0458 = f6432[7];
      f1370 = f6432[8];
      f8206 = f6432[9];
      f0739 = f6432[10];
      f3043 = f6432[11];
      f1135 = f6432[12];
      f1727 = f6432[13];
      f5541 = f6432[14];
   }

   // $FF: synthetic method
   private static int m3254(int var0) {
      return var0 ^ 965912612;
   }
}
