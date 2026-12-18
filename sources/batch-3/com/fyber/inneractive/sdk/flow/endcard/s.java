package com.fyber.inneractive.sdk.flow.endcard;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.P;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s implements com.fyber.inneractive.sdk.web.g {
    public final /* synthetic */ t a;

    public final void a(com.fyber.inneractive.sdk.web.i iVar) {
        IAlog.a("%s End-Card loaded", new Object[]{this.a.a});
        t tVar = this.a;
        tVar.getClass();
        boolean z = iVar != null;
        tVar.f = z;
        com.fyber.inneractive.sdk.web.m mVar = z ? iVar.b : null;
        String str = IAConfigManager.O.H.e;
        if (!tVar.f() || mVar == null || TextUtils.isEmpty(str)) {
            tVar.b.l();
        } else {
            P.a(mVar, str, tVar);
        }
    }

    public s(t tVar) {
        this.a = tVar;
    }

    public final void a(InneractiveInfrastructureError inneractiveInfrastructureError) {
        IAlog.f("%s End-Card failed to load!", new Object[]{this.a.a});
        t tVar = this.a;
        tVar.f = false;
        tVar.b.a(inneractiveInfrastructureError);
    }
}
