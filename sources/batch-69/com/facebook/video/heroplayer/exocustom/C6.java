package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.fD;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C6 implements fD {
    public final long A5e() {
        return System.nanoTime();
    }

    public final void AJK(Object obj, long j) throws InterruptedException {
        obj.wait(j);
    }
}
