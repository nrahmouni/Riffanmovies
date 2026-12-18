package com.yk.e.object;

import com.yk.e.I1I;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class AdInfo {
    public String I1I;
    public double IL1Iii;
    public String ILil;

    public AdInfo() {
        this.IL1Iii = 0.0d;
        this.ILil = "";
        this.I1I = "";
    }

    public String getNetworkName() {
        return this.I1I;
    }

    public double getRevenue() {
        return this.IL1Iii;
    }

    public String getRevenuePrecision() {
        return this.ILil;
    }

    public void setNetworkName(String str) {
        this.I1I = str;
    }

    public void setRevenue(double d) {
        this.IL1Iii = d;
    }

    public void setRevenuePrecision(String str) {
        this.ILil = str;
    }

    public String toString() {
        StringBuilder sbIL1Iii = I1I.IL1Iii("AdInfo{revenue=");
        sbIL1Iii.append(this.IL1Iii);
        sbIL1Iii.append(", revenuePrecision='");
        sbIL1Iii.append(this.ILil);
        sbIL1Iii.append('\'');
        sbIL1Iii.append(", networkName='");
        sbIL1Iii.append(this.I1I);
        sbIL1Iii.append('\'');
        sbIL1Iii.append('}');
        return sbIL1Iii.toString();
    }

    public AdInfo(double d, String str, String str2) {
        this.IL1Iii = d;
        this.ILil = str;
        this.I1I = str2;
    }
}
