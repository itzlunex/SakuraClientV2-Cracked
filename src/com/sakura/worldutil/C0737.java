package com.sakura.worldutil;

import com.sakura.internal.C0093;
import com.sakura.events.Events;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.loader.api.FabricLoader;

public final class C0737 {
   private static final Set f7847;
   private static Boolean f2271;
   // $FF: synthetic field
   private static final String[] f4978;
   // $FF: synthetic field
   private static final String f3772;
   // $FF: synthetic field
   private static final String f4698;
   // $FF: synthetic field
   private static final String f6171;
   // $FF: synthetic field
   private static final String f5566;
   // $FF: synthetic field
   private static final String[] f2226 = C0093.m3113("bnlgZqn+4XisClEeqHZphZXr21YjjtO9rnjc6GpVyB2qaebH3/NPVlboWMRxlDCVHF1W79oB1kvk9mu7yyahdtEvmv65lCmLbiYilR2bPBdo57Lj73lP6qQkygIzn8GaUSZ4H/87He7gYm6CnG2yHvJC7NF0SM17eGKru7zvTAYizqubrEbb2Sga0ohRCbrM8aTQ5/mAcoL6XZZqwqnko3LtId4eEqh8YnqnsRZ++IEXSgqPZHlVqhIrub80noih6hM5ZsFUX9hgREQWAYOEprryJ57nfPBrdn27psfB/Cpl45zUTMWOKUir87ZX6HUhbBiZkRbcYBXGcB40NxAxE6Db");
   // $FF: synthetic field
   private static final String f6633;
   // $FF: synthetic field
   private static final String f4185;
   // $FF: synthetic field
   private static final String f1232;
   // $FF: synthetic field
   private static final String f0423;

   private C0737() {
   }

   public static boolean m0946() {
      Boolean var0 = f2271;
      if (var0 != null) {
         return var0;
      } else {
         boolean var1 = false;

         try {
            var1 = FabricLoader.getInstance().isModLoaded(f3772);
         } catch (Throwable var7) {
            var1 = false;
         }

         if (!var1) {
            for(String var5 : new String[]{f4698, f6171, f5566}) {
               try {
                  Class.forName(var5, false, C0737.class.getClassLoader());
                  var1 = true;
                  break;
               } catch (Throwable var8) {
               }
            }
         }

         f2271 = var1;
         return var1;
      }
   }

   public static boolean m0004() {
      return !m0946();
   }

   public static void m0665(String var0, String var1) {
      if (f7847.add(var0)) {
         Events.f4280.warn(var1);
      }

   }

   static void m1753() {
      f2271 = null;
      f7847.clear();
   }

   static {
      f6633 = f2226[0];
      f4185 = f2226[1];
      f1232 = f2226[2];
      f0423 = f2226[3];
      f4978 = new String[]{f6633, f4185, f1232, f0423};
      f3772 = f4978[0];
      f4698 = f4978[1];
      f6171 = f4978[2];
      f5566 = f4978[3];
      f7847 = ConcurrentHashMap.newKeySet();
   }
}
