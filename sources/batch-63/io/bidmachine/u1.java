package io.bidmachine;

import io.bidmachine.utils.BMError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class u1 implements Runnable {
    public final /* synthetic */ BidMachineAd.d a;
    public final /* synthetic */ BMError b;

    public /* synthetic */ u1(BidMachineAd.d dVar, BMError bMError) {
        this.a = dVar;
        this.b = bMError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BidMachineAd.d.b(this.a, this.b);
    }
}
