package com.ironsource;

import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k6 extends n1 {
    private final WeakReference<n6> k;
    private final a l;
    private final l6 m;

    public final class a extends n1.a implements y5 {
        public a() {
            super();
        }

        public void a(w5 w5Var) {
            wh.p.g(w5Var, "instance");
            IronLog.INTERNAL.verbose(k6.this.a(w5Var.p()));
            n6 n6Var = (n6) k6.this.k.get();
            if (n6Var != null) {
                n6Var.d();
            }
        }

        public void b(w5 w5Var) {
            wh.p.g(w5Var, "instance");
            IronLog.INTERNAL.verbose(k6.this.a(w5Var.p()));
            n6 n6Var = (n6) k6.this.k.get();
            if (n6Var != null) {
                n6Var.g();
            }
        }

        @Override // com.ironsource.n1.a
        public void b(z zVar) {
            wh.p.g(zVar, "instance");
            super.b(zVar);
            w1 w1VarI = k6.this.i();
            if (w1VarI != null) {
                w1VarI.b();
            }
        }

        public void c(w5 w5Var) {
            wh.p.g(w5Var, "instance");
            IronLog.INTERNAL.verbose(k6.this.a(w5Var.p()));
            n6 n6Var = (n6) k6.this.k.get();
            if (n6Var != null) {
                n6Var.e();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6(m1 m1Var, l6 l6Var, n6 n6Var) {
        String str;
        int iB;
        super(m1Var, l6Var, n6Var, null, 8, null);
        wh.p.g(m1Var, "tools");
        wh.p.g(l6Var, "adUnitData");
        wh.p.g(n6Var, "listener");
        this.k = new WeakReference<>(n6Var);
        this.l = new a();
        this.m = l6Var;
        Placement placementG = g();
        IronLog.INTERNAL.verbose("placement = " + placementG);
        if (placementG == null || TextUtils.isEmpty(placementG.getPlacementName())) {
            wh.v vVar = wh.v.a;
            Object[] objArr = new Object[1];
            objArr[0] = placementG == null ? "placement is null" : "placement name is empty";
            str = String.format("can't load banner - %s", Arrays.copyOf(objArr, 1));
            wh.p.f(str, "format(format, *args)");
            iB = y1.b(l6Var.A().a());
        } else {
            str = null;
            iB = 510;
        }
        if (str != null) {
            IronLog.API.error(a(str));
            a(iB, str);
        }
    }

    private final ISBannerSize a(ISBannerSize iSBannerSize) {
        if (iSBannerSize.isSmart()) {
            return AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext()) ? com.ironsource.mediationsdk.l.a() : ISBannerSize.BANNER;
        }
        return iSBannerSize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z a(k6 k6Var, a0 a0Var, g0 g0Var) {
        wh.p.g(k6Var, "this$0");
        wh.p.g(a0Var, "instanceData");
        wh.p.g(g0Var, "adInstancePayload");
        return new w5(new u2(k6Var.f(), c2.b.b), a0Var, g0Var, k6Var.l);
    }

    private final ISBannerSize m() {
        return f().a(this.m.A().h());
    }

    @Override // com.ironsource.n1
    public c0 a() {
        return new c0() { // from class: com.ironsource.g00
            public final z a(a0 a0Var, g0 g0Var) {
                return k6.a(this.a, a0Var, g0Var);
            }
        };
    }

    public final void a(wv wvVar, w1 w1Var) {
        wh.p.g(w1Var, "displayListener");
        if (wvVar != null) {
            a(new a6(wvVar), w1Var);
        }
    }

    @Override // com.ironsource.n1
    public p1 b() {
        return new r6(this.m.A(), a(m()));
    }
}
