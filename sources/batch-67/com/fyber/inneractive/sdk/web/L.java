package com.fyber.inneractive.sdk.web;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class L implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M f248a;

    public L(M m) {
        this.f248a = m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        W w = this.f248a.f249a;
        if (w.y) {
            return;
        }
        w.e(w.k);
    }
}
