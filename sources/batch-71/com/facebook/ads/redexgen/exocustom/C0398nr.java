package com.facebook.ads.redexgen.exocustom;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.facebook.ads.redexgen.X.3T;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0398nr implements 3T {
    public final C0396np A5H(Looper looper, Handler.Callback callback) {
        return new C0396np(new Handler(looper, callback));
    }

    public final long A6B() {
        return SystemClock.elapsedRealtime();
    }

    public final long AJt() {
        return SystemClock.uptimeMillis();
    }
}
