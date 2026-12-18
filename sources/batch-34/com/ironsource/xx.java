package com.ironsource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class xx implements Runnable {
    public final /* synthetic */ ur a;
    public final /* synthetic */ qr b;

    public /* synthetic */ xx(ur urVar, qr qrVar) {
        this.a = urVar;
        this.b = qrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ds.a.c(this.a, this.b);
    }
}
