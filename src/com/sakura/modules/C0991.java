package com.sakura.modules;

import com.sakura.internal.C0390;
import com.sakura.util.C0918;
import com.sakura.render.C0574;

public class C0991 extends C0893 {
   public static C0991 f4803;
   public final C0918 f8275;
   // $FF: synthetic field
   private static final String[] f3006;
   // $FF: synthetic field
   private static final String f4398;
   // $FF: synthetic field
   private static final String f6123;
   // $FF: synthetic field
   private static final String f0213;
   // $FF: synthetic field
   private static final int f8399 = 497815933;
   // $FF: synthetic field
   private static final int f0778 = 1605638491;
   // $FF: synthetic field
   private static final String[] f4699 = C0390.m2968("sMOkvtJHZ3K/UVtBv3DtWdd2EkHGbme9JmOdPJOyJH6rHBQ4vKyPj0m9SO5Z19N0RFYL345ELAf7MmOYrjIQJqrKs61zFRApj/2+iFXZJZBG47uyj3p4v+69n37JwgA8U3SiF9iIeteZcLfNuik4CywRLUY5egIQQ+ufpHWaw8A=");
   // $FF: synthetic field
   private static final String f4200;
   // $FF: synthetic field
   private static final String f3129;
   // $FF: synthetic field
   private static final String f6623;

   public C0991() {
      super(f4398, f6123, C0418.c, C0574.F);
      this.f8275 = (C0918)this.m1867(new C0918(f0213, (double)4.0F, (double)1.0F, (double)20.0F, (double)0.5F));
      f4803 = this;
   }

   public static float m0264(float var0) {
      return f4803 != null && f4803.m1868() ? f4803.f8275.m2298() * (var0 / 4.0F) : var0;
   }

   static {
      f4200 = f4699[0];
      f3129 = f4699[1];
      f6623 = f4699[2];
      f3006 = new String[]{f4200, f3129, f6623};
      f4398 = f3006[0];
      f6123 = f3006[1];
      f0213 = f3006[2];
   }

   // $FF: synthetic method
   private static int m1810(int var0) {
      return var0 ^ 103069564;
   }

   // $FF: synthetic method
   private static int m2415(int var0) {
      return var0 ^ -1395674990;
   }
}
