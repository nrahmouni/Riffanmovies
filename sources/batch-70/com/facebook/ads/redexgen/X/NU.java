package com.facebook.ads.redexgen.X;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class NU {
    public final long A00;
    public final TF A01;
    public final String A02;
    public final JSONObject A03;

    public NU(JSONObject jSONObject, TF tf, String str, long j) {
        this.A03 = jSONObject;
        this.A01 = tf;
        this.A02 = str;
        this.A00 = j;
    }

    public final long A00() {
        return this.A00;
    }

    public final TF A01() {
        return this.A01;
    }

    public final String A02() {
        return this.A02;
    }

    public final JSONObject A03() {
        return this.A03;
    }
}
