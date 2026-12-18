package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.web.W;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class S extends w {
    public com.fyber.inneractive.sdk.player.t i;
    public boolean j;

    @Override // com.fyber.inneractive.sdk.flow.x
    public boolean isVideoAd() {
        return true;
    }

    @Override // com.fyber.inneractive.sdk.flow.x
    public final void a() {
        com.fyber.inneractive.sdk.player.n nVar;
        if (this.g != null && d()) {
            W w = this.g;
            w.y = true;
            w.D = false;
            w.b.h.remove(w);
            w.i = null;
            IAlog.a("destroy internalStoreWebpageController", new Object[0]);
            this.g = null;
        }
        com.fyber.inneractive.sdk.player.t tVar = this.i;
        if (tVar != null) {
            com.fyber.inneractive.sdk.player.b bVar = tVar.a;
            if (bVar != null && (nVar = bVar.b) != null) {
                ((com.fyber.inneractive.sdk.player.f) nVar).i = true;
                IAlog.a("IAMediaPlayerFlowManager: destroy", new Object[0]);
                com.fyber.inneractive.sdk.measurement.g gVar = ((com.fyber.inneractive.sdk.player.f) nVar).e;
                if (gVar != null) {
                    if (gVar.a != null) {
                        IAlog.a("%s destroy", new Object[]{"OMVideo"});
                        try {
                            gVar.a.finish();
                        } catch (Throwable th) {
                            gVar.a(th);
                        }
                    }
                    gVar.b = null;
                    gVar.a = null;
                    gVar.c = null;
                }
                com.fyber.inneractive.sdk.flow.endcard.b bVarA = nVar.t.b.a();
                if (bVarA != null) {
                    bVarA.destroy();
                }
                com.fyber.inneractive.sdk.player.controller.q qVar = ((com.fyber.inneractive.sdk.player.f) nVar).a;
                if (qVar != null) {
                    qVar.a();
                    ((com.fyber.inneractive.sdk.player.f) nVar).a = null;
                }
                ((com.fyber.inneractive.sdk.player.f) nVar).l = null;
                com.fyber.inneractive.sdk.flow.endcard.j jVar = nVar.t;
                if (jVar != null) {
                    com.fyber.inneractive.sdk.flow.endcard.k kVar = jVar.b;
                    Iterator it = kVar.a.iterator();
                    while (it.hasNext()) {
                        ((com.fyber.inneractive.sdk.flow.endcard.b) it.next()).destroy();
                    }
                    kVar.a.clear();
                    kVar.b.clear();
                    kVar.c = -1;
                }
                com.fyber.inneractive.sdk.player.ui.remote.g gVar2 = nVar.u;
                if (gVar2 != null) {
                    gVar2.a.a();
                }
                com.fyber.inneractive.sdk.flow.storepromo.b bVar2 = nVar.v;
                if (bVar2 != null) {
                    bVar2.a.a();
                    bVar2.a();
                    bVar2.e = null;
                    bVar2.h.clear();
                }
            }
            this.i = null;
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.x
    public final boolean d() {
        com.fyber.inneractive.sdk.config.U u = ((com.fyber.inneractive.sdk.config.S) this.d).f;
        if (u == null) {
            return false;
        }
        UnitDisplayType unitDisplayType = u.j;
        return UnitDisplayType.INTERSTITIAL.equals(unitDisplayType) || UnitDisplayType.REWARDED.equals(unitDisplayType) || UnitDisplayType.VERTICAL.equals(unitDisplayType);
    }

    @Override // com.fyber.inneractive.sdk.flow.x
    public final boolean f() {
        return this.i != null;
    }

    public S(com.fyber.inneractive.sdk.config.T t, com.fyber.inneractive.sdk.config.global.r rVar, com.fyber.inneractive.sdk.response.g gVar, InneractiveAdRequest inneractiveAdRequest) {
        super(t, rVar);
        this.j = false;
        this.b = gVar;
        this.a = inneractiveAdRequest;
    }
}
