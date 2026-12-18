package io.bidmachine.rendering.internal;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.CallSuper;
import io.bidmachine.rendering.model.VisibilityParams;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.util.ViewUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c0 implements b0 {
    private final WeakReference a;
    private final VisibilityParams b;
    private final b0.a c;
    private final Runnable d;
    private final ViewTreeObserver.OnPreDrawListener e;
    private final Object f = new Object();
    private final AtomicBoolean g = new AtomicBoolean(false);
    private final AtomicBoolean h = new AtomicBoolean(false);
    private final AtomicBoolean i = new AtomicBoolean(false);

    public class b implements n {
        private b() {
        }

        @Override // io.bidmachine.rendering.internal.n
        public void onRun() {
            if (c0.this.c()) {
                return;
            }
            c0.this.d();
        }

        @Override // io.bidmachine.rendering.internal.n
        public void onThrows(Throwable th) {
            super.onThrows(th);
            c0.this.d();
        }

        @Override // io.bidmachine.rendering.internal.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    public class c implements ViewTreeObserver.OnPreDrawListener {
        private c() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            c0.this.h();
            return true;
        }
    }

    public c0(View view, VisibilityParams visibilityParams, b0.a aVar) {
        this.a = new WeakReference(view);
        this.b = visibilityParams;
        this.c = aVar;
        this.d = new b();
        this.e = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.h.set(false);
        h();
    }

    private void f() {
        if (this.i.compareAndSet(false, true)) {
            this.c.a();
        }
    }

    private void g() {
        if (this.i.compareAndSet(true, false)) {
            this.c.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.h.compareAndSet(false, true)) {
            UiUtils.cancelOnUiThread(this.d);
            UiUtils.onUiThread(this.d, 100L);
        }
    }

    public View e() {
        return (View) this.a.get();
    }

    @Override // io.bidmachine.rendering.internal.b0
    public void start() {
        synchronized (this.f) {
            if (this.g.compareAndSet(false, true)) {
                View viewE = e();
                if (viewE == null) {
                    stop();
                    return;
                }
                o.b("VisibilityTracker", "Start tracking - %s", viewE);
                ViewTreeObserver viewTreeObserver = viewE.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnPreDrawListener(this.e);
                }
            }
        }
    }

    @Override // io.bidmachine.rendering.internal.b0
    public void stop() {
        synchronized (this.f) {
            this.g.set(false);
            View viewE = e();
            if (viewE != null) {
                o.b("VisibilityTracker", "Stop tracking - %s", viewE);
                ViewTreeObserver viewTreeObserver = viewE.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this.e);
                }
            }
            UiUtils.cancelOnUiThread(this.d);
            this.h.set(false);
            this.i.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c() {
        View viewE = e();
        if (viewE == null) {
            stop();
            return true;
        }
        if (a(viewE, this.b.getVisibilityPercent(), this.b.isIgnoreWindowFocus(), this.b.isIgnoreOverlap())) {
            f();
            return false;
        }
        g();
        return false;
    }

    @Override // io.bidmachine.rendering.internal.b0
    public void a() {
        stop();
        this.a.clear();
    }

    @Override // io.bidmachine.rendering.internal.b0
    public boolean b() {
        return this.i.get();
    }

    private View a(View view) {
        View view2 = null;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            view2 = (View) parent;
            if (view2.getId() == 16908290) {
                break;
            }
        }
        return view2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v7, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r6v8, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r6v9 */
    private boolean a(View view, float f, boolean z, boolean z2) {
        ?? r0 = view;
        try {
            if (!view.isShown()) {
                o.b("VisibilityTracker", "Show wasn't tracked: view visibility verification failed - %s", new Object[]{r0});
                return false;
            }
            if (UiUtils.isViewTransparent(view)) {
                o.b("VisibilityTracker", "Show wasn't tracked: view transparent verification failed - %s", new Object[]{r0});
                return false;
            }
            if (!z && !view.hasWindowFocus()) {
                o.b("VisibilityTracker", "Show wasn't tracked: window focus verification failed - %s", new Object[]{r0});
                return false;
            }
            float width = view.getWidth() * view.getHeight();
            if (width == 0.0f) {
                o.b("VisibilityTracker", "Show wasn't tracked: view size verification failed - %s", new Object[]{r0});
                return false;
            }
            Rect rect = new Rect();
            if (!r0.getGlobalVisibleRect(rect)) {
                o.b("VisibilityTracker", "Show wasn't tracked: global visibility verification failed - %s", new Object[]{r0});
                return false;
            }
            float fWidth = (rect.width() * rect.height()) / width;
            if (fWidth < f) {
                o.b("VisibilityTracker", "Show wasn't tracked: ad view not completely visible (%s / %s) - %s", new Object[]{Float.valueOf(fWidth), Float.valueOf(f), r0});
                return false;
            }
            View viewA = a(view);
            if (viewA == null) {
                o.b("VisibilityTracker", "Show wasn't tracked: content or root layout not found - %s", new Object[]{r0});
                return false;
            }
            Rect rect2 = new Rect();
            viewA.getGlobalVisibleRect(rect2);
            if (!Rect.intersects(rect, rect2)) {
                o.b("VisibilityTracker", "Show wasn't tracked: ad view is out of current window - %s", new Object[]{r0});
                return false;
            }
            if (!z2) {
                ViewGroup viewGroup = (ViewGroup) view.getRootView();
                ?? r6 = (ViewGroup) view.getParent();
                int i = 0;
                while (r6 != 0) {
                    for (int iIndexOfChild = r6.indexOfChild(r0) + 1; iIndexOfChild < r6.getChildCount(); iIndexOfChild++) {
                        View childAt = r6.getChildAt(iIndexOfChild);
                        if (ViewUtils.isViewVisible(childAt)) {
                            Rect locationInWindow = UiUtils.getLocationInWindow(childAt);
                            if (Rect.intersects(rect, locationInWindow)) {
                                float notOverlappedAreaPercent = UiUtils.getNotOverlappedAreaPercent(rect, locationInWindow);
                                if (notOverlappedAreaPercent < f) {
                                    o.b("VisibilityTracker", "Show wasn't tracked: ad view is covered by another view (visible percent - %s / %s, ad view - %s, overlapping view - %s)", new Object[]{Float.valueOf(notOverlappedAreaPercent), Float.valueOf(f), r0, childAt});
                                    return false;
                                }
                                i++;
                                if (i >= 3) {
                                    o.b("VisibilityTracker", "Show wasn't tracked: ad view is covered by too many views (overlapping views count - %s, ad view - %s)", new Object[]{Integer.valueOf(i), r0});
                                    return false;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    if (r6 != viewGroup) {
                        ?? r14 = r6;
                        r6 = (ViewGroup) r6.getParent();
                        r0 = r14;
                    } else {
                        r6 = 0;
                    }
                }
            }
            return true;
        } catch (Exception e) {
            o.b(e);
        }
    }
}
