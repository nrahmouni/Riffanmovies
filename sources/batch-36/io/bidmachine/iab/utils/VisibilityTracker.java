package io.bidmachine.iab.utils;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import io.bidmachine.iab.mraid.MraidLog;
import io.bidmachine.iab.mraid.MraidUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class VisibilityTracker {

    @NonNull
    public static final String TAG = "VisibilityTracker";
    private final Context a;
    private final View b;
    private final Callback c;
    private final float d;
    private final Rect e;
    private final Rect f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f43g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ViewTreeObserver.OnPreDrawListener f44h;
    private View.OnAttachStateChangeListener i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f45j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f46k;
    private boolean l;
    private boolean m;
    private boolean n;

    public interface Callback {
        void onVisibilityChanged(boolean z);
    }

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VisibilityTracker.this.a();
            VisibilityTracker.this.l = false;
        }
    }

    public class b implements ViewTreeObserver.OnPreDrawListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            VisibilityTracker.this.b();
            return true;
        }
    }

    public class c implements View.OnAttachStateChangeListener {
        public c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            VisibilityTracker.this.a();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            VisibilityTracker.this.a();
        }
    }

    public VisibilityTracker(@NonNull Context context, @NonNull View view, @NonNull Callback callback) {
        this(context, view, callback, 0.1f);
    }

    public boolean isVisible() {
        return this.f45j;
    }

    public void release() {
        this.n = true;
        this.m = false;
        this.l = false;
        this.b.getViewTreeObserver().removeOnPreDrawListener(this.f44h);
        this.b.removeOnAttachStateChangeListener(this.i);
        Utils.cancelOnUiThread(this.f43g);
    }

    public void start() {
        if (this.n || this.m) {
            return;
        }
        this.m = true;
        if (this.f44h == null) {
            this.f44h = new b();
        }
        if (this.i == null) {
            this.i = new c();
        }
        this.b.getViewTreeObserver().addOnPreDrawListener(this.f44h);
        this.b.addOnAttachStateChangeListener(this.i);
        a();
    }

    public VisibilityTracker(@NonNull Context context, @NonNull View view, @NonNull Callback callback, float f) {
        this.f45j = false;
        this.f46k = false;
        this.l = false;
        this.m = false;
        this.n = false;
        this.a = context;
        this.b = view;
        this.c = callback;
        this.d = f;
        this.e = new Rect();
        this.f = new Rect();
        this.f43g = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.l) {
            return;
        }
        this.l = true;
        Utils.onUiThread(this.f43g, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        try {
            if (this.b.getVisibility() != 0) {
                a(this.b, "Visibility != View.VISIBLE");
                return;
            }
            if (this.b.getParent() == null) {
                a(this.b, "No parent");
                return;
            }
            if (!this.b.getGlobalVisibleRect(this.e)) {
                a(this.b, "Can't get global visible rect");
                return;
            }
            if (Utils.isViewTransparent(this.b)) {
                a(this.b, "View is transparent (alpha = 0)");
                return;
            }
            float width = this.b.getWidth() * this.b.getHeight();
            if (width <= 0.0f) {
                a(this.b, "Ad View width or height is zero, show wasn't tracked");
                return;
            }
            float fWidth = (this.e.width() * this.e.height()) / width;
            if (fWidth < this.d) {
                a(this.b, "Ad View is not completely visible (" + fWidth + "), show wasn't tracked");
                return;
            }
            View topmostView = MraidUtils.getTopmostView(this.a, this.b);
            if (topmostView == null) {
                a(this.b, "Can't obtain root view");
                return;
            }
            topmostView.getGlobalVisibleRect(this.f);
            if (!Rect.intersects(this.e, this.f)) {
                a(this.b, "Ad View is out of current window, show wasn't tracked");
                return;
            }
            a(this.b);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void a(View view, String str) {
        if (!this.f46k) {
            this.f46k = true;
            MraidLog.d(TAG, str, new Object[0]);
        }
        a(false);
    }

    private void a(View view) {
        this.f46k = false;
        a(true);
    }

    private void a(boolean z) {
        if (this.f45j != z) {
            this.f45j = z;
            this.c.onVisibilityChanged(z);
        }
    }
}
