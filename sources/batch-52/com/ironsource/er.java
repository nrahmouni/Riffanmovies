package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.impressionData.ImpressionData;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class er extends r7 {
    private static er R;
    private String P;
    private final ei Q = qm.S().k();

    private er() {
        ((r7) this).H = dc.b;
        ((r7) this).G = 3;
        ((r7) this).I = "RV";
        this.P = "";
    }

    public static synchronized er i() {
        if (R == null) {
            er erVar = new er();
            R = erVar;
            erVar.e();
        }
        return R;
    }

    public int c(wb wbVar) {
        return this.Q.a(IronSource.AD_UNIT.REWARDED_VIDEO);
    }

    public void d() {
        ((r7) this).J.add(1000);
        ((r7) this).J.add(1001);
        ((r7) this).J.add(1002);
        ((r7) this).J.add(1003);
        ((r7) this).J.add(1200);
        ((r7) this).J.add(1209);
        ((r7) this).J.add(1210);
        ((r7) this).J.add(1211);
        ((r7) this).J.add(1212);
        ((r7) this).J.add(1213);
        ((r7) this).J.add(1220);
    }

    public boolean d(wb wbVar) {
        int iC = wbVar.c();
        return iC == 14 || iC == 514 || iC == 515 || iC == 516 || iC == 1003 || iC == 1005 || iC == 1203 || iC == 1010 || iC == 1301 || iC == 1302;
    }

    public String e(int i) {
        return (i == 15 || (i >= 300 && i < 400)) ? this.P : "";
    }

    public void f(wb wbVar) {
        if (wbVar.c() == 15 || (wbVar.c() >= 300 && wbVar.c() < 400)) {
            this.P = wbVar.b().optString(ImpressionData.IMPRESSION_DATA_KEY_PLACEMENT);
        }
    }

    public boolean j(wb wbVar) {
        return false;
    }
}
