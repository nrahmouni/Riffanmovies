package com.fyber.inneractive.sdk.dv;

import com.fyber.inneractive.sdk.config.T;
import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.flow.x;
import com.google.android.gms.ads.AdRequest;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class a extends x {
    public c g;
    public com.fyber.inneractive.sdk.dv.banner.c h;
    public Object i;

    public final void a() {
        this.g = null;
        this.i = null;
    }

    public abstract void a(AdRequest adRequest, c cVar);

    public boolean isVideoAd() {
        return false;
    }

    public final com.fyber.inneractive.sdk.response.e c() {
        return (i) ((x) this).b;
    }

    public a(T t, r rVar, i iVar) {
        super(t, rVar);
        ((x) this).b = iVar;
    }
}
