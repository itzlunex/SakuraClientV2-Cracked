package com.sakura.modules;

import com.sakura.worldutil.C0039;
import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0393;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0633;
import com.sakura.util.C0085;
import com.sakura.util.C0314;
import com.sakura.util.C0365;
import com.sakura.util.C0560;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.util.C1046;
import com.sakura.render.C0327;
import com.sakura.render.C0354;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2464;
import net.minecraft.class_2680;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3620;
import net.minecraft.class_761;
import org.joml.Quaternionf;

public class C0384 extends C0587 {
   private static final String[] f4739;
   private final C1004 f4313;
   private final C0085 f2410;
   private final C0085 f5979;
   private final C0560 f3298;
   private final C1046 f6628;
   private final C0314 f6527;
   private final C0918 f0157;
   private final C0365 f6804;
   private final C0918 f3154;
   private final C0918 f5910;
   private final C0918 f4725;
   private final C0365 f3900;
   private final C1046 f6667;
   private final C1004 f2040;
   private final C0918 f3542;
   private final C0918 f2096;
   private final C0918 f3894;
   private final C0918 f0132;
   private final C0918 f1648;
   private final C0918 f3413;
   private final C0365 f5531;
   private final C0365 f6271;
   private final C1046 f3835;
   private final C1004 f0130;
   private final C1004 f7206;
   private final C0918 f3316;
   private final C0918 f2692;
   private final C0918 f0981;
   private final C0918 f2165;
   private final C0918 f4153;
   private final C1004 f3508;
   private final C0918 f6566;
   private final C1046 f4145;
   private final C1004 f5257;
   private final C0365 f5371;
   private final C1004 f5714;
   private final C0702 f6286;
   private final C0702 f3947;
   private final C0365 f2538;
   private final C0918 f2462;
   private final C0918 f5483;
   private final C0918 f3029;
   private final C0365 f4094;
   private final C0365 f7639;
   private final C1046 f8414;
   private final C0365 f5176;
   private final C0365 f1096;
   private final C0918 f7200;
   private final C0365 f1661;
   private final C0365 f6530;
   private final C1004 f2714;
   private final C0918 f3193;
   private final C1004 f1608;
   private final C0918 f6721;
   private final C0918 f5949;
   private final List f0150;
   private final List f2571;
   private final Map f4197;
   private final Map f2359;
   private final Map f1050;
   private final Random f6786;
   private double f6704;
   private double f4534;
   private double f0982;
   private double f5815;
   private double f2557;
   // $FF: synthetic field
   private static final String[] f3520;
   // $FF: synthetic field
   private static final String f5778;
   // $FF: synthetic field
   private static final String f6031;
   // $FF: synthetic field
   private static final String f3097;
   // $FF: synthetic field
   private static final String f2992;
   // $FF: synthetic field
   private static final String f1580;
   // $FF: synthetic field
   private static final String f3650;
   // $FF: synthetic field
   private static final String f5971;
   // $FF: synthetic field
   private static final String f2048;
   // $FF: synthetic field
   private static final String f6172;
   // $FF: synthetic field
   private static final String f2097;
   // $FF: synthetic field
   private static final String f6489;
   // $FF: synthetic field
   private static final String f7071;
   // $FF: synthetic field
   private static final String f2255;
   // $FF: synthetic field
   private static final String f5948;
   // $FF: synthetic field
   private static final String f4818;
   // $FF: synthetic field
   private static final String f6574;
   // $FF: synthetic field
   private static final String f5891;
   // $FF: synthetic field
   private static final String f7642;
   // $FF: synthetic field
   private static final String f0111;
   // $FF: synthetic field
   private static final String f7192;
   // $FF: synthetic field
   private static final String f5655;
   // $FF: synthetic field
   private static final String f6508;
   // $FF: synthetic field
   private static final String f1066;
   // $FF: synthetic field
   private static final String f6413;
   // $FF: synthetic field
   private static final String f7662;
   // $FF: synthetic field
   private static final String f0508;
   // $FF: synthetic field
   private static final String f3261;
   // $FF: synthetic field
   private static final String f5554;
   // $FF: synthetic field
   private static final String f8032;
   // $FF: synthetic field
   private static final String f1465;
   // $FF: synthetic field
   private static final String f0755;
   // $FF: synthetic field
   private static final String f7484;
   // $FF: synthetic field
   private static final String f6236;
   // $FF: synthetic field
   private static final String f3593;
   // $FF: synthetic field
   private static final String f6438;
   // $FF: synthetic field
   private static final String f3228;
   // $FF: synthetic field
   private static final String f4447;
   // $FF: synthetic field
   private static final String f3230;
   // $FF: synthetic field
   private static final String f7819;
   // $FF: synthetic field
   private static final String f7833;
   // $FF: synthetic field
   private static final String f2524;
   // $FF: synthetic field
   private static final String f5752;
   // $FF: synthetic field
   private static final String f4657;
   // $FF: synthetic field
   private static final String f1513;
   // $FF: synthetic field
   private static final String f7311;
   // $FF: synthetic field
   private static final String f0802;
   // $FF: synthetic field
   private static final String f5225;
   // $FF: synthetic field
   private static final String f7798;
   // $FF: synthetic field
   private static final String f0020;
   // $FF: synthetic field
   private static final String f2717;
   // $FF: synthetic field
   private static final String f1684;
   // $FF: synthetic field
   private static final String f3983;
   // $FF: synthetic field
   private static final String f5659;
   // $FF: synthetic field
   private static final String f3142;
   // $FF: synthetic field
   private static final String f0238;
   // $FF: synthetic field
   private static final String f1020;
   // $FF: synthetic field
   private static final String f5230;
   // $FF: synthetic field
   private static final String f7842;
   // $FF: synthetic field
   private static final String f5564;
   // $FF: synthetic field
   private static final String f1503;
   // $FF: synthetic field
   private static final String f3198;
   // $FF: synthetic field
   private static final String f0446;
   // $FF: synthetic field
   private static final String f6627;
   // $FF: synthetic field
   private static final String f6759;
   // $FF: synthetic field
   private static final String f7154;
   // $FF: synthetic field
   private static final String f5685;
   // $FF: synthetic field
   private static final String f6642;
   // $FF: synthetic field
   private static final String f5831;
   // $FF: synthetic field
   private static final String f0518;
   // $FF: synthetic field
   private static final String f1241;
   // $FF: synthetic field
   private static final String f7210;
   // $FF: synthetic field
   private static final String f0275;
   // $FF: synthetic field
   private static final String f8330;
   // $FF: synthetic field
   private static final String f2503;
   // $FF: synthetic field
   private static final String f1518;
   // $FF: synthetic field
   private static final String f4640;
   // $FF: synthetic field
   private static final String f7709;
   // $FF: synthetic field
   private static final String f1598;
   // $FF: synthetic field
   private static final String f2505;
   // $FF: synthetic field
   private static final String f6395;
   // $FF: synthetic field
   private static final String f5504;
   // $FF: synthetic field
   private static final String f2917;
   // $FF: synthetic field
   private static final String f0396;
   // $FF: synthetic field
   private static final String f2037;
   // $FF: synthetic field
   private static final String nhoVQSVRDuAEnAZ;
   // $FF: synthetic field
   private static final String f6376;
   // $FF: synthetic field
   private static final String f2633;
   // $FF: synthetic field
   private static final String f7910;
   // $FF: synthetic field
   private static final String f1041;
   // $FF: synthetic field
   private static final String f7299;
   // $FF: synthetic field
   private static final String f4486;
   // $FF: synthetic field
   private static final String f1754;
   // $FF: synthetic field
   private static final String f4292;
   // $FF: synthetic field
   private static final String f1417;
   // $FF: synthetic field
   private static final String f7955;
   // $FF: synthetic field
   private static final String f2754;
   // $FF: synthetic field
   private static final String f2401;
   // $FF: synthetic field
   private static final String f0818;
   // $FF: synthetic field
   private static final String f4090;
   // $FF: synthetic field
   private static final String f7858;
   // $FF: synthetic field
   private static final String f3860;
   // $FF: synthetic field
   private static final String f6155;
   // $FF: synthetic field
   private static final String f6330;
   // $FF: synthetic field
   private static final String f6934;
   // $FF: synthetic field
   private static final String f7836;
   // $FF: synthetic field
   private static final String f2468;
   // $FF: synthetic field
   private static final String f2876;
   // $FF: synthetic field
   private static final String f0775;
   // $FF: synthetic field
   private static final String f5335;
   // $FF: synthetic field
   private static final String f3183;
   // $FF: synthetic field
   private static final String f3136;
   // $FF: synthetic field
   private static final String f1347;
   // $FF: synthetic field
   private static final String f1520;
   // $FF: synthetic field
   private static final String f4116;
   // $FF: synthetic field
   private static final String f4584;
   // $FF: synthetic field
   private static final String f1724;
   // $FF: synthetic field
   private static final String f5452;
   // $FF: synthetic field
   private static final String f4670;
   // $FF: synthetic field
   private static final String f4541;
   // $FF: synthetic field
   private static final String f3072;
   // $FF: synthetic field
   private static final String f2807;
   // $FF: synthetic field
   private static final String f4047;
   // $FF: synthetic field
   private static final String f1788;
   // $FF: synthetic field
   private static final String f5102;
   // $FF: synthetic field
   private static final String f7633;
   // $FF: synthetic field
   private static final String f5924;
   // $FF: synthetic field
   private static final String f5539;
   // $FF: synthetic field
   private static final String f0688;
   // $FF: synthetic field
   private static final int f0050 = 674296330;
   // $FF: synthetic field
   private static final String[] f1404 = C0633.m1997("xC99to9tkzg4Jc3DqjHjMacPrUxGpYpXbOv1CRPtHeOd7tq9aqiCz4Bh6zJmSiwZdoA2sepxKlphbxyfkU78+nFYV+7NY8fOBv3fqm1aTo3+PWjhwN//77O/eMPSBdmEaG5id8jxirxdqpBThsUZrasEVS8T5bkjU9UjklmZWWK13IdXPIRuzN3RDwwfvPGFC0u4RiP7GOf/ewb6nBwwTWHW2Lby9OfnPvfvOvAfIBf++buv3EvwN8p20lp2NX0Ea7/n9oGvb04tatGdZy2CohM2jKzyRmXbjAihf/hC8TSVnQsrXz/169AeDTtMPx78SQc9FZIsG8bC1pr8y3fVSaMJcnwnutgTAb+k4LFM/58peUHRuxbjs+B6OeeXO2kLyvMq8kb3ipi/MDkrx7at6AFvANus+yladYKUaYYA5m4e75PM5k50jdUudyh030/Oq8rtO0XiFUMvbKRZcWhIkrx5uupEanpPtC3ziHvQZ/eJjPGl3aJwVLpkvX4xoHxXjTapwo4THsf2yWBUuFIEnIIoDpzg+BracedQ7jgglEg4LaAoLXFphGb6Rx0NqgsRO+jIo02Mf2pPX9tucnAt7svR3oIoDFR18JWMNEerzrlG8JNxYofcfKwSkog4RdlyXLNb1nD2h4r6Nbp2TfbgV0G9BF01LE1EkJ8E9aCKJsnRbApkQnhxnRb1wa3JItbwyUL4L+csHajCx7LKNzshVqyCkF8/XH8CJsYKUGDGSnp9U/nxpsvV1QCyMLZliPTuvmu9We8R2Z45C6qQ2rCwjSR9KjUQXubV5AVbBjkj5HYlrOyjIntN6v40uDpMHJ+D+4RM610CNO3XJaMbyCymLUObNgcAsvNag8vvLtVd3EpSOOgukec2DNsybPC3MouZExMYyOGR1+WeaPvYhAPpKCkyAphyHktrYZKIKwY4wXkEDjzfv7eW/vCvmik9tcCHcrLz5b86pmb2Vm09NrMTAhDSWq4xiA/BIocSfK9O0mm6Ne8KrKtK/rze8D4EfQhDCN1Pfz/UZixoMVRrgym4MrXngpHWwyHLcyhLY7LuzQkhbbmrpftyV7O4mTvrXeE1wBFiXhQ+yiF46rUfGEJvYCNsoFCH1xkxnJG0TpsCRmd4aXt9XMkHSy0bRhEy9OcCTdzI9lVvMkI/VleSb9kRcSAdh9KtfDO9JagQqLNWCyv1NY2LgrmKkmc++4jeyraams5gQzcijCVDkEVDMeeGDeKKKCsYnBUXzl9/eGVEb1yIEBrYgIappJfktAx1f4rN3/dfHAsLqZSF97NLtRY3K27ZdFtYLYneszvPVRbDNf7lp7mFaPR9kGEuAnc90hJt5fTtbLoaFLxk3/rfOdYJqO85ZNYSpIUtMkiQDACsv3aFzYoQXnX1UxlUnxGxYs5uZ4TULBkShtZi+0bZ2YiJbog/ZXEKLIc+Zu6o+ZnkcmF0uBw1mE6QckBCL4Ku+v9lFEPDI5jl6QlmjZylkocUhbYznVmukzo3uhJqBcEm/6YmG3gtuR4w+zHJ4chKPb6I/Cb+/NNRodYUcP1z0oQZmdWd2KfnQFCF9GczQup2IcoZDxlZZoYHQ/Wa1AuFkuRauMunu3qMJVObM7vxcp+/HEq+ArBHvt1Hk551R5op93mi3qb0YhYr9ThfLEQBVLED/mmcUemoePAYsArbk7xnu8UWxFOzajxJMb115RMtZBE7r6zQKukRRNUBArV9KDSyTNi2Zf5GG92IuobVuHAoAwEUc90EfcsxuYd9Li83nojs6dP6YIrxetOAHVnsyIEw2EQGANZCUBBD3dHhYDSez40rZzls94vNbcbJpKmwowKwPOIptpyX7tN8P2xVPl8loJqvoNwrfYZX7+lfk4Uq/Ic/rHakd6n6H+eiSWGtz0fl1Bc+s66uK6ke5P3b5HfvJBANoaPDfJ+MVn5/2JsZFky31GcPYRoft2LYNKh4EiKmrTZ0kv9/qNQ2DT5GKdLLpiueJRv3xqqY+BbkN0RuRIFaMwYc8e8e/+HhwtOgwsVTylhtk3jHo0/AAvgqEHR/sPQ8LffputTJchJnudAPmqhBWmAGReDHmy1UGybPK0aL5szMsW9jP7tdTAg8mYv45p8aFZavx53GrK2JkIYwLvaFDr8TVnSYpWJ1hnWplCjufIgr3te6MvKZnpnGUOCEZ7LoXk4jLo2AW5HKGE9bPY9BXlvKozzmf4GFHHgsayIaQx/nleIcLuzdS7r6rsykq62UTXQF4cV3HcnOYZa4d19GZIRSoPoe3Z5JRKPuMPBFm9G51ygaKTC5+naLP54hp4gBhz2mRwT7/DjnXBloiN9fjshIvxOpU8nWQYO1ntxlYdwIyoOmGcelYDJINiGfDpx9lrQkVZCg8WRtWnXsStSYjZEMPDKunNuTFC96pCorcp6Um/7A4a3WQqVKn8r6dwO2rh7G2k5OVwH+V2s28Gv6zWi0iY3XOHJ4jBxyu5XadJp1bGiC/Gd15+yUA01h3C67DY0oilaZnX1v8DRl+R8TDluyyh4B9uO55f3bJVYvgdDjHJ3eLHslqc14SAZeUMt1TCG7bLwbf/ortg1Y8gvVHlxeuSospAltOpWsC1SrpGFHekJZbsPKmK27iGFSmBCnF7r+vErAKr/XjB70dEdR98MGtlMnszQUFljofRci258OidpOnWMBYurMnjvXJshIKLQrRkYUdeLcN+SV9n+3QcPMhhK68cm2OvvOqozTEB/+W2i94LeViCl8mhcVyyatma9SEldm1D2N+GAfOgRlL1sJORW3zDkgycP11XrixXoWJbmluz4gsydiWPOI5EnwmNohkMB/dxfSmXytawyWNTCIrx7OpwF7b/T4AymVGg8UyPoRIXKDtVfH91I+Ylx+xdnO4wYb/n11EUb/HMXvOJA0KZ+H2pyFYGhiA674kLehZUGj8FmaJB2IogRsTX3fZ1bgDr4+H5DJfgPoEs7S/2xO8WVblrjcj8oP7Py7MLWtZzI3RItYJDFENRBNdkptkGGFKy1WnncCx88A56QV5D3AHtU6WrjEoGOwmb+MmLH5nS5XqWQAzS0e2bmkPU1wyGvdfoT+o0bAU1Kt33uOUJsIvmX90fwURLRcGpwOenw742ekQ63O0YzUvHbql2EOafkB356E21gvMz+rUJtMRzQ1Xk70Zm3h8kB9euKaF2SXSWNyoxs6b3MRAvlW6KLRjXrvMBExUgr0Gy7IU206DsyZcaKCtY4IXSfoOTZuKjrJk7RnZGiwzFlaY8eXWNHR0nQBuaaxO9CRaoiIA396HCTBVFcLn8G01NwTbagWqRSdUA7DwunzP4mkKWThrfspYOJXHCQvBx+Jme6VZZF7J7yqvlyn50TWiMZXOeTr7SK+hByV08kdWYJcWzy1KJUgkDv1");
   // $FF: synthetic field
   private static final String f2110;
   // $FF: synthetic field
   private static final String f6436;
   // $FF: synthetic field
   private static final String f6650;
   // $FF: synthetic field
   private static final String f6343;
   // $FF: synthetic field
   private static final String f0480;
   // $FF: synthetic field
   private static final String f2419;
   // $FF: synthetic field
   private static final String f0863;
   // $FF: synthetic field
   private static final String f4898;
   // $FF: synthetic field
   private static final String f1757;
   // $FF: synthetic field
   private static final String f7857;
   // $FF: synthetic field
   private static final String f7823;
   // $FF: synthetic field
   private static final String f1314;
   // $FF: synthetic field
   private static final String f7290;
   // $FF: synthetic field
   private static final String f3782;
   // $FF: synthetic field
   private static final String f2615;
   // $FF: synthetic field
   private static final String f1336;
   // $FF: synthetic field
   private static final String f5754;
   // $FF: synthetic field
   private static final String f6107;
   // $FF: synthetic field
   private static final String f4492;
   // $FF: synthetic field
   private static final String f3761;
   // $FF: synthetic field
   private static final String f4140;
   // $FF: synthetic field
   private static final String f5921;
   // $FF: synthetic field
   private static final String f6554;
   // $FF: synthetic field
   private static final String f5930;
   // $FF: synthetic field
   private static final String f8039;
   // $FF: synthetic field
   private static final String f0565;
   // $FF: synthetic field
   private static final String f3625;
   // $FF: synthetic field
   private static final String f5401;
   // $FF: synthetic field
   private static final String f1296;
   // $FF: synthetic field
   private static final String f0433;
   // $FF: synthetic field
   private static final String f3950;
   // $FF: synthetic field
   private static final String f2551;
   // $FF: synthetic field
   private static final String f4966;
   // $FF: synthetic field
   private static final String f6445;
   // $FF: synthetic field
   private static final String f0786;
   // $FF: synthetic field
   private static final String f1049;
   // $FF: synthetic field
   private static final String f4466;
   // $FF: synthetic field
   private static final String f4148;
   // $FF: synthetic field
   private static final String f4864;
   // $FF: synthetic field
   private static final String f0493;
   // $FF: synthetic field
   private static final String f1865;
   // $FF: synthetic field
   private static final String f8181;
   // $FF: synthetic field
   private static final String f0040;
   // $FF: synthetic field
   private static final String f5104;
   // $FF: synthetic field
   private static final String f0249;
   // $FF: synthetic field
   private static final String f5663;
   // $FF: synthetic field
   private static final String f2088;
   // $FF: synthetic field
   private static final String f3538;
   // $FF: synthetic field
   private static final String f1601;
   // $FF: synthetic field
   private static final String DLDSSQQVoCAXAU;
   // $FF: synthetic field
   private static final String f5400;
   // $FF: synthetic field
   private static final String f0169;
   // $FF: synthetic field
   private static final String f2205;
   // $FF: synthetic field
   private static final String f6720;
   // $FF: synthetic field
   private static final String f5569;
   // $FF: synthetic field
   private static final String f1632;
   // $FF: synthetic field
   private static final String f3071;
   // $FF: synthetic field
   private static final String DpwRWutqqxUC;
   // $FF: synthetic field
   private static final String f8240;
   // $FF: synthetic field
   private static final String f3326;
   // $FF: synthetic field
   private static final String f1946;
   // $FF: synthetic field
   private static final String f8352;
   // $FF: synthetic field
   private static final String f8003;
   // $FF: synthetic field
   private static final String f0860;
   // $FF: synthetic field
   private static final String f3707;
   // $FF: synthetic field
   private static final String f5426;
   // $FF: synthetic field
   private static final String f2995;
   // $FF: synthetic field
   private static final String f5991;
   // $FF: synthetic field
   private static final String f5142;
   // $FF: synthetic field
   private static final String f2887;
   // $FF: synthetic field
   private static final String f6128;
   // $FF: synthetic field
   private static final String f6085;
   // $FF: synthetic field
   private static final String f5552;
   // $FF: synthetic field
   private static final String f3350;
   // $FF: synthetic field
   private static final String f6260;
   // $FF: synthetic field
   private static final String f0100;
   // $FF: synthetic field
   private static final String f3048;
   // $FF: synthetic field
   private static final String f5146;
   // $FF: synthetic field
   private static final String f5686;
   // $FF: synthetic field
   private static final String f3791;
   // $FF: synthetic field
   private static final String f0682;
   // $FF: synthetic field
   private static final String f7193;
   // $FF: synthetic field
   private static final String f1383;
   // $FF: synthetic field
   private static final String f6267;
   // $FF: synthetic field
   private static final String f7255;
   // $FF: synthetic field
   private static final String f2849;
   // $FF: synthetic field
   private static final String f5234;
   // $FF: synthetic field
   private static final String f4109;
   // $FF: synthetic field
   private static final String f8223;
   // $FF: synthetic field
   private static final String f5048;
   // $FF: synthetic field
   private static final String f6125;
   // $FF: synthetic field
   private static final String f7061;
   // $FF: synthetic field
   private static final String f4075;
   // $FF: synthetic field
   private static final String f7064;
   // $FF: synthetic field
   private static final String f5162;
   // $FF: synthetic field
   private static final String f8280;
   // $FF: synthetic field
   private static final String f3984;
   // $FF: synthetic field
   private static final String f5675;
   // $FF: synthetic field
   private static final String f2336;
   // $FF: synthetic field
   private static final String f3524;
   // $FF: synthetic field
   private static final String f3167;
   // $FF: synthetic field
   private static final String f6297;
   // $FF: synthetic field
   private static final String f5133;
   // $FF: synthetic field
   private static final String f0771;
   // $FF: synthetic field
   private static final String f3845;
   // $FF: synthetic field
   private static final String f7812;
   // $FF: synthetic field
   private static final String f1692;
   // $FF: synthetic field
   private static final String f5411;
   // $FF: synthetic field
   private static final String f8006;
   // $FF: synthetic field
   private static final String f4087;
   // $FF: synthetic field
   private static final String f0288;
   // $FF: synthetic field
   private static final String f1192;
   // $FF: synthetic field
   private static final String f4484;
   // $FF: synthetic field
   private static final String f8058;
   // $FF: synthetic field
   private static final String f0701;
   // $FF: synthetic field
   private static final String f6741;
   // $FF: synthetic field
   private static final String f4120;
   // $FF: synthetic field
   private static final String f6218;
   // $FF: synthetic field
   private static final String f5697;
   // $FF: synthetic field
   private static final String f7657;
   // $FF: synthetic field
   private static final String f1373;
   // $FF: synthetic field
   private static final String f3598;
   // $FF: synthetic field
   private static final String f2245;
   // $FF: synthetic field
   private static final String f3152;
   // $FF: synthetic field
   private static final String f5322;
   // $FF: synthetic field
   private static final String f1070;
   // $FF: synthetic field
   private static final String f8431;
   // $FF: synthetic field
   private static final String f8313;

   public C0384() {
      super(f5778, f6031, C0418.a, C0574.x);
      this.f4313 = (C1004)this.m1867(new C1004(f3097, f2992, f4739));
      this.f2410 = (C0085)this.m1867(new C0085(f1580, this::m0099));
      this.f5979 = (C0085)this.m1867(new C0085(f3650, this::m3299));
      this.f3298 = (C0560)this.m1867(new C0560(f5971));
      this.f6628 = (C1046)this.m1867(new C1046(f2048));
      this.f6527 = (C0314)this.f6628.m1867(new C0314(f6172, List.of(f2097, f6489, f7071, f2255, f5948, f4818, f6574, f5891, f7642), new String[]{f2097, f7071}));
      this.f0157 = (C0918)this.f6628.m1867(new C0918(f0111, (double)1.0F, (double)0.0F, (double)8.0F, (double)0.5F, f7192));
      this.f6804 = (C0365)this.f6628.m1867(new C0365(f5655, true));
      this.f3154 = (C0918)this.f6628.m1867(new C0918(f6508, (double)4.0F, (double)1.0F, (double)16.0F, (double)0.5F, f7192));
      this.f5910 = (C0918)this.f6628.m1867(new C0918(f1066, (double)2.5F, (double)0.5F, (double)10.0F, (double)0.5F, f6413));
      this.f4725 = (C0918)this.f6628.m1867(new C0918(f7662, 0.15, (double)0.0F, (double)3.0F, 0.05, f6413));
      this.f3900 = (C0365)this.f6628.m1867(new C0365(f0508, false));
      this.f6667 = (C1046)this.m1867(new C1046(f3261));
      this.f2040 = (C1004)this.f6667.m1867(new C1004(f5554, f8032, new String[]{f8032, f1465, f0755, f7484, f6236, f3593, f6438, f3228, f4447, f3230}));
      this.f3542 = (C0918)this.f6667.m1867(new C0918(f7819, (double)3.5F, (double)1.0F, (double)14.0F, (double)0.5F));
      this.f2096 = (C0918)this.f6667.m1867(new C0918(f7833, (double)1.5F, (double)0.5F, (double)6.0F, (double)0.5F));
      this.f3894 = (C0918)this.f6667.m1867(new C0918(f2524, (double)1.0F, (double)0.0F, (double)4.0F, (double)1.0F));
      this.f0132 = (C0918)this.f6667.m1867(new C0918(f5752, (double)5.0F, (double)1.0F, (double)8.0F, (double)1.0F));
      this.f1648 = (C0918)this.f6667.m1867(new C0918(f4657, 0.96, 0.2, (double)1.0F, 0.02));
      this.f3413 = (C0918)this.f6667.m1867(new C0918(f1513, (double)0.0F, (double)0.0F, (double)1.0F, 0.05));
      this.f5531 = (C0365)this.f6667.m1867(new C0365(f7311, false));
      this.f6271 = (C0365)this.f6667.m1867(new C0365(f0802, true));
      this.f3835 = (C1046)this.m1867(new C1046(f5225));
      this.f0130 = (C1004)this.f3835.m1867(new C1004(f7798, f0020, new String[]{f0020, f2717, f1684, f3983, f5659, f3142, f0238, f1020, f5230, f7842}));
      this.f7206 = (C1004)this.f3835.m1867(new C1004(f5564, f1503, new String[]{f1503, f3198, f0446, f6627}));
      this.f3316 = (C0918)this.f3835.m1867(new C0918(f6759, 0.55, 0.05, (double)3.0F, 0.05));
      this.f2692 = (C0918)this.f3835.m1867(new C0918(f7154, (double)1.0F, 0.2, (double)5.0F, 0.1, f5685));
      this.f0981 = (C0918)this.f3835.m1867(new C0918(f6642, 0.7, 0.15, (double)3.0F, 0.05, f6413));
      this.f2165 = (C0918)this.f3835.m1867(new C0918(f5831, (double)0.0F, (double)0.0F, (double)1.0F, 0.05));
      this.f4153 = (C0918)this.f3835.m1867(new C0918(f0518, 0.45, (double)0.0F, (double)1.0F, 0.05));
      this.f3508 = (C1004)this.f3835.m1867(new C1004(f1241, f7210, new String[]{f7210, f0275, f8330}));
      this.f6566 = (C0918)this.f3835.m1867(new C0918(f2503, (double)1.0F, (double)1.0F, (double)5.0F, (double)1.0F));
      this.f4145 = (C1046)this.m1867(new C1046(f1518));
      this.f5257 = (C1004)this.f4145.m1867(new C1004(f4640, f7709, new String[]{f7709, f1598, f2505, f6395, f5504, f2917}));
      this.f5371 = (C0365)this.f4145.m1867(new C0365(f0396, true));
      this.f5714 = (C1004)this.f4145.m1867(new C1004(f2037, nhoVQSVRDuAEnAZ, new String[]{nhoVQSVRDuAEnAZ, f6376, f2633, f6759, f7910, f3230}));
      this.f6286 = (C0702)this.f4145.m1867(new C0702(f1041, -4608513, true));
      this.f3947 = (C0702)this.f4145.m1867(new C0702(f7299, -9447681, false));
      this.f2538 = (C0365)this.f4145.m1867(new C0365(f4486, false));
      this.f2462 = (C0918)this.f4145.m1867(new C0918(f1754, 0.55, 0.05, (double)1.0F, 0.05));
      this.f5483 = (C0918)this.f4145.m1867(new C0918(f4292, 0.06, (double)0.0F, 0.2, 0.01));
      this.f3029 = (C0918)this.f4145.m1867(new C0918(f1417, (double)0.25F, (double)0.0F, (double)1.0F, 0.05));
      this.f4094 = (C0365)this.f4145.m1867(new C0365(f7955, false));
      this.f7639 = (C0365)this.f4145.m1867(new C0365(f2754, true));
      this.f8414 = (C1046)this.m1867(new C1046(f2401));
      this.f5176 = (C0365)this.f8414.m1867(new C0365(f0818, true));
      this.f1096 = (C0365)this.f8414.m1867(new C0365(f4090, false));
      this.f7200 = (C0918)this.f8414.m1867(new C0918(f7858, (double)0.0F, (double)0.0F, (double)1.0F, 0.05));
      this.f1661 = (C0365)this.f8414.m1867(new C0365(f3860, false));
      this.f6530 = (C0365)this.f8414.m1867(new C0365(f6155, false));
      this.f2714 = (C1004)this.f8414.m1867(new C1004(f6330, f6934, new String[]{f6934, f7836, f2468, f2876, f0775}));
      this.f3193 = (C0918)this.f8414.m1867(new C0918(f5335, 0.35, 0.05, (double)1.0F, 0.05));
      this.f1608 = (C1004)this.f8414.m1867(new C1004(f3183, f3136, new String[]{f3136, f1347, f1520, f7709, f4116, f4584, f2717}));
      this.f6721 = (C0918)this.f8414.m1867(new C0918(f1724, (double)0.5F, 0.05, (double)1.0F, 0.05));
      this.f5949 = (C0918)this.f8414.m1867(new C0918(f5452, (double)12.0F, (double)1.0F, (double)30.0F, (double)1.0F));
      this.f0150 = new ArrayList();
      this.f2571 = new ArrayList();
      this.f4197 = new HashMap();
      this.f2359 = new HashMap();
      this.f1050 = new HashMap();
      this.f6786 = new Random();
      this.f6704 = (double)-10.0F;
      this.f0982 = Double.NaN;
      this.f0157.m1426(() -> this.f6527.m0707(f6489));
      this.f6804.m1426(() -> this.f6527.m0707(f6489));
      this.f3154.m1426(() -> this.f6527.m0707(f5891));
      this.f5910.m1426(() -> this.f6527.m0707(f7642));
      this.f2096.m1426(() -> this.f2040.m0707(f7484));
      this.f3894.m1426(() -> this.f2040.m0707(f6236) || this.f2040.m0707(f3228) || this.f2040.m0707(f3593));
      this.f0132.m1426(() -> this.f2040.m0707(f6438) || this.f2040.m0707(f3593));
      this.f5371.m1426(() -> this.f5257.m0707(f2505));
      this.f3947.m1426(() -> this.f5714.m0707(f6376) || this.f5714.m0707(f6759) || this.f2538.m0946());
      this.f2462.m1426(() -> !this.f5257.m0707(f2505));
      this.f3029.m1426(() -> this.f5257.m0707(f7709) || this.f5257.m0707(f1598));
      C1004 var10000 = this.f2714;
      C0365 var10001 = this.f6530;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      C0918 var1 = this.f3193;
      var10001 = this.f6530;
      Objects.requireNonNull(var10001);
      var1.m1426(var10001::m0946);
      this.f6721.m1426(() -> !this.f1608.m0707(f3136));
      this.f7639.m1426(() -> this.f5257.m0707(f7709) || this.f5257.m0707(f1598));
      C0039.m3162((var1x) -> {
         if (this.m1868() && this.f6527.m0707(f5948)) {
            this.m0899(var1x.method_23317(), var1x.method_23318(), var1x.method_23321(), 1.4F, (double)0.0F, (double)1.0F, true);
         }

      });
   }

   public String m1624() {
      return this.f5257.m0707(f2505) ? ((String)this.f2040.m1445()).makeConcatWithConstants<invokedynamic>((String)this.f2040.m1445()) : (String)this.f2040.m1445();
   }

   protected void m0250() {
      this.f0150.clear();
      this.f2571.clear();
      this.f4197.clear();
      this.f2359.clear();
      this.f1050.clear();
   }

   private void m0099() {
      this.f6667.m1753();
      this.f3835.m1753();
      this.f4145.m1753();
      this.f8414.m1753();
      String var1 = (String)this.f4313.m1445();
      byte var2 = -1;
      switch (var1.hashCode()) {
         case -1998439982:
            if (var1.equals(f5924)) {
               var2 = 8;
            }
            break;
         case -1846959536:
            if (var1.equals(f4541)) {
               var2 = 0;
            }
            break;
         case -1793274311:
            if (var1.equals(f5102)) {
               var2 = 6;
            }
            break;
         case -1565776511:
            if (var1.equals(f7633)) {
               var2 = 7;
            }
            break;
         case -740973978:
            if (var1.equals(f0688)) {
               var2 = 10;
            }
            break;
         case -440373695:
            if (var1.equals(f2917)) {
               var2 = 4;
            }
            break;
         case -130454803:
            if (var1.equals(f3072)) {
               var2 = 1;
            }
            break;
         case 644675909:
            if (var1.equals(f1788)) {
               var2 = 5;
            }
            break;
         case 977587516:
            if (var1.equals(f4047)) {
               var2 = 3;
            }
            break;
         case 993876481:
            if (var1.equals(f2807)) {
               var2 = 2;
            }
            break;
         case 1094965865:
            if (var1.equals(f5539)) {
               var2 = 9;
            }
      }

      switch (var2) {
         case 0:
            this.f3542.m1314((double)6.0F);
            this.f3316.m1314(0.3);
            this.f6566.m1314((double)3.0F);
            this.f2692.m1314(1.4);
            this.f5257.m1314(f5504);
            this.f5714.m1314(f6376);
            break;
         case 1:
            this.f2040.m1314(f3230);
            this.f0130.m1314(f1684);
            this.f5257.m1314(f2505);
            this.f3542.m1314((double)4.5F);
            this.f3316.m1314(0.6);
            this.f3413.m1314((double)0.5F);
            this.f2165.m1314(0.3);
            this.f1608.m1314(f4584);
            this.f5176.m1314(false);
            break;
         case 2:
            this.f2040.m1314(f6438);
            this.f0130.m1314(f1020);
            this.f5257.m1314(f5504);
            this.f5714.m1314(f7910);
            this.f3542.m1314((double)6.0F);
            this.f6530.m1314(true);
            break;
         case 3:
            this.f2040.m1314(f3593);
            this.f0130.m1314(f2717);
            this.f5257.m1314(f7709);
            this.f5714.m1314(f6376);
            this.f3316.m1314(1.2);
            this.f6530.m1314(true);
            this.f2714.m1314(f7836);
            this.f1608.m1314(f1347);
            break;
         case 4:
            this.f2040.m1314(f1465);
            this.f0130.m1314(f7842);
            this.f5257.m1314(f2917);
            this.f3542.m1314((double)5.0F);
            this.f4094.m1314(true);
            break;
         case 5:
            this.f2040.m1314(f3228);
            this.f0130.m1314(f3142);
            this.f5257.m1314(f1598);
            this.f5714.m1314(f6759);
            this.f3542.m1314((double)5.0F);
            this.f2692.m1314(1.6);
            this.f3894.m1314((double)2.0F);
            break;
         case 6:
            this.f2040.m1314(f4447);
            this.f0130.m1314(f2717);
            this.f5257.m1314(f1598);
            this.f5714.m1314(f3230);
            this.f1648.m1314(0.9);
            this.f3542.m1314((double)4.0F);
            this.f1608.m1314(f2717);
            break;
         case 7:
            this.f2040.m1314(f7484);
            this.f5257.m1314(f6395);
            this.f2096.m1314((double)1.0F);
            this.f3316.m1314(0.3);
            this.f5176.m1314(false);
            break;
         case 8:
            this.f0130.m1314(f3142);
            this.f7206.m1314(f6627);
            this.f5257.m1314(f2505);
            this.f3508.m1314(f0275);
            this.f3413.m1314(0.6);
            this.f5714.m1314(f2633);
            this.f6530.m1314(true);
            this.f2714.m1314(f2876);
            this.f1608.m1314(f1520);
            break;
         case 9:
            this.f0130.m1314(f0238);
            this.f5257.m1314(f7709);
            this.f5714.m1314(f6759);
            this.f2040.m1314(f8032);
            this.f3316.m1314(0.9);
            this.f3413.m1314(0.7);
            this.f3542.m1314((double)4.0F);
            this.f4094.m1314(true);
            break;
         case 10:
            this.f5257.m1314(f2505);
            this.f0130.m1314(f1684);
            this.f2040.m1314(f8032);
            this.f3542.m1314((double)6.0F);
            this.f6566.m1314((double)2.0F);
            this.f3316.m1314(0.45);
            this.f7200.m1314(0.45);
            this.f1661.m1314(true);
            this.f1608.m1314(f4584);
      }

      this.m3299();
   }

   private void m3299() {
      if (f2862.field_1724 != null) {
         double var1 = Math.toRadians((double)f2862.field_1724.method_36454());
         this.m0899(f2862.field_1724.method_23317(), f2862.field_1724.method_23318(), f2862.field_1724.method_23321(), 1.0F, -Math.sin(var1), Math.cos(var1), true);
      }

   }

   public void m1381(int var1) {
      if (this.f3298.m1791() >= 0 && var1 == this.f3298.m1791()) {
         this.m3299();
      }

   }

   public void m1252() {
      if (f2862.field_1687 != null && f2862.field_1724 != null) {
         for(class_1657 var2 : f2862.field_1687.method_18456()) {
            if ((var2 == f2862.field_1724 || this.f3900.m0946() && !(var2.method_5858(f2862.field_1724) > (double)2304.0F)) && !var2.method_7325()) {
               boolean var3 = var2.method_24828();
               Boolean var4 = (Boolean)this.f4197.put(var2.method_5628(), var3);
               double var5 = -Math.sin(Math.toRadians((double)var2.method_36454()));
               double var7 = Math.cos(Math.toRadians((double)var2.method_36454()));
               if (var4 != null) {
                  if (var4 && !var3 && var2.method_18798().field_1351 > 0.1 && this.f6527.m0707(f2097)) {
                     this.m0899(var2.method_23317(), var2.method_23318(), var2.method_23321(), 1.0F, var5, var7, false);
                  } else if (!var4 && var3 && this.f6527.m0707(f6489) && var2.field_6017 >= (double)this.f0157.m2298()) {
                     float var9 = this.f6804.m0946() ? (float)Math.max(0.8, Math.min(2.2, 0.7 + var2.field_6017 / (double)6.0F)) : 1.0F;
                     this.m0899(var2.method_23317(), var2.method_23318(), var2.method_23321(), var9, var5, var7, false);
                  }
               }

               boolean var17 = var2.method_5715();
               Boolean var10 = (Boolean)this.f2359.put(var2.method_5628(), var17);
               if (var10 != null && !var10 && var17 && var3 && this.f6527.m0707(f4818)) {
                  this.m0899(var2.method_23317(), var2.method_23318(), var2.method_23321(), 1.0F, var5, var7, false);
               }

               boolean var11 = var2.method_5624();
               Boolean var12 = (Boolean)this.f1050.put(var2.method_5628(), var11);
               if (var12 != null && !var12 && var11 && var3 && this.f6527.m0707(f6574)) {
                  this.m0899(var2.method_23317(), var2.method_23318(), var2.method_23321(), 0.9F, var5, var7, false);
               }
            }
         }

         double var13 = f2862.field_1724.method_23317();
         double var14 = f2862.field_1724.method_23321();
         if (!Double.isNaN(this.f0982)) {
            double var15 = Math.hypot(var13 - this.f0982, var14 - this.f5815);
            if (var15 < (double)3.0F && f2862.field_1724.method_24828()) {
               this.f4534 += var15;
            }

            if (this.f6527.m0707(f5891) && this.f4534 >= (double)this.f3154.m2298()) {
               this.f4534 = (double)0.0F;
               double var16 = -Math.sin(Math.toRadians((double)f2862.field_1724.method_36454()));
               double var18 = Math.cos(Math.toRadians((double)f2862.field_1724.method_36454()));
               this.m0899(var13, f2862.field_1724.method_23318(), var14, 0.8F, var16, var18, false);
            }

            if (var15 < 0.01 && f2862.field_1724.method_24828()) {
               this.f2557 += 0.05;
               if (this.f6527.m0707(f7642) && this.f2557 >= (double)this.f5910.m2298()) {
                  this.f2557 = (double)0.0F;
                  this.m0899(var13, f2862.field_1724.method_23318(), var14, 0.9F, (double)0.0F, (double)1.0F, true);
               }
            } else {
               this.f2557 = (double)0.0F;
            }
         }

         this.f0982 = var13;
         this.f5815 = var14;
         if (this.f4197.size() > 256) {
            this.f4197.clear();
            this.f2359.clear();
            this.f1050.clear();
         }

      }
   }

   public void m2892(class_1297 var1) {
      if (f2862.field_1724 != null) {
         boolean var2 = f2862.field_1724.field_6017 > (double)0.0F && !f2862.field_1724.method_24828() && !f2862.field_1724.method_6101() && !f2862.field_1724.method_5799();
         double var3 = var1.method_23317() - f2862.field_1724.method_23317();
         double var5 = var1.method_23321() - f2862.field_1724.method_23321();
         double var7 = Math.max(1.0E-6, Math.hypot(var3, var5));
         if (var2 && this.f6527.m0707(f2255)) {
            this.m0899(var1.method_23317(), var1.method_23318(), var1.method_23321(), 1.3F, var3 / var7, var5 / var7, true);
         } else if (this.f6527.m0707(f7071)) {
            this.m0899(var1.method_23317(), var1.method_23318(), var1.method_23321(), 1.0F, var3 / var7, var5 / var7, false);
         }

      }
   }

   private float m0771(double var1, double var3, float var5, double var6, double var8, float var10) {
      double var11 = Math.abs(var1);
      double var13 = Math.abs(var3);
      int var15 = this.f3894.m1886();
      String var16 = (String)this.f2040.m1445();
      byte var17 = -1;
      switch (var16.hashCode()) {
         case -1854418717:
            if (var16.equals(f3230)) {
               var17 = 7;
            }
            break;
         case -1812072687:
            if (var16.equals(f6438)) {
               var17 = 5;
            }
            break;
         case -1810807491:
            if (var16.equals(f1465)) {
               var17 = 0;
            }
            break;
         case -975259340:
            if (var16.equals(f0755)) {
               var17 = 1;
            }
            break;
         case 2368532:
            if (var16.equals(f3228)) {
               var17 = 6;
            }
            break;
         case 2547280:
            if (var16.equals(f7484)) {
               var17 = 2;
            }
            break;
         case 2587250:
            if (var16.equals(f3593)) {
               var17 = 4;
            }
            break;
         case 65382432:
            if (var16.equals(f6236)) {
               var17 = 3;
            }
      }

      switch (var17) {
         case 0:
            return (float)Math.max(var11, var13);
         case 1:
            float var29 = (float)(var11 + var13);
            return var29 <= var10 ? var29 * 0.75F : -1.0F;
         case 2:
            return var5 >= var10 - this.f2096.m2298() ? var5 : -1.0F;
         case 3:
            return !(var11 <= (double)var15 + (double)0.5F) && !(var13 <= (double)var15 + (double)0.5F) ? -1.0F : (float)Math.max(var11, var13);
         case 4:
            double var28 = Math.atan2(var3, var1);
            int var31 = this.f0132.m1886();
            double var21 = (Math.PI * 2D) / (double)var31;
            double var23 = Math.abs((var28 % var21 + var21) % var21 - var21 / (double)2.0F);
            double var25 = Math.sin(var21 / (double)2.0F - var23) * (double)var5;
            return var25 <= (double)var15 * 0.9 + 0.35 ? var5 : -1.0F;
         case 5:
            double var27 = Math.atan2(var3, var1) + Math.PI;
            double var30 = var27 / (Math.PI * 2D) * (double)this.f0132.m1886() % (double)1.0F;
            return (float)((double)var5 * 0.55 + var30 * (double)var10 * 0.9);
         case 6:
            double var18 = var1 * var6 + var3 * var8;
            double var20 = Math.abs(-var1 * var8 + var3 * var6);
            return var18 >= (double)-0.5F && var18 <= (double)(var10 * 2.0F) && var20 <= (double)var15 + (double)0.5F ? (float)Math.max((double)0.0F, var18) : -1.0F;
         case 7:
            return this.f6786.nextFloat() * var10;
         default:
            return var5;
      }
   }

   private void m0899(double var1, double var3, double var5, float var7, double var8, double var10, boolean var12) {
      if (f2862.field_1687 != null) {
         double var13 = C0705.m1166();
         if (var12 || !(var13 - this.f6704 < (double)this.f4725.m2298())) {
            this.f6704 = var13;
            com_sakura_ROOT.modules.C0221 var15 = new com_sakura_ROOT.modules.C0221();
            var15.qfVAKKXMCmkcMvQ = var13;
            var15.t6uhL6ktQaAdU7DqM48ctoGg = var1;
            var15.ZXmW2KmiyLVyLi = var3;
            var15.fZrQbcgUQHULHUMeMUSHqdG4 = var5;
            var15.ie5RUEGjCmQRsuFDhGCot = var7;
            float var16 = this.f3542.m2298() * (this.f2040.m0707(f3228) ? 1.0F : Math.min(1.6F, var7));
            boolean var17 = this.f2040.m0707(f3228);
            int var18 = (int)Math.ceil(var17 ? (double)(var16 * 2.0F) : (double)var16) + 1;
            int var19 = (int)Math.floor(var1);
            int var20 = (int)Math.floor(var5);
            int var21 = (int)Math.floor(var3 + 0.01);
            class_2338.class_2339 var22 = new class_2338.class_2339();
            float var23 = 0.0F;

            for(int var24 = -var18; var24 <= var18; ++var24) {
               for(int var25 = -var18; var25 <= var18; ++var25) {
                  double var26 = (double)(var19 + var24) + (double)0.5F - var1;
                  double var28 = (double)(var20 + var25) + (double)0.5F - var5;
                  float var30 = (float)Math.sqrt(var26 * var26 + var28 * var28);
                  if ((var17 || !(var30 > var16)) && (!this.f5531.m0946() || !(var30 < 1.2F)) && (!this.f2040.m0707(f4447) || (var19 + var24 + var20 + var25 & 1) == 0)) {
                     float var31 = this.m0771(var26, var28, var30, var8, var10, var16);
                     if (!(var31 < 0.0F)) {
                        double var32 = Double.NaN;
                        class_2680 var34 = null;
                        if (this.f6271.m0946()) {
                           for(int var35 = 2; var35 >= -4; --var35) {
                              var22.method_10103(var19 + var24, var21 + var35 - 1, var20 + var25);
                              class_2680 var36 = f2862.field_1687.method_8320(var22);
                              class_2680 var37 = f2862.field_1687.method_8320(var22.method_10084());
                              if (!var36.method_26220(f2862.field_1687, var22).method_1110() && var36.method_26216() && var37.method_26220(f2862.field_1687, var22.method_10084()).method_1110()) {
                                 var32 = (double)(var21 + var35);
                                 var34 = var36;
                                 break;
                              }
                           }

                           if (Double.isNaN(var32)) {
                              continue;
                           }
                        } else {
                           var32 = (double)var21;
                           var22.method_10103(var19 + var24, var21 - 1, var20 + var25);
                           var34 = f2862.field_1687.method_8320(var22);
                        }

                        com_sakura_ROOT.modules.C0610 var43 = new com_sakura_ROOT.modules.C0610();
                        var43.ed4AuJpLMzuS9HDt6Q7ehay = var19 + var24;
                        var43.kVjXopa8GVJxWLHycX2ZdL4 = var20 + var25;
                        var43.C24VVtYcQdLpK75 = var32;
                        var43.sB9cnchQ23fTMUKJ4N4DzT = var30;
                        var43.TbahjK5dSCWwbwFGc5mbNG5 = this.f6786.nextFloat();
                        var43.jZDyLn5pWipTA4n8QTqXgCm = this.f6786.nextFloat();
                        var43.thBV7QuZ9oz2xY = var31 + this.f2165.m2298() * var43.TbahjK5dSCWwbwFGc5mbNG5 * 2.5F;
                        var22.method_10103(var43.ed4AuJpLMzuS9HDt6Q7ehay, (int)var32 - 1, var43.kVjXopa8GVJxWLHycX2ZdL4);
                        class_3620 var44 = var34.method_26205(f2862.field_1687, var22);
                        var43.nmPULBh2bMe9y79P = var44 != null && var44.field_16011 != 0 ? -16777216 | var44.field_16011 : 0;
                        var43.t8iGjuBXBgnNEh7T = var34.method_26217() == class_2464.field_11458 ? var34 : null;
                        var43.NkiDcZHTttbRvFSRcQWM = class_761.method_23794(f2862.field_1687, var22.method_10084());
                        double var45 = Math.max(1.0E-6, Math.hypot(var26, var28));
                        var43.nRsQutPqD8m6D99Gx7qVcEcW = (float)(var26 / var45);
                        var43.nqdgZHbBQakVRxN5fV4k = (float)(var28 / var45);
                        var23 = Math.max(var23, var43.thBV7QuZ9oz2xY);
                        var15.f2414.add(var43);
                     }
                  }
               }
            }

            if (!var15.f2414.isEmpty()) {
               var15.jiDXMTrsEVNJVf = var23;
               if (this.f3508.m0707(f0275)) {
                  for(com_sakura_ROOT.modules.C0610 var41 : var15.f2414) {
                     var41.thBV7QuZ9oz2xY = var23 - var41.thBV7QuZ9oz2xY;
                  }
               } else if (this.f3508.m0707(f8330)) {
                  for(com_sakura_ROOT.modules.C0610 var42 : var15.f2414) {
                     var42.thBV7QuZ9oz2xY = this.f2165.m2298() * var42.TbahjK5dSCWwbwFGc5mbNG5 * 2.5F;
                  }
               }

               this.f0150.add(var15);

               while(this.f0150.size() > this.f5949.m1886()) {
                  this.f0150.remove(0);
               }

               this.m2291(var1, var3, var5, var7);
               if (this.f7200.m2298() > 0.0F && f2862.field_1724 != null && f2862.field_1724.method_5649(var1, var3, var5) < (double)144.0F) {
                  C0393.m2397(this.f7200.m2298() * var7 * 0.8F);
               }

            }
         }
      }
   }

   private void m2291(double var1, double var3, double var5, float var7) {
      String var9 = (String)this.f1608.m1445();
      byte var10 = -1;
      switch (var9.hashCode()) {
         case -276644909:
            if (var9.equals(f1520)) {
               var10 = 1;
            }
            break;
         case 80433:
            if (var9.equals(f2717)) {
               var10 = 5;
            }
            break;
         case 2063103:
            if (var9.equals(f4116)) {
               var10 = 3;
            }
            break;
         case 65078556:
            if (var9.equals(f1347)) {
               var10 = 0;
            }
            break;
         case 68884316:
            if (var9.equals(f7709)) {
               var10 = 2;
            }
            break;
         case 80789956:
            if (var9.equals(f4584)) {
               var10 = 4;
            }
      }

      class_3414 var10000;
      switch (var10) {
         case 0 -> var10000 = class_3417.field_26980;
         case 1 -> var10000 = class_3417.field_43154;
         case 2 -> var10000 = class_3417.field_14843;
         case 3 -> var10000 = (class_3414)class_3417.field_14624.comp_349();
         case 4 -> var10000 = class_3417.field_14928;
         case 5 -> var10000 = class_3417.field_15197;
         default -> var10000 = null;
      }

      class_3414 var8 = var10000;
      if (var8 != null && f2862.field_1687 != null) {
         float var11 = (0.85F + this.f6786.nextFloat() * 0.3F) / Math.max(0.7F, var7);
         f2862.field_1687.method_8486(var1, var3, var5, var8, class_3419.field_15248, this.f6721.m2298(), var11, false);
      }

   }

   private float m0264(float var1) {
      String var2 = (String)this.f0130.m1445();
      byte var3 = -1;
      switch (var2.hashCode()) {
         case -2025975853:
            if (var2.equals(f3142)) {
               var3 = 4;
            }
            break;
         case -1904341174:
            if (var2.equals(f0238)) {
               var3 = 5;
            }
            break;
         case -1684811:
            if (var2.equals(f3983)) {
               var3 = 2;
            }
            break;
         case 80433:
            if (var2.equals(f2717)) {
               var3 = 0;
            }
            break;
         case 67973692:
            if (var2.equals(f5659)) {
               var3 = 3;
            }
            break;
         case 77474681:
            if (var2.equals(f7842)) {
               var3 = 6;
            }
            break;
         case 1995629224:
            if (var2.equals(f1684)) {
               var3 = 1;
            }
      }

      float var10000;
      switch (var3) {
         case 0 -> var10000 = var1 < 0.3F ? C0138.m0834(var1 / 0.3F) : 1.0F - C0138.m3083((var1 - 0.3F) / 0.7F);
         case 1 -> var10000 = Math.abs((float)Math.sin((double)var1 * Math.PI * (double)3.0F)) * (1.0F - var1);
         case 2 -> var10000 = (float)((double)1.0F - Math.exp((double)(-7.0F * var1)) * Math.cos((double)(var1 * 18.0F))) * (1.0F - C0138.m3083(Math.max(0.0F, (var1 - 0.65F) / 0.35F)));
         case 3 -> var10000 = var1 < 0.2F ? C0138.m0862(var1 / 0.2F) : (var1 > 0.8F ? 1.0F - C0138.m3083((var1 - 0.8F) / 0.2F) : 1.0F + 0.08F * (float)Math.sin((double)(var1 * 18.0F)));
         case 4 -> var10000 = C0138.m0862(var1) * 2.2F;
         case 5 -> var10000 = (float)Math.pow(Math.sin((double)var1 * Math.PI), 0.7) * 3.0F;
         case 6 -> var10000 = 0.12F;
         default -> var10000 = (float)Math.sin((double)var1 * Math.PI);
      }

      return var10000;
   }

   private float m2226(float var1) {
      float var2 = (float)Math.sin((double)Math.min(1.0F, var1 * 1.4F) * Math.PI * (double)0.5F);
      float var3 = Math.max(0.0F, (var1 - 0.6F) / 0.4F);
      String var4 = (String)this.f7206.m1445();
      byte var5 = -1;
      switch (var4.hashCode()) {
         case -1819200983:
            if (var4.equals(f3198)) {
               var5 = 0;
            }
            break;
         case 2577075:
            if (var4.equals(f0446)) {
               var5 = 1;
            }
            break;
         case 64551168:
            if (var4.equals(f6627)) {
               var5 = 2;
            }
      }

      float var10000;
      switch (var5) {
         case 0:
         case 1:
            var10000 = var2 * (1.0F - var3 * var3 * 0.6F);
            break;
         case 2:
            var10000 = var2;
            break;
         default:
            var10000 = this.f0130.m0707(f3142) ? Math.min(1.0F, var1 / 0.1F) * (1.0F - var1 * var1) : var2 * (1.0F - var3);
      }

      return var10000;
   }

   private int m2483(com_sakura_ROOT.modules.C0610 var1, float var2, float var3) {
      float var4 = this.f3542.m2298();
      String var6 = (String)this.f5714.m1445();
      byte var7 = -1;
      switch (var6.hashCode()) {
         case -2137162425:
            if (var6.equals(f6759)) {
               var7 = 2;
            }
            break;
         case -1854418717:
            if (var6.equals(f3230)) {
               var7 = 4;
            }
            break;
         case -987834229:
            if (var6.equals(f7910)) {
               var7 = 3;
            }
            break;
         case 64279661:
            if (var6.equals(f2633)) {
               var7 = 1;
            }
            break;
         case 154295120:
            if (var6.equals(f6376)) {
               var7 = 0;
            }
      }

      int var10000;
      switch (var7) {
         case 0 -> var10000 = C0067.m0957(this.f6286.m2586(0.0F), this.f3947.m2586(0.5F), Math.min(1.0F, var1.sB9cnchQ23fTMUKJ4N4DzT / var4));
         case 1 -> var10000 = var1.nmPULBh2bMe9y79P != 0 && !C0819.m0946() ? C0067.m1330(var1.nmPULBh2bMe9y79P, 0.15F) : this.f6286.m2586(var1.sB9cnchQ23fTMUKJ4N4DzT * 0.08F);
         case 2 -> var10000 = C0067.m0957(this.f3947.m2586(0.5F), this.f6286.m2586(0.0F), Math.min(1.0F, var2));
         case 3 -> var10000 = C0819.m0946() ? C0819.m0511(var1.sB9cnchQ23fTMUKJ4N4DzT / var4 * 2.0F) : C0067.m0449((float)(((double)(var1.sB9cnchQ23fTMUKJ4N4DzT / var4) * 0.8 + C0705.m1166() * 0.1) % (double)1.0F), 0.65F, 1.0F, 255);
         case 4 -> var10000 = C0819.m0946() ? C0819.m0511(var1.TbahjK5dSCWwbwFGc5mbNG5 * 3.0F) : C0067.m0449(var1.TbahjK5dSCWwbwFGc5mbNG5, 0.6F, 1.0F, 255);
         default -> var10000 = this.f6286.m2586(var1.sB9cnchQ23fTMUKJ4N4DzT * 0.08F);
      }

      int var5 = var10000;
      if (this.f2538.m0946()) {
         var5 = C0067.m0957(var5, this.f3947.m2586(0.5F), var3);
      }

      return var5;
   }

   public void m0925(WorldRenderContext var1, float var2) {
      double var3 = C0705.m1166();
      float var5 = this.f0981.m2298();
      float var6 = 0.09F / this.f2692.m2298();
      float var7 = this.f2462.m2298();
      int var8 = this.f6566.m1886();
      float var9 = var5 * 0.55F;
      String var10 = (String)this.f5257.m1445();
      boolean var11 = var10.equals(f2505);
      boolean var12 = this.f0130.m0707(f1020) || this.f0130.m0707(f5230);
      float var13 = this.f1648.m2298();
      float var14 = this.f5483.m2298();
      Quaternionf var15 = new Quaternionf();
      Iterator var16 = this.f0150.iterator();

      while(var16.hasNext()) {
         com_sakura_ROOT.modules.C0221 var17 = (com_sakura_ROOT.modules.C0221)var16.next();
         double var18 = var3 - var17.qfVAKKXMCmkcMvQ;
         double var20 = (double)(var17.jiDXMTrsEVNJVf * var6 + var5 + (float)(var8 - 1) * var9);
         if (var18 > var20 + 0.1) {
            var16.remove();
         } else {
            float var22 = this.f3316.m2298() * var17.ie5RUEGjCmQRsuFDhGCot;
            float var23 = Math.max(1.0F, this.f3542.m2298() * var17.ie5RUEGjCmQRsuFDhGCot);
            if (this.f5176.m0946()) {
               float var24 = (float)(var18 / (double)var6);
               if (var24 < var23 + 1.5F && !this.f3508.m0707(f8330)) {
                  float var25 = (1.0F - var24 / (var23 + 1.5F)) * (var11 ? 0.8F : var7);
                  int var26 = this.f6286.m2586(var24 * 0.1F);
                  float var27 = this.f3508.m0707(f0275) ? Math.max(0.2F, var17.jiDXMTrsEVNJVf - var24) : var24;
                  C0327.m0090(var17.t6uhL6ktQaAdU7DqM48ctoGg, var17.ZXmW2KmiyLVyLi + 0.06, var17.fZrQbcgUQHULHUMeMUSHqdG4, var27, 0.5F, C0067.m0399(var26, var25 * 0.6F), C0760.a, 0.0F);
                  C0327.m0090(var17.t6uhL6ktQaAdU7DqM48ctoGg, var17.ZXmW2KmiyLVyLi + 0.061, var17.fZrQbcgUQHULHUMeMUSHqdG4, var27, 0.14F, C0067.m0399(C0067.m0957(var26, -1, 0.5F), var25), C0760.b, 0.0F);
               }
            }

            if (this.f1096.m0946() && var18 < 0.35) {
               float var54 = 1.0F - (float)(var18 / 0.35);
               C0327.m2879(C0760.a, var17.t6uhL6ktQaAdU7DqM48ctoGg, var17.ZXmW2KmiyLVyLi + 0.05, var17.fZrQbcgUQHULHUMeMUSHqdG4, 2.5F + (float)var18 * 6.0F, 0.0F, C0067.m0399(this.f6286.m2586(0.0F), var54 * 0.7F), true);
            }

            for(com_sakura_ROOT.modules.C0610 var56 : var17.f2414) {
               for(int var57 = 0; var57 < var8; ++var57) {
                  float var58 = (float)((var18 - (double)(var56.thBV7QuZ9oz2xY * var6) - (double)((float)var57 * var9)) / (double)var5);
                  if (!(var58 <= 0.0F) && !(var58 >= 1.0F)) {
                     float var28 = 1.0F - this.f4153.m2298() * Math.min(1.0F, var56.sB9cnchQ23fTMUKJ4N4DzT / var23);
                     float var29 = 1.0F - this.f3413.m2298() * var56.jZDyLn5pWipTA4n8QTqXgCm;
                     float var30 = this.m0264(var58);
                     float var31 = Math.max(0.0F, (var58 - 0.6F) / 0.4F);
                     float var32 = 1.0F;
                     double var33 = (double)0.0F;
                     if (this.f7206.m0707(f3198)) {
                        var32 = 1.0F - C0138.m3083(var31);
                     } else if (this.f7206.m0707(f0446)) {
                        var33 = (double)C0138.m3083(var31) * ((double)(var22 * var29) + (double)1.0F);
                     }

                     float var35 = (float)(0.04 + (double)(var22 * var30 * var28 * var29));
                     float var36 = this.m2226(var58) * var7 * var28;
                     int var37 = this.m2483(var56, var30, var58);
                     if (this.f6530.m0946() && !var56.Lw2PuCS2HSFjhXMxACW && var58 > 0.45F && var57 == 0) {
                        var56.Lw2PuCS2HSFjhXMxACW = true;
                        if (var56.TbahjK5dSCWwbwFGc5mbNG5 < this.f3193.m2298()) {
                           this.m1028(var56, var56.C24VVtYcQdLpK75 + (double)var35, var37);
                        }
                     }

                     if (var10.equals(f2917)) {
                        var36 *= 0.7F + 0.3F * (float)Math.sin(var3 * (double)30.0F + (double)(var56.TbahjK5dSCWwbwFGc5mbNG5 * 40.0F));
                     }

                     if (var11) {
                        this.m0814(var56, var58, var30, var35, var22, var28, var29, var32, var33, var13, var37, var15);
                     } else if (!(var36 < 0.01F)) {
                        float var38 = (1.0F - var13 * var32) / 2.0F;
                        if (this.f0130.m0707(f7842)) {
                           float var39 = C0138.m0834(Math.min(1.0F, var58 * 2.0F)) * (1.0F - Math.max(0.0F, var58 - 0.5F) * 2.0F);
                           var38 = (1.0F - var13 * var32 * Math.max(0.05F, var39)) / 2.0F;
                        }

                        if (var12) {
                           double var59 = (double)var56.ed4AuJpLMzuS9HDt6Q7ehay + (double)0.5F;
                           double var41 = (double)var56.kVjXopa8GVJxWLHycX2ZdL4 + (double)0.5F;
                           double var43 = var56.C24VVtYcQdLpK75 + (double)0.5F * (double)var13 + (double)(var22 * var29 * (float)Math.sin((double)var58 * Math.PI) * var28) - var33;
                           this.m0793(var15, var56, var58);
                           this.m0370(var10, var59, var43, var41, var13 * var32, var15, var37, var36, var14);
                        } else {
                           double var60 = var56.C24VVtYcQdLpK75 + 0.002 + (this.f0130.m0707(f3142) ? (double)var35 - 0.04 : (double)0.0F) - var33;
                           double var61 = this.f0130.m0707(f3142) ? var60 + (double)var13 * 0.9 * (double)var32 : var60 + (double)(var35 * (this.f7206.m0707(f3198) ? Math.max(0.05F, var32) : 1.0F));
                           this.m2650(var10, (double)((float)var56.ed4AuJpLMzuS9HDt6Q7ehay + var38), var60, (double)((float)var56.kVjXopa8GVJxWLHycX2ZdL4 + var38), (double)((float)(var56.ed4AuJpLMzuS9HDt6Q7ehay + 1) - var38), var61, (double)((float)(var56.kVjXopa8GVJxWLHycX2ZdL4 + 1) - var38), var37, var36, var14);
                           if (this.f7639.m0946() && (var10.equals(f7709) || var10.equals(f1598))) {
                              float var62 = (float)Math.max((double)0.0F, (double)1.0F - Math.abs(((double)(var56.ed4AuJpLMzuS9HDt6Q7ehay + var56.kVjXopa8GVJxWLHycX2ZdL4) * (double)0.5F - var3 * (double)5.0F) % (double)7.0F + (double)3.5F) / 1.2);
                              if (var62 > 0.01F) {
                                 C0327.m2820((double)((float)var56.ed4AuJpLMzuS9HDt6Q7ehay + var38), var61 - 0.001, (double)((float)var56.kVjXopa8GVJxWLHycX2ZdL4 + var38), (double)((float)(var56.ed4AuJpLMzuS9HDt6Q7ehay + 1) - var38), var61 + 0.001, (double)((float)(var56.kVjXopa8GVJxWLHycX2ZdL4 + 1) - var38), C0067.m0399(-1, var62 * var36 * 0.55F), 0, 0, 0.0F);
                              }
                           }

                           if (this.f0130.m0707(f0238) && var14 > 0.0F) {
                              int var63 = C0067.m0399(C0067.m0957(var37, -1, 0.45F), var36 * 0.7F);

                              for(double var44 = var60 + (double)1.0F; var44 < var61 - 0.05; ++var44) {
                                 double var46 = (double)((float)var56.ed4AuJpLMzuS9HDt6Q7ehay + var38);
                                 double var48 = (double)((float)var56.kVjXopa8GVJxWLHycX2ZdL4 + var38);
                                 double var50 = (double)((float)(var56.ed4AuJpLMzuS9HDt6Q7ehay + 1) - var38);
                                 double var52 = (double)((float)(var56.kVjXopa8GVJxWLHycX2ZdL4 + 1) - var38);
                                 C0327.m2492(var46, var44, var48, var50, var44, var48, var14 * 0.7F, var63);
                                 C0327.m2492(var50, var44, var48, var50, var44, var52, var14 * 0.7F, var63);
                                 C0327.m2492(var50, var44, var52, var46, var44, var52, var14 * 0.7F, var63);
                                 C0327.m2492(var46, var44, var52, var46, var44, var48, var14 * 0.7F, var63);
                              }
                           }
                        }

                        if (this.f4094.m0946()) {
                           C0327.m2879(C0760.a, (double)var56.ed4AuJpLMzuS9HDt6Q7ehay + (double)0.5F, var56.C24VVtYcQdLpK75 + (double)var35 + 0.01 - var33, (double)var56.kVjXopa8GVJxWLHycX2ZdL4 + (double)0.5F, 1.4F, 0.0F, C0067.m0399(var37, var36 * 0.45F), true);
                        }
                     }
                  } else if (var57 == var8 - 1 && var58 >= 1.0F && !var56.i7kNUCv9bjT36t) {
                     var56.i7kNUCv9bjT36t = true;
                     if (this.f7206.m0707(f6627)) {
                        this.m2897(var56, this.m2483(var56, 0.0F, 1.0F));
                     }

                     if (this.f1661.m0946() && var56.jZDyLn5pWipTA4n8QTqXgCm < 0.55F) {
                        this.m1537(var56);
                     }
                  }
               }
            }
         }
      }

      this.m0595();
   }

   private void m0793(Quaternionf var1, com_sakura_ROOT.modules.C0610 var2, float var3) {
      if (this.f0130.m0707(f1020)) {
         var1.identity().rotateAxis((float)(Math.PI * (double)C0138.m3083(var3)), -var2.nqdgZHbBQakVRxN5fV4k, 0.0F, var2.nRsQutPqD8m6D99Gx7qVcEcW);
      } else {
         var1.identity().rotateY((float)((Math.PI * 2D) * (double)C0138.m3083(var3))).rotateX((float)((double)var3 * Math.PI * (double)0.5F));
      }

   }

   private void m0814(com_sakura_ROOT.modules.C0610 var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, double var9, float var11, int var12, Quaternionf var13) {
      if (var1.t8iGjuBXBgnNEh7T != null) {
         double var14 = (double)var4 - 0.04;
         if (this.f0130.m0707(f3142)) {
            var14 = (double)(var5 * var3 * var7);
         }

         var14 -= var9;
         float var16 = var11 * var8;
         if (this.f0130.m0707(f7842)) {
            var16 *= 0.6F + 0.4F * C0138.m0834(Math.min(1.0F, var2 * 2.0F));
            var14 = (double)0.25F * Math.sin((double)var2 * Math.PI);
         }

         if (!(var14 < 0.015) || this.f0130.m0707(f1020) || this.f0130.m0707(f5230)) {
            double var17 = (double)var1.ed4AuJpLMzuS9HDt6Q7ehay + (double)0.5F;
            double var19 = (double)var1.kVjXopa8GVJxWLHycX2ZdL4 + (double)0.5F;
            double var21 = var1.C24VVtYcQdLpK75 - (double)var16 / (double)2.0F + var14;
            Quaternionf var23 = null;
            if (this.f0130.m0707(f1020) || this.f0130.m0707(f5230)) {
               this.m0793(var13, var1, var2);
               var23 = var13;
               var21 = var1.C24VVtYcQdLpK75 + 0.1 + var14;
            }

            C0327.m2833(var1.t8iGjuBXBgnNEh7T, var17, var21, var19, var16, var23, var1.NkiDcZHTttbRvFSRcQWM);
            if (this.f0130.m0707(f0238) && var23 == null) {
               for(double var24 = var21 - (double)var16; var24 > var1.C24VVtYcQdLpK75 - (double)var16 / (double)2.0F + 0.02; var24 -= (double)var16) {
                  C0327.m2833(var1.t8iGjuBXBgnNEh7T, var17, var24, var19, var16, (Quaternionf)null, var1.NkiDcZHTttbRvFSRcQWM);
               }
            }

            if (this.f5371.m0946()) {
               float var29 = this.m2226(var2) * var6;
               int var25 = C0067.m0957(var12, -1, 0.4F);
               if (var23 == null) {
                  double var26 = (double)var16 / (double)2.0F + 0.004;
                  C0327.m2820(var17 - var26, var21 - var26, var19 - var26, var17 + var26, var21 + var26, var19 + var26, 0, 0, C0067.m0399(var25, var29), Math.max(0.03F, this.f5483.m2298()));
               } else {
                  C0327.BNTrkfYYJnCJ(C0354.a, var17, var21, var19, var16 + 0.01F, var23, 0, C0067.m0399(var25, var29), Math.max(0.03F, this.f5483.m2298()));
               }

               C0327.m2879(C0760.a, var17, var1.C24VVtYcQdLpK75 + 0.02, var19, 1.6F, 0.0F, C0067.m0399(var12, var29 * 0.4F), true);
            }

         }
      }
   }

   private void m2650(String var1, double var2, double var4, double var6, double var8, double var10, double var12, int var14, float var15, float var16) {
      int var17 = C0067.m0957(var14, -1, 0.45F);
      byte var19 = -1;
      switch (var1.hashCode()) {
         case -440373695:
            if (var1.equals(f2917)) {
               var19 = 3;
            }
            break;
         case 2424310:
            if (var1.equals(f5504)) {
               var19 = 2;
            }
            break;
         case 80066187:
            if (var1.equals(f1598)) {
               var19 = 0;
            }
            break;
         case 1062183912:
            if (var1.equals(f6395)) {
               var19 = 1;
            }
      }

      switch (var19) {
         case 0:
            C0327.m2820(var2, var4, var6, var8, var10, var12, C0067.m0399(C0067.m1330(var14, this.f3029.m2298()), Math.min(1.0F, var15 * 1.6F)), C0067.m0399(C0067.m2333(var14, 0.25F), Math.min(1.0F, var15 * 1.5F)), var16 > 0.0F ? C0067.m0399(var17, var15) : 0, var16);
            break;
         case 1:
            C0327.m2820(var2, var4, var6, var8, var10, var12, 0, 0, C0067.m0399(var17, Math.min(1.0F, var15 * 1.6F)), Math.max(0.03F, var16));
            break;
         case 2:
            C0327.m2820(var2, var4, var6, var8, var10, var12, C0067.m0399(var14, var15 * 0.25F), C0067.m0399(var14, var15 * 0.15F), C0067.m0399(var17, Math.min(1.0F, var15 * 1.8F)), Math.max(0.05F, var16 * 1.4F));
            C0327.m2879(C0760.a, (var2 + var8) / (double)2.0F, var10 + 0.01, (var6 + var12) / (double)2.0F, 1.8F, 0.0F, C0067.m0399(var14, var15 * 0.35F), true);
            break;
         case 3:
            C0327.m2820(var2, var4, var6, var8, var10, var12, C0067.m0399(var14, var15 * 0.35F), C0067.m0399(var14, var15 * 0.28F), C0067.m0399(var17, var15), Math.max(0.02F, var16 * 0.6F));
            double var20 = (var4 + var10) / (double)2.0F;
            int var22 = C0067.m0399(var17, var15 * 0.7F);
            C0327.m2492(var2, var20, var6, var8, var20, var6, 0.02F, var22);
            C0327.m2492(var8, var20, var6, var8, var20, var12, 0.02F, var22);
            C0327.m2492(var8, var20, var12, var2, var20, var12, 0.02F, var22);
            C0327.m2492(var2, var20, var12, var2, var20, var6, 0.02F, var22);
            break;
         default:
            C0327.m2820(var2, var4, var6, var8, var10, var12, C0067.m0399(C0067.m1330(var14, this.f3029.m2298()), var15 * 0.75F), C0067.m0399(var14, var15 * 0.55F), var16 > 0.0F ? C0067.m0399(var17, var15) : 0, var16);
      }

   }

   private void m0370(String var1, double var2, double var4, double var6, float var8, Quaternionf var9, int var10, float var11, float var12) {
      int var13 = C0067.m0957(var10, -1, 0.45F);
      byte var16 = -1;
      switch (var1.hashCode()) {
         case 2424310:
            if (var1.equals(f5504)) {
               var16 = 2;
            }
            break;
         case 80066187:
            if (var1.equals(f1598)) {
               var16 = 0;
            }
            break;
         case 1062183912:
            if (var1.equals(f6395)) {
               var16 = 1;
            }
      }

      int var10000;
      switch (var16) {
         case 0 -> var10000 = C0067.m0399(var10, Math.min(1.0F, var11 * 1.5F));
         case 1 -> var10000 = 0;
         case 2 -> var10000 = C0067.m0399(var10, var11 * 0.2F);
         default -> var10000 = C0067.m0399(var10, var11 * 0.5F);
      }

      int var14 = var10000;
      C0327.BNTrkfYYJnCJ(C0354.a, var2, var4, var6, var8, var9, var14, C0067.m0399(var13, Math.min(1.0F, var11 * 1.4F)), Math.max(0.03F, var12));
      if (var1.equals(f5504)) {
         C0327.m1911(C0760.a, var2, var4, var6, var8 * 2.2F, 0.0F, C0067.m0399(var10, var11 * 0.35F), true);
      }

   }

   private void m1028(com_sakura_ROOT.modules.C0610 var1, double var2, int var4) {
      com_sakura_ROOT.modules.C0978 var5 = new com_sakura_ROOT.modules.C0978();
      var5.Cbj8dDNBmceggqrf = this.f2714.m0707(f2876);
      String var6 = (String)this.f2714.m1445();
      byte var7 = -1;
      switch (var6.hashCode()) {
         case -2137389811:
            if (var6.equals(f2468)) {
               var7 = 1;
            }
            break;
         case -1907807159:
            if (var6.equals(f0775)) {
               var7 = 2;
            }
            break;
         case 80204865:
            if (var6.equals(f7836)) {
               var7 = 0;
            }
      }

      C0760 var10001;
      switch (var7) {
         case 0 -> var10001 = C0760.c;
         case 1 -> var10001 = C0760.d;
         case 2 -> var10001 = C0760.h;
         default -> var10001 = C0760.l;
      }

      var5.f5660 = var10001;
      var5.f2710 = (double)var1.ed4AuJpLMzuS9HDt6Q7ehay + (double)0.5F;
      var5.f1535 = var2 + 0.1;
      var5.f4039 = (double)var1.kVjXopa8GVJxWLHycX2ZdL4 + (double)0.5F;
      var5.f5211 = (double)var1.nRsQutPqD8m6D99Gx7qVcEcW * 0.6 + (this.f6786.nextDouble() - (double)0.5F) * 0.4;
      var5.f0528 = (double)2.0F + this.f6786.nextDouble() * (double)2.0F;
      var5.f4740 = (double)var1.nqdgZHbBQakVRxN5fV4k * 0.6 + (this.f6786.nextDouble() - (double)0.5F) * 0.4;
      var5.f3370 = 0.8F + this.f6786.nextFloat() * 0.5F;
      var5.f8113 = var5.Cbj8dDNBmceggqrf ? 0.14F : 0.2F;
      var5.f0231 = (this.f6786.nextFloat() - 0.5F) * 8.0F;
      var5.Sb5gVeThV9iagtBR4r993 = var4;
      var5.f3017.set(this.f6786.nextFloat() - 0.5F, this.f6786.nextFloat() - 0.5F, this.f6786.nextFloat() - 0.5F).normalize();
      this.f2571.add(var5);
      this.m3152();
   }

   private void m2897(com_sakura_ROOT.modules.C0610 var1, int var2) {
      int var3 = this.f5257.m0707(f2505) && var1.nmPULBh2bMe9y79P != 0 ? 6 : 4;
      int var4 = this.f5257.m0707(f2505) && var1.nmPULBh2bMe9y79P != 0 && !C0819.m0946() ? var1.nmPULBh2bMe9y79P : var2;

      for(int var5 = 0; var5 < var3; ++var5) {
         com_sakura_ROOT.modules.C0978 var6 = new com_sakura_ROOT.modules.C0978();
         var6.Cbj8dDNBmceggqrf = true;
         var6.f2710 = (double)var1.ed4AuJpLMzuS9HDt6Q7ehay + (double)0.25F + (double)(var5 % 2) * (double)0.5F;
         var6.f1535 = var1.C24VVtYcQdLpK75 + 0.2 + (double)(var5 / 4) * 0.3;
         var6.f4039 = (double)var1.kVjXopa8GVJxWLHycX2ZdL4 + (double)0.25F + (double)(var5 / 2 % 2) * (double)0.5F;
         var6.f5211 = (var6.f2710 - (double)var1.ed4AuJpLMzuS9HDt6Q7ehay - (double)0.5F) * (double)3.0F + (double)var1.nRsQutPqD8m6D99Gx7qVcEcW;
         var6.f0528 = (double)1.5F + this.f6786.nextDouble() * (double)1.5F;
         var6.f4740 = (var6.f4039 - (double)var1.kVjXopa8GVJxWLHycX2ZdL4 - (double)0.5F) * (double)3.0F + (double)var1.nqdgZHbBQakVRxN5fV4k;
         var6.f3370 = 0.6F + this.f6786.nextFloat() * 0.4F;
         var6.f8113 = 0.18F;
         var6.f0231 = (this.f6786.nextFloat() - 0.5F) * 10.0F;
         var6.Sb5gVeThV9iagtBR4r993 = var4;
         var6.f3017.set(this.f6786.nextFloat() - 0.5F, this.f6786.nextFloat() - 0.5F, this.f6786.nextFloat() - 0.5F).normalize();
         this.f2571.add(var6);
      }

      this.m3152();
   }

   private void m1537(com_sakura_ROOT.modules.C0610 var1) {
      for(int var2 = 0; var2 < 3; ++var2) {
         com_sakura_ROOT.modules.C0978 var3 = new com_sakura_ROOT.modules.C0978();
         var3.Cbj8dDNBmceggqrf = false;
         var3.f5660 = C0760.a;
         var3.f2710 = (double)var1.ed4AuJpLMzuS9HDt6Q7ehay + 0.2 + this.f6786.nextDouble() * 0.6;
         var3.f1535 = var1.C24VVtYcQdLpK75 + 0.1;
         var3.f4039 = (double)var1.kVjXopa8GVJxWLHycX2ZdL4 + 0.2 + this.f6786.nextDouble() * 0.6;
         var3.f5211 = (double)var1.nRsQutPqD8m6D99Gx7qVcEcW * 0.6 + (this.f6786.nextDouble() - (double)0.5F) * (double)0.5F;
         var3.f0528 = 0.3 + this.f6786.nextDouble() * 0.4;
         var3.f4740 = (double)var1.nqdgZHbBQakVRxN5fV4k * 0.6 + (this.f6786.nextDouble() - (double)0.5F) * (double)0.5F;
         var3.f3370 = 0.7F + this.f6786.nextFloat() * 0.5F;
         var3.f8113 = 0.45F + this.f6786.nextFloat() * 0.3F;
         var3.Sb5gVeThV9iagtBR4r993 = var1.nmPULBh2bMe9y79P != 0 ? C0067.m0957(var1.nmPULBh2bMe9y79P, -4673376, 0.6F) : -4673376;
         var3.ZsyPGTDnwW4NcFx8 = true;
         this.f2571.add(var3);
      }

      this.m3152();
   }

   private void m3152() {
      while(this.f2571.size() > C0834.m2285()) {
         this.f2571.remove(0);
      }

   }

   private void m0595() {
      float var1 = C0705.m0619();
      Quaternionf var2 = new Quaternionf();
      float var3 = this.f5257.m0707(f2505) ? 0.9F : this.f2462.m2298() * 1.4F;
      Iterator var4 = this.f2571.iterator();

      while(var4.hasNext()) {
         com_sakura_ROOT.modules.C0978 var5 = (com_sakura_ROOT.modules.C0978)var4.next();
         if (!var5.m0657(var1, var5.ZsyPGTDnwW4NcFx8 ? -0.2F : 6.0F, !var5.ZsyPGTDnwW4NcFx8)) {
            var4.remove();
         } else if (var5.ZsyPGTDnwW4NcFx8) {
            C0327.m1911(C0760.a, var5.f2710, var5.f1535, var5.f4039, var5.f8113 * (1.0F + var5.f1581), 0.0F, C0067.m0399(var5.Sb5gVeThV9iagtBR4r993, var5.m2568() * 0.45F), false);
         } else {
            float var6 = var5.m2568() * var3;
            if (var5.Cbj8dDNBmceggqrf) {
               var2.identity().rotateAxis(var5.f6615, var5.f3017);
               C0327.BNTrkfYYJnCJ(C0354.a, var5.f2710, var5.f1535, var5.f4039, var5.f8113, var2, C0067.m0399(var5.Sb5gVeThV9iagtBR4r993, var6 * 0.5F), C0067.m0399(C0067.m0957(var5.Sb5gVeThV9iagtBR4r993, -1, 0.45F), Math.min(1.0F, var6)), 0.02F);
            } else {
               C0327.m1911(var5.f5660, var5.f2710, var5.f1535, var5.f4039, var5.f8113, var5.f6615, C0067.m0399(C0067.m0957(var5.Sb5gVeThV9iagtBR4r993, -1, 0.3F), Math.min(1.0F, var6)), true);
            }
         }
      }

   }

   static {
      f2110 = f1404[0];
      f6436 = f1404[1];
      f6650 = f1404[2];
      f6343 = f1404[3];
      f0480 = f1404[4];
      f2419 = f1404[5];
      f0863 = f1404[6];
      f4898 = f1404[7];
      f1757 = f1404[8];
      f7857 = f1404[9];
      f7823 = f1404[10];
      f1314 = f1404[11];
      f7290 = f1404[12];
      f3782 = f1404[13];
      f2615 = f1404[14];
      f1336 = f1404[15];
      f5754 = f1404[16];
      f6107 = f1404[17];
      f4492 = f1404[18];
      f3761 = f1404[19];
      f4140 = f1404[20];
      f5921 = f1404[21];
      f6554 = f1404[22];
      f5930 = f1404[23];
      f8039 = f1404[24];
      f0565 = f1404[25];
      f3625 = f1404[26];
      f5401 = f1404[27];
      f1296 = f1404[28];
      f0433 = f1404[29];
      f3950 = f1404[30];
      f2551 = f1404[31];
      f4966 = f1404[32];
      f6445 = f1404[33];
      f0786 = f1404[34];
      f1049 = f1404[35];
      f4466 = f1404[36];
      f4148 = f1404[37];
      f4864 = f1404[38];
      f0493 = f1404[39];
      f1865 = f1404[40];
      f8181 = f1404[41];
      f0040 = f1404[42];
      f5104 = f1404[43];
      f0249 = f1404[44];
      f5663 = f1404[45];
      f2088 = f1404[46];
      f3538 = f1404[47];
      f1601 = f1404[48];
      DLDSSQQVoCAXAU = f1404[49];
      f5400 = f1404[50];
      f0169 = f1404[51];
      f2205 = f1404[52];
      f6720 = f1404[53];
      f5569 = f1404[54];
      f1632 = f1404[55];
      f3071 = f1404[56];
      DpwRWutqqxUC = f1404[57];
      f8240 = f1404[58];
      f3326 = f1404[59];
      f1946 = f1404[60];
      f8352 = f1404[61];
      f8003 = f1404[62];
      f0860 = f1404[63];
      f3707 = f1404[64];
      f5426 = f1404[65];
      f2995 = f1404[66];
      f5991 = f1404[67];
      f5142 = f1404[68];
      f2887 = f1404[69];
      f6128 = f1404[70];
      f6085 = f1404[71];
      f5552 = f1404[72];
      f3350 = f1404[73];
      f6260 = f1404[74];
      f0100 = f1404[75];
      f3048 = f1404[76];
      f5146 = f1404[77];
      f5686 = f1404[78];
      f3791 = f1404[79];
      f0682 = f1404[80];
      f7193 = f1404[81];
      f1383 = f1404[82];
      f6267 = f1404[83];
      f7255 = f1404[84];
      f2849 = f1404[85];
      f5234 = f1404[86];
      f4109 = f1404[87];
      f8223 = f1404[88];
      f5048 = f1404[89];
      f6125 = f1404[90];
      f7061 = f1404[91];
      f4075 = f1404[92];
      f7064 = f1404[93];
      f5162 = f1404[94];
      f8280 = f1404[95];
      f3984 = f1404[96];
      f5675 = f1404[97];
      f2336 = f1404[98];
      f3524 = f1404[99];
      f3167 = f1404[100];
      f6297 = f1404[101];
      f5133 = f1404[102];
      f0771 = f1404[103];
      f3845 = f1404[104];
      f7812 = f1404[105];
      f1692 = f1404[106];
      f5411 = f1404[107];
      f8006 = f1404[108];
      f4087 = f1404[109];
      f0288 = f1404[110];
      f1192 = f1404[111];
      f4484 = f1404[112];
      f8058 = f1404[113];
      f0701 = f1404[114];
      f6741 = f1404[115];
      f4120 = f1404[116];
      f6218 = f1404[117];
      f5697 = f1404[118];
      f7657 = f1404[119];
      f1373 = f1404[120];
      f3598 = f1404[121];
      f2245 = f1404[122];
      f3152 = f1404[123];
      f5322 = f1404[124];
      f1070 = f1404[125];
      f8431 = f1404[126];
      f8313 = f1404[127];
      f3520 = new String[]{f2110, f6436, f6650, f6343, f0480, f2419, f0863, f4898, f1757, f7857, f7823, f1314, f7290, f3782, f2615, f1336, f5754, f6107, f4492, f3761, f4140, f5921, f6554, f5930, f8039, f0565, f3625, f5401, f1296, f0433, f3950, f2551, f4966, f6445, f0786, f1049, f4466, f4148, f4864, f0493, f1865, f8181, f0040, f5104, f0249, f5663, f2088, f3538, f1601, DLDSSQQVoCAXAU, f5400, f0169, f2205, f6720, f5569, f1632, f3071, DpwRWutqqxUC, f8240, f3326, f1946, f8352, f8003, f0860, f3707, f5426, f2995, f5991, f5142, f2887, f6128, f6085, f5552, f3350, f6260, f0100, f3048, f5146, f5686, f3791, f0682, f7193, f1383, f6267, f7255, f2849, f5234, f4109, f8223, f5048, f6125, f7061, f4075, f7064, f5162, f8280, f3984, f5675, f2336, f3524, f3167, f6297, f5133, f0771, f3845, f7812, f1692, f5411, f8006, f4087, f0288, f1192, f4484, f8058, f0701, f6741, f4120, f6218, f5697, f7657, f1373, f3598, f2245, f3152, f5322, f1070, f8431, f8313};
      f5778 = f3520[0];
      f6031 = f3520[1];
      f3097 = f3520[2];
      f2992 = f3520[3];
      f1580 = f3520[4];
      f3650 = f3520[5];
      f5971 = f3520[6];
      f2048 = f3520[7];
      f6172 = f3520[8];
      f2097 = f3520[9];
      f6489 = f3520[10];
      f7071 = f3520[11];
      f2255 = f3520[12];
      f5948 = f3520[13];
      f4818 = f3520[14];
      f6574 = f3520[15];
      f5891 = f3520[16];
      f7642 = f3520[17];
      f0111 = f3520[18];
      f7192 = f3520[19];
      f5655 = f3520[20];
      f6508 = f3520[21];
      f1066 = f3520[22];
      f6413 = f3520[23];
      f7662 = f3520[24];
      f0508 = f3520[25];
      f3261 = f3520[26];
      f5554 = f3520[27];
      f8032 = f3520[28];
      f1465 = f3520[29];
      f0755 = f3520[30];
      f7484 = f3520[31];
      f6236 = f3520[32];
      f3593 = f3520[33];
      f6438 = f3520[34];
      f3228 = f3520[35];
      f4447 = f3520[36];
      f3230 = f3520[37];
      f7819 = f3520[38];
      f7833 = f3520[39];
      f2524 = f3520[40];
      f5752 = f3520[41];
      f4657 = f3520[42];
      f1513 = f3520[43];
      f7311 = f3520[44];
      f0802 = f3520[45];
      f5225 = f3520[46];
      f7798 = f3520[47];
      f0020 = f3520[48];
      f2717 = f3520[49];
      f1684 = f3520[50];
      f3983 = f3520[51];
      f5659 = f3520[52];
      f3142 = f3520[53];
      f0238 = f3520[54];
      f1020 = f3520[55];
      f5230 = f3520[56];
      f7842 = f3520[57];
      f5564 = f3520[58];
      f1503 = f3520[59];
      f3198 = f3520[60];
      f0446 = f3520[61];
      f6627 = f3520[62];
      f6759 = f3520[63];
      f7154 = f3520[64];
      f5685 = f3520[65];
      f6642 = f3520[66];
      f5831 = f3520[67];
      f0518 = f3520[68];
      f1241 = f3520[69];
      f7210 = f3520[70];
      f0275 = f3520[71];
      f8330 = f3520[72];
      f2503 = f3520[73];
      f1518 = f3520[74];
      f4640 = f3520[75];
      f7709 = f3520[76];
      f1598 = f3520[77];
      f2505 = f3520[78];
      f6395 = f3520[79];
      f5504 = f3520[80];
      f2917 = f3520[81];
      f0396 = f3520[82];
      f2037 = f3520[83];
      nhoVQSVRDuAEnAZ = f3520[84];
      f6376 = f3520[85];
      f2633 = f3520[86];
      f7910 = f3520[87];
      f1041 = f3520[88];
      f7299 = f3520[89];
      f4486 = f3520[90];
      f1754 = f3520[91];
      f4292 = f3520[92];
      f1417 = f3520[93];
      f7955 = f3520[94];
      f2754 = f3520[95];
      f2401 = f3520[96];
      f0818 = f3520[97];
      f4090 = f3520[98];
      f7858 = f3520[99];
      f3860 = f3520[100];
      f6155 = f3520[101];
      f6330 = f3520[102];
      f6934 = f3520[103];
      f7836 = f3520[104];
      f2468 = f3520[105];
      f2876 = f3520[106];
      f0775 = f3520[107];
      f5335 = f3520[108];
      f3183 = f3520[109];
      f3136 = f3520[110];
      f1347 = f3520[111];
      f1520 = f3520[112];
      f4116 = f3520[113];
      f4584 = f3520[114];
      f1724 = f3520[115];
      f5452 = f3520[116];
      f4670 = f3520[117];
      f4541 = f3520[118];
      f3072 = f3520[119];
      f2807 = f3520[120];
      f4047 = f3520[121];
      f1788 = f3520[122];
      f5102 = f3520[123];
      f7633 = f3520[124];
      f5924 = f3520[125];
      f5539 = f3520[126];
      f0688 = f3520[127];
      f4739 = new String[]{f2992, f4541, f3072, f2807, f4047, f2917, f1788, f5102, f7633, f5924, f5539, f0688};
   }

   // $FF: synthetic method
   private static CallSite m0643(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f3520[var3] + var4;
   }

   // $FF: synthetic method
   private static int m2178(int var0) {
      return var0 ^ 1147381262;
   }
}
