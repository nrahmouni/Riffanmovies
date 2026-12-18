package com.ironsource;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class f6 extends m7<j6, AdapterAdViewListener> implements q1, e6 {
    private z6 K;
    private boolean L;
    private IronSourceBannerLayout M;
    private View N;
    private p7<?> O;
    private FrameLayout.LayoutParams P;
    private final AtomicBoolean Q;
    private final AtomicBoolean R;

    public class a implements a8 {
        public final /* synthetic */ p7 a;

        public a(p7 p7Var) {
            this.a = p7Var;
        }

        @Override // com.ironsource.a8
        public void a() {
            ((j6) this.a).Q();
        }
    }

    public class b implements a8 {
        public final /* synthetic */ p7 a;

        public b(p7 p7Var) {
            this.a = p7Var;
        }

        @Override // com.ironsource.a8
        public void a() {
            ((j6) this.a).Q();
            f6 f6Var = f6.this;
            ((m7) f6Var).s.j.j(f6Var.n());
            f6.this.Q.set(false);
            f6.this.W();
            IronLog.INTERNAL.verbose("start binding timer after impression, expected interval = " + ((m7) f6.this).o.h().b() + ", current timestamp = " + System.currentTimeMillis());
            f6.this.O().h();
        }
    }

    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[m2.a.values().length];
            a = iArr;
            try {
                iArr[m2.a.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[m2.a.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public f6(List<NetworkSettings> list, t6 t6Var, String str, tk tkVar, IronSourceSegment ironSourceSegment) {
        super(new g6(str, list, t6Var), tkVar, ironSourceSegment);
        this.L = false;
        this.Q = new AtomicBoolean(true);
        this.R = new AtomicBoolean(false);
        this.K = N();
    }

    private void M() {
        int i = c.a[((m7) this).q.b().a().ordinal()];
        if (i == 1) {
            P().a();
        } else {
            if (i != 2) {
                return;
            }
            P().l();
            P().m();
            O().a();
            O().b();
        }
    }

    private z6 N() {
        return new z6(((m7) this).o.h(), ((m7) this).o.g(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public z6 O() {
        return this.K;
    }

    private f7 P() {
        return (f7) ((m7) this).q;
    }

    private ISBannerSize Q() {
        IronSourceBannerLayout ironSourceBannerLayout = this.M;
        if (ironSourceBannerLayout == null || ironSourceBannerLayout.getSize() == null) {
            return null;
        }
        if (this.M.getSize().isSmart()) {
            return AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext()) ? com.ironsource.mediationsdk.l.a() : ISBannerSize.BANNER;
        }
        return this.M.getSize();
    }

    private boolean S() {
        IronLog.INTERNAL.verbose(b(this.N + ", " + this.P + ", " + this.O));
        return (this.N == null || this.P == null || this.O == null) ? false : true;
    }

    private void U() {
        int i = c.a[((m7) this).q.b().a().ordinal()];
        if (i == 1) {
            P().k();
        } else {
            if (i != 2) {
                return;
            }
            P().r();
        }
    }

    private void V() {
        int i = c.a[((m7) this).q.b().a().ordinal()];
        if (i == 1) {
            P().k();
        } else {
            if (i != 2) {
                return;
            }
            P().q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W() {
        this.O = null;
        this.N = null;
        this.P = null;
    }

    private void b(p7<?> p7Var, View view, FrameLayout.LayoutParams layoutParams) {
        ((j6) p7Var).R();
        com.ironsource.mediationsdk.l.a(this.M, view, layoutParams, new a(p7Var));
    }

    private void c(p7<?> p7Var, View view, FrameLayout.LayoutParams layoutParams) {
        if (a(m7.f.e, m7.f.f)) {
            this.R.set(false);
            O().e();
            ((j6) p7Var).R();
            com.ironsource.mediationsdk.l.a(this.M, view, layoutParams, new b(p7Var));
            return;
        }
        IronLog.INTERNAL.verbose("wrong state = " + ((m7) this).p);
    }

    public boolean R() {
        IronLog ironLog;
        String str;
        if (!this.M.isShown()) {
            ironLog = IronLog.INTERNAL;
            str = "banner or one of its parents are INVISIBLE or GONE";
        } else {
            if (this.M.hasWindowFocus()) {
                boolean globalVisibleRect = this.M.getGlobalVisibleRect(new Rect());
                IronLog.INTERNAL.verbose("visible = " + globalVisibleRect);
                return globalVisibleRect;
            }
            ironLog = IronLog.INTERNAL;
            str = "banner has no window focus";
        }
        ironLog.verbose(str);
        return false;
    }

    public void T() {
        IronSourceBannerLayout ironSourceBannerLayout = this.M;
        if (ironSourceBannerLayout != null) {
            a(ironSourceBannerLayout);
        }
    }

    public LoadWhileShowSupportState a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        return ((AdapterSettingsInterface) adapterBaseInterface).getBannerLoadWhileShowSupportedState(networkSettings);
    }

    public AdData a(NetworkSettings networkSettings, String str) {
        return AdData.createAdDataForNetworkAdapter(b(networkSettings), ((m7) this).o.b(), str, this.M);
    }

    @Override // com.ironsource.b2
    public Map<String, Object> a(z1 z1Var) {
        Map<String, Object> mapA = super.a(z1Var);
        if (b(this.M)) {
            com.ironsource.mediationsdk.l.a(mapA, this.M.getSize());
        }
        if (((m7) this).i != null) {
            mapA.put(ImpressionData.IMPRESSION_DATA_KEY_PLACEMENT, n());
        }
        return mapA;
    }

    public void a(int i, String str, boolean z) {
        if (!v()) {
            super.a(i, str, z);
            return;
        }
        if (!z) {
            ((m7) this).s.g.a(fb.a(((m7) this).n), i, str);
            com.ironsource.mediationsdk.n.a().b(((m7) this).o.b(), new IronSourceError(i, str));
        }
        if (v()) {
            a(m7.f.f);
            V();
        }
    }

    public void a(Context context, com.ironsource.mediationsdk.i iVar, q4 q4Var) {
        if (((m7) this).c == null) {
            IronLog.INTERNAL.error(b("mAuctionHandler is null"));
        } else {
            iVar.a(Q());
            ((m7) this).c.a(context, iVar, q4Var);
        }
    }

    public void a(IronSourceBannerLayout ironSourceBannerLayout) {
        try {
            if (!b(ironSourceBannerLayout)) {
                Object[] objArr = new Object[1];
                objArr[0] = ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed";
                String str = String.format("can't destroy banner - %s", objArr);
                IronLog.API.error("destroy banner failed - errorMessage = " + str);
                return;
            }
            IronLog.INTERNAL.verbose("destroying banner");
            M();
            j6 j6Var = (j6) ((m7) this).a.d();
            if (j6Var != null) {
                ((m7) this).s.g.a(j6Var.r() != null ? j6Var.r().intValue() : ((m7) this).C.a(((m7) this).o.b()));
                j6Var.P();
                ((m7) this).a.a(null);
                ((m7) this).a.b(null);
            }
            com.ironsource.mediationsdk.l.a(ironSourceBannerLayout);
            this.M = null;
            ((m7) this).i = null;
            this.L = false;
            if (P().o()) {
                this.Q.set(true);
                this.R.set(false);
                W();
            }
            a(m7.f.b);
        } catch (Throwable th) {
            n9.d().a(th);
            String str2 = "destroyBanner - exception = " + th.getLocalizedMessage() + " state = " + ((m7) this).p;
            IronLog.INTERNAL.error(b(str2));
            c2 c2Var = ((m7) this).s;
            if (c2Var != null) {
                c2Var.k.g(str2);
            }
        }
    }

    public void a(IronSourceBannerLayout ironSourceBannerLayout, Placement placement) {
        String str;
        IronLog.INTERNAL.verbose("placement = " + placement);
        int iB = 510;
        if (!b(ironSourceBannerLayout)) {
            Object[] objArr = new Object[1];
            objArr[0] = ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed";
            str = String.format("can't load banner - %s", objArr);
        } else if (placement == null || TextUtils.isEmpty(placement.getPlacementName())) {
            Object[] objArr2 = new Object[1];
            objArr2[0] = placement == null ? "placement is null" : "placement name is empty";
            str = String.format("can't load banner - %s", objArr2);
            iB = y1.b(((m7) this).o.b());
        } else if (((m7) this).E.b(ContextProvider.getInstance().getApplicationContext(), placement, ((m7) this).o.b())) {
            str = String.format("placement %s is capped", placement.getPlacementName());
            iB = y1.f(((m7) this).o.b());
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            IronLog.API.error(b(str));
            a(iB, str, false);
        } else {
            com.ironsource.mediationsdk.l.b(ironSourceBannerLayout);
            this.M = ironSourceBannerLayout;
            ((m7) this).i = placement;
            A();
        }
    }

    public void a(p7<?> p7Var) {
        IronLog.INTERNAL.verbose(b(p7Var.k()));
        ((m7) this).t.f(p7Var.f());
    }

    public void a(p7<?> p7Var, View view, FrameLayout.LayoutParams layoutParams) {
        IronLog.INTERNAL.verbose("mState = " + ((m7) this).p);
        super.e(p7Var);
        if (((m7) this).o.h().a() == m2.a.b) {
            if (!a(m7.f.e, m7.f.f)) {
                return;
            }
            ((m7) this).a.a(p7Var);
            ((m7) this).a.b(p7Var);
            b(p7Var, view, layoutParams);
            P().k();
        } else {
            if (!P().o()) {
                return;
            }
            ((m7) this).a.b(p7Var);
            if (this.Q.get()) {
                c(p7Var, view, layoutParams);
            } else {
                this.O = p7Var;
                this.N = view;
                this.P = layoutParams;
            }
        }
        ((m7) this).t.c(p7Var.f());
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public j6 a(NetworkSettings networkSettings, BaseAdAdapter<?, AdapterAdViewListener> baseAdAdapter, int i, String str, l5 l5Var) {
        return new j6(this, new k1(IronSource.AD_UNIT.BANNER, ((m7) this).o.o(), i, ((m7) this).g, str, ((m7) this).e, ((m7) this).f, networkSettings, ((m7) this).o.n()), baseAdAdapter, this.M, ((m7) this).i, v(), l5Var, this);
    }

    public JSONObject b(NetworkSettings networkSettings) {
        return networkSettings.getBannerSettings();
    }

    public void b() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(i());
        try {
            if (this.M == null) {
                ironLog.error("mIronSourceBanner is null");
                ((m7) this).s.g.b(622);
                return;
            }
            boolean z = false;
            if (!R()) {
                if (((m7) this).o.h().a() == m2.a.b) {
                    ironLog.verbose("banner is not visible, reload skipped");
                    ((m7) this).s.g.b(613);
                }
                U();
                return;
            }
            synchronized (((m7) this).x) {
                if (a(m7.f.f, m7.f.b)) {
                    ironLog.verbose("start reload");
                    this.L = true;
                    z = true;
                } else {
                    ironLog.error("wrong state = " + ((m7) this).p);
                }
            }
            if (z) {
                a(this.M, ((m7) this).i);
            }
        } catch (Throwable th) {
            n9.d().a(th);
            ((m7) this).s.k.c(th.getMessage());
        }
    }

    public void b(p7<?> p7Var) {
        super.b(p7Var);
        if (P().o()) {
            if (!this.R.compareAndSet(false, true)) {
                IronLog.INTERNAL.verbose("Impression already recorded as receive, it can occur from network onAdOpened or from impression timeout timer - loading next ad already in progress");
            } else {
                O().b();
                U();
            }
        }
    }

    public boolean b(IronSourceBannerLayout ironSourceBannerLayout) {
        return (ironSourceBannerLayout == null || ironSourceBannerLayout.isDestroyed()) ? false : true;
    }

    public void c(p7<?> p7Var) {
        IronLog.INTERNAL.verbose(b(p7Var.k()));
        ((m7) this).t.e(p7Var.f());
    }

    public void d(p7<?> p7Var) {
        IronLog.INTERNAL.verbose(b(p7Var.k()));
        ((m7) this).t.b(p7Var.f());
    }

    @Override // com.ironsource.e6
    public void e() {
        if (!R()) {
            IronLog.INTERNAL.verbose("banner is not visible, binding skipped");
            O().h();
            ((m7) this).s.g.b(623);
        } else {
            if (!S()) {
                IronLog.INTERNAL.verbose("Cannot bind banner view after interval, the next ad is not ready yet");
                this.Q.set(true);
                return;
            }
            IronLog.INTERNAL.verbose("done binding timer, binding view now, current timestamp = " + System.currentTimeMillis());
            c(this.O, this.N, this.P);
        }
    }

    @Override // com.ironsource.e6
    public void f() {
        if (!R()) {
            IronLog.INTERNAL.verbose("banner is not visible, starting the impression timeout timer again");
            O().e();
        } else if (this.R.compareAndSet(false, true)) {
            IronLog.INTERNAL.verbose("banner impression timeout reached, reloading banner manually");
            U();
            ((m7) this).s.k.b("banner impression timeout reached, reloading banner manually");
        }
    }

    public j2 g() {
        return new a7();
    }

    public void g(p7<?> p7Var) {
    }

    public o2 h() {
        return new f7(((m7) this).o.h(), this);
    }

    public void h(p7<?> p7Var) {
    }

    public String l() {
        return "BN";
    }

    public String o() {
        return "OPW_BN";
    }

    public boolean v() {
        return this.L;
    }
}
