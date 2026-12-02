package com.sakura.worldutil;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sakura.internal.C0559;
import com.sakura.loader.Bootstrap;
import com.sakura.events.Events;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public final class C0683 {
   private static final String f0959;
   private static final boolean f7583;
   private static final boolean f5620;
   private static final boolean f7922;
   private static volatile com_sakura_ROOT.worldutil.C0824 f4024;
   private static volatile String f3075;
   private static volatile Thread f3096;
   private static volatile Process f7377;
   private static volatile int f4583;
   private static long f5983;
   private static volatile boolean f7375;
   private static volatile boolean f1376;
   private static final int f8297 = 65536;
   // $FF: synthetic field
   private static final String[] f2144;
   // $FF: synthetic field
   private static final String f3109;
   // $FF: synthetic field
   private static final String f3448;
   // $FF: synthetic field
   private static final String f1054;
   // $FF: synthetic field
   private static final String f4231;
   // $FF: synthetic field
   private static final String f5931;
   // $FF: synthetic field
   private static final String f0457;
   // $FF: synthetic field
   private static final String f1429;
   // $FF: synthetic field
   private static final String f1617;
   // $FF: synthetic field
   private static final String f5240;
   // $FF: synthetic field
   private static final String f5513;
   // $FF: synthetic field
   private static final String f3125;
   // $FF: synthetic field
   private static final String f1432;
   // $FF: synthetic field
   private static final String f2609;
   // $FF: synthetic field
   private static final String f8235;
   // $FF: synthetic field
   private static final String f8192;
   // $FF: synthetic field
   private static final String f8509;
   // $FF: synthetic field
   private static final String f6177;
   // $FF: synthetic field
   private static final String f4485;
   // $FF: synthetic field
   private static final String f0639;
   // $FF: synthetic field
   private static final String f3568;
   // $FF: synthetic field
   private static final String f6580;
   // $FF: synthetic field
   private static final String f7851;
   // $FF: synthetic field
   private static final String f6089;
   // $FF: synthetic field
   private static final String f2926;
   // $FF: synthetic field
   private static final String f1905;
   // $FF: synthetic field
   private static final String PthrzvRzhrha;
   // $FF: synthetic field
   private static final String f3138;
   // $FF: synthetic field
   private static final String f3595;
   // $FF: synthetic field
   private static final String f5056;
   // $FF: synthetic field
   private static final String f7625;
   // $FF: synthetic field
   private static final String f3921;
   // $FF: synthetic field
   private static final String f1211;
   // $FF: synthetic field
   private static final String f7486;
   // $FF: synthetic field
   private static final String f8308;
   // $FF: synthetic field
   private static final String f7816;
   // $FF: synthetic field
   private static final String f2845;
   // $FF: synthetic field
   private static final String f1886;
   // $FF: synthetic field
   private static final String f6322;
   // $FF: synthetic field
   private static final String f5912;
   // $FF: synthetic field
   private static final String f6250;
   // $FF: synthetic field
   private static final String[] f4295 = C0559.m2440("bWjK5NE2TFRWMA4Peg+Tic7K/woUUwEfuD6wRRULdDqTQumtCEFFQL4VClxEgaNRo1m3x7GfR6Ve7wCfGqd6YaEcwgpwkQPNCu8WFqUgIk+byanOTfPcMeqZ9RdgCk7mdk0uHGYKoyOZf9G/qZPXRvYfEoW6w4cD0s9hfgTn0X6WEESquuIlg8SUl1daY4/BEmuopKYs2hCiMeUCWQ17qBEuNeOalmzBRnQf5ujSDkA6K75MRdqL3X1vxNNSRvvatwZT46STbvOny5S//ryvpKjPjZockxHCnp59AIYy8QauPBnfA8YfTGq2ZCskX2Gsu+OoHmaelCEBzktL0xRWJpdPSrqphFrXBJVWBIL5NrvlOV9mdyDEEPvtF/MTjFy0VYT1/7lUDYKKXu2lgml0YVSsbKDEthyhO4V2ovsyIKhxplSKosKX0bemzGRTX2B2w3YjOHia3Q+sT2bDytnlij4w6uA3BemEJ3H5pw4ktxs5pXYVOvvB4F0lO7b0YLqFPfCcmNEd1ZyI7wFwxRIp3dMrSN9Br+lW8PH3d5SU80M1nMeLQA6FgLtqL5GApx5XUfMeW50/NpvVEEoycn/nBiX5XBOsJYk9M1dhXJCoVaYRYccRfIjMYvGkfX3mPbX2D1mWyFH9eqabLmCp+g4LhB8FAiyuAclrcsB+GIwUGDNvf4N8fQoCfrvitzp0UsIXWuh7yprdBCqaLTan0PZXrNNBhifwWZqhbiCdABNHTNLGdPoUZyWEcXmNWMSeZyJPg/tMdHU9QjNy4MU8BXH0YSG44TH+Dznj6RbCJ7FYLhp5RwZAl6zrdMePfK8vI3H/s767a+M/WCetUt3hty02COrS+Xf+56VpPAeqhgEEkiyN4+HEQIcnOwSTY0UtPrrUGEA6boKtyFUzu4X6tiFjbYbNcJIbnCIxSn1qT0+6+PjZrizm8hDOwk4RddBISmJ/QNQ0ViQ2+5ZEG1BDQBwDxTa1wlhUCquySwo+9B76YJ/hV5CIx2NeadMVipwd8gEGF0nmPcAKmQcNSqDqupBux3TA+hQ45PuEj6DFvHGGBKN3qtJUg1F4NuO8YMXj8BUWzR6jFQAp52yYMAVd3dG6eH7NCfw1LorgeOFe3yuz+YTgDeqf2FRX9jpbVyLqwtSluDM0yXZgb/weT25zd9k6NnemN3OTGt5c7lbNdodp35CegCWlE0k39QS4rPDw8gfbih7r0mr+H0A3jqVlIWAgXnlkQUlutANKYLlE1yhkPNV3y13XFkCLIB23PRhZV4daPWPgGM8yjYezIcpmlclryHMVKOziYAI9tJKWveet+rbJUmggcyiXTMcijymiit+zrLncPmFGT14XjsxbnU9e7CZpGkkY/jEQGKxOS+kPTtC/I2SocsmfDOA7zbkeVerU1hvmFzWPVcsvAe4ke/yr7HqINsz1sahKPXawT36iR1ZXq14ceU688sC0K5dmMgOr2mLuI1oW5hHbgidHLHVrzJmWIt0niy+JrKlA/+7lusOkFVqj+oPjN220EmWJAhOeoOZhSZ9EdPdRBVIilXmjjxtMx1tO/73YEX0ieoDha26qZyJJGivAr1u0LCg/W1sqRrudH3veFYFiVpaqoKVEGxeLlRfvyVIuzD7lrbF8Dah5mz3jfcrwYSL9tX1wpOMPxtympIYhxnRgCPLpbMbEgsNADy4JXaxZPssAmE2REYzOInM6aovOFOFCmq0MAt2oZ7l/z/ERlwhdiAqjDXkiicUQg4zZFWNDvOoe4meN/Elxug==");
   // $FF: synthetic field
   private static final String f7382;
   // $FF: synthetic field
   private static final String f7976;
   // $FF: synthetic field
   private static final String f5709;
   // $FF: synthetic field
   private static final String f0134;
   // $FF: synthetic field
   private static final String f0555;
   // $FF: synthetic field
   private static final String f5279;
   // $FF: synthetic field
   private static final String f0834;
   // $FF: synthetic field
   private static final String f3808;
   // $FF: synthetic field
   private static final String f8518;
   // $FF: synthetic field
   private static final String f0613;
   // $FF: synthetic field
   private static final String f1097;
   // $FF: synthetic field
   private static final String f7691;
   // $FF: synthetic field
   private static final String f2127;
   // $FF: synthetic field
   private static final String rzshesXbvdJRr;
   // $FF: synthetic field
   private static final String f8354;
   // $FF: synthetic field
   private static final String f3678;
   // $FF: synthetic field
   private static final String f6592;
   // $FF: synthetic field
   private static final String f8056;
   // $FF: synthetic field
   private static final String f4064;
   // $FF: synthetic field
   private static final String f0026;
   // $FF: synthetic field
   private static final String f4413;
   // $FF: synthetic field
   private static final String f1912;
   // $FF: synthetic field
   private static final String f5227;
   // $FF: synthetic field
   private static final String f3621;
   // $FF: synthetic field
   private static final String f6083;
   // $FF: synthetic field
   private static final String f8001;
   // $FF: synthetic field
   private static final String f2765;
   // $FF: synthetic field
   private static final String f6282;
   // $FF: synthetic field
   private static final String f5875;
   // $FF: synthetic field
   private static final String f7112;
   // $FF: synthetic field
   private static final String f5868;
   // $FF: synthetic field
   private static final String f0570;
   // $FF: synthetic field
   private static final String f2010;
   // $FF: synthetic field
   private static final String f7268;
   // $FF: synthetic field
   private static final String f3884;
   // $FF: synthetic field
   private static final String f5818;
   // $FF: synthetic field
   private static final String f1841;
   // $FF: synthetic field
   private static final String f0977;
   // $FF: synthetic field
   private static final String f1391;
   // $FF: synthetic field
   private static final String f4971;

   private C0683() {
   }

   private static com_sakura_ROOT.worldutil.C0824 m1441() {
      return new com_sakura_ROOT.worldutil.C0824(f7922, false, false, false, f3109, f3109, f3109, 0L, 0L);
   }

   public static com_sakura_ROOT.worldutil.C0824 m1856() {
      return f4024;
   }

   public static String m0836() {
      return f7375 ? f3075 : f3448;
   }

   public static synchronized void m1247(boolean var0) {
      if (f7375 != var0) {
         f7375 = var0;
         if (!f7375) {
            m0072();
         } else if (f4583 > 0) {
            m3098();
         }

      }
   }

   public static synchronized void m1682(boolean var0) {
      if (f1376 != var0) {
         f1376 = var0;
         m0072();
         if (f7375 && f4583 > 0) {
            m3098();
         }

      }
   }

   public static synchronized void m3171() {
      ++f4583;
      m3098();
   }

   public static synchronized void m1753() {
      if (f4583 > 0) {
         --f4583;
      }

      if (f4583 == 0) {
         m0072();
      }

   }

   public static synchronized void m2384() {
      if (f4583 > 0) {
         m3098();
      }

   }

   public static synchronized void m2000() {
      f4583 = 0;
      m0072();
   }

   private static void m3098() {
      if (f7375 && f7922 && f3096 == null && System.nanoTime() >= f5983) {
         Thread var0 = new Thread(C0683::m2218, f1054);
         var0.setDaemon(true);
         f3096 = var0;
         var0.start();
      }
   }

   private static boolean m3199() {
      return f4583 > 0 && f3096 == Thread.currentThread() && !Thread.currentThread().isInterrupted();
   }

   private static void m0072() {
      Thread var0 = f3096;
      f3096 = null;
      Process var1 = f7377;
      f7377 = null;
      if (var1 != null) {
         var1.destroyForcibly();
      }

      if (var0 != null) {
         var0.interrupt();
      }

      f4024 = m1441();
      f5983 = 0L;
   }

   private static void m2218() {
      try {
         if (f7583) {
            m2549();
         } else {
            m2621();
         }
      } catch (InterruptedException var15) {
         Thread.currentThread().interrupt();
      } catch (Exception var16) {
         if (m3199()) {
            f4024 = m1441();
            f3075 = f4231;
            Events.f4280.warn(f5931, var16);
         }
      } finally {
         synchronized(C0683.class) {
            if (f3096 == Thread.currentThread()) {
               f3096 = null;
               f5983 = System.nanoTime() + TimeUnit.SECONDS.toNanos(10L);
               f4024 = m1441();
            }

         }
      }

   }

   private static void m2549() throws Exception {
      for(; m3199(); Thread.sleep(2000L)) {
         Process var0 = (new ProcessBuilder(new String[]{f0457, f1429, f1617, f5240})).redirectErrorStream(true).start();
         synchronized(C0683.class) {
            if (!m3199()) {
               var0.destroyForcibly();
               return;
            }

            f7377 = var0;
         }

         try {
            OutputStream var19 = var0.getOutputStream();

            try {
               var19.write(m1232(f5513));
            } catch (Throwable var16) {
               if (var19 != null) {
                  try {
                     var19.close();
                  } catch (Throwable var15) {
                     var16.addSuppressed(var15);
                  }
               }

               throw var16;
            }

            if (var19 != null) {
               var19.close();
            }

            if (!var0.waitFor(20L, TimeUnit.SECONDS)) {
               var0.destroyForcibly();
               if (m3199()) {
                  f4024 = m1441();
                  f3075 = f3125;
               }
            } else {
               byte[] var20 = var0.getInputStream().readNBytes(65537);
               if (m3199()) {
                  String var2 = (new String(var20, StandardCharsets.UTF_8)).trim();
                  if (var20.length <= 65536 && var0.exitValue() == 0 && var2.startsWith(f1432)) {
                     m3269(var2);
                  } else {
                     f4024 = m1441();
                     f3075 = var2.contains(f2609) ? f3125 : f8235;
                  }
               }
            }
         } finally {
            var0.destroyForcibly();
            synchronized(C0683.class) {
               if (f7377 == var0) {
                  f7377 = null;
               }

            }
         }
      }

   }

   private static void m2621() throws Exception {
      byte[] var0 = m1232(f1376 ? f8192 : f8509);
      Process var1 = (new ProcessBuilder(new String[]{f6177, f4485, f0639, f3568, f6580, f5240})).redirectErrorStream(true).start();
      OutputStream var2 = var1.getOutputStream();

      try {
         var2.write(var0);
         var2.write(f7851.getBytes(StandardCharsets.UTF_8));
      } catch (Throwable var21) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var20) {
               var21.addSuppressed(var20);
            }
         }

         throw var21;
      }

      if (var2 != null) {
         var2.close();
      }

      synchronized(C0683.class) {
         if (!m3199()) {
            var1.destroyForcibly();
            return;
         }

         f7377 = var1;
      }

      try {
         InputStreamReader var26 = new InputStreamReader(var1.getInputStream(), StandardCharsets.UTF_8);

         try {
            StringBuilder var3 = new StringBuilder();
            boolean var4 = false;

            int var5;
            while(m3199() && (var5 = ((Reader)var26).read()) != -1) {
               if (var5 == 10) {
                  if (!var4 && var3.toString().trim().startsWith(f1432)) {
                     m3269(var3.toString());
                  }

                  var3.setLength(0);
                  var4 = false;
               } else if (var3.length() < 65536) {
                  var3.append((char)var5);
               } else {
                  var4 = true;
               }
            }
         } catch (Throwable var22) {
            try {
               ((Reader)var26).close();
            } catch (Throwable var19) {
               var22.addSuppressed(var19);
            }

            throw var22;
         }

         ((Reader)var26).close();
      } finally {
         var1.destroyForcibly();
         synchronized(C0683.class) {
            if (f7377 == var1) {
               f7377 = null;
            }

         }
      }

   }

   private static byte[] m1232(String var0) throws IOException {
      return Bootstrap.m2509(var0);
   }

   private static void m3269(String var0) {
      try {
         JsonObject var1 = JsonParser.parseString(var0).getAsJsonObject();
         String var2 = m1582(var1, f6089).toLowerCase(Locale.ROOT);
         boolean var3 = var2.equals(f2926) || var2.equals(f1905);
         boolean var4 = var2.equals(PthrzvRzhrha) || var2.equals(f3138);
         f4024 = new com_sakura_ROOT.worldutil.C0824(true, true, var3, var4, m1582(var1, f3595), m1582(var1, f5056), m1582(var1, f7625), m1349(var1, f3921), m1349(var1, f1211));
         byte var6 = -1;
         switch (var2.hashCode()) {
            case -1335395429:
               if (var2.equals(f7486)) {
                  var6 = 0;
               }
               break;
            case 96784904:
               if (var2.equals(f8308)) {
                  var6 = 1;
               }
         }

         String var10000;
         switch (var6) {
            case 0 -> var10000 = f3125;
            case 1 -> var10000 = f8235;
            default -> var10000 = f7816;
         }

         f3075 = var10000;
      } catch (RuntimeException var7) {
         f4024 = m1441();
         f3075 = f2845;
      }

   }

   private static String m1582(JsonObject var0, String var1) {
      try {
         String var2 = var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsString() : f3109;
         return var2.substring(0, Math.min(512, var2.length()));
      } catch (RuntimeException var3) {
         return f3109;
      }
   }

   private static double m1349(JsonObject var0, String var1) {
      try {
         double var2 = var0.get(var1).getAsDouble();
         return Double.isFinite(var2) ? Math.max((double)0.0F, var2) : (double)0.0F;
      } catch (RuntimeException var4) {
         return (double)0.0F;
      }
   }

   static {
      f7382 = f4295[0];
      f7976 = f4295[1];
      f5709 = f4295[2];
      f0134 = f4295[3];
      f0555 = f4295[4];
      f5279 = f4295[5];
      f0834 = f4295[6];
      f3808 = f4295[7];
      f8518 = f4295[8];
      f0613 = f4295[9];
      f1097 = f4295[10];
      f7691 = f4295[11];
      f2127 = f4295[12];
      rzshesXbvdJRr = f4295[13];
      f8354 = f4295[14];
      f3678 = f4295[15];
      f6592 = f4295[16];
      f8056 = f4295[17];
      f4064 = f4295[18];
      f0026 = f4295[19];
      f4413 = f4295[20];
      f1912 = f4295[21];
      f5227 = f4295[22];
      f3621 = f4295[23];
      f6083 = f4295[24];
      f8001 = f4295[25];
      f2765 = f4295[26];
      f6282 = f4295[27];
      f5875 = f4295[28];
      f7112 = f4295[29];
      f5868 = f4295[30];
      f0570 = f4295[31];
      f2010 = f4295[32];
      f7268 = f4295[33];
      f3884 = f4295[34];
      f5818 = f4295[35];
      f1841 = f4295[36];
      f0977 = f4295[37];
      f1391 = f4295[38];
      f4971 = f4295[39];
      f2144 = new String[]{f7382, f7976, f5709, f0134, f0555, f5279, f0834, f3808, f8518, f0613, f1097, f7691, f2127, rzshesXbvdJRr, f8354, f3678, f6592, f8056, f4064, f0026, f4413, f1912, f5227, f3621, f6083, f8001, f2765, f6282, f5875, f7112, f5868, f0570, f2010, f7268, f3884, f5818, f1841, f0977, f1391, f4971};
      f3109 = f2144[0];
      f3448 = f2144[1];
      f1054 = f2144[2];
      f4231 = f2144[3];
      f5931 = f2144[4];
      f0457 = f2144[5];
      f1429 = f2144[6];
      f1617 = f2144[7];
      f5240 = f2144[8];
      f5513 = f2144[9];
      f3125 = f2144[10];
      f1432 = f2144[11];
      f2609 = f2144[12];
      f8235 = f2144[13];
      f8192 = f2144[14];
      f8509 = f2144[15];
      f6177 = f2144[16];
      f4485 = f2144[17];
      f0639 = f2144[18];
      f3568 = f2144[19];
      f6580 = f2144[20];
      f7851 = f2144[21];
      f6089 = f2144[22];
      f2926 = f2144[23];
      f1905 = f2144[24];
      PthrzvRzhrha = f2144[25];
      f3138 = f2144[26];
      f3595 = f2144[27];
      f5056 = f2144[28];
      f7625 = f2144[29];
      f3921 = f2144[30];
      f1211 = f2144[31];
      f7486 = f2144[32];
      f8308 = f2144[33];
      f7816 = f2144[34];
      f2845 = f2144[35];
      f1886 = f2144[36];
      f6322 = f2144[37];
      f5912 = f2144[38];
      f6250 = f2144[39];
      f0959 = System.getProperty(f1886, f3109).toLowerCase(Locale.ROOT);
      f7583 = f0959.contains(f6322);
      f5620 = f0959.startsWith(f5912);
      f7922 = f7583 || f5620;
      f4024 = m1441();
      f3075 = f7922 ? f7816 : f6250;
   }
}
