package com.fyber.inneractive.sdk.web;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W f254a;

    public S(W w) {
        this.f254a = w;
    }

    public final void a(boolean z) {
        if (this.f254a.u.compareAndSet(false, true)) {
            this.f254a.d("onCancelResult(" + z + ");");
            this.f254a.v.set(false);
        }
    }
}
