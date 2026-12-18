package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.config.VersionInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class sj extends r7 {
    private static sj R;
    private String P;
    private final ei Q = qm.S().k();

    private sj() {
        this.H = "ironbeast";
        this.G = 2;
        this.I = "IS";
        this.P = VersionInfo.MAVEN_GROUP;
    }

    public static synchronized sj i() {
        if (R == null) {
            sj sjVar = new sj();
            R = sjVar;
            sjVar.e();
        }
        return R;
    }

    @Override // com.ironsource.r7
    public int c(wb wbVar) {
        ei eiVar;
        IronSource.AD_UNIT ad_unit;
        int iF = f(wbVar.c());
        if (iF == r7.e.BANNER.a()) {
            eiVar = this.Q;
            ad_unit = IronSource.AD_UNIT.BANNER;
        } else if (iF == r7.e.NATIVE_AD.a()) {
            eiVar = this.Q;
            ad_unit = IronSource.AD_UNIT.NATIVE_AD;
        } else {
            eiVar = this.Q;
            ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
        }
        return eiVar.a(ad_unit);
    }

    @Override // com.ironsource.r7
    public void d() {
        this.J.add(2001);
        this.J.add(2002);
        this.J.add(2003);
        this.J.add(2004);
        this.J.add(2200);
        this.J.add(2213);
        this.J.add(2211);
        this.J.add(2212);
        this.J.add(3001);
        this.J.add(3111);
        this.J.add(3011);
        this.J.add(3201);
        this.J.add(3116);
        this.J.add(Integer.valueOf(w6.b.b));
        this.J.add(3012);
        this.J.add(Integer.valueOf(w6.b.c));
        this.J.add(Integer.valueOf(w6.b.d));
        this.J.add(3015);
        this.J.add(3301);
        this.J.add(3007);
        this.J.add(3017);
        this.J.add(Integer.valueOf(w6.a.b));
        this.J.add(4001);
        this.J.add(4111);
        this.J.add(4002);
        this.J.add(4005);
        this.J.add(4300);
        this.J.add(4009);
    }

    @Override // com.ironsource.r7
    public boolean d(wb wbVar) {
        int iC = wbVar.c();
        return iC == 2004 || iC == 2005 || iC == 2204 || iC == 2301 || iC == 2300 || iC == 3009 || iC == 3502 || iC == 3501 || iC == 4005 || iC == 4009 || iC == 4502 || iC == 4501;
    }

    @Override // com.ironsource.r7
    public String e(int i) {
        return this.P;
    }

    @Override // com.ironsource.r7
    public void f(wb wbVar) {
        this.P = wbVar.b().optString("placement");
    }

    @Override // com.ironsource.r7
    public boolean j(wb wbVar) {
        return false;
    }
}
