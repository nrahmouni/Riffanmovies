package sg.bigo.ads.ad.interstitial;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.Interpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.multi_img.view.IconListView;
import sg.bigo.ads.api.IconAds;
import sg.bigo.ads.api.IconAdsLoader;
import sg.bigo.ads.api.IconAdsRequest;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.core.BaseAdActivityImpl;
import sg.bigo.ads.common.view.RoundedFrameLayout;
import sg.bigo.ads.common.view.YandexWarningTextView;
import sg.bigo.ads.controller.landing.LandingPageStyleConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class a extends q implements sg.bigo.ads.ad.c.a, sg.bigo.ads.ad.interstitial.f.b.b {
    private final List<Integer> G;

    @Nullable
    private o<s> H;

    @NonNull
    private final l L;
    private final WeakHashMap<Object, Integer> M;
    private final Map<Integer, WeakHashMap<Object, Runnable>> N;
    private final sg.bigo.ads.common.e.a.AbstractC0021a O;
    private boolean P;
    private Runnable Q;
    private int R;
    private int S;
    private final Runnable T;

    @Nullable
    public View a;

    @NonNull
    public sg.bigo.ads.api.a.m b;

    @Nullable
    public sg.bigo.ads.api.a.m c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public w h;

    @Nullable
    public sg.bigo.ads.ad.interstitial.multi_img.b i;
    public f j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Handler f42k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f43l;
    public int m;
    public int n;
    public int o;
    public AtomicBoolean p;
    public boolean q;

    @Nullable
    public p r;

    @Nullable
    public sg.bigo.ads.ad.interstitial.e.c s;

    @Nullable
    public sg.bigo.ads.ad.interstitial.g.a t;
    public sg.bigo.ads.common.utils.n u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public sg.bigo.ads.common.utils.n f44v;
    public sg.bigo.ads.common.utils.n w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public sg.bigo.ads.common.utils.n f45x;

    /* JADX INFO: renamed from: sg.bigo.ads.ad.interstitial.a$3, reason: invalid class name */
    public class AnonymousClass3 extends sg.bigo.ads.common.utils.n {
        public AnonymousClass3(long j) {
            super(j, 1000L);
        }

        public final void a() {
            a aVar = a.this;
            aVar.a(aVar.f44v, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.3.1
                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup viewGroup = ((q) a.this).D;
                    if (viewGroup != null) {
                        Context context = viewGroup.getContext();
                        int i = R.layout.bigo_ad_view_slide_gesture;
                        ViewGroup viewGroup2 = ((q) a.this).D;
                        sg.bigo.ads.common.utils.a.a(context, i, viewGroup2, viewGroup2 != null);
                        View viewFindViewById = ((q) a.this).D.findViewById(R.id.inter_slide_gesture_contain);
                        a aVar2 = a.this;
                        aVar2.a = ((q) aVar2).D.findViewById(R.id.inter_slide_gesture);
                        View view = a.this.a;
                        if (view == null) {
                            return;
                        }
                        view.setTag(16);
                        t tVarZ = a.this.Z();
                        a aVar3 = a.this;
                        tVarZ.a(((q) aVar3).D, viewFindViewById, aVar3.Y(), 8, 0, a.this.a);
                        a.this.w();
                        View view2 = a.this.a;
                        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                        alphaAnimation.setDuration(300L);
                        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
                        alphaAnimation2.setDuration(200L);
                        alphaAnimation2.setStartOffset(200L);
                        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 160.0f, 0.0f);
                        translateAnimation.setDuration(300L);
                        AnimationSet animationSet = new AnimationSet(true);
                        animationSet.addAnimation(translateAnimation);
                        animationSet.addAnimation(alphaAnimation);
                        animationSet.setAnimationListener(new c.8(view2, alphaAnimation2));
                        alphaAnimation2.setAnimationListener(new c.9(animationSet, view2));
                        view2.startAnimation(animationSet);
                        a.this.a.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.3.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                if (sg.bigo.ads.ad.c.a(((i) a.this).y)) {
                                    return;
                                }
                                a.this.v();
                            }
                        }, 5000L);
                    }
                }
            });
        }

        public final void a(long j) {
        }
    }

    public a(@NonNull Activity activity) {
        super(activity);
        this.G = new ArrayList();
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = false;
        this.f42k = new Handler(Looper.getMainLooper());
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.p = new AtomicBoolean(false);
        this.q = true;
        this.L = new l();
        this.M = new WeakHashMap<>();
        this.N = new HashMap();
        this.O = new sg.bigo.ads.common.e.a.AbstractC0021a() { // from class: sg.bigo.ads.ad.interstitial.a.1
            @Override // sg.bigo.ads.common.e.a.AbstractC0021a
            public final void a(boolean z) {
                a.this.c(z);
            }
        };
        this.P = false;
        this.Q = null;
        this.R = 0;
        this.S = 0;
        this.T = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.6
            @Override // java.lang.Runnable
            public final void run() {
                a.this.y();
            }
        };
        sg.bigo.ads.ad.interstitial.f.b.a = new WeakReference(this);
    }

    public static /* synthetic */ double a(int i, int i2, int i3, int i4) {
        return Math.max(Math.abs(i - i3), Math.abs(i2 - i4));
    }

    private void a(sg.bigo.ads.api.a.m mVar) {
        if (mVar == null) {
            return;
        }
        this.i = ((s) ((i) this).y).C();
        sg.bigo.ads.core.a.a aVarE = ((s) ((i) this).y).E();
        this.j = new f(mVar.a("video_play_page.gp_element"), mVar.a("video_play_page.gp_force_time"), aVarE != null ? aVarE.n() : "");
    }

    private boolean ad() {
        if (!this.P) {
            return true;
        }
        if (c() == 0) {
            return !k() || l();
        }
        return false;
    }

    @NonNull
    private LandingPageStyleConfig ae() {
        sg.bigo.ads.api.a.m mVar = this.c;
        if (mVar == null || !this.d) {
            mVar = null;
        }
        int iA = sg.bigo.ads.ad.interstitial.g.a.a(mVar);
        int iB = sg.bigo.ads.ad.interstitial.g.a.b(mVar);
        sg.bigo.ads.ad.interstitial.g.a aVar = this.t;
        int iA2 = (aVar == null || !aVar.d()) ? 0 : Z().i;
        if (iA2 == 0) {
            iA2 = r.a(((q) this).C, 0);
        }
        int i = iA2;
        Class<? extends sg.bigo.ads.controller.landing.c> clsH = h(iA);
        ViewGroup viewGroup = ((q) this).D;
        return new LandingPageStyleConfig(clsH, 9, iA, iB, viewGroup != null ? viewGroup.getMeasuredHeight() : 0, i, 0.8f);
    }

    private boolean af() {
        sg.bigo.ads.api.a.m mVar = this.c;
        return mVar != null && mVar.c("layer.is_show_layer");
    }

    public static Class<? extends sg.bigo.ads.controller.landing.c> h(int i) {
        if (i == 0) {
            return sg.bigo.ads.ad.interstitial.f.d.class;
        }
        return (7 == i || 8 == i) ? sg.bigo.ads.ad.interstitial.f.a.class : sg.bigo.ads.ad.interstitial.f.e.class;
    }

    public static boolean i(int i) {
        return (i == 7 || i == 8 || i == 0) ? false : true;
    }

    private void k(int i) {
        sg.bigo.ads.ad.interstitial.multi_img.b bVarD;
        if (i != 0) {
            if (i == 1 && (bVarD = ((s) ((i) this).y).D()) != null) {
                bVarD.a(2, 2);
                return;
            }
            return;
        }
        sg.bigo.ads.ad.interstitial.multi_img.b bVar = this.i;
        if (bVar != null) {
            bVar.a(1, 2);
        }
    }

    public final boolean A() {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        sg.bigo.ads.api.a.m mVar;
        int i = R.layout.bigo_ad_view_click_guide;
        int iA = -1;
        if (aq()) {
            sg.bigo.ads.api.a.m mVar2 = this.c;
            iA = mVar2 != null ? mVar2.a("layer.guided_click") : -1;
            if (iA == 1) {
                i = R.layout.bigo_ad_view_click_guide_landscape_1;
            } else if (iA == 3) {
                i = R.layout.bigo_ad_view_click_guide_landscape_3;
            } else {
                i = R.layout.bigo_ad_view_click_guide_landscape_2;
                iA = 2;
            }
        }
        boolean z = false;
        if (((q) this).D == null || c() == 2 || c() == 8 || !this.h.d) {
            return false;
        }
        sg.bigo.ads.ad.interstitial.g.a aVar = this.t;
        if (aVar != null) {
            viewFindViewById = aVar.a(this, ((q) this).D, Y(), new u.a() { // from class: sg.bigo.ads.ad.interstitial.a.5
                public final void a(View view) {
                    a.this.a(view);
                }
            });
        } else {
            Context context = ((q) this).D.getContext();
            ViewGroup viewGroup = ((q) this).D;
            sg.bigo.ads.common.utils.a.a(context, i, viewGroup, viewGroup != null);
            viewFindViewById = ((q) this).D.findViewById(R.id.inter_click_guide_container);
            if (viewFindViewById != null) {
                Z().a(((q) this).D, viewFindViewById, Y(), 10, this.h.l, viewFindViewById);
                viewFindViewById.setTag(12);
                Button button = (Button) viewFindViewById.findViewById(R.id.inter_btn_cta);
                if (button != null) {
                    button.setTag(17);
                }
                viewFindViewById.findViewById(R.id.inter_icon).setTag(17);
                if (this.d) {
                    if (button != null) {
                        button.setBackgroundColor(this.o);
                    }
                    w wVar = this.h;
                    if (wVar.k) {
                        a(viewFindViewById, 10, ((s) ((i) this).y).x, wVar.l);
                    } else {
                        a(viewFindViewById, 10, q.F, 0);
                    }
                } else {
                    a(viewFindViewById, 5, ((s) ((i) this).y).x, this.h.l);
                }
                c.b(viewFindViewById);
                int i2 = R.id.inter_click_guide;
                View viewFindViewById4 = viewFindViewById.findViewById(i2);
                View viewFindViewById5 = viewFindViewById.findViewById(R.id.inter_click_ripple);
                if (viewFindViewById4 != null && viewFindViewById5 != null) {
                    c.a(viewFindViewById4, viewFindViewById5);
                }
                if (iA == 1 && (viewFindViewById3 = viewFindViewById.findViewById(R.id.inter_btn_cta_layout)) != null) {
                    c.e(viewFindViewById3);
                } else if (iA == 3 && (viewFindViewById2 = viewFindViewById.findViewById(i2)) != null) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation.setDuration(600L);
                    alphaAnimation.setStartOffset(1000L);
                    alphaAnimation.setInterpolator(sg.bigo.ads.common.utils.b.a(1));
                    TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, -sg.bigo.ads.common.utils.e.a(viewFindViewById2.getContext(), 160));
                    translateAnimation.setDuration(600L);
                    translateAnimation.setStartOffset(1000L);
                    translateAnimation.setInterpolator(sg.bigo.ads.common.utils.b.a(2));
                    AnimationSet animationSet = new AnimationSet(false);
                    animationSet.addAnimation(alphaAnimation);
                    animationSet.addAnimation(translateAnimation);
                    alphaAnimation.setRepeatCount(Integer.MAX_VALUE);
                    alphaAnimation.setRepeatMode(1);
                    translateAnimation.setRepeatCount(Integer.MAX_VALUE);
                    translateAnimation.setRepeatMode(1);
                    viewFindViewById2.startAnimation(animationSet);
                }
            }
            View viewFindViewById6 = ((q) this).D.findViewById(R.id.bigo_ad_layout_click_guide);
            a(viewFindViewById6);
            if (viewFindViewById6 != null) {
                viewFindViewById = viewFindViewById6;
            }
        }
        View view = viewFindViewById;
        if (view != null && (mVar = this.c) != null) {
            int iA2 = this.d ? mVar.a("layer.below_area_dp") : 0;
            boolean z2 = this.d && this.c.a("layer.below_area_clickable") == 1;
            int iA3 = this.d ? this.c.a("layer.up_area_dp") : 0;
            if (this.d && this.c.a("layer.up_area_clickable") == 1) {
                z = true;
            }
            a(view, iA2, z2, iA3, z, 10, this.h.l);
        }
        f(9);
        a(((long) this.h.e) * 1000);
        return true;
    }

    public final int B() {
        int iC = c();
        int iD = d();
        switch (iC) {
            case 1:
                return 2;
            case 2:
                return iD == 5 ? 4 : 2;
            case 3:
                return 3;
            case 4:
            default:
                return 1;
            case 5:
            case 6:
                return 4;
            case 7:
            case 8:
                return 5;
            case 9:
                if (iD == 1) {
                    return 2;
                }
                return iD == 5 ? 4 : 9;
        }
    }

    public void C() {
        if (G()) {
            ae();
        }
    }

    public void D() {
        super.D();
        this.f42k.removeCallbacksAndMessages(null);
        sg.bigo.ads.ad.interstitial.e.c cVar = this.s;
        if (cVar != null) {
            IconAds iconAds = cVar.e;
            if (iconAds != null) {
                iconAds.destroy();
            }
            cVar.l = true;
            cVar.b();
            cVar.c();
        }
        sg.bigo.ads.common.e.a.b(((i) this).A, this.O);
    }

    public final void E() {
        TextView textView = (TextView) ((q) this).D.findViewById(R.id.inter_advertiser);
        if (textView == null) {
            return;
        }
        if (TextUtils.isEmpty(this.f43l)) {
            textView.setVisibility(8);
            return;
        }
        if (!aq() && (textView.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(2, R.id.inter_ad_info);
            layoutParams.addRule(12, 0);
            layoutParams.leftMargin = 18;
            layoutParams.setMarginStart(18);
            layoutParams.bottomMargin = 15;
            textView.setLayoutParams(layoutParams);
            textView.setText(this.f43l);
        }
    }

    public final boolean F() {
        ae();
        return false;
    }

    public final boolean G() {
        int iC = c();
        return iC == 2 || iC == 6 || iC == 8 || iC == 9;
    }

    public abstract void H();

    /* JADX WARN: Code duplicated, block: B:24:0x004d */
    /* JADX WARN: Code duplicated, block: B:25:0x0052 */
    public void I() {
        Integer numA;
        if (((q) this).D != null) {
            int iIntValue = -16777216;
            if (this.c == null || !M()) {
                if (!aq()) {
                    Z().a(((q) this).D);
                    return;
                }
                sg.bigo.ads.api.a.m mVar = this.c;
                if (mVar != null) {
                    int iA = mVar.a("video_play_page.background_colour");
                    if (iA == 1) {
                        Z().a(((q) this).D, -1);
                        return;
                    }
                    if (iA == 2) {
                        Z().a(((q) this).D, -16777216);
                        return;
                    }
                    if (iA == 4) {
                        Z().a(((q) this).D, this.m);
                        return;
                    } else if (iA == 5) {
                        Z().a(((q) this).D);
                        return;
                    } else {
                        Z().a(((q) this).D, sg.bigo.ads.common.utils.q.b("#262E33", -7829368));
                        return;
                    }
                }
                return;
            }
            int iA2 = this.c.a("video_play_page.background_colour");
            if (iA2 == 1) {
                iIntValue = -1;
            } else if (iA2 != 2) {
                if (aq()) {
                    if (iA2 == 4) {
                        numA = r.a(((q) this).C);
                        if (numA != null) {
                            iIntValue = numA.intValue();
                        }
                    } else if (iA2 != 3) {
                        iIntValue = -100;
                    }
                    iIntValue = sg.bigo.ads.common.utils.q.b("#262E33", -7829368);
                } else if (iA2 == 3) {
                    numA = r.a(((q) this).C);
                    if (numA != null) {
                        iIntValue = numA.intValue();
                    } else {
                        iIntValue = sg.bigo.ads.common.utils.q.b("#262E33", -7829368);
                    }
                } else {
                    iIntValue = -100;
                }
            }
            t tVarZ = Z();
            ViewGroup viewGroup = ((q) this).D;
            if (iIntValue != -100) {
                tVarZ.a(viewGroup, iIntValue);
            } else {
                tVarZ.a(viewGroup);
            }
        }
    }

    public final boolean J() {
        sg.bigo.ads.api.a.m mVar = this.c;
        return mVar != null && 1 == mVar.a("endpage.is_endpage", 1);
    }

    public final boolean K() {
        sg.bigo.ads.api.a.m mVar = this.c;
        return (mVar == null || mVar.a("mid_page.show_time") != 0 || J() || af() || this.p.get()) ? false : true;
    }

    public final boolean L() {
        sg.bigo.ads.api.a.m mVar = this.c;
        return (mVar == null || mVar.a("mid_page.show_time") <= 0 || J() || af() || this.p.get()) ? false : true;
    }

    public final boolean M() {
        int iR = R();
        return iR == R.layout.bigo_ad_activity_interstitial_percent_warning || iR == R.layout.bigo_ad_activity_interstitial_percent_warning_landscape;
    }

    public LandingPageStyleConfig a(Context context, String str, int i, boolean z) {
        p pVar;
        LandingPageStyleConfig landingPageStyleConfig;
        sg.bigo.ads.api.a.m mVar = null;
        mVar = null;
        sg.bigo.ads.api.a.m mVar2 = null;
        LandingPageStyleConfig landingPageStyleConfig2 = null;
        mVar = null;
        if (!z) {
            int iC = c();
            if (iC == 0) {
                t tVarZ = Z();
                sg.bigo.ads.api.a.m mVar3 = this.c;
                if (mVar3 != null && this.d) {
                    mVar = mVar3;
                }
                int iA = sg.bigo.ads.ad.interstitial.d.a.a(tVarZ, mVar);
                int iB = sg.bigo.ads.ad.interstitial.d.a.b(tVarZ, mVar);
                float f = sg.bigo.ads.ad.interstitial.d.a.a(tVarZ) ? 0.67f : 0.8f;
                Class<? extends sg.bigo.ads.controller.landing.c> clsH = h(iA);
                ViewGroup viewGroup = ((q) this).D;
                landingPageStyleConfig2 = new LandingPageStyleConfig(clsH, 0, iA, iB, viewGroup != null ? viewGroup.getMeasuredHeight() : 0, r.a(((q) this).C, 0), f);
            } else if (iC == 9) {
                landingPageStyleConfig2 = ae();
            } else if (iC == 10) {
                sg.bigo.ads.api.a.m mVar4 = this.c;
                if (mVar4 != null && this.d) {
                    mVar2 = mVar4;
                }
                int iA2 = sg.bigo.ads.ad.interstitial.d.a.a(mVar2, "layer.webview_layout");
                int iB2 = sg.bigo.ads.ad.interstitial.d.a.b(mVar2, "layer.webview_force_time");
                Class<? extends sg.bigo.ads.controller.landing.c> clsH2 = h(iA2);
                ViewGroup viewGroup2 = ((q) this).D;
                landingPageStyleConfig2 = new LandingPageStyleConfig(clsH2, 10, iA2, iB2, viewGroup2 != null ? viewGroup2.getMeasuredHeight() : 0, r.a(((q) this).C, 0), 0.8f);
                if (!landingPageStyleConfig2.b() && (pVar = this.r) != null) {
                    pVar.e();
                }
            }
            sg.bigo.ads.ad.interstitial.f.b.a(landingPageStyleConfig2);
            return landingPageStyleConfig2;
        }
        int iC2 = c();
        if (iC2 == 0) {
            t tVarZ2 = Z();
            sg.bigo.ads.api.a.m mVar5 = this.c;
            if (mVar5 == null || !this.d) {
                mVar5 = null;
            }
            int iA3 = sg.bigo.ads.ad.interstitial.d.a.a(tVarZ2, mVar5);
            if (i(iA3)) {
                return null;
            }
            landingPageStyleConfig = new LandingPageStyleConfig(h(iA3), 0, iA3, sg.bigo.ads.ad.interstitial.d.a.b(tVarZ2, mVar5), 0, 0, 0.0f);
        } else if (iC2 == 9) {
            sg.bigo.ads.api.a.m mVar6 = this.c;
            if (mVar6 == null || !this.d) {
                mVar6 = null;
            }
            int iA4 = sg.bigo.ads.ad.interstitial.g.a.a(mVar6);
            if (i(iA4)) {
                return null;
            }
            landingPageStyleConfig = new LandingPageStyleConfig(h(iA4), 9, iA4, sg.bigo.ads.ad.interstitial.g.a.b(mVar6), 0, 0, 0.0f);
        } else {
            if (iC2 != 10) {
                return null;
            }
            sg.bigo.ads.api.a.m mVar7 = this.c;
            if (mVar7 == null || !this.d) {
                mVar7 = null;
            }
            int iA5 = sg.bigo.ads.ad.interstitial.d.a.a(mVar7, "layer.webview_layout");
            if (i(iA5)) {
                return null;
            }
            landingPageStyleConfig = new LandingPageStyleConfig(h(iA5), 10, iA5, sg.bigo.ads.ad.interstitial.d.a.b(mVar7, "layer.webview_force_time"), 0, 0, 0.0f);
        }
        return landingPageStyleConfig;
    }

    @CallSuper
    public void a(int i) {
        this.P = true;
    }

    public final void a(int i, int i2, int i3, int i4, int i5) {
        if (c() == c() && i5 == 0) {
            Object objZ = Z();
            if (objZ instanceof sg.bigo.ads.ad.interstitial.f.c) {
                sg.bigo.ads.ad.interstitial.f.c cVar = (sg.bigo.ads.ad.interstitial.f.c) objZ;
                cVar.a(i, i2, i3, i4);
                if (cVar.K() && this.P && !((i) this).B.get()) {
                    j();
                }
            }
        }
    }

    public final void a(long j) {
        if (j <= 0) {
            y();
            return;
        }
        z();
        this.f42k.removeCallbacks(this.T);
        this.f42k.postDelayed(this.T, j);
    }

    public final void a(View view) {
        sg.bigo.ads.ad.interstitial.e.c cVar = this.s;
        if (cVar == null || !(view instanceof ViewGroup)) {
            return;
        }
        sg.bigo.ads.ad.interstitial.e.c.a(cVar.j, cVar.h);
        sg.bigo.ads.ad.interstitial.e.c cVar2 = this.s;
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup == null || sg.bigo.ads.ad.interstitial.e.a.b.a(cVar2.c) || !cVar2.a(2)) {
            return;
        }
        cVar2.c();
        sg.bigo.ads.ad.interstitial.e.a aVar = cVar2.k;
        if (aVar != null) {
            aVar.b.d();
            sg.bigo.ads.common.utils.u.b(cVar2.k.a);
        }
        cVar2.k = null;
        sg.bigo.ads.ad.interstitial.e.c.4 r2 = new sg.bigo.ads.ad.interstitial.e.c.4(cVar2, viewGroup, cVar2.c, viewGroup);
        cVar2.i = r2;
        r2.d();
    }

    public final void a(@NonNull View view, int i, @Nullable sg.bigo.ads.core.adview.h hVar, int i2) {
        ViewGroup viewGroup = ((q) this).D;
        if (viewGroup == null) {
            sg.bigo.ads.common.t.a.a(0, "InterstitialNativeActivityImpl", "Failed to set ad click due to native ad view is null.");
        } else {
            sg.bigo.ads.ad.b.a.a(viewGroup, view, i, hVar, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b */
    /* JADX WARN: Code duplicated, block: B:23:0x005d */
    /* JADX WARN: Code duplicated, block: B:24:0x0067 */
    /* JADX WARN: Code duplicated, block: B:25:0x0069 */
    /* JADX WARN: Code duplicated, block: B:35:0x00a2 */
    /* JADX WARN: Code duplicated, block: B:37:0x00a6 */
    /* JADX WARN: Code duplicated, block: B:39:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:41:0x00b4 */
    /* JADX WARN: Code duplicated, block: B:44:? */
    /* JADX WARN: Code duplicated, block: B:45:? */
    public final void a(final View view, int i, boolean z, int i2, boolean z2, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup viewGroup;
        ViewGroup.LayoutParams layoutParams2;
        if (!(view instanceof FrameLayout) && !(view instanceof RelativeLayout)) {
            sg.bigo.ads.common.t.a.a(0, "InterstitialNativeActivityImpl", "Failed to update up or below area click due to unsupported view.");
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) view;
        Context context = view.getContext();
        if (context == null) {
            return;
        }
        if (i > 0) {
            View view2 = new View(context);
            view2.setId(R.id.bigo_ad_interstitial_below_area_click);
            view2.setTag(25);
            if (viewGroup2 instanceof FrameLayout) {
                layoutParams2 = new FrameLayout.LayoutParams(-1, sg.bigo.ads.common.utils.e.a(context, i), 80);
            } else if (viewGroup2 instanceof RelativeLayout) {
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, sg.bigo.ads.common.utils.e.a(context, i));
                layoutParams3.addRule(12);
                layoutParams2 = layoutParams3;
            } else {
                viewGroup = ((q) this).D;
                if (z) {
                    if (viewGroup != null) {
                        a(view2, i3, ((s) ((i) this).y).x, i4);
                    }
                } else if (viewGroup != null) {
                    sg.bigo.ads.ad.b.a.a(viewGroup, view2, i3, new sg.bigo.ads.core.adview.h() { // from class: sg.bigo.ads.ad.interstitial.a.7
                        public final void a(int i5, int i6, int i7, int i8, int i9, int i10) {
                            sg.bigo.ads.common.t.a.a(0, 3, "InterstitialNativeActivityImpl", "Forbidden click for below area: " + view);
                        }
                    }, i4);
                }
            }
            viewGroup2.addView(view2, layoutParams2);
            viewGroup = ((q) this).D;
            if (z) {
                if (viewGroup != null) {
                    a(view2, i3, ((s) ((i) this).y).x, i4);
                }
            } else if (viewGroup != null) {
                sg.bigo.ads.ad.b.a.a(viewGroup, view2, i3, new sg.bigo.ads.core.adview.h() { // from class: sg.bigo.ads.ad.interstitial.a.7
                    public final void a(int i5, int i6, int i7, int i8, int i9, int i10) {
                        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialNativeActivityImpl", "Forbidden click for below area: " + view);
                    }
                }, i4);
            }
        }
        if (i2 > 0) {
            View view3 = new View(context);
            view3.setTag(24);
            if (!(viewGroup2 instanceof FrameLayout)) {
                if (viewGroup2 instanceof RelativeLayout) {
                    layoutParams = new RelativeLayout.LayoutParams(-1, sg.bigo.ads.common.utils.e.a(context, i2));
                }
                if (z2) {
                    if (((q) this).D != null) {
                        a(view3, i3, ((s) ((i) this).y).x, i4);
                    }
                } else if (((q) this).C != null) {
                    sg.bigo.ads.ad.b.a.a(((q) this).D, view3, i3, new sg.bigo.ads.core.adview.h() { // from class: sg.bigo.ads.ad.interstitial.a.8
                        public final void a(int i5, int i6, int i7, int i8, int i9, int i10) {
                            sg.bigo.ads.common.t.a.a(0, 3, "InterstitialNativeActivityImpl", "Forbidden click for up area: " + view);
                        }
                    }, i4);
                }
            }
            layoutParams = new FrameLayout.LayoutParams(-1, sg.bigo.ads.common.utils.e.a(context, i2));
            viewGroup2.addView(view3, layoutParams);
            if (z2) {
                if (((q) this).D != null) {
                    a(view3, i3, ((s) ((i) this).y).x, i4);
                }
            } else if (((q) this).C != null) {
                sg.bigo.ads.ad.b.a.a(((q) this).D, view3, i3, new sg.bigo.ads.core.adview.h() { // from class: sg.bigo.ads.ad.interstitial.a.8
                    public final void a(int i5, int i6, int i7, int i8, int i9, int i10) {
                        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialNativeActivityImpl", "Forbidden click for up area: " + view);
                    }
                }, i4);
            }
        }
    }

    public void a(@NonNull ViewGroup viewGroup) {
        MediaView mediaView = (MediaView) viewGroup.findViewById(R.id.inter_media);
        if (mediaView != null) {
            mediaView.setTag(5);
        }
        if (this.h.a) {
            viewGroup.setTag(11);
            a(viewGroup, 1, ((s) ((i) this).y).x, this.h.i);
            if (mediaView != null) {
                mediaView.b().a(false);
                return;
            }
            return;
        }
        if (!this.d) {
            a(viewGroup, 8, (sg.bigo.ads.core.adview.h) null, 0);
            return;
        }
        if (!(Z() instanceof sg.bigo.ads.ad.interstitial.d.a) && mediaView != null) {
            a(mediaView, 8, ((s) ((i) this).y).x, this.h.i);
            if (this.h.f) {
                mediaView.setMediaAreaClickable(true);
                mediaView.b().a(false);
            } else {
                mediaView.setMediaAreaClickable(false);
                mediaView.b().a(true);
            }
        }
        if (!(Z() instanceof sg.bigo.ads.ad.interstitial.d.a)) {
            View viewFindViewById = viewGroup.findViewById(R.id.inter_media_container);
            if (t()) {
                viewFindViewById = viewGroup.findViewById(R.id.inter_media_layout);
            }
            if (viewFindViewById != null) {
                viewFindViewById.setTag(9);
                if (this.h.g) {
                    if (mediaView != null) {
                        mediaView.setOtherClickAreaClick(true);
                    }
                    a(viewFindViewById, 8, ((s) ((i) this).y).x, this.h.i);
                } else {
                    if (mediaView != null) {
                        mediaView.setOtherClickAreaClick(false);
                    }
                    a(viewFindViewById, 8, q.F, 0);
                }
            }
        }
        if (Z() instanceof sg.bigo.ads.ad.interstitial.d.a) {
            return;
        }
        View viewFindViewById2 = viewGroup.findViewById(R.id.inter_ad_info);
        if (M() && aq()) {
            viewFindViewById2 = viewGroup.findViewById(R.id.inter_ad_info_inner);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setTag(18);
            if (t()) {
                viewFindViewById2 = viewGroup.findViewById(R.id.inter_media_container);
                viewFindViewById2.setTag(18);
            }
            w wVar = this.h;
            if (wVar.h) {
                a(viewFindViewById2, 8, ((s) ((i) this).y).x, wVar.i);
            } else {
                a(viewFindViewById2, 8, q.F, 0);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0077 */
    /* JADX WARN: Code duplicated, block: B:41:0x007a */
    /* JADX WARN: Code duplicated, block: B:61:0x00d7 */
    public void a(boolean z) {
        int iF;
        sg.bigo.ads.controller.b.f fVar;
        boolean z2;
        boolean z3;
        if (this.s != null) {
            if (J() || af() || this.p.get()) {
                sg.bigo.ads.ad.interstitial.e.c cVar = this.s;
                cVar.f = 0;
                sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) cVar.a.x.f();
                if (cVar.c.b() == 1) {
                    iF = cVar.c.f();
                    cVar.f |= 2;
                } else {
                    iF = 0;
                }
                if (aVar.aQ()) {
                    int iB = cVar.b.b();
                    if (z) {
                        s sVar = cVar.a;
                        sg.bigo.ads.ad.interstitial.a.b bVar = sVar.y;
                        z3 = bVar != null && bVar.a;
                        sg.bigo.ads.ad.interstitial.a.a aVar2 = sVar.z;
                        z2 = aVar2 != null && aVar2.a;
                    } else {
                        z2 = false;
                        z3 = false;
                    }
                    if (iB == 1) {
                        iF = cVar.b.f();
                        cVar.f |= 1;
                    } else if (iB != 2) {
                        if (iB == 3) {
                            if (z3 || z2) {
                                cVar.f = 0;
                            } else {
                                iF = cVar.b.f();
                                cVar.f |= 1;
                            }
                        }
                    } else if (z3) {
                        cVar.f = 0;
                    } else {
                        iF = cVar.b.f();
                        cVar.f |= 1;
                    }
                }
                if (cVar.f > 0) {
                    sg.bigo.ads.api.a.l lVarD = aVar.d();
                    int iW = aVar.w();
                    if (lVarD == null) {
                        fVar = null;
                    } else {
                        int iB2 = lVarD.b();
                        if (iB2 != 3) {
                            if (iB2 != 4) {
                                fVar = null;
                            } else if (iW == 1) {
                                fVar = new sg.bigo.ads.controller.b.f("10000-10003", "10000-10003-10001", 17, lVarD);
                            } else if (iW != 2) {
                                fVar = null;
                            } else {
                                fVar = new sg.bigo.ads.controller.b.f("10000-10004", "10000-10004-10001", 18, lVarD);
                            }
                        } else if (iW == 1) {
                            fVar = new sg.bigo.ads.controller.b.f("10000-10001", "10000-10001-10001", 15, lVarD);
                        } else if (iW != 2) {
                            fVar = null;
                        } else {
                            fVar = new sg.bigo.ads.controller.b.f("10000-10002", "10000-10002-10001", 16, lVarD);
                        }
                    }
                    if (fVar != null) {
                        IconAdsRequest.a aVar3 = new IconAdsRequest.a();
                        aVar3.a = fVar;
                        IconAdsRequest.a aVar4 = (IconAdsRequest.a) aVar3.withSlotId(fVar.l());
                        aVar4.e = iF;
                        aVar4.c = cVar.f;
                        aVar4.b = aVar;
                        aVar4.f = cVar.g;
                        aVar4.d = 1;
                        sg.bigo.ads.api.b bVarL = cVar.a.L();
                        if (bVarL != null) {
                            ((IconAdsRequest.a) ((IconAdsRequest.a) aVar4.withAge(bVarL.d)).withActivatedTime(bVarL.f)).withGender(bVarL.e);
                        }
                        IconAdsLoader.a aVar5 = new IconAdsLoader.a();
                        aVar5.a = new sg.bigo.ads.ad.interstitial.e.c.2(cVar);
                        aVar5.build().loadAd(aVar4.build());
                    }
                }
            }
        }
    }

    public final void a(Object... objArr) {
        if (objArr.length == 0) {
            return;
        }
        synchronized (this.M) {
            for (Object obj : objArr) {
                if (obj != null) {
                    this.M.put(obj, 1);
                }
            }
        }
    }

    public final boolean a() {
        return this.P;
    }

    public boolean a(@NonNull MotionEvent motionEvent, @Nullable sg.bigo.ads.ad.interstitial.f.b.a aVar, int i) {
        boolean zB;
        AdCountDownButton adCountDownButton = ((i) this).A;
        boolean z = false;
        if (adCountDownButton != null) {
            if (motionEvent == null || adCountDownButton.f == null) {
                zB = false;
            } else {
                zB = sg.bigo.ads.common.utils.u.b(adCountDownButton.f, (int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            }
            if (zB) {
                if (motionEvent.getAction() == 1) {
                    if (aVar != null && aVar.a()) {
                        z = true;
                    }
                    if (z && this.Q == null) {
                        if (this.P) {
                            this.Q = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.10
                                @Override // java.lang.Runnable
                                public final void run() {
                                    AdCountDownButton adCountDownButton2 = ((i) a.this).A;
                                    if (adCountDownButton2 != null) {
                                        adCountDownButton2.a();
                                    }
                                }
                            };
                        } else {
                            AdCountDownButton adCountDownButton2 = ((i) this).A;
                            if (adCountDownButton2 != null) {
                                adCountDownButton2.a();
                            }
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final boolean a(Object obj, Runnable runnable) {
        Integer num;
        if (obj == null || runnable == null) {
            return false;
        }
        synchronized (this.M) {
            num = this.M.get(obj);
        }
        if (num == null) {
            runnable.run();
            return false;
        }
        synchronized (this.N) {
            WeakHashMap<Object, Runnable> weakHashMap = this.N.get(num);
            if (weakHashMap == null) {
                weakHashMap = new WeakHashMap<>();
                this.N.put(num, weakHashMap);
            }
            weakHashMap.put(obj, runnable);
        }
        return true;
    }

    @NonNull
    public abstract w b();

    public final void b(int i) {
        if (c() == 0 && i == 0 && k() && !l() && this.P && ((i) this).B.get()) {
            h();
        }
    }

    public void b(boolean z) {
        sg.bigo.ads.common.utils.n nVar;
        sg.bigo.ads.common.utils.n nVar2 = this.f44v;
        if (nVar2 != null) {
            nVar2.b();
            this.f44v = null;
        }
        sg.bigo.ads.common.utils.n nVar3 = this.u;
        if (nVar3 != null) {
            nVar3.b();
            this.u = null;
        }
        if (z && (nVar = this.w) != null) {
            nVar.b();
            this.w = null;
        }
        sg.bigo.ads.common.utils.n nVar4 = this.f45x;
        if (nVar4 != null) {
            nVar4.b();
            this.f45x = null;
        }
    }

    public final void b(Object... objArr) {
        if (objArr.length == 0) {
            return;
        }
        synchronized (this.M) {
            for (Object obj : objArr) {
                if (obj != null) {
                    this.M.remove(obj);
                }
            }
        }
    }

    public final int c() {
        synchronized (this.G) {
            if (this.G.isEmpty()) {
                return -1;
            }
            return this.G.get(0).intValue();
        }
    }

    public final void c(int i) {
        if (c() == 0 && i == 0 && k() && !l() && this.P && !((i) this).B.get()) {
            j();
        }
    }

    @CallSuper
    public void c(boolean z) {
        if (z) {
            U();
        } else {
            V();
        }
    }

    public final void c(Object... objArr) {
        if (objArr.length == 0) {
            return;
        }
        synchronized (this.N) {
            WeakHashMap<Object, Runnable> weakHashMap = this.N.get(1);
            if (sg.bigo.ads.common.utils.k.a(weakHashMap)) {
                return;
            }
            for (Object obj : objArr) {
                if (obj != null) {
                    weakHashMap.remove(obj);
                }
            }
        }
    }

    public final int d() {
        synchronized (this.G) {
            if (this.G.size() < 2) {
                return -1;
            }
            return this.G.get(1).intValue();
        }
    }

    public void d(int i) {
        this.P = false;
        Runnable runnable = this.Q;
        if (runnable != null) {
            sg.bigo.ads.common.n.d.a(2, runnable);
            this.Q = null;
        } else if (((i) this).B.get()) {
            h();
        }
    }

    public final void d(boolean z) {
        AdCountDownButton adCountDownButton = ((i) this).A;
        if (adCountDownButton == null || (adCountDownButton.getVisibility() == 0 && ((i) this).A.c)) {
            e(z);
        }
    }

    public final void e() {
        synchronized (this.N) {
            WeakHashMap<Object, Runnable> weakHashMapRemove = this.N.remove(1);
            if (sg.bigo.ads.common.utils.k.a(weakHashMapRemove)) {
                return;
            }
            Iterator<Map.Entry<Object, Runnable>> it = weakHashMapRemove.entrySet().iterator();
            while (it.hasNext()) {
                Runnable value = it.next().getValue();
                if (value != null) {
                    sg.bigo.ads.common.n.d.a(2, value);
                }
            }
        }
    }

    public final void e(int i) {
        String str;
        ViewGroup viewGroup = ((q) this).D;
        if (viewGroup == null) {
            return;
        }
        TextView textView = (TextView) viewGroup.findViewById(R.id.inter_advertiser);
        TextView textView2 = (TextView) ((q) this).D.findViewById(R.id.inter_ad_label);
        if (aq()) {
            if (TextUtils.isEmpty(this.f43l) || textView2 == null || textView2.getContext() == null) {
                return;
            }
            String strA = sg.bigo.ads.common.utils.a.a(textView2.getContext(), R.string.bigo_ad_tag, new Object[0]);
            if (!M()) {
                textView2.setText(this.f43l + " · " + strA);
                return;
            }
            str = strA + " · " + this.f43l;
        } else {
            if (textView == null || textView2 == null) {
                return;
            }
            if (TextUtils.isEmpty(this.f43l)) {
                textView.setVisibility(8);
                return;
            }
            if (!M()) {
                if (i != R.layout.bigo_ad_activity_interstitial_native_top) {
                    textView.bringToFront();
                }
                textView.setText(this.f43l);
                textView.setPadding(sg.bigo.ads.common.utils.e.a(((q) this).D.getContext(), 4), sg.bigo.ads.common.utils.e.a(textView.getContext(), 1), sg.bigo.ads.common.utils.e.a(textView.getContext(), 4), sg.bigo.ads.common.utils.e.a(textView.getContext(), 1));
                textView2.setText(R.string.bigo_ad_tag);
                return;
            }
            textView.setVisibility(8);
            str = sg.bigo.ads.common.utils.a.a(textView2.getContext(), R.string.bigo_ad_tag, new Object[0]) + " · " + this.f43l;
        }
        textView2.setText(str);
    }

    public final void e(boolean z) {
        if (f(z)) {
            k(c());
            super.d(true);
        }
    }

    public void f(int i) {
        p pVar;
        sg.bigo.ads.ad.b.c cVar;
        sg.bigo.ads.ad.interstitial.e.c cVar2 = this.s;
        if (cVar2 != null) {
            sg.bigo.ads.ad.interstitial.e.c.a aVar = cVar2.g;
            if (i == 0) {
                aVar.a = 1;
            } else if (i == 1) {
                aVar.a = 3;
            } else if (i == 9) {
                aVar.a = 4;
            } else if (i == 10) {
                aVar.a = 2;
            }
        }
        synchronized (this.G) {
            synchronized (this.G) {
                this.G.remove(Integer.valueOf(i));
            }
            this.G.add(0, Integer.valueOf(i));
        }
        int iD = d();
        int iC = c();
        if (iC != iD) {
            k(iD);
        }
        sg.bigo.ads.ad.b.c cVar3 = ((q) this).C;
        if (cVar3 != null) {
            cVar3.e(i);
        }
        if (((i == 0) | (i == 1) | (i == 2) | (i == 4) | (i == 5) | (i == 6) | (i == 7) | (i == 8) | (i == 9)) && (cVar = ((q) this).C) != null) {
            ((sg.bigo.ads.core.a.a) cVar.f()).b(SystemClock.elapsedRealtime());
        }
        if (i != 0 && i != 10 && i != 3 && (pVar = this.r) != null) {
            pVar.b();
        }
        switch (iC) {
            case 0:
                sg.bigo.ads.ad.interstitial.multi_img.b bVar = this.i;
                if (bVar != null) {
                    bVar.a(1, 1);
                }
                l lVar = this.L;
                lVar.a(lVar.b);
                return;
            case 1:
                sg.bigo.ads.ad.interstitial.multi_img.b bVarD = ((s) ((i) this).y).D();
                if (bVarD != null) {
                    bVarD.a(2, 1);
                }
                l lVar2 = this.L;
                lVar2.a(lVar2.d);
                w wVar = this.h;
                if (wVar == null || !wVar.d) {
                    j(R.drawable.bigo_ad_ic_close);
                    return;
                }
                return;
            case 2:
            case 8:
            case 9:
                j(R.drawable.bigo_ad_ic_close);
                l lVar3 = this.L;
                lVar3.a(lVar3.e);
                return;
            case 3:
            case 6:
            default:
                return;
            case 4:
                l lVar4 = this.L;
                lVar4.a(lVar4.g);
                return;
            case 5:
                l lVar5 = this.L;
                lVar5.a(lVar5.f);
                w wVar2 = this.h;
                if (wVar2 == null || !wVar2.d) {
                    j(R.drawable.bigo_ad_ic_close);
                    return;
                }
                return;
            case 7:
                l lVar6 = this.L;
                lVar6.a(lVar6.h);
                w wVar3 = this.h;
                if (wVar3 == null || !wVar3.d) {
                    j(R.drawable.bigo_ad_ic_close);
                    return;
                }
                return;
            case 10:
                l lVar7 = this.L;
                lVar7.a(lVar7.c);
                return;
        }
    }

    public final boolean f() {
        FrameLayout.LayoutParams layoutParams;
        int i;
        String str;
        k kVar = ((i) this).y;
        if (kVar != null && (((s) kVar).x instanceof sg.bigo.ads.ad.b.b)) {
            Context context = ((BaseAdActivityImpl) this).I;
            if (context == null) {
                context = ((sg.bigo.ads.ad.c) ((s) kVar).x).b.e;
            }
            if (context != null) {
                o<s> oVar = new o<>((sg.bigo.ads.ad.b.b) ((s) kVar).x, this, new o.b() { // from class: sg.bigo.ads.ad.interstitial.a.9
                    public final void a(@Nullable sg.bigo.ads.ad.b.d dVar) {
                        if (dVar == null) {
                            a.this.ap();
                            return;
                        }
                        s sVar = (s) ((i) a.this).y;
                        s.b bVar = sVar.A;
                        if (bVar != null) {
                            sVar.x = dVar;
                            Map map = bVar.a;
                            Pair pair = map == null ? null : (Pair) map.get(dVar);
                            if (pair != null) {
                                sVar.y = (sg.bigo.ads.ad.interstitial.a.b) pair.first;
                                sVar.z = (sg.bigo.ads.ad.interstitial.a.a) pair.second;
                            }
                        }
                        a aVar = a.this;
                        ((q) aVar).C = dVar;
                        aVar.Q();
                    }
                });
                this.H = oVar;
                oVar.p = this.L;
                ViewGroup viewGroup = (ViewGroup) oVar.b.o(R.id.inter_container);
                if (viewGroup != null) {
                    sg.bigo.ads.api.a.m mVar = oVar.d;
                    if (mVar != null) {
                        List listX = oVar.c.x();
                        if (listX == null || listX.size() == 0) {
                            sg.bigo.ads.common.t.a.a(0, "InterstitialDoubleVideoRenderer", "Failed to start with null ready video list.");
                            oVar.e.a(null);
                            o.c.a("Error native videos");
                        } else {
                            sg.bigo.ads.ad.b.b.a aVar = oVar.c.y;
                            String[] strArr = aVar != null ? aVar.e : new String[]{"", ""};
                            if (listX.size() == 1) {
                                sg.bigo.ads.ad.b.d dVar = (sg.bigo.ads.ad.b.d) listX.get(0);
                                sg.bigo.ads.ad.b.b bVar = oVar.c;
                                if (dVar == bVar.w) {
                                    i = 1;
                                } else {
                                    i = dVar == bVar.x ? 2 : 0;
                                }
                                oVar.a(false, null, dVar, i, false, true);
                            } else {
                                boolean z = oVar.d.a("multi_ads.page_layout") == 2;
                                Context context2 = ((sg.bigo.ads.ad.c) oVar.b.y).b.e;
                                FrameLayout frameLayout = new FrameLayout(context2);
                                oVar.f = frameLayout;
                                viewGroup.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                                View view = new View(context2);
                                sg.bigo.ads.ad.b.d dVar2 = (sg.bigo.ads.ad.b.d) listX.get(0);
                                sg.bigo.ads.ad.b.d dVar3 = (sg.bigo.ads.ad.b.d) listX.get(1);
                                Integer numF = dVar2.F();
                                Integer numF2 = dVar3.F();
                                if (numF == null) {
                                    numF = Integer.valueOf(sg.bigo.ads.common.utils.q.b("#01B5FF", -16776961));
                                }
                                if (numF2 == null) {
                                    numF2 = Integer.valueOf(sg.bigo.ads.common.utils.q.b("#FF0054", -65536));
                                }
                                o.d dVar4 = new o.d((byte) 0);
                                oVar.k = dVar4;
                                GradientDrawable gradientDrawable = new GradientDrawable();
                                gradientDrawable.setGradientType(0);
                                gradientDrawable.setColors(new int[]{numF.intValue(), numF2.intValue()});
                                gradientDrawable.setOrientation(GradientDrawable.Orientation.BR_TL);
                                gradientDrawable.setGradientCenter(0.0f, 0.0f);
                                dVar4.c = numF;
                                dVar4.d = numF2;
                                dVar4.b = gradientDrawable;
                                view.setBackground(gradientDrawable);
                                oVar.q = view;
                                frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
                                LinearLayout linearLayout = new LinearLayout(context2);
                                linearLayout.setOrientation(1);
                                frameLayout.addView(linearLayout);
                                FrameLayout frameLayout2 = new FrameLayout(context2);
                                linearLayout.addView(frameLayout2, new LinearLayout.LayoutParams(-1, sg.bigo.ads.common.utils.e.a(context2, z ? 32 : 50)));
                                if (!z) {
                                    RoundedFrameLayout roundedFrameLayout = new RoundedFrameLayout(context2);
                                    roundedFrameLayout.setCornerRadius(sg.bigo.ads.common.utils.e.a(context2, 16));
                                    roundedFrameLayout.setStrokeWidth(sg.bigo.ads.common.utils.e.a(context2, 1) * 1.5f);
                                    roundedFrameLayout.setStrokeColor(sg.bigo.ads.common.utils.q.b("#7FFFFFFF", -1));
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, sg.bigo.ads.common.utils.e.a(context2, 25), 21);
                                    layoutParams2.rightMargin = sg.bigo.ads.common.utils.e.a(context2, 10);
                                    frameLayout2.addView(roundedFrameLayout, layoutParams2);
                                    FrameLayout frameLayout3 = new FrameLayout(context2);
                                    frameLayout3.setBackgroundColor(sg.bigo.ads.common.utils.q.b("#1C000000", -7829368));
                                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -1);
                                    int iA = sg.bigo.ads.common.utils.e.a(context2, 2);
                                    layoutParams3.setMargins(iA, iA, iA, iA);
                                    roundedFrameLayout.addView(frameLayout3, layoutParams3);
                                    TextView textView = new TextView(context2);
                                    textView.setTextColor(-1);
                                    textView.setTextSize(14.0f);
                                    FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2, 17);
                                    layoutParams4.leftMargin = sg.bigo.ads.common.utils.e.a(context2, 12);
                                    layoutParams4.rightMargin = sg.bigo.ads.common.utils.e.a(context2, 12);
                                    frameLayout3.addView(textView, layoutParams4);
                                    oVar.g = textView;
                                }
                                RoundedFrameLayout roundedFrameLayout2 = new RoundedFrameLayout(context2);
                                roundedFrameLayout2.setCornerRadius(sg.bigo.ads.common.utils.e.a(context2, 6));
                                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -1, 1.0f);
                                layoutParams5.leftMargin = sg.bigo.ads.common.utils.e.a(context2, 10);
                                layoutParams5.rightMargin = sg.bigo.ads.common.utils.e.a(context2, 10);
                                linearLayout.addView(roundedFrameLayout2, layoutParams5);
                                oVar.h = roundedFrameLayout2;
                                oVar.a(context2, roundedFrameLayout2, (sg.bigo.ads.ad.b.d) listX.get(0), strArr[0], oVar.m);
                                FrameLayout frameLayout4 = new FrameLayout(context2);
                                linearLayout.addView(frameLayout4, new LinearLayout.LayoutParams(-1, sg.bigo.ads.common.utils.e.a(context2, z ? 80 : 64)));
                                TextView textView2 = new TextView(context2);
                                textView2.setTextColor(-1);
                                textView2.setTextSize(20.0f);
                                textView2.setTypeface(Typeface.defaultFromStyle(1));
                                textView2.setSingleLine(true);
                                textView2.setText(R.string.bigo_ad_double_video_choose_video);
                                if (z) {
                                    layoutParams = new FrameLayout.LayoutParams(-2, -2, 49);
                                    layoutParams.topMargin = sg.bigo.ads.common.utils.e.a(context2, 16);
                                    frameLayout4.addView(textView2, layoutParams);
                                    TextView textView3 = new TextView(context2);
                                    textView3.setTextColor(sg.bigo.ads.common.utils.q.b("#C8FFFFFF", -1));
                                    textView3.setTextSize(13.0f);
                                    FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, -2, 81);
                                    layoutParams6.bottomMargin = sg.bigo.ads.common.utils.e.a(context2, 18);
                                    frameLayout4.addView(textView3, layoutParams6);
                                    oVar.g = textView3;
                                } else {
                                    layoutParams = new FrameLayout.LayoutParams(-2, -2, 17);
                                    frameLayout4.addView(textView2, layoutParams);
                                }
                                RoundedFrameLayout roundedFrameLayout3 = new RoundedFrameLayout(context2);
                                roundedFrameLayout3.setCornerRadius(sg.bigo.ads.common.utils.e.a(context2, 6));
                                LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -1, 1.0f);
                                layoutParams7.leftMargin = sg.bigo.ads.common.utils.e.a(context2, 10);
                                layoutParams7.rightMargin = sg.bigo.ads.common.utils.e.a(context2, 10);
                                linearLayout.addView(roundedFrameLayout3, layoutParams7);
                                oVar.i = roundedFrameLayout3;
                                oVar.a(context2, roundedFrameLayout3, (sg.bigo.ads.ad.b.d) listX.get(1), strArr[1], oVar.n);
                                linearLayout.addView(new FrameLayout(context2), new LinearLayout.LayoutParams(-1, sg.bigo.ads.common.utils.e.a(context2, 32)));
                                roundedFrameLayout2.post(new o.1(oVar, roundedFrameLayout2, context2));
                                roundedFrameLayout3.post(new o.4(oVar, roundedFrameLayout3, context2));
                                sg.bigo.ads.common.n.d.a(2, new o.5(oVar, mVar));
                                o.c cVar = oVar.a;
                                sg.bigo.ads.ad.b.d dVar5 = oVar.c.w;
                                cVar.a = SystemClock.elapsedRealtime();
                                sg.bigo.ads.core.a.a aVar2 = dVar5 == null ? null : (sg.bigo.ads.core.a.a) dVar5.f();
                                o oVar2 = cVar.d;
                                o.a aVar3 = oVar2.m;
                                int i2 = aVar3.a;
                                int i3 = aVar3.b;
                                o.a aVar4 = oVar2.n;
                                sg.bigo.ads.core.d.b.a(aVar2, true, 1, 0, false, -1L, i2, i3, -1L, aVar4.a, aVar4.b, -1L);
                                l lVar = oVar.p;
                                if (lVar != null) {
                                    lVar.a(lVar.a);
                                }
                            }
                        }
                        return true;
                    }
                    sg.bigo.ads.common.t.a.a(0, "InterstitialDoubleVideoRenderer", "Failed to start with null style config.");
                    str = "Error style config";
                    return true;
                }
                sg.bigo.ads.common.t.a.a(0, "InterstitialDoubleVideoRenderer", "Failed to start with null container.");
                str = "Error container";
                o.c.a(str);
                oVar.e.a(null);
                return true;
            }
        }
        return false;
    }

    public abstract boolean f(boolean z);

    /* JADX WARN: Code duplicated, block: B:61:0x0157 */
    /* JADX WARN: Code duplicated, block: B:78:0x018c */
    /* JADX WARN: Multi-variable type inference failed */
    public void g(@LayoutRes int i) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        final View viewFindViewById;
        Bitmap bitmapA;
        ViewGroup viewGroup3;
        IconListView iconListView;
        sg.bigo.ads.api.a.m mVar;
        super.g(i);
        if (((q) this).D == null) {
            return;
        }
        ((s) ((i) this).y).B = this.L;
        t tVarZ = Z();
        if (tVarZ instanceof sg.bigo.ads.ad.interstitial.d.a) {
            if (tVarZ instanceof sg.bigo.ads.ad.interstitial.d.m) {
                ((sg.bigo.ads.ad.interstitial.d.m) tVarZ).a(this, ((q) this).D, this.h, this.i, this.j);
            } else {
                ((sg.bigo.ads.ad.interstitial.d.a) tVarZ).a(this, ((q) this).D, this.h, this.c, this.j);
            }
            o();
        }
        p();
        q();
        ViewGroup viewGroup4 = ((q) this).D;
        if (viewGroup4 != null) {
            Button button = (Button) viewGroup4.findViewById(R.id.inter_btn_cta);
            TextView textView = (TextView) ((q) this).D.findViewById(R.id.inter_company);
            sg.bigo.ads.api.a.m mVar2 = this.c;
            if (mVar2 != null) {
                int iA = mVar2.a("video_play_page.cta_color");
                int iA2 = this.c.a("endpage.cta_color");
                int iA3 = this.c.a("layer.cta_color");
                this.m = r.a(((s) ((i) this).y).x, iA, null);
                this.n = r.a(((s) ((i) this).y).x, iA2, null);
                this.o = r.a(((s) ((i) this).y).x, iA3, null);
                if (!(Z() instanceof sg.bigo.ads.ad.interstitial.d.a)) {
                    if (button != null) {
                        button.setBackgroundColor(this.m);
                    }
                    if (textView != null) {
                        textView.setTextColor(this.m);
                    }
                }
            }
            if (M() && this.c != null) {
                View viewFindViewById2 = ((q) this).D.findViewById(R.id.inter_media_container);
                int iA4 = this.c.a("video_play_page.background_colour");
                if ((!aq() ? !(iA4 == 3 || iA4 == 4) : !(iA4 == 4 || iA4 == 5)) && viewFindViewById2 != null) {
                    viewFindViewById2.setBackgroundColor(sg.bigo.ads.common.utils.q.b("#66000000", -7829368));
                    TextView textView2 = (TextView) ((q) this).D.findViewById(R.id.inter_warning);
                    if (textView2 != null) {
                        textView2.setTextColor(sg.bigo.ads.common.utils.q.b("#66FFFFFF", -1));
                    }
                }
            }
        }
        if (!(Z() instanceof sg.bigo.ads.ad.interstitial.d.a) && (viewGroup3 = ((q) this).D) != null) {
            View viewFindViewById3 = viewGroup3.findViewById(R.id.inter_download_msg);
            if (viewFindViewById3 != null) {
                f fVar = this.j;
                if (fVar == null || !fVar.d) {
                    viewFindViewById3.setVisibility(8);
                } else {
                    Button button2 = (Button) viewGroup3.findViewById(R.id.inter_btn_cta);
                    if (button2 != null) {
                        button2.setText(R.string.bigo_ad_cta_download_default);
                    }
                    Z().a(viewGroup3, viewFindViewById3, Y(), 8, this.h.i, new View[0]);
                    if (aq()) {
                        iconListView = (IconListView) viewGroup3.findViewById(R.id.inter_iconlist_download_msg_list);
                        if (this.j != null) {
                            if (aq()) {
                                iconListView.setThemeWhite(true);
                            } else {
                                iconListView.setThemeWhite(true);
                            }
                            iconListView.a(this.j);
                            iconListView.setVisibility(0);
                        }
                    }
                }
            } else if (aq()) {
                iconListView = (IconListView) viewGroup3.findViewById(R.id.inter_iconlist_download_msg_list);
                if (this.j != null && iconListView != null) {
                    if (aq() || !M() || (mVar = this.c) == null) {
                        iconListView.setThemeWhite(true);
                    } else {
                        int iA5 = mVar.a("video_play_page.background_colour");
                        iconListView.setThemeWhite(!aq() ? iA5 == 1 : iA5 == 1);
                    }
                    iconListView.a(this.j);
                    iconListView.setVisibility(0);
                }
            }
        }
        r();
        u();
        f(0);
        H();
        ((s) ((i) this).y).E().a(this.d);
        a(((q) this).D);
        x();
        a(((long) this.h.b) * 1000);
        if (aq() && (viewGroup2 = ((q) this).D) != null && (viewFindViewById = viewGroup2.findViewById(R.id.inter_ad_info_card_right_bottom)) != null) {
            ImageView imageView = (ImageView) viewFindViewById.findViewById(R.id.inter_star);
            View viewFindViewById4 = viewFindViewById.findViewById(R.id.bigo_ad_info_card_background);
            if (imageView != null && viewFindViewById4 != 0) {
                f fVar2 = this.j;
                String creativeId = fVar2 != null ? fVar2.c : "";
                if (((q) this).C != null && sg.bigo.ads.common.utils.q.a(creativeId)) {
                    creativeId = ((q) this).C.getCreativeId();
                }
                float fA = (sg.bigo.ads.ad.b.f.a(creativeId, 4) * 0.5f) + 3.5f;
                d dVar = new d();
                TextView textView3 = (TextView) viewFindViewById.findViewById(R.id.inter_title);
                TextView textView4 = (TextView) viewFindViewById.findViewById(R.id.inter_description);
                if (textView3 != null) {
                    dVar.b(textView3);
                }
                if (textView4 != null) {
                    dVar.b(textView4);
                }
                sg.bigo.ads.api.a.m mVar3 = this.c;
                int iA6 = mVar3 != null ? mVar3.a("video_play_page.card_background_colour") : -1;
                if (iA6 == 1) {
                    bitmapA = sg.bigo.ads.common.utils.d.a(((q) this).D.getContext(), fA, R.drawable.bigo_ad_ic_star, R.drawable.bigo_ad_ic_star_normal, R.drawable.bigo_ad_ic_star_half);
                    viewFindViewById4.setBackgroundColor(-1);
                    dVar.a(-1);
                } else {
                    if (iA6 == 2) {
                        viewFindViewById4.setBackgroundColor(-16777216);
                        dVar.a(-16777216);
                    } else {
                        sg.bigo.ads.ad.interstitial.e.b bVar = new sg.bigo.ads.ad.interstitial.e.b(sg.bigo.ads.common.utils.e.a(imageView.getContext(), 12), 0.0f, new sg.bigo.ads.ad.interstitial.e.a.b() { // from class: sg.bigo.ads.ad.interstitial.a.15
                        }.a());
                        Drawable drawableA = bVar.a();
                        if (drawableA != null) {
                            viewFindViewById4.setBackground(drawableA);
                        } else if (viewFindViewById4 instanceof sg.bigo.ads.common.view.a.c) {
                            ((sg.bigo.ads.common.view.a.c) viewFindViewById4).setBlurStyle(bVar);
                        }
                    }
                    bitmapA = sg.bigo.ads.common.utils.d.a(((q) this).D.getContext(), fA, R.drawable.bigo_ad_ic_star_white, R.drawable.bigo_ad_ic_star_normal, R.drawable.bigo_ad_ic_star_half_white);
                }
                if (bitmapA != null) {
                    imageView.setImageBitmap(bitmapA);
                    imageView.setVisibility(0);
                }
            }
            viewFindViewById.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.16
                @Override // java.lang.Runnable
                public final void run() {
                    AnimationSet animationSet = new AnimationSet(true);
                    Interpolator interpolatorA = sg.bigo.ads.common.utils.b.a(2);
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                    alphaAnimation.setDuration(300L);
                    alphaAnimation.setInterpolator(interpolatorA);
                    animationSet.addAnimation(alphaAnimation);
                    ScaleAnimation scaleAnimation = new ScaleAnimation(0.1f, 1.0f, 0.1f, 1.0f, 1, 1.0f, 1, 1.0f);
                    scaleAnimation.setDuration(300L);
                    alphaAnimation.setInterpolator(interpolatorA);
                    animationSet.addAnimation(scaleAnimation);
                    viewFindViewById.startAnimation(animationSet);
                }
            });
        }
        if (M() && (viewGroup = ((q) this).D) != null) {
            TextView textView5 = (TextView) viewGroup.findViewById(R.id.inter_title);
            TextView textView6 = (TextView) ((q) this).D.findViewById(R.id.inter_description);
            sg.bigo.ads.api.a.m mVar4 = this.c;
            int i2 = (mVar4 != null ? mVar4.a("video_play_page.background_colour") : -1) == 1 ? -16777216 : -1;
            if (textView5 != null) {
                textView5.setTextColor(i2);
            }
            if (textView6 != null) {
                textView6.setTextColor(i2);
            }
        }
        Activity activity = ((BaseAdActivityImpl) this).I;
        k kVar = ((i) this).y;
        this.r = new p(activity, ((s) kVar).x, ((s) kVar).E(), this.c, aq(), this.j, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.11
            @Override // java.lang.Runnable
            public final void run() {
                AdCountDownButton adCountDownButton = ((i) a.this).A;
                if (adCountDownButton != null) {
                    adCountDownButton.setAlpha(0.0f);
                }
                a.this.f(10);
            }
        }, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.12
            @Override // java.lang.Runnable
            public final void run() {
                AdCountDownButton adCountDownButton = ((i) a.this).A;
                if (adCountDownButton != null) {
                    adCountDownButton.setAlpha(1.0f);
                }
                a aVar = a.this;
                aVar.f(aVar.d());
                a.this.ao();
                if (a.this.c() == 0) {
                    a.this.h();
                }
            }
        }, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.13
            @Override // java.lang.Runnable
            public final void run() {
                a.this.d(false);
            }
        });
        sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.14
            @Override // java.lang.Runnable
            public final void run() {
                p pVar = a.this.r;
                sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Active mid page.");
                sg.bigo.ads.api.a.m mVar5 = pVar.d;
                Context context = pVar.a;
                if (mVar5 == null) {
                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Inactive mid page due to empty style config.");
                    return;
                }
                if (context == null) {
                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Inactive mid page due to empty context.");
                    return;
                }
                int iA7 = mVar5.a("mid_page.show_time");
                if (iA7 != -1 && iA7 != 0 && iA7 != 3 && iA7 != 5 && iA7 != 10) {
                    iA7 = 0;
                }
                pVar.E = iA7;
                if (iA7 == 0) {
                    pVar.i = false;
                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Inactive mid page due to show_time in config.");
                    return;
                }
                p.d dVar2 = pVar.A;
                dVar2.b = mVar5.a("mid_page.pop_layout");
                dVar2.a = mVar5.a("mid_page.pop_method");
                dVar2.c = mVar5.a("mid_page.cta_color");
                p.a aVar = pVar.z;
                aVar.p = pVar;
                aVar.e = mVar5.c("mid_page.is_cta_show_animation");
                aVar.a = mVar5.a("mid_page.click_type");
                aVar.b = mVar5.c("mid_page.ad_component_clickable_switch");
                aVar.c = mVar5.c("mid_page.media_view_clickable_switch");
                aVar.d = mVar5.c("mid_page.other_space_clickable_switch");
                int iA8 = mVar5.a("mid_page.below_area_dp");
                if (iA8 > 0) {
                    aVar.f = sg.bigo.ads.common.utils.e.a(context, iA8);
                }
                aVar.g = mVar5.a("mid_page.below_area_clickable") == 1;
                int iA9 = mVar5.a("mid_page.up_area_dp");
                if (iA9 > 0) {
                    aVar.h = sg.bigo.ads.common.utils.e.a(context, iA9);
                }
                aVar.i = mVar5.a("mid_page.up_area_clickable") == 1;
                aVar.j = sg.bigo.ads.common.utils.e.c(context);
                aVar.n = new View(context);
                aVar.o = new View(context);
                Context context2 = pVar.a;
                sg.bigo.ads.ad.b.c cVar = pVar.b;
                sg.bigo.ads.api.core.c cVar2 = pVar.c;
                if (pVar.a(context2, cVar, cVar2, pVar.d)) {
                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Start render mid page.");
                    int i3 = pVar.A.a;
                    ArrayList arrayList = new ArrayList();
                    if (pVar.o) {
                        arrayList.add(2);
                    } else {
                        if (i3 == 1) {
                            arrayList.add(1);
                        }
                        if (i3 == 2) {
                            arrayList.add(1);
                            arrayList.add(2);
                            arrayList.add(3);
                            arrayList.add(4);
                        }
                        if (i3 == 3) {
                            arrayList.add(2);
                        }
                        if (i3 == 4) {
                            arrayList.add(2);
                            arrayList.add(3);
                            arrayList.add(1);
                            arrayList.add(4);
                        }
                        if (i3 == 5) {
                            arrayList.add(2);
                            arrayList.add(3);
                            arrayList.add(4);
                        }
                        if (i3 == 6) {
                            arrayList.add(3);
                        }
                        if (i3 == 7) {
                            arrayList.add(3);
                            arrayList.add(2);
                            arrayList.add(1);
                            arrayList.add(4);
                        }
                        if (i3 == 8) {
                            arrayList.add(3);
                            arrayList.add(2);
                            arrayList.add(4);
                        }
                        if (i3 == 9) {
                        }
                        pVar.t = arrayList;
                        sg.bigo.ads.common.n.d.b(new p.3(pVar, context2, cVar, cVar2));
                    }
                    arrayList.add(4);
                    pVar.t = arrayList;
                    sg.bigo.ads.common.n.d.b(new p.3(pVar, context2, cVar, cVar2));
                }
                p.1 r4 = new p.1(pVar);
                int i4 = pVar.E;
                if (i4 <= 0) {
                    if (i4 != -1) {
                        sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Mid page can not be shown due to invalid show delay.");
                        return;
                    }
                    sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Mid page will be shown after video completion.");
                    pVar.w = r4;
                    pVar.a();
                    return;
                }
                pVar.u = ((long) i4) * 1000;
                sg.bigo.ads.common.t.a.a(0, 3, "InterstitialMidPageRenderer", "Mid page will be shown after " + pVar.E + "s.");
                pVar.v = r4;
                pVar.a(pVar.u);
                pVar.a();
            }
        });
    }

    public final boolean g() {
        return ad();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00c7 */
    /* JADX WARN: Code duplicated, block: B:51:0x00dc */
    /* JADX WARN: Code duplicated, block: B:53:? */
    public void h() {
        l lVar;
        sg.bigo.ads.core.a.a aVarE;
        int i;
        sg.bigo.ads.ad.interstitial.e.c cVar;
        sg.bigo.ads.ad.interstitial.g.a aVar;
        super.h();
        int iC = c();
        p pVar = this.r;
        if (pVar != null) {
            pVar.c();
        }
        o<s> oVar = this.H;
        if (oVar != null && !oVar.l) {
            o.e eVar = oVar.j;
            if (eVar != null) {
                eVar.a.c();
            }
            o.c cVar2 = oVar.a;
            if (cVar2 != null && cVar2.b != 0) {
                cVar2.c += SystemClock.elapsedRealtime() - cVar2.b;
            }
            l lVar2 = oVar.p;
            if (lVar2 != null) {
                lVar2.a(oVar.c.f(), lVar2.a);
            }
        }
        if (iC == 0) {
            lVar = this.L;
            aVarE = ((s) ((i) this).y).E();
            i = lVar.b;
        } else if (iC == 10) {
            lVar = this.L;
            aVarE = ((s) ((i) this).y).E();
            i = lVar.c;
        } else if (iC == 1) {
            lVar = this.L;
            aVarE = ((s) ((i) this).y).E();
            i = lVar.d;
        } else if (iC == 2 || iC == 8 || iC == 9) {
            lVar = this.L;
            aVarE = ((s) ((i) this).y).E();
            i = lVar.e;
        } else if (iC == 5) {
            lVar = this.L;
            aVarE = ((s) ((i) this).y).E();
            i = lVar.f;
        } else {
            if (iC != 4) {
                if (iC == 7) {
                    lVar = this.L;
                    aVarE = ((s) ((i) this).y).E();
                    i = lVar.h;
                }
                cVar = this.s;
                if (cVar != null) {
                    cVar.l = false;
                    sg.bigo.ads.ad.interstitial.e.c.b(cVar.k, cVar.i);
                    sg.bigo.ads.ad.interstitial.e.c.b(cVar.j, cVar.h);
                }
                aVar = this.t;
                if (aVar != null) {
                    aVar.b();
                }
            }
            lVar = this.L;
            aVarE = ((s) ((i) this).y).E();
            i = lVar.g;
        }
        lVar.a(aVarE, i);
        cVar = this.s;
        if (cVar != null) {
            cVar.l = false;
            sg.bigo.ads.ad.interstitial.e.c.b(cVar.k, cVar.i);
            sg.bigo.ads.ad.interstitial.e.c.b(cVar.j, cVar.h);
        }
        aVar = this.t;
        if (aVar != null) {
            aVar.b();
        }
    }

    public final boolean i() {
        return ad();
    }

    public void j() {
        l lVar;
        sg.bigo.ads.core.a.a aVarE;
        int i;
        l lVar2;
        sg.bigo.ads.core.a.a aVarE2;
        int i2;
        super.j();
        int iC = c();
        p pVar = this.r;
        if (pVar != null) {
            pVar.d();
        }
        o<s> oVar = this.H;
        if (oVar != null && !oVar.l) {
            o.e eVar = oVar.j;
            if (eVar != null) {
                eVar.a.d();
            }
            o.c cVar = oVar.a;
            if (cVar != null) {
                cVar.b = SystemClock.elapsedRealtime();
            }
            l lVar3 = oVar.p;
            if (lVar3 != null) {
                sg.bigo.ads.api.core.c cVarF = oVar.c.f();
                o.a aVar = oVar.m;
                int i3 = aVar.a;
                int i4 = aVar.b;
                o.a aVar2 = oVar.n;
                lVar3.a(cVarF, lVar3.a, i3, i4, aVar2.a, aVar2.b);
            }
        }
        if (iC == 0) {
            l lVar4 = this.L;
            lVar4.a(((s) ((i) this).y).E(), lVar4.b, -1, -1, -1, -1);
        } else {
            if (iC == 10) {
                lVar2 = this.L;
                aVarE2 = ((s) ((i) this).y).E();
                i2 = lVar2.c;
            } else {
                if (iC == 1) {
                    lVar = this.L;
                    aVarE = ((s) ((i) this).y).E();
                    i = lVar.d;
                } else if (iC == 2 || iC == 8 || iC == 9) {
                    lVar = this.L;
                    aVarE = ((s) ((i) this).y).E();
                    i = lVar.e;
                } else if (iC == 5) {
                    lVar2 = this.L;
                    aVarE2 = ((s) ((i) this).y).E();
                    i2 = lVar2.f;
                } else if (iC == 4) {
                    lVar2 = this.L;
                    aVarE2 = ((s) ((i) this).y).E();
                    i2 = lVar2.g;
                } else if (iC == 7) {
                    lVar2 = this.L;
                    aVarE2 = ((s) ((i) this).y).E();
                    i2 = lVar2.h;
                }
                lVar.a(aVarE, i, -1, -1, -1, -1);
            }
            lVar2.a(aVarE2, i2, -1, -1, -1, -1);
        }
        sg.bigo.ads.ad.interstitial.e.c cVar2 = this.s;
        if (cVar2 != null) {
            cVar2.l = true;
            sg.bigo.ads.ad.interstitial.e.c.a(cVar2.k, cVar2.i);
            sg.bigo.ads.ad.interstitial.e.c.a(cVar2.j, cVar2.h);
        }
        sg.bigo.ads.ad.interstitial.g.a aVar3 = this.t;
        if (aVar3 != null) {
            aVar3.c();
        }
    }

    public final boolean k() {
        Object objZ = Z();
        if (objZ instanceof sg.bigo.ads.ad.interstitial.f.c) {
            return ((sg.bigo.ads.ad.interstitial.f.c) objZ).J();
        }
        return false;
    }

    public final boolean l() {
        if (c() != 0 || !this.P) {
            return false;
        }
        Object objZ = Z();
        if (objZ instanceof sg.bigo.ads.ad.interstitial.f.c) {
            return ((sg.bigo.ads.ad.interstitial.f.c) objZ).K();
        }
        return false;
    }

    @CallSuper
    public void m() {
        super.m();
        this.f43l = ((s) ((i) this).y).E().i();
        sg.bigo.ads.api.a.m mVarE = ((s) ((i) this).y).E().e();
        this.c = mVarE;
        if (mVarE != null) {
            this.d = true;
        }
        this.b = ((s) ((i) this).y).E().d().q();
        this.h = b();
        sg.bigo.ads.api.a.m mVar = this.c;
        if (mVar == null || !this.d) {
            sg.bigo.ads.api.a.m mVar2 = this.b;
            if (mVar2 != null) {
                a(mVar2);
                return;
            }
            return;
        }
        sg.bigo.ads.ad.interstitial.g.a aVarA = sg.bigo.ads.ad.interstitial.g.a.a(((BaseAdActivityImpl) this).I, ((q) this).C, mVar, aq());
        this.t = aVarA;
        this.s = new sg.bigo.ads.ad.interstitial.e.c((s) ((i) this).y, this.c, aVarA);
        a(this.c);
        ((sg.bigo.ads.ad.c) ((q) this).C).t = new WeakReference(this);
    }

    public final int n() {
        sg.bigo.ads.api.a.m mVar = this.c;
        if (mVar == null) {
            return 0;
        }
        if (this.d) {
            return mVar.a("video_play_page.ad_component_layout");
        }
        return 1;
    }

    @NonNull
    public final h.a o() {
        int i;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        sg.bigo.ads.api.a.m mVar = this.c;
        if (mVar != null) {
            int iA = this.d ? mVar.a("video_play_page.below_area_dp") : 0;
            boolean z3 = this.d && this.c.a("video_play_page.below_area_clickable") == 1;
            int iA2 = this.d ? this.c.a("video_play_page.up_area_dp") : 0;
            boolean z4 = this.d && this.c.a("video_play_page.up_area_clickable") == 1;
            int iA3 = this.c.a("video_play_page.click_type");
            a(((q) this).D, iA, z3, iA2, z4, 8, iA3);
            i = iA;
            z = z3;
            i2 = iA2;
            z2 = z4;
            i3 = iA3;
        } else {
            i = 0;
            z = false;
            i2 = 0;
            z2 = false;
            i3 = 0;
        }
        return new h.a(i, z, i2, z2, i3);
    }

    public void p() {
        int i;
        sg.bigo.ads.api.a.m mVar = this.c;
        if (mVar == null || !this.d) {
            return;
        }
        int iA = mVar.a("video_play_page.close_button_style");
        if (iA == 2) {
            i = R.drawable.bigo_ad_ic_close2;
        } else if (iA == 3) {
            i = R.drawable.bigo_ad_ic_close3;
        } else if (iA != 4) {
            i = iA != 5 ? R.drawable.bigo_ad_ic_close : R.drawable.bigo_ad_ic_close5;
        } else {
            i = R.drawable.bigo_ad_ic_close4;
        }
        j(i);
    }

    public void q() {
        int iB;
        if ((((s) ((i) this).y).E() instanceof sg.bigo.ads.core.a.a) && ((s) ((i) this).y).y()) {
            final sg.bigo.ads.core.a.a aVarE = ((s) ((i) this).y).E();
            this.p.set(!aVarE.aY());
            if (this.p.get() && aVarE.bg() == null && (iB = w.b(this.h.n)) > 0) {
                sg.bigo.ads.common.utils.n nVar = new sg.bigo.ads.common.utils.n(((long) iB) * 1000) { // from class: sg.bigo.ads.ad.interstitial.a.2
                    public final void a() {
                        aVarE.bb();
                        a aVar = a.this;
                        aVar.a(aVar.f45x, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.a.2.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                a.this.s();
                            }
                        });
                    }

                    public final void a(long j) {
                    }
                };
                this.f45x = nVar;
                nVar.c();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00d1 */
    @CallSuper
    public void r() {
        YandexWarningTextView yandexWarningTextView;
        ViewGroup viewGroup = ((q) this).D;
        sg.bigo.ads.ad.b.c cVar = ((q) this).C;
        if (viewGroup == null || cVar == null) {
            return;
        }
        sg.bigo.ads.api.c.b.a(aq());
        if (t() && ((s) ((i) this).y).E().w() == 2) {
            sg.bigo.ads.api.c.b.a();
        }
        ViewGroup viewGroup2 = ((q) this).D;
        if (viewGroup2 != null) {
            int i = R.id.inter_media;
            MediaView mediaView = (MediaView) viewGroup2.findViewById(i);
            if (mediaView != null && M()) {
                mediaView.setImageBlurBorder(false);
                ViewGroup viewGroup3 = ((q) this).D;
                sg.bigo.ads.ad.b.c cVar2 = ((q) this).C;
                if (viewGroup3 != null && (yandexWarningTextView = (YandexWarningTextView) viewGroup3.findViewById(R.id.inter_warning)) != null) {
                    if (cVar2 == null || ((sg.bigo.ads.core.a.a) cVar2.f()).B() == null || ((sg.bigo.ads.core.a.a) cVar2.f()).B().f() < 0) {
                        yandexWarningTextView.setVisibility(8);
                    } else {
                        int iF = ((sg.bigo.ads.core.a.a) cVar2.f()).B().f();
                        View viewFindViewById = viewGroup3.findViewById(R.id.inter_ad_info_exclude_warning);
                        MediaView mediaView2 = (MediaView) viewGroup3.findViewById(i);
                        RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) viewGroup3.findViewById(R.id.inter_media_layout);
                        float f = iF * 0.01f;
                        float f2 = f > 0.15f ? 0.15f : f;
                        if (viewFindViewById != null) {
                            yandexWarningTextView.setIsHorizontal(false);
                            sg.bigo.ads.common.utils.u.a(viewFindViewById, new r.1(viewFindViewById, yandexWarningTextView, roundedFrameLayout, f2, viewGroup3, cVar2, mediaView2, iF));
                        } else if (iF != 0) {
                            yandexWarningTextView.setIsHorizontal(true);
                            yandexWarningTextView.post(new r.2(yandexWarningTextView, f2, cVar2, roundedFrameLayout, mediaView2));
                        } else {
                            yandexWarningTextView.setVisibility(8);
                        }
                    }
                }
            }
        }
        Z().a(viewGroup, viewGroup, Y(), S() ? 8 : 1, this.h.i, ((i) this).A);
    }

    public void s() {
    }

    public boolean t() {
        if (!this.d) {
            return false;
        }
        switch (n()) {
            case 6:
                this.g = false;
                this.f = false;
                return !aq();
            case 7:
            case 8:
            case 9:
                this.g = false;
                this.f = false;
                return true;
            case 10:
                this.g = false;
                this.f = true;
                return true;
            case 11:
            case 12:
                this.g = true;
                this.f = false;
                return true;
            default:
                this.g = false;
                this.f = false;
                return false;
        }
    }

    public void u() {
        sg.bigo.ads.api.a.m mVar;
        if (this.d && (mVar = this.c) != null) {
            long jA = ((long) mVar.a("video_play_page.guided_click_gesture_show_time")) * 1000;
            if (jA == 0) {
                return;
            }
            this.f44v = new AnonymousClass3(jA);
        }
    }

    public final void v() {
        View viewFindViewById;
        ViewGroup viewGroup = ((q) this).D;
        if (viewGroup == null || (viewFindViewById = viewGroup.findViewById(R.id.inter_slide_gesture_contain)) == null) {
            return;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(500L);
        alphaAnimation.setAnimationListener(new c.10(viewFindViewById));
        viewFindViewById.startAnimation(alphaAnimation);
        viewFindViewById.setVisibility(8);
    }

    public final void w() {
        View viewFindViewById = ((q) this).D.findViewById(R.id.inter_slide_gesture_contain);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setTag(16);
        viewFindViewById.setOnTouchListener(new View.OnTouchListener() { // from class: sg.bigo.ads.ad.interstitial.a.4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    a.this.R = (int) motionEvent.getX();
                    a.this.S = (int) motionEvent.getY();
                } else if (action == 1 && a.a(a.this.R, a.this.S, (int) motionEvent.getX(), (int) motionEvent.getY()) > 10.0d) {
                    a.this.v();
                    ((s) ((i) a.this).y).x.a((int) motionEvent.getX(), (int) motionEvent.getY(), a.this.R, a.this.S, 8, ((Integer) view.getTag()).intValue());
                }
                return true;
            }
        });
    }

    @CallSuper
    public void x() {
        AdCountDownButton adCountDownButton = ((i) this).A;
        if (adCountDownButton == null) {
            return;
        }
        sg.bigo.ads.common.e.a.a(adCountDownButton, this.O);
    }

    public void y() {
        AdCountDownButton adCountDownButton = ((i) this).A;
        if (adCountDownButton == null) {
            return;
        }
        if (adCountDownButton.getVisibility() != 0) {
            ((i) this).A.setVisibility(0);
            c.b(((i) this).A);
        }
        if (c() == 0) {
            int i = this.h.c;
            int iB = (i >= 0 || ((s) ((i) this).y).E().x() == 4) ? i : 0;
            if (((s) ((i) this).y).y()) {
                sg.bigo.ads.core.a.a aVarE = ((s) ((i) this).y).E();
                if (this.p.get() && aVarE.bg() == null) {
                    iB = w.b(this.h.n);
                }
            }
            ((i) this).A.a(iB, (AdCountDownButton.b) null);
        }
    }

    public final void z() {
        AdCountDownButton adCountDownButton = ((i) this).A;
        if (adCountDownButton == null || adCountDownButton.getVisibility() != 0) {
            return;
        }
        ((i) this).A.clearAnimation();
        ((i) this).A.setVisibility(4);
    }
}
