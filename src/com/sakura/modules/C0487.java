package com.sakura.modules;

import com.sakura.gui.C0789;
import com.sakura.gui.C0922;
import com.sakura.internal.C0764;
import com.sakura.util.C0918;
import com.sakura.mixins.MixinMc_304;
import com.sakura.mixins.MixinMc_465;
import com.sakura.render.C0574;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1041;
import net.minecraft.class_11908;
import net.minecraft.class_1735;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_3675;
import net.minecraft.class_490;
import net.minecraft.class_746;
import net.minecraft.class_3675.class_307;
import org.lwjgl.glfw.GLFW;

public final class C0487 extends C0892 {
   private final C0918 f5215;
   private final C0918 f7779;
   private final C0922 f4067;
   private final double[] f3529;
   private final double[] f5010;
   private class_746 f6993;
   private class_1937 f0530;
   private class_490 f6411;
   private class_1735 f8276;
   private double f7239;
   private double f8338;
   private double f3544;
   private double f8401;
   private boolean f6593;
   private boolean f5959;
   private long f4400;
   private String f7927;
   // $FF: synthetic field
   private static final String[] f1464;
   // $FF: synthetic field
   private static final String f0306;
   // $FF: synthetic field
   private static final String f2078;
   // $FF: synthetic field
   private static final String f6952;
   // $FF: synthetic field
   private static final String f4637;
   // $FF: synthetic field
   private static final String f3683;
   // $FF: synthetic field
   private static final String f8345;
   // $FF: synthetic field
   private static final String f7401;
   // $FF: synthetic field
   private static final String f6562;
   // $FF: synthetic field
   private static final String f2996;
   // $FF: synthetic field
   private static final String f8288;
   // $FF: synthetic field
   private static final String f7184;
   // $FF: synthetic field
   private static final String f0742;
   // $FF: synthetic field
   private static final String f1507;
   // $FF: synthetic field
   private static final String f1984;
   // $FF: synthetic field
   private static final String f2454;
   // $FF: synthetic field
   private static final String f1189;
   // $FF: synthetic field
   private static final String f1586;
   // $FF: synthetic field
   private static final String f1268;
   // $FF: synthetic field
   private static final String f8133;
   // $FF: synthetic field
   private static final int f0418 = 1868230148;
   // $FF: synthetic field
   private static final int f6424 = -1948651281;
   // $FF: synthetic field
   private static final String[] f3231 = C0764.m1590("vKZiHOa16tySYk5MQclrrLkfEQ2qsKHqkUdWz+xy+FuZXH7WCU9vfmX4OSSdtNdaD3xfcpFvOxxFl7DqMefWcHXZID0QKHcw1cQBQ8bvtOop7x/WO2VFmpMvt8spJwkwC3bxave8NID2TfyfPsEUfSmtubNL2K3pl3xNDqPgcFNNaLhmpSAI0YJq/5ouMI1q56y7MufTdSRVvcgnqr7GhvUtqH5dS3KY43ZHI0XAA+VKu3NG8+GQLTeN+VkBXqPoLRdFXsVHApNEQ1/jCzcnMjy8+T7dzvyYjTX0/ioq194s8DvGuQ/TZo8w77FRuPmgRSHljBud3YGQnJsMG115yUlxAZ68KX9TtzN7T5mzVG28g3TL7FNZXx8ZWuaRTfr118SpMCM1AeAqwdVuesR+nrrrlR6XPiP69LWKzgqvrhUY9ub/38dwMT8YyrOdApMPgvsA4TW6kWAa8Og3fYCr2JJ3A7dfN8B5FcF+cS2mOY5xu3TyGCjmNEYlvhtP45ZPSWgZtB5idwaGSVjXT5ByRq/FACmsLtjheb400451c5ZqMXJ8YZZbRlU2t+3crXzdhfaNO+9d97+8WNICElj87JDv+vf5+37p8vLg6xnU/y3BvsQmEe3XFwlZEYQ0G/yMcCgbnrqRXDCkIisg12sH64kMRInw6xlAi1GItE0ylRzy8wI0VNaCyugtnEHFXLN9bFXUlhaaIi3K8UMZ+r8R1LSmkzIH+2vIHgh4H4DZJa3AnJO9fM6KsdhLllwRlIqsUjm3/Iyyucd6rv/nVxjKcyW0EYzHYbhrSyZjHicQn9oK+2f8TWP+e6rdxwVEkBKookhHMwNzFeKuyjunVmgKbExYSAP0Xvpd5MVFimLSh3W6Vap2KlybX+21+jUgPa7Sr51zW0sKpfQFGuivGLzbE11SETRkaABVkWydQRBRuapQlIK8wLDJtXzYmuALfu1fqnYIKQteGQg31cwkARIQNU/4mDeqdCZIvkYxdHCoHiRocA==");
   // $FF: synthetic field
   private static final String f6811;
   // $FF: synthetic field
   private static final String f2331;
   // $FF: synthetic field
   private static final String f4224;
   // $FF: synthetic field
   private static final String f5082;
   // $FF: synthetic field
   private static final String f2716;
   // $FF: synthetic field
   private static final String f6915;
   // $FF: synthetic field
   private static final String f7222;
   // $FF: synthetic field
   private static final String f3517;
   // $FF: synthetic field
   private static final String f1112;
   // $FF: synthetic field
   private static final String f7386;
   // $FF: synthetic field
   private static final String f3161;
   // $FF: synthetic field
   private static final String f0549;
   // $FF: synthetic field
   private static final String f7302;
   // $FF: synthetic field
   private static final String f0468;
   // $FF: synthetic field
   private static final String f0366;
   // $FF: synthetic field
   private static final String f5222;
   // $FF: synthetic field
   private static final String f4475;
   // $FF: synthetic field
   private static final String HdSECmekbsBR;
   // $FF: synthetic field
   private static final String f7860;

   public C0487() {
      super(f0306, f2078, C0574.s);
      this.f5215 = (C0918)this.m1867(new C0918(f6952, (double)250.0F, (double)150.0F, (double)600.0F, (double)25.0F, f4637));
      this.f7779 = (C0918)this.m1867(new C0918(f3683, (double)350.0F, (double)200.0F, (double)800.0F, (double)25.0F, f4637));
      this.f4067 = new C0922();
      this.f3529 = new double[1];
      this.f5010 = new double[1];
      this.f7927 = f8345;
   }

   private long m1297(float var1) {
      return (long)((double)var1 * (double)1000000.0F * ThreadLocalRandom.current().nextDouble(0.8, 1.2));
   }

   private boolean m3061() {
      class_3675.class_306 var1 = ((MixinMc_304)f2862.field_1690.field_1831).sakura$boundKey();
      return var1.method_1444() >= 0 && var1.method_1442() != class_307.field_1672;
   }

   private boolean m0064() {
      return this.f8276 != null && this.f8276.field_7871 == this.f6993.method_31548() && this.f8276.method_34266() >= 0 && this.f8276.method_34266() < 36 && this.f8276.method_7677().method_31574(class_1802.field_8288);
   }

   private void m0438() {
      GLFW.glfwGetCursorPos(f2862.method_22683().method_4490(), this.f3529, this.f5010);
   }

   private boolean m0666() {
      if (!this.f6593) {
         return false;
      } else {
         this.m0438();
         return Math.hypot(this.f3529[0] - this.f3544, this.f5010[0] - this.f8401) > (double)12.0F;
      }
   }

   private boolean m2896() {
      boolean var10000;
      label39: {
         if (this.m1868() && this.f6993 == f2862.field_1724 && this.f0530 == f2862.field_1687 && this.f6993 != null && f2862.field_1761 != null && f2862.method_1569() && this.f6993.field_7512 == this.f6993.field_7498 && this.f6993.field_7512.method_34255().method_7960()) {
            if (this.f6411 == null) {
               if (f2862.field_1755 == null) {
                  break label39;
               }
            } else if (f2862.field_1755 == this.f6411) {
               break label39;
            }
         }

         var10000 = false;
         return var10000;
      }

      var10000 = true;
      return var10000;
   }

   private void m2344(boolean var1, String var2) {
      class_490 var3 = this.f6411;
      this.f4067.m1857();
      this.f6993 = null;
      this.f0530 = null;
      this.f8276 = null;
      this.f6411 = null;
      this.f6593 = false;
      this.f5959 = false;
      this.f7927 = var2;
      this.f4400 = System.nanoTime() + 1000000000L;
      if (var1 && var3 != null && f2862.field_1755 == var3 && f2862.field_1724 != null && f2862.field_1724.field_7512.method_34255().method_7960()) {
         var3.method_25419();
      }

   }

   public void m0272() {
      if (this.f4067.m3199() && this.f6411 != null && f2862.field_1755 == this.f6411 && !this.f5959) {
         this.m2344(false, f7401);
      }

   }

   public void m1849() {
      long var1 = System.nanoTime();
      if (this.f4067.m3199()) {
         if (!this.m2896()) {
            this.m2344(false, f6562);
         } else if (this.m0666()) {
            this.m2344(false, f2996);
         } else {
            C0789 var11 = this.f4067.m2128();
            boolean var12 = var11 == C0789.CONFIRM || var11 == C0789.CLOSE_WAIT;
            if (var12 || this.m0064() && !this.f6993.method_6079().method_31574(class_1802.field_8288)) {
               switch (this.f4067.m2199(var1, this.f6993.method_6079().method_31574(class_1802.field_8288))) {
                  case OPEN:
                     this.f6411 = new class_490(this.f6993);
                     f2862.method_1507(this.f6411);
                     if (f2862.field_1755 != this.f6411) {
                        this.m2344(false, f6562);
                        return;
                     }

                     this.f7927 = f7184;
                     break;
                  case START_MOVE:
                     this.m0438();
                     this.f7239 = this.f3544 = this.f3529[0];
                     this.f8338 = this.f8401 = this.f5010[0];
                     this.f6593 = true;
                     this.f7927 = f0742;
                     break;
                  case HOVER:
                     this.m2825((double)1.0F);
                     ((MixinMc_465)this.f6411).sakura$focusedSlot(this.f8276);
                     this.f7927 = f1507;
                     break;
                  case SWAP:
                     if (!this.m3061()) {
                        this.m2344(true, f1984);
                        return;
                     }

                     class_3675.class_306 var13 = ((MixinMc_304)f2862.field_1690.field_1831).sakura$boundKey();
                     int var14 = var13.method_1442() == class_307.field_1668 ? var13.method_1444() : -1;
                     int var7 = var13.method_1442() == class_307.field_1671 ? var13.method_1444() : GLFW.glfwGetKeyScancode(var14);
                     ((MixinMc_465)this.f6411).sakura$focusedSlot(this.f8276);
                     this.f5959 = true;

                     try {
                        this.f6411.method_25404(new class_11908(var14, var7, 0));
                     } finally {
                        this.f5959 = false;
                     }

                     this.f7927 = f2454;
                     break;
                  case CLOSE:
                     this.m2344(true, f1189);
                     break;
                  case ABORT:
                     this.m2344(true, f1586);
               }

            } else {
               this.m2344(true, f8288);
            }
         }
      } else if (this.m1868() && f2862.field_1724 != null && f2862.field_1687 != null && f2862.field_1761 != null && f2862.field_1755 == null && f2862.method_1569() && var1 >= this.f4400 && !f2862.field_1724.method_6079().method_31574(class_1802.field_8288)) {
         class_746 var3 = f2862.field_1724;
         if (var3.field_7512 == var3.field_7498 && var3.field_7512.method_34255().method_7960()) {
            if (!this.m3061()) {
               this.f7927 = f1984;
            } else {
               class_1735 var4 = null;

               for(class_1735 var6 : var3.field_7498.field_7761) {
                  if (var6.field_7871 == var3.method_31548() && var6.method_34266() >= 0 && var6.method_34266() < 36 && var6.method_7677().method_31574(class_1802.field_8288)) {
                     var4 = var6;
                     break;
                  }
               }

               if (var4 == null) {
                  this.f7927 = f1268;
               } else {
                  this.f6993 = var3;
                  this.f0530 = f2862.field_1687;
                  this.f8276 = var4;
                  this.f4067.m2759(var1, this.m1297(this.f5215.m2298()), this.m1297(this.f5215.m2298()), this.m1297(this.f7779.m2298()), this.m1297(this.f5215.m2298()), this.m1297(this.f5215.m2298()));
                  this.f7927 = f8133;
               }
            }
         }
      }
   }

   private void m2825(double var1) {
      if (this.f6411 != null) {
         MixinMc_465 var3 = (MixinMc_465)this.f6411;
         class_1041 var4 = f2862.method_22683();
         double var5 = ((double)(var3.sakura$x() + this.f8276.field_7873) + (double)8.0F) * (double)var4.method_4480() / (double)var4.method_4486();
         double var7 = ((double)(var3.sakura$y() + this.f8276.field_7872) + (double)8.0F) * (double)var4.method_4507() / (double)var4.method_4502();
         double var9 = var1 * var1 * ((double)3.0F - (double)2.0F * var1);
         this.f3544 = this.f7239 + (var5 - this.f7239) * var9;
         this.f8401 = this.f8338 + (var7 - this.f8338) * var9;
         GLFW.glfwSetCursorPos(var4.method_4490(), this.f3544, this.f8401);
      }
   }

   public void m1611() {
      if (this.f4067.m3199()) {
         if (this.m2896() && !this.m0666()) {
            if (this.f4067.m2128() == C0789.MOVING && this.f6593) {
               this.m2825(this.f4067.m1149(System.nanoTime()));
            }

         } else {
            this.m2344(false, f6562);
         }
      }
   }

   public String m1624() {
      return this.f7927;
   }

   protected void m2067() {
      this.f4400 = 0L;
      this.f7927 = f8345;
   }

   protected void m0250() {
      this.m2344(true, f8345);
   }

   static {
      f6811 = f3231[0];
      f2331 = f3231[1];
      f4224 = f3231[2];
      f5082 = f3231[3];
      f2716 = f3231[4];
      f6915 = f3231[5];
      f7222 = f3231[6];
      f3517 = f3231[7];
      f1112 = f3231[8];
      f7386 = f3231[9];
      f3161 = f3231[10];
      f0549 = f3231[11];
      f7302 = f3231[12];
      f0468 = f3231[13];
      f0366 = f3231[14];
      f5222 = f3231[15];
      f4475 = f3231[16];
      HdSECmekbsBR = f3231[17];
      f7860 = f3231[18];
      f1464 = new String[]{f6811, f2331, f4224, f5082, f2716, f6915, f7222, f3517, f1112, f7386, f3161, f0549, f7302, f0468, f0366, f5222, f4475, HdSECmekbsBR, f7860};
      f0306 = f1464[0];
      f2078 = f1464[1];
      f6952 = f1464[2];
      f4637 = f1464[3];
      f3683 = f1464[4];
      f8345 = f1464[5];
      f7401 = f1464[6];
      f6562 = f1464[7];
      f2996 = f1464[8];
      f8288 = f1464[9];
      f7184 = f1464[10];
      f0742 = f1464[11];
      f1507 = f1464[12];
      f1984 = f1464[13];
      f2454 = f1464[14];
      f1189 = f1464[15];
      f1586 = f1464[16];
      f1268 = f1464[17];
      f8133 = f1464[18];
   }

   // $FF: synthetic method
   private static int m1192(int var0) {
      return var0 ^ -17510489;
   }

   // $FF: synthetic method
   private static int m0616(int var0) {
      return var0 ^ -1762641469;
   }
}
