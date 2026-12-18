package com.safedk.android.analytics.brandsafety.creatives;

import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class CreativeInfoAndCountPair implements Serializable {
    private static final long serialVersionUID = -7509291458978814775L;
    private CreativeInfo a;
    private int b;

    public CreativeInfoAndCountPair() {
    }

    public CreativeInfoAndCountPair(CreativeInfo ci) {
        this.a = ci;
        this.b = 1;
    }

    public CreativeInfo a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public void c() {
        this.b++;
    }

    public void d() {
        this.b--;
    }

    public String toString() {
        return super.toString();
    }
}
