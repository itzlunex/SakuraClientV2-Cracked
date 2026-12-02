package com.sakura.gui;

import com.sakura.internal.NGPQETsnyKrs;

public final class C0178 {
   private com_sakura_ROOT.gui.C0715 f3576;
   private int f5546;
   private long f1331;
   private long f5898;
   private long f6968;
   // $FF: synthetic field
   private static final String[] f3655;
   // $FF: synthetic field
   private static final String f4998;
   // $FF: synthetic field
   private static final String f8138;
   // $FF: synthetic field
   private static final String f2318;
   // $FF: synthetic field
   private static final String[] f7826 = NGPQETsnyKrs.XYZtydMWFHLXCV("AuaYmvzuZXfnJMb0TAeF5sPZo7hPnzZg7wrUggTaxxV5ZVnf7ArdZx2H55HZFPIxxLc2sTC8KECFeGjSB6STSZZHtXeNvi2HwdLgi9nlLSeQ/MuSrVKeneexkkMDOWQ63snH2vKB//F9jYEdD+XT09nRtz5MBhSICxGqJMxm10287+nyUCZ1RF8YSr1VUJosgXifvKIBjvQy9PmY");
   // $FF: synthetic field
   private static final String f5593;
   // $FF: synthetic field
   private static final String f7526;
   // $FF: synthetic field
   private static final String f7344;

   public C0178() {
      this.f3576 = com_sakura_ROOT.gui.C0715.IDLE;
   }

   public com_sakura_ROOT.gui.C0715 m2829() {
      return this.f3576;
   }

   public boolean m3199() {
      return this.f3576 != com_sakura_ROOT.gui.C0715.IDLE;
   }

   public void m2913(long var1, long var3) {
      if (this.m3199()) {
         throw new IllegalStateException(f4998);
      } else {
         this.f3576 = com_sakura_ROOT.gui.C0715.SELECT_PEARL;
         this.f6968 = Math.max(50000000L, var3);
         this.f5898 = var1 + 5000000000L;
      }
   }

   public com_sakura_ROOT.gui.C0591 m2013(long var1, int var3, boolean var4) {
      if (!this.m3199()) {
         return com_sakura_ROOT.gui.C0591.NONE;
      } else if (var1 >= this.f5898) {
         this.m1857();
         return com_sakura_ROOT.gui.C0591.ABORT;
      } else {
         com_sakura_ROOT.gui.C0591 var10000;
         switch (this.f3576.ordinal()) {
            case 1:
               this.f3576 = com_sakura_ROOT.gui.C0715.PEARL_WAIT;
               this.f5546 = var3 + 1;
               var10000 = com_sakura_ROOT.gui.C0591.SELECT_PEARL;
               break;
            case 2:
               if (var3 >= this.f5546 && var4) {
                  this.f3576 = com_sakura_ROOT.gui.C0715.PEARL_RESULT;
                  var10000 = com_sakura_ROOT.gui.C0591.USE_PEARL;
               } else {
                  var10000 = com_sakura_ROOT.gui.C0591.NONE;
               }
               break;
            case 3:
            case 6:
            default:
               var10000 = com_sakura_ROOT.gui.C0591.NONE;
               break;
            case 4:
               if (var1 < this.f1331) {
                  var10000 = com_sakura_ROOT.gui.C0591.NONE;
               } else {
                  this.f3576 = com_sakura_ROOT.gui.C0715.CHARGE_WAIT;
                  this.f5546 = var3 + 1;
                  var10000 = com_sakura_ROOT.gui.C0591.SELECT_CHARGE;
               }
               break;
            case 5:
               if (var3 >= this.f5546 && var4) {
                  this.f3576 = com_sakura_ROOT.gui.C0715.CHARGE_RESULT;
                  var10000 = com_sakura_ROOT.gui.C0591.USE_CHARGE;
               } else {
                  var10000 = com_sakura_ROOT.gui.C0591.NONE;
               }
               break;
            case 7:
               if (var3 < this.f5546) {
                  var10000 = com_sakura_ROOT.gui.C0591.NONE;
               } else {
                  this.m1857();
                  var10000 = com_sakura_ROOT.gui.C0591.FINISH;
               }
         }

         return var10000;
      }
   }

   public void m1357(boolean var1, long var2) {
      if (this.f3576 != com_sakura_ROOT.gui.C0715.PEARL_RESULT) {
         throw new IllegalStateException(f8138);
      } else if (!var1) {
         this.m1857();
      } else {
         this.f3576 = com_sakura_ROOT.gui.C0715.DELAY;
         this.f1331 = var2 + this.f6968;
      }
   }

   public void m2166(boolean var1, int var2) {
      if (this.f3576 != com_sakura_ROOT.gui.C0715.CHARGE_RESULT) {
         throw new IllegalStateException(f2318);
      } else if (!var1) {
         this.m1857();
      } else {
         this.f3576 = com_sakura_ROOT.gui.C0715.DONE;
         this.f5546 = var2 + 1;
      }
   }

   public void m1857() {
      this.f3576 = com_sakura_ROOT.gui.C0715.IDLE;
   }

   static {
      f5593 = f7826[0];
      f7526 = f7826[1];
      f7344 = f7826[2];
      f3655 = new String[]{f5593, f7526, f7344};
      f4998 = f3655[0];
      f8138 = f3655[1];
      f2318 = f3655[2];
   }
}
