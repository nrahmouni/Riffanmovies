package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Iterator;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.flow.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class AbstractC0039o implements com.fyber.inneractive.sdk.interfaces.a, com.fyber.inneractive.sdk.interfaces.b {
    public com.fyber.inneractive.sdk.interfaces.c a;
    public InterfaceC0038n b;
    public com.fyber.inneractive.sdk.config.global.r c;
    public com.fyber.inneractive.sdk.network.m d;
    public final String e;
    public boolean f = false;

    public void a(InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.response.e eVar) {
    }

    public final void a(InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.response.e eVar, InneractiveInfrastructureError inneractiveInfrastructureError) {
        if (IAlog.a <= 3) {
            Thread.dumpStack();
        }
        IAlog.e("%sgot onAdRequestFailed! with: %s", new Object[]{d(), inneractiveInfrastructureError.getErrorCode()});
        if (this.b != null) {
            if (eVar != null && eVar.i != null) {
                inneractiveInfrastructureError.setCause(new Exception(eVar.i + ": " + eVar.j));
            }
            ((D) this.b).a(inneractiveAdRequest, eVar, inneractiveInfrastructureError);
        }
    }

    public void b(InneractiveAdRequest inneractiveAdRequest) {
    }

    public final com.fyber.inneractive.sdk.response.e c() {
        x xVar;
        com.fyber.inneractive.sdk.interfaces.c cVar = this.a;
        if (cVar == null || (xVar = ((AbstractC0035k) cVar).c) == null) {
            return null;
        }
        return xVar.c();
    }

    public AbstractC0039o(String str) {
        this.e = str;
    }

    public String d() {
        return IAlog.a(this);
    }

    public void a(InneractiveAdRequest inneractiveAdRequest) {
        com.fyber.inneractive.sdk.response.e eVar;
        Q q;
        IAlog.e("%sgot onAdLoaded!", new Object[]{d()});
        com.fyber.inneractive.sdk.interfaces.c cVar = this.a;
        if (cVar != null) {
            InterfaceC0038n interfaceC0038n = this.b;
            if (interfaceC0038n != null) {
                x xVar = ((AbstractC0035k) cVar).c;
                D d = (D) interfaceC0038n;
                F f = d.a;
                if (!f.j && (q = f.f) != null && q.supportsRefresh()) {
                    if (d.a.f.canRefreshAd()) {
                        F f2 = d.a;
                        f2.e = xVar;
                        xVar.a = inneractiveAdRequest;
                        E e = f2.i;
                        if (e != null) {
                            e.onAdRefreshed(f2);
                        } else {
                            Q q2 = f2.f;
                            if (q2 instanceof InneractiveAdViewUnitController) {
                                ((InneractiveAdViewUnitController) q2).onAdRefreshed(f2);
                            }
                        }
                    } else {
                        F f3 = d.a;
                        f3.getClass();
                        IAlog.a("%sad loaded successfully, but the selected unit controller has rejected the refresh!", new Object[]{IAlog.a(f3)});
                        F f4 = d.a;
                        f4.i.onAdRefreshFailed(f4, InneractiveErrorCode.CANCELLED);
                    }
                } else {
                    F f5 = d.a;
                    f5.e = xVar;
                    xVar.a = inneractiveAdRequest;
                    Iterator it = f5.g.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Q q3 = (Q) it.next();
                            if (q3.supports(f5)) {
                                f5.f = q3;
                                F f6 = d.a;
                                InneractiveAdSpot.RequestListener requestListener = f6.b;
                                if (requestListener != null) {
                                    requestListener.onInneractiveSuccessfulAdRequest(f6);
                                }
                                d.a.j = false;
                            }
                        } else {
                            F f7 = d.a;
                            f7.getClass();
                            IAlog.a("%sCannot find appropriate unit controller for unit: %s", new Object[]{IAlog.a(f7), d.a.e.d});
                            C0037m c0037m = d.a.h;
                            com.fyber.inneractive.sdk.response.e eVarC = c0037m != null ? c0037m.c() : null;
                            d.a(inneractiveAdRequest, eVarC, new InneractiveInfrastructureError(InneractiveErrorCode.INVALID_INPUT, EnumC0033i.COULD_NOT_SELECT_UNIT_CONTROLLER, new Exception("Cannot find appropriate unit controller for unit: " + d.a.e.d)));
                            F f8 = d.a;
                            f8.e = null;
                            f8.j = false;
                        }
                    }
                }
                String str = d.a.a;
                com.fyber.inneractive.sdk.metrics.d dVar = com.fyber.inneractive.sdk.metrics.d.d;
                dVar.a(str).e();
                dVar.a(str).b();
                F f9 = d.a;
                x xVar2 = f9.e;
                if (xVar2 != null && (eVar = xVar2.b) != null && eVar.p != null) {
                    x xVar3 = f9.e;
                    com.fyber.inneractive.sdk.response.e eVar2 = xVar3.b;
                    new com.fyber.inneractive.sdk.metrics.c(eVar2, f9.c, f9.a, eVar2.p, xVar3.c.b()).a();
                }
            }
            this.a = null;
        }
        b(inneractiveAdRequest);
    }

    public final void a(InneractiveInfrastructureError inneractiveInfrastructureError) {
        x xVar;
        IAlog.e("%sgot onFailedLoading! with: %s", new Object[]{d(), inneractiveInfrastructureError});
        com.fyber.inneractive.sdk.interfaces.c cVar = this.a;
        InneractiveAdRequest inneractiveAdRequest = (cVar == null || (xVar = ((AbstractC0035k) cVar).c) == null) ? null : xVar.a;
        com.fyber.inneractive.sdk.response.e eVarC = c();
        IAlog.e("%sgot handleFailedLoading! with: %s", new Object[]{d(), inneractiveInfrastructureError});
        InterfaceC0038n interfaceC0038n = this.b;
        if (interfaceC0038n != null) {
            ((D) interfaceC0038n).a(inneractiveAdRequest, eVarC, inneractiveInfrastructureError);
        }
        a(inneractiveAdRequest, eVarC);
    }

    public void a(boolean z) {
        this.f = true;
        com.fyber.inneractive.sdk.interfaces.c cVar = this.a;
        if (cVar == null || !z) {
            return;
        }
        cVar.cancel();
        x xVar = ((AbstractC0035k) this.a).c;
        if (xVar != null) {
            xVar.a();
        }
        this.a = null;
    }
}
