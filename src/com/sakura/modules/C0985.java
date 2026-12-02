package com.sakura.modules;

import com.sakura.worldutil.C0138;
import com.sakura.internal.C0207;
import com.sakura.util.C0739;
import com.sakura.events.Events;
import com.sakura.render.C0574;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_310;
import net.minecraft.class_332;

public abstract class C0985 {
   protected static final class_310 f2862;
   private final String f2508;
   private final String f2263;
   private final C0418 f7504;
   private final C0574 f6086;
   private final List UAbwiZoxgkkS = new ArrayList();
   private boolean f2920;
   private int f3498 = -1;
   private boolean f5185;
   public final C0138 f2229 = new C0138(0.0F, 14.0F);
   public final C0138 f4851 = new C0138(0.0F, 12.0F);
   // $FF: synthetic field
   private static final String[] f3540;
   // $FF: synthetic field
   private static final String f3910;
   // $FF: synthetic field
   private static final int f2739 = -900337287;
   // $FF: synthetic field
   private static final int f0893 = 1580873876;
   // $FF: synthetic field
   private static final int f0220 = -1096994041;
   // $FF: synthetic field
   private static final String[] f7481 = C0207.m3351("LXUrX3OTXDAU2kMhZhX6fKqmWfxiHbxfMmatqYGFLfUQCxPHgF2zmsVO9tmBL4H8QSHokig4TE2UCGQEB80+RR6ZsVm+gxiGug/lxAncAZfUnw5N");
   // $FF: synthetic field
   private static final String f0865;

   protected C0985(String var1, String var2, C0418 var3, C0574 var4) {
      this.f2508 = var1;
      this.f2263 = var2;
      this.f7504 = var3;
      this.f6086 = var4;
   }

   protected C0739 m1867(C0739 var1) {
      this.UAbwiZoxgkkS.add(var1);
      return var1;
   }

   public String m2433() {
      return this.f2508;
   }

   public String m1155() {
      return this.f2263;
   }

   public C0418 m1316() {
      return this.f7504;
   }

   public C0574 m0260() {
      return this.f6086;
   }

   public List m2094() {
      return this.UAbwiZoxgkkS;
   }

   public boolean m2510() {
      return true;
   }

   public boolean m1649() {
      return this.m2510();
   }

   public boolean m1868() {
      return this.f2920;
   }

   public void m1853() {
      this.m1693(!this.f2920, true);
   }

   public void m1693(boolean var1, boolean var2) {
      if (this.m2510() && this.f2920 != var1) {
         this.f2920 = var1;

         try {
            if (var1) {
               this.m2067();
            } else {
               this.m0250();
            }
         } catch (RuntimeException var4) {
            Events.f4280.error(f3910, this.f2508, var4);
         }

         Events.m2000();
         if (var2) {
            Events.m1543(this);
         }

      }
   }

   public int m1025() {
      return this.f3498;
   }

   public void m0908(int var1) {
      this.f3498 = var1;
      Events.m2000();
   }

   public boolean m0693() {
      return this.f5185;
   }

   public void m0712(boolean var1) {
      this.f5185 = var1;
      Events.m2000();
   }

   public String m1624() {
      return null;
   }

   public void odDHFSuoxozRp() {
      for(C0739 var2 : this.UAbwiZoxgkkS) {
         var2.m1753();
      }

      this.f3498 = -1;
      this.f5185 = false;
      Events.m2000();
   }

   protected void m2067() {
   }

   protected void m0250() {
   }

   public void m1252() {
   }

   public void m0925(WorldRenderContext var1, float var2) {
   }

   public void m1804(class_332 var1, float var2) {
   }

   public void m2892(class_1297 var1) {
   }

   public void m1381(int var1) {
   }

   static {
      f0865 = f7481[0];
      f3540 = new String[]{f0865};
      f3910 = f3540[0];
      f2862 = class_310.method_1551();
   }

   // $FF: synthetic method
   private static int m2095(int var0) {
      return var0 ^ -438920039;
   }

   // $FF: synthetic method
   private static int m1785(int var0) {
      return var0 ^ 755956582;
   }

   // $FF: synthetic method
   private static int m0270(int var0) {
      return var0 ^ 254402832;
   }
}
