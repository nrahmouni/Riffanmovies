package sg.bigo.ads.controller.e;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import sg.bigo.ads.api.AdConfig;
import sg.bigo.ads.common.utils.p;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class d implements sg.bigo.ads.common.g {

    @NonNull
    public AdConfig a;

    @NonNull
    public final Context b;

    @NonNull
    public final sg.bigo.ads.controller.b.d c;
    public String d;
    public String e;
    public int f;
    public String g;
    public String h;
    public String i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f72j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f73k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f74m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f75n;
    public String o;
    public int p;
    public long q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f76r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f77s;
    public String t;
    private long u = 0L;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f78v = 0L;

    public d(@NonNull Context context, @NonNull AdConfig adConfig, @NonNull sg.bigo.ads.controller.b.d dVar) {
        this.b = context;
        this.a = adConfig;
        this.c = dVar;
    }

    public final String A() {
        sg.bigo.ads.common.a aVarL = this.c.L();
        return aVarL != null ? aVarL.b : kf.b.ANONYMOUS_REGION_ID;
    }

    public final String B() {
        return sg.bigo.ads.common.b.a.a(this.b);
    }

    public final String C() {
        return this.c.F();
    }

    public final int D() {
        return (int) (r.b() / 1000);
    }

    public final String E() {
        return this.c.j();
    }

    public final boolean F() {
        sg.bigo.ads.common.a aVarK = this.c.K();
        if (aVarK != null) {
            return aVarK.c;
        }
        return true;
    }

    public final String G() {
        sg.bigo.ads.common.a aVarK = this.c.K();
        return aVarK != null ? aVarK.b : kf.b.ANONYMOUS_REGION_ID;
    }

    public final String H() {
        return this.f75n;
    }

    public final String I() {
        return this.o;
    }

    public final int J() {
        return this.p;
    }

    public final long K() {
        return this.q;
    }

    public final long L() {
        return this.f76r;
    }

    public final long M() {
        return p.a(this.b);
    }

    public final long N() {
        return p.c();
    }

    public final long O() {
        return p.a();
    }

    public final String P() {
        return this.c.l();
    }

    public final String Q() {
        return kf.b.ANONYMOUS_REGION_ID;
    }

    public final String R() {
        return q.d(sg.bigo.ads.common.aa.b.e(this.b));
    }

    public final String S() {
        return q.d(sg.bigo.ads.common.aa.b.c(this.b));
    }

    public final String T() {
        return this.t;
    }

    public final String U() {
        sg.bigo.ads.controller.b.d dVar = this.c;
        return dVar != null ? dVar.G() : kf.b.ANONYMOUS_REGION_ID;
    }

    public final long V() {
        return h.a().e.a;
    }

    public final long W() {
        return h.a().e.b;
    }

    public final String X() {
        return sg.bigo.ads.common.x.a.r();
    }

    public final long Y() {
        if (this.u == 0) {
            try {
                Context context = this.b;
                this.u = sg.bigo.ads.common.utils.c.c(context, context.getPackageName());
            } catch (Exception unused) {
                this.u = -1L;
            }
        }
        return this.u;
    }

    public final long Z() {
        if (this.f78v == 0) {
            try {
                Context context = this.b;
                this.f78v = sg.bigo.ads.common.utils.c.d(context, context.getPackageName());
            } catch (Exception unused) {
                this.f78v = -1L;
            }
        }
        return this.f78v;
    }

    @NonNull
    public final String a() {
        return this.a.getAppKey();
    }

    public final String aa() {
        return "official";
    }

    public final int ab() {
        return this.f77s;
    }

    public final sg.bigo.ads.common.b ac() {
        if (this.c.n().a(15)) {
            return sg.bigo.ads.common.aa.b.h(this.b);
        }
        sg.bigo.ads.common.aa.b.j(this.b);
        return null;
    }

    public final boolean ad() {
        sg.bigo.ads.common.a aVarM = this.c.M();
        if (aVarM != null) {
            return aVarM.c;
        }
        return true;
    }

    public final String ae() {
        sg.bigo.ads.common.a aVarM = this.c.M();
        return aVarM != null ? aVarM.b : kf.b.ANONYMOUS_REGION_ID;
    }

    public final Context af() {
        return this.b;
    }

    public final boolean ag() {
        return sg.bigo.ads.common.aa.b.k(this.b);
    }

    public final int ah() {
        return sg.bigo.ads.common.aa.b.l(this.b);
    }

    public final boolean ai() {
        return sg.bigo.ads.common.aa.b.c();
    }

    public final float aj() {
        return sg.bigo.ads.common.aa.b.m(this.b);
    }

    public final int ak() {
        return sg.bigo.ads.common.aa.b.o(this.b);
    }

    public final float al() {
        return sg.bigo.ads.common.aa.b.p(this.b);
    }

    public final int am() {
        return sg.bigo.ads.common.aa.b.q(this.b);
    }

    public final int an() {
        return sg.bigo.ads.common.aa.b.r(this.b);
    }

    public final boolean ao() {
        return sg.bigo.ads.common.aa.b.u(this.b);
    }

    public final int ap() {
        return sg.bigo.ads.common.aa.b.s(this.b);
    }

    public final int aq() {
        return sg.bigo.ads.common.aa.b.t(this.b);
    }

    public final long ar() {
        return sg.bigo.ads.common.aa.b.v(this.b);
    }

    public final boolean as() {
        return sg.bigo.ads.common.aa.b.w(this.b);
    }

    public final boolean at() {
        return sg.bigo.ads.common.aa.b.n(this.b);
    }

    public final boolean au() {
        return sg.bigo.ads.common.aa.b.d();
    }

    public final String b() {
        return this.d;
    }

    public final String c() {
        return this.e;
    }

    public final int d() {
        return this.f;
    }

    public final String e() {
        return this.a.getChannel();
    }

    public final int f() {
        return this.a.getAge();
    }

    public final int g() {
        return this.a.getGender();
    }

    public final long h() {
        return this.a.getActivatedTime();
    }

    public final String i() {
        return "android";
    }

    public final String j() {
        return Build.VERSION.RELEASE;
    }

    public final String k() {
        return this.g;
    }

    public final String l() {
        return this.h;
    }

    public final String m() {
        return this.i;
    }

    public final String n() {
        return this.f72j;
    }

    public final String o() {
        return this.f73k;
    }

    public final int p() {
        return this.l;
    }

    public final String q() {
        return this.f74m;
    }

    public final String r() {
        int iA = sg.bigo.ads.common.aa.c.a(this.b);
        if (iA == 1) {
            return "2g";
        }
        if (iA == 2) {
            return "3g";
        }
        if (iA == 3) {
            return "wifi";
        }
        if (iA != 4) {
            return iA != 5 ? "unknown" : "5g";
        }
        return "4g";
    }

    public final String s() {
        return q.d(sg.bigo.ads.common.utils.c.a());
    }

    public final String t() {
        String strK = this.c.k();
        return !TextUtils.isEmpty(strK) ? strK : v();
    }

    public final String u() {
        return this.c.k();
    }

    public final String v() {
        if (!TextUtils.isEmpty(kf.b.ANONYMOUS_REGION_ID)) {
            return kf.b.ANONYMOUS_REGION_ID;
        }
        String strR = R();
        return !TextUtils.isEmpty(strR) ? strR : S();
    }

    public final String w() {
        return kf.b.ANONYMOUS_REGION_ID;
    }

    public final String x() {
        return kf.b.ANONYMOUS_REGION_ID;
    }

    public final String y() {
        return "5.4.0";
    }

    public final boolean z() {
        sg.bigo.ads.common.a aVarL = this.c.L();
        if (aVarL != null) {
            return aVarL.c;
        }
        return true;
    }
}
