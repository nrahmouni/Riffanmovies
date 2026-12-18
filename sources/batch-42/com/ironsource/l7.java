package com.ironsource;

import android.app.Activity;
import com.ironsource.h2;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class l7<Listener extends h2> extends p7<Listener> implements AdapterAdInteractionListener {

    public class a extends lr {
        public a() {
        }

        @Override // com.ironsource.lr
        public void a() {
            l7.this.P();
        }
    }

    public class b extends lr {
        public b() {
        }

        @Override // com.ironsource.lr
        public void a() {
            l7.this.S();
        }
    }

    public class c extends lr {
        public c() {
        }

        @Override // com.ironsource.lr
        public void a() {
            l7.this.Q();
        }
    }

    public class d extends lr {
        public d() {
        }

        @Override // com.ironsource.lr
        public void a() {
            l7.this.T();
        }
    }

    public class e extends lr {
        public e() {
        }

        @Override // com.ironsource.lr
        public void a() {
            l7.this.R();
        }
    }

    public class f extends lr {
        public final /* synthetic */ int a;
        public final /* synthetic */ String b;

        public f(int i, String str) {
            this.a = i;
            this.b = str;
        }

        @Override // com.ironsource.lr
        public void a() {
            l7.this.b(this.a, this.b);
        }
    }

    public l7(xp xpVar, k1 k1Var, BaseAdAdapter<?, ?> baseAdAdapter, a3 a3Var, l5 l5Var, Listener listener) {
        super(xpVar, k1Var, baseAdAdapter, a3Var, l5Var, listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        String str;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        synchronized (this.q) {
            if (this.e != p7.h.SHOWING) {
                ironLog.error("unexpected ad closed for " + k() + " - state = " + this.e);
                c2 c2Var = this.d;
                if (c2Var != null) {
                    c2Var.k.k("unexpected ad closed - state = " + this.e);
                }
                return;
            }
            a(p7.h.NONE);
            if (this.d != null) {
                String string = VersionInfo.MAVEN_GROUP;
                if (this.a.a() == IronSource.AD_UNIT.REWARDED_VIDEO) {
                    String strD = ((h2) this.b).d();
                    StringBuilder sb = new StringBuilder();
                    sb.append("otherInstanceAvailable = ");
                    if (strD.length() > 0) {
                        str = "true|" + strD;
                    } else {
                        str = com.ironsource.mediationsdk.metadata.a.h;
                    }
                    sb.append(str);
                    string = sb.toString();
                }
                this.d.j.a(j(), string);
            }
            ((h2) this.b).a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        IronLog.INTERNAL.verbose(d());
        c2 c2Var = this.d;
        if (c2Var != null) {
            c2Var.j.d(j());
        }
        ((h2) this.b).c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        IronLog.INTERNAL.verbose(d());
        c2 c2Var = this.d;
        if (c2Var != null) {
            c2Var.j.l(j());
        }
        ((h2) this.b).b((l7<?>) this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        IronLog.INTERNAL.verbose(d());
        c2 c2Var = this.d;
        if (c2Var != null) {
            c2Var.j.i(j());
        }
        ((h2) this.b).d(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        IronLog.INTERNAL.verbose(d());
        c2 c2Var = this.d;
        if (c2Var != null) {
            c2Var.j.k(j());
        }
    }

    public static String a(p7.h hVar, int i, String str) {
        return String.format(Locale.ENGLISH, "unexpected show failed, state - %s, error - %d %s", hVar, Integer.valueOf(i), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("error = " + i + ", " + str));
        p7.h hVar = this.e;
        if (hVar == p7.h.SHOWING) {
            a(p7.h.FAILED);
            c2 c2Var = this.d;
            if (c2Var != null) {
                c2Var.j.a(j(), i, str, VersionInfo.MAVEN_GROUP);
            }
            ((h2) this.b).a(new IronSourceError(i, str), (l7<?>) this);
            return;
        }
        String strA = a(hVar, i, str);
        ironLog.error(a(strA));
        c2 c2Var2 = this.d;
        if (c2Var2 != null) {
            c2Var2.k.s(strA);
        }
    }

    @Override // com.ironsource.p7
    public boolean B() {
        if (this.k == null || !y()) {
            return false;
        }
        try {
            Object obj = this.c;
            if (obj instanceof AdapterAdFullScreenInterface) {
                return ((AdapterAdFullScreenInterface) obj).isAdAvailable(this.k);
            }
            IronLog.INTERNAL.error(a("isReadyToShow - adapter not instance of AdapterAdFullScreenInterface"));
            c2 c2Var = this.d;
            if (c2Var != null) {
                c2Var.k.g("isReadyToShow - adapter not instance of AdapterAdFullScreenInterface");
            }
            return false;
        } catch (Throwable th) {
            n9.d().a(th);
            String str = "isReadyToShow - exception = " + th.getMessage() + " - state = " + this.e;
            IronLog.INTERNAL.error(a(str));
            c2 c2Var2 = this.d;
            if (c2Var2 != null) {
                c2Var2.k.g(str);
            }
        }
    }

    public void a(Activity activity, Placement placement) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("placementName = " + placement.getPlacementName()));
        try {
            this.g = placement;
            a(p7.h.SHOWING);
            this.d.j.a(activity, j());
            Object obj = this.c;
            if (obj instanceof AdapterAdFullScreenInterface) {
                ((AdapterAdFullScreenInterface) obj).showAd(this.k, this);
            } else {
                ironLog.error(a("showAd - adapter not instance of AdapterAdFullScreenInterface"));
                c2 c2Var = this.d;
                if (c2Var != null) {
                    c2Var.k.g("showAd - adapter not instance of AdapterAdFullScreenInterface");
                }
            }
        } catch (Throwable th) {
            n9.d().a(th);
            a(p7.h.FAILED);
            String str = "showAd - exception = " + th.getMessage() + " - state = " + this.e;
            IronLog.INTERNAL.error(a(str));
            c2 c2Var2 = this.d;
            if (c2Var2 != null) {
                c2Var2.k.g(str);
            }
            onAdShowFailed(y1.h(this.a.a()), str);
        }
    }

    public void b(boolean z) {
        c2 c2Var = this.d;
        if (c2Var != null) {
            c2Var.j.a(z);
        }
    }

    public void onAdClosed() {
        if (u().c()) {
            u().a(new a());
        } else {
            P();
        }
    }

    public void onAdEnded() {
        if (u().c()) {
            u().a(new c());
        } else {
            Q();
        }
    }

    public void onAdShowFailed(int i, String str) {
        if (u().c()) {
            u().a(new f(i, str));
        } else {
            b(i, str);
        }
    }

    public void onAdShowSuccess() {
        if (u().c()) {
            u().a(new e());
        } else {
            R();
        }
    }

    public void onAdStarted() {
        if (u().c()) {
            u().a(new b());
        } else {
            S();
        }
    }

    public void onAdVisible() {
        if (u().c()) {
            u().a(new d());
        } else {
            T();
        }
    }
}
