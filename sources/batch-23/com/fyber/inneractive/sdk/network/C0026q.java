package com.fyber.inneractive.sdk.network;

import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.util.IAlog;
import java.io.FileNotFoundException;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.network.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class C0026q implements E {
    public final /* synthetic */ C0027s a;

    public C0026q(C0027s c0027s) {
        this.a = c0027s;
    }

    public final void a(Object obj, Exception exc, boolean z) {
        InneractiveErrorCode inneractiveErrorCode;
        com.fyber.inneractive.sdk.flow.o oVar;
        com.fyber.inneractive.sdk.response.e eVar = (com.fyber.inneractive.sdk.response.e) obj;
        if (exc == null) {
            C0027s c0027s = this.a;
            c0027s.a(c0027s.e, eVar);
            return;
        }
        this.a.getClass();
        if (exc instanceof k0) {
            inneractiveErrorCode = ((k0) exc).a == 204 ? InneractiveErrorCode.NO_FILL : InneractiveErrorCode.SERVER_INTERNAL_ERROR;
        } else {
            inneractiveErrorCode = (!(exc instanceof FileNotFoundException) && (exc instanceof N)) ? InneractiveErrorCode.SERVER_INVALID_RESPONSE : InneractiveErrorCode.CONNECTION_ERROR;
        }
        C0027s c0027s2 = this.a;
        InneractiveInfrastructureError inneractiveInfrastructureError = new InneractiveInfrastructureError(inneractiveErrorCode, com.fyber.inneractive.sdk.flow.i.NETWORK_ERROR, exc);
        InneractiveAdRequest inneractiveAdRequest = c0027s2.e;
        if (c0027s2.a == null) {
            return;
        }
        if (c0027s2.b) {
            IAlog.e("IARemoteAdFetcher: ignoring response. Previous request was cancelled", new Object[0]);
        } else {
            if (c0027s2.b || (oVar = c0027s2.a) == null) {
                return;
            }
            oVar.a(inneractiveAdRequest, eVar, inneractiveInfrastructureError);
        }
    }
}
