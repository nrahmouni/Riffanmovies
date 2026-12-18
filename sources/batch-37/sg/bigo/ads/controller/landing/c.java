package sg.bigo.ads.controller.landing;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.text.TextUtils;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.annotation.CallSuper;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import sg.bigo.ads.api.b.f;
import sg.bigo.ads.api.core.BaseAdActivityImpl;
import sg.bigo.ads.api.core.e;
import sg.bigo.ads.common.u.g;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.r;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.core.landing.WebViewActivityImpl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class c extends WebViewActivityImpl implements f {
    private final ValueCallback<Boolean> E;
    private final int a;
    private String b;
    private long c;
    private int d;
    private int e;
    private boolean f;
    private final int g;
    private final long h;

    @Nullable
    private sg.bigo.ads.controller.landing.a i;
    private boolean j;
    private final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<f.a> f46l;
    private int m;

    @IntRange(from = 0, to = 100)
    private int n;
    private int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f47p;

    @Nullable
    private WebHistoryItem q;
    private boolean r;

    @Nullable
    public sg.bigo.ads.ad.c<?, ?> s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public sg.bigo.ads.api.core.c f48t;
    public boolean u;
    public int v;
    public boolean w;

    public static class a implements f.a {
        private final int a;
        private final long b;

        private a(int i, long j) {
            this.a = i;
            this.b = System.currentTimeMillis() - j;
        }

        public /* synthetic */ a(int i, long j, byte b) {
            this(i, j);
        }

        public final int a() {
            return this.a;
        }

        public final long b() {
            return this.b;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x008f. Please report as an issue. */
    public c(@NonNull Activity activity) {
        int intExtra;
        int i;
        super(activity);
        this.a = 300;
        this.c = -1L;
        this.d = 0;
        this.f = false;
        this.f46l = new ArrayList();
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.w = false;
        this.E = new ValueCallback<Boolean>() { // from class: sg.bigo.ads.controller.landing.c.1
            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(Boolean bool) {
                Boolean bool2 = bool;
                if (((WebViewActivityImpl) c.this).z != null) {
                    if (bool2 == null || !bool2.booleanValue()) {
                        ViewParent parent = ((WebViewActivityImpl) c.this).z.getParent();
                        if (parent instanceof ViewGroup) {
                            TransitionSet transitionSet = new TransitionSet();
                            transitionSet.addTransition(new Fade(1));
                            transitionSet.setDuration(300L);
                            TransitionManager.beginDelayedTransition((ViewGroup) parent, transitionSet);
                        }
                    }
                    ((WebViewActivityImpl) c.this).z.setEnabled(true);
                    ((WebViewActivityImpl) c.this).z.setVisibility(0);
                }
            }
        };
        Intent intent = ((BaseAdActivityImpl) this).I.getIntent();
        int i2 = -1;
        if (intent != null) {
            int intExtra2 = intent.getIntExtra("ad_identifier", -1);
            this.k = intent.getIntExtra("land_way", -1);
            intExtra = intent.getIntExtra("webview_force_time", -1);
            i2 = intExtra2;
        } else {
            this.k = -1;
            intExtra = -1;
        }
        sg.bigo.ads.ad.c<?, ?> cVarB = d.b(i2);
        this.s = cVarB;
        if (cVarB != null) {
            this.f48t = cVarB.f();
            this.g = this.s.q();
            this.h = this.s.r();
            this.i = this.s.l;
            this.b = this.f48t.N().e();
            this.e = this.f48t.d().f();
        } else {
            this.g = 0;
            this.h = System.currentTimeMillis();
        }
        switch (intExtra) {
            case -1:
                this.r = false;
                this.u = false;
                this.v = 0;
                break;
            case 0:
            default:
                this.r = true;
                this.u = false;
                this.v = 0;
                break;
            case 1:
            case 2:
            case 3:
            case 4:
                this.r = false;
                this.u = true;
                i = intExtra + 1;
                this.v = i;
                break;
            case 5:
            case 6:
            case 7:
            case 8:
                this.r = true;
                this.u = false;
                i = intExtra - 3;
                this.v = i;
                break;
        }
        this.f47p = a(activity);
    }

    private static String a(Activity activity) {
        try {
            String packageName = activity.getPackageName();
            String str = activity.getPackageManager().getActivityInfo(activity.getComponentName(), 0).taskAffinity;
            if (TextUtils.equals(packageName, str)) {
                return null;
            }
            return str;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
        }
    }

    private void c(int i) {
        a aVar = new a(i, this.h, (byte) 0);
        this.f46l.add(0, aVar);
        sg.bigo.ads.api.core.c cVar = this.f48t;
        if (cVar != null) {
            sg.bigo.ads.core.d.b.a(this, aVar, cVar, this.s, this.f47p);
        }
    }

    public final void D() {
        super.D();
        sg.bigo.ads.controller.landing.a aVar = this.i;
        if (aVar != null) {
            aVar.d = false;
            this.i = null;
        }
    }

    public final void N() {
        this.c = SystemClock.elapsedRealtime();
        c(1);
        super.N();
    }

    @CallSuper
    public void X() {
        super.X();
        if (this.s != null) {
            d.a();
            this.s = null;
        }
    }

    public void a(int i) {
        super.a(i);
        this.n = Math.max(this.n, i);
    }

    public final void a(int i, String str, String str2) {
        super.a(i, str, str2);
        if (this.f) {
            return;
        }
        c(6);
    }

    public void a(String str) {
        super.a(str);
        if (!this.f) {
            this.n = 100;
            c(5);
            if (this.u) {
                w();
            }
        }
        this.f = true;
    }

    public void a(String str, boolean z) {
        super.a(str, z);
        if (z) {
            c(4);
        }
        int i = this.d;
        if (i == 0) {
            ((WebViewActivityImpl) this).C = str;
        }
        this.d = i + 1;
    }

    public final void a(@NonNull e eVar) {
        sg.bigo.ads.api.core.c cVar = this.f48t;
        if (cVar != null) {
            sg.bigo.ads.core.d.b.a(cVar, 2, eVar, this.s);
        }
    }

    public void b() {
        super.b();
        if (this.r || this.u) {
            q();
        }
    }

    public final void c(String str) {
        super.c(str);
        this.o++;
        this.m = !URLUtil.isNetworkUrl(str) ? 1 : 0;
    }

    public final String d(String str) {
        sg.bigo.ads.api.core.c cVar = this.f48t;
        return cVar != null ? sg.bigo.ads.core.landing.a.a(cVar.N().h(), this.f48t.N().i(), str) : super.d(str);
    }

    public void d() {
        super.d();
        if (this.r) {
            w();
        }
    }

    public final void d(int i) {
        if (u()) {
            return;
        }
        super.d(i);
    }

    public final void e(int i) {
        super.e(i);
        String str = this.b;
        if (!TextUtils.isEmpty(str)) {
            sg.bigo.ads.common.u.b.a aVar = new sg.bigo.ads.common.u.b.a(sg.bigo.ads.common.y.a.a(), new sg.bigo.ads.common.u.b.d(str), ((BaseAdActivityImpl) this).I);
            ((sg.bigo.ads.common.u.b.c) aVar).k = sg.bigo.ads.common.u.a.e.a();
            g.a(aVar, null);
        }
        if (this.f48t != null) {
            sg.bigo.ads.core.d.b.a(this, this.f46l.isEmpty() ? null : this.f46l.get(0), System.currentTimeMillis() - this.h, this.d, this.f48t, this.s, this.f47p);
        }
    }

    public final void g(boolean z) {
        if (z) {
            ao();
        }
    }

    public int h() {
        return 0;
    }

    public final String i() {
        return ((WebViewActivityImpl) this).C;
    }

    public final int j() {
        return this.m;
    }

    public final int k() {
        return this.o;
    }

    public final int l() {
        return this.n;
    }

    public final boolean m() {
        sg.bigo.ads.controller.landing.a aVar = this.i;
        return aVar != null && aVar.d;
    }

    public final int n() {
        return this.g;
    }

    public final int o() {
        return this.k;
    }

    @Nullable
    public final Map<String, String> p() {
        return null;
    }

    public final void q() {
        ImageView imageView = ((WebViewActivityImpl) this).z;
        if (imageView != null) {
            imageView.setVisibility(4);
            ((WebViewActivityImpl) this).z.setEnabled(false);
        }
    }

    @Nullable
    public final WebView r() {
        sg.bigo.ads.core.h.e eVar;
        sg.bigo.ads.controller.landing.a aVar = this.i;
        sg.bigo.ads.core.h.e eVar2 = null;
        if (aVar != null && aVar.b() && (eVar = aVar.f) != null) {
            u.b(eVar);
            sg.bigo.ads.core.h.e eVar3 = aVar.f;
            aVar.f = null;
            eVar2 = eVar3;
        }
        if (eVar2 == null) {
            return super.r();
        }
        this.j = true;
        return eVar2;
    }

    public final void s() {
        c(2);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006f */
    public final void t() {
        sg.bigo.ads.api.core.c cVar;
        if (((WebViewActivityImpl) this).B == null) {
            return;
        }
        sg.bigo.ads.controller.landing.a aVar = this.i;
        if (aVar == null) {
            cVar = this.f48t;
            if (cVar != null) {
                ((WebViewActivityImpl) this).C = sg.bigo.ads.core.landing.a.a(cVar.N().h(), this.f48t.N().i(), ((WebViewActivityImpl) this).C);
            }
            super.t();
        } else if (aVar.c != 2 || q.a(aVar.e)) {
            int i = this.i.c;
            if (i == 3 && this.j) {
                ((WebViewActivityImpl) this).D = SystemClock.elapsedRealtime();
                b(((WebViewActivityImpl) this).B.getTitle());
                if (this.i.d) {
                    ProgressBar progressBar = ((WebViewActivityImpl) this).y;
                    if (progressBar != null) {
                        progressBar.setAlpha(0.0f);
                    }
                    a(((WebViewActivityImpl) this).C);
                    return;
                }
                return;
            }
            if (i == 4 && this.j) {
                this.q = ((WebViewActivityImpl) this).B.copyBackForwardList().getCurrentItem();
            }
            cVar = this.f48t;
            if (cVar != null) {
                ((WebViewActivityImpl) this).C = sg.bigo.ads.core.landing.a.a(cVar.N().h(), this.f48t.N().i(), ((WebViewActivityImpl) this).C);
            }
            super.t();
        } else {
            ((WebViewActivityImpl) this).B.loadDataWithBaseURL(((WebViewActivityImpl) this).C, this.i.e, "text/html", "UTF-8", null);
        }
        c(3);
    }

    public final boolean u() {
        int i;
        if (this.r || this.u) {
            ImageView imageView = ((WebViewActivityImpl) this).z;
            return (imageView == null || imageView.isEnabled()) ? false : true;
        }
        if (!this.f && (i = this.e) > 0 && i <= 10000) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.c;
            if (jElapsedRealtime > 0 && jElapsedRealtime < i) {
                return true;
            }
        }
        return false;
    }

    public final boolean v() {
        WebView webView = ((WebViewActivityImpl) this).B;
        if (webView == null) {
            return false;
        }
        if (this.q != null) {
            WebBackForwardList webBackForwardListCopyBackForwardList = webView.copyBackForwardList();
            int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex();
            if (currentIndex <= 0) {
                return super.v();
            }
            WebHistoryItem itemAtIndex = webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex - 1);
            if (itemAtIndex != null) {
                return (TextUtils.equals(this.q.getOriginalUrl(), itemAtIndex.getOriginalUrl()) || TextUtils.equals(this.q.getUrl(), itemAtIndex.getUrl())) ? false : true;
            }
        }
        return super.v();
    }

    public final void w() {
        if (this.v <= 0) {
            this.E.onReceiveValue(Boolean.TRUE);
            return;
        }
        WebView webView = ((WebViewActivityImpl) this).B;
        if (webView != null) {
            webView.postDelayed(new Runnable() { // from class: sg.bigo.ads.controller.landing.c.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (c.this.E != null) {
                        c.this.E.onReceiveValue(Boolean.FALSE);
                    }
                }
            }, r.a.a(this.v));
        }
    }
}
