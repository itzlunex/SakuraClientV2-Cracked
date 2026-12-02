package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0705;
import com.sakura.internal.WSJNrAUQcdtDJRG;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;

public class C0146 extends C0372 {
   private final C1004 f3030;
   private final C0918 f5993;
   private final C0918 f6735;
   private final C0918 f5424;
   private final C0365 f5262;
   private final C0702 f5203;
   private final List f1646;
   private final Map f8028;
   // $FF: synthetic field
   private static final String[] f4639;
   // $FF: synthetic field
   private static final String f1627;
   // $FF: synthetic field
   private static final String f7619;
   // $FF: synthetic field
   private static final String f0902;
   // $FF: synthetic field
   private static final String f1854;
   // $FF: synthetic field
   private static final String f2982;
   // $FF: synthetic field
   private static final String f7172;
   // $FF: synthetic field
   private static final String f8053;
   // $FF: synthetic field
   private static final String f8194;
   // $FF: synthetic field
   private static final String f2905;
   // $FF: synthetic field
   private static final String f2618;
   // $FF: synthetic field
   private static final String f1297;
   // $FF: synthetic field
   private static final String f0016;
   // $FF: synthetic field
   private static final String f7125;
   // $FF: synthetic field
   private static final String f0056;
   // $FF: synthetic field
   private static final int f6141 = -126597040;
   // $FF: synthetic field
   private static final int f2317 = -280773311;
   // $FF: synthetic field
   private static final int f2157 = 1380162524;
   // $FF: synthetic field
   private static final String[] f0471 = WSJNrAUQcdtDJRG.m0726("4MDyG98glvS29gsQ6BcFhcZxq3zMFL/qdpsxvml0nxBdeM+dYa9WOwJayLOqoNmKgLhkK783kmXnVwesYQ3UmxpCRFBK2cjmSaHq9TWXBqXTUUWNz/xhbH7g1hsRCa1+OhZiUpnbzjeJeX7IvdT60sJXh2q7qYfCX27YzJWH+tyoUpIJLy5QvcSw8hJ2rlhz4G1fZAYLcdPrwam5JEaxA66H3L8s/wRWKbQtkJ+kAMdNIZ3kZuxp/4WcxeQK90Ouvv+bPOB2iGgej5sRRUC3T7VI3uog/b/y7wH7hjsw57d7lpzRr4eWKpjQ/J22riPTIqG/SQSKNQqQgPS/PE26CWBF5xZ473iQu3pAdRjsikcd21M/hsCKzoDhI7IyfB+PCQ3VlSa03JPcrIu3f6DOHDovRIGzTRd8lQgou0dvJtSE8m10FIS8IOfcKuDHZw==");
   // $FF: synthetic field
   private static final String f6391;
   // $FF: synthetic field
   private static final String f7905;
   // $FF: synthetic field
   private static final String f3484;
   // $FF: synthetic field
   private static final String f7376;
   // $FF: synthetic field
   private static final String f4284;
   // $FF: synthetic field
   private static final String f7424;
   // $FF: synthetic field
   private static final String f5178;
   // $FF: synthetic field
   private static final String f6366;
   // $FF: synthetic field
   private static final String f1087;
   // $FF: synthetic field
   private static final String f2269;
   // $FF: synthetic field
   private static final String f4588;
   // $FF: synthetic field
   private static final String f2248;
   // $FF: synthetic field
   private static final String f7241;
   // $FF: synthetic field
   private static final String f4340;

   public C0146() {
      super(f1627, f7619, C0418.a, C0574.A);
      this.f3030 = (C1004)this.m1867(new C1004(f0902, f1854, new String[]{f1854, f2982, f7172, f8053, f8194}));
      this.f5993 = (C0918)this.m1867(new C0918(f2905, (double)1.25F, 0.3, (double)3.0F, 0.05));
      this.f6735 = (C0918)this.m1867(new C0918(f2618, 1.3, 0.3, (double)3.0F, 0.1));
      this.f5424 = (C0918)this.m1867(new C0918(f1297, 1.2, 0.3, (double)3.0F, 0.1, f0016));
      this.f5262 = (C0365)this.m1867(new C0365(f7125, true));
      this.f5203 = (C0702)this.m1867(new C0702(f0056, -4608513, true));
      this.f1646 = new ArrayList();
      this.f8028 = new HashMap();
   }

   protected void m0250() {
      this.f1646.clear();
      this.f8028.clear();
   }

   public void m1252() {
      if (f2862.field_1687 != null) {
         for(class_1657 var2 : f2862.field_1687.method_18456()) {
            if (var2 == f2862.field_1724 || this.f5262.m0946() && !(var2.method_5858(f2862.field_1724) > (double)4096.0F)) {
               boolean var3 = var2.method_24828();
               Boolean var4 = (Boolean)this.f8028.put(var2.method_5628(), var3);
               if (var4 != null && var4 && !var3 && var2.method_18798().field_1351 > 0.1 && !var2.method_7325()) {
                  this.f1646.add(new com_sakura_ROOT.modules.C0167(var2.method_23317(), var2.method_23318(), var2.method_23321(), C0705.m1166()));
               }
            }
         }

         if (this.f8028.size() > 256) {
            this.f8028.clear();
         }

      }
   }

   public void m0925(WorldRenderContext var1, float var2) {
      double var3 = C0705.m1166();
      float var5 = this.f5424.m2298();
      float var6 = this.f6735.m2298();
      Iterator var7 = this.f1646.iterator();

      while(var7.hasNext()) {
         com_sakura_ROOT.modules.C0167 var8 = (com_sakura_ROOT.modules.C0167)var7.next();
         float var9 = (float)((var3 - var8.m1166()) / (double)var5);
         if (var9 >= 1.0F) {
            var7.remove();
         } else {
            float var10 = C0138.m0862(var9);
            float var11 = 1.0F - C0138.m3083(var9);
            float var12 = this.f5993.m2298() * (0.25F + 0.75F * var10);
            int var13 = this.f5203.m2586(var9 * 0.4F);
            double var14 = var8.m2402() + 0.03;
            String var16 = (String)this.f3030.m1445();
            byte var17 = -1;
            switch (var16.hashCode()) {
               case -1846959536:
                  if (var16.equals(f7172)) {
                     var17 = 2;
                  }
                  break;
               case -347056906:
                  if (var16.equals(f8194)) {
                     var17 = 3;
                  }
                  break;
               case 2582602:
                  if (var16.equals(f8053)) {
                     var17 = 0;
                  }
                  break;
               case 2052876273:
                  if (var16.equals(f2982)) {
                     var17 = 1;
                  }
            }

            switch (var17) {
               case 0:
                  C0327.m2879(C0760.j, var8.m2293(), var14, var8.m3112(), var12 * 2.6F, var9 * 3.0F, C0067.m0399(var13, var11), true);
                  break;
               case 1:
                  this.m3293(var8, var14, var12, var6, var13, var11);
                  float var22 = Math.max(0.0F, (var9 - 0.15F) / 0.85F);
                  if (var22 > 0.0F) {
                     float var24 = this.f5993.m2298() * (0.15F + 0.55F * C0138.m0862(var22));
                     this.m3293(var8, var14 + 0.002, var24, var6 * 0.8F, this.f5203.m2586(0.5F), 1.0F - C0138.m3083(var22));
                  }
                  break;
               case 2:
                  for(int var21 = 0; var21 < 3; ++var21) {
                     float var23 = (var9 - (float)var21 * 0.16F) / (1.0F - (float)var21 * 0.16F);
                     if (!(var23 <= 0.0F) && !(var23 >= 1.0F)) {
                        float var20 = this.f5993.m2298() * (0.15F + 0.85F * C0138.m0862(var23)) * (1.0F - (float)var21 * 0.12F);
                        this.m3293(var8, var14 + (double)var21 * 0.001, var20, var6 * (1.0F - (float)var21 * 0.2F), this.f5203.m2586(var9 * 0.4F + (float)var21 * 0.2F), 1.0F - C0138.m3083(var23));
                     }
                  }
                  break;
               case 3:
                  this.m3293(var8, var14, var12, var6, var13, var11);

                  for(int var18 = 0; var18 < 8; ++var18) {
                     double var19 = (double)(var9 * 2.0F) + (double)var18 * Math.PI / (double)4.0F;
                     C0327.m1911(C0760.l, var8.m2293() + Math.cos(var19) * (double)var12, var14 + 0.1 + (double)var10 * (double)0.25F, var8.m3112() + Math.sin(var19) * (double)var12, 0.28F * var11, 0.0F, C0067.m0399(C0067.m0957(var13, -1, 0.4F), var11), true);
                  }
                  break;
               default:
                  this.m3293(var8, var14, var12, var6, var13, var11);
            }
         }
      }

   }

   private void m3293(com_sakura_ROOT.modules.C0167 var1, double var2, float var4, float var5, int var6, float var7) {
      C0327.m0090(var1.m2293(), var2, var1.m3112(), var4, 0.55F * var5, C0067.m0399(var6, var7 * 0.65F), C0760.a, 0.0F);
      C0327.m0090(var1.m2293(), var2 + 0.001, var1.m3112(), var4, 0.2F * var5, C0067.m0399(C0067.m0957(var6, -1, 0.6F), var7), C0760.b, 0.0F);
   }

   static {
      f6391 = f0471[0];
      f7905 = f0471[1];
      f3484 = f0471[2];
      f7376 = f0471[3];
      f4284 = f0471[4];
      f7424 = f0471[5];
      f5178 = f0471[6];
      f6366 = f0471[7];
      f1087 = f0471[8];
      f2269 = f0471[9];
      f4588 = f0471[10];
      f2248 = f0471[11];
      f7241 = f0471[12];
      f4340 = f0471[13];
      f4639 = new String[]{f6391, f7905, f3484, f7376, f4284, f7424, f5178, f6366, f1087, f2269, f4588, f2248, f7241, f4340};
      f1627 = f4639[0];
      f7619 = f4639[1];
      f0902 = f4639[2];
      f1854 = f4639[3];
      f2982 = f4639[4];
      f7172 = f4639[5];
      f8053 = f4639[6];
      f8194 = f4639[7];
      f2905 = f4639[8];
      f2618 = f4639[9];
      f1297 = f4639[10];
      f0016 = f4639[11];
      f7125 = f4639[12];
      f0056 = f4639[13];
   }

   // $FF: synthetic method
   private static int m0576(int var0) {
      return var0 ^ 828595462;
   }

   // $FF: synthetic method
   private static int m0468(int var0) {
      return var0 ^ -787457375;
   }

   // $FF: synthetic method
   private static int m0540(int var0) {
      return var0 ^ -609263757;
   }
}
