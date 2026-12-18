package com.fyber.inneractive.sdk.flow;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class I implements Runnable {
    public final /* synthetic */ J a;

    public I(J j) {
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        N n = this.a.b;
        n.d(!n.t);
        this.a.b.n = null;
    }
}
