package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.flow.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class C0041q implements com.fyber.inneractive.sdk.web.g {
    public final /* synthetic */ C0042s a;

    public final void a(com.fyber.inneractive.sdk.web.i iVar) {
        C0042s c0042s = this.a;
        c0042s.getClass();
        IAlog.a("%sweb view returned onReady!", new Object[]{IAlog.a(c0042s)});
        com.fyber.inneractive.sdk.response.e eVar = this.a.b;
        UnitDisplayType unitDisplayType = eVar != null ? ((com.fyber.inneractive.sdk.response.e) ((com.fyber.inneractive.sdk.response.f) eVar)).p : null;
        if (unitDisplayType != null && unitDisplayType.isFullscreenUnit()) {
            C0042s c0042s2 = this.a;
            c0042s2.getClass();
            try {
                com.fyber.inneractive.sdk.network.u uVar = com.fyber.inneractive.sdk.network.u.EVENT_READY_ON_CLIENT;
                InneractiveAdRequest inneractiveAdRequest = c0042s2.a;
                x xVar = c0042s2.c;
                new com.fyber.inneractive.sdk.network.w(uVar, inneractiveAdRequest, xVar != null ? ((O) xVar).b : null).a(null);
            } catch (Exception unused) {
            }
        }
        this.a.f();
    }

    public C0041q(C0042s c0042s) {
        this.a = c0042s;
    }

    public final void a(InneractiveInfrastructureError inneractiveInfrastructureError) {
        this.a.b(inneractiveInfrastructureError);
        C0042s c0042s = this.a;
        c0042s.getClass();
        IAlog.a("%sweb view returned onFailedLoading!", new Object[]{IAlog.a(c0042s)});
        this.a.a(inneractiveInfrastructureError);
        if (inneractiveInfrastructureError.getErrorCode() == InneractiveErrorCode.NON_SECURE_CONTENT_DETECTED) {
            com.fyber.inneractive.sdk.network.t tVar = com.fyber.inneractive.sdk.network.t.MRAID_ERROR_UNSECURE_CONTENT;
            C0042s c0042s2 = this.a;
            new com.fyber.inneractive.sdk.network.w(tVar, c0042s2.a, c0042s2.b).a(null);
        }
    }
}
