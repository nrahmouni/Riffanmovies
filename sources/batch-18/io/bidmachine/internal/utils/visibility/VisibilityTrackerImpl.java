package io.bidmachine.internal.utils.visibility;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.core.VisibilityParams;
import io.bidmachine.internal.utils.LogSafeRunnable;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import sd.e;
import sd.f;
import sd.g;
import sd.h;
import sd.i;
import sd.j;
import sd.k;
import sd.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class VisibilityTrackerImpl implements VisibilityTracker {
    private static final int AFD_MAX_COUNT_OVERLAPPED_VIEWS = 3;
    private static final int CHECK_DELAY = 100;
    private static final int NO_TRACK = -1;

    @NonNull
    private final Runnable checkRunnable;

    @NonNull
    private final Runnable finishRunnable;
    private boolean isFinishedRequested;
    private boolean isFinishedTracked;
    private boolean isShownTracked;
    private long lastShownTimeMs;

    @NonNull
    private final ViewTreeObserver.OnPreDrawListener preDrawListener;

    @NonNull
    private final VisibilityParams visibilityParams;

    @NonNull
    private final VisibilityTrackerListener visibilityTrackerListener;

    @NonNull
    private final WeakReference<View> weakView;

    @NonNull
    private final Object lock = new Object();

    @NonNull
    private final AtomicBoolean isStarted = new AtomicBoolean(false);

    @NonNull
    private final AtomicBoolean isCheckerScheduled = new AtomicBoolean(false);

    public class b implements LogSafeRunnable {
        private b() {
        }

        @Override // java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }

        public void onRun() throws Throwable {
            if (VisibilityTrackerImpl.this.check()) {
                return;
            }
            VisibilityTrackerImpl.this.forceScheduleChecker();
        }

        public void onThrows(@NonNull Throwable th) throws Throwable {
            super.onThrows(th);
            VisibilityTrackerImpl.this.forceScheduleChecker();
        }
    }

    public class c implements LogSafeRunnable {
        private c() {
        }

        @CallSuper
        public /* bridge */ /* synthetic */ void onThrows(@NonNull Throwable th) throws Throwable {
            super.onThrows(th);
        }

        @Override // java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }

        public void onRun() throws Throwable {
            VisibilityTrackerImpl.this.stop();
        }
    }

    public class d implements ViewTreeObserver.OnPreDrawListener {
        private d() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            VisibilityTrackerImpl.this.scheduleChecker();
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r11v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r14v2, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r14v3, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r9v0 */
    private boolean isVisibilityVerified(@NonNull View view, float f, boolean z, boolean z2) {
        try {
            String string = view.toString();
            if (!view.isShown()) {
                Logger.d(new e(string));
                return false;
            }
            if (Utils.isViewTransparent(view)) {
                Logger.d(new f(string));
                return false;
            }
            if (!z && !view.hasWindowFocus()) {
                Logger.d(new g(string));
                return false;
            }
            float width = view.getWidth() * view.getHeight();
            if (width == 0.0f) {
                Logger.d(new h(string));
                return false;
            }
            Rect rect = new Rect();
            if (!view.getGlobalVisibleRect(rect)) {
                Logger.d(new i(string));
                return false;
            }
            float fWidth = (rect.width() * rect.height()) / width;
            if (fWidth < f) {
                Logger.d(new j(fWidth, f, string));
                return false;
            }
            View viewFindContentOrRootView = findContentOrRootView(view);
            if (viewFindContentOrRootView == null) {
                Logger.d(new k(string));
                return false;
            }
            Rect rect2 = new Rect();
            viewFindContentOrRootView.getGlobalVisibleRect(rect2);
            if (!Rect.intersects(rect, rect2)) {
                Logger.d(new l(string));
                return false;
            }
            if (!z2) {
                ViewGroup viewGroup = (ViewGroup) view.getRootView();
                ?? r14 = (ViewGroup) view.getParent();
                int i = 0;
                while (r14 != 0) {
                    for (int iIndexOfChild = r14.indexOfChild(view) + 1; iIndexOfChild < r14.getChildCount(); iIndexOfChild++) {
                        View childAt = r14.getChildAt(iIndexOfChild);
                        if (childAt.getVisibility() == 0) {
                            Rect viewRectangle = Utils.getViewRectangle(childAt);
                            if (Rect.intersects(rect, viewRectangle)) {
                                float fViewNotOverlappedAreaPercent = viewNotOverlappedAreaPercent(rect, viewRectangle);
                                if (fViewNotOverlappedAreaPercent < f) {
                                    Logger.d(new sd.b(fViewNotOverlappedAreaPercent, f, string, childAt));
                                    return false;
                                }
                                i++;
                                if (i >= 3) {
                                    Logger.d(new sd.c(i, string));
                                    return false;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    if (r14 != viewGroup) {
                        ?? r9 = r14;
                        r14 = (ViewGroup) r14.getParent();
                        view = r9;
                    } else {
                        r14 = 0;
                    }
                }
            }
            return true;
        } catch (Exception e2) {
            Logger.w(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$isVisibilityVerified$10(float f, float f2, String str, View view) {
        return String.format("Show wasn't tracked: ad view is covered by another view (visible percent - %s / %s, ad view - %s, overlapping view - %s)", Float.valueOf(f), Float.valueOf(f2), str, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$isVisibilityVerified$11(int i, String str) {
        return String.format("Show wasn't tracked: ad view is covered by too many views (overlapping views count - %s, ad view - %s)", Integer.valueOf(i), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$isVisibilityVerified$2(String str) {
        return String.format("Show wasn't tracked: view visibility verification failed - %s", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$isVisibilityVerified$3(String str) {
        return String.format("Show wasn't tracked: view transparent verification failed - %s", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$isVisibilityVerified$4(String str) {
        return String.format("Show wasn't tracked: window focus verification failed - %s", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$isVisibilityVerified$5(String str) {
        return String.format("Show wasn't tracked: view size verification failed - %s", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$isVisibilityVerified$6(String str) {
        return String.format("Show wasn't tracked: global visibility verification failed - %s", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$isVisibilityVerified$7(float f, float f2, String str) {
        return String.format("Show wasn't tracked: ad view not completely visible (%s / %s) - %s", Float.valueOf(f), Float.valueOf(f2), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$isVisibilityVerified$8(String str) {
        return String.format("Show wasn't tracked: content or root layout not found - %s", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$isVisibilityVerified$9(String str) {
        return String.format("Show wasn't tracked: ad view is out of current window - %s", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$start$0(View view) {
        return String.format("Start tracking - %s", view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$stop$1(View view) {
        return String.format("Stop tracking - %s", view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void forceScheduleChecker() {
        this.isCheckerScheduled.set(false);
        scheduleChecker();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleChecker() {
        if (this.isCheckerScheduled.compareAndSet(false, true)) {
            Utils.cancelUiThreadTask(this.checkRunnable);
            Utils.onUiThread(this.checkRunnable, 100L);
        }
    }

    @Nullable
    @VisibleForTesting
    public View getView() {
        return this.weakView.get();
    }

    public void start() {
        synchronized (this.lock) {
            if (this.isStarted.compareAndSet(false, true)) {
                View view = getView();
                if (view == null) {
                    stop();
                } else {
                    Logger.d(new sd.d(view));
                    view.getViewTreeObserver().addOnPreDrawListener(this.preDrawListener);
                }
            }
        }
    }

    public void stop() {
        synchronized (this.lock) {
            this.isStarted.set(false);
            View view = getView();
            if (view != null) {
                Logger.d(new sd.a(view));
                long timeThresholdMs = this.visibilityParams.getTimeThresholdMs();
                if (this.isShownTracked && !this.isFinishedTracked && timeThresholdMs > -1 && this.lastShownTimeMs > 0 && System.currentTimeMillis() - this.lastShownTimeMs >= timeThresholdMs) {
                    this.isFinishedTracked = true;
                    this.visibilityTrackerListener.onViewTrackingFinished();
                }
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this.preDrawListener);
                }
            }
            Utils.cancelUiThreadTask(this.checkRunnable);
            Utils.cancelUiThreadTask(this.finishRunnable);
        }
    }

    public VisibilityTrackerImpl(@NonNull View view, @NonNull VisibilityParams visibilityParams, @NonNull VisibilityTrackerListener visibilityTrackerListener) {
        this.weakView = new WeakReference<>(view);
        this.visibilityParams = visibilityParams;
        this.visibilityTrackerListener = visibilityTrackerListener;
        this.preDrawListener = new d();
        this.checkRunnable = new b();
        this.finishRunnable = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean check() {
        View view = getView();
        if (view == null) {
            stop();
            return true;
        }
        if (this.isShownTracked && this.isFinishedTracked) {
            stop();
            return true;
        }
        long timeThresholdMs = this.visibilityParams.getTimeThresholdMs();
        if (isVisibilityVerified(view, this.visibilityParams.getPixelThreshold(), this.visibilityParams.isIgnoreWindowFocus(), this.visibilityParams.isIgnoreOverlap()) && this.visibilityTrackerListener.onViewShown()) {
            this.isShownTracked = true;
            if (!this.isFinishedRequested && !this.isFinishedTracked) {
                Utils.onUiThread(this.finishRunnable, timeThresholdMs);
                this.lastShownTimeMs = System.currentTimeMillis();
                this.isFinishedRequested = true;
            }
        } else if (!this.isFinishedTracked) {
            Utils.cancelUiThreadTask(this.finishRunnable);
            this.lastShownTimeMs = 0L;
            this.isFinishedRequested = false;
        }
        return false;
    }

    @Nullable
    private View findContentOrRootView(@NonNull View view) {
        View view2 = null;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            view2 = (View) parent;
            if (view2.getId() == 16908290) {
                break;
            }
        }
        return view2;
    }

    private float viewNotOverlappedAreaPercent(@NonNull Rect rect, @NonNull Rect rect2) {
        int iWidth = rect.width() * rect.height();
        if (iWidth == 0) {
            return 0.0f;
        }
        return (iWidth - (Math.max(0, Math.min(rect.right, rect2.right) - Math.max(rect.left, rect2.left)) * Math.max(0, Math.min(rect.bottom, rect2.bottom) - Math.max(rect.top, rect2.top)))) / iWidth;
    }
}
