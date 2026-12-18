package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.web.W;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class x {
    public InneractiveAdRequest a;
    public com.fyber.inneractive.sdk.response.e b;
    public final com.fyber.inneractive.sdk.config.global.r c;
    public final com.fyber.inneractive.sdk.config.T d;
    public boolean e = false;
    public boolean f = false;

    public abstract void a();

    public void a(String str) {
    }

    public boolean a(boolean z, com.fyber.inneractive.sdk.util.g gVar) {
        return false;
    }

    public W b() {
        return null;
    }

    public abstract boolean d();

    public boolean e() {
        return false;
    }

    public abstract boolean f();

    public void g() {
    }

    public abstract boolean isVideoAd();

    public com.fyber.inneractive.sdk.response.e c() {
        return this.b;
    }

    public x(com.fyber.inneractive.sdk.config.T t, com.fyber.inneractive.sdk.config.global.r rVar) {
        this.d = t;
        this.c = rVar;
    }
}
