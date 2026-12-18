package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class D implements InterfaceC0038n {
    public final /* synthetic */ F a;

    public D(F f) {
        this.a = f;
    }

    public final void a(InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.response.e eVar, InneractiveInfrastructureError inneractiveInfrastructureError) {
        com.fyber.inneractive.sdk.config.global.r rVar;
        if (this.a.b != null) {
            if (inneractiveInfrastructureError.getErrorCode().shouldSendTimeMetric()) {
                this.a.a(inneractiveAdRequest, eVar);
            }
            F f = this.a;
            if (!f.j) {
                E e = f.i;
                if (e != null) {
                    e.onAdRefreshFailed(f, inneractiveInfrastructureError.getErrorCode());
                    return;
                }
                return;
            }
            C0037m c0037m = f.h;
            C0040p c0040p = f.l;
            JSONArray jSONArrayB = null;
            com.fyber.inneractive.sdk.config.global.r rVar2 = c0040p != null ? c0040p.c : null;
            if (c0037m != null && (rVar = c0037m.c) != null) {
                jSONArrayB = rVar.b();
            } else if (rVar2 != null) {
                jSONArrayB = rVar2.b();
            }
            AbstractC0025a.a(inneractiveAdRequest, inneractiveInfrastructureError, f.e, eVar, jSONArrayB);
            F f2 = this.a;
            InneractiveAdSpot.RequestListener requestListener = f2.b;
            if (requestListener != null) {
                requestListener.onInneractiveFailedAdRequest(f2, inneractiveInfrastructureError.getErrorCode());
            }
        }
    }
}
