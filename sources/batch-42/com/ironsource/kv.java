package com.ironsource;

import androidx.annotation.NonNull;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class kv {
    private final c2 a;

    public kv(c2 c2Var) {
        this.a = c2Var;
    }

    private String a(long j, long j2, long j3) {
        return "interval: " + j + ", remainingTime: " + j2 + ", timePassed: " + j3;
    }

    public void a() {
        this.a.a(z1.R0, null);
    }

    public void a(int i, String str) {
        HashMap map = new HashMap();
        map.put("errorCode", Integer.valueOf(i));
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.E0, map);
    }

    public void a(int i, String str, String str2) {
        HashMap map = new HashMap();
        map.put("errorCode", Integer.valueOf(i));
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        map.put("ext1", str2);
        this.a.a(z1.h0, map);
    }

    public void a(long j) {
        HashMap map = new HashMap();
        map.put("duration", Long.valueOf(j));
        this.a.a(z1.N0, map);
    }

    public void a(LevelPlayAdError levelPlayAdError) {
        HashMap map = new HashMap();
        map.put("errorCode", Integer.valueOf(levelPlayAdError.getErrorCode()));
        map.put(com.ironsource.sdk.controller.f.b.f, levelPlayAdError.getErrorMessage());
        this.a.a(z1.B0, map);
    }

    public void a(@NonNull LevelPlayAdInfo levelPlayAdInfo, @NonNull LevelPlayAdInfo levelPlayAdInfo2) {
        HashMap map = new HashMap();
        map.put("ext1", String.format(Locale.ENGLISH, "oldAdNetwork=%s;oldInstanceId=%s;oldRevenue=%.3f;oldPrecision=%s;newAdNetwork=%s;newInstanceId=%s;newRevenue=%.3f;newPrecision=%s;delta=%.3f", levelPlayAdInfo.getAdNetwork(), levelPlayAdInfo.getInstanceId(), Double.valueOf(levelPlayAdInfo.getRevenue()), levelPlayAdInfo.getPrecision(), levelPlayAdInfo2.getAdNetwork(), levelPlayAdInfo2.getInstanceId(), Double.valueOf(levelPlayAdInfo2.getRevenue()), levelPlayAdInfo2.getPrecision(), Double.valueOf(levelPlayAdInfo2.getRevenue() - levelPlayAdInfo.getRevenue())));
        this.a.a(z1.Q0, map);
    }

    public void a(Long l) {
        HashMap map = new HashMap();
        map.put("duration", l);
        this.a.a(z1.w0, map);
    }

    public void a(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.G0, map);
    }

    public void a(String str, long j) {
        String str2;
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder();
        if (str.isEmpty()) {
            str2 = VersionInfo.MAVEN_GROUP;
        } else {
            str2 = "provider=" + str + ";";
        }
        sb.append(str2);
        sb.append("expirationDuration=");
        sb.append(j);
        map.put("ext1", sb.toString());
        this.a.a(z1.G0, map);
    }

    public void a(String str, long j, long j2, long j3) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        map.put("ext1", a(j, j2, j3));
        this.a.a(z1.I0, map);
    }

    public void a(boolean z, long j) {
        HashMap map = new HashMap();
        map.put("ext1", "isAnimated:" + (z ? 1 : 0));
        map.put("duration", Long.valueOf(j));
        this.a.a(z1.M0, map);
    }

    public void b() {
        this.a.a(z1.v0, null);
    }

    public void b(int i, String str) {
        HashMap map = new HashMap();
        map.put("errorCode", Integer.valueOf(i));
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.y0, map);
    }

    public void b(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.O0, map);
    }

    public void b(String str, long j, long j2, long j3) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        map.put("ext1", a(j, j2, j3));
        this.a.a(z1.J0, map);
    }

    public void c() {
        this.a.a(z1.x0, null);
    }

    public void c(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.H0, map);
    }

    public void d() {
        this.a.a(z1.z0, null);
    }

    public void d(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.K0, map);
    }

    public void e() {
        this.a.a(z1.A0, null);
    }

    public void e(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.L0, map);
    }

    public void f(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.P0, map);
    }

    public void g(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.C0, map);
    }

    public void h(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.i0, map);
    }

    public void i(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.m0, map);
    }

    public void j(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.l0, map);
    }

    public void k(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.s0, map);
    }

    public void l(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.k0, map);
    }

    public void m(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.j0, map);
    }

    public void n(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.p0, map);
    }

    public void o(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.n0, map);
    }

    public void p(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.u0, map);
    }

    public void q(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.q0, map);
    }

    public void r(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.o0, map);
    }

    public void s(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.r0, map);
    }

    public void t(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.t0, map);
    }

    public void u(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.sdk.controller.f.b.f, str);
        this.a.a(z1.F0, map);
    }
}
