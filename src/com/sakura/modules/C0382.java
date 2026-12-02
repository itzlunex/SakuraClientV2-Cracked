package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0623;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.util.C1046;
import com.sakura.events.Events;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_2680;

public class C0382 extends C0781 {
   public static C0382 f0255;
   private final C1004 uuWwpfPBXXZNBL;
   private final C1046 f8374;
   private final C0918 f3793;
   private final C1004 f1318;
   private final C0918 f4353;
   private final C1004 f7134;
   private final C0918 f1094;
   private final C1046 qfzpfoRJPyebWdU;
   private final C0365 f0126;
   private final C0918 f3127;
   private final C0918 f6676;
   private final C0365 f3609;
   private final C0365 f3730;
   private final C0365 f5368;
   private final C0365 f6024;
   private final C0365 f2818;
   private final C0918 f7876;
   private final C0918 f3454;
   private final C0365 f7736;
   private final C1046 f6894;
   private final C1004 f7293;
   private final C1004 f1226;
   private final C0702 f2720;
   private final C0702 f0541;
   private final C0918 f5038;
   private final C0918 f5022;
   private final C0365 mvdjSKQLxVSyuYK;
   private final C0365 f7793;
   private final C0365 f7772;
   private final C1046 f3156;
   private final C0365 f1737;
   private final C0918 f2605;
   private final C0365 f4264;
   private final C0918 f7111;
   private final C0918 f7471;
   private static final int f7909 = Integer.MIN_VALUE;
   private int[] f1309;
   private int f3816;
   private int f8256;
   private int f4646;
   private int f5393;
   private long f6629;
   private double f5272;
   private double f2162;
   private double f3269;
   private final List f2055;
   // $FF: synthetic field
   private static final String[] f2857;
   // $FF: synthetic field
   private static final String f0644;
   // $FF: synthetic field
   private static final String f4339;
   // $FF: synthetic field
   private static final String f3781;
   // $FF: synthetic field
   private static final String f1740;
   // $FF: synthetic field
   private static final String f4891;
   // $FF: synthetic field
   private static final String f6868;
   // $FF: synthetic field
   private static final String f3493;
   // $FF: synthetic field
   private static final String f1225;
   // $FF: synthetic field
   private static final String f3352;
   // $FF: synthetic field
   private static final String f7624;
   // $FF: synthetic field
   private static final String f4427;
   // $FF: synthetic field
   private static final String FDdyhdxsrYymtcZYDZvsd;
   // $FF: synthetic field
   private static final String f1816;
   // $FF: synthetic field
   private static final String f0700;
   // $FF: synthetic field
   private static final String f5877;
   // $FF: synthetic field
   private static final String f6634;
   // $FF: synthetic field
   private static final String f4208;
   // $FF: synthetic field
   private static final String f5651;
   // $FF: synthetic field
   private static final String f7954;
   // $FF: synthetic field
   private static final String f2642;
   // $FF: synthetic field
   private static final String f5591;
   // $FF: synthetic field
   private static final String f5874;
   // $FF: synthetic field
   private static final String f3875;
   // $FF: synthetic field
   private static final String f1798;
   // $FF: synthetic field
   private static final String f8021;
   // $FF: synthetic field
   private static final String f5289;
   // $FF: synthetic field
   private static final String f4858;
   // $FF: synthetic field
   private static final String f2766;
   // $FF: synthetic field
   private static final String f7436;
   // $FF: synthetic field
   private static final String f7990;
   // $FF: synthetic field
   private static final String f4703;
   // $FF: synthetic field
   private static final String f7233;
   // $FF: synthetic field
   private static final String f4259;
   // $FF: synthetic field
   private static final String f5316;
   // $FF: synthetic field
   private static final String f4769;
   // $FF: synthetic field
   private static final String f1115;
   // $FF: synthetic field
   private static final String f0774;
   // $FF: synthetic field
   private static final String f0871;
   // $FF: synthetic field
   private static final String f3025;
   // $FF: synthetic field
   private static final String f4441;
   // $FF: synthetic field
   private static final String f2325;
   // $FF: synthetic field
   private static final String f7915;
   // $FF: synthetic field
   private static final String f5613;
   // $FF: synthetic field
   private static final String f6567;
   // $FF: synthetic field
   private static final String f7081;
   // $FF: synthetic field
   private static final String f2774;
   // $FF: synthetic field
   private static final String f8384;
   // $FF: synthetic field
   private static final String f0609;
   // $FF: synthetic field
   private static final String f8069;
   // $FF: synthetic field
   private static final String f7304;
   // $FF: synthetic field
   private static final String f5544;
   // $FF: synthetic field
   private static final String f5446;
   // $FF: synthetic field
   private static final String f5581;
   // $FF: synthetic field
   private static final String f6973;
   // $FF: synthetic field
   private static final String f6246;
   // $FF: synthetic field
   private static final String f4032;
   // $FF: synthetic field
   private static final String f8004;
   // $FF: synthetic field
   private static final String f3475;
   // $FF: synthetic field
   private static final String f5268;
   // $FF: synthetic field
   private static final String f2407;
   // $FF: synthetic field
   private static final String f3501;
   // $FF: synthetic field
   private static final String f7326;
   // $FF: synthetic field
   private static final String f8418;
   // $FF: synthetic field
   private static final String tNFBowzjQUVxgjiZ;
   // $FF: synthetic field
   private static final String f7477;
   // $FF: synthetic field
   private static final String f1607;
   // $FF: synthetic field
   private static final String f8064;
   // $FF: synthetic field
   private static final String f7009;
   // $FF: synthetic field
   private static final String f4610;
   // $FF: synthetic field
   private static final String f0973;
   // $FF: synthetic field
   private static final String f8465;
   // $FF: synthetic field
   private static final String f6240;
   // $FF: synthetic field
   private static final String f4289;
   // $FF: synthetic field
   private static final String f7632;
   // $FF: synthetic field
   private static final String f1599;
   // $FF: synthetic field
   private static final int f1877 = -1217679308;
   // $FF: synthetic field
   private static final int f8499 = -322610626;
   // $FF: synthetic field
   private static final int f0885 = -385374489;
   // $FF: synthetic field
   private static final String[] f1284 = C0623.m3321("IyZKJTpQ3z97pikqZLDSLju9ZAKZeU5pDOkSS/crekP4sq/RvMPwlDT3xHXBGezmBcWpnIR5+FwFhkC7BGom1sDSpd0Rllarw6ELxbSOQ0thf2tBxKNjxDktupDiq1qsUTyxtZcjLPXGjCc4tKpdx9k/o0ErTNJI6j0rRVlxgFDmXQhnJHB+GWBq52TqJ2Fndrh6I4RE6jNkDSi260xhvccUgj/VG2sgH37vI5rJNGY5Ixuub/Ltd7ArcU98zLnXTsz87U1P9blUwse/F7u2aO2qJIzFz6xcaMVMWDWUcrXyB+mM7bS7q0xEScC3lRmRcEJFWBsVuUv7N84Un5FZe6ti/sWtXaXQI3IwPvZPbr+jneijAIw+SHtJ1V5mw8SQeaMD+EOYjSLm70vmbj1R4c9rRiSkzYcO2sfZQV/nHjLJjPiezuHLGuyimrkSptb44PE7Qy0r1kKlc8JGcBD0Cm3UW0avW82qA1WI1pvaiDGGW49UvqUiFtxovDlPXbSszV/BGE0eoIEM6u6lhvI8k+6JnEP+wWLTrLMDXukpcTFtsPQchObdScbuVzD3Px8guC0Vgnt3OIeCvfUl34PsYnqbVq1PlDdKj7YH7bKUYhhw7gm30h7aC+hPDl5/0UYWOvjpcwVUCQCRxsuHgOGmAmZ4WvmVjVWOssJU7cIVWruMwO826s9GBuw+7SIXjcl1cmyah1r6vvLRyhl8sXAths4/Kn8QLUrCiX2SqSozH/cqmwoT0L+UTTU3ucyLStsNbRZwgq5aWgkyqIm20Z8chx7bGM30U/VVrdByVQiD7CSn4Im9PH4L1SvtWvhjVJOyTCXLTYVl8lVDWVKYnxyfC4tAdg3ofOkEYPjzt1aAlhmATbXb/wEbuNaqyFENJCpF8G40lX4GNdYS/pj6vRTI0U0LZ9Fdr4piqO2q7ht0cmUQPpcxcYEbSQ8xxp44h/CQVXWJ2K0fnXkzDGP1lBLh39tcH2VqPw/S61ZkL/eHzmy737T9BBDdLgcYo5c0tecvz5qtYPushWMLMdsZwKLUeuZ2FJiYoa25Tr4gSer6Lc3mLltxzrgtCBYDVvFrY7OPPeXuKbNpHtNp/lRxmjEJPIvIKDK1Tfao1bVN8PMJrXaX9uLEt5f/V1czdWThJv2rfTd5zzwSlIYTcK3R65MngDJGhmUDFihyCisFp9DM97dhsmRe62M90etgyKcL7olElSQtRNAPsLtRB6d4omuZb4yUM4WtwdLzO0DRI2aDLBKfmeZMTYkyqfLLkQAcY+pA/4HQ8D8YeoubqXs7g536+AkFla0ozq8zkyL51o83zcWg5oMfxRvPlhORh2B2Cw4cn1OyzSWkCs3Lfu+D4y3qY/GXSPRZN3Ejfi186njEECqZgOxh7PvKmutRVbwRxPrSoGJuU9gZEbIpAS2aSYHQcJdhYHl832na4o0PHfJVkz9fBb2KzVFxxYwbwn/UFNxHF2c+lIVLFulyBRCchyUb51Omjv9Bpbj5yNOKvmW1IqyTZevB9fjwMf7w9xtK5uxVqesOvELiV5dNkl1p9Sl06084vP725adbJZ0IRCq/wEbag+FGZm/Qc/VgmrLgj3XAyM9Mx75tg8FfjPYaFImkuDVXI8DBMy5Gy2VEQR2AJZPdEAJLuxljLdC5KoD1gdgdrBqfE40RTVK7JeNnxcYorPkIqhftHU9KdyBIo9xojob67lmGbF05/DR1hFm4JhiMLGqzlE7Tp7DwmYdMCcZWe0BybiGu2N/QlTXJCvw7cyGnANDVzDn2I4gGP+3ARP3We6IxvEbYvwjFM4ypHCI+8As/FhV9kZvNp9K/I1wXo75KjggybNIX5eEXqm49/SZckTq6NsYq6y/AjKxbhc45hjgWe/GhGkAXiwKd9nV74U8t1MCgPrVM0EBanTPYuiF3CEoa0hgbWNejr4iSoS2FVl0NGlFc7ncjAlpWORrO9mtEHxA+Bj2MziZT5Di4oozgp+nh31FZp1zeLeXXpWVO99KOJUxSmmUWGmqLqUqHMLGaiOb1fvk4OWaRSm5g0AYiHos4HUYOm7ADOINJ6NxGLldprx6skiMrW9Pnwjo3jee35/EaYN5alB/KbMoyDqQIMQNEPSuE5jQKWiFoKLJ0yDYCqfeVhajMZabDcNtcPmU/f5tL1ok=");
   // $FF: synthetic field
   private static final String f0576;
   // $FF: synthetic field
   private static final String f8054;
   // $FF: synthetic field
   private static final String f7237;
   // $FF: synthetic field
   private static final String f3689;
   // $FF: synthetic field
   private static final String f5572;
   // $FF: synthetic field
   private static final String f1271;
   // $FF: synthetic field
   private static final String f3692;
   // $FF: synthetic field
   private static final String f4164;
   // $FF: synthetic field
   private static final String f4003;
   // $FF: synthetic field
   private static final String f2314;
   // $FF: synthetic field
   private static final String f1385;
   // $FF: synthetic field
   private static final String f6830;
   // $FF: synthetic field
   private static final String f0337;
   // $FF: synthetic field
   private static final String f7853;
   // $FF: synthetic field
   private static final String f6537;
   // $FF: synthetic field
   private static final String f1003;
   // $FF: synthetic field
   private static final String f5362;
   // $FF: synthetic field
   private static final String f6195;
   // $FF: synthetic field
   private static final String f7985;
   // $FF: synthetic field
   private static final String f6095;
   // $FF: synthetic field
   private static final String f7824;
   // $FF: synthetic field
   private static final String f3764;
   // $FF: synthetic field
   private static final String f6372;
   // $FF: synthetic field
   private static final String f6874;
   // $FF: synthetic field
   private static final String f2311;
   // $FF: synthetic field
   private static final String f2592;
   // $FF: synthetic field
   private static final String f1844;
   // $FF: synthetic field
   private static final String f8139;
   // $FF: synthetic field
   private static final String f2516;
   // $FF: synthetic field
   private static final String f0764;
   // $FF: synthetic field
   private static final String f0900;
   // $FF: synthetic field
   private static final String f5511;
   // $FF: synthetic field
   private static final String f0118;
   // $FF: synthetic field
   private static final String f3242;
   // $FF: synthetic field
   private static final String f6332;
   // $FF: synthetic field
   private static final String f8061;
   // $FF: synthetic field
   private static final String f6622;
   // $FF: synthetic field
   private static final String f6501;
   // $FF: synthetic field
   private static final String f5951;
   // $FF: synthetic field
   private static final String f3195;
   // $FF: synthetic field
   private static final String f6043;
   // $FF: synthetic field
   private static final String f7837;
   // $FF: synthetic field
   private static final String f2854;
   // $FF: synthetic field
   private static final String f7874;
   // $FF: synthetic field
   private static final String f3304;
   // $FF: synthetic field
   private static final String f2534;
   // $FF: synthetic field
   private static final String f0439;
   // $FF: synthetic field
   private static final String f1896;
   // $FF: synthetic field
   private static final String f1340;
   // $FF: synthetic field
   private static final String f4747;
   // $FF: synthetic field
   private static final String f4105;
   // $FF: synthetic field
   private static final String f5761;
   // $FF: synthetic field
   private static final String f6632;
   // $FF: synthetic field
   private static final String f0004;
   // $FF: synthetic field
   private static final String f4777;
   // $FF: synthetic field
   private static final String ihsidacFPTrauBgshixZ;
   // $FF: synthetic field
   private static final String f3809;
   // $FF: synthetic field
   private static final String f4504;
   // $FF: synthetic field
   private static final String f0331;
   // $FF: synthetic field
   private static final String f6148;
   // $FF: synthetic field
   private static final String f4779;
   // $FF: synthetic field
   private static final String f2975;
   // $FF: synthetic field
   private static final String f8450;
   // $FF: synthetic field
   private static final String f4077;
   // $FF: synthetic field
   private static final String f8381;
   // $FF: synthetic field
   private static final String f1339;
   // $FF: synthetic field
   private static final String f7032;
   // $FF: synthetic field
   private static final String f4817;
   // $FF: synthetic field
   private static final String f4391;
   // $FF: synthetic field
   private static final String f8504;
   // $FF: synthetic field
   private static final String f4656;
   // $FF: synthetic field
   private static final String f1656;
   // $FF: synthetic field
   private static final String f3469;
   // $FF: synthetic field
   private static final String f8215;
   // $FF: synthetic field
   private static final String f6222;

   public C0382() {
      super(f0644, f4339, C0418.b, C0574.L);
      this.uuWwpfPBXXZNBL = (C1004)this.m1867(new C1004(f3781, f1740, new String[]{f1740, f4891, f6868, f3493, f1225, f3352, f7624, f4427, FDdyhdxsrYymtcZYDZvsd, f1816, f0700, f5877, f6634, f4208, f5651}));
      this.f8374 = (C1046)this.m1867(new C1046(f7954));
      this.f3793 = (C0918)this.f8374.m1867(new C0918(f2642, (double)9.0F, (double)3.0F, (double)24.0F, (double)1.0F));
      this.f1318 = (C1004)this.f8374.m1867(new C1004(f5591, f5874, new String[]{f5874, f3875, f1798}));
      this.f4353 = (C0918)this.f8374.m1867(new C0918(f8021, (double)1.0F, (double)1.0F, (double)4.0F, (double)1.0F, f5289));
      this.f7134 = (C1004)this.f8374.m1867(new C1004(f4858, f2766, new String[]{f2766, f7436, f7990}));
      this.f1094 = (C0918)this.f8374.m1867(new C0918(f4703, 0.4, 0.05, (double)3.0F, 0.05));
      this.qfzpfoRJPyebWdU = (C1046)this.m1867(new C1046(f7233));
      this.f0126 = (C0365)this.qfzpfoRJPyebWdU.m1867(new C0365(f4259, true));
      this.f3127 = (C0918)this.qfzpfoRJPyebWdU.m1867(new C0918(f5316, 1.6, 0.4, (double)6.0F, 0.1, f4769));
      this.f6676 = (C0918)this.qfzpfoRJPyebWdU.m1867(new C0918(f1115, (double)9.0F, (double)2.0F, (double)30.0F, (double)1.0F, f0774));
      this.f3609 = (C0365)this.qfzpfoRJPyebWdU.m1867(new C0365(f0871, false));
      this.f3730 = (C0365)this.qfzpfoRJPyebWdU.m1867(new C0365(f3025, false));
      this.f5368 = (C0365)this.qfzpfoRJPyebWdU.m1867(new C0365(f4441, false));
      this.f6024 = (C0365)this.qfzpfoRJPyebWdU.m1867(new C0365(f2325, true));
      this.f2818 = (C0365)this.qfzpfoRJPyebWdU.m1867(new C0365(f7915, true));
      this.f7876 = (C0918)this.qfzpfoRJPyebWdU.m1867(new C0918(f5613, (double)1.0F, (double)0.0F, (double)5.0F, 0.1, f6567));
      this.f3454 = (C0918)this.qfzpfoRJPyebWdU.m1867(new C0918(f7081, 0.6, (double)0.0F, (double)3.0F, 0.05));
      this.f7736 = (C0365)this.qfzpfoRJPyebWdU.m1867(new C0365(f2774, true));
      this.f6894 = (C1046)this.m1867(new C1046(f8384));
      this.f7293 = (C1004)this.f6894.m1867(new C1004(f0609, f1816, new String[]{f1816, f8069, f7304, f5544, f5446, f5581, f6973, f6246, f4032, f8004, f3475, f5268}));
      this.f1226 = (C1004)this.f6894.m1867(new C1004(f2407, f3501, new String[]{f3501, f7326, f4858}));
      this.f2720 = (C0702)this.f6894.m1867(new C0702(f8418, -49680, false));
      this.f0541 = (C0702)this.f6894.m1867(new C0702(tNFBowzjQUVxgjiZ, -12716545, false));
      this.f5038 = (C0918)this.f6894.m1867(new C0918(f7477, 0.045, 0.01, 0.15, 0.005));
      this.f5022 = (C0918)this.f6894.m1867(new C0918(f1607, 0.8, 0.1, (double)1.0F, 0.05));
      this.mvdjSKQLxVSyuYK = (C0365)this.f6894.m1867(new C0365(f8064, false));
      this.f7793 = (C0365)this.f6894.m1867(new C0365(f7009, true));
      this.f7772 = (C0365)this.f6894.m1867(new C0365(f4610, true));
      this.f3156 = (C1046)this.m1867(new C1046(f0973));
      this.f1737 = (C0365)this.f3156.m1867(new C0365(f8465, false));
      this.f2605 = (C0918)this.f3156.m1867(new C0918(f6240, (double)2.5F, (double)0.5F, (double)8.0F, (double)0.5F, f5289));
      this.f4264 = (C0365)this.f3156.m1867(new C0365(f4289, true));
      this.f7111 = (C0918)this.f3156.m1867(new C0918(f7632, (double)1.0F, (double)1.0F, (double)6.0F, (double)1.0F, f5289));
      this.f7471 = (C0918)this.f3156.m1867(new C0918(f1599, 0.14, 0.03, (double)0.5F, 0.01));
      this.f1309 = new int[0];
      this.f3816 = -1;
      this.f6629 = -1L;
      this.f2162 = Double.NaN;
      this.f2055 = new ArrayList();
      f0255 = this;
      this.f2720.m1426(() -> this.f7293.m0707(f5268));
      this.f0541.m1426(() -> this.f7293.m0707(f5268));
      this.f1094.m1426(() -> this.f7134.m0707(f7990));
      C0918 var10000 = this.f3127;
      C0365 var10001 = this.f0126;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      var10000 = this.f6676;
      var10001 = this.f0126;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      this.f7876.m1426(() -> this.uuWwpfPBXXZNBL.m0707(f4427) || this.uuWwpfPBXXZNBL.m0707(FDdyhdxsrYymtcZYDZvsd) || this.uuWwpfPBXXZNBL.m0707(f3352) || this.uuWwpfPBXXZNBL.m0707(f7624));
      this.f3454.m1426(() -> this.uuWwpfPBXXZNBL.m0707(f1816));
      this.f7736.m1426(() -> this.uuWwpfPBXXZNBL.m0707(f1816));
      var10000 = this.f2605;
      var10001 = this.f1737;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      this.f7111.m1426(() -> this.uuWwpfPBXXZNBL.m0707(f0700));
      this.f7471.m1426(() -> this.uuWwpfPBXXZNBL.m0707(f5877) || this.uuWwpfPBXXZNBL.m0707(f4208));
   }

   public String m1624() {
      return (String)this.uuWwpfPBXXZNBL.m1445();
   }

   protected void m0250() {
      this.f2055.clear();
      this.f3816 = -1;
   }

   public void m1252() {
      if (f2862.field_1724 != null) {
         double var1 = f2862.field_1724.method_23317();
         double var3 = f2862.field_1724.method_23321();
         if (!Double.isNaN(this.f2162) && f2862.field_1724.method_24828()) {
            double var5 = Math.hypot(var1 - this.f2162, var3 - this.f3269);
            if (var5 < (double)3.0F) {
               this.f5272 += var5;
            }

            if (this.f6024.m0946() && this.f5272 > 1.3) {
               this.f5272 = (double)0.0F;
               this.f2055.add(new com_sakura_ROOT.modules.C0526(var1, var3, C0705.m1166(), 0.6F));
            }
         }

         this.f2162 = var1;
         this.f3269 = var3;

         while(this.f2055.size() > 24) {
            this.f2055.remove(0);
         }

      }
   }

   public void m2892(class_1297 var1) {
      if (this.f2818.m0946()) {
         this.f2055.add(new com_sakura_ROOT.modules.C0526(var1.method_23317(), var1.method_23321(), C0705.m1166(), 1.2F));
      }

   }

   public static void m2032(double var0, double var2, float var4) {
      if (f0255 != null && f0255.m1868() && f0255.f4264.m0946()) {
         f0255.f2055.add(new com_sakura_ROOT.modules.C0526(var0, var2, C0705.m1166(), var4));

         while(f0255.f2055.size() > 24) {
            f0255.f2055.remove(0);
         }
      }

   }

   private void m1117(int var1) {
      int var2 = f2862.field_1724.method_31477();
      int var3 = f2862.field_1724.method_31478();
      int var4 = f2862.field_1724.method_31479();
      long var5 = f2862.field_1687.method_75260();
      if (var1 != this.f3816 || var2 != this.f8256 || var3 != this.f4646 || var4 != this.f5393 || var5 - this.f6629 >= 10L) {
         this.f3816 = var1;
         this.f8256 = var2;
         this.f4646 = var3;
         this.f5393 = var4;
         this.f6629 = var5;
         int var7 = 2 * var1 + 1;
         if (this.f1309.length != var7 * var7) {
            this.f1309 = new int[var7 * var7];
         }

         class_2338.class_2339 var8 = new class_2338.class_2339();

         for(int var9 = -var1; var9 <= var1; ++var9) {
            for(int var10 = -var1; var10 <= var1; ++var10) {
               int var11 = Integer.MIN_VALUE;
               if (var9 * var9 + var10 * var10 <= (var1 + 2) * (var1 + 2) || !this.f1318.m0707(f5874)) {
                  for(int var12 = 3; var12 >= -5; --var12) {
                     var8.method_10103(var2 + var9, var3 + var12 - 1, var4 + var10);
                     class_2680 var13 = f2862.field_1687.method_8320(var8);
                     if (var13.method_26216() && f2862.field_1687.method_8320(var8.method_10084()).method_26220(f2862.field_1687, var8.method_10084()).method_1110()) {
                        var11 = var3 + var12;
                        break;
                     }
                  }
               }

               this.f1309[(var9 + var1) * var7 + var10 + var1] = var11;
            }
         }

      }
   }

   private int m0277(int var1, int var2, int var3) {
      return var1 >= -var3 && var1 <= var3 && var2 >= -var3 && var2 <= var3 ? this.f1309[(var1 + var3) * (2 * var3 + 1) + var2 + var3] : Integer.MIN_VALUE;
   }

   private double m1827(double var1, double var3, int var5, double var6) {
      if (this.f7134.m0707(f7436)) {
         return var6;
      } else {
         int var8 = this.m0277((int)Math.floor(var1) - this.f8256, (int)Math.floor(var3) - this.f5393, var5);
         return var8 == Integer.MIN_VALUE ? Double.NaN : (double)var8 + (this.f7134.m0707(f7990) ? (double)this.f1094.m2298() : 0.015);
      }
   }

   private boolean m1116(double var1, double var3, float var5) {
      String var6 = (String)this.f1318.m1445();
      byte var7 = -1;
      switch (var6.hashCode()) {
         case -1810807491:
            if (var6.equals(f3875)) {
               var7 = 0;
            }
            break;
         case -975259340:
            if (var6.equals(f1798)) {
               var7 = 1;
            }
      }

      boolean var10000;
      switch (var7) {
         case 0 -> var10000 = Math.abs(var1) <= (double)var5 && Math.abs(var3) <= (double)var5;
         case 1 -> var10000 = Math.abs(var1) + Math.abs(var3) <= (double)var5;
         default -> var10000 = var1 * var1 + var3 * var3 <= (double)(var5 * var5);
      }

      return var10000;
   }

   private float m1840(double var1, double var3, float var5) {
      String var8 = (String)this.f1318.m1445();
      byte var9 = -1;
      switch (var8.hashCode()) {
         case -1810807491:
            if (var8.equals(f3875)) {
               var9 = 0;
            }
            break;
         case -975259340:
            if (var8.equals(f1798)) {
               var9 = 1;
            }
      }

      double var10000;
      switch (var9) {
         case 0 -> var10000 = Math.max(Math.abs(var1), Math.abs(var3));
         case 1 -> var10000 = Math.abs(var1) + Math.abs(var3);
         default -> var10000 = Math.sqrt(var1 * var1 + var3 * var3);
      }

      double var6 = var10000;
      return (float)Math.min((double)1.0F, var6 / (double)var5);
   }

   private int m3344(float var1, double var2, double var4, double var6, double var8) {
      String var11 = (String)this.f1226.m1445();
      byte var12 = -1;
      switch (var11.hashCode()) {
         case -2137162425:
            if (var11.equals(f4858)) {
               var12 = 1;
            }
            break;
         case 63408307:
            if (var11.equals(f7326)) {
               var12 = 0;
            }
      }

      float var10000;
      switch (var12) {
         case 0 -> var10000 = (float)(Math.atan2(var4, var2) / (Math.PI * 2D) + (double)0.5F);
         case 1 -> var10000 = (float)Math.max((double)0.0F, Math.min((double)1.0F, (var6 - var8 + (double)3.0F) / (double)6.0F));
         default -> var10000 = var1;
      }

      float var10 = var10000;
      if (C0819.m0946()) {
         return C0819.m0511(var10 * 1.5F);
      } else {
         var11 = (String)this.f7293.m1445();
         var12 = -1;
         switch (var11.hashCode()) {
            case -1997372447:
               if (var11.equals(f7304)) {
                  var12 = 1;
               }
               break;
            case -1807305034:
               if (var11.equals(f5446)) {
                  var12 = 3;
               }
               break;
            case 65578041:
               if (var11.equals(f6973)) {
                  var12 = 5;
               }
               break;
            case 76007646:
               if (var11.equals(f5544)) {
                  var12 = 2;
               }
               break;
            case 80774569:
               if (var11.equals(f8069)) {
                  var12 = 0;
               }
               break;
            case 81001239:
               if (var11.equals(f5581)) {
                  var12 = 4;
               }
               break;
            case 82423720:
               if (var11.equals(f8004)) {
                  var12 = 8;
               }
               break;
            case 245749985:
               if (var11.equals(f6246)) {
                  var12 = 6;
               }
               break;
            case 1242677656:
               if (var11.equals(f3475)) {
                  var12 = 9;
               }
               break;
            case 1972453248:
               if (var11.equals(f4032)) {
                  var12 = 7;
               }
               break;
            case 2029746065:
               if (var11.equals(f5268)) {
                  var12 = 10;
               }
         }

         int var15;
         switch (var12) {
            case 0 -> var15 = C0067.m0957(Events.m1148().m0222(), Events.m1148().m2937(), var10);
            case 1 -> var15 = C0067.m0957(-6422608, -14708934, var10);
            case 2 -> var15 = C0067.m0957(-12716545, -13673473, var10);
            case 3 -> var15 = C0067.m0957(-19620, -49798, var10);
            case 4 -> var15 = C0067.m0957(-2818243, -12714102, var10);
            case 5 -> var15 = C0067.m0957(-16718337, -65368, var10);
            case 6 -> var15 = var10 < 0.5F ? C0067.m0957(-12976128, -49920, var10 * 2.0F) : C0067.m0957(-49920, -3936, (var10 - 0.5F) * 2.0F);
            case 7 -> var15 = C0067.m0957(-10682470, -5215233, var10);
            case 8 -> var15 = C0067.m0957(-36906, -9443329, var10);
            case 9 -> var15 = C0067.m0449((float)(((double)var10 * 0.8 + C0705.m1166() * 0.1) % (double)1.0F), 0.75F, 1.0F, 255);
            case 10 -> var15 = C0067.m0957(this.f2720.m2586(0.0F), this.f0541.m2586(0.5F), var10);
            default -> var15 = C0067.m0957(-49680, -12716545, var10);
         }

         return var15;
      }
   }

   private static float m1472(int var0, int var1, int var2) {
      int var3 = var0 * 73856093 ^ var1 * 19349663 ^ var2 * 83492791;
      var3 ^= var3 >>> 13;
      var3 *= 1540483477;
      var3 ^= var3 >>> 15;
      return (float)(var3 & '\uffff') / 65535.0F;
   }

   private float m2902(double var1, double var3, double var5, double var7, float var9, double var10, double var12, double var14) {
      double var16 = var1 - var5;
      double var18 = var3 - var7;
      float var20 = this.m1840(var16, var18, var9);
      float var21 = this.f7772.m0946() ? (float)Math.pow((double)(1.0F - var20), 1.3) : 1.0F - var20 * 0.3F;
      float var22 = 0.0F;
      float var23 = (float)Math.sqrt(var16 * var16 + var18 * var18);
      if (this.f0126.m0946()) {
         float var24 = (float)(var10 % (double)this.f3127.m2298() * (double)this.f6676.m2298());
         var22 += Math.max(0.0F, 1.0F - Math.abs(var23 - var24) / 1.3F) * 1.4F;
      }

      if (this.f3609.m0946()) {
         double var32 = var16 * var12 + var18 * var14;
         double var26 = var10 * (double)6.0F % (double)(2.0F * var9) - (double)var9;
         var22 += (float)Math.max((double)0.0F, (double)1.0F - Math.abs(var32 - var26) / 0.9) * 1.6F;
      }

      for(com_sakura_ROOT.modules.C0526 var25 : this.f2055) {
         double var34 = var10 - var25.m3112();
         if (!(var34 > 1.6)) {
            double var28 = Math.hypot(var1 - var25.m2293(), var3 - var25.m2402());
            double var30 = var34 * (double)7.0F;
            var22 += (float)(Math.max((double)0.0F, (double)1.0F - Math.abs(var28 - var30) / 0.9) * ((double)1.0F - var34 / 1.6) * 1.6 * (double)var25.m0385());
         }
      }

      if (this.f7793.m0946()) {
         var22 += Math.max(0.0F, 1.0F - var23 / 1.8F);
      }

      if (this.f3730.m0946()) {
         var21 *= 0.7F + 0.3F * (float)Math.sin(var10 * 1.6);
      }

      if (this.f5368.m0946() && m1472((int)Math.floor(var1), (int)Math.floor(var3), (int)(var10 * (double)12.0F)) < 0.04F) {
         var21 *= 0.2F;
      }

      return var21 * this.f5022.m2298() * (1.0F + var22);
   }

   private int m0399(int var1, float var2) {
      float var3 = Math.max(0.0F, var2 - this.f5022.m2298());
      return C0067.m0399(C0067.m0957(var1, -1, Math.min(0.6F, var3 * 0.3F)), Math.min(1.0F, var2));
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null && f2862.field_1687 != null) {
         int var3 = this.f3793.m1886();
         this.m1117(var3);
         double var4 = f2862.field_1724.method_30950(var2).field_1352;
         double var6 = f2862.field_1724.method_30950(var2).field_1350;
         double var8 = Math.floor(f2862.field_1724.method_23318() + 0.01) + 0.015;
         double var10 = C0705.m1166();
         double var12 = Math.toRadians((double)f2862.field_1724.method_36454());
         double var14 = -Math.sin(var12);
         double var16 = Math.cos(var12);
         this.f2055.removeIf((var2x) -> var10 - var2x.m3112() > 1.7);
         String var18 = (String)this.uuWwpfPBXXZNBL.m1445();
         byte var19 = -1;
         switch (var18.hashCode()) {
            case -1992528846:
               if (var18.equals(f4208)) {
                  var19 = 7;
               }
               break;
            case -1678773574:
               if (var18.equals(f0700)) {
                  var19 = 4;
               }
               break;
            case -1301352427:
               if (var18.equals(f1816)) {
                  var19 = 3;
               }
               break;
            case -786828786:
               if (var18.equals(f5877)) {
                  var19 = 5;
               }
               break;
            case 72443:
               if (var18.equals(f3352)) {
                  var19 = 0;
               }
               break;
            case 78717670:
               if (var18.equals(FDdyhdxsrYymtcZYDZvsd)) {
                  var19 = 2;
               }
               break;
            case 78965795:
               if (var18.equals(f4427)) {
                  var19 = 1;
               }
               break;
            case 668852061:
               if (var18.equals(f6634)) {
                  var19 = 6;
               }
               break;
            case 859925258:
               if (var18.equals(f5651)) {
                  var19 = 8;
               }
         }

         switch (var19) {
            case 0 -> this.m0493(var3, var4, var6, var8, var10, var14, var16);
            case 1 -> this.m0910(var3, var4, var6, var8, var10, var14, var16, false);
            case 2 -> this.m0910(var3, var4, var6, var8, var10, var14, var16, true);
            case 3 -> this.m3176(var3, var4, var6, var8, var10, var14, var16);
            case 4 -> this.m1697(var3, var4, var6, var8, var10, var14, var16);
            case 5 -> this.m2490(var3, var4, var6, var8, var10, var14, var16);
            case 6 -> this.m2219(var3, var4, var6, var8, var10, var14, var16);
            case 7 -> this.m0521(var3, var4, var6, var8, var10, var14, var16);
            case 8 -> this.m3328(var3, var4, var6, var8, var10, var14, var16);
            default -> this.m1733(var3, var4, var6, var8, var10, var14, var16);
         }

         if (this.f1737.m0946()) {
            this.m0546(var3, var4, var6, var8, var10, var14, var16);
         }

      }
   }

   private void m1697(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      float var14 = this.f5038.m2298();
      int var15 = this.f7111.m1886();

      for(int var16 = -var1; var16 <= var1; ++var16) {
         for(int var17 = -var1; var17 <= var1; ++var17) {
            int var18 = this.f8256 + var16;
            int var19 = this.f5393 + var17;
            double var20 = (double)var18 + (double)0.5F - var2;
            double var22 = (double)var19 + (double)0.5F - var4;
            if (this.m1116(var20, var22, (float)var1)) {
               int var24 = this.m0277(var16, var17, var1);
               if (var24 != Integer.MIN_VALUE) {
                  int var25 = Math.floorDiv(var24, var15);
                  float var26 = this.m2902((double)var18 + (double)0.5F, (double)var19 + (double)0.5F, var2, var4, (float)var1, var8, var10, var12);
                  if (!(var26 < 0.02F)) {
                     double var27 = (double)var24 + 0.02;
                     int var29 = this.m0399(this.m3344(this.m1840(var20, var22, (float)var1), var20, var22, (double)var24, var6), var26);
                     int var30 = this.m0277(var16, var17 + 1, var1);
                     if (var30 != Integer.MIN_VALUE && Math.floorDiv(var30, var15) != var25) {
                        C0327.m2492((double)var18, Math.max(var27, (double)var30 + 0.02), (double)(var19 + 1), (double)(var18 + 1), Math.max(var27, (double)var30 + 0.02), (double)(var19 + 1), var14, var29);
                     }

                     int var31 = this.m0277(var16 + 1, var17, var1);
                     if (var31 != Integer.MIN_VALUE && Math.floorDiv(var31, var15) != var25) {
                        C0327.m2492((double)(var18 + 1), Math.max(var27, (double)var31 + 0.02), (double)var19, (double)(var18 + 1), Math.max(var27, (double)var31 + 0.02), (double)(var19 + 1), var14, var29);
                     }
                  }
               }
            }
         }
      }

   }

   private void m2490(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      float var14 = this.f5038.m2298();
      float var15 = this.f7471.m2298();

      for(int var16 = -var1; var16 <= var1; ++var16) {
         for(int var17 = -var1; var17 <= var1; ++var17) {
            if (!(m1472(this.f8256 + var16, this.f5393 + var17, 11) >= var15)) {
               int var18 = this.f8256 + var16;
               int var19 = this.f5393 + var17;
               double var20 = (double)var18 + (double)0.5F - var2;
               double var22 = (double)var19 + (double)0.5F - var4;
               if (this.m1116(var20, var22, (float)var1)) {
                  double var24 = this.m1827((double)var18 + (double)0.5F, (double)var19 + (double)0.5F, var1, var6);
                  if (!Double.isNaN(var24)) {
                     float var26 = this.m2902((double)var18 + (double)0.5F, (double)var19 + (double)0.5F, var2, var4, (float)var1, var8, var10, var12);
                     if (!(var26 < 0.02F)) {
                        int var27 = this.m0399(this.m3344(this.m1840(var20, var22, (float)var1), var20, var22, var24, var6), var26);
                        C0327.m2879(C0760.a, (double)var18 + (double)0.5F, var24 + 0.01, (double)var19 + (double)0.5F, 0.6F, 0.0F, C0067.m0399(var27, 0.5F), true);
                        C0327.m2879(C0760.b, (double)var18 + (double)0.5F, var24 + 0.02, (double)var19 + (double)0.5F, 0.22F, 0.0F, var27, true);

                        for(int[] var31 : new int[][]{{3, 0}, {0, 3}, {2, 2}}) {
                           for(int var32 = 1; var32 <= 4; ++var32) {
                              int var33 = var16 + var31[0] * var32;
                              int var34 = var17 + var31[1] * var32;
                              if (var33 > var1 || var34 > var1) {
                                 break;
                              }

                              if (m1472(this.f8256 + var33, this.f5393 + var34, 11) < var15) {
                                 double var35 = this.m1827((double)(this.f8256 + var33) + (double)0.5F, (double)(this.f5393 + var34) + (double)0.5F, var1, var6);
                                 if (!Double.isNaN(var35)) {
                                    float var37 = (float)Math.max((double)0.0F, (double)1.0F - Math.abs(((double)m1472(var18, var19, var33 + var34) + var8 * 0.6) % (double)1.0F - (double)0.5F) * (double)8.0F);
                                    C0327.m2492((double)var18 + (double)0.5F, var24 + 0.01, (double)var19 + (double)0.5F, (double)(this.f8256 + var33) + (double)0.5F, var35 + 0.01, (double)(this.f5393 + var34) + (double)0.5F, var14 * 0.7F, this.m0399(C0067.m0957(var27, -1, var37 * 0.7F), Math.min(1.0F, var26 * 0.6F + var37)));
                                 }
                                 break;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

   }

   private void m2219(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      int var14 = Math.max(24, var1 * 6);
      float var15 = this.f5038.m2298();
      double var16 = var6;

      for(int var18 = 0; var18 < var14; ++var18) {
         double var19 = (double)var18 * Math.PI * (double)2.0F / (double)var14;
         double var21 = Math.cos(var19);
         double var23 = Math.sin(var19);
         float var25 = 0.5F + 0.5F * (float)(Math.sin(var19 * (double)5.0F + var8 * (double)3.0F) * (double)0.5F + Math.sin(var19 * (double)11.0F - var8 * (double)4.0F) * 0.3 + Math.sin(var8 * (double)6.0F + (double)var18) * 0.2);
         double var26 = (double)var1 * (0.2 + 0.8 * (double)var25);
         int var28 = Math.max(4, (int)var26);
         double[] var29 = new double[var28 + 1];
         double[] var30 = new double[var28 + 1];
         double[] var31 = new double[var28 + 1];
         float[] var32 = new float[var28 + 1];
         int[] var33 = new int[var28 + 1];

         for(int var34 = 0; var34 <= var28; ++var34) {
            double var35 = var26 * (double)var34 / (double)var28;
            double var37 = var2 + var21 * var35;
            double var39 = var4 + var23 * var35;
            double var41 = this.m1827(var37, var39, var1, var16);
            if (Double.isNaN(var41)) {
               var41 = var16;
            }

            float var43 = this.m2902(var37, var39, var2, var4, (float)var1, var8, var10, var12);
            float var44 = (float)(var35 / (double)var1);
            var29[var34] = var37;
            var30[var34] = var41 + 0.02;
            var31[var34] = var39;
            var32[var34] = var15 * (1.2F - var44);
            var33[var34] = this.m0399(this.m3344(var44, var21, var23, var41, var16), var43 * (0.5F + var25));
         }

         C0327.m2274(var29, var30, var31, var28 + 1, var32, var33, C0760.b);
      }

   }

   private void m0521(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      float var14 = this.f5038.m2298();

      for(int var15 = -var1; var15 <= var1; ++var15) {
         for(int var16 = -var1; var16 <= var1; ++var16) {
            int var17 = this.f8256 + var15;
            int var18 = this.f5393 + var16;
            double var19 = (double)var17 + (double)0.5F - var2;
            double var21 = (double)var18 + (double)0.5F - var4;
            if (this.m1116(var19, var21, (float)var1)) {
               double var23 = this.m1827((double)var17 + (double)0.5F, (double)var18 + (double)0.5F, var1, var6);
               if (!Double.isNaN(var23)) {
                  int var25 = this.m3227(var17, var18, var1);
                  int var26 = this.m3227(var17, var18 + 1, var1);
                  int var27 = this.m3227(var17 + 1, var18, var1);
                  float var28 = this.m2902((double)var17 + (double)0.5F, (double)var18 + (double)0.5F, var2, var4, (float)var1, var8, var10, var12);
                  if (!(var28 < 0.02F)) {
                     float var29 = (float)(var25 % 97) / 97.0F;
                     int var30 = this.m0399(this.m3344(var29, var19, var21, var23, var6), var28);
                     if (var26 != var25) {
                        C0327.m2492((double)var17, var23 + 0.02, (double)(var18 + 1), (double)(var17 + 1), var23 + 0.02, (double)(var18 + 1), var14, var30);
                     }

                     if (var27 != var25) {
                        C0327.m2492((double)(var17 + 1), var23 + 0.02, (double)var18, (double)(var17 + 1), var23 + 0.02, (double)(var18 + 1), var14, var30);
                     }

                     if (this.mvdjSKQLxVSyuYK.m0946() && var25 == this.m1303(var17, var18, var1) && var28 > 0.3F) {
                        C0327.m2879(C0760.a, (double)var17 + (double)0.5F, var23 + 0.03, (double)var18 + (double)0.5F, 0.5F, 0.0F, C0067.m0399(var30, 0.5F), true);
                     }
                  }
               }
            }
         }
      }

   }

   private int m3227(int var1, int var2, int var3) {
      int var4 = 0;
      double var5 = 1.0E18;
      int var7 = Math.max(3, (int)((double)1.0F / (double)this.f7471.m2298()));
      int var8 = Math.floorDiv(var1, var7);
      int var9 = Math.floorDiv(var2, var7);

      for(int var10 = -1; var10 <= 1; ++var10) {
         for(int var11 = -1; var11 <= 1; ++var11) {
            int var12 = var8 + var10;
            int var13 = var9 + var11;
            double var14 = (double)(((float)var12 + m1472(var12, var13, 1)) * (float)var7);
            double var16 = (double)(((float)var13 + m1472(var12, var13, 2)) * (float)var7);
            double var18 = ((double)var1 - var14) * ((double)var1 - var14) + ((double)var2 - var16) * ((double)var2 - var16);
            if (var18 < var5) {
               var5 = var18;
               var4 = var12 * 73856093 ^ var13 * 19349663;
            }
         }
      }

      return var4;
   }

   private int m1303(int var1, int var2, int var3) {
      return this.m3227(var1, var2, var3);
   }

   private void m3328(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      byte var14 = 5;
      float var15 = this.f5038.m2298();

      for(int var16 = 0; var16 < var14; ++var16) {
         double var17 = (var8 * 0.4 + (double)var16 / (double)var14) % (double)1.0F;
         double var19 = var17 * (double)var1;
         if (!(var19 < (double)0.5F)) {
            int var21 = (int)Math.max((double)24.0F, var19 * (double)8.0F);
            float var22 = (float)Math.sin(var17 * Math.PI);
            double[] var23 = new double[var21 + 1];
            double[] var24 = new double[var21 + 1];
            double[] var25 = new double[var21 + 1];
            float[] var26 = new float[var21 + 1];
            int[] var27 = new int[var21 + 1];

            for(int var28 = 0; var28 <= var21; ++var28) {
               double var29 = (double)var28 * Math.PI * (double)2.0F / (double)var21;
               double var31 = var2 + Math.cos(var29) * var19;
               double var33 = var4 + Math.sin(var29) * var19;
               double var35 = this.m1827(var31, var33, var1, var6);
               if (Double.isNaN(var35)) {
                  var35 = var6;
               }

               float var37 = this.m2902(var31, var33, var2, var4, (float)var1, var8, var10, var12) * var22;
               var23[var28] = var31;
               var24[var28] = var35 + 0.02;
               var25[var28] = var33;
               var26[var28] = var15;
               var27[var28] = this.m0399(this.m3344((float)var17, Math.cos(var29), Math.sin(var29), var35, var6), var37);
            }

            C0327.m2274(var23, var24, var25, var21 + 1, var26, var27, C0760.b);
         }
      }

   }

   private void m0546(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      byte var14 = 2;
      float var15 = this.f2605.m2298();

      for(int var16 = -var1; var16 <= var1; var16 += var14) {
         for(int var17 = -var1; var17 <= var1; var17 += var14) {
            int var18 = this.f8256 + var16;
            int var19 = this.f5393 + var17;
            double var20 = (double)var18 + (double)0.5F - var2;
            double var22 = (double)var19 + (double)0.5F - var4;
            if (this.m1116(var20, var22, (float)var1)) {
               double var24 = this.m1827((double)var18 + (double)0.5F, (double)var19 + (double)0.5F, var1, var6);
               if (!Double.isNaN(var24)) {
                  float var26 = this.m2902((double)var18 + (double)0.5F, (double)var19 + (double)0.5F, var2, var4, (float)var1, var8, var10, var12);
                  float var27 = var26 - this.f5022.m2298();
                  if (!(var27 < 0.35F)) {
                     int var28 = this.m0399(this.m3344(this.m1840(var20, var22, (float)var1), var20, var22, var24, var6), var26);
                     double var29 = var24 + (double)(var15 * Math.min(1.5F, var27));
                     C0327.m0029((double)var18 + 0.4, var24, (double)var19 + (double)0.5F, C0067.m0399(var28, 0.6F), (double)var18 + 0.6, var24, (double)var19 + (double)0.5F, C0067.m0399(var28, 0.6F), (double)var18 + 0.6, var29, (double)var19 + (double)0.5F, C0067.m2644(var28, 0), (double)var18 + 0.4, var29, (double)var19 + (double)0.5F, C0067.m2644(var28, 0), true);
                     C0327.m0029((double)var18 + (double)0.5F, var24, (double)var19 + 0.4, C0067.m0399(var28, 0.6F), (double)var18 + (double)0.5F, var24, (double)var19 + 0.6, C0067.m0399(var28, 0.6F), (double)var18 + (double)0.5F, var29, (double)var19 + 0.6, C0067.m2644(var28, 0), (double)var18 + (double)0.5F, var29, (double)var19 + 0.4, C0067.m2644(var28, 0), true);
                  }
               }
            }
         }
      }

   }

   private void m1733(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      int var14 = this.f4353.m1886();
      float var15 = this.f5038.m2298();
      String var16 = (String)this.uuWwpfPBXXZNBL.m1445();
      boolean var17 = var16.equals(f1740) || var16.equals(f6868);
      boolean var18 = var16.equals(f4891) || var16.equals(f6868);

      for(int var19 = -var1; var19 <= var1; ++var19) {
         for(int var20 = -var1; var20 <= var1; ++var20) {
            int var21 = this.f8256 + var19;
            int var22 = this.f5393 + var20;
            double var23 = (double)var21 + (double)0.5F - var2;
            double var25 = (double)var22 + (double)0.5F - var4;
            if (this.m1116(var23, var25, (float)var1)) {
               double var27 = this.m1827((double)var21 + (double)0.5F, (double)var22 + (double)0.5F, var1, var6);
               if (!Double.isNaN(var27)) {
                  float var29 = this.m1840(var23, var25, (float)var1);
                  float var30 = this.m2902((double)var21 + (double)0.5F, (double)var22 + (double)0.5F, var2, var4, (float)var1, var8, var10, var12);
                  if (!(var30 < 0.02F)) {
                     int var31 = this.m0399(this.m3344(var29, var23, var25, var27, var6), var30);
                     boolean var32 = Math.floorMod(var22, var14) == 0;
                     boolean var33 = Math.floorMod(var21, var14) == 0;
                     byte var35 = -1;
                     switch (var16.hashCode()) {
                        case -1901891230:
                           if (var16.equals(f1225)) {
                              var35 = 1;
                           }
                           break;
                        case -1847355447:
                           if (var16.equals(f7624)) {
                              var35 = 2;
                           }
                           break;
                        case 80810853:
                           if (var16.equals(f3493)) {
                              var35 = 0;
                           }
                     }

                     switch (var35) {
                        case 0:
                           if (var32 && var33) {
                              float var41 = (float)var14 * 0.46F;
                              double var37 = (double)var21 + (double)var14 / (double)2.0F;
                              double var44 = (double)var22 + (double)var14 / (double)2.0F;
                              C0327.m2820(var37 - (double)var41, var27 - 0.01, var44 - (double)var41, var37 + (double)var41, var27, var44 + (double)var41, C0067.m0399(var31, 0.35F), 0, var31, var15);
                           }
                           break;
                        case 1:
                           double var36 = var8 * 1.3;
                           float var38 = (float)((Math.sin((double)var21 * 0.35 + var36) + Math.sin((double)var22 * 0.31 - var36 * 0.8) + Math.sin((double)(var21 + var22) * 0.22 + var36 * 1.4)) / (double)6.0F + (double)0.5F);
                           int var39 = C0819.m0946() ? C0819.m0511(var38 * 2.0F) : C0067.m0957(this.m3344(0.0F, (double)0.0F, (double)0.0F, var27, var6), this.m3344(1.0F, (double)0.0F, (double)0.0F, var27, var6), var38);
                           int var40 = C0067.m0399(var39, Math.min(1.0F, var30) * 0.45F);
                           C0327.m0029((double)var21 + 0.04, var27, (double)var22 + 0.04, var40, (double)var21 + 0.96, var27, (double)var22 + 0.04, var40, (double)var21 + 0.96, var27, (double)var22 + 0.96, var40, (double)var21 + 0.04, var27, (double)var22 + 0.96, var40, true);
                           break;
                        case 2:
                           this.m2121(var21, var22, var27, var19, var20, var1, var31, var30, var8, var15, var6);
                           break;
                        default:
                           if (var17) {
                              if (var32) {
                                 C0327.m2492((double)var21, var27, (double)var22, (double)(var21 + 1), var27, (double)var22, var15, var31);
                              }

                              if (var33) {
                                 C0327.m2492((double)var21, var27, (double)var22, (double)var21, var27, (double)(var22 + 1), var15, var31);
                              }

                              double var42 = this.m1827((double)var21 + (double)0.5F, (double)var22 + (double)1.5F, var1, var6);
                              if (Math.floorMod(var22 + 1, var14) == 0 && (Double.isNaN(var42) || Math.abs(var42 - var27) > 0.01)) {
                                 C0327.m2492((double)var21, var27, (double)(var22 + 1), (double)(var21 + 1), var27, (double)(var22 + 1), var15, var31);
                              }

                              double var43 = this.m1827((double)var21 + (double)1.5F, (double)var22 + (double)0.5F, var1, var6);
                              if (Math.floorMod(var21 + 1, var14) == 0 && (Double.isNaN(var43) || Math.abs(var43 - var27) > 0.01)) {
                                 C0327.m2492((double)(var21 + 1), var27, (double)var22, (double)(var21 + 1), var27, (double)(var22 + 1), var15, var31);
                              }
                           }

                           if (var32 && var33 && (var18 || this.mvdjSKQLxVSyuYK.m0946() && var30 > 0.3F)) {
                              C0327.m2879(var18 ? C0760.b : C0760.a, (double)var21, var27 + 0.002, (double)var22, var18 ? 0.18F : 0.6F, 0.0F, var18 ? var31 : C0067.m0399(var31, 0.5F), true);
                           }
                     }
                  }
               }
            }
         }
      }

   }

   private void m2121(int var1, int var2, double var3, int var5, int var6, int var7, int var8, float var9, double var10, float var12, double var13) {
      float var15 = m1472(var1, var2, 1);
      float var16 = m1472(var1, var2, 2);
      double var17 = var10 * 0.8 * Math.max(0.1, (double)this.f7876.m2298());
      if (var15 < 0.38F) {
         float var19 = (float)Math.max((double)0.0F, (double)1.0F - Math.abs(((double)m1472(var1, var2, 3) + var17) % (double)1.0F - (double)0.5F) * (double)7.0F);
         C0327.m2492((double)var1 + (double)0.5F, var3, (double)var2 + (double)0.5F, (double)var1 + (double)1.5F, var3, (double)var2 + (double)0.5F, var12, this.m0399(C0067.m0957(var8, -1, var19 * 0.6F), Math.min(1.0F, var9 + var19)));
      }

      if (var16 < 0.38F) {
         float var20 = (float)Math.max((double)0.0F, (double)1.0F - Math.abs(((double)m1472(var1, var2, 4) + var17) % (double)1.0F - (double)0.5F) * (double)7.0F);
         C0327.m2492((double)var1 + (double)0.5F, var3, (double)var2 + (double)0.5F, (double)var1 + (double)0.5F, var3, (double)var2 + (double)1.5F, var12, this.m0399(C0067.m0957(var8, -1, var20 * 0.6F), Math.min(1.0F, var9 + var20)));
      }

      if (m1472(var1, var2, 5) < 0.1F) {
         C0327.m2879(C0760.j, (double)var1 + (double)0.5F, var3 + 0.002, (double)var2 + (double)0.5F, 0.38F, 0.0F, var8, true);
         C0327.m2879(C0760.b, (double)var1 + (double)0.5F, var3 + 0.003, (double)var2 + (double)0.5F, 0.16F, 0.0F, var8, true);
      }

   }

   private void m0493(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      double var14 = 0.62 * (double)this.f4353.m1886();
      double var16 = Math.sqrt((double)3.0F) * var14;
      double var18 = (double)1.5F * var14;
      float var20 = this.f5038.m2298();
      int var21 = (int)Math.ceil((double)var1 / var18) + 1;
      int var22 = (int)Math.floor(var4 / var18);
      double var23 = var8 * 0.05 * (double)this.f7876.m2298();

      for(int var25 = var22 - var21; var25 <= var22 + var21; ++var25) {
         double var26 = (double)var25 * var18;
         double var28 = (var25 & 1) == 0 ? (double)0.0F : var16 / (double)2.0F;
         int var30 = (int)Math.floor((var2 - var28) / var16);

         for(int var31 = var30 - var21; var31 <= var30 + var21; ++var31) {
            double var32 = (double)var31 * var16 + var28;
            double var34 = var32 - var2;
            double var36 = var26 - var4;
            if (this.m1116(var34, var36, (float)var1)) {
               double var38 = this.m1827(var32, var26, var1, var6);
               if (!Double.isNaN(var38)) {
                  float var40 = this.m2902(var32, var26, var2, var4, (float)var1, var8, var10, var12);
                  if (!(var40 < 0.02F)) {
                     int var41 = this.m0399(this.m3344(this.m1840(var34, var36, (float)var1), var34, var36, var38, var6), var40);
                     double var42 = m1472(var31, var25, 7) < 0.08F ? (double)0.5F + (double)0.5F * Math.sin(var8 * (double)3.0F + (double)var31) : (double)0.0F;

                     for(int var44 = 0; var44 < 6; ++var44) {
                        double var45 = (Math.PI / 6D) + (double)var44 * Math.PI / (double)3.0F + var23;
                        double var47 = var45 + (Math.PI / 3D);
                        double var49 = var14 * 0.96;
                        C0327.m2492(var32 + Math.cos(var45) * var49, var38, var26 + Math.sin(var45) * var49, var32 + Math.cos(var47) * var49, var38, var26 + Math.sin(var47) * var49, var20, var41);
                     }

                     if (var42 > (double)0.0F || this.mvdjSKQLxVSyuYK.m0946()) {
                        C0327.m2879(C0760.a, var32, var38 + 0.002, var26, (float)(var14 * 1.6), 0.0F, C0067.m0399(var41, (float)((double)0.25F + var42 * (double)0.5F)), true);
                     }
                  }
               }
            }
         }
      }

   }

   private void m0910(int var1, double var2, double var4, double var6, double var8, double var10, double var12, boolean var14) {
      float var15 = this.f5038.m2298();
      int var16 = this.f4353.m1886();
      double var17 = var14 ? (double)(3 * var16) : (double)1.5F * (double)var16;

      for(double var19 = var17; var19 <= (double)var1; var19 += var17) {
         int var21 = (int)Math.max((double)24.0F, var19 * (double)10.0F);
         double var22 = var14 ? (double)0.0F : var8 * 0.4 * (double)this.f7876.m2298() * (double)((int)(var19 / var17) % 2 == 0 ? 1 : -1);

         for(int var24 = 0; var24 < var21; ++var24) {
            if (var14 || var24 % 6 != 5) {
               double var25 = var22 + (double)var24 * Math.PI * (double)2.0F / (double)var21;
               double var27 = var22 + (double)(var24 + 1) * Math.PI * (double)2.0F / (double)var21;
               double var29 = var2 + Math.cos(var25) * var19;
               double var31 = var4 + Math.sin(var25) * var19;
               double var33 = var2 + Math.cos(var27) * var19;
               double var35 = var4 + Math.sin(var27) * var19;
               double var37 = this.m1827(var29, var31, var1, var6);
               double var39 = this.m1827(var33, var35, var1, var6);
               if (!Double.isNaN(var37) && !Double.isNaN(var39)) {
                  float var41 = this.m2902(var29, var31, var2, var4, (float)(var1 + 1), var8, var10, var12);
                  int var42 = this.m0399(this.m3344((float)(var19 / (double)var1), var29 - var2, var31 - var4, var37, var6), var41);
                  C0327.m2492(var29, var37, var31, var33, var39, var35, var15, var42);
               }
            }
         }
      }

      if (var14) {
         int var43 = this.m0399(this.m3344(0.5F, (double)1.0F, (double)0.0F, var6, var6), this.f5022.m2298() * 0.6F);
         C0327.m2492(var2 - (double)var1, var6, var4, var2 + (double)var1, var6, var4, var15 * 0.8F, var43);
         C0327.m2492(var2, var6, var4 - (double)var1, var2, var6, var4 + (double)var1, var15 * 0.8F, var43);
         double var20 = var8 * 1.6 * Math.max(0.1, (double)this.f7876.m2298());

         for(int var44 = 0; var44 < 18; ++var44) {
            double var23 = var20 - (double)var44 * 0.045;
            float var47 = 1.0F - (float)var44 / 18.0F;
            int var26 = this.m0399(this.m3344(0.2F, Math.cos(var23), Math.sin(var23), var6, var6), this.f5022.m2298() * var47 * 1.3F);
            C0327.m2492(var2, var6 + 0.01, var4, var2 + Math.cos(var23) * (double)var1, var6 + 0.01, var4 + Math.sin(var23) * (double)var1, var15 * (var44 == 0 ? 2.2F : 1.2F), var26);
         }

         for(int var45 = 0; var45 < 9; ++var45) {
            double var46 = (double)m1472(var45, 3, 9) * Math.PI * (double)2.0F;
            double var48 = ((double)0.25F + (double)m1472(var45, 5, 11) * 0.7) * (double)var1;
            double var49 = ((var20 - var46) % (Math.PI * 2D) + (Math.PI * 2D)) % (Math.PI * 2D);
            float var50 = (float)Math.max((double)0.0F, (double)1.0F - var49 / (double)2.5F);
            if (var50 > 0.02F) {
               int var30 = this.m0399(this.m3344(0.1F, (double)1.0F, (double)0.0F, var6, var6), var50 * 1.5F);
               C0327.m2879(C0760.a, var2 + Math.cos(var46) * var48, var6 + 0.012, var4 + Math.sin(var46) * var48, 0.9F, 0.0F, var30, true);
            }
         }

      }
   }

   private void m3176(int var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      float var14 = this.f5038.m2298();
      int var15 = this.f4353.m1886();
      double var16 = (double)this.f3454.m2298();
      int var18 = (int)Math.floor(var2);
      int var19 = (int)Math.floor(var4);

      for(int var20 = -var1; var20 <= var1; ++var20) {
         for(int var21 = -var1; var21 <= var1; ++var21) {
            int var22 = var18 + var20;
            int var23 = var19 + var21;
            double var24 = (double)var22 - var2;
            double var26 = (double)var23 - var4;
            if (this.m1116(var24, var26, (float)var1)) {
               double var28 = m1325((double)var22, (double)var23, var2, var4, var1, var6, var8, var16);
               float var30 = this.m1840(var24, var26, (float)var1);
               float var31 = this.m2902((double)var22, (double)var23, var2, var4, (float)var1, var8, var10, var12);
               if (!(var31 < 0.02F)) {
                  int var32 = this.m0399(this.m3344(var30, var24, var26, var28, var6), var31);
                  if (Math.floorMod(var23, var15) == 0) {
                     C0327.m2492((double)var22, var28, (double)var23, (double)(var22 + 1), m1325((double)(var22 + 1), (double)var23, var2, var4, var1, var6, var8, var16), (double)var23, var14, var32);
                  }

                  if (Math.floorMod(var22, var15) == 0) {
                     C0327.m2492((double)var22, var28, (double)var23, (double)var22, m1325((double)var22, (double)(var23 + 1), var2, var4, var1, var6, var8, var16), (double)(var23 + 1), var14, var32);
                  }
               }
            }
         }
      }

      if (this.f7736.m0946()) {
         this.m1379(var2, var6, var4, var10, var12);
      }

   }

   private static double m1325(double var0, double var2, double var4, double var6, int var8, double var9, double var11, double var13) {
      double var15 = Math.hypot(var0 - var4, var2 - var6) / (double)var8;
      double var17 = Math.sin(var0 * 0.55 + var11 * 1.2) * Math.cos(var2 * 0.45 - var11 * 0.9) * (double)0.5F + (double)0.5F;
      return var9 + var13 * var17 * Math.pow(var15, 1.6);
   }

   private void m1379(double var1, double var3, double var5, double var7, double var9) {
      double var11 = (double)70.0F;
      double var13 = var1;
      double var15 = var5 - var11;
      double var17 = var3 + (double)14.0F;
      double var19 = var1 - var1;
      double var21 = var15 - var5;
      double var23 = Math.hypot(var19, var21);
      double var25 = -var21 / var23;
      double var27 = var19 / var23;
      double var29 = (double)16.0F;
      int var31 = C0819.m0946() ? C0819.m0511(0.0F) : -8090;
      int var32 = C0819.m0946() ? C0819.m0511(0.3F) : -49766;
      C0327.m1911(C0760.a, var1, var17, var15, (float)(var29 * 3.2), 0.0F, C0067.m0399(var32, 0.35F), true);
      byte var33 = 24;

      for(int var34 = 0; var34 < var33; ++var34) {
         double var35 = (double)var34 / (double)var33;
         double var37 = (double)(var34 + 1) / (double)var33;
         double var39 = var29 - var35 * (double)2.0F * var29;
         double var41 = var29 - var37 * (double)2.0F * var29;
         if (!(var35 > (double)0.5F) || var34 % 3 != 0) {
            double var43 = Math.sqrt(Math.max((double)0.0F, var29 * var29 - var39 * var39));
            double var45 = Math.sqrt(Math.max((double)0.0F, var29 * var29 - var41 * var41));
            int var47 = C0067.m0957(var31, var32, (float)var35);
            int var48 = C0067.m0957(var31, var32, (float)var37);
            C0327.m0029(var13 - var25 * var43, var17 + var39, var15 - var27 * var43, var47, var13 + var25 * var43, var17 + var39, var15 + var27 * var43, var47, var13 + var25 * var45, var17 + var41, var15 + var27 * var45, var48, var13 - var25 * var45, var17 + var41, var15 - var27 * var45, var48, true);
         }
      }

   }

   static {
      f0576 = f1284[0];
      f8054 = f1284[1];
      f7237 = f1284[2];
      f3689 = f1284[3];
      f5572 = f1284[4];
      f1271 = f1284[5];
      f3692 = f1284[6];
      f4164 = f1284[7];
      f4003 = f1284[8];
      f2314 = f1284[9];
      f1385 = f1284[10];
      f6830 = f1284[11];
      f0337 = f1284[12];
      f7853 = f1284[13];
      f6537 = f1284[14];
      f1003 = f1284[15];
      f5362 = f1284[16];
      f6195 = f1284[17];
      f7985 = f1284[18];
      f6095 = f1284[19];
      f7824 = f1284[20];
      f3764 = f1284[21];
      f6372 = f1284[22];
      f6874 = f1284[23];
      f2311 = f1284[24];
      f2592 = f1284[25];
      f1844 = f1284[26];
      f8139 = f1284[27];
      f2516 = f1284[28];
      f0764 = f1284[29];
      f0900 = f1284[30];
      f5511 = f1284[31];
      f0118 = f1284[32];
      f3242 = f1284[33];
      f6332 = f1284[34];
      f8061 = f1284[35];
      f6622 = f1284[36];
      f6501 = f1284[37];
      f5951 = f1284[38];
      f3195 = f1284[39];
      f6043 = f1284[40];
      f7837 = f1284[41];
      f2854 = f1284[42];
      f7874 = f1284[43];
      f3304 = f1284[44];
      f2534 = f1284[45];
      f0439 = f1284[46];
      f1896 = f1284[47];
      f1340 = f1284[48];
      f4747 = f1284[49];
      f4105 = f1284[50];
      f5761 = f1284[51];
      f6632 = f1284[52];
      f0004 = f1284[53];
      f4777 = f1284[54];
      ihsidacFPTrauBgshixZ = f1284[55];
      f3809 = f1284[56];
      f4504 = f1284[57];
      f0331 = f1284[58];
      f6148 = f1284[59];
      f4779 = f1284[60];
      f2975 = f1284[61];
      f8450 = f1284[62];
      f4077 = f1284[63];
      f8381 = f1284[64];
      f1339 = f1284[65];
      f7032 = f1284[66];
      f4817 = f1284[67];
      f4391 = f1284[68];
      f8504 = f1284[69];
      f4656 = f1284[70];
      f1656 = f1284[71];
      f3469 = f1284[72];
      f8215 = f1284[73];
      f6222 = f1284[74];
      f2857 = new String[]{f0576, f8054, f7237, f3689, f5572, f1271, f3692, f4164, f4003, f2314, f1385, f6830, f0337, f7853, f6537, f1003, f5362, f6195, f7985, f6095, f7824, f3764, f6372, f6874, f2311, f2592, f1844, f8139, f2516, f0764, f0900, f5511, f0118, f3242, f6332, f8061, f6622, f6501, f5951, f3195, f6043, f7837, f2854, f7874, f3304, f2534, f0439, f1896, f1340, f4747, f4105, f5761, f6632, f0004, f4777, ihsidacFPTrauBgshixZ, f3809, f4504, f0331, f6148, f4779, f2975, f8450, f4077, f8381, f1339, f7032, f4817, f4391, f8504, f4656, f1656, f3469, f8215, f6222};
      f0644 = f2857[0];
      f4339 = f2857[1];
      f3781 = f2857[2];
      f1740 = f2857[3];
      f4891 = f2857[4];
      f6868 = f2857[5];
      f3493 = f2857[6];
      f1225 = f2857[7];
      f3352 = f2857[8];
      f7624 = f2857[9];
      f4427 = f2857[10];
      FDdyhdxsrYymtcZYDZvsd = f2857[11];
      f1816 = f2857[12];
      f0700 = f2857[13];
      f5877 = f2857[14];
      f6634 = f2857[15];
      f4208 = f2857[16];
      f5651 = f2857[17];
      f7954 = f2857[18];
      f2642 = f2857[19];
      f5591 = f2857[20];
      f5874 = f2857[21];
      f3875 = f2857[22];
      f1798 = f2857[23];
      f8021 = f2857[24];
      f5289 = f2857[25];
      f4858 = f2857[26];
      f2766 = f2857[27];
      f7436 = f2857[28];
      f7990 = f2857[29];
      f4703 = f2857[30];
      f7233 = f2857[31];
      f4259 = f2857[32];
      f5316 = f2857[33];
      f4769 = f2857[34];
      f1115 = f2857[35];
      f0774 = f2857[36];
      f0871 = f2857[37];
      f3025 = f2857[38];
      f4441 = f2857[39];
      f2325 = f2857[40];
      f7915 = f2857[41];
      f5613 = f2857[42];
      f6567 = f2857[43];
      f7081 = f2857[44];
      f2774 = f2857[45];
      f8384 = f2857[46];
      f0609 = f2857[47];
      f8069 = f2857[48];
      f7304 = f2857[49];
      f5544 = f2857[50];
      f5446 = f2857[51];
      f5581 = f2857[52];
      f6973 = f2857[53];
      f6246 = f2857[54];
      f4032 = f2857[55];
      f8004 = f2857[56];
      f3475 = f2857[57];
      f5268 = f2857[58];
      f2407 = f2857[59];
      f3501 = f2857[60];
      f7326 = f2857[61];
      f8418 = f2857[62];
      tNFBowzjQUVxgjiZ = f2857[63];
      f7477 = f2857[64];
      f1607 = f2857[65];
      f8064 = f2857[66];
      f7009 = f2857[67];
      f4610 = f2857[68];
      f0973 = f2857[69];
      f8465 = f2857[70];
      f6240 = f2857[71];
      f4289 = f2857[72];
      f7632 = f2857[73];
      f1599 = f2857[74];
   }

   // $FF: synthetic method
   private static int m0375(int var0) {
      return var0 ^ 1541695194;
   }

   // $FF: synthetic method
   private static int m1057(int var0) {
      return var0 ^ 1634558443;
   }

   // $FF: synthetic method
   private static int m3361(int var0) {
      return var0 ^ 1980527965;
   }
}
