package sg.bigo.ads.ad.interstitial.f;

import android.app.Activity;
import android.graphics.PointF;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.R;
import sg.bigo.ads.api.core.BaseAdActivityImpl;
import sg.bigo.ads.common.h;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.common.view.RoundedFrameLayout;
import sg.bigo.ads.controller.landing.LandingPageStyleConfig;
import sg.bigo.ads.core.landing.WebViewActivityImpl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class e extends d {
    private final a E;
    private final a F;
    private final AtomicBoolean G;
    private boolean H;
    private final b.a K;
    private boolean L;
    public final b b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public RoundedFrameLayout h;
    public RelativeLayout i;
    public View j;
    public LinearLayout k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ImageView f29l;
    public TextView m;
    public RelativeLayout n;
    public ImageView o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ImageView f30p;
    public ImageView q;
    public ImageView r;

    /* JADX INFO: renamed from: sg.bigo.ads.ad.interstitial.f.e$10, reason: invalid class name */
    public class AnonymousClass10 implements ValueCallback<Integer> {
        public final /* synthetic */ ViewGroup.MarginLayoutParams a;

        public AnonymousClass10(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.a = marginLayoutParams;
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Integer num) {
            this.a.topMargin = num.intValue();
            e.this.h.requestLayout();
            e.this.h.getMeasuredWidth();
            e eVar = e.this;
            eVar.f(eVar.c - this.a.topMargin);
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.ad.interstitial.f.e$2, reason: invalid class name */
    public class AnonymousClass2 implements ValueCallback<Void> {
        public AnonymousClass2() {
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Void r1) {
            e.e(e.this);
        }
    }

    public class a implements View.OnTouchListener {
        private final int b;
        private float c;
        private float d;
        private int e;

        private a() {
            this.b = ViewConfiguration.get(((BaseAdActivityImpl) e.this).I).getScaledTouchSlop();
        }

        public /* synthetic */ a(e eVar, byte b) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0065 */
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (e.this.f() || !e.this.G.get()) {
                return false;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                this.c = motionEvent.getRawX();
                this.d = motionEvent.getRawY();
                if (!e.this.f() || e.this.b == null) {
                    e.this.f();
                    if (e.this.L) {
                        this.e = (int) motionEvent.getRawY();
                    }
                }
                return false;
            }
            if (action == 1) {
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                if (Math.abs(this.c - rawX) >= this.b || Math.abs(this.d - rawY) >= this.b) {
                    e.this.g();
                } else {
                    e eVar = e.this;
                    eVar.g(eVar.e);
                }
            } else if (action == 2) {
                int rawY2 = (int) motionEvent.getRawY();
                int i = rawY2 - this.e;
                this.e = rawY2;
                e.this.c(i);
            } else if (action == 3) {
                e.this.g();
            }
            return true;
        }
    }

    public e(@NonNull Activity activity) {
        b bVar;
        int i;
        super(activity);
        this.G = new AtomicBoolean(true);
        byte b = 0;
        this.H = false;
        this.K = new b.a() { // from class: sg.bigo.ads.ad.interstitial.f.e.1
            @Override // sg.bigo.ads.ad.interstitial.f.b.a
            public final boolean a() {
                if (e.this.u()) {
                    return false;
                }
                e.this.d(0);
                return true;
            }
        };
        this.L = true;
        LandingPageStyleConfig landingPageStyleConfig = ((d) this).a;
        if (landingPageStyleConfig != null) {
            int i2 = landingPageStyleConfig.a;
            switch (i2) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    bVar = new b(landingPageStyleConfig.c, i2, landingPageStyleConfig.e, landingPageStyleConfig.f);
                    break;
                default:
                    bVar = new b(0, 1, landingPageStyleConfig.e, landingPageStyleConfig.f);
                    break;
            }
        } else {
            bVar = null;
        }
        this.b = bVar;
        int iA = sg.bigo.ads.common.utils.e.a(((BaseAdActivityImpl) this).I, 20);
        this.d = iA;
        LandingPageStyleConfig landingPageStyleConfig2 = ((d) this).a;
        this.c = ((landingPageStyleConfig2 == null || (i = landingPageStyleConfig2.d) <= 0) ? sg.bigo.ads.common.utils.e.c(((BaseAdActivityImpl) this).I) - sg.bigo.ads.common.utils.e.a(((BaseAdActivityImpl) this).I, 48) : i) - iA;
        this.e = 0;
        this.f = (int) (this.c * (1.0f - (bVar != null ? bVar.e() : 1.0f)));
        this.g = sg.bigo.ads.common.utils.e.a(activity, 3);
        this.E = new a(this, b);
        this.F = new a(this, b);
        activity.setTheme(R.style.LandingPageStyle);
        ao();
        Window window = ((BaseAdActivityImpl) this).I.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = this.c;
        attributes.gravity = 80;
        window.setAttributes(attributes);
        activity.overridePendingTransition(0, 0);
    }

    public static /* synthetic */ void d(e eVar) {
        if (eVar.G.compareAndSet(true, false)) {
            long jAbs = (long) Math.abs(((eVar.c - ((ViewGroup.MarginLayoutParams) eVar.h.getLayoutParams()).topMargin) * 1.5f) / eVar.g);
            sg.bigo.ads.common.a.a aVar = new sg.bigo.ads.common.a.a() { // from class: sg.bigo.ads.ad.interstitial.f.e.4
                public final void a(float f, float f2, int i, int i2) {
                    e.this.f((int) (i2 - f2));
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    super.onAnimationEnd(animation);
                    e.this.G.set(true);
                }
            };
            aVar.setDuration(jAbs);
            eVar.h.startAnimation(aVar);
        }
    }

    public static /* synthetic */ boolean e(e eVar) {
        eVar.L = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(int i) {
        View view;
        int i2 = this.c;
        int i3 = i2 - this.f;
        int i4 = this.d;
        if (i == i2 && (view = this.j) != null && !this.H) {
            this.H = true;
            view.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.f.e.3
                @Override // java.lang.Runnable
                public final void run() {
                    TransitionSet transitionSet = new TransitionSet();
                    transitionSet.addTransition(new sg.bigo.ads.common.utils.b.a());
                    transitionSet.addTransition(new Fade(2));
                    transitionSet.setDuration(300L);
                    TransitionManager.beginDelayedTransition(e.this.h, transitionSet);
                    e.this.j.setVisibility(8);
                }
            }, 500L);
        }
        b bVar = this.b;
        if (bVar != null) {
            bVar.a(i, i3, i2, i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(int i) {
        int iMax = Math.max(this.e, Math.min(this.f, i));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.h.getLayoutParams();
        int i2 = marginLayoutParams.topMargin;
        if (i2 == iMax) {
            return;
        }
        long jAbs = (long) Math.abs(((iMax - i2) * 2.0f) / this.g);
        this.L = false;
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new sg.bigo.ads.common.utils.b.a() { // from class: sg.bigo.ads.ad.interstitial.f.e.8
            public final void a(Object obj, Object obj2) {
                RoundedFrameLayout roundedFrameLayout = e.this.h;
                if (obj == roundedFrameLayout && (obj2 instanceof PointF)) {
                    PointF pointF = (PointF) obj2;
                    roundedFrameLayout.getMeasuredWidth();
                    float f = pointF.x;
                    e eVar = e.this;
                    eVar.f((int) (eVar.c - pointF.y));
                }
            }
        });
        transitionSet.setDuration(jAbs);
        transitionSet.addListener((Transition.TransitionListener) new h() { // from class: sg.bigo.ads.ad.interstitial.f.e.9
            @Override // android.transition.Transition.TransitionListener
            public final void onTransitionEnd(Transition transition) {
                super.onTransitionEnd(transition);
                e.e(e.this);
            }
        });
        TransitionManager.beginDelayedTransition(this.h, transitionSet);
        marginLayoutParams.topMargin = iMax;
        this.h.requestLayout();
    }

    private boolean x() {
        WebView webView = ((WebViewActivityImpl) this).B;
        if (webView == null) {
            return false;
        }
        return webView.canGoForward();
    }

    @Override // sg.bigo.ads.controller.landing.c
    public final void X() {
        super.X();
        ((BaseAdActivityImpl) this).I.overridePendingTransition(0, 0);
        b bVar = this.b;
        if (bVar != null) {
            bVar.c();
        }
    }

    public final int a() {
        return R.layout.bigo_ad_activity_interstitial_landingpage;
    }

    @Override // sg.bigo.ads.ad.interstitial.f.d, sg.bigo.ads.controller.landing.c
    public final void a(String str) {
        super.a(str);
        ((WebViewActivityImpl) this).A.setEnabled(v());
        this.o.setEnabled(x());
    }

    @Override // sg.bigo.ads.ad.interstitial.f.d, sg.bigo.ads.controller.landing.c
    public final void a(String str, boolean z) {
        super.a(str, z);
        ((WebViewActivityImpl) this).A.setEnabled(v());
        this.o.setEnabled(x());
    }

    public final boolean a(MotionEvent motionEvent) {
        return this.E.onTouch(((WebViewActivityImpl) this).B, motionEvent);
    }

    @Override // sg.bigo.ads.ad.interstitial.f.d, sg.bigo.ads.controller.landing.c
    public final void b() {
        String host;
        ImageView imageView;
        super.b();
        this.h = (RoundedFrameLayout) o(R.id.inter_landpage_webview_page);
        this.i = (RelativeLayout) o(R.id.inter_webview_top_bar);
        this.k = (LinearLayout) o(R.id.inter_webview_top_action_bar);
        this.f29l = (ImageView) o(R.id.inter_webview_open);
        this.m = (TextView) o(R.id.inter_webview_host);
        this.r = (ImageView) o(R.id.inter_webview_safe);
        this.j = o(R.id.inter_webview_top_indicator);
        this.n = (RelativeLayout) o(R.id.inter_webview_bottom_bar);
        this.o = (ImageView) o(R.id.inter_webview_forward);
        this.f30p = (ImageView) o(R.id.inter_webview_copy);
        this.q = (ImageView) o(R.id.inter_webview_refresh);
        this.f29l.setOnClickListener(this);
        this.o.setOnClickListener(this);
        this.f30p.setOnClickListener(this);
        this.q.setOnClickListener(this);
        View viewO = o(R.id.inter_webview_top_middle);
        int i = 8;
        this.f29l.setVisibility(c() ? 8 : 0);
        this.o.setVisibility(c() ? 8 : 0);
        this.f30p.setVisibility(c() ? 8 : 0);
        this.q.setVisibility(c() ? 8 : 0);
        this.n.setVisibility(c() ? 8 : 0);
        ImageView imageView2 = ((WebViewActivityImpl) this).A;
        if (imageView2 != null) {
            imageView2.setVisibility(c() ? 8 : 0);
        }
        View view = this.j;
        if (view != null) {
            view.setVisibility(c() ? 8 : 0);
        }
        if (viewO != null) {
            viewO.setVisibility(c() ? 8 : 0);
        }
        b bVar = this.b;
        if (bVar != null) {
            this.i.setLayoutDirection(bVar.f() ? 1 : 0);
        }
        this.k.setLayoutDirection(this.i.getLayoutDirection());
        ((WebViewActivityImpl) this).z.setLayoutDirection(0);
        this.f29l.setLayoutDirection(0);
        ((WebViewActivityImpl) this).y.setLayoutDirection(0);
        ((WebViewActivityImpl) this).x.setLayoutDirection(0);
        this.m.setLayoutDirection(0);
        ((WebViewActivityImpl) this).x.setMaxLines(1);
        float fA = sg.bigo.ads.common.utils.e.a(((BaseAdActivityImpl) this).I, 16);
        this.h.a(fA, fA, 0.0f, 0.0f);
        ((WebViewActivityImpl) this).x.setVisibility(8);
        this.m.setVisibility(8);
        String str = ((WebViewActivityImpl) this).C;
        boolean zIsHttpsUrl = URLUtil.isHttpsUrl(str);
        try {
            host = Uri.parse(str).getHost();
        } catch (Exception unused) {
            host = "";
        }
        this.m.setText(host);
        if (q.a(host)) {
            this.m.setVisibility(8);
            imageView = this.r;
        } else {
            this.m.setVisibility(0);
            imageView = this.r;
            if (zIsHttpsUrl) {
                i = 0;
            }
        }
        imageView.setVisibility(i);
        this.i.setOnTouchListener(this.F);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.h.getLayoutParams();
        b bVar2 = this.b;
        if (bVar2 != null) {
            marginLayoutParams.topMargin = bVar2.g() ? this.e : this.f;
        }
        this.h.requestLayout();
        u.a(this.h, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: sg.bigo.ads.ad.interstitial.f.e.7
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                e.d(e.this);
            }
        });
        b bVar3 = this.b;
        if ((bVar3 == null || bVar3.d() != 0) && !c()) {
            Drawable progressDrawable = ((WebViewActivityImpl) this).y.getProgressDrawable();
            if (progressDrawable instanceof LayerDrawable) {
                Drawable drawable = ((ClipDrawable) ((LayerDrawable) progressDrawable).findDrawableByLayerId(android.R.id.progress)).getDrawable();
                if (drawable instanceof GradientDrawable) {
                    GradientDrawable gradientDrawable = (GradientDrawable) drawable;
                    b bVar4 = this.b;
                    gradientDrawable.setColors(new int[]{bVar4 != null ? bVar4.d() : -1, -1312769});
                }
            }
        }
    }

    public final void b(final int i) {
        final Runnable runnable = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.f.e.6
            @Override // java.lang.Runnable
            public final void run() {
                e.super.b(i);
            }
        };
        if (this.G.compareAndSet(true, false)) {
            long jAbs = (long) Math.abs(((this.c - ((ViewGroup.MarginLayoutParams) this.h.getLayoutParams()).topMargin) * 1.5f) / this.g);
            sg.bigo.ads.common.a.a aVar = new sg.bigo.ads.common.a.a() { // from class: sg.bigo.ads.ad.interstitial.f.e.5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0.0f, 1.0f);
                }

                public final void a(float f, float f2, int i2, int i3) {
                    e.this.f((int) (i3 - f2));
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    super.onAnimationEnd(animation);
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            };
            aVar.setFillAfter(true);
            aVar.setDuration(jAbs);
            this.h.startAnimation(aVar);
        }
    }

    public final void b(String str) {
        super.b(str);
        TextView textView = ((WebViewActivityImpl) this).x;
        if (textView != null) {
            textView.setVisibility(q.a(str) ? 8 : 0);
        }
    }

    public final boolean b(MotionEvent motionEvent) {
        b bVar = this.b;
        if (bVar != null) {
            return bVar.a(motionEvent, this.K) || super.b(motionEvent);
        }
        return super.b(motionEvent);
    }

    public final void c(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.h.getLayoutParams();
        int iMin = Math.min(Math.max(this.e, marginLayoutParams.topMargin + i), this.f);
        marginLayoutParams.topMargin = iMin;
        this.h.requestLayout();
        this.h.getMeasuredWidth();
        f(this.c - iMin);
    }

    @Override // sg.bigo.ads.controller.landing.c
    public final void d() {
        super.d();
        b bVar = this.b;
        if (bVar != null) {
            bVar.a();
        }
    }

    public final void e() {
        super.e();
        b bVar = this.b;
        if (bVar != null) {
            bVar.b();
        }
    }

    public final boolean f() {
        return ((ViewGroup.MarginLayoutParams) this.h.getLayoutParams()).topMargin <= this.e;
    }

    public final void g() {
        float f = ((ViewGroup.MarginLayoutParams) this.h.getLayoutParams()).topMargin;
        int i = this.f;
        if (f <= i * 0.8f) {
            i = 0;
        }
        g(i);
    }

    @Override // sg.bigo.ads.controller.landing.c
    public final int h() {
        b bVar = this.b;
        if (bVar == null) {
            return 0;
        }
        return bVar.c;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        WebView webView;
        super.onClick(view);
        if (view == this.f29l) {
            sg.bigo.ads.core.landing.a.a(((BaseAdActivityImpl) this).I, ((WebViewActivityImpl) this).C, null);
            return;
        }
        if (view == this.o) {
            WebView webView2 = ((WebViewActivityImpl) this).B;
            if (webView2 == null || !webView2.canGoForward()) {
                return;
            }
            ((WebViewActivityImpl) this).B.goForward();
            return;
        }
        if (view == this.f30p) {
            if (sg.bigo.ads.common.utils.c.g(((BaseAdActivityImpl) this).I, ((WebViewActivityImpl) this).C)) {
                Activity activity = ((BaseAdActivityImpl) this).I;
                Toast.makeText(activity, sg.bigo.ads.common.utils.a.a(activity, R.string.bigo_ad_link_copied, new Object[0]), 0).show();
                return;
            }
            return;
        }
        if (view != this.q || (webView = ((WebViewActivityImpl) this).B) == null) {
            return;
        }
        webView.reload();
    }
}
