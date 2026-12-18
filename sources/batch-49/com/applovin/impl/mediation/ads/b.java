package com.applovin.impl.mediation.ads;

import android.view.ViewGroup;
import com.applovin.impl.s7;
import com.applovin.impl.t7;
import com.applovin.impl.u2;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class b implements t7.a {
    private final com.applovin.impl.sdk.k a;
    private final u2 b;
    private final t7 c;
    private final s7 d;
    private final a.InterfaceC0009a e;

    public void a() {
        this.c.b();
    }

    private void a(long j) {
        if (this.b.p0().compareAndSet(false, true)) {
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("MaxNativeAdView", "Scheduling viewability impression for ad...");
            }
            this.a.X().processViewabilityAdImpressionPostback(this.b, j, this.e);
        }
    }

    public u2 b() {
        return this.b;
    }

    public void c() {
        this.a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.a.O().a("MaxNativeAdView", "Handling view attached to window");
        }
        if (this.b.n0().compareAndSet(false, true)) {
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("MaxNativeAdView", "Scheduling impression for ad manually...");
            }
            if (this.b.getNativeAd().isExpired()) {
                com.applovin.impl.sdk.o.h("MaxNativeAdView", "Attempting to display an expired native ad. Check if an ad is expired before displaying using `MaxAd.getNativeAd().isExpired()`");
            } else {
                this.a.f().a(this.b);
            }
            this.a.X().processRawAdImpression(this.b, this.e);
        }
    }

    public void onLogVisibilityImpression() {
        a(this.d.a(this.b));
    }

    public b(u2 u2Var, ViewGroup viewGroup, a.InterfaceC0009a interfaceC0009a, com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        this.b = u2Var;
        this.e = interfaceC0009a;
        this.d = new s7(viewGroup, kVar);
        t7 t7Var = new t7(viewGroup, kVar, this);
        this.c = t7Var;
        t7Var.a(u2Var);
        kVar.O();
        if (com.applovin.impl.sdk.o.a()) {
            kVar.O().a("MaxNativeAdView", "Created new MaxNativeAdView (" + this + ")");
        }
    }
}
