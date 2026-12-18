package com.fyber.inneractive.sdk;

import android.app.Activity;
import com.fyber.inneractive.sdk.config.T;
import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.dv.i;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.network.u;
import com.fyber.inneractive.sdk.network.w;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class a extends com.fyber.inneractive.sdk.dv.a {
    public com.fyber.inneractive.sdk.dv.interstitial.a j;

    public abstract void a(com.fyber.inneractive.sdk.dv.interstitial.a aVar, Activity activity);

    public final void h() {
        try {
            new w(u.EVENT_READY_ON_CLIENT, ((x) this).a, (i) ((x) this).b).a(null);
        } catch (Exception unused) {
        }
    }

    public a(T t, r rVar, i iVar) {
        super(t, rVar, iVar);
        this.j = null;
    }
}
