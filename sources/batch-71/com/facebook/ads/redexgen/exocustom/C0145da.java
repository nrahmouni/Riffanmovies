package com.facebook.ads.redexgen.exocustom;

import android.database.ContentObserver;
import android.os.Handler;
import com.facebook.ads.redexgen.X.Dc;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.da, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0145da extends ContentObserver {
    public final Dc A00;

    public C0145da(Handler handler, Dc dc) {
        super(handler);
        this.A00 = dc;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        return false;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.A00.A0f();
    }
}
