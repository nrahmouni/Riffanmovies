package com.facebook.video.heroplayer.exocustom;

import android.util.Log;
import com.facebook.ads.redexgen.X.gE;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC0270Bb implements gE {
    public int A00;

    public final void A9l(String str, String str2) {
        Log.i(str, str2);
    }

    public final void A9m(String str, String str2, Throwable th) {
        Log.i(str, str2, th);
    }

    public final boolean AAP(int i) {
        return this.A00 <= i;
    }

    public final void AIo(int i) {
        this.A00 = i;
    }
}
