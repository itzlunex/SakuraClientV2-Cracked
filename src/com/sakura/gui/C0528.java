package com.sakura.gui;

record C0528(int x, int y, int w, int h, Runnable run) {
   private C0528(int var1, int var2, int var3, int var4, Runnable var5) {
      this.x = var1;
      this.y = var2;
      this.w = var3;
      this.h = var4;
      this.run = var5;
   }

   boolean m3161(double var1, double var3) {
      return var1 >= (double)this.x && var1 < (double)(this.x + this.w) && var3 >= (double)this.y && var3 < (double)(this.y + this.h);
   }
}
