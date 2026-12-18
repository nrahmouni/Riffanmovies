package com.applovin.impl;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class t2 extends q2 implements o1 {
    private final Bundle t;
    private final AtomicReference u;
    private final AtomicBoolean v;
    private final AtomicBoolean w;
    private boolean x;

    public t2(Map map, JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.k kVar) {
        super(map, jSONObject, jSONObject2, null, kVar);
        this.t = new Bundle();
        this.w = new AtomicBoolean();
        this.u = new AtomicReference();
        this.v = new AtomicBoolean();
    }

    public q2 a(com.applovin.impl.mediation.h hVar) {
        return new t2(this, hVar);
    }

    public void setExpired() {
        this.x = true;
    }

    private long d0() {
        long jA = a("ad_expiration_ms", -1L);
        return jA < 0 ? b("ad_expiration_ms", ((Long) ((a3) this).a.a(g3.o7)).longValue()) : jA;
    }

    public void a(Bundle bundle) {
        Bundle bundle2;
        super.a(bundle);
        if (bundle == null || (bundle2 = bundle.getBundle("applovin_ad_view_info")) == null) {
            return;
        }
        this.t.putBundle("applovin_ad_view_info", bundle2);
    }

    public void c0() {
        this.v.set(true);
    }

    public long e0() {
        return a("ahdm", ((Long) ((a3) this).a.a(g3.i7)).longValue());
    }

    public long f0() {
        long jA = a("ad_hidden_on_ad_dismiss_callback_delay_ms", -1L);
        return jA >= 0 ? jA : b("ad_hidden_on_ad_dismiss_callback_delay_ms", ((Long) ((a3) this).a.a(g3.w7)).longValue());
    }

    public long g0() {
        long jA = a("ad_hidden_timeout_ms", -1L);
        return jA >= 0 ? jA : b("ad_hidden_timeout_ms", ((Long) ((a3) this).a.a(g3.t7)).longValue());
    }

    public b4 h0() {
        return (b4) this.u.getAndSet(null);
    }

    public Bundle j0() {
        return this.t;
    }

    public long k0() {
        long jA = a("fullscreen_display_delay_ms", -1L);
        return jA >= 0 ? jA : ((Long) ((a3) this).a.a(g3.g7)).longValue();
    }

    public String l0() {
        return b("mcode", "");
    }

    public AtomicBoolean m0() {
        return this.w;
    }

    public boolean n0() {
        return this.v.get();
    }

    public boolean o0() {
        if (a("schedule_ad_hidden_on_ad_dismiss", Boolean.FALSE).booleanValue()) {
            return true;
        }
        return b("schedule_ad_hidden_on_ad_dismiss", (Boolean) ((a3) this).a.a(g3.u7)).booleanValue();
    }

    public boolean p0() {
        if (a("schedule_ad_hidden_on_single_task_app_relaunch", Boolean.FALSE).booleanValue()) {
            return true;
        }
        return b("schedule_ad_hidden_on_single_task_app_relaunch", (Boolean) ((a3) this).a.a(g3.v7)).booleanValue();
    }

    public boolean q0() {
        return a("susaode", (Boolean) ((a3) this).a.a(g3.h7)).booleanValue();
    }

    public long getTimeToLiveMillis() {
        return d0() - (SystemClock.elapsedRealtime() - H());
    }

    public long i0() {
        if (H() > 0) {
            return SystemClock.elapsedRealtime() - H();
        }
        return -1L;
    }

    public void a(b4 b4Var) {
        this.u.set(b4Var);
    }

    private t2(t2 t2Var, com.applovin.impl.mediation.h hVar) {
        super(t2Var.i(), t2Var.a(), t2Var.g(), hVar, ((a3) t2Var).a);
        this.t = new Bundle();
        this.w = new AtomicBoolean();
        this.u = t2Var.u;
        this.v = t2Var.v;
    }
}
