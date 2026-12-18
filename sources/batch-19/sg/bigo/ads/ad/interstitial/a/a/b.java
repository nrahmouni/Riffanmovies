package sg.bigo.ads.ad.interstitial.a.a;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import sg.bigo.ads.ad.banner.g;
import sg.bigo.ads.ad.interstitial.s;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.common.i;
import sg.bigo.ads.common.utils.t;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.controller.landing.d;
import sg.bigo.ads.core.f.a.p;
import sg.bigo.ads.core.mraid.e;
import sg.bigo.ads.core.mraid.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class b implements sg.bigo.ads.ad.banner.b.b, sg.bigo.ads.ad.interstitial.a.b.b {

    @NonNull
    public final sg.bigo.ads.api.core.c a;
    public long e;
    public sg.bigo.ads.core.c.b f;
    public g g;
    public WebView h;
    public View i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f64j;
    public boolean k;

    @Nullable
    public final sg.bigo.ads.ad.interstitial.a.b.b.a n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f66o;
    private final String p;
    private final sg.bigo.ads.core.f.a.a.a q;

    @Nullable
    private final sg.bigo.ads.core.player.c r;

    @Nullable
    private final p s;

    @NonNull
    private final Ad t;
    private e u;
    public boolean b = false;
    public boolean c = false;
    public boolean d = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f65l = false;
    public final C0023b m = new C0023b((byte) 0);

    public final class a {
        private a() {
        }

        public /* synthetic */ a(b bVar, byte b) {
            this();
        }

        @JavascriptInterface
        public final void gameEnd(String str) {
            sg.bigo.ads.ad.interstitial.a.b.b.a aVar = b.this.n;
            if (aVar != null) {
                aVar.b();
            }
        }

        @JavascriptInterface
        public final void onBGNDomContentLoaded() {
            b bVar = b.this;
            bVar.k = true;
            sg.bigo.ads.ad.interstitial.a.b.b.a aVar = bVar.n;
            if (aVar != null) {
                aVar.c(bVar.a, SystemClock.elapsedRealtime() - b.this.e);
            }
        }

        @JavascriptInterface
        public final void onBGNLoaded() {
            b bVar = b.this;
            bVar.f64j = true;
            sg.bigo.ads.ad.interstitial.a.b.b.a aVar = bVar.n;
            if (aVar != null) {
                aVar.b(bVar.a, SystemClock.elapsedRealtime() - b.this.e);
            }
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.ad.interstitial.a.a.b$b, reason: collision with other inner class name */
    public static final class C0023b {
        private boolean a;
        private int b;
        private WeakReference<Activity> c;

        private C0023b() {
            this.a = false;
            this.b = -1;
        }

        public /* synthetic */ C0023b(byte b) {
            this();
        }

        private void b() {
            if (this.a) {
                int i = this.b;
                this.b = -1;
                if (i == 0 || i == 1) {
                    WeakReference<Activity> weakReference = this.c;
                    Activity activity = weakReference == null ? null : weakReference.get();
                    if (activity == null) {
                        return;
                    }
                    activity.setRequestedOrientation(i);
                }
            }
        }

        public final void a() {
            this.a = true;
            b();
        }

        public final void a(Activity activity, int i) {
            this.b = i;
            this.c = new WeakReference<>(activity);
            b();
        }
    }

    public b(@NonNull Ad ad, @NonNull sg.bigo.ads.api.core.c cVar, @Nullable sg.bigo.ads.core.player.c cVar2, @Nullable p pVar, @Nullable sg.bigo.ads.core.f.a.a.a aVar, @Nullable sg.bigo.ads.ad.interstitial.a.b.b.a aVar2) {
        this.q = aVar;
        String str = aVar == null ? null : aVar.b;
        this.p = str;
        this.r = cVar2;
        this.s = pVar;
        this.t = ad;
        this.a = cVar;
        this.n = aVar2;
        this.f66o = !TextUtils.isEmpty(str);
    }

    @Nullable
    public final View a() {
        return this.i;
    }

    public final void a(int i) {
        if (i == 1) {
            this.m.a();
            sg.bigo.ads.core.player.c cVar = this.r;
            if (cVar != null) {
                cVar.b();
            }
        }
    }

    public final void a(int i, int i2) {
        int i3;
        int i4;
        WebView webView = this.h;
        if (webView == null) {
            return;
        }
        Context context = webView.getContext();
        sg.bigo.ads.core.f.a.a.a aVar = this.q;
        int i5 = 0;
        if (aVar != null) {
            i4 = aVar.c;
            i3 = aVar.d;
        } else {
            i3 = 0;
            i4 = 0;
        }
        if (sg.bigo.ads.common.utils.e.a(context, i4) <= i && sg.bigo.ads.common.utils.e.a(context, i3) <= i2) {
            i5 = i4;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        if (i5 <= 0 || i3 <= 0) {
            layoutParams.width = i;
            layoutParams.height = i2;
        } else {
            layoutParams.gravity = 17;
            layoutParams.width = sg.bigo.ads.common.utils.e.a(context, i5);
            layoutParams.height = sg.bigo.ads.common.utils.e.a(context, i3);
        }
    }

    public final void a(Context context, String str, i iVar) {
        sg.bigo.ads.api.core.e eVarA;
        sg.bigo.ads.common.t.a.a(0, 3, "HtmlVastCompanion", "handle ad click.");
        sg.bigo.ads.ad.interstitial.a.b.b.a aVar = this.n;
        if (aVar == null || !aVar.c()) {
            str = null;
        }
        String str2 = str;
        if (this.a.f().c() == 0 || !(this.t instanceof sg.bigo.ads.ad.c)) {
            eVarA = sg.bigo.ads.ad.interstitial.a.a.a.a(context, this.t, this.a, str2, this.s, this.q);
            eVarA.g = 0;
        } else {
            Context context2 = this.i.getContext();
            Ad ad = this.t;
            d.a(context2, ad instanceof s ? ((s) ad).x : (sg.bigo.ads.ad.c) ad);
            eVarA = new sg.bigo.ads.api.core.e();
            eVarA.g = 1;
        }
        sg.bigo.ads.core.player.c cVar = this.r;
        if (cVar != null && !cVar.c()) {
            this.r.a();
        }
        g gVar = this.g;
        if (gVar != null) {
            gVar.a(iVar, eVarA);
        }
    }

    @SuppressLint({"AddJavascriptInterface"})
    public final boolean a(final Context context) {
        int i;
        int i2;
        byte b = 0;
        if (!this.f66o) {
            return false;
        }
        if (this.u == null) {
            try {
                this.u = new e(context, n.b);
            } catch (NoClassDefFoundError unused) {
                sg.bigo.ads.common.t.a.a(0, "HtmlVastCompanion", "Banner webview is not support");
            }
            e eVar = this.u;
            if (eVar == null) {
                return false;
            }
            eVar.g = new e.b() { // from class: sg.bigo.ads.ad.interstitial.a.a.b.1
                public final void a() {
                    b bVar = b.this;
                    bVar.c = true;
                    bVar.d = false;
                    bVar.f = sg.bigo.ads.core.c.c.a.a().a(b.this.h, new View[0]);
                    b bVar2 = b.this;
                    if (bVar2.b) {
                        if (bVar2.h != null) {
                            sg.bigo.ads.common.t.a.a(0, 3, "HtmlVastCompanion", "javascript:onViewImpression()");
                            bVar2.h.loadUrl("javascript:onViewImpression()");
                        }
                        sg.bigo.ads.core.c.b bVar3 = b.this.f;
                        if (bVar3 != null) {
                            bVar3.a();
                        }
                    }
                    sg.bigo.ads.ad.banner.b.b(b.this);
                    sg.bigo.ads.ad.interstitial.a.b.b.a aVar = b.this.n;
                    if (aVar != null) {
                        aVar.a();
                    }
                }

                public final void a(@NonNull String str, @Nullable i iVar) {
                    b.this.a(context, str, iVar);
                }

                public final boolean a(Activity activity, int i3) {
                    b.this.m.a(activity, i3);
                    return true;
                }

                public final void b() {
                    b bVar = b.this;
                    bVar.d = false;
                    bVar.f65l = true;
                    sg.bigo.ads.ad.banner.b.c(bVar);
                    b bVar2 = b.this;
                    sg.bigo.ads.ad.interstitial.a.b.b.a aVar = bVar2.n;
                    if (aVar != null) {
                        aVar.a(bVar2.a, SystemClock.elapsedRealtime() - b.this.e);
                    }
                }

                public final boolean b(Activity activity, int i3) {
                    b.this.m.a(activity, i3);
                    return true;
                }

                public final void c() {
                    sg.bigo.ads.common.t.a.a(0, "HtmlVastCompanion", "onRenderProcessGone");
                }

                public final void d() {
                    sg.bigo.ads.common.t.a.a(0, 3, "HtmlVastCompanion", "onExpand");
                }

                public final void e() {
                    sg.bigo.ads.common.t.a.a(0, 3, "HtmlVastCompanion", "onResize");
                }

                public final void f() {
                    g gVar = b.this.g;
                    if (gVar != null) {
                        gVar.a();
                    }
                }

                public final void g() {
                    g gVar = b.this.g;
                    if (gVar != null) {
                        gVar.a();
                    }
                }
            };
            String str = (sg.bigo.ads.core.c.c.a.a().c(this.p) + "\n<script>document.addEventListener('DOMContentLoaded',function(){BGN_PLAYABLE.onBGNDomContentLoaded()});\nwindow.addEventListener('load',function(){BGN_PLAYABLE.onBGNLoaded()});</script>") + "\n<script type=\"text/javascript\">\n    document.body.style.margin = '0px';\n</script>";
            this.e = SystemClock.elapsedRealtime();
            sg.bigo.ads.ad.interstitial.a.b.b.a aVar = this.n;
            if (aVar != null) {
                aVar.a(this.a);
            }
            this.u.a(str, new e.d() { // from class: sg.bigo.ads.ad.interstitial.a.a.b.2
                public final void a() {
                    sg.bigo.ads.common.t.a.a(0, 3, "HtmlVastCompanion", "onReady");
                }
            });
            this.d = true;
            t.a();
        }
        sg.bigo.ads.core.mraid.c.c cVarB = this.u.b();
        this.h = cVarB;
        if (cVarB != null) {
            cVarB.setOverScrollMode(2);
            this.h.setHorizontalScrollBarEnabled(false);
            this.h.setHorizontalScrollbarOverlay(false);
            this.h.setVerticalScrollBarEnabled(false);
            this.h.setVerticalScrollbarOverlay(false);
            this.h.getSettings().setSupportZoom(false);
            this.h.setBackgroundColor(-1);
            sg.bigo.ads.core.f.a.a.a aVar2 = this.q;
            if (aVar2 != null) {
                i2 = aVar2.c;
                i = aVar2.d;
            } else {
                i = 0;
                i2 = 0;
            }
            WebView webView = this.h;
            if (webView != null) {
                Object parent = webView.getParent();
                if (parent instanceof FrameLayout) {
                    this.i = (View) parent;
                    sg.bigo.ads.ad.banner.b.a(this);
                    Context context2 = webView.getContext();
                    int i3 = context2.getResources().getDisplayMetrics().widthPixels;
                    int iC = sg.bigo.ads.common.utils.e.c(context2);
                    if (sg.bigo.ads.common.utils.e.a(context2, i2) > i3 || sg.bigo.ads.common.utils.e.a(context2, i) > iC) {
                        i2 = 0;
                    }
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) webView.getLayoutParams();
                    if (i2 <= 0 || i <= 0) {
                        layoutParams.width = -1;
                        layoutParams.height = -1;
                    } else {
                        layoutParams.gravity = 17;
                        layoutParams.width = sg.bigo.ads.common.utils.e.a(context2, i2);
                        layoutParams.height = sg.bigo.ads.common.utils.e.a(context2, i);
                    }
                }
            }
            this.h.addJavascriptInterface(new a(this, b), "BGN_PLAYABLE");
        }
        return true;
    }

    public final boolean b() {
        if (this.f66o) {
            return this.c;
        }
        return false;
    }

    public final void c() {
        sg.bigo.ads.common.t.a.a(0, 3, "HtmlVastCompanion", "resume");
        e eVar = this.u;
        if (eVar != null) {
            eVar.d();
        }
    }

    public final void d() {
        sg.bigo.ads.common.t.a.a(0, 3, "HtmlVastCompanion", "pause");
        e eVar = this.u;
        if (eVar != null) {
            eVar.a(false);
        }
    }

    public final void e() {
        sg.bigo.ads.common.t.a.a(0, 3, "HtmlVastCompanion", "release");
        sg.bigo.ads.ad.banner.b.h(this);
        sg.bigo.ads.core.c.b bVar = this.f;
        if (bVar != null) {
            bVar.b();
        }
        e eVar = this.u;
        if (eVar != null) {
            eVar.e();
            this.u = null;
        }
        WebView webView = this.h;
        if (webView != null) {
            u.b(webView);
            this.h = null;
        }
        this.g = null;
    }

    public final void f() {
        sg.bigo.ads.ad.interstitial.a.b.b.a aVar;
        if (this.f64j || this.k || this.f65l || (aVar = this.n) == null || this.e <= 0) {
            return;
        }
        aVar.d(this.a, SystemClock.elapsedRealtime() - this.e);
    }
}
