package sg.bigo.ads.ad.interstitial;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicBoolean;
import me.tatarka.bindingcollectionadapter2.recyclerview.R$styleable;
import sg.bigo.ads.R;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.core.BaseAdActivityImpl;
import sg.bigo.ads.common.view.RoundedFrameLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class x extends a {
    public boolean G;
    private boolean H;
    private final AtomicBoolean L;
    private boolean M;

    /* JADX INFO: renamed from: sg.bigo.ads.ad.interstitial.x$1, reason: invalid class name */
    public class AnonymousClass1 extends sg.bigo.ads.common.utils.n {
        public final /* synthetic */ View a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, View view) {
            super(j, 1000L);
            this.a = view;
        }

        public final void a() {
            x xVar = x.this;
            xVar.a(((a) xVar).u, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.x.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass1.this.a.setVisibility(0);
                    c.a(AnonymousClass1.this.a, new sg.bigo.ads.common.utils.b.c() { // from class: sg.bigo.ads.ad.interstitial.x.1.1.1
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            if (x.this.E == null || anonymousClass1.a.getTop() <= 0 || x.this.E.getBottom() <= AnonymousClass1.this.a.getTop() || !(x.this.E.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
                                return;
                            }
                            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) x.this.E.getLayoutParams();
                            layoutParams.addRule(8, 0);
                            layoutParams.addRule(2, R.id.inter_ad_info);
                            x.this.E.setLayoutParams(layoutParams);
                        }
                    });
                    x.this.E();
                    x.this.ae();
                }
            });
        }

        public final void a(long j) {
        }
    }

    public x(@NonNull Activity activity) {
        super(activity);
        this.H = false;
        this.G = true;
        this.L = new AtomicBoolean(false);
    }

    public static /* synthetic */ void a(x xVar, ViewGroup viewGroup) {
        final MediaView mediaView;
        if (viewGroup == null || (mediaView = (MediaView) viewGroup.findViewById(R.id.inter_media)) == null) {
            return;
        }
        sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.x.5
            @Override // java.lang.Runnable
            public final void run() {
                if (sg.bigo.ads.ad.c.a(x.this.y)) {
                    return;
                }
                MediaView mediaView2 = mediaView;
                View image = mediaView2.getImage();
                float fB = mediaView2.b(mediaView2.getHeight(), mediaView2.getWidth());
                AnimationSet animationSet = new AnimationSet(true);
                float f = fB * 1.5f;
                ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, f, 1.0f, f, 1, 0.5f, 1, 0.5f);
                scaleAnimation.setDuration(500L);
                scaleAnimation.setStartOffset(300L);
                scaleAnimation.setInterpolator(sg.bigo.ads.common.utils.b.a(3));
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.5f);
                alphaAnimation.setDuration(500L);
                alphaAnimation.setStartOffset(300L);
                animationSet.setFillAfter(true);
                animationSet.addAnimation(scaleAnimation);
                animationSet.addAnimation(alphaAnimation);
                animationSet.setAnimationListener(new c.12(mediaView2, fB));
                if (image != null) {
                    image.startAnimation(animationSet);
                }
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ae() {
        final View viewFindViewById;
        sg.bigo.ads.api.a.m mVar;
        if ((Z() instanceof sg.bigo.ads.ad.interstitial.d.a) || (viewFindViewById = this.D.findViewById(R.id.inter_btn_cta_layout)) == null) {
            return;
        }
        boolean z = ((a) this).d;
        if (!z || (mVar = ((a) this).c) == null) {
            if (z) {
                return;
            }
            ((a) this).k.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.x.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (sg.bigo.ads.ad.c.a(x.this.y)) {
                        return;
                    }
                    c.e(viewFindViewById);
                }
            }, ((long) ((a) this).b.a("interstitial_image_style.main_page.cta_impression")) * 1000);
        } else if (mVar.c("video_play_page.is_cta_show_animation")) {
            c.e(viewFindViewById);
        }
    }

    private void af() {
        Z().a();
        sg.bigo.ads.common.utils.n nVar = ((a) this).u;
        if (nVar != null) {
            nVar.b();
        }
        if (this.L.get()) {
            c(new Object[]{((a) this).u, Z()});
        }
    }

    private void b(final ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        viewGroup.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.x.4
            @Override // java.lang.Runnable
            public final void run() {
                x xVar = x.this;
                if (!((a) xVar).d || ((a) xVar).c == null || sg.bigo.ads.ad.c.a(xVar.y) || !((a) x.this).c.c("video_play_page.img_animation")) {
                    return;
                }
                x.a(x.this, viewGroup);
            }
        }, 100L);
    }

    public final void H() {
        if (((a) this).h.j == 2) {
            sg.bigo.ads.common.utils.n nVar = new sg.bigo.ads.common.utils.n() { // from class: sg.bigo.ads.ad.interstitial.x.3
                public final void a() {
                    ((a) x.this).e = true;
                    sg.bigo.ads.common.t.a.a(0, 4, "Interstitial Static", "auto click after 5s");
                    if (x.this.M) {
                        return;
                    }
                    ((s) x.this.y).x.a(8, 22);
                }

                public final void a(long j) {
                }
            };
            ((a) this).w = nVar;
            nVar.c();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public int R() {
        if (!((a) this).d) {
            int iA = ((a) this).b.a("interstitial_image_style.image_format");
            if (iA == 1) {
                return R.layout.bigo_ad_activity_interstitial_native_top;
            }
            return iA == 2 ? R.layout.bigo_ad_activity_interstitial_bottom_card : R.layout.bigo_ad_activity_interstitial_native_center;
        }
        int iN = n();
        if (aq()) {
            if (iN == 1) {
                return R.layout.bigo_ad_activity_interstitial_style_landscape_1;
            }
            if (iN == 3) {
                return R.layout.bigo_ad_activity_interstitial_style_landscape_3;
            }
            if (iN != 4) {
                return iN != 5 ? R.layout.bigo_ad_activity_interstitial_style_landscape_2 : R.layout.bigo_ad_activity_interstitial_percent_warning_landscape;
            }
            return R.layout.bigo_ad_activity_interstitial_style_landscape_4;
        }
        switch (iN) {
            case 2:
                return R.layout.bigo_ad_activity_interstitial_rich_video_2;
            case 3:
                return R.layout.bigo_ad_activity_interstitial_rich_video_3;
            case 4:
                return R.layout.bigo_ad_activity_interstitial_rich_video_4;
            case 5:
                return R.layout.bigo_ad_activity_interstitial_rich_video_5;
            case 6:
                return R.layout.bigo_ad_activity_interstitial_rich_video_download_6;
            case 7:
                return R.layout.bigo_ad_activity_interstitial_rich_video_download_7;
            case 8:
                return R.layout.bigo_ad_activity_interstitial_rich_video_download_8;
            case 9:
                return R.layout.bigo_ad_activity_interstitial_rich_video_download_9;
            case 10:
                return R.layout.bigo_ad_activity_interstitial_rich_video_download_10;
            case 11:
                return R.layout.bigo_ad_activity_interstitial_rich_video_download_11;
            case R$styleable.RecyclerView_itemBinding /* 12 */:
                return R.layout.bigo_ad_activity_interstitial_rich_video_download_12;
            case R$styleable.RecyclerView_layoutManager /* 13 */:
            case R$styleable.RecyclerView_stackFromEnd /* 18 */:
                return R.layout.bigo_ad_activity_interstitial_rich_video_multi_img_13;
            case R$styleable.RecyclerView_lineManager /* 14 */:
                return R.layout.bigo_ad_activity_interstitial_rich_video_multi_img_14;
            case R$styleable.RecyclerView_normalAdapter /* 15 */:
                return R.layout.bigo_ad_activity_interstitial_rich_video_multi_img_15;
            case R$styleable.RecyclerView_reverseLayout /* 16 */:
                return R.layout.bigo_ad_activity_interstitial_rich_video_multi_img_16;
            case R$styleable.RecyclerView_spanCount /* 17 */:
                return R.layout.bigo_ad_activity_interstitial_rich_video_multi_img_17;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
                return R.layout.bigo_ad_activity_interstitial_rich_video_19_29;
            case 30:
                return R.layout.bigo_ad_activity_interstitial_percent_warning;
            case 31:
            case 32:
                return r.a(r.a(this.C), iN);
            default:
                return R.layout.bigo_ad_activity_interstitial_rich_video;
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public final boolean S() {
        return ((a) this).d;
    }

    @Override // sg.bigo.ads.ad.interstitial.f.b.InterfaceC0019b
    public final void a(int i) {
        super.a(i);
        this.M = true;
        sg.bigo.ads.common.utils.n nVar = ((a) this).w;
        if (nVar != null) {
            nVar.b();
            ((a) this).w = null;
        }
        if (c() == 0 && i == 0 && k() && !l()) {
            Z().b = new e.a() { // from class: sg.bigo.ads.ad.interstitial.x.7
                @Override // sg.bigo.ads.ad.interstitial.e.a
                public final boolean a(Runnable runnable) {
                    x xVar = x.this;
                    return xVar.a(xVar.Z(), runnable);
                }
            };
            p pVar = ((a) this).r;
            if (pVar != null) {
                pVar.C = new p.c() { // from class: sg.bigo.ads.ad.interstitial.x.8
                    public final boolean a(Runnable runnable) {
                        x xVar = x.this;
                        return xVar.a(((a) xVar).r, runnable);
                    }
                };
            }
            this.L.set(true);
            a(new Object[]{((a) this).u, Z(), ((a) this).r});
        }
    }

    public void ad() {
        MediaView mediaView;
        ViewGroup viewGroup = this.D;
        if (viewGroup == null || (mediaView = (MediaView) viewGroup.findViewById(R.id.inter_media)) == null) {
            return;
        }
        if (!this.G) {
            mediaView.setMediaAreaClickable(false);
        }
        if (mediaView instanceof MaximumHeightMediaView) {
            ((MaximumHeightMediaView) mediaView).setMaxHeight(sg.bigo.ads.common.utils.e.c(((BaseAdActivityImpl) this).I) - sg.bigo.ads.common.utils.e.a(((BaseAdActivityImpl) this).I, 292));
        }
        I();
    }

    @NonNull
    public w b() {
        w wVar = new w();
        sg.bigo.ads.api.a.m mVar = ((a) this).c;
        if (mVar == null) {
            ((a) this).d = false;
            wVar.a = ((a) this).b.c("interstitial_image_style.main_page.is_global_click");
            wVar.b = ((a) this).b.a("interstitial_image_style.main_page.impression_close_seconds");
            wVar.c = ((a) this).b.a("interstitial_image_style.main_page.close_click_seconds");
            wVar.d = ((a) this).b.c("interstitial_image_style.main_page.is_jump_layer");
            wVar.e = ((a) this).b.a("interstitial_image_style.layer.impression_layer_close_seconds");
            wVar.j = 1;
            return wVar;
        }
        ((a) this).d = true;
        boolean zC = mVar.c("video_play_page.media_view_clickable_switch");
        wVar.f = zC;
        this.G = zC;
        wVar.h = ((a) this).c.c("video_play_page.ad_component_clickable_switch");
        wVar.g = ((a) this).c.c("video_play_page.other_space_clickable_switch");
        wVar.i = ((a) this).c.a("video_play_page.click_type");
        wVar.k = ((a) this).c.c("layer.other_space_clickable_switch");
        wVar.f35l = ((a) this).c.a("layer.click_type");
        wVar.a = false;
        wVar.b = 0;
        wVar.c = ((a) this).c.a("video_play_page.force_staying_time");
        wVar.d = ((a) this).c.c("layer.is_show_layer");
        wVar.e = ((a) this).c.a("layer.force_staying_time");
        wVar.j = ((a) this).c.a("video_play_page.auto_click");
        return wVar;
    }

    public final void b(boolean z) {
        super.b(z);
        af();
    }

    @Override // sg.bigo.ads.ad.interstitial.f.b.InterfaceC0019b
    public final void d(int i) {
        super.d(i);
        if (c() != 0) {
            af();
        }
        if (this.L.compareAndSet(true, false)) {
            b(new Object[]{((a) this).u, Z(), ((a) this).r});
            e();
        }
    }

    public boolean f(boolean z) {
        p pVar;
        int iC = c();
        if (iC != 0 && iC != 10) {
            return z;
        }
        v();
        b(true);
        if (iC != 10 && (pVar = ((a) this).r) != null && (pVar.y.a() || ((a) this).r.D)) {
            f(10);
            return false;
        }
        boolean zA = A();
        if (zA) {
            sg.bigo.ads.core.d.b.a((sg.bigo.ads.api.core.c) ((s) this.y).f(), 9, 2);
        }
        return z && !zA;
    }

    @Override // sg.bigo.ads.ad.interstitial.q, sg.bigo.ads.ad.interstitial.i
    public void g(@LayoutRes int i) {
        super.g(i);
        if (this.D == null) {
            return;
        }
        a(false);
        t tVarZ = Z();
        if (!(tVarZ instanceof sg.bigo.ads.ad.interstitial.d.a)) {
            ad();
            k(i);
            sg.bigo.ads.common.utils.n nVar = ((a) this).v;
            if (nVar != null) {
                nVar.c();
                return;
            }
            return;
        }
        if (!(tVarZ instanceof sg.bigo.ads.ad.interstitial.d.m)) {
            b(((sg.bigo.ads.ad.interstitial.d.a) tVarZ).k());
            return;
        }
        sg.bigo.ads.ad.interstitial.d.m mVar = (sg.bigo.ads.ad.interstitial.d.m) tVarZ;
        if (mVar.C()) {
            b(mVar.k());
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.q, sg.bigo.ads.ad.interstitial.i
    public void h() {
        super.h();
        AdCountDownButton adCountDownButton = this.A;
        if (adCountDownButton != null && !adCountDownButton.c) {
            adCountDownButton.c();
        }
        sg.bigo.ads.common.utils.n nVar = ((a) this).u;
        if (nVar != null && nVar.e()) {
            ((a) this).u.c();
        }
        sg.bigo.ads.common.utils.n nVar2 = ((a) this).w;
        if (nVar2 != null && nVar2.e()) {
            ((a) this).w.c();
        }
        p pVar = ((a) this).r;
        if (pVar != null) {
            pVar.c();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.q, sg.bigo.ads.ad.interstitial.i
    public void j() {
        super.j();
        sg.bigo.ads.common.utils.n nVar = ((a) this).u;
        if (nVar != null) {
            nVar.d();
        }
        sg.bigo.ads.common.utils.n nVar2 = ((a) this).w;
        if (nVar2 != null) {
            nVar2.d();
        }
        AdCountDownButton adCountDownButton = this.A;
        if (adCountDownButton != null && !adCountDownButton.c) {
            adCountDownButton.b();
        }
        p pVar = ((a) this).r;
        if (pVar != null) {
            pVar.d();
        }
    }

    public void k(int i) {
        sg.bigo.ads.ad.b.c cVar;
        sg.bigo.ads.api.core.c.d popPage;
        sg.bigo.ads.api.a.m mVar;
        String str;
        RoundedFrameLayout roundedFrameLayout;
        if (t() || M()) {
            ViewGroup viewGroup = (ViewGroup) this.D.findViewById(R.id.inter_media_layout);
            TextView textView = (TextView) this.D.findViewById(R.id.inter_company);
            if (!(Z() instanceof sg.bigo.ads.ad.interstitial.d.a) && ((a) this).g && textView != null && (cVar = this.C) != null && (popPage = cVar.getPopPage()) != null && sg.bigo.ads.common.utils.q.a(popPage.f())) {
                String title = this.C.getTitle();
                if (sg.bigo.ads.common.utils.q.a(title)) {
                    textView.setText(R.string.bigo_ad_title_default);
                } else {
                    textView.setText(title);
                }
                textView.setVisibility(0);
            }
            if (viewGroup != null) {
                I();
                if (((a) this).f) {
                    int iA = ((BaseAdActivityImpl) this).I.getResources().getDisplayMetrics().widthPixels - sg.bigo.ads.common.utils.e.a(((BaseAdActivityImpl) this).I, 80);
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewGroup.getLayoutParams();
                    layoutParams.width = iA;
                    layoutParams.height = iA;
                    viewGroup.setLayoutParams(layoutParams);
                }
                b(viewGroup);
            }
        }
        e(i);
        View viewFindViewById = this.D.findViewById(R.id.inter_ad_info);
        if (viewFindViewById != null) {
            int i2 = o().a;
            if (i2 > 0) {
                Context context = viewFindViewById.getContext();
                ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams.leftMargin = sg.bigo.ads.common.utils.e.a(context, 10);
                    marginLayoutParams.rightMargin = sg.bigo.ads.common.utils.e.a(context, 10);
                    marginLayoutParams.bottomMargin = sg.bigo.ads.common.utils.e.a(context, i2);
                }
                View viewFindViewById2 = this.D.findViewById(R.id.inter_ad_info_background);
                if (viewFindViewById2 != null) {
                    if (viewFindViewById2 instanceof RoundedFrameLayout) {
                        roundedFrameLayout = (RoundedFrameLayout) viewFindViewById2;
                        roundedFrameLayout.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 16));
                    }
                } else if (viewFindViewById instanceof RoundedFrameLayout) {
                    roundedFrameLayout = (RoundedFrameLayout) viewFindViewById;
                    roundedFrameLayout.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 16));
                }
            }
            if (t() || M()) {
                ae();
                return;
            }
            if (((a) this).d) {
                mVar = ((a) this).c;
                str = "video_play_page.ad_component_show_time";
            } else {
                mVar = ((a) this).b;
                str = "interstitial_video_style.video_play_page.impression_ad_seconds";
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(((long) mVar.a(str)) * 1000, viewFindViewById);
            ((a) this).u = anonymousClass1;
            anonymousClass1.c();
        }
    }

    public void x() {
        super.x();
        AdCountDownButton adCountDownButton = this.A;
        if (adCountDownButton != null) {
            adCountDownButton.setShowCloseButtonInCountdown(false);
            this.A.setTakeoverTickEvent(false);
        }
    }

    public void y() {
        AdCountDownButton adCountDownButton = this.A;
        if (adCountDownButton == null) {
            return;
        }
        if (adCountDownButton.getVisibility() != 0) {
            this.A.setVisibility(0);
            c.b(this.A);
        }
        if (c() == 0) {
            this.A.a(((a) this).h.c, new AdCountDownButton.b() { // from class: sg.bigo.ads.ad.interstitial.x.6
                public final void a() {
                    p pVar = ((a) x.this).r;
                    if (pVar != null) {
                        pVar.y.a(null);
                    }
                    x xVar = x.this;
                    if (((a) xVar).h.j != 3 || xVar.M) {
                        return;
                    }
                    ((a) x.this).e = true;
                    sg.bigo.ads.common.t.a.a(0, 4, "Interstitial Static", "auto click when force staying finish");
                    ((s) x.this.y).x.a(8, 22);
                }
            });
        }
    }
}
