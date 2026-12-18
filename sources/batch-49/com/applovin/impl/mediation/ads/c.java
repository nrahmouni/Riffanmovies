package com.applovin.impl.mediation.ads;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ MaxAdViewImpl a;
    public final /* synthetic */ a.InterfaceC0009a b;
    public final /* synthetic */ com.applovin.impl.h c;

    public /* synthetic */ c(MaxAdViewImpl maxAdViewImpl, a.InterfaceC0009a interfaceC0009a, com.applovin.impl.h hVar) {
        this.a = maxAdViewImpl;
        this.b = interfaceC0009a;
        this.c = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MaxAdViewImpl.c(this.a, this.b, this.c);
    }
}
