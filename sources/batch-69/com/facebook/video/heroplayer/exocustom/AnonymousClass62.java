package com.facebook.video.heroplayer.exocustom;

import android.os.Handler;
import android.os.Looper;
import com.facebook.ads.redexgen.X.Lz;
import com.facebook.ads.redexgen.X.Y4;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.62, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class AnonymousClass62 extends DV {
    public final /* synthetic */ Lz A00;

    public AnonymousClass62(Lz lz) {
        this.A00 = lz;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final void A03(DW dw) {
        new Handler(Looper.getMainLooper()).post(new Y4(this));
    }
}
