package com.fyber.inneractive.sdk.web;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.Rect;
import android.os.Handler;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.util.AbstractC0025s;
import com.fyber.inneractive.sdk.util.AbstractC0026t;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.RunnableC0011d;
import com.fyber.inneractive.sdk.util.RunnableC0012e;
import com.safedk.android.internal.partials.DTExchangeNetworkBridge;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.web.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class AbstractC0041i implements InterfaceC0042j, com.fyber.inneractive.sdk.util.L, InterfaceC0044l, Y {
    public C0045m b;
    public J c;
    public K d;
    public InterfaceC0039g f;
    public k0 g;
    public boolean j;
    public final boolean k;
    public InterfaceC0038f l;
    public final RunnableC0036d m;
    public final RunnableC0035c n;
    public C0037e o;
    public String p;
    public String q;
    public InneractiveAdRequest r;
    public com.fyber.inneractive.sdk.flow.x s;
    public com.fyber.inneractive.sdk.response.e t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f265a = false;
    public float h = 0.0f;
    public final Rect i = new Rect();
    public final boolean e = false;

    public final void a(ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams) {
        C0045m c0045m = this.b;
        if (c0045m != null) {
            if (layoutParams != null) {
                viewGroup.addView(c0045m, layoutParams);
            } else {
                viewGroup.addView(c0045m);
            }
            com.fyber.inneractive.sdk.util.K.f219a.a(viewGroup.getContext(), this.b, this);
            this.b.setTapListener(this);
        }
    }

    @Override // com.fyber.inneractive.sdk.web.InterfaceC0042j
    public void a(WebView webView) {
    }

    public abstract boolean a(String str, com.fyber.inneractive.sdk.util.g0 g0Var);

    @Override // com.fyber.inneractive.sdk.web.InterfaceC0042j
    public void d() {
    }

    public void e() {
        b(false);
    }

    public abstract com.fyber.inneractive.sdk.measurement.tracker.f f();

    public final void i() {
        IAlog.a("IAWebViewController resetClick()", new Object[0]);
        RunnableC0035c runnableC0035c = this.n;
        if (runnableC0035c != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(runnableC0035c);
        }
        RunnableC0036d runnableC0036d = this.m;
        if (runnableC0036d != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(runnableC0036d);
        }
        this.j = false;
    }

    public com.fyber.inneractive.sdk.util.g0 g() {
        C0045m c0045m = this.b;
        return c0045m != null ? c0045m.getLastClickedLocation() : new com.fyber.inneractive.sdk.util.g0();
    }

    public void h() {
        WebSettings settings = this.b.getSettings();
        boolean z = true;
        settings.setJavaScriptEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        if (!IAConfigManager.O.q && AbstractC0025s.a()) {
            settings.setMixedContentMode(2);
        }
        if (this.e) {
            settings.setMediaPlaybackRequiresUserGesture(false);
        }
        C0045m c0045m = this.b;
        c0045m.setHorizontalScrollBarEnabled(false);
        c0045m.setHorizontalScrollbarOverlay(false);
        c0045m.setVerticalScrollBarEnabled(false);
        c0045m.setVerticalScrollbarOverlay(false);
        c0045m.getSettings().setSupportZoom(false);
        this.b.getClass();
        this.b.setFocusable(true);
        this.b.setBackgroundColor(0);
        J j = new J();
        this.c = j;
        this.b.setWebChromeClient(j);
        try {
            Context context = this.b.getContext();
            ApplicationInfo applicationInfo = context != null ? context.getApplicationInfo() : null;
            if (applicationInfo == null || (applicationInfo.flags & 2) == 0) {
                z = false;
            }
            WebView.setWebContentsDebuggingEnabled(z);
        } catch (Exception unused) {
            IAlog.a("Could not set web contents debugging flag", new Object[0]);
        }
        this.b.setListener(this);
    }

    public void setAdContent(com.fyber.inneractive.sdk.flow.x xVar) {
        this.s = xVar;
    }

    public void setAdRequest(InneractiveAdRequest inneractiveAdRequest) {
        this.r = inneractiveAdRequest;
    }

    public void setAdResponse(com.fyber.inneractive.sdk.response.e eVar) {
        this.t = eVar;
    }

    public void setListener(k0 k0Var) {
        this.g = k0Var;
    }

    public AbstractC0041i(boolean z, com.fyber.inneractive.sdk.config.global.r rVar) {
        this.k = z;
        this.b = a(rVar);
        j0 j0Var = (j0) this;
        this.n = new RunnableC0035c(j0Var);
        this.m = new RunnableC0036d(j0Var);
    }

    public void b(boolean z) {
        IAlog.a("%s destroy is fatal: %b", new Object[]{IAlog.a(this), Boolean.valueOf(z)});
        C0037e c0037e = this.o;
        if (c0037e != null && !c0037e.f263a.isTerminated() && !c0037e.f263a.isShutdown()) {
            C0037e c0037e2 = this.o;
            c0037e2.f = true;
            c0037e2.f263a.shutdownNow();
            Handler handler = c0037e2.b;
            if (handler != null) {
                RunnableC0011d runnableC0011d = c0037e2.d;
                if (runnableC0011d != null) {
                    handler.removeCallbacks(runnableC0011d);
                }
                RunnableC0012e runnableC0012e = c0037e2.c;
                if (runnableC0012e != null) {
                    c0037e2.b.removeCallbacks(runnableC0012e);
                }
                c0037e2.b = null;
            }
            this.o = null;
        }
        C0045m c0045m = this.b;
        if (c0045m != null) {
            com.fyber.inneractive.sdk.util.K.f219a.a(c0045m);
            AbstractC0026t.a(this.b);
            this.b.setWebChromeClient(null);
            if (f() == null) {
                this.b.destroy();
            } else {
                f().a(z);
            }
        }
        K k = this.d;
        if (k != null) {
            k.e = null;
        }
        RunnableC0035c runnableC0035c = this.n;
        if (runnableC0035c != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(runnableC0035c);
        }
        RunnableC0036d runnableC0036d = this.m;
        if (runnableC0036d != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(runnableC0036d);
        }
        this.g = null;
        if (!z) {
            this.f = null;
        }
        this.b = null;
        this.c = null;
        this.d = null;
        this.s = null;
        this.r = null;
    }

    public final C0045m a(com.fyber.inneractive.sdk.config.global.r rVar) {
        int iMax;
        boolean z;
        int i;
        int i2;
        C0045m c0045m = new C0045m();
        if (rVar != null) {
            com.fyber.inneractive.sdk.config.global.features.f fVar = (com.fyber.inneractive.sdk.config.global.features.f) rVar.a(com.fyber.inneractive.sdk.config.global.features.f.class);
            Boolean boolC = fVar.c("agg_res");
            boolean zBooleanValue = boolC != null ? boolC.booleanValue() : false;
            Integer numA = fVar.a("agg_res_ct");
            int iMax2 = Math.max(numA != null ? numA.intValue() : 500, 50);
            Integer numA2 = fVar.a("agg_res_rt");
            int iMax3 = Math.max(numA2 != null ? numA2.intValue() : 500, 50);
            Integer numA3 = fVar.a("agg_res_retries");
            iMax = Math.max(numA3 != null ? numA3.intValue() : 2, 1);
            z = zBooleanValue;
            i2 = iMax3;
            i = iMax2;
        } else {
            iMax = 2;
            z = false;
            i = 500;
            i2 = 500;
        }
        K k = new K(this, z, i, i2, iMax);
        this.d = k;
        c0045m.setWebViewClient(k);
        return c0045m;
    }

    @Override // com.fyber.inneractive.sdk.util.L
    public final void a(float f, Rect rect) {
        if (f == this.h && rect.equals(this.i)) {
            return;
        }
        this.h = f;
        this.i.set(rect);
        C0045m c0045m = this.b;
        if (c0045m != null) {
            c0045m.a();
        }
    }

    @Override // com.fyber.inneractive.sdk.web.InterfaceC0042j
    public boolean a(WebView webView, String str) {
        IAlog.a("%shandleUrl called with: %s", new Object[]{IAlog.a(this), str});
        if (this.b == null) {
            IAlog.a("handleUrl: web view already destroyed. Cannot handle url", new Object[0]);
            return false;
        }
        if (com.fyber.inneractive.sdk.util.j0.a(str)) {
            DTExchangeNetworkBridge.webviewLoadUrl(this.b, "chrome://crash");
            return true;
        }
        if (str != null && str.startsWith("data:")) {
            return false;
        }
        com.fyber.inneractive.sdk.util.g0 g0VarG = g();
        if (a(str, g0VarG)) {
            return true;
        }
        a(new C0040h(this, str, g0VarG));
        return true;
    }

    public void a(boolean z) {
        IAlog.a("%sonWebViewVisibilityChanged called with: %s", new Object[]{IAlog.a(this), Boolean.valueOf(z)});
        k0 k0Var = this.g;
        if (k0Var != null) {
            k0Var.a(z);
        }
    }

    @Override // com.fyber.inneractive.sdk.web.InterfaceC0042j
    public void a() {
        k0 k0Var = this.g;
        if (k0Var != null) {
            k0Var.a();
        }
        b(true);
    }

    public final void a(InterfaceC0038f interfaceC0038f) {
        IAlog.e("IAWebViewController Web view click detected", new Object[0]);
        if (this.j) {
            IAlog.e("IAWebViewController Native click detected before web view request. Processing click", new Object[0]);
            interfaceC0038f.d();
            i();
            return;
        }
        if (this.k) {
            IAlog.e("IAWebViewController Native click was not detected yet. Caching click request and waiting", new Object[0]);
            RunnableC0036d runnableC0036d = this.m;
            if (runnableC0036d != null) {
                com.fyber.inneractive.sdk.util.r.b.removeCallbacks(runnableC0036d);
            }
            this.l = interfaceC0038f;
            if (this.m != null) {
                com.fyber.inneractive.sdk.util.r.b.postDelayed(this.m, IAConfigManager.O.u.b.a("click_timeout", 1000, 1000));
                return;
            }
            return;
        }
        RunnableC0036d runnableC0036d2 = this.m;
        if (runnableC0036d2 != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(runnableC0036d2);
        }
        this.l = null;
        interfaceC0038f.d();
    }
}
