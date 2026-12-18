package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DefaultBandwidthMeter;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c2 {
    private final int a;
    private final IronSource.AD_UNIT b;
    private final b c;
    private b2 d;
    private final r7 e;
    public oi f;
    public dm g;
    public fv h;
    public p4 i;
    public m0 j;
    public kv k;
    public zo l;
    private Map<z1, a> m;
    private Map<z1, a> n;
    private Map<z1, a> o;
    private Map<z1, a> p;

    public static class a {
        private final int a;
        private final int b;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public int a(b bVar) {
            return b.MEDIATION.equals(bVar) ? this.a : this.b;
        }
    }

    public enum b {
        MEDIATION,
        PROVIDER
    }

    public c2(IronSource.AD_UNIT ad_unit, b bVar, b2 b2Var) {
        this(ad_unit, bVar, b2Var, a(ad_unit));
    }

    public c2(IronSource.AD_UNIT ad_unit, b bVar, b2 b2Var, r7 r7Var) {
        this.a = -1;
        this.b = ad_unit;
        this.c = bVar;
        this.d = b2Var;
        this.e = r7Var == null ? a(ad_unit) : r7Var;
        b();
        this.f = new oi(this);
        this.g = new dm(this);
        this.h = new fv(this);
        this.i = new p4(this);
        this.j = new m0(this);
        this.k = new kv(this);
        this.l = new zo(this);
    }

    private int a(z1 z1Var) {
        try {
            if (IronSource.AD_UNIT.INTERSTITIAL.equals(this.b) && this.m.containsKey(z1Var)) {
                return this.m.get(z1Var).a(this.c);
            }
            if (IronSource.AD_UNIT.REWARDED_VIDEO.equals(this.b) && this.n.containsKey(z1Var)) {
                return this.n.get(z1Var).a(this.c);
            }
            if (IronSource.AD_UNIT.BANNER.equals(this.b) && this.o.containsKey(z1Var)) {
                return this.o.get(z1Var).a(this.c);
            }
            if (IronSource.AD_UNIT.NATIVE_AD.equals(this.b) && this.p.containsKey(z1Var)) {
                return this.p.get(z1Var).a(this.c);
            }
            return -1;
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
            return -1;
        }
    }

    private static r7 a(IronSource.AD_UNIT ad_unit) {
        return ad_unit.equals(IronSource.AD_UNIT.REWARDED_VIDEO) ? er.i() : sj.i();
    }

    private void d() {
        HashMap map = new HashMap();
        this.p = map;
        map.put(z1.a, new a(84312, -1));
        this.p.put(z1.d, new a(84313, -1));
        this.p.put(z1.S, new a(4400, -1));
        this.p.put(z1.M, new a(4500, -1));
        this.p.put(z1.P, new a(4502, -1));
        this.p.put(z1.N, new a(4501, -1));
        this.p.put(z1.O, new a(4501, -1));
        this.p.put(z1.Q, new a(4510, -1));
        this.p.put(z1.R, new a(4511, -1));
        this.p.put(z1.b, new a(-1, -1));
        this.p.put(z1.c, new a(-1, -1));
        this.p.put(z1.v, new a(4119, 4009));
        this.p.put(z1.w, new a(4112, 4008));
        this.p.put(z1.e, new a(4001, 4002));
        this.p.put(z1.g, new a(4110, 4005));
        this.p.put(z1.j, new a(4111, 4300));
        this.p.put(z1.l, new a(-1, 4306));
        this.p.put(z1.V, new a(4506, -1));
        this.p.put(z1.F, new a(4520, 4020));
        this.p.put(z1.G, new a(4521, -1));
        this.p.put(z1.H, new a(4522, -1));
        this.p.put(z1.I, new a(4020, -1));
        this.p.put(z1.J, new a(4021, 4021));
        this.p.put(z1.K, new a(4022, 4022));
        this.p.put(z1.L, new a(4023, 4023));
        this.p.put(z1.X, new a(4100, 4305));
        this.p.put(z1.i0, new a(84040, 84040));
        this.p.put(z1.j0, new a(84050, 84050));
        this.p.put(z1.k0, new a(84051, 84051));
        this.p.put(z1.l0, new a(84060, 84060));
        this.p.put(z1.m0, new a(84061, 84061));
        this.p.put(z1.n0, new a(84070, 84070));
        this.p.put(z1.p0, new a(84071, 84071));
        this.p.put(z1.t0, new a(84073, 84073));
        this.p.put(z1.u0, new a(84076, 84076));
        this.p.put(z1.C0, new a(84072, 84072));
        this.p.put(z1.D0, new a(88001, 88001));
        this.p.put(z1.E0, new a(88002, 88002));
        this.p.put(z1.h0, new a(84317, -1));
    }

    public void a() {
        HashMap map = new HashMap();
        this.o = map;
        map.put(z1.a, new a(83312, -1));
        this.o.put(z1.d, new a(83313, -1));
        this.o.put(z1.S, new a(3400, -1));
        this.o.put(z1.M, new a(3500, -1));
        this.o.put(z1.P, new a(3502, -1));
        this.o.put(z1.N, new a(3501, -1));
        this.o.put(z1.O, new a(3501, -1));
        this.o.put(z1.Q, new a(3510, -1));
        this.o.put(z1.R, new a(3511, -1));
        this.o.put(z1.b, new a(-1, -1));
        this.o.put(z1.c, new a(-1, -1));
        this.o.put(z1.v, new a(3119, 3009));
        this.o.put(z1.w, new a(3112, 3008));
        this.o.put(z1.e, new a(3001, 3002));
        this.o.put(z1.f, new a(3011, 3012));
        this.o.put(z1.g, new a(3110, 3005));
        this.o.put(z1.h, new a(3116, 3015));
        this.o.put(z1.j, new a(3111, 3300));
        this.o.put(z1.k, new a(3201, 3301));
        this.o.put(z1.l, new a(-1, 3306));
        this.o.put(z1.m, new a(-1, 3307));
        this.o.put(z1.V, new a(3506, -1));
        this.o.put(z1.F, new a(3520, -1));
        this.o.put(z1.G, new a(3521, -1));
        this.o.put(z1.H, new a(3522, -1));
        this.o.put(z1.I, new a(3020, -1));
        this.o.put(z1.J, new a(3021, 3021));
        this.o.put(z1.K, new a(3022, 3022));
        this.o.put(z1.L, new a(3023, 3023));
        this.o.put(z1.X, new a(3100, 3305));
        this.o.put(z1.Y, new a(3200, -1));
        this.o.put(z1.z, new a(3115, 3304));
        this.o.put(z1.A, new a(3113, 3302));
        this.o.put(z1.B, new a(3114, 3303));
        this.o.put(z1.t, new a(3204, 3308));
        this.o.put(z1.b0, new a(3078, -1));
        this.o.put(z1.c0, new a(3079, -1));
        this.o.put(z1.g0, new a(3053, -1));
        this.o.put(z1.i0, new a(83040, 83040));
        this.o.put(z1.j0, new a(83050, 83050));
        this.o.put(z1.k0, new a(83051, 83051));
        this.o.put(z1.l0, new a(83060, 83060));
        this.o.put(z1.m0, new a(83061, 83061));
        this.o.put(z1.n0, new a(83070, 83070));
        this.o.put(z1.p0, new a(83071, 83071));
        this.o.put(z1.o0, new a(83074, 83074));
        this.o.put(z1.q0, new a(83075, 83075));
        this.o.put(z1.t0, new a(83073, 83073));
        this.o.put(z1.u0, new a(83076, 83076));
        this.o.put(z1.C0, new a(83072, 83072));
        this.o.put(z1.D0, new a(88001, 88001));
        this.o.put(z1.E0, new a(88002, 88002));
        this.o.put(z1.h0, new a(83317, -1));
        this.o.put(z1.H0, new a(83513, -1));
        this.o.put(z1.O0, new a(83077, -1));
        this.o.put(z1.I0, new a(83078, -1));
        this.o.put(z1.J0, new a(83079, -1));
        this.o.put(z1.K0, new a(83080, -1));
        this.o.put(z1.L0, new a(83081, -1));
        this.o.put(z1.M0, new a(83082, 83082));
        this.o.put(z1.N0, new a(83083, 83083));
        this.o.put(z1.P0, new a(83331, 83331));
    }

    public void a(z1 z1Var, Map<String, Object> map) {
        a(z1Var, map, Calendar.getInstance().getTimeInMillis());
    }

    public void a(z1 z1Var, Map<String, Object> map, long j) {
        int iA = a(z1Var);
        if (-1 == iA) {
            return;
        }
        HashMap map2 = new HashMap();
        b2 b2Var = this.d;
        if (b2Var != null) {
            map2.putAll(b2Var.a(z1Var));
        }
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        this.e.a(new wb(iA, j, new JSONObject(map2)));
    }

    public void b() {
        c();
        e();
        a();
        d();
    }

    public void c() {
        HashMap map = new HashMap();
        this.m = map;
        map.put(z1.a, new a(82312, -1));
        this.m.put(z1.d, new a(82313, -1));
        this.m.put(z1.U, new a(-1, 2401));
        this.m.put(z1.S, new a(2400, -1));
        this.m.put(z1.T, new a(2104, -1));
        this.m.put(z1.M, new a(DefaultBandwidthMeter.DEFAULT_SLIDING_WINDOW_MAX_WEIGHT, -1));
        this.m.put(z1.P, new a(2301, -1));
        this.m.put(z1.N, new a(2300, -1));
        this.m.put(z1.O, new a(2300, -1));
        this.m.put(z1.Q, new a(2310, -1));
        this.m.put(z1.R, new a(2311, -1));
        this.m.put(z1.b, new a(-1, -1));
        this.m.put(z1.c, new a(-1, -1));
        this.m.put(z1.p, new a(2112, 2202));
        this.m.put(z1.v, new a(-1, 2005));
        this.m.put(z1.x, new a(2113, 2204));
        this.m.put(z1.w, new a(2114, 2006));
        this.m.put(z1.y, new a(2115, -1));
        this.m.put(z1.e, new a(2001, 2002));
        this.m.put(z1.g, new a(2004, 2003));
        this.m.put(z1.j, new a(2110, 2200));
        this.m.put(z1.l, new a(-1, 2213));
        this.m.put(z1.n, new a(2100, 2201));
        this.m.put(z1.q, new a(2111, 2203));
        this.m.put(z1.V, new a(2303, -1));
        this.m.put(z1.W, new a(2304, -1));
        this.m.put(z1.F, new a(2320, -1));
        this.m.put(z1.G, new a(2321, -1));
        this.m.put(z1.H, new a(2322, -1));
        this.m.put(z1.I, new a(2020, -1));
        this.m.put(z1.J, new a(2021, -1));
        this.m.put(z1.K, new a(2022, -1));
        this.m.put(z1.L, new a(2023, -1));
        this.m.put(z1.Z, new a(2101, -1));
        this.m.put(z1.a0, new a(2102, -1));
        this.m.put(z1.d0, new a(2600, -1));
        this.m.put(z1.e0, new a(2601, -1));
        this.m.put(z1.f0, new a(2602, -1));
        this.m.put(z1.g0, new a(2053, -1));
        this.m.put(z1.i0, new a(82040, 82040));
        this.m.put(z1.j0, new a(82050, 82050));
        this.m.put(z1.k0, new a(82051, 82051));
        this.m.put(z1.l0, new a(82060, 82060));
        this.m.put(z1.m0, new a(82061, 82061));
        this.m.put(z1.n0, new a(82070, 82070));
        this.m.put(z1.p0, new a(82071, 82071));
        this.m.put(z1.r0, new a(82074, 82074));
        this.m.put(z1.s0, new a(82075, 82075));
        this.m.put(z1.t0, new a(82073, 82073));
        this.m.put(z1.C0, new a(82072, 82072));
        this.m.put(z1.D0, new a(88001, 88001));
        this.m.put(z1.E0, new a(88002, 88002));
        this.m.put(z1.h0, new a(82317, -1));
        this.m.put(z1.G0, new a(82323, 82323));
        this.m.put(z1.v0, new a(82001, -1));
        this.m.put(z1.w0, new a(82112, -1));
        this.m.put(z1.x0, new a(82004, -1));
        this.m.put(z1.y0, new a(82200, -1));
        this.m.put(z1.z0, new a(82100, -1));
        this.m.put(z1.A0, new a(82214, -1));
        this.m.put(z1.B0, new a(82215, -1));
        this.m.put(z1.P0, new a(82201, 82201));
        this.m.put(z1.Q0, new a(82115, -1));
        this.m.put(z1.R0, new a(82006, -1));
    }

    public void e() {
        HashMap map = new HashMap();
        this.n = map;
        map.put(z1.a, new a(81312, -1));
        this.n.put(z1.d, new a(81313, -1));
        this.n.put(z1.U, new a(-1, 1401));
        this.n.put(z1.S, new a(1400, -1));
        this.n.put(z1.T, new a(1104, -1));
        this.n.put(z1.M, new a(1300, -1));
        this.n.put(z1.P, new a(1302, -1));
        this.n.put(z1.N, new a(1301, -1));
        this.n.put(z1.O, new a(1301, -1));
        this.n.put(z1.Q, new a(1310, -1));
        this.n.put(z1.R, new a(1311, -1));
        this.n.put(z1.b, new a(-1, -1));
        this.n.put(z1.c, new a(-1, -1));
        this.n.put(z1.u, new a(-1, 1206));
        this.n.put(z1.p, new a(1118, -1));
        this.n.put(z1.v, new a(-1, c9.b));
        this.n.put(z1.x, new a(-1, 1203));
        this.n.put(z1.r, new a(-1, 1204));
        this.n.put(z1.s, new a(-1, 1205));
        this.n.put(z1.w, new a(1114, c9.c));
        this.n.put(z1.y, new a(1115, -1));
        this.n.put(z1.C, new a(-1, c9.g));
        this.n.put(z1.D, new a(1111, 1207));
        this.n.put(z1.E, new a(1112, 1208));
        this.n.put(z1.e, new a(1000, 1001));
        this.n.put(z1.g, new a(1003, 1002));
        this.n.put(z1.i, new a(-1, 1200));
        this.n.put(z1.j, new a(1220, 1212));
        this.n.put(z1.l, new a(-1, 1213));
        this.n.put(z1.n, new a(1100, 1201));
        this.n.put(z1.o, new a(-1, 1209));
        this.n.put(z1.q, new a(1113, 1202));
        this.n.put(z1.V, new a(1303, -1));
        this.n.put(z1.F, new a(1320, -1));
        this.n.put(z1.G, new a(1321, -1));
        this.n.put(z1.H, new a(1322, -1));
        this.n.put(z1.I, new a(c9.o, -1));
        this.n.put(z1.J, new a(1021, 1021));
        this.n.put(z1.K, new a(1022, 1022));
        this.n.put(z1.L, new a(1023, 1023));
        this.n.put(z1.Z, new a(1116, -1));
        this.n.put(z1.a0, new a(1117, -1));
        this.n.put(z1.d0, new a(1600, -1));
        this.n.put(z1.e0, new a(1601, -1));
        this.n.put(z1.f0, new a(1602, -1));
        this.n.put(z1.g0, new a(1053, -1));
        this.n.put(z1.i0, new a(81040, 81040));
        this.n.put(z1.j0, new a(81050, 81050));
        this.n.put(z1.k0, new a(81051, 81051));
        this.n.put(z1.l0, new a(81060, 81060));
        this.n.put(z1.m0, new a(81061, 81061));
        this.n.put(z1.n0, new a(81070, 81070));
        this.n.put(z1.p0, new a(81071, 81071));
        this.n.put(z1.r0, new a(81074, 81074));
        this.n.put(z1.t0, new a(81073, 81073));
        this.n.put(z1.s0, new a(81075, 81075));
        this.n.put(z1.y0, new a(81001, 81001));
        this.n.put(z1.C0, new a(81072, 81072));
        this.n.put(z1.D0, new a(88001, 88001));
        this.n.put(z1.F0, new a(81318, 81318));
        this.n.put(z1.h0, new a(81317, -1));
        this.n.put(z1.G0, new a(81323, 81323));
        this.n.put(z1.v0, new a(81000, -1));
        this.n.put(z1.w0, new a(81112, -1));
        this.n.put(z1.x0, new a(81102, -1));
        this.n.put(z1.z0, new a(81201, -1));
        this.n.put(z1.A0, new a(81005, -1));
        this.n.put(z1.B0, new a(81113, -1));
        this.n.put(z1.P0, new a(81004, 81004));
        this.n.put(z1.Q0, new a(81115, -1));
        this.n.put(z1.R0, new a(81006, -1));
    }

    public void f() {
        this.d = null;
        this.h = null;
        this.i = null;
        this.f = null;
        this.g = null;
        this.j = null;
        this.k = null;
        this.l = null;
    }
}
