package io.bidmachine.rendering.ad.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import io.bidmachine.BuildConfig;
import io.bidmachine.iab.utils.Utils;
import io.bidmachine.rendering.internal.a0;
import io.bidmachine.rendering.internal.animation.i;
import io.bidmachine.rendering.internal.b0;
import io.bidmachine.rendering.internal.c0;
import io.bidmachine.rendering.internal.controller.c;
import io.bidmachine.rendering.internal.controller.e;
import io.bidmachine.rendering.internal.h;
import io.bidmachine.rendering.internal.o;
import io.bidmachine.rendering.internal.view.d;
import io.bidmachine.rendering.internal.view.f;
import io.bidmachine.rendering.internal.z;
import io.bidmachine.rendering.model.AdParams;
import io.bidmachine.rendering.model.Background;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.Orientation;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.utils.Tag;
import io.bidmachine.util.UiUtils;
import io.bidmachine.util.ViewUtils;
import java.lang.ref.WeakReference;
import rf.g;
import rf.j;
import rf.k;
import rf.l;
import rf.m;
import rf.n;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class AdView extends FrameLayout {
    private final Tag a;
    private final io.bidmachine.rendering.internal.state.a b;
    private final io.bidmachine.rendering.internal.controller.a c;
    private final d d;
    private final b0 e;
    private final z f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AdViewListener f54g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f55h;

    public static final class a implements c {
        private final WeakReference a;

        public a(AdView adView) {
            p.g(adView, "adView");
            this.a = new WeakReference(adView);
        }

        public void a(io.bidmachine.rendering.internal.controller.a aVar) {
            p.g(aVar, "adController");
            AdView adView = (AdView) this.a.get();
            if (adView != null) {
                adView.f();
            }
        }

        public void b() {
            AdView adView = (AdView) this.a.get();
            if (adView != null) {
                adView.a();
            }
        }

        public void c(io.bidmachine.rendering.internal.controller.a aVar) {
            p.g(aVar, "adController");
            AdView adView = (AdView) this.a.get();
            if (adView != null) {
                adView.i();
            }
        }

        public void d() {
            AdView adView = (AdView) this.a.get();
            if (adView != null) {
                adView.k();
            }
        }

        public void e() {
            AdView adView = (AdView) this.a.get();
            if (adView != null) {
                adView.b(new Error("Ad loading timeout after display"));
                adView.a();
            }
        }

        public void onAdClicked() {
            AdView adView = (AdView) this.a.get();
            if (adView != null) {
                adView.d();
            }
        }

        public void a(io.bidmachine.rendering.internal.controller.a aVar, Error error) {
            p.g(aVar, "adController");
            p.g(error, "error");
            AdView adView = (AdView) this.a.get();
            if (adView != null) {
                adView.c(error);
            }
        }

        public void b(io.bidmachine.rendering.internal.controller.a aVar) {
            p.g(aVar, "adController");
            AdView adView = (AdView) this.a.get();
            if (adView != null) {
                adView.j();
            }
        }

        public void c() {
            AdView adView = (AdView) this.a.get();
            if (adView != null) {
                adView.b();
            }
        }

        public void a(BrokenCreativeEvent brokenCreativeEvent) {
            p.g(brokenCreativeEvent, "brokenCreativeEvent");
            AdView adView = (AdView) this.a.get();
            if (adView != null) {
                adView.a(brokenCreativeEvent);
            }
        }

        public void b(f fVar) {
            p.g(fVar, "placeholderView");
            AdView adView = (AdView) this.a.get();
            if (adView != null) {
                adView.a(fVar);
            }
        }

        public void a(PrivacySheetParams privacySheetParams) {
            p.g(privacySheetParams, "privacySheetParams");
            AdView adView = (AdView) this.a.get();
            if (adView != null) {
                adView.b(privacySheetParams);
            }
        }

        public void a(e eVar) {
            p.g(eVar, "adPhaseController");
            AdView adView = (AdView) this.a.get();
            if (adView != null) {
                adView.a(eVar);
            }
        }

        public void a(e eVar, Error error) {
            p.g(error, "error");
            AdView adView = (AdView) this.a.get();
            if (adView != null) {
                adView.d(error);
            }
        }

        public void a(f fVar) {
            p.g(fVar, "placeholderView");
            AdView adView = (AdView) this.a.get();
            if (adView != null) {
                adView.b(fVar);
            }
        }

        public void a() {
            AdView adView = (AdView) this.a.get();
            if (adView != null) {
                adView.p();
            }
        }
    }

    public static final class b implements b0.a {
        private final WeakReference a;

        public b(AdView adView) {
            p.g(adView, "adView");
            this.a = new WeakReference(adView);
        }

        public void a() {
            AdView adView = (AdView) this.a.get();
            if (adView != null) {
                adView.l();
            }
        }

        public void b() {
            AdView adView = (AdView) this.a.get();
            if (adView != null) {
                adView.m();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdView(Context context, AdParams adParams) {
        z zVarA;
        super(context);
        p.g(context, "context");
        p.g(adParams, "adParams");
        Tag tag = new Tag("AdView");
        this.a = tag;
        h hVarA = h.i.a();
        String string = tag.toString();
        p.f(string, "tag.toString()");
        io.bidmachine.rendering.internal.state.c cVar = new io.bidmachine.rendering.internal.state.c(string, hVarA);
        this.b = cVar;
        io.bidmachine.rendering.internal.state.b bVarO = cVar.o();
        this.c = new io.bidmachine.rendering.internal.controller.b(context, adParams, new a(this), new i(bVarO, hVarA));
        d dVar = new d(context);
        this.d = dVar;
        addView(dVar, ViewUtils.createMatchParentParams());
        dVar.a();
        this.e = new c0(this, adParams.getVisibilityParams(), new b(this));
        Background background = adParams.getBackground();
        if (background != null) {
            Context applicationContext = context.getApplicationContext();
            p.f(applicationContext, "context.applicationContext");
            Context applicationContext2 = context.getApplicationContext();
            p.f(applicationContext2, "context.applicationContext");
            zVarA = a0.a(background, applicationContext, new io.bidmachine.rendering.internal.repository.b(applicationContext2, bVarO, hVarA));
        } else {
            zVarA = null;
        }
        this.f = zVarA;
        this.f55h = false;
        setBackgroundColor(-16777216);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        this.d.a();
    }

    private final void c() {
        if (this.b.b(true)) {
            o.b(this.a, "notifyAdAppeared", new Object[0]);
            UiUtils.onUiThread(new rf.o(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        this.b.e();
        o.b(this.a, "notifyAdClicked", new Object[0]);
        UiUtils.onUiThread(new rf.b(this));
    }

    private final void e() {
        if (this.b.b(false)) {
            o.b(this.a, "notifyAdDisappeared", new Object[0]);
            UiUtils.onUiThread(new j(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        if (this.b.k()) {
            o.b(this.a, "notifyAdExpired", new Object[0]);
            UiUtils.onUiThread(new n(this));
        }
    }

    private final void g() {
        if (this.b.j()) {
            o.b(this.a, "notifyAdFinished", new Object[0]);
            UiUtils.onUiThread(new rf.c(this));
        }
    }

    private final void h() {
        if (this.b.a(true)) {
            o.b(this.a, "notifyAdLoaded", new Object[0]);
            UiUtils.onUiThread(new rf.i(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        if (this.b.i()) {
            o.b(this.a, "notifyAdShown", new Object[0]);
            UiUtils.onUiThread(new rf.h(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        o.b(this.a, "onPreparingForShowStarted", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        o.b(this.a, "onViewOnScreen", new Object[0]);
        this.c.d();
        this.c.onShown();
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        o.b(this.a, "onViewOutOfScreen", new Object[0]);
        n();
    }

    private final void n() {
        this.e.stop();
        this.c.f();
        e();
    }

    private final void o() {
        if (this.f55h && ViewUtils.isViewVisible(this)) {
            this.b.l();
            this.e.start();
            if (this.e.b()) {
                l();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        this.d.c();
    }

    public final void destroy() {
        o.b(this.a, "destroy", new Object[0]);
        this.f54g = null;
        this.c.a();
        this.e.a();
        UiUtils.onUiThread(new rf.e(this));
        this.b.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(BuildConfig.LIBRARY_PACKAGE_NAME, this, me);
        return super.dispatchTouchEvent(me);
    }

    public final AdViewListener getAdViewListener() {
        return this.f54g;
    }

    public final Orientation getRequiredOrientation() {
        return this.c.b();
    }

    public final boolean isLoaded() {
        return this.b.b();
    }

    public final void load() {
        if (this.b.c()) {
            z zVar = this.f;
            if (zVar != null) {
                z.a(zVar, this, null, null, 6, null);
            }
            this.c.c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        o.b(this.a, "onAttachedToWindow", new Object[0]);
        this.f55h = true;
        o();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o.b(this.a, "onDetachedFromWindow", new Object[0]);
        this.f55h = false;
        n();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        p.g(view, "changedView");
        super.onVisibilityChanged(view, i);
        o.b(this.a, "onVisibilityChanged - %s", new Object[]{io.bidmachine.rendering.utils.UiUtils.toString(i)});
        if (io.bidmachine.rendering.utils.UiUtils.isViewVisible(i)) {
            o();
        } else {
            n();
        }
    }

    public final void setAdViewListener(AdViewListener adViewListener) {
        this.f54g = adViewListener;
    }

    @Override // android.view.View
    public String toString() {
        String string = this.a.toString();
        p.f(string, "tag.toString()");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(AdView adView) {
        p.g(adView, "this$0");
        adView.removeAllViews();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(AdView adView) {
        p.g(adView, "this$0");
        AdViewListener adViewListener = adView.f54g;
        if (adViewListener != null) {
            adViewListener.onAdAppeared(adView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(AdView adView) {
        p.g(adView, "this$0");
        AdViewListener adViewListener = adView.f54g;
        if (adViewListener != null) {
            adViewListener.onAdClicked(adView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(AdView adView) {
        p.g(adView, "this$0");
        AdViewListener adViewListener = adView.f54g;
        if (adViewListener != null) {
            adViewListener.onAdDisappeared(adView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(AdView adView) {
        p.g(adView, "this$0");
        AdViewListener adViewListener = adView.f54g;
        if (adViewListener != null) {
            adViewListener.onAdExpired(adView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(AdView adView) {
        p.g(adView, "this$0");
        AdViewListener adViewListener = adView.f54g;
        if (adViewListener != null) {
            adViewListener.onAdFinished(adView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(AdView adView) {
        p.g(adView, "this$0");
        AdViewListener adViewListener = adView.f54g;
        if (adViewListener != null) {
            adViewListener.onAdLoaded(adView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(AdView adView) {
        p.g(adView, "this$0");
        AdViewListener adViewListener = adView.f54g;
        if (adViewListener != null) {
            adViewListener.onAdShown(adView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(f fVar) {
        o.b(this.a, "hidePlaceholder (%s)", new Object[]{fVar});
        UiUtils.onUiThread(new l(this, fVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Error error) {
        if (this.b.f()) {
            o.a(this.a, "notifyAdFailToShow - %s", new Object[]{error});
            UiUtils.onUiThread(new rf.a(this, error));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Error error) {
        a(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(Error error) {
        o.a(this.a, "onPreparingForShowFail - %s", new Object[]{error});
        b(new Error("No phase loaded"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(AdView adView, f fVar) {
        p.g(adView, "this$0");
        p.g(fVar, "$placeholderView");
        adView.removeView(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(AdView adView, Error error) {
        p.g(adView, "this$0");
        p.g(error, "$error");
        AdViewListener adViewListener = adView.f54g;
        if (adViewListener != null) {
            adViewListener.onAdFailToShow(adView, error);
        }
    }

    private final void a(Error error) {
        if (this.b.a(false)) {
            o.a(this.a, "notifyAdFailToLoad - %s", new Object[]{error});
            UiUtils.onUiThread(new rf.f(this, error));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(PrivacySheetParams privacySheetParams) {
        o.b(this.a, "onOpenPrivacySheet", new Object[0]);
        a(privacySheetParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(AdView adView, Error error) {
        p.g(adView, "this$0");
        p.g(error, "$error");
        AdViewListener adViewListener = adView.f54g;
        if (adViewListener != null) {
            adViewListener.onAdFailToLoad(adView, error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(f fVar) {
        o.b(this.a, "showPlaceholder (%s)", new Object[]{fVar});
        UiUtils.onUiThread(new g(fVar, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(BrokenCreativeEvent brokenCreativeEvent) {
        if (this.b.h()) {
            return;
        }
        UiUtils.onUiThread(new m(this, brokenCreativeEvent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(AdView adView, BrokenCreativeEvent brokenCreativeEvent) {
        p.g(adView, "this$0");
        p.g(brokenCreativeEvent, "$brokenCreativeEvent");
        AdViewListener adViewListener = adView.f54g;
        if (adViewListener != null) {
            adViewListener.onBrokenCreativeEvent(adView, brokenCreativeEvent);
        }
    }

    private final void a(PrivacySheetParams privacySheetParams) {
        UiUtils.onUiThread(new rf.d(this, privacySheetParams));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(AdView adView, PrivacySheetParams privacySheetParams) {
        p.g(adView, "this$0");
        p.g(privacySheetParams, "$privacySheetParams");
        AdViewListener adViewListener = adView.f54g;
        if (adViewListener != null) {
            adViewListener.onOpenPrivacySheet(adView, privacySheetParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(e eVar) {
        o.b(this.a, "onPreparingForShowComplete", new Object[0]);
        UiUtils.onUiThread(new k(eVar, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(e eVar, AdView adView) {
        p.g(eVar, "$adPhaseController");
        p.g(adView, "this$0");
        if (eVar.a(adView)) {
            adView.b();
            adView.o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(f fVar, AdView adView) {
        p.g(fVar, "$placeholderView");
        p.g(adView, "this$0");
        if (fVar.getParent() == adView) {
            return;
        }
        Utils.removeFromParent(fVar);
        adView.addView(fVar, ViewUtils.createMatchParentParams());
        fVar.bringToFront();
        fVar.h();
    }
}
