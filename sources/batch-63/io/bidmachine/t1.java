package io.bidmachine;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class t1 implements Runnable {
    public final /* synthetic */ BidMachineAd.d a;

    public /* synthetic */ t1(BidMachineAd.d dVar) {
        this.a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BidMachineAd.d.c(this.a);
    }
}
