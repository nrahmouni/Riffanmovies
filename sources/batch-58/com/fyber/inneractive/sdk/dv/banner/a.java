package com.fyber.inneractive.sdk.dv.banner;

import com.fyber.inneractive.sdk.config.L;
import com.fyber.inneractive.sdk.config.S;
import com.fyber.inneractive.sdk.config.T;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.dv.handler.e;
import com.fyber.inneractive.sdk.dv.i;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.A;
import com.fyber.inneractive.sdk.flow.x;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a extends AdListener {
    public final /* synthetic */ b a;

    public a(b bVar) {
        this.a = bVar;
    }

    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        InneractiveAdRequest inneractiveAdRequest = ((x) this.a).a;
        String spotId = inneractiveAdRequest != null ? inneractiveAdRequest.getSpotId() : null;
        com.fyber.inneractive.sdk.dv.enums.a aVar = com.fyber.inneractive.sdk.dv.enums.a.Load;
        b bVar = this.a;
        e.a(spotId, aVar, ((x) bVar).a, (i) ((x) bVar).b, loadAdError.getMessage());
    }

    public final void onAdImpression() {
        b bVar = this.a;
        c cVar = ((com.fyber.inneractive.sdk.dv.a) bVar).h;
        if (cVar != null) {
            cVar.u();
        } else {
            bVar.j = true;
        }
    }

    public final void onAdLoaded() {
        b bVar = this.a;
        com.fyber.inneractive.sdk.dv.c cVar = ((com.fyber.inneractive.sdk.dv.a) bVar).g;
        if (cVar != null) {
            bVar.k = true;
            cVar.f();
        }
    }

    public final void onAdOpened() {
        i iVar;
        L l;
        c cVar = ((com.fyber.inneractive.sdk.dv.a) this.a).h;
        if (cVar != null) {
            cVar.a(cVar.w(), Float.NaN, Float.NaN);
            x xVar = ((A) cVar).b;
            if (xVar == null || (iVar = (i) ((x) ((b) xVar)).b) == null) {
                return;
            }
            A.a(iVar);
            T t = ((x) ((b) ((A) cVar).b)).d;
            if (t == null || (l = ((S) t).c) == null) {
                return;
            }
            A.a(com.fyber.inneractive.sdk.cache.session.enums.a.CLICK, l.b == UnitDisplayType.MRECT ? com.fyber.inneractive.sdk.cache.session.enums.c.RECTANGLE_DISPLAY : com.fyber.inneractive.sdk.cache.session.enums.c.BANNER_DISPLAY);
        }
    }
}
