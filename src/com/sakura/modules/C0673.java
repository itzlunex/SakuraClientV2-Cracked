package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0617;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1676;
import net.minecraft.class_238;
import net.minecraft.class_243;

public class C0673 extends C0914 {
   private final C0918 f6918;
   private final C0918 f6200;
   private final C0918 f5952;
   private final C0365 f7975;
   private final C0702 f3986;
   private final Map f1673;
   // $FF: synthetic field
   private static final String[] f7996;
   // $FF: synthetic field
   private static final String f4846;
   // $FF: synthetic field
   private static final String f8383;
   // $FF: synthetic field
   private static final String muytkwkkznMvPjaQSkh;
   // $FF: synthetic field
   private static final String f8427;
   // $FF: synthetic field
   private static final String f0447;
   // $FF: synthetic field
   private static final String f0277;
   // $FF: synthetic field
   private static final String f0075;
   // $FF: synthetic field
   private static final String f0901;
   // $FF: synthetic field
   private static final int f4652 = -1938034288;
   // $FF: synthetic field
   private static final String[] f6477 = C0617.m0802("6e/usX8IC2Gl+RLERh8XOJ+VPBq/hQwF3Rtgsf1zTNApvSSdR+GGu8FyZyeRcfuhRC1njD4OvrWMpfKaisA6eb844lhFNaEbveeGwpklIrEb/WIRmT69fO66AQdcqPXs9j35L2DkZkUonsTP0ABrzVpkbHlg6FIBbNqHPklhnH4vf3sdUkMcmcb9zBBIetj+CkVTgn9AUgHrWzDwFnv0nBU8qK9O7Jc6MxhPQy466DJgNw+v2Fp88IiH/LzqLWWN4pCh9spxE5uruVf6/XbspDmd1atChNF9HWMyaxn/dBpLxquBrj4=");
   // $FF: synthetic field
   private static final String f1989;
   // $FF: synthetic field
   private static final String f6243;
   // $FF: synthetic field
   private static final String f1215;
   // $FF: synthetic field
   private static final String f4833;
   // $FF: synthetic field
   private static final String f4921;
   // $FF: synthetic field
   private static final String f2790;
   // $FF: synthetic field
   private static final String f0855;
   // $FF: synthetic field
   private static final String f7644;

   public C0673() {
      super(f4846, f8383, C0418.a, C0574.z);
      this.f6918 = (C0918)this.m1867(new C0918(muytkwkkznMvPjaQSkh, 0.6, 0.2, (double)2.0F, 0.1, f8427));
      this.f6200 = (C0918)this.m1867(new C0918(f0447, (double)0.25F, 0.05, (double)1.0F, 0.05));
      this.f5952 = (C0918)this.m1867(new C0918(f0277, (double)30.0F, (double)5.0F, (double)60.0F, (double)1.0F));
      this.f7975 = (C0365)this.m1867(new C0365(f0075, true));
      this.f3986 = (C0702)this.m1867(new C0702(f0901, -4608513, true));
      this.f1673 = new LinkedHashMap();
   }

   protected void m0250() {
      this.f1673.clear();
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null && f2862.field_1687 != null) {
         double var3 = C0705.m1166();
         float var5 = this.f6918.m2298();
         double var6 = f2862.field_1724.method_23317();
         double var8 = f2862.field_1724.method_23318();
         double var10 = f2862.field_1724.method_23321();
         double var12 = (double)96.0F;
         List var14 = f2862.field_1687.method_8390(class_1676.class, new class_238(var6 - var12, var8 - var12, var10 - var12, var6 + var12, var8 + var12, var10 + var12), (var0) -> !var0.method_31481());
         Iterator var15 = var14.iterator();

         while(true) {
            class_1676 var16;
            Object var17;
            while(true) {
               if (!var15.hasNext()) {
                  var15 = this.f1673.entrySet().iterator();

                  while(var15.hasNext()) {
                     Map.Entry var31 = (Map.Entry)var15.next();
                     class_1297 var32 = f2862.field_1687.method_8469((Integer)var31.getKey());
                     Deque var33 = (Deque)var31.getValue();
                     if (var32 != null && !var32.method_31481()) {
                        while(!var33.isEmpty() && var3 - ((com_sakura_ROOT.modules.wkygiSjiFgdkmRZPSNGkcHZ)var33.peekFirst()).TotyxbLcGUVDJU5z2PW8zRNC > (double)var5) {
                           var33.pollFirst();
                        }

                        if (var33.isEmpty()) {
                           var15.remove();
                        } else if (var33.size() >= 2) {
                           ArrayList var34 = new ArrayList(var33);
                           int var35 = var34.size();
                           double[] var21 = new double[var35];
                           double[] var22 = new double[var35];
                           double[] var23 = new double[var35];
                           float[] var24 = new float[var35];
                           int[] var25 = new int[var35];
                           int var26 = this.f3986.m2586((float)((Integer)var31.getKey() % 8) * 0.2F);

                           for(int var27 = 0; var27 < var35; ++var27) {
                              com_sakura_ROOT.modules.wkygiSjiFgdkmRZPSNGkcHZ var28 = (com_sakura_ROOT.modules.wkygiSjiFgdkmRZPSNGkcHZ)var34.get(var27);
                              var21[var27] = var28.NKSAUG9XeJ7mgQeNYQJrKbq;
                              var22[var27] = var28.VgK7WzdSuRo2C;
                              var23[var27] = var28.nCnYwbyFAvmS3T9sfTa;
                              float var29 = (float)var27 / (float)(var35 - 1);
                              var24[var27] = this.f6200.m2298() * (0.15F + 0.85F * var29);
                              var25[var27] = C0067.m0399(var26, var29 * var29);
                           }

                           C0327.m2274(var21, var22, var23, var35, var24, var25, C0760.a);
                           if (this.f7975.m0946()) {
                              com_sakura_ROOT.modules.wkygiSjiFgdkmRZPSNGkcHZ var36 = (com_sakura_ROOT.modules.wkygiSjiFgdkmRZPSNGkcHZ)var34.get(var35 - 1);
                              C0327.m1911(C0760.a, var36.NKSAUG9XeJ7mgQeNYQJrKbq, var36.VgK7WzdSuRo2C, var36.nCnYwbyFAvmS3T9sfTa, this.f6200.m2298() * 3.0F, 0.0F, C0067.m0399(var26, 0.5F), true);
                           }
                        }
                     } else {
                        var15.remove();
                     }
                  }

                  return;
               }

               var16 = (class_1676)var15.next();
               var17 = (Deque)this.f1673.get(var16.method_5628());
               if (var17 != null) {
                  break;
               }

               if (this.f1673.size() < Math.max(1, this.f5952.m1886()) && !(var16.method_18798().method_1027() < 0.001)) {
                  var17 = new ArrayDeque();
                  this.f1673.put(var16.method_5628(), var17);
                  break;
               }
            }

            class_243 var18 = var16.method_30950(var2);
            com_sakura_ROOT.modules.wkygiSjiFgdkmRZPSNGkcHZ var19 = (com_sakura_ROOT.modules.wkygiSjiFgdkmRZPSNGkcHZ)((Deque)var17).peekLast();
            if (var19 == null || (var18.field_1352 - var19.NKSAUG9XeJ7mgQeNYQJrKbq) * (var18.field_1352 - var19.NKSAUG9XeJ7mgQeNYQJrKbq) + (var18.field_1351 - var19.VgK7WzdSuRo2C) * (var18.field_1351 - var19.VgK7WzdSuRo2C) + (var18.field_1350 - var19.nCnYwbyFAvmS3T9sfTa) * (var18.field_1350 - var19.nCnYwbyFAvmS3T9sfTa) > 0.0025) {
               com_sakura_ROOT.modules.wkygiSjiFgdkmRZPSNGkcHZ var20 = new com_sakura_ROOT.modules.wkygiSjiFgdkmRZPSNGkcHZ();
               var20.NKSAUG9XeJ7mgQeNYQJrKbq = var18.field_1352;
               var20.VgK7WzdSuRo2C = var18.field_1351;
               var20.nCnYwbyFAvmS3T9sfTa = var18.field_1350;
               var20.TotyxbLcGUVDJU5z2PW8zRNC = var3;
               ((Deque)var17).addLast(var20);
            }

            while(((Deque)var17).size() > 40) {
               ((Deque)var17).pollFirst();
            }
         }
      }
   }

   static {
      f1989 = f6477[0];
      f6243 = f6477[1];
      f1215 = f6477[2];
      f4833 = f6477[3];
      f4921 = f6477[4];
      f2790 = f6477[5];
      f0855 = f6477[6];
      f7644 = f6477[7];
      f7996 = new String[]{f1989, f6243, f1215, f4833, f4921, f2790, f0855, f7644};
      f4846 = f7996[0];
      f8383 = f7996[1];
      muytkwkkznMvPjaQSkh = f7996[2];
      f8427 = f7996[3];
      f0447 = f7996[4];
      f0277 = f7996[5];
      f0075 = f7996[6];
      f0901 = f7996[7];
   }

   // $FF: synthetic method
   private static int m2154(int var0) {
      return var0 ^ -523206501;
   }
}
