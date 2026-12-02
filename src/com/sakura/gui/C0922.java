package com.sakura.gui;

import com.sakura.internal.C0120;

public final class C0922 {
   private com_sakura_ROOT.gui.C0789 f3794;
   private long YKnhnoTRBafaL;
   private long f4343;
   private long f0850;
   private long f6724;
   private long vutDMQxtmXGJ;
   private long f0660;
   // $FF: synthetic field
   private static final String[] f5059;
   // $FF: synthetic field
   private static final String f1013;
   // $FF: synthetic field
   private static final String[] f0302 = C0120.m1037("gbkTRd5hS6KgtrT4nfsQxDhYTEOnbDdFXryJLC0PncNfrmQ9fwcE6SGP6+AGWRQXc6xpAP6/i+p9RNM3Q6Mi11Mp");
   // $FF: synthetic field
   private static final String f1326;

   public C0922() {
      this.f3794 = com_sakura_ROOT.gui.C0789.IDLE;
   }

   public com_sakura_ROOT.gui.C0789 m2128() {
      return this.f3794;
   }

   public boolean m3199() {
      return this.f3794 != com_sakura_ROOT.gui.C0789.IDLE;
   }

   private void m0118(com_sakura_ROOT.gui.C0789 var1, long var2, long var4) {
      this.f3794 = var1;
      this.YKnhnoTRBafaL = var2;
      this.f4343 = var2 + Math.max(100000000L, var4);
   }

   public void m2759(long var1, long var3, long var5, long var7, long var9, long var11) {
      if (this.m3199()) {
         throw new IllegalStateException(f1013);
      } else {
         this.f0850 = var5;
         this.f6724 = var7;
         this.vutDMQxtmXGJ = var9;
         this.f0660 = var11;
         this.m0118(com_sakura_ROOT.gui.C0789.REACTION, var1, var3);
      }
   }

   public double m1149(long var1) {
      return Math.max((double)0.0F, Math.min((double)1.0F, (double)(var1 - this.YKnhnoTRBafaL) / (double)Math.max(1L, this.f4343 - this.YKnhnoTRBafaL)));
   }

   public com_sakura_ROOT.gui.C0793 m2199(long var1, boolean var3) {
      if (this.f3794 == com_sakura_ROOT.gui.C0789.CONFIRM && var3) {
         this.m0118(com_sakura_ROOT.gui.C0789.CLOSE_WAIT, var1, this.f0660);
         return com_sakura_ROOT.gui.C0793.NONE;
      } else if (this.m3199() && var1 >= this.f4343) {
         com_sakura_ROOT.gui.C0793 var10000;
         switch (this.f3794.ordinal()) {
            case 1:
               this.m0118(com_sakura_ROOT.gui.C0789.OPEN_WAIT, var1, this.f0850);
               var10000 = com_sakura_ROOT.gui.C0793.OPEN;
               break;
            case 2:
               this.m0118(com_sakura_ROOT.gui.C0789.MOVING, var1, this.f6724);
               var10000 = com_sakura_ROOT.gui.C0793.START_MOVE;
               break;
            case 3:
               this.m0118(com_sakura_ROOT.gui.C0789.HOVER_WAIT, var1, this.vutDMQxtmXGJ);
               var10000 = com_sakura_ROOT.gui.C0793.HOVER;
               break;
            case 4:
               this.m0118(com_sakura_ROOT.gui.C0789.CONFIRM, var1, 2000000000L);
               var10000 = com_sakura_ROOT.gui.C0793.SWAP;
               break;
            case 5:
               this.m1857();
               var10000 = com_sakura_ROOT.gui.C0793.ABORT;
               break;
            case 6:
               this.m1857();
               var10000 = com_sakura_ROOT.gui.C0793.CLOSE;
               break;
            default:
               var10000 = com_sakura_ROOT.gui.C0793.NONE;
         }

         return var10000;
      } else {
         return com_sakura_ROOT.gui.C0793.NONE;
      }
   }

   public void m1857() {
      this.f3794 = com_sakura_ROOT.gui.C0789.IDLE;
      this.YKnhnoTRBafaL = this.f4343 = 0L;
   }

   static {
      f1326 = f0302[0];
      f5059 = new String[]{f1326};
      f1013 = f5059[0];
   }
}
