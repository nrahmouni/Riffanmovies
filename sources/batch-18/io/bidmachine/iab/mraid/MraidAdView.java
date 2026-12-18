package io.bidmachine.iab.mraid;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.bridge.JsBridgeHandler;
import io.bidmachine.iab.utils.Utils;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.utils.PrivacySheetParamsParser;
import io.bidmachine.util.Executable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@SuppressLint({"ViewConstructor"})
public class MraidAdView extends FrameLayout {
    private final MraidPlacementType a;
    private final String b;
    private final String c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f39e;
    private final AtomicBoolean f;
    private final AtomicBoolean g;
    private final AtomicBoolean h;
    private final AtomicBoolean i;
    private final AtomicBoolean j;
    private final AtomicBoolean k;
    private final GestureDetector l;
    private final MraidScreenMetrics m;
    private final ViewOnScreenObserver n;
    private final MraidNativeFeatureManager o;
    private final MraidNativeFeatureSchemeValidator p;
    private final pd.g q;
    private final MraidWebViewController r;
    private final Listener s;
    private MraidWebViewController t;
    private MraidViewState u;
    private Runnable v;

    public static class Builder {
        private final Context a;
        private final MraidPlacementType b;
        private final Listener c;
        private String d = "https://localhost";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List f40e;
        private String f;
        private String g;

        public Builder(@NonNull Context context, @Nullable MraidPlacementType mraidPlacementType, @NonNull Listener listener) {
            this.a = context;
            this.b = mraidPlacementType;
            this.c = listener;
        }

        public MraidAdView build() {
            return new MraidAdView(this.a, this.b, this.d, this.g, this.f40e, this.f, this.c);
        }

        public Builder setAllowedNativeFeatures(@Nullable List<String> list) {
            this.f40e = list;
            return this;
        }

        public Builder setBaseUrl(@Nullable String str) {
            this.d = str;
            return this;
        }

        public Builder setPageFinishedScript(@Nullable String str) {
            this.f = str;
            return this;
        }

        public Builder setProductLink(@Nullable String str) {
            this.g = str;
            return this;
        }

        public Builder setAllowedNativeFeatures(@Nullable String[] strArr) {
            this.f40e = strArr != null ? Arrays.asList(strArr) : null;
            return this;
        }
    }

    public interface Listener {
        void onCalendarEventIntention(@NonNull MraidAdView mraidAdView, @NonNull String str);

        void onChangeOrientationIntention(@NonNull MraidAdView mraidAdView, @NonNull MraidOrientationProperties mraidOrientationProperties);

        void onCloseIntention(@NonNull MraidAdView mraidAdView);

        boolean onExpandIntention(@NonNull MraidAdView mraidAdView, @NonNull WebView webView, @Nullable MraidOrientationProperties mraidOrientationProperties, boolean z);

        void onExpanded(@NonNull MraidAdView mraidAdView);

        void onMraidAdViewExpired(@NonNull MraidAdView mraidAdView, @NonNull IabError iabError);

        void onMraidAdViewLoadFailed(@NonNull MraidAdView mraidAdView, @NonNull IabError iabError);

        void onMraidAdViewPageLoaded(@NonNull MraidAdView mraidAdView, @NonNull String str, @NonNull WebView webView, boolean z);

        void onMraidAdViewShowFailed(@NonNull MraidAdView mraidAdView, @NonNull IabError iabError);

        void onMraidAdViewShown(@NonNull MraidAdView mraidAdView);

        void onMraidLoadedIntention(@NonNull MraidAdView mraidAdView);

        void onOpenPrivacySheet(@NonNull MraidAdView mraidAdView, @NonNull PrivacySheetParams privacySheetParams);

        void onOpenUrlIntention(@NonNull MraidAdView mraidAdView, @NonNull String str);

        void onPlayVideoIntention(@NonNull MraidAdView mraidAdView, @NonNull String str);

        boolean onResizeIntention(@NonNull MraidAdView mraidAdView, @NonNull WebView webView, @NonNull MraidResizeProperties mraidResizeProperties, @NonNull MraidScreenMetrics mraidScreenMetrics);

        void onStorePictureIntention(@NonNull MraidAdView mraidAdView, @NonNull String str);

        void onSyncCustomCloseIntention(@NonNull MraidAdView mraidAdView, boolean z);
    }

    public class a implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ MraidWebViewController f41e;

        /* JADX INFO: renamed from: io.bidmachine.iab.mraid.MraidAdView$a$a, reason: collision with other inner class name */
        public class RunnableC0015a implements Runnable {
            public final /* synthetic */ Point a;

            /* JADX INFO: renamed from: io.bidmachine.iab.mraid.MraidAdView$a$a$a, reason: collision with other inner class name */
            public class RunnableC0016a implements Runnable {
                public RunnableC0016a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    MraidAdView.this.c();
                }
            }

            public RunnableC0015a(Point point) {
                this.a = point;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC0016a runnableC0016a = new RunnableC0016a();
                a aVar = a.this;
                MraidAdView mraidAdView = MraidAdView.this;
                Point point = this.a;
                mraidAdView.b(point.x, point.y, aVar.f41e, runnableC0016a);
            }
        }

        public a(int i, int i2, int i3, int i6, MraidWebViewController mraidWebViewController) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i6;
            this.f41e = mraidWebViewController;
        }

        @Override // java.lang.Runnable
        public void run() {
            Point clickPoint = Utils.getClickPoint(this.a, this.b, this.c, this.d);
            MraidAdView.this.a(clickPoint.x, clickPoint.y, this.f41e, new RunnableC0015a(clickPoint));
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ View a;
        public final /* synthetic */ Runnable b;

        public b(View view, Runnable runnable) {
            this.a = view;
            this.b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            MraidAdView.this.a(this.a);
            Runnable runnable = this.b;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MraidAdView.this.t.applySupportedServices(MraidAdView.this.o);
            if (MraidAdView.this.a != null) {
                MraidAdView.this.t.applyPlacement(MraidAdView.this.a);
            }
            MraidAdView.this.t.applyViewable(MraidAdView.this.t.isViewable());
            MraidAdView.this.t.applyState(MraidAdView.this.u);
            MraidAdView.this.t.b(MraidAdView.this.c);
            MraidAdView.this.t.notifyReady();
        }
    }

    public static class d extends GestureDetector.SimpleOnGestureListener {
        private d() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(@Nullable MotionEvent motionEvent, @NonNull MotionEvent motionEvent2, float f, float f2) {
            return true;
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    public abstract class e implements MraidWebViewController.Callback {
        private e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(String str) {
            MraidAdView.this.s.onCalendarEventIntention(MraidAdView.this, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(String str) {
            MraidAdView.this.s.onStorePictureIntention(MraidAdView.this, str);
        }

        public void onCalendarEvent(@Nullable String str) {
            MraidLog.d("MraidAdView", "Callback - onCalendarEvent: %s", new Object[]{str});
            String strA = MraidAdView.this.q.a(str);
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            MraidAdView.this.a(strA, new pd.b(this));
        }

        public void onClose() {
            MraidLog.d("MraidAdView", "Callback - onClose", new Object[0]);
            MraidAdView.this.a();
        }

        public void onError(@NonNull IabError iabError) {
            MraidLog.d("MraidAdView", "Callback - onError: %s", new Object[]{iabError});
            MraidAdView.this.a(iabError);
        }

        public void onExpand(@Nullable String str) {
            MraidLog.d("MraidAdView", "Callback - onExpand: %s", new Object[]{str});
            if (MraidAdView.this.isInterstitial()) {
                return;
            }
            MraidAdView.this.a(str);
        }

        public void onLoaded() {
            MraidLog.d("MraidAdView", "Callback - onLoaded", new Object[0]);
            MraidAdView.this.b();
        }

        public void onOpen(@NonNull String str) {
            MraidLog.d("MraidAdView", "Callback - onOpen: %s", new Object[]{str});
            MraidAdView.this.c(str);
        }

        public void onOpenPrivacySheet(@NonNull String str) {
            MraidLog.d("MraidAdView", "Callback - onOpenPrivacySheet: %s", new Object[]{str});
            MraidAdView.this.b(str);
        }

        public void onOrientation(@NonNull MraidOrientationProperties mraidOrientationProperties) {
            MraidLog.d("MraidAdView", "Callback - onOrientation: %s", new Object[]{mraidOrientationProperties});
            if (MraidAdView.this.isInterstitial() || MraidAdView.this.u == MraidViewState.EXPANDED) {
                MraidAdView.this.s.onChangeOrientationIntention(MraidAdView.this, mraidOrientationProperties);
            }
        }

        public abstract /* synthetic */ void onPageFinished(@NonNull String str);

        public void onPlayVideo(@Nullable String str) {
            MraidLog.d("MraidAdView", "Callback - onPlayVideo: %s", new Object[]{str});
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                MraidAdView.this.s.onPlayVideoIntention(MraidAdView.this, URLDecoder.decode(str, "UTF-8"));
            } catch (UnsupportedEncodingException e2) {
                MraidLog.e("MraidAdView", e2);
            }
        }

        public void onResize(@NonNull MraidResizeProperties mraidResizeProperties) {
            MraidLog.d("MraidAdView", "Callback - onResize: %s", new Object[]{mraidResizeProperties});
            MraidAdView.this.a(mraidResizeProperties);
        }

        public void onStorePicture(@Nullable String str) {
            MraidLog.d("MraidAdView", "Callback - onStorePicture: %s", new Object[]{str});
            String strB = MraidAdView.this.q.b(str);
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            MraidAdView.this.a(strB, new pd.c(this));
        }

        public abstract /* synthetic */ void onUseCustomClose(boolean z);

        public abstract /* synthetic */ void onViewableChanged(boolean z);

        public /* synthetic */ e(MraidAdView mraidAdView, a aVar) {
            this();
        }
    }

    public class f extends e {
        private f() {
            super(MraidAdView.this, null);
        }

        @Override // io.bidmachine.iab.mraid.MraidAdView.e
        public void onPageFinished(@NonNull String str) {
            MraidAdView.this.d(str);
        }

        @Override // io.bidmachine.iab.mraid.MraidAdView.e
        public void onUseCustomClose(boolean z) {
            Listener listener = MraidAdView.this.s;
            MraidAdView mraidAdView = MraidAdView.this;
            listener.onSyncCustomCloseIntention(mraidAdView, mraidAdView.r.isUseCustomClose());
        }

        @Override // io.bidmachine.iab.mraid.MraidAdView.e
        public void onViewableChanged(boolean z) {
            if (z) {
                MraidAdView.this.f();
                MraidAdView.this.g();
            }
        }

        public /* synthetic */ f(MraidAdView mraidAdView, a aVar) {
            this();
        }
    }

    public class g extends e {
        private g() {
            super(MraidAdView.this, null);
        }

        @Override // io.bidmachine.iab.mraid.MraidAdView.e
        public void onPageFinished(@NonNull String str) {
            MraidAdView.this.d();
        }

        @Override // io.bidmachine.iab.mraid.MraidAdView.e
        public void onUseCustomClose(boolean z) {
            if (MraidAdView.this.t != null) {
                Listener listener = MraidAdView.this.s;
                MraidAdView mraidAdView = MraidAdView.this;
                listener.onSyncCustomCloseIntention(mraidAdView, mraidAdView.t.isUseCustomClose());
            }
        }

        @Override // io.bidmachine.iab.mraid.MraidAdView.e
        public void onViewableChanged(boolean z) {
        }

        public /* synthetic */ g(MraidAdView mraidAdView, a aVar) {
            this();
        }
    }

    public MraidAdView(@NonNull Context context, @Nullable MraidPlacementType mraidPlacementType, @Nullable String str, @Nullable String str2, @Nullable List<String> list, @Nullable String str3, @NonNull Listener listener) {
        super(context);
        this.q = new pd.g();
        this.a = mraidPlacementType;
        this.b = str;
        this.d = str2;
        this.c = str3;
        this.s = listener;
        this.f39e = new AtomicBoolean(false);
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
        this.i = new AtomicBoolean(false);
        this.j = new AtomicBoolean(false);
        this.k = new AtomicBoolean(false);
        a aVar = null;
        this.l = new GestureDetector(context, new d(aVar));
        this.m = new MraidScreenMetrics(context);
        this.n = new ViewOnScreenObserver();
        MraidNativeFeatureManager mraidNativeFeatureManager = new MraidNativeFeatureManager(context, list);
        this.o = mraidNativeFeatureManager;
        this.p = new MraidNativeFeatureSchemeValidator(mraidNativeFeatureManager);
        MraidWebViewController mraidWebViewController = new MraidWebViewController(context, new f(this, aVar));
        this.r = mraidWebViewController;
        addView(mraidWebViewController.getWebView(), new FrameLayout.LayoutParams(-1, -1, 17));
        this.u = MraidViewState.LOADING;
    }

    @NonNull
    private MraidWebViewController getCurrentMraidWebViewController() {
        MraidWebViewController mraidWebViewController = this.t;
        return mraidWebViewController != null ? mraidWebViewController : this.r;
    }

    public void close() {
        setViewState(MraidViewState.HIDDEN);
    }

    public void closeExpanded() {
        MraidWebViewController mraidWebViewController = this.t;
        if (mraidWebViewController != null) {
            mraidWebViewController.destroy();
            this.t = null;
        } else {
            addView(this.r.getWebView());
        }
        setViewState(MraidViewState.DEFAULT);
    }

    public void closeResized() {
        addView(this.r.getWebView());
        setViewState(MraidViewState.DEFAULT);
    }

    public void destroy() {
        this.n.cancelLastRequest();
        this.r.destroy();
        MraidWebViewController mraidWebViewController = this.t;
        if (mraidWebViewController != null) {
            mraidWebViewController.destroy();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("io.bidmachine", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Nullable
    public String getBaseUrl() {
        return this.b;
    }

    @Nullable
    public MraidOrientationProperties getLastOrientationProperties() {
        return this.r.getLastOrientationProperties();
    }

    @NonNull
    public MraidViewState getMraidViewState() {
        return this.u;
    }

    @NonNull
    public WebView getWebView() {
        return this.r.getWebView();
    }

    public void handleRedirect(int i, int i2, int i3, int i6) {
        a(getCurrentMraidWebViewController(), i, i2, i3, i6);
    }

    public void handleRedirectScreen(int i, int i2) {
        Rect rectE = this.m.e();
        handleRedirect(rectE.width(), rectE.height(), i, i2);
    }

    public void handleRedirectView() {
        MraidWebView webView = getCurrentMraidWebViewController().getWebView();
        handleRedirect(webView.getMeasuredWidth(), webView.getMeasuredHeight(), 17, 17);
    }

    public boolean isInterstitial() {
        return this.a == MraidPlacementType.INTERSTITIAL;
    }

    public boolean isLoaded() {
        return this.f39e.get();
    }

    public boolean isOpenNotified() {
        return this.i.get();
    }

    public boolean isReceivedJsError() {
        return this.r.isReceivedJsError();
    }

    public boolean isRedirectProcessed() {
        return this.k.get();
    }

    public boolean isUseCustomClose() {
        return this.r.isUseCustomClose();
    }

    public void load(@Nullable String str) {
        if (str == null) {
            a(IabError.noRequiredArguments("Html data are null"));
        } else {
            this.r.load(this.b, String.format("<script type='application/javascript'>%s</script>%s%s", MraidUtils.b(), JsBridgeHandler.obtainJs(), MraidUtils.processRawHtml(str)), "text/html", "UTF-8");
            this.r.applyLogLevel(MraidLog.getLoggingLevel());
        }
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
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.l.onTouchEvent(motionEvent)) {
            motionEvent.setAction(3);
        }
        return super.onTouchEvent(motionEvent);
    }

    @VisibleForTesting
    public void setViewState(@NonNull MraidViewState mraidViewState) {
        this.u = mraidViewState;
        this.r.applyState(mraidViewState);
        MraidWebViewController mraidWebViewController = this.t;
        if (mraidWebViewController != null) {
            mraidWebViewController.applyState(mraidViewState);
        }
        if (mraidViewState != MraidViewState.HIDDEN) {
            updateMetrics(null);
        }
    }

    public void show() {
        if (this.g.compareAndSet(false, true) && isLoaded()) {
            f();
        }
    }

    public void updateMetrics(@Nullable Runnable runnable) {
        MraidWebViewController mraidWebViewController = this.t;
        if (mraidWebViewController == null) {
            mraidWebViewController = this.r;
        }
        MraidWebView webView = mraidWebViewController.getWebView();
        this.n.wait(this, webView).start(new b(webView, runnable));
    }

    private boolean e() {
        return this.g.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (this.f.compareAndSet(false, true)) {
            this.r.notifyReady();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.h.compareAndSet(false, true)) {
            this.s.onMraidAdViewShown(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (isRedirectProcessed() || TextUtils.isEmpty(this.d)) {
            return;
        }
        c(this.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        if (this.u == MraidViewState.LOADING && this.f39e.compareAndSet(false, true)) {
            this.r.applySupportedServices(this.o);
            MraidPlacementType mraidPlacementType = this.a;
            if (mraidPlacementType != null) {
                this.r.applyPlacement(mraidPlacementType);
            }
            MraidWebViewController mraidWebViewController = this.r;
            mraidWebViewController.applyViewable(mraidWebViewController.isViewable());
            this.r.b(this.c);
            a(this.r.getWebView());
            setViewState(MraidViewState.DEFAULT);
            f();
            this.s.onMraidAdViewPageLoaded(this, str, this.r.getWebView(), this.r.isUseCustomClose());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(String str) {
        this.s.onOpenUrlIntention(this, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        this.s.onMraidLoadedIntention(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        a(str, new pd.a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.t == null) {
            return;
        }
        updateMetrics(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        PrivacySheetParams json = PrivacySheetParamsParser.parseJson(str);
        if (json == null) {
            MraidLog.e("MraidAdView", "Callback - can't parse privacy sheet", new Object[0]);
        } else {
            this.s.onOpenPrivacySheet(this, json);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i, int i2, MraidWebViewController mraidWebViewController, Runnable runnable) {
        if (isRedirectProcessed()) {
            return;
        }
        mraidWebViewController.applyClick(i, i2);
        this.v = runnable;
        postDelayed(runnable, 150L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        this.s.onCloseIntention(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(IabError iabError) {
        if (!isLoaded()) {
            this.s.onMraidAdViewLoadFailed(this, iabError);
        } else if (e()) {
            this.s.onMraidAdViewShowFailed(this, iabError);
        } else {
            this.s.onMraidAdViewExpired(this, iabError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        MraidWebViewController mraidWebViewController;
        if (isInterstitial()) {
            return;
        }
        MraidViewState mraidViewState = this.u;
        if (mraidViewState == MraidViewState.DEFAULT || mraidViewState == MraidViewState.RESIZED) {
            if (str == null) {
                mraidWebViewController = this.r;
            } else {
                try {
                    String strDecode = URLDecoder.decode(str, "UTF-8");
                    if (!io.bidmachine.util.Utils.isHttpUrl(strDecode)) {
                        strDecode = this.b + strDecode;
                    }
                    MraidWebViewController mraidWebViewController2 = new MraidWebViewController(getContext(), new g(this, null));
                    this.t = mraidWebViewController2;
                    mraidWebViewController2.load(strDecode);
                    mraidWebViewController = mraidWebViewController2;
                } catch (UnsupportedEncodingException unused) {
                    return;
                }
            }
            if (this.s.onExpandIntention(this, mraidWebViewController.getWebView(), mraidWebViewController.getLastOrientationProperties(), mraidWebViewController.isUseCustomClose())) {
                setViewState(MraidViewState.EXPANDED);
                this.s.onExpanded(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, MraidWebViewController mraidWebViewController, Runnable runnable) {
        if (isRedirectProcessed()) {
            return;
        }
        a(mraidWebViewController.getWebView(), i, i2);
        this.v = runnable;
        postDelayed(runnable, 150L);
    }

    private void a(MraidWebView mraidWebView, int i, int i2) {
        mraidWebView.dispatchTouchEvent(Utils.obtainMotionEvent(0, i, i2));
        mraidWebView.dispatchTouchEvent(Utils.obtainMotionEvent(1, i, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Executable executable) {
        this.i.set(true);
        this.j.set(false);
        this.k.set(true);
        removeCallbacks(this.v);
        if (this.p.a(str)) {
            executable.execute(str);
        }
    }

    private void a(MraidWebViewController mraidWebViewController, int i, int i2, int i3, int i6) {
        if (this.j.compareAndSet(false, true)) {
            this.k.set(false);
            a aVar = new a(i, i2, i3, i6, mraidWebViewController);
            Point defaultClickPoint = Utils.getDefaultClickPoint(i, i2);
            a(defaultClickPoint.x, defaultClickPoint.y, mraidWebViewController, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MraidResizeProperties mraidResizeProperties) {
        MraidViewState mraidViewState = this.u;
        if (mraidViewState == MraidViewState.LOADING || mraidViewState == MraidViewState.HIDDEN || mraidViewState == MraidViewState.EXPANDED || isInterstitial()) {
            MraidLog.d("MraidAdView", "Callback: onResize (invalidate state: %s)", new Object[]{this.u});
        } else if (this.s.onResizeIntention(this, this.r.getWebView(), mraidResizeProperties, this.m)) {
            setViewState(MraidViewState.RESIZED);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view) {
        Context context = getContext();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.m.a(displayMetrics.widthPixels, displayMetrics.heightPixels);
        int[] iArr = new int[2];
        View viewObtainRootView = MraidUtils.obtainRootView(context, this);
        viewObtainRootView.getLocationOnScreen(iArr);
        this.m.c(iArr[0], iArr[1], viewObtainRootView.getWidth(), viewObtainRootView.getHeight());
        getLocationOnScreen(iArr);
        this.m.b(iArr[0], iArr[1], getWidth(), getHeight());
        view.getLocationOnScreen(iArr);
        this.m.a(iArr[0], iArr[1], view.getWidth(), view.getHeight());
        this.r.applyScreenMetrics(this.m);
        MraidWebViewController mraidWebViewController = this.t;
        if (mraidWebViewController != null) {
            mraidWebViewController.applyScreenMetrics(this.m);
        }
    }
}
