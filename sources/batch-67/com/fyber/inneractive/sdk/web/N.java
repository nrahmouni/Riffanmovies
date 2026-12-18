package com.fyber.inneractive.sdk.web;

import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class N implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W f250a;

    public N(W w) {
        this.f250a = w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        W w = this.f250a;
        w.f257a.stopLoading();
        IAlog.a("%sonLoadTimeout after %d msec", new Object[]{IAlog.a(w), Long.valueOf(w.n)});
        com.fyber.inneractive.sdk.flow.v vVar = w.h;
        if (vVar == null || w.d == null) {
            return;
        }
        vVar.a(com.fyber.inneractive.sdk.network.t.IGNITE_FLOW_FAILED_TO_LOAD_WEBPAGE, w.k, com.fyber.inneractive.sdk.ignite.j.LOAD_WEBPAGE_TIMEOUT.a(), w.d);
    }
}
