package sg.bigo.ads.ad.splash;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.ValueCallback;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import okhttp3.HttpUrl;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;
import sg.bigo.ads.ad.interstitial.v;
import sg.bigo.ads.ad.interstitial.w;
import sg.bigo.ads.ad.splash.a.d;
import sg.bigo.ads.ad.splash.a.e;
import sg.bigo.ads.ad.splash.a.f;
import sg.bigo.ads.ad.splash.a.h;
import sg.bigo.ads.ad.splash.a.j;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.SplashAd;
import sg.bigo.ads.api.SplashAdInteractionListener;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.api.a.m;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.api.core.p;
import sg.bigo.ads.common.utils.n;
import sg.bigo.ads.common.utils.u;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b extends sg.bigo.ads.ad.c<SplashAd, sg.bigo.ads.core.a.a> implements SplashAd {
    public final g A;
    private h B;
    private sg.bigo.ads.ad.splash.a.a C;
    private long D;

    @NonNull
    private final m E;
    private ViewGroup F;
    private AdCountDownButton G;
    private n H;
    private Runnable I;
    private Runnable J;
    private Runnable K;
    private Runnable L;
    private n M;
    private long W;
    private long X;
    public sg.bigo.ads.ad.splash.a.g v;

    @NonNull
    public final sg.bigo.ads.ad.b.c w;
    public boolean x;

    @NonNull
    public final c y;

    @Nullable
    public final m z;

    public b(@NonNull sg.bigo.ads.ad.b.c cVar, g gVar, @NonNull m mVar, @Nullable m mVar2) {
        h bVar;
        super(gVar);
        this.x = false;
        this.W = 0L;
        this.X = 0L;
        this.E = mVar;
        this.z = mVar2;
        this.A = gVar;
        a((sg.bigo.ads.api.b.a) cVar);
        this.w = cVar;
        c cVar2 = new c() { // from class: sg.bigo.ads.ad.splash.b.1
            public final void onAdClicked() {
                super.onAdClicked();
                if (b.this.B != null) {
                    b.this.B.b();
                }
            }

            public final void onAdFinished() {
                super.onAdFinished();
            }

            public final void onAdImpression() {
                super.onAdImpression();
                b.this.D = SystemClock.elapsedRealtime();
                if (b.this.B != null) {
                    b.this.B.a();
                }
                b.this.x();
            }
        };
        this.y = cVar2;
        cVar.setAdInteractionListener(cVar2);
        int iAs = gVar.a.as();
        int iA = mVar2 != null ? mVar2.a("video_play_page.interactive_method", 0) : 0;
        if (1 == iAs && iA != 0) {
            bVar = new d(gVar, mVar, mVar2, this);
        } else if (mVar2 == null || a.b(mVar) || a.b()) {
            bVar = new sg.bigo.ads.ad.splash.a.b(gVar, mVar, mVar2, this);
        } else {
            int iA2 = mVar2.a("video_play_page.ad_component_layout");
            bVar = iA2 != 3 ? (iA2 == 4 || iA2 == 5) ? new f(iA2, gVar, mVar, mVar2, this) : new sg.bigo.ads.ad.splash.a.b(gVar, mVar, mVar2, this) : new e(gVar, mVar, mVar2, this);
        }
        this.B = bVar;
    }

    private boolean F() {
        return f().aR() && P();
    }

    private void G() {
        ViewGroup viewGroup;
        if (this.z == null || !C()) {
            return;
        }
        if (this.C == null && (viewGroup = this.F) != null) {
            this.C = new sg.bigo.ads.ad.splash.a.a(viewGroup, this, this.z);
        }
        int iA = this.z.a("endpage.endpage_timing", 0);
        if (iA >= 3) {
            int i = 3000;
            if (iA == 4) {
                i = 5000;
            } else if (iA == 5) {
                i = 10000;
            }
            if (this.M == null && !H()) {
                this.M = new n(i) { // from class: sg.bigo.ads.ad.splash.b.10
                    public final void a() {
                        b bVar = b.this;
                        if (bVar.h || bVar.H()) {
                            return;
                        }
                        sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.splash.b.10.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                b.this.a(8, 12);
                            }
                        });
                    }

                    public final void a(long j2) {
                    }
                };
            }
            this.M.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean H() {
        sg.bigo.ads.ad.splash.a.a aVar = this.C;
        return aVar != null && aVar.c == sg.bigo.ads.ad.splash.a.c.a.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        sg.bigo.ads.ad.splash.a.g gVar = this.v;
        if (gVar != null) {
            gVar.a(this.L);
            sg.bigo.ads.common.n.d.a(this.K);
            this.v.c();
            this.v = null;
            this.L = null;
            this.K = null;
        }
    }

    private void N() {
        int iA;
        AdCountDownButton adCountDownButton = this.G;
        if (adCountDownButton == null) {
            return;
        }
        adCountDownButton.d();
        m mVar = this.z;
        if (mVar == null || (iA = mVar.a("endpage.close_click_seconds", 0)) <= 0) {
            return;
        }
        this.G.clearAnimation();
        this.G.setVisibility(4);
        if (this.J == null) {
            this.J = new Runnable() { // from class: sg.bigo.ads.ad.splash.b.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (b.this.A() || b.this.G.getVisibility() == 0) {
                        return;
                    }
                    b.this.G.setVisibility(0);
                    sg.bigo.ads.ad.interstitial.c.b(b.this.G);
                }
            };
        }
        sg.bigo.ads.common.n.d.a(2, this.J, ((long) iA) * 1000);
    }

    private boolean O() {
        m mVar = this.z;
        return (mVar == null || 1 != mVar.a("video_play_page.is_auto_close", 0) || P()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean P() {
        m mVar = this.z;
        return mVar != null && 6 == mVar.a("video_play_page.ad_component_layout", 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Q() {
        m mVar;
        return C() && (mVar = this.z) != null && 2 == mVar.a("endpage.ad_component_layout", 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.app.Activity] */
    private void a(Activity activity, boolean z) {
        sg.bigo.ads.api.a.h hVar;
        if (F()) {
            this.B = new j(this.A, this.E, this.z, this);
        }
        a(activity == 0, z);
        if (activity != 0) {
            this.w.b(activity);
        }
        this.w.d(1);
        this.w.a(true);
        sg.bigo.ads.core.d.b.a(f());
        if (activity != 0) {
            a(1);
        }
        if (activity == 0 && (hVar = i.a) != null && hVar.n().a(16)) {
            activity = sg.bigo.ads.common.f.b.b();
            a(2);
        }
        if (activity == 0) {
            activity = this.b.e;
        }
        if (activity != 0) {
            int iA = ((sg.bigo.ads.api.b.a) this).R.a();
            ((sg.bigo.ads.api.b.a) this).S = iA;
            sg.bigo.ads.api.b.a aVar = ((sg.bigo.ads.api.b.a) this).T;
            if (aVar != null) {
                aVar.c(iA);
            }
            AdSplashActivity.a(activity, this);
        }
    }

    public static /* synthetic */ void a(b bVar, ViewGroup viewGroup) {
        sg.bigo.ads.ad.splash.a.g gVar;
        View viewFindViewById;
        sg.bigo.ads.ad.splash.a.a aVar = bVar.C;
        if (aVar != null && (viewFindViewById = aVar.b.findViewById(R.id.layout_playable_loading)) != null && viewFindViewById.getVisibility() == 0) {
            viewFindViewById.setVisibility(4);
        }
        if (!bVar.Q() || (gVar = bVar.v) == null || !gVar.e() || bVar.v.d) {
            return;
        }
        sg.bigo.ads.ad.splash.a.a aVar2 = bVar.C;
        if (aVar2 != null) {
            aVar2.a(false, viewGroup, -1);
        }
        sg.bigo.ads.ad.splash.a.g gVar2 = bVar.v;
        gVar2.e = 2;
        gVar2.a(true, viewGroup, 14);
    }

    public static /* synthetic */ void a(b bVar, boolean z) {
        h hVar = bVar.B;
        if (hVar != null) {
            hVar.a(z);
        }
        sg.bigo.ads.ad.splash.a.a aVar = bVar.C;
        if (aVar != null) {
            aVar.a(z);
        }
        sg.bigo.ads.ad.splash.a.g gVar = bVar.v;
        if (gVar != null) {
            gVar.a(z);
        }
        if (!z) {
            n nVar = bVar.M;
            if (nVar != null) {
                nVar.d();
                return;
            }
            return;
        }
        n nVar2 = bVar.M;
        if (nVar2 == null || !nVar2.e()) {
            return;
        }
        bVar.M.c();
    }

    private void b(@NonNull final ViewGroup viewGroup) {
        ImageView imageView = new ImageView(viewGroup.getContext());
        imageView.setTag("adview_background_main_tag");
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        u.a(imageView, viewGroup, null, 0);
        m mVar = this.z;
        if (mVar != null && 5 != mVar.a("video_play_page.background_colour")) {
            a.a(this.z.a("video_play_page.background_colour"), this.w, viewGroup);
            return;
        }
        v vVar = new v() { // from class: sg.bigo.ads.ad.splash.b.3
            public final void a() {
                final Bitmap bitmap = sg.bigo.ads.ad.splash.a.b.j;
                if (b.this.h || bitmap == null) {
                    return;
                }
                sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.splash.b.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        View viewFindViewWithTag = viewGroup.findViewWithTag("adview_background_main_tag");
                        final ImageView imageView2 = null;
                        if (viewFindViewWithTag instanceof ImageView) {
                            imageView2 = (ImageView) viewFindViewWithTag;
                        } else {
                            Context context = viewGroup.getContext();
                            if (context != null) {
                                ImageView imageView3 = new ImageView(context);
                                imageView3.setTag("adview_background_main_tag");
                                imageView3.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                                u.a(imageView3, viewGroup, null, 0);
                                imageView2 = imageView3;
                            }
                        }
                        if (imageView2 != null) {
                            imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            sg.bigo.ads.common.utils.d.a(imageView2.getContext(), bitmap, new ValueCallback<Bitmap>() { // from class: sg.bigo.ads.ad.splash.b.3.1.1
                                @Override // android.webkit.ValueCallback
                                public final /* synthetic */ void onReceiveValue(Bitmap bitmap2) {
                                    Bitmap bitmap3 = bitmap2;
                                    if (bitmap3 != null) {
                                        imageView2.setImageBitmap(bitmap3);
                                    }
                                }
                            });
                        }
                    }
                });
            }
        };
        h hVar = this.B;
        if (hVar != null) {
            hVar.a(vVar);
        }
    }

    public final boolean A() {
        ViewGroup viewGroup;
        if (!O() || (viewGroup = this.F) == null || !(viewGroup.getContext() instanceof AdSplashActivity)) {
            return false;
        }
        d(9);
        return true;
    }

    public final boolean C() {
        m mVar;
        if (a.b() || (mVar = this.z) == null || mVar.a("endpage.endpage_timing", 0) <= 0) {
            return false;
        }
        return !O() || this.z.a("endpage.close_click_seconds", 0) > 0;
    }

    @Override // sg.bigo.ads.ad.c
    @NonNull
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final sg.bigo.ads.core.a.a f() {
        return (sg.bigo.ads.core.a.a) this.w.f();
    }

    public final void E() {
        sg.bigo.ads.ad.interstitial.a.b bVar;
        sg.bigo.ads.ad.splash.a.g gVar = this.v;
        if (gVar == null || gVar.a != sg.bigo.ads.ad.splash.a.c.a.b) {
            this.w.a(8, 22);
            return;
        }
        Context context = this.b.e;
        if (gVar.f && (bVar = gVar.b) != null) {
            bVar.f.a(context, null, null);
            return;
        }
        sg.bigo.ads.ad.interstitial.a.a aVar = gVar.c;
        if (aVar != null) {
            sg.bigo.ads.ad.interstitial.a.b.a aVar2 = aVar.b;
            if (aVar2 instanceof sg.bigo.ads.ad.interstitial.a.a.b) {
                ((sg.bigo.ads.ad.interstitial.a.a.b) aVar2).a(context, null, null);
            } else if (aVar2 instanceof sg.bigo.ads.ad.interstitial.a.a.c) {
                ((sg.bigo.ads.ad.interstitial.a.a.c) aVar2).a(context, null);
            }
        }
    }

    public final void a(int i) {
        super.a(i);
        this.w.a(i);
    }

    public final void a(int i, int i2) {
        sg.bigo.ads.ad.splash.a.g gVar;
        sg.bigo.ads.ad.splash.a.g gVar2;
        final ViewGroup viewGroup = this.F;
        h hVar = this.B;
        if (hVar == null || viewGroup == null) {
            return;
        }
        if (this.C != null && hVar.d() == sg.bigo.ads.ad.splash.a.c.a.b) {
            this.B.a(false, viewGroup, -1);
        }
        if (Q() && (gVar2 = this.v) != null && gVar2.e()) {
            sg.bigo.ads.ad.splash.a.g gVar3 = this.v;
            if (!gVar3.d) {
                gVar3.e = 2;
                gVar3.a(true, viewGroup, i2);
                N();
                return;
            }
        }
        sg.bigo.ads.ad.splash.a.a aVar = this.C;
        if (aVar == null || aVar.c != sg.bigo.ads.ad.splash.a.c.a.c || ((gVar = this.v) != null && gVar.e == 2)) {
            d(i);
            return;
        }
        aVar.a(true, viewGroup, i2);
        N();
        if (this.v == null || !i.a.p().a()) {
            M();
            return;
        }
        sg.bigo.ads.ad.splash.a.g gVar4 = this.v;
        Runnable runnable = this.L;
        if (runnable == null) {
            runnable = new Runnable() { // from class: sg.bigo.ads.ad.splash.b.11
                @Override // java.lang.Runnable
                public final void run() {
                    b bVar = b.this;
                    if (bVar.h) {
                        return;
                    }
                    sg.bigo.ads.common.n.d.a(bVar.K);
                    if (b.this.v != null) {
                        b.this.v.a(this);
                    }
                    sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.splash.b.11.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                            b.a(b.this, viewGroup);
                        }
                    });
                }
            };
            this.L = runnable;
        }
        sg.bigo.ads.ad.interstitial.a.b bVar = gVar4.b;
        if (bVar != null) {
            bVar.c = runnable;
        }
        int iB = i.a.p().b();
        if (iB > 0) {
            Runnable runnable2 = this.K;
            if (runnable2 == null) {
                runnable2 = new Runnable() { // from class: sg.bigo.ads.ad.splash.b.12
                    @Override // java.lang.Runnable
                    public final void run() {
                        b bVar2 = b.this;
                        if (bVar2.h) {
                            return;
                        }
                        bVar2.M();
                        b.a(b.this, viewGroup);
                    }
                };
                this.K = runnable2;
            }
            sg.bigo.ads.common.n.d.a(2, runnable2, ((long) iB) * 1000);
        }
    }

    public final void a(@NonNull ViewGroup viewGroup) {
        sg.bigo.ads.ad.splash.a.g gVar;
        String str;
        if (this.B != null) {
            g gVar2 = this.A;
            if (gVar2 != null) {
                sg.bigo.ads.core.d.b.a(gVar2.a, this);
            }
            if (isExpired()) {
                str = "The ad is expired.";
            } else {
                if (!this.h) {
                    ViewGroup viewGroup2 = (ViewGroup) sg.bigo.ads.common.utils.a.a(viewGroup.getContext(), R.layout.bigo_ad_splash_style_root, null, false);
                    u.a(viewGroup2, viewGroup, new ViewGroup.LayoutParams(-1, -1), -1);
                    ViewGroup viewGroup3 = (ViewGroup) viewGroup2.findViewById(R.id.bigo_ad_splash_ad_container);
                    this.F = viewGroup3;
                    this.G = (AdCountDownButton) viewGroup2.findViewById(R.id.bigo_ad_splash_btn_skip);
                    b(viewGroup3);
                    if (P() && (gVar = this.v) != null && gVar.e()) {
                        sg.bigo.ads.ad.splash.a.g gVar3 = this.v;
                        gVar3.e = 1;
                        gVar3.a(true, viewGroup3, 11);
                    } else {
                        this.B.a(true, viewGroup3, -1);
                    }
                    G();
                    return;
                }
                str = "The ad is destroyed.";
            }
            b(2000, 1, str);
        }
    }

    @Override // sg.bigo.ads.ad.c
    public final void a(@NonNull final sg.bigo.ads.api.b.d.a<SplashAd> aVar) {
        super.a(aVar);
        m mVar = this.z;
        if (mVar != null && mVar.a("video_play_page.background_colour") == 4) {
            this.w.b(true);
        }
        this.w.a(new sg.bigo.ads.api.b.d.a<NativeAd>() { // from class: sg.bigo.ads.ad.splash.b.4
            public final /* synthetic */ void a(Ad ad) {
                b bVar = b.this;
                if (bVar.e || bVar.f) {
                    return;
                }
                aVar.a(bVar);
                sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.splash.b.4.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if ((b.this.P() || b.this.Q()) && b.this.v == null) {
                            b bVar2 = b.this;
                            m unused = bVar2.E;
                            m unused2 = b.this.z;
                            b bVar3 = b.this;
                            bVar2.v = new sg.bigo.ads.ad.splash.a.g(bVar3, bVar3.A.b, b.this.A.a);
                        }
                    }
                });
            }

            public final /* synthetic */ void a(Ad ad, int i, int i2, String str) {
                b bVar = b.this;
                if (bVar.e || bVar.f) {
                    return;
                }
                if (i == 1006) {
                    sg.bigo.ads.controller.c.a.a(bVar.A == null ? HttpUrl.FRAGMENT_ENCODE_SET : b.this.A.b.l());
                }
                aVar.a(b.this, i, i2, str);
            }

            public final /* synthetic */ void a(Ad ad, boolean z, int i, int i2, String str, boolean z2) {
                NativeAd nativeAd = (NativeAd) ad;
                b bVar = b.this;
                if (bVar.e || bVar.f || !(nativeAd instanceof sg.bigo.ads.ad.b.d)) {
                    return;
                }
                if (((sg.bigo.ads.core.a.a) ((sg.bigo.ads.ad.b.d) nativeAd).f()).bg() != null || z) {
                    aVar.a(b.this);
                } else {
                    aVar.a(b.this, i, i2, str);
                }
            }
        });
    }

    public final void a(boolean z, boolean z2) {
        super.a(z, z2);
        this.w.a(z, z2);
    }

    @Override // sg.bigo.ads.ad.c
    @NonNull
    public final <ValueType> ValueType b(String str, ValueType valuetype) {
        return (ValueType) this.w.b(str, valuetype);
    }

    public final p c_() {
        sg.bigo.ads.ad.b.c cVar = this.w;
        return cVar != null ? cVar.c_() : ((sg.bigo.ads.api.b.a) this).V;
    }

    public final void d(int i) {
        this.y.onAdSkipped();
        if (this.A != null) {
            this.W += SystemClock.elapsedRealtime() - this.X;
            sg.bigo.ads.core.d.b.a(this.A.a, i, this.D > 0 ? SystemClock.elapsedRealtime() - this.D : 0L, this.W, this);
        }
    }

    @Override // sg.bigo.ads.ad.c
    public final void destroyInMainThread() {
        a.b = false;
        a.a = false;
        super.destroyInMainThread();
        this.w.destroy();
        n nVar = this.M;
        if (nVar != null) {
            nVar.b();
            this.M = null;
        }
        Runnable runnable = this.I;
        if (runnable != null) {
            sg.bigo.ads.common.n.d.b(runnable);
            this.I = null;
        }
        Runnable runnable2 = this.J;
        if (runnable2 != null) {
            sg.bigo.ads.common.n.d.a(runnable2);
            this.J = null;
        }
        h hVar = this.B;
        if (hVar != null) {
            hVar.c();
            this.B = null;
        }
        sg.bigo.ads.ad.splash.a.a aVar = this.C;
        if (aVar != null) {
            aVar.c();
            this.C = null;
        }
        a.a();
        M();
        this.F = null;
    }

    @Override // sg.bigo.ads.api.Ad
    @Nullable
    public final String getCreativeId() {
        return this.w.getCreativeId();
    }

    @Override // sg.bigo.ads.ad.c, sg.bigo.ads.api.Ad
    @Nullable
    public final String getExtraInfo(String str) {
        return null;
    }

    public final SplashAd.Style getStyle() {
        return a.c(this.E);
    }

    @Override // sg.bigo.ads.ad.c, sg.bigo.ads.api.Ad
    public final boolean isExpired() {
        return false;
    }

    public final boolean isSkippable() {
        return this.x || isExpired() || this.h;
    }

    public final void setAdInteractionListener(SplashAdInteractionListener splashAdInteractionListener) {
        super.setAdInteractionListener((AdInteractionListener) splashAdInteractionListener);
        this.y.b = splashAdInteractionListener;
    }

    public final void show() {
        a((Activity) null, true);
    }

    public final void show(Activity activity) {
        a(activity, false);
    }

    public final void showInAdContainer(@NonNull ViewGroup viewGroup) {
        this.w.d(2);
        a(viewGroup);
    }

    public final void x() {
        m mVar;
        AdCountDownButton adCountDownButton = this.G;
        if (adCountDownButton == null) {
            this.x = true;
            this.y.onAdFinished();
            return;
        }
        adCountDownButton.setVisibility(0);
        m mVar2 = this.z;
        a.a(this.G, mVar2 == null ? 1 : mVar2.a("video_play_page.close_button_style"));
        int iMax = Math.max(0, this.E.a("splash_duration"));
        h hVar = this.B;
        if (hVar != null && hVar.i().get() && f().bg() == null && (mVar = this.z) != null) {
            iMax = w.b(mVar.a("video_play_page.time_for_show_backup", -1));
        }
        this.H = new n(((long) iMax) * 1000) { // from class: sg.bigo.ads.ad.splash.b.5
            public final void a() {
                if (b.this.G.c) {
                    if (!(!b.this.C() && b.this.A())) {
                        sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.splash.b.5.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                if (b.this.B != null) {
                                    b.this.B.j();
                                }
                            }
                        });
                    }
                    b.this.G.d();
                }
                b bVar = b.this;
                bVar.x = true;
                bVar.y.onAdFinished();
            }

            public final void a(long j2) {
                b.this.G.a(j2);
            }
        };
        int iMax2 = Math.max(0, this.E.a("splash_close"));
        this.G.setWithUnit(true);
        this.G.setTakeoverTickEvent(true);
        this.G.setOnCloseListener(new AdCountDownButton.a() { // from class: sg.bigo.ads.ad.splash.b.6
            public final void a() {
                int i;
                if (b.this.z == null) {
                    b.this.d(8);
                    return;
                }
                if (!b.this.C()) {
                    b.this.d(8);
                    return;
                }
                if (b.this.Q()) {
                    i = 5;
                    if (1 == ((sg.bigo.ads.core.a.a) b.this.w.f()).ad()) {
                        i = 4;
                    }
                } else {
                    i = 2;
                }
                b.this.a(i, 2);
            }
        });
        h hVar2 = this.B;
        if (hVar2 != null && hVar2.i().get() && f().bg() == null) {
            AdCountDownButton adCountDownButton2 = this.G;
            adCountDownButton2.h.setVisibility(0);
            adCountDownButton2.g.setVisibility(0);
            adCountDownButton2.e();
        } else {
            this.G.a(iMax2, new AdCountDownButton.b() { // from class: sg.bigo.ads.ad.splash.b.7
                public final void a() {
                    b.this.x = true;
                    sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.splash.b.7.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (b.this.B != null) {
                                b.this.B.j();
                            }
                        }
                    });
                }
            });
        }
        this.H.c();
        final ViewTreeObserver viewTreeObserver = this.G.getViewTreeObserver();
        final ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: sg.bigo.ads.ad.splash.b.8
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                b bVar = b.this;
                if (bVar.w.h) {
                    return;
                }
                boolean zIsAttachedToWindow = bVar.G.isAttachedToWindow();
                if (z && zIsAttachedToWindow) {
                    b.a(b.this, true);
                    b.this.z();
                } else {
                    b.a(b.this, false);
                    b.this.y();
                }
            }
        };
        viewTreeObserver.addOnWindowFocusChangeListener(onWindowFocusChangeListener);
        this.I = new Runnable() { // from class: sg.bigo.ads.ad.splash.b.9
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    viewTreeObserver.removeOnWindowFocusChangeListener(onWindowFocusChangeListener);
                } catch (Throwable unused) {
                }
            }
        };
    }

    public final void y() {
        AdCountDownButton adCountDownButton = this.G;
        if (adCountDownButton != null && !adCountDownButton.c) {
            adCountDownButton.b();
        }
        n nVar = this.H;
        if (nVar != null && !nVar.e()) {
            this.H.d();
            this.W += SystemClock.elapsedRealtime() - this.X;
        }
        if (this.w.getVideoController() == null || !this.w.getVideoController().isPlaying()) {
            return;
        }
        this.w.getVideoController().pause();
    }

    public final void z() {
        AdCountDownButton adCountDownButton = this.G;
        if (adCountDownButton != null && !adCountDownButton.c) {
            adCountDownButton.c();
        }
        n nVar = this.H;
        if (nVar != null && nVar.e()) {
            this.H.c();
        }
        if (this.w.getVideoController() != null && this.w.getVideoController().isPaused()) {
            this.w.getVideoController().play();
        }
        this.X = SystemClock.elapsedRealtime();
    }
}
