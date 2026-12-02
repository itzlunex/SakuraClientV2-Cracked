package com.sakura.modules;

import com.sakura.internal.C0310;
import com.sakura.util.C0085;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0574;

public class C0284 extends C0985 {
   private static C0284 f3920;
   private final C0365 f7092;
   private final C1004 f2662;
   private final C0918 f3720;
   private final C0694 f2286;
   // $FF: synthetic field
   private static final int f6733 = 160637636;
   // $FF: synthetic field
   private static final int f8073 = 1352916832;
   // $FF: synthetic field
   private static final String[] f6400 = C0310.m1495("yhAm/fJZIImlXG+FItcYxpFJYLu+93NYdXbcJh4w0Q28Y29pxmMBc8gpKus4HwVJDnE6ZRSbjM9GA3vuKYCDXCr7qXx9uBbq7SqAUMjVFtsZP9dyskqz9zFOUJq5YVerTvI3S47gwNi8wktXfnDn1w/2fx6r1bXSFN/2QIJEa6vyUCD0nJhZdXVeCEg1pxoj6VQeE614kcNhwaMI8SiRtMk0E0kWMcZzIzRr7+5EDDD9VjUmSYOjcYZGMlNraDy6fyukWjKXOn4JI/ICKQgkeeb6ifV6BUTpWHNJQxg1WnLrEXXZYker+d1o3JvHNkQliWfY8OpMvHK/tZCk2yfA6JMoRIg6ZPIPNla9u4bFB+VUrV3Bv+ynsnQ1eGYmQz/Po+JyJixZCBDDQ6JLP+Np42pSqnLul2qGOLsPZNMj5S6YeP0I+zn6VTwbXPqQECDDzpl1o8qjmHoBpM9PjnTGNcDHyyl9wDkvDVFellCLVm+c+JTAJjH3eJN2YPd56iG9DZhrbHCj6Qfw6ZRiRcqRA8M6zwX4kdZZLV+TxKqN6+3j9cx0Q2JfZfPuBieGPZQozI+BRIetdskwkJ+HzMvMUtgZ46K2vuIQTA3JjOSV67++qmnO7KOApjfVMTeItwSvpI4=");
   // $FF: synthetic field
   private static final String f4805;
   // $FF: synthetic field
   private static final String f3496;
   // $FF: synthetic field
   private static final String f6736;
   // $FF: synthetic field
   private static final String f6739;
   // $FF: synthetic field
   private static final String f2525;
   // $FF: synthetic field
   private static final String f5331;
   // $FF: synthetic field
   private static final String f7805;
   // $FF: synthetic field
   private static final String f6119;
   // $FF: synthetic field
   private static final String f5616;
   // $FF: synthetic field
   private static final String f2963;
   // $FF: synthetic field
   private static final String f6041;
   // $FF: synthetic field
   private static final String f3527;
   // $FF: synthetic field
   private static final String f1924;
   // $FF: synthetic field
   private static final String f1327;

   public C0284() {
      super(f4805, f3496, C0418.PVP, C0574.s);
      this.f7092 = (C0365)this.m1867(new C0365(f6736, true));
      this.f2662 = (C1004)this.m1867(new C1004(f6739, f2525, new String[]{f2525, f5331, f7805, f6119, f5616, f2963}));
      this.f3720 = (C0918)this.m1867(new C0918(f6041, (double)350.0F, (double)0.0F, (double)5000.0F, (double)50.0F, f3527));
      this.f2286 = (C0694)this.m1867(new C0694(f1924, f2525));
      this.m1867(new C0085(f1327, new C0105()));
      f3920 = this;
   }

   public static C0284 m2312() {
      return f3920;
   }

   public boolean m0717() {
      return this.f7092.m0946();
   }

   public String m2906() {
      Object var1 = this.f2662.m1445();
      String var2 = var1 == null ? f2525 : var1.toString();
      if (f2963.equalsIgnoreCase(var2)) {
         Object var3 = this.f2286.m1445();
         return var3 == null ? f2525 : var3.toString();
      } else {
         return var2;
      }
   }

   public static void m1429(String var0) {
      C0284 var1 = f3920;
      if (var1 != null && var0 != null) {
         String var2 = var0.replace('\n', ' ').replace('\r', ' ').trim();
         if (var2.length() > 240) {
            var2 = var2.substring(0, 240);
         }

         var1.f2286.m1314(var2);
      }

   }

   public long m2963() {
      return Math.max(0L, (long)Math.round(this.f3720.m2298()));
   }

   public boolean m1174() {
      return this.m1868();
   }

   // $FF: synthetic method
   private static int m0156(int var0) {
      return var0 ^ -103854935;
   }

   // $FF: synthetic method
   private static int m2151(int var0) {
      return var0 ^ 1534367937;
   }

   static {
      f4805 = f6400[0];
      f3496 = f6400[1];
      f6736 = f6400[2];
      f6739 = f6400[3];
      f2525 = f6400[4];
      f5331 = f6400[5];
      f7805 = f6400[6];
      f6119 = f6400[7];
      f5616 = f6400[8];
      f2963 = f6400[9];
      f6041 = f6400[10];
      f3527 = f6400[11];
      f1924 = f6400[12];
      f1327 = f6400[13];
   }
}
