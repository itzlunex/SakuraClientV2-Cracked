package com.sakura.modules;

import com.sakura.internal.C0410;
import com.sakura.util.C0918;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;

public abstract class C0776 extends C0326 {
   protected final C0918 f6668;
   private final C0918 f2207;
   protected final Map f3362;
   private final ArrayDeque f5973;
   private final Set f6497;
   private class_1937 f2628;
   private com_sakura_ROOT.modules.C1019 f1750;
   private int f2457;
   // $FF: synthetic field
   private static final String[] f5354;
   // $FF: synthetic field
   private static final String f6534;
   // $FF: synthetic field
   private static final String f5004;
   // $FF: synthetic field
   private static final int f6828 = -222677729;
   // $FF: synthetic field
   private static final int f2756 = 1148205937;
   // $FF: synthetic field
   private static final String[] f1755 = C0410.m0658("nEvlcKvAnW2AU5vlUgMVX4HLYk0gqN/vsiJyBqTKLJOs7PFtr2r9jPvrRNn3yttR1m6ritNWF/O3gqFGwmUZZ2z9PjxPQmMP/b8mMcWXgFLN1cVI");
   // $FF: synthetic field
   private static final String f8046;
   // $FF: synthetic field
   private static final String f1469;

   protected C0776(String var1, String var2) {
      this(var1, var2, true);
   }

   protected C0776(String var1, String var2, boolean var3) {
      super(var1, var2);
      this.f3362 = new LinkedHashMap();
      this.f5973 = new ArrayDeque();
      this.f6497 = new HashSet();
      C0918 var4 = new C0918(f6534, (double)12.0F, (double)2.0F, (double)24.0F, (double)1.0F);
      C0918 var5 = new C0918(f5004, (double)8192.0F, (double)1024.0F, (double)32768.0F, (double)1024.0F);
      this.f6668 = var3 ? (C0918)this.m1867(var4) : var4;
      this.f2207 = var3 ? (C0918)this.m1867(var5) : var5;
   }

   protected int m0944() {
      return Math.min(24, Math.min(Math.round(this.f6668.m2298()), f2862.field_1690.method_38521() + 3));
   }

   protected abstract Object m2901();

   protected abstract boolean m0636(class_2680 var1);

   protected abstract void m1137(Object var1, class_2338 var2, class_2680 var3);

   protected void m3198(Object var1, class_2818 var2, int var3, int var4) {
   }

   protected boolean m0611() {
      return false;
   }

   protected void m1969(long var1, Object var3) {
      this.f3362.put(var1, var3);
   }

   protected void m0477() {
   }

   protected void m1023() {
   }

   protected void m0104() {
      this.f3362.clear();
      this.f5973.clear();
      this.f6497.clear();
      this.f1750 = null;
      this.f2457 = 0;
      this.m0477();
   }

   public void m2380(int var1, int var2) {
      if (this.m1868() && f2862.field_1687 != null && f2862.field_1687.method_8393(var1, var2)) {
         long var3 = class_1923.method_8331(var1, var2);
         if (this.f6497.add(var3)) {
            this.f5973.addLast(var3);
         }
      }

   }

   public void m0549(class_2338 var1, class_2680 var2) {
      this.m2380(var1.method_10263() >> 4, var1.method_10260() >> 4);
   }

   private void m1520() {
      int var1 = this.m0944();
      int var2 = f2862.field_1724.method_31476().field_9181;
      int var3 = f2862.field_1724.method_31476().field_9180;
      this.f3362.keySet().removeIf((var3x) -> !f2862.field_1687.method_8393(class_1923.method_8325(var3x), class_1923.method_8332(var3x)) || Math.abs(class_1923.method_8325(var3x) - var2) > var1 || Math.abs(class_1923.method_8332(var3x) - var3) > var1);

      for(int var4 = 0; var4 <= var1; ++var4) {
         for(int var5 = -var4; var5 <= var4; ++var5) {
            for(int var6 = -var4; var6 <= var4; ++var6) {
               if (Math.max(Math.abs(var5), Math.abs(var6)) == var4) {
                  this.m2380(var2 + var5, var3 + var6);
               }
            }
         }
      }

   }

   public final void m1849() {
      if (this.m1868()) {
         if (this.f2628 != f2862.field_1687) {
            this.m0104();
            this.f2628 = f2862.field_1687;
         }

         if (f2862.field_1687 != null && f2862.field_1724 != null) {
            if (this.f2457++ % 100 == 0) {
               this.m1520();
            }

            long var1 = System.nanoTime() + 2000000L;
            int var3 = Math.round(this.f2207.m2298());

            while(var3 > 0 && System.nanoTime() < var1) {
               if (this.f1750 == null) {
                  Long var4 = (Long)this.f5973.pollFirst();
                  if (var4 == null) {
                     break;
                  }

                  this.f6497.remove(var4);
                  int var5 = class_1923.method_8325(var4);
                  int var6 = class_1923.method_8332(var4);
                  if (!f2862.field_1687.method_8393(var5, var6)) {
                     continue;
                  }

                  this.f1750 = new com_sakura_ROOT.modules.C1019(this, var4, f2862.field_1687.method_8497(var5, var6));
               }

               int var13 = class_1923.method_8325(this.f1750.f2688);
               int var14 = class_1923.method_8332(this.f1750.f2688);
               if (f2862.field_1687.method_8393(var13, var14) && this.f1750.f5823 == f2862.field_1687.method_8497(var13, var14)) {
                  class_2826[] var15 = this.f1750.f5823.method_12006();
                  if (this.f1750.p4VnT7frwMM4 >= var15.length) {
                     if (this.m0611() && this.f1750.bvQ3ZmZCPtQDw6LV < 256) {
                        int var16 = this.f1750.bvQ3ZmZCPtQDw6LV++;
                        this.m3198(this.f1750.f7578, this.f1750.f5823, var16 & 15, var16 >> 4);
                        --var3;
                     } else {
                        this.m1969(this.f1750.f2688, this.f1750.f7578);
                        this.f1750 = null;
                     }
                  } else {
                     class_2826 var7 = var15[this.f1750.p4VnT7frwMM4];
                     if (this.f1750.n9LxXCGCwZ5PrENqCV != 0 || var7 != null && !var7.method_38292() && var7.method_19523(this::m0636)) {
                        int var8 = this.f1750.n9LxXCGCwZ5PrENqCV++;
                        int var9 = var8 & 15;
                        int var10 = var8 >> 4 & 15;
                        int var11 = var8 >> 8;
                        class_2680 var12 = var7.method_12254(var9, var11, var10);
                        if (this.m0636(var12)) {
                           this.m1137(this.f1750.f7578, new class_2338((var13 << 4) + var9, this.f1750.f5823.method_31607() + (this.f1750.p4VnT7frwMM4 << 4) + var11, (var14 << 4) + var10), var12);
                        }

                        --var3;
                        if (this.f1750.n9LxXCGCwZ5PrENqCV == 4096) {
                           this.f1750.n9LxXCGCwZ5PrENqCV = 0;
                           ++this.f1750.p4VnT7frwMM4;
                        }
                     } else {
                        ++this.f1750.p4VnT7frwMM4;
                     }
                  }
               } else {
                  this.f1750 = null;
               }
            }

            this.m1023();
         }
      }
   }

   public final void m1252() {
   }

   protected void m2067() {
      this.m0104();
      this.f2628 = null;
   }

   protected void m0250() {
      this.m0104();
      this.f2628 = null;
   }

   static {
      f8046 = f1755[0];
      f1469 = f1755[1];
      f5354 = new String[]{f8046, f1469};
      f6534 = f5354[0];
      f5004 = f5354[1];
   }

   // $FF: synthetic method
   private static int m0415(int var0) {
      return var0 ^ 1681954971;
   }

   // $FF: synthetic method
   private static int m2866(int var0) {
      return var0 ^ 1735867596;
   }
}
