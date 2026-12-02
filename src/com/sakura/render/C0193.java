package com.sakura.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import com.sakura.internal.C0552;
import com.sakura.events.Events;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import net.minecraft.class_10799;
import net.minecraft.class_12137;
import net.minecraft.class_12247;
import net.minecraft.class_1921;
import net.minecraft.class_290;
import net.minecraft.class_2960;

public final class C0193 {
   public static final class_2960 f0103;
   public static final class_2960 f1910;
   public static final RenderPipeline f8482;
   public static final RenderPipeline f2382;
   public static final RenderPipeline f1891;
   public static final RenderPipeline f3630;
   public static final RenderPipeline f3623;
   public static final RenderPipeline f7575;
   public static final RenderPipeline f5419;
   public static final RenderPipeline f3888;
   public static final class_1921 f2899;
   public static final class_1921 f0690;
   public static final class_2960 f4773;
   public static final class_1921 f5158;
   public static final class_1921 f2261;
   public static final class_1921 f6496;
   // $FF: synthetic field
   private static final String[] f0532;
   // $FF: synthetic field
   private static final String f6495;
   // $FF: synthetic field
   private static final String f1355;
   // $FF: synthetic field
   private static final String f0761;
   // $FF: synthetic field
   private static final String f6803;
   // $FF: synthetic field
   private static final String f1344;
   // $FF: synthetic field
   private static final String f8519;
   // $FF: synthetic field
   private static final String f3323;
   // $FF: synthetic field
   private static final String f7920;
   // $FF: synthetic field
   private static final String f0715;
   // $FF: synthetic field
   private static final String f5515;
   // $FF: synthetic field
   private static final String f1986;
   // $FF: synthetic field
   private static final String f6389;
   // $FF: synthetic field
   private static final String f3627;
   // $FF: synthetic field
   private static final String f7669;
   // $FF: synthetic field
   private static final String f0756;
   // $FF: synthetic field
   private static final String f3721;
   // $FF: synthetic field
   private static final String f8229;
   // $FF: synthetic field
   private static final String f5121;
   // $FF: synthetic field
   private static final String f3101;
   // $FF: synthetic field
   private static final String f7103;
   // $FF: synthetic field
   private static final String f2185;
   // $FF: synthetic field
   private static final String f6373;
   // $FF: synthetic field
   private static final String f4795;
   // $FF: synthetic field
   private static final String[] f4355 = C0552.m2330("jVQFEXblGAWvxHTMBR+Rzv02ndRsf2QOaiT+krfMipV7SfNnmXAQW8J+Hj/3UKfNLJ+l5HeF6Y8i07TWnNq2yxQPtpleLOlhsY/MxGvvMz4+ERaUvkkt00e6Qo3PEv82LSLnwys7Qb9qV/4IjemIv5zgN8d+A3YpWuG1UwCsKGnXvqNTJ0B5KIXk7VkLCsHpoy+QZ8W7NYQ9yBq2O9lbd6jWRJ+HcLMF5wnyBclI9byrcEAyGylBqoQkHYX4k5MekMcNBTGWdJIiwET50IW/ssD47wnUW69bhJUjprnYtU485MO5EhKCB5Y0szsmqs+DRSRMNcIeXiiZc1xa1vU0TIxJ6pWJa4xQZizehVRuzL38FmJz9f4pLjohPQy6q+vRprFaKMmGBC7Zyli3FyuiONoad3afTrz8+gXwogb1qzXRDtD842KFoDt9tqdWqZWgeszy5GdeH6of0oJMlu+fmOV5VN3HIRdeGaBmM9IxiJAjKWIIZvZ1xQdt121mzfjzRUmsNMlt8kUsP8k2IoN2Kr0tMFByRrGtJu2zMGYkc5Xozy3nrHsn6iO01iYkCmiLnwe2WTG4/mGLcp6GfqX9iQxyhhlwWTy2vVMoSaSX/UeJhwu6PYh8xbhUCvrTdv/tjujxRPD8sn1DF0VjdyG4tqn1g/atdgQmGjF9njpEP5oH2DEqPauVVxttXzsoqtJGS1n+L2X4XZg0aYCmQhTpK9IxDrNc5d4Ej3ovMRtC7Zv1xqnGU22Z402SeALmzSXcx6WLYQZNe8TBsVA65WT+XvrDGrPCBcArw3rGWf1ME81onOB10uG3cnUoYGZeGltpADgi2BOAt0VE671JoN6EIc4yDf0Y9ErCXsQpBPrORUXKU6PrmmDX2BqSSjBXTwmJzQEVOurNC2LmPS/3AHK+nSDZHK3Y0JDePZSIfojBTI9dS7p7Zm+Ce9Evl2M7bmFOLmrYqx7tU1t/2OqFJaWCdZfmmU0s2jzApBVzgEYNZVKAbnRC/sAPHP35xWiWof0i1dv1MSNXUgAEqL6c3H6lC7VHWwZZ8NTOnx8=");
   // $FF: synthetic field
   private static final String f0935;
   // $FF: synthetic field
   private static final String f8180;
   // $FF: synthetic field
   private static final String f1696;
   // $FF: synthetic field
   private static final String f1752;
   // $FF: synthetic field
   private static final String f3590;
   // $FF: synthetic field
   private static final String f2703;
   // $FF: synthetic field
   private static final String f8404;
   // $FF: synthetic field
   private static final String f1704;
   // $FF: synthetic field
   private static final String f1734;
   // $FF: synthetic field
   private static final String f7801;
   // $FF: synthetic field
   private static final String f4562;
   // $FF: synthetic field
   private static final String f3779;
   // $FF: synthetic field
   private static final String f1348;
   // $FF: synthetic field
   private static final String f1387;
   // $FF: synthetic field
   private static final String f7966;
   // $FF: synthetic field
   private static final String f0630;
   // $FF: synthetic field
   private static final String f7229;
   // $FF: synthetic field
   private static final String f2069;
   // $FF: synthetic field
   private static final String f1902;
   // $FF: synthetic field
   private static final String f3925;
   // $FF: synthetic field
   private static final String f6715;
   // $FF: synthetic field
   private static final String f7928;
   // $FF: synthetic field
   private static final String f0217;

   private C0193() {
   }

   public static class_12137 m1296() {
      return RenderSystem.getSamplerCache().method_75293(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, false);
   }

   public static class_12137 m1743() {
      return RenderSystem.getSamplerCache().method_75293(AddressMode.REPEAT, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, false);
   }

   private static RenderPipeline m1378(String var0, String var1) {
      RenderPipeline.Builder var2 = RenderPipeline.builder(new RenderPipeline.Snippet[]{class_10799.field_60125}).withLocation(Events.m2817(var0.makeConcatWithConstants<invokedynamic>(var0))).withVertexShader(Events.m2817(f1355)).withFragmentShader(Events.m2817(f1355)).withBlend(BlendFunction.TRANSLUCENT).withVertexFormat(class_290.field_20888, class_5596.field_27382).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST);
      if (var1 != null) {
         var2.withShaderDefine(var1);
      }

      return var2.build();
   }

   private static RenderPipeline m3076(String var0, BlendFunction var1) {
      return RenderPipeline.builder(new RenderPipeline.Snippet[]{class_10799.field_60125}).withLocation(Events.m2817(var0.makeConcatWithConstants<invokedynamic>(var0))).withVertexShader(f0761).withFragmentShader(f0761).withSampler(f6803).withBlend(var1).withVertexFormat(class_290.field_1575, class_5596.field_27382).withCull(false).withDepthWrite(false).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).build();
   }

   private static RenderPipeline m2618(String var0, BlendFunction var1) {
      return RenderPipeline.builder(new RenderPipeline.Snippet[]{class_10799.field_60125}).withLocation(Events.m2817(var0.makeConcatWithConstants<invokedynamic>(var0))).withVertexShader(f1344).withFragmentShader(f1344).withBlend(var1).withVertexFormat(class_290.field_1576, class_5596.field_27382).withCull(false).withDepthWrite(false).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).build();
   }

   static {
      f0935 = f4355[0];
      f8180 = f4355[1];
      f1696 = f4355[2];
      f1752 = f4355[3];
      f3590 = f4355[4];
      f2703 = f4355[5];
      f8404 = f4355[6];
      f1704 = f4355[7];
      f1734 = f4355[8];
      f7801 = f4355[9];
      f4562 = f4355[10];
      f3779 = f4355[11];
      f1348 = f4355[12];
      f1387 = f4355[13];
      f7966 = f4355[14];
      f0630 = f4355[15];
      f7229 = f4355[16];
      f2069 = f4355[17];
      f1902 = f4355[18];
      f3925 = f4355[19];
      f6715 = f4355[20];
      f7928 = f4355[21];
      f0217 = f4355[22];
      f0532 = new String[]{f0935, f8180, f1696, f1752, f3590, f2703, f8404, f1704, f1734, f7801, f4562, f3779, f1348, f1387, f7966, f0630, f7229, f2069, f1902, f3925, f6715, f7928, f0217};
      f6495 = f0532[0];
      f1355 = f0532[1];
      f0761 = f0532[2];
      f6803 = f0532[3];
      f1344 = f0532[4];
      f8519 = f0532[5];
      f3323 = f0532[6];
      f7920 = f0532[7];
      f0715 = f0532[8];
      f5515 = f0532[9];
      f1986 = f0532[10];
      f6389 = f0532[11];
      f3627 = f0532[12];
      f7669 = f0532[13];
      f0756 = f0532[14];
      f3721 = f0532[15];
      f8229 = f0532[16];
      f5121 = f0532[17];
      f3101 = f0532[18];
      f7103 = f0532[19];
      f2185 = f0532[20];
      f6373 = f0532[21];
      f4795 = f0532[22];
      f0103 = Events.m2817(f8519);
      f1910 = Events.m2817(f3323);
      f8482 = m1378(f7920, (String)null);
      f2382 = m1378(f0715, f5515);
      f1891 = m1378(f1986, f6389);
      f3630 = RenderPipeline.builder(new RenderPipeline.Snippet[]{class_10799.field_56864}).withLocation(Events.m2817(f3627)).withBlend(BlendFunction.LIGHTNING).build();
      f3623 = m3076(f7669, BlendFunction.LIGHTNING);
      f7575 = m3076(f0756, BlendFunction.TRANSLUCENT);
      f5419 = m2618(f3721, BlendFunction.LIGHTNING);
      f3888 = m2618(f8229, BlendFunction.TRANSLUCENT);
      f2899 = class_1921.method_75940(f5121, class_12247.method_75927(f3623).method_76560(f6803, f0103, C0193::m1296).method_75937().method_75929(65536).method_75938());
      f0690 = class_1921.method_75940(f3101, class_12247.method_75927(f7575).method_76560(f6803, f0103, C0193::m1296).method_75937().method_75929(65536).method_75938());
      f4773 = Events.m2817(f7103);
      f5158 = class_1921.method_75940(f2185, class_12247.method_75927(f3623).method_76560(f6803, f4773, C0193::m1743).method_75937().method_75929(65536).method_75938());
      f2261 = class_1921.method_75940(f6373, class_12247.method_75927(f5419).method_75937().method_75929(65536).method_75938());
      f6496 = class_1921.method_75940(f4795, class_12247.method_75927(f3888).method_75937().method_75929(65536).method_75938());
   }

   // $FF: synthetic method
   private static CallSite m2514(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f0532[var3] + var4;
   }
}
