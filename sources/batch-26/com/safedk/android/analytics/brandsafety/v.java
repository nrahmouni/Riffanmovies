package com.safedk.android.analytics.brandsafety;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class v {
    public String a;
    public String b;
    public int c;
    public int d;

    public v(String str, String str2, int i, int i2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    public String toString() {
        return "viewAddress:" + this.a + ", sdkPackage: " + this.b + ",width: " + this.c + ", height: " + this.d;
    }
}
