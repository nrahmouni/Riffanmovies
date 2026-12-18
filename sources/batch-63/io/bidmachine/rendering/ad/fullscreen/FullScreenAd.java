package io.bidmachine.rendering.ad.fullscreen;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.utils.Utils;
import io.bidmachine.rendering.ad.view.AdView;
import io.bidmachine.rendering.ad.view.AdViewListener;
import io.bidmachine.rendering.internal.state.d;
import io.bidmachine.rendering.model.AdParams;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.util.ViewUtils;
import java.lang.ref.WeakReference;
import qf.c;
import qf.e;
import qf.f;
import qf.g;
import qf.h;
import qf.i;
import qf.j;
import qf.k;
import qf.l;
import qf.m;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class FullScreenAd {
    private final io.bidmachine.rendering.internal.state.a a = new d("FullScreenAd");
    private final AdView b;
    private FullScreenAdListener c;
    private WeakReference d;

    public class b implements AdViewListener {
        private b() {
        }

        @Override // io.bidmachine.rendering.ad.view.AdViewListener
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onAdAppeared(AdView adView) {
            FullScreenAd.this.k();
        }

        @Override // io.bidmachine.rendering.ad.view.AdViewListener
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void onAdClicked(AdView adView) {
            FullScreenAd.this.l();
        }

        @Override // io.bidmachine.rendering.ad.view.AdViewListener
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onAdDisappeared(AdView adView) {
            FullScreenAd.this.m();
        }

        @Override // io.bidmachine.rendering.ad.view.AdViewListener
        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public void onAdExpired(AdView adView) {
            FullScreenAd.this.n();
        }

        @Override // io.bidmachine.rendering.ad.view.AdViewListener
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public void onAdFinished(AdView adView) {
            FullScreenAd.this.r();
        }

        @Override // io.bidmachine.rendering.ad.view.AdViewListener
        /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
        public void onAdLoaded(AdView adView) {
            FullScreenAd.this.p();
        }

        @Override // io.bidmachine.rendering.ad.view.AdViewListener
        /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
        public void onAdShown(AdView adView) {
            FullScreenAd.this.q();
        }

        @Override // io.bidmachine.rendering.ad.view.AdViewListener
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onAdFailToLoad(AdView adView, Error error) {
            FullScreenAd.this.c(error);
        }

        @Override // io.bidmachine.rendering.ad.view.AdViewListener
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void onAdFailToShow(AdView adView, Error error) {
            FullScreenAd.this.d(error);
        }

        @Override // io.bidmachine.rendering.ad.view.AdViewListener
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onBrokenCreativeEvent(AdView adView, BrokenCreativeEvent brokenCreativeEvent) {
            FullScreenAd.this.b(brokenCreativeEvent);
        }

        @Override // io.bidmachine.rendering.ad.view.AdViewListener
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onOpenPrivacySheet(AdView adView, PrivacySheetParams privacySheetParams) {
            FullScreenAd.this.b(privacySheetParams);
        }
    }

    public FullScreenAd(@NonNull Context context, @NonNull AdParams adParams) {
        this.b = new AdView(context.getApplicationContext(), adParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        FullScreenAdListener fullScreenAdListener = this.c;
        if (fullScreenAdListener != null) {
            fullScreenAdListener.onAdExpired(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h() {
        FullScreenAdListener fullScreenAdListener = this.c;
        if (fullScreenAdListener != null) {
            fullScreenAdListener.onAdFinished(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        FullScreenAdListener fullScreenAdListener = this.c;
        if (fullScreenAdListener != null) {
            fullScreenAdListener.onAdLoaded(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j() {
        FullScreenAdListener fullScreenAdListener = this.c;
        if (fullScreenAdListener != null) {
            fullScreenAdListener.onAdShown(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.a.b(true)) {
            UiUtils.onUiThread(new qf.d(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        this.a.e();
        UiUtils.onUiThread(new h(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if (this.a.b(false)) {
            UiUtils.onUiThread(new l(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        if (this.a.k()) {
            UiUtils.onUiThread(new k(this));
        }
    }

    private void o() {
        if (this.a.j()) {
            UiUtils.onUiThread(new qf.b(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        if (this.a.a(true)) {
            UiUtils.onUiThread(new i(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        if (this.a.i()) {
            UiUtils.onUiThread(new m(this));
        }
    }

    public void destroy() {
        this.a.a();
        this.b.destroy();
        a();
    }

    public boolean isFinished() {
        return this.a.g();
    }

    public boolean isLoaded() {
        return this.a.b();
    }

    public void load() {
        if (this.a.c()) {
            this.b.setAdViewListener(new b());
            this.b.load();
        }
    }

    public void r() {
        a();
        m();
        o();
    }

    public void setFullScreenAdListener(@Nullable FullScreenAdListener fullScreenAdListener) {
        this.c = fullScreenAdListener;
    }

    public void show(@NonNull Context context) {
        if (isLoaded()) {
            FullScreenActivity.show(context, this);
        } else {
            d(new Error("FullScreenAd not loaded"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        FullScreenAdListener fullScreenAdListener = this.c;
        if (fullScreenAdListener != null) {
            fullScreenAdListener.onAdAppeared(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        FullScreenAdListener fullScreenAdListener = this.c;
        if (fullScreenAdListener != null) {
            fullScreenAdListener.onAdClicked(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        FullScreenAdListener fullScreenAdListener = this.c;
        if (fullScreenAdListener != null) {
            fullScreenAdListener.onAdDisappeared(this);
        }
    }

    public void b() {
        WeakReference weakReference = this.d;
        if (weakReference != null) {
            weakReference.clear();
            this.d = null;
        }
    }

    public Activity c() {
        WeakReference weakReference = this.d;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Error error) {
        FullScreenAdListener fullScreenAdListener = this.c;
        if (fullScreenAdListener != null) {
            fullScreenAdListener.onAdFailToShow(this, error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Error error) {
        if (this.a.a(false)) {
            UiUtils.onUiThread(new qf.a(this, error));
        }
    }

    public void d(Error error) {
        UiUtils.onUiThread(new e(this, error));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(BrokenCreativeEvent brokenCreativeEvent) {
        if (this.a.h()) {
            return;
        }
        UiUtils.onUiThread(new c(this, brokenCreativeEvent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(PrivacySheetParams privacySheetParams) {
        UiUtils.onUiThread(new j(this, privacySheetParams));
    }

    public void a(Activity activity) {
        this.d = new WeakReference(activity);
    }

    private void a() {
        Activity activityC = c();
        if (activityC != null) {
            try {
                io.bidmachine.util.UiUtils.finishActivityWithoutAnimation(activityC);
            } catch (Throwable unused) {
            }
        }
        b();
    }

    public void b(Activity activity) {
        a(activity);
        UiUtils.setupActivityOrientation(activity, this.b.getRequiredOrientation());
        Utils.applyFullscreenActivityFlags(activity);
        Utils.removeFromParent(this.b);
        UiUtils.applyInsets(activity, this.b, false);
        activity.setContentView(this.b, ViewUtils.createMatchParentParams());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Error error) {
        FullScreenAdListener fullScreenAdListener = this.c;
        if (fullScreenAdListener != null) {
            fullScreenAdListener.onAdFailToLoad(this, error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(BrokenCreativeEvent brokenCreativeEvent, FullScreenAdListener fullScreenAdListener) {
        fullScreenAdListener.onBrokenCreativeEvent(this, brokenCreativeEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(BrokenCreativeEvent brokenCreativeEvent) {
        io.bidmachine.util.Utils.ifNotNull(this.c, new g(this, brokenCreativeEvent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(PrivacySheetParams privacySheetParams) {
        io.bidmachine.util.Utils.ifNotNull(this.c, new f(this, privacySheetParams));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(PrivacySheetParams privacySheetParams, FullScreenAdListener fullScreenAdListener) {
        fullScreenAdListener.onOpenPrivacySheet(this, privacySheetParams);
    }
}
