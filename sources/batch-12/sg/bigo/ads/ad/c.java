package sg.bigo.ads.ad;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import okhttp3.HttpUrl;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdActivity;
import sg.bigo.ads.api.AdBid;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.api.core.e;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.api.core.r;
import sg.bigo.ads.common.i;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.controller.landing.LandingPageStyleConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class c<T extends Ad, U extends sg.bigo.ads.api.core.c> extends sg.bigo.ads.api.b.a<T, U> implements sg.bigo.ads.common.f.b.a {
    private AdBid A;
    private final Set<String> B;
    private final Set<String> C;
    private final Map<String, Object> D;

    @Nullable
    public AdInteractionListener a;

    @NonNull
    public g b;

    @Nullable
    public View c;

    @NonNull
    public sg.bigo.ads.core.e.a.a d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f19j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f20k;
    public sg.bigo.ads.controller.landing.a l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public int q;
    public long r;
    public long s;

    @Nullable
    public WeakReference<a> t;
    public boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private long z;

    public interface a {
        LandingPageStyleConfig a(Context context, String str, int i, boolean z);

        boolean a();
    }

    public c(@NonNull g gVar) {
        super(gVar.c);
        this.e = false;
        this.v = false;
        this.f = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.g = false;
        this.h = false;
        this.i = false;
        this.B = new HashSet();
        this.C = new HashSet();
        this.p = false;
        this.q = -1;
        this.r = 0L;
        this.s = 0L;
        this.D = new HashMap();
        this.u = true;
        this.b = gVar;
        x();
        y();
        ((sg.bigo.ads.api.b.a) this).R = new sg.bigo.ads.common.v.a();
    }

    private long A() {
        sg.bigo.ads.api.core.c.a aVarO = this.b.a.O();
        if (aVarO != null) {
            return aVarO.b();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
        try {
            sg.bigo.ads.controller.landing.a aVar = this.l;
            if (aVar != null) {
                aVar.a();
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean a(c cVar) {
        return cVar == null || cVar.h;
    }

    private void b(@Nullable i iVar, int i, int i2, @NonNull e eVar) {
        this.o = i;
        if (!this.x && !this.h) {
            this.x = true;
            a(iVar != null ? iVar.b : null, i, i2, eVar);
        }
        c(iVar, i, i2, eVar);
        AdInteractionListener adInteractionListener = this.a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClicked();
        }
    }

    private void c(i iVar, int i, int i2, e eVar) {
        long jElapsedRealtime = this.f19j > 0 ? SystemClock.elapsedRealtime() - this.f19j : 0L;
        String strA = HttpUrl.FRAGMENT_ENCODE_SET;
        String strB = iVar != null ? iVar.b() : HttpUrl.FRAGMENT_ENCODE_SET;
        if (iVar != null) {
            strA = iVar.a();
        }
        String str = strA;
        if (a("06002011")) {
            g gVar = this.b;
            Context context = gVar.e;
            sg.bigo.ads.api.core.c cVar = gVar.a;
            String strI = i();
            int i3 = eVar.a;
            int i4 = eVar.g;
            int i5 = this.m + 1;
            this.m = i5;
            int i6 = this.n + 1;
            this.n = i6;
            sg.bigo.ads.core.d.b.a(context, cVar, strI, strB, str, i, i2, i3, i4, jElapsedRealtime, i5, i6, this);
        }
    }

    private void d(String str) {
        if (this.B.contains(str)) {
            sg.bigo.ads.common.t.a.a(0, 3, "Ad", "ignore callback action, action = ".concat(String.valueOf(str)));
            return;
        }
        sg.bigo.ads.api.core.c cVarF = f();
        Map mapA = sg.bigo.ads.core.b.a.a(str, this.b.b, ((sg.bigo.ads.api.b.a) this).Q, cVarF, Integer.valueOf(cVarF.aj()), null, null, this);
        str.hashCode();
        if (str.equals("impression") || str.equals("clicked")) {
            mapA.put("ad_size", i());
            mapA.put("show_proportion", b("show_proportion", HttpUrl.FRAGMENT_ENCODE_SET));
            mapA.put("render_style", b("render_style", 0));
        }
        sg.bigo.ads.core.b.b.a().a(str, mapA);
    }

    private void x() {
        sg.bigo.ads.api.core.c cVar = this.b.a;
        r rVarM = sg.bigo.ads.api.a.i.a.m();
        sg.bigo.ads.api.core.c.f[] fVarArrC = cVar.C();
        sg.bigo.ads.core.e.a.d[] dVarArr = new sg.bigo.ads.core.e.a.d[0];
        if (fVarArrC != null && fVarArrC.length > 0) {
            dVarArr = new sg.bigo.ads.core.e.a.d[fVarArrC.length];
            for (int i = 0; i < fVarArrC.length; i++) {
                dVarArr[i] = new sg.bigo.ads.core.e.a.d(fVarArrC[i].a(), this.b.d);
            }
        }
        sg.bigo.ads.api.core.c.f[] fVarArrD = cVar.D();
        sg.bigo.ads.core.e.a.d[] dVarArr2 = new sg.bigo.ads.core.e.a.d[0];
        if (fVarArrD != null && fVarArrD.length > 0) {
            dVarArr2 = new sg.bigo.ads.core.e.a.d[fVarArrD.length];
            for (int i2 = 0; i2 < fVarArrD.length; i2++) {
                dVarArr2[i2] = new sg.bigo.ads.core.e.a.d(fVarArrD[i2].a(), this.b.d);
            }
        }
        sg.bigo.ads.api.core.c.f[] fVarArrE = cVar.E();
        sg.bigo.ads.core.e.a.d[] dVarArr3 = new sg.bigo.ads.core.e.a.d[0];
        if (fVarArrE != null && fVarArrE.length > 0) {
            dVarArr3 = new sg.bigo.ads.core.e.a.d[fVarArrE.length];
            for (int i3 = 0; i3 < fVarArrE.length; i3++) {
                dVarArr3[i3] = new sg.bigo.ads.core.e.a.d(fVarArrE[i3].a(), this.b.d);
            }
        }
        sg.bigo.ads.api.core.c.f[] fVarArrF = cVar.F();
        sg.bigo.ads.core.e.a.d[] dVarArr4 = new sg.bigo.ads.core.e.a.d[0];
        if (fVarArrF != null && fVarArrF.length > 0) {
            dVarArr4 = new sg.bigo.ads.core.e.a.d[fVarArrF.length];
            for (int i4 = 0; i4 < fVarArrF.length; i4++) {
                dVarArr4[i4] = new sg.bigo.ads.core.e.a.d(fVarArrF[i4].a(), this.b.d);
            }
        }
        sg.bigo.ads.core.e.a.a aVar = new sg.bigo.ads.core.e.a.a(rVarM, dVarArr, dVarArr2, dVarArr3, dVarArr4, sg.bigo.ads.core.d.b.c(this.b.a, this));
        this.d = aVar;
        aVar.b("express_id", cVar.ab());
    }

    private void y() {
        this.e = false;
        this.v = false;
        this.f = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.g = false;
        this.h = false;
        this.f19j = 0L;
        this.f20k = 0L;
        this.A = null;
        this.i = false;
        ((sg.bigo.ads.api.b.a) this).U = 0;
    }

    private int z() {
        sg.bigo.ads.api.core.c.a aVarO = this.b.a.O();
        if (aVarO != null) {
            return aVarO.a();
        }
        return 0;
    }

    public void a() {
        x();
        y();
    }

    public final void a(int i, int i2, String str) {
        if (this.f) {
            return;
        }
        this.f = true;
        this.b.c.g.b();
        if (!this.b.a.ah() && a("06002008")) {
            sg.bigo.ads.core.d.b.a(this, i, i2, str);
        }
    }

    @CallSuper
    public final void a(int i, String str) {
        b(i, 0, str);
    }

    public final void a(Activity activity) {
        Intent intent;
        if (activity != null && (activity instanceof AdActivity) && (intent = activity.getIntent()) != null && intent.getIntExtra("ad_identifier", -1) == hashCode() && intent.getBooleanExtra("create_error_flag", false)) {
            String stringExtra = intent.getStringExtra("create_error_msg");
            b(2005, 0, "Activity create error");
            sg.bigo.ads.core.d.b.a(f(), 3000, 10117, stringExtra);
        }
    }

    @CallSuper
    public void a(@Nullable Point point, int i, int i2, @NonNull e eVar) {
        int i3;
        int i4;
        int width;
        int height;
        String str;
        sg.bigo.ads.api.core.c cVar;
        m();
        this.d.b("action_type", String.valueOf(eVar.a));
        sg.bigo.ads.core.e.a.a aVar = this.d;
        boolean zA = false;
        if (point != null) {
            i4 = point.x;
            i3 = point.y;
        } else {
            i3 = 0;
            i4 = 0;
        }
        View view = this.c;
        if (view != null) {
            width = view.getWidth();
            height = this.c.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        float fFloatValue = width > 0 ? new BigDecimal(i4 / width).setScale(3, 4).floatValue() : 0.0f;
        float fFloatValue2 = height > 0 ? new BigDecimal(i3 / height).setScale(3, 4).floatValue() : 0.0f;
        if (i2 == 1 || i2 == 2) {
            str = "direct";
        } else {
            str = i2 == 3 ? "confirm" : "unknown";
        }
        aVar.b("click_prop", q.e(q.a("{'x':%d,'y':%d,'ad_w':%d,'ad_h':%d,'x_r':%s,'y_r':%s,'mode':'%s'}", new Object[]{Integer.valueOf(i4), Integer.valueOf(i3), Integer.valueOf(width), Integer.valueOf(height), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2), str})));
        this.d.b("click_source", String.valueOf(i2));
        this.d.b("click_module", String.valueOf(i));
        int i5 = eVar.a;
        int i6 = 4;
        if (i5 != 1) {
            if (i5 == 4) {
                cVar = this.b.a;
                i6 = 8;
            }
            sg.bigo.ads.common.n.d.a(1, new sg.bigo.ads.core.e.a.a.1(this.d, this.b.e, zA));
            sg.bigo.ads.core.d.b.a(this.b.a, 1, eVar, this);
        }
        cVar = this.b.a;
        zA = cVar.a(i6);
        sg.bigo.ads.common.n.d.a(1, new sg.bigo.ads.core.e.a.a.1(this.d, this.b.e, zA));
        sg.bigo.ads.core.d.b.a(this.b.a, 1, eVar, this);
    }

    public final synchronized void a(String str, Object obj) {
        this.D.put(str, obj);
    }

    public void a(sg.bigo.ads.api.b.a aVar) {
        ((sg.bigo.ads.api.b.a) this).T = aVar;
        if (aVar != null) {
            HashMap map = new HashMap();
            sg.bigo.ads.core.d.b.a(map, this, false);
            this.d.a(map);
        }
    }

    @CallSuper
    public void a(@NonNull sg.bigo.ads.api.b.d.a<T> aVar) {
    }

    public final void a(@Nullable i iVar, int i, int i2, @NonNull e eVar) {
        if (isExpired() || this.h) {
            b(2000, 3, this.h ? "The ad is destroyed" : "The ad is expired");
        } else if (z() != 2 || (n() && SystemClock.elapsedRealtime() - this.f19j >= A())) {
            b(iVar, i, i2, eVar);
        }
    }

    public final void a(@Nullable i iVar, @NonNull e eVar) {
        a(iVar, 0, 1, eVar);
    }

    public final boolean a(String str) {
        return !this.C.contains(str);
    }

    public void a_() {
        if (isExpired() || this.h) {
            b(2000, 2, this.h ? "The ad is destroyed" : "The ad is expired");
            return;
        }
        if (this.y) {
            return;
        }
        this.y = true;
        this.f19j = SystemClock.elapsedRealtime();
        h();
        AdInteractionListener adInteractionListener = this.a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdImpression();
        }
    }

    @NonNull
    public <ValueType> ValueType b(String str, ValueType valuetype) {
        ValueType valuetype2 = (ValueType) this.D.get(str);
        return valuetype2 != null ? valuetype2 : valuetype;
    }

    public final void b() {
        if (this.v) {
            return;
        }
        this.v = true;
        this.b.c.g.b();
        if (a("06002008")) {
            sg.bigo.ads.core.d.b.a(this, ((Boolean) b("is_cache", Boolean.FALSE)).booleanValue());
        }
    }

    @CallSuper
    public final void b(int i, int i2, String str) {
        sg.bigo.ads.common.t.a.a(2, 5, HttpUrl.FRAGMENT_ENCODE_SET, "onAdError: (" + i + " subCode:" + i2 + ") " + str);
        AdError adError = new AdError(i, i2, str);
        sg.bigo.ads.core.d.b.a(this.b.a, adError, n());
        AdInteractionListener adInteractionListener = this.a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdError(adError);
        }
    }

    public final void b(String str) {
        if (q.a(str)) {
            return;
        }
        this.B.add(str);
    }

    public final void c() {
        if (this.e) {
            return;
        }
        this.e = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f20k = jElapsedRealtime;
        sg.bigo.ads.api.b.a aVar = ((sg.bigo.ads.api.b.a) this).T;
        if (aVar instanceof c) {
            ((c) aVar).f20k = jElapsedRealtime;
        }
        if (this.b.a.ah()) {
            return;
        }
        d("filled");
        if (this.b.a.N().k() == 1) {
            s();
        }
        if (this.b.a.N().c() == 2) {
            sg.bigo.ads.a.c.a(this.b.e);
        }
        sg.bigo.ads.common.f.b.a(this);
    }

    public final void c(String str) {
        if (q.a(str)) {
            return;
        }
        this.C.add(str);
    }

    public final String d() {
        return f().H();
    }

    @Override // sg.bigo.ads.api.Ad
    @CallSuper
    public final void destroy() {
        this.h = true;
        if (sg.bigo.ads.common.n.d.b()) {
            C();
            destroyInMainThread();
        } else {
            sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    c.this.C();
                    c.this.destroyInMainThread();
                }
            });
        }
        if (this.i) {
            sg.bigo.ads.common.form.a.a(f().hashCode(), 4);
        }
        sg.bigo.ads.common.form.a.b(f().hashCode());
        setAdInteractionListener(null);
        sg.bigo.ads.common.f.b.b(this);
    }

    @MainThread
    public void destroyInMainThread() {
    }

    public final long e() {
        return f().a();
    }

    @NonNull
    public U f() {
        return (U) this.b.a;
    }

    @Override // sg.bigo.ads.api.Ad
    @Nullable
    public AdBid getBid() {
        if (this.A == null) {
            g gVar = this.b;
            sg.bigo.ads.api.core.c cVar = gVar.a;
            this.A = cVar.ak() ? new sg.bigo.ads.ad.a.a(gVar, cVar, this.d) : null;
        }
        return this.A;
    }

    @Override // sg.bigo.ads.api.Ad
    @Nullable
    public String getExtraInfo(String str) {
        g gVar = this.b;
        sg.bigo.ads.api.core.c cVar = gVar != null ? gVar.a : null;
        return cVar != null ? cVar.b(str) : HttpUrl.FRAGMENT_ENCODE_SET;
    }

    public void h() {
        int i;
        l();
        int i2 = ((sg.bigo.ads.api.b.a) this).S;
        int i3 = sg.bigo.ads.common.v.a.e;
        if (i2 != i3) {
            sg.bigo.ads.common.v.a aVar = ((sg.bigo.ads.api.b.a) this).R;
            View view = this.c;
            if (aVar.g == i3) {
                sg.bigo.ads.common.t.a.a(0, 4, "OutAppChecker", "Out app status: 4 - start activity from background");
                i = sg.bigo.ads.common.v.a.e;
            } else if (sg.bigo.ads.common.v.a.a(view)) {
                sg.bigo.ads.common.t.a.a(0, 4, "OutAppChecker", "Out app status: 5 - Lock screen");
                i = sg.bigo.ads.common.v.a.f;
            } else if (sg.bigo.ads.common.v.a.b(view)) {
                sg.bigo.ads.common.t.a.a(0, 4, "OutAppChecker", "Out app status: 3 - Float window");
                i = sg.bigo.ads.common.v.a.d;
            } else {
                sg.bigo.ads.common.t.a.a(0, 4, "OutAppChecker", "Out app status: 1 - not outside app");
                i = sg.bigo.ads.common.v.a.b;
            }
            ((sg.bigo.ads.api.b.a) this).S = i;
        }
        this.d.a(((sg.bigo.ads.api.b.a) this).S);
        sg.bigo.ads.common.n.d.a(1, new sg.bigo.ads.core.e.a.a.2(this.d, this.b.e));
        if (a("06002010")) {
            sg.bigo.ads.core.d.b.a(this.b.e, this, (String) b("show_proportion", HttpUrl.FRAGMENT_ENCODE_SET), i(), ((Integer) b("render_style", 0)).intValue(), u(), ((Long) b("attach_render_cost", -1L)).longValue(), SystemClock.elapsedRealtime() - this.f20k, ((Integer) b("icon_sta", -1)).intValue(), ((Integer) b("img_sta", -1)).intValue(), ((Integer) b("vid_sta", -1)).intValue());
        }
        if (this.b.a.N().k() == 0) {
            s();
        }
    }

    public String i() {
        if (this.c == null) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        return this.c.getWidth() + "x" + this.c.getHeight();
    }

    @Override // sg.bigo.ads.api.Ad
    public boolean isExpired() {
        return this.b.a.J();
    }

    public final void j() {
        AdInteractionListener adInteractionListener = this.a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdOpened();
        }
    }

    @CallSuper
    public void k() {
        AdInteractionListener adInteractionListener = this.a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClosed();
        }
        this.g = true;
    }

    public void l() {
        d("impression");
    }

    public void m() {
        d("clicked");
    }

    public boolean n() {
        return this.y;
    }

    public final int o() {
        return this.b.b.b();
    }

    public final int p() {
        return this.b.a.w();
    }

    public final int q() {
        if (this.s != f().y()) {
            return -1;
        }
        return this.q;
    }

    public final long r() {
        if (this.s != f().y()) {
            return 0L;
        }
        return this.r;
    }

    public void s() {
        if (this.b.a.N().f() > 0) {
            sg.bigo.ads.controller.landing.a aVar = new sg.bigo.ads.controller.landing.a(this.b.a);
            this.l = aVar;
            Context context = this.b.e;
            String strA = aVar.b.a();
            String strJ = aVar.b.j();
            int iC = aVar.b.c();
            int i = aVar.c;
            if (((i == 4 || i == 5) && TextUtils.isEmpty(strJ)) || sg.bigo.ads.core.landing.a.a(strA) || TextUtils.isEmpty(strA) || !strA.startsWith("http")) {
                return;
            }
            if (iC == 0 || iC == 2) {
                sg.bigo.ads.common.n.d.a(2, new sg.bigo.ads.controller.landing.a.4(aVar, strA, context, iC, new sg.bigo.ads.controller.landing.a.3(aVar), strJ));
            }
        }
    }

    @Override // sg.bigo.ads.api.Ad
    @CallSuper
    public void setAdInteractionListener(AdInteractionListener adInteractionListener) {
        this.a = adInteractionListener;
    }

    public final void t() {
        if (this.w) {
            return;
        }
        this.w = true;
        this.z = SystemClock.elapsedRealtime();
    }

    public final long u() {
        if (this.z == 0) {
            return 0L;
        }
        return SystemClock.elapsedRealtime() - this.z;
    }

    public final boolean v() {
        WeakReference<a> weakReference = this.t;
        return (weakReference == null || weakReference.get() == null || !this.t.get().a()) ? false : true;
    }
}
