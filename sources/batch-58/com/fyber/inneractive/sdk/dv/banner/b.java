package com.fyber.inneractive.sdk.dv.banner;

import com.fyber.inneractive.sdk.config.L;
import com.fyber.inneractive.sdk.config.S;
import com.fyber.inneractive.sdk.config.T;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.dv.i;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.util.o;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b extends com.fyber.inneractive.sdk.dv.a {
    public boolean j;
    public boolean k;
    public final a l;

    public final boolean d() {
        return false;
    }

    public final void a(AdRequest adRequest, com.fyber.inneractive.sdk.dv.c cVar) {
        L l;
        ((com.fyber.inneractive.sdk.dv.a) this).g = cVar;
        AdView adView = new AdView(o.a);
        ((com.fyber.inneractive.sdk.dv.a) this).i = adView;
        AdSize adSize = AdSize.BANNER;
        T t = ((x) this).d;
        if (t != null && (l = ((S) t).c) != null && l.b == UnitDisplayType.MRECT) {
            adSize = AdSize.MEDIUM_RECTANGLE;
        }
        adView.setAdSize(adSize);
        ((AdView) ((com.fyber.inneractive.sdk.dv.a) this).i).setAdUnitId("FyberBanner");
        ((AdView) ((com.fyber.inneractive.sdk.dv.a) this).i).setAdListener(this.l);
        ((AdView) ((com.fyber.inneractive.sdk.dv.a) this).i).loadAd(adRequest);
    }

    public final boolean f() {
        return this.k;
    }

    public b(T t, r rVar, i iVar) {
        super(t, rVar, iVar);
        this.j = false;
        this.k = false;
        this.l = new a(this);
    }
}
