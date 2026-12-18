package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class t0 {
    public static final a q = new a(null);
    public static final int r = -1;
    private final IronSource.AD_UNIT a;
    private final String b;
    private final List<NetworkSettings> c;
    private final n5 d;
    private int e;
    private final int f;
    private boolean g;
    private final int h;
    private final int i;
    private final m2 j;
    private final g2 k;
    private final long l;
    private final boolean m;
    private final boolean n;
    private final boolean o;
    private boolean p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t0(IronSource.AD_UNIT ad_unit, String str, List<? extends NetworkSettings> list, n5 n5Var, int i, int i2, boolean z, int i3, int i4, m2 m2Var, g2 g2Var, long j, boolean z2, boolean z3, boolean z4, boolean z5) {
        wh.p.g(ad_unit, "adUnit");
        wh.p.g(n5Var, "auctionSettings");
        wh.p.g(m2Var, "loadingData");
        wh.p.g(g2Var, "interactionData");
        this.a = ad_unit;
        this.b = str;
        this.c = list;
        this.d = n5Var;
        this.e = i;
        this.f = i2;
        this.g = z;
        this.h = i3;
        this.i = i4;
        this.j = m2Var;
        this.k = g2Var;
        this.l = j;
        this.m = z2;
        this.n = z3;
        this.o = z4;
        this.p = z5;
    }

    public /* synthetic */ t0(IronSource.AD_UNIT ad_unit, String str, List list, n5 n5Var, int i, int i2, boolean z, int i3, int i4, m2 m2Var, g2 g2Var, long j, boolean z2, boolean z3, boolean z4, boolean z5, int i5, wh.i iVar) {
        this(ad_unit, str, list, n5Var, i, i2, z, i3, i4, m2Var, g2Var, j, z2, z3, z4, (i5 & 32768) != 0 ? false : z5);
    }

    public final int a() {
        return this.i;
    }

    public final NetworkSettings a(String str) {
        wh.p.g(str, "instanceName");
        List<NetworkSettings> listJ = j();
        Object obj = null;
        if (listJ == null) {
            return null;
        }
        for (Object obj2 : listJ) {
            if (((NetworkSettings) obj2).getProviderInstanceName().equals(str)) {
                obj = obj2;
                break;
            }
        }
        return (NetworkSettings) obj;
    }

    public final void a(int i) {
        this.e = i;
    }

    public final void a(boolean z) {
        this.g = z;
    }

    public final IronSource.AD_UNIT b() {
        return this.a;
    }

    public final void b(boolean z) {
        this.p = z;
    }

    public final boolean c() {
        return this.g;
    }

    public final n5 d() {
        return this.d;
    }

    public final long e() {
        return this.l;
    }

    public final int f() {
        return this.h;
    }

    public final g2 g() {
        return this.k;
    }

    public final m2 h() {
        return this.j;
    }

    public final int i() {
        return this.e;
    }

    public List<NetworkSettings> j() {
        return this.c;
    }

    public final boolean k() {
        return this.m;
    }

    public final boolean l() {
        return this.o;
    }

    public final boolean m() {
        return this.p;
    }

    public final int n() {
        return this.f;
    }

    public String o() {
        return this.b;
    }

    public final boolean p() {
        return this.n;
    }

    public final boolean q() {
        return this.d.g() > 0;
    }

    public final String r() {
        String str = String.format(Locale.getDefault(), "%s: %d, %s: %b, %s: %b", "parallelLoad", Integer.valueOf(this.e), "bidderExclusive", Boolean.valueOf(this.g), "showPriorityEnabled", Boolean.valueOf(this.p));
        wh.p.f(str, "format(\n          Locale…     showPriorityEnabled)");
        return str;
    }
}
