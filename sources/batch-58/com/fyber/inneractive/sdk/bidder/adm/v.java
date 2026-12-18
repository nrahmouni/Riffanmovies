package com.fyber.inneractive.sdk.bidder.adm;

import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.flow.B;
import com.fyber.inneractive.sdk.flow.D;
import com.fyber.inneractive.sdk.flow.F;
import com.fyber.inneractive.sdk.network.E;
import com.fyber.inneractive.sdk.network.k0;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class v implements E {
    public final /* synthetic */ B a;
    public final /* synthetic */ com.fyber.inneractive.sdk.response.e b;
    public final /* synthetic */ y c;

    public v(y yVar, B b, com.fyber.inneractive.sdk.response.e eVar) {
        this.c = yVar;
        this.a = b;
        this.b = eVar;
    }

    public final void a(Object obj, Exception exc, boolean z) {
        com.fyber.inneractive.sdk.response.e eVar = (com.fyber.inneractive.sdk.response.e) obj;
        if (exc != null) {
            com.fyber.inneractive.sdk.metrics.i iVarB = com.fyber.inneractive.sdk.metrics.d.d.b(this.c.d);
            iVarB.a.put(new com.fyber.inneractive.sdk.metrics.h(exc.getMessage()), Long.valueOf(System.currentTimeMillis() - iVarB.c));
            B b = this.a;
            if (b != null) {
                this.c.getClass();
                b.a(exc, ((exc instanceof k0) && ((k0) exc).a == 404) ? InneractiveErrorCode.NO_FILL : InneractiveErrorCode.CONNECTION_ERROR, new com.fyber.inneractive.sdk.response.e[]{this.b});
                return;
            }
            return;
        }
        com.fyber.inneractive.sdk.metrics.d dVar = com.fyber.inneractive.sdk.metrics.d.d;
        com.fyber.inneractive.sdk.metrics.i iVarB2 = dVar.b(this.c.d);
        iVarB2.a.put(new com.fyber.inneractive.sdk.metrics.h("success"), Long.valueOf(System.currentTimeMillis() - iVarB2.c));
        B b2 = this.a;
        if (b2 != null) {
            F f = b2.d;
            f.getClass();
            IAlog.a("%s : InneractiveAdSpotImpl data available", new Object[]{IAlog.a(f)});
            F f2 = b2.d;
            com.fyber.inneractive.sdk.config.global.r rVar = b2.b;
            D d = f2.d;
            com.fyber.inneractive.sdk.flow.p pVar = f2.l;
            if (pVar != null) {
                ((com.fyber.inneractive.sdk.flow.o) pVar).b = d;
                dVar.b(f2.a).d = System.currentTimeMillis();
                pVar.g = eVar;
                if (!IAConfigManager.e()) {
                    IAConfigManager.addListener(pVar);
                    IAConfigManager.a();
                } else {
                    ((com.fyber.inneractive.sdk.flow.o) pVar).c = rVar;
                    com.fyber.inneractive.sdk.network.p pVar2 = new com.fyber.inneractive.sdk.network.p(rVar, eVar, f2.a, pVar);
                    ((com.fyber.inneractive.sdk.flow.o) pVar).d = pVar2;
                    pVar2.c();
                }
            }
        }
    }
}
