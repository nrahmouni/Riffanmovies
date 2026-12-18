package com.fyber.inneractive.sdk.web;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class T implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W f255a;

    public T(W w) {
        this.f255a = w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f255a.u.compareAndSet(false, true)) {
            this.f255a.d("onCancelResult(true);");
            this.f255a.v.set(false);
        }
    }
}
