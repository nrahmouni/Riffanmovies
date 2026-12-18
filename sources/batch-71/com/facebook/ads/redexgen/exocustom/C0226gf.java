package com.facebook.ads.redexgen.exocustom;

import android.content.SharedPreferences;
import com.facebook.ads.redexgen.X.O8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0226gf implements O8 {
    public final SharedPreferences A00;

    public C0226gf(SharedPreferences sharedPreferences) {
        this.A00 = sharedPreferences;
    }

    public final C0227gg A6A() {
        return new C0227gg(this.A00.edit(), null);
    }

    public final long A8I(String str, long j) {
        return this.A00.getLong(str, j);
    }

    public final String A96(String str, String str2) {
        return this.A00.getString(str, str2);
    }
}
