package com.facebook.ads.redexgen.X;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class SO {
    public final AtomicBoolean A00 = new AtomicBoolean(false);

    public final void A00(boolean z) {
        this.A00.set(z);
    }

    public final boolean A01() {
        return this.A00.get();
    }
}
