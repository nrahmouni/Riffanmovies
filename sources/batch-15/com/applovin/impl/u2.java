package com.applovin.impl;

import android.os.SystemClock;
import android.view.ViewGroup;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class u2 extends y2 implements o1 {
    private final AtomicBoolean t;
    private final AtomicBoolean u;

    public u2(Map map, JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.k kVar) {
        super(map, jSONObject, jSONObject2, null, kVar);
        this.t = new AtomicBoolean();
        this.u = new AtomicBoolean();
    }

    public q2 a(com.applovin.impl.mediation.h hVar) {
        return new u2(this, hVar);
    }

    private long k0() {
        long jA = a("ad_expiration_ms", -1L);
        return jA < 0 ? b("ad_expiration_ms", ((Long) ((a3) this).a.a(g3.p7)).longValue()) : jA;
    }

    public void a(MaxNativeAdView maxNativeAdView) {
        ((q2) this).m.a(maxNativeAdView);
    }

    public MaxNativeAdView l0() {
        return ((q2) this).m.f();
    }

    public ViewGroup m0() {
        return ((q2) this).m.h();
    }

    public AtomicBoolean n0() {
        return this.t;
    }

    public AtomicBoolean p0() {
        return this.u;
    }

    public boolean q0() {
        return a("inacc", (Boolean) ((a3) this).a.a(g3.J7)).booleanValue();
    }

    public boolean r0() {
        return ((q2) this).m == null;
    }

    public void a(ViewGroup viewGroup) {
        ((q2) this).m.a(viewGroup);
    }

    public long getTimeToLiveMillis() {
        return k0() - (SystemClock.elapsedRealtime() - H());
    }

    public String o0() {
        return BundleUtils.getString("template", "", l());
    }

    public void setExpired() {
        MaxNativeAd nativeAd = getNativeAd();
        if (nativeAd != null) {
            nativeAd.setExpired();
        }
    }

    private u2(u2 u2Var, com.applovin.impl.mediation.h hVar) {
        super(u2Var.i(), u2Var.a(), u2Var.g(), hVar, ((a3) u2Var).a);
        this.t = new AtomicBoolean();
        this.u = new AtomicBoolean();
    }
}
