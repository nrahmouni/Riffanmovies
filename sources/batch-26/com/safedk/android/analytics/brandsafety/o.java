package com.safedk.android.analytics.brandsafety;

import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class o {
    CreativeInfo a;
    String b;
    String c;

    public o(CreativeInfo creativeInfo, String str, String str2) {
        this.a = creativeInfo;
        this.b = str;
        this.c = System.currentTimeMillis() + ";" + str2;
    }

    public String toString() {
        return "what?: " + this.a.toString() + " how? " + this.b + " when?: " + this.c;
    }
}
