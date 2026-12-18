package com.vungle.ads.internal;

import com.vungle.ads.BidTokenCallback;
import ih.h;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ BidTokenCallback a;
    public final /* synthetic */ h b;

    public /* synthetic */ d(BidTokenCallback bidTokenCallback, h hVar) {
        this.a = bidTokenCallback;
        this.b = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VungleInternal.a(this.a, this.b);
    }
}
