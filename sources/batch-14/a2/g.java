package a2;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import wh.p;

/* JADX INFO: compiled from: ViewObserver.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class g implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final a d = new a(null);
    public static final Map<Integer, g> e = new HashMap();
    public final WeakReference<Activity> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f7b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f8c;

    /* JADX INFO: compiled from: ViewObserver.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final void a(Activity activity) {
            p.g(activity, "activity");
            int iHashCode = activity.hashCode();
            Map mapB = g.b();
            Integer numValueOf = Integer.valueOf(iHashCode);
            Object gVar = mapB.get(numValueOf);
            if (gVar == null) {
                gVar = new g(activity, null);
                mapB.put(numValueOf, gVar);
            }
            g.c((g) gVar);
        }

        public final void b(Activity activity) {
            p.g(activity, "activity");
            g gVar = (g) g.b().remove(Integer.valueOf(activity.hashCode()));
            if (gVar == null) {
                return;
            }
            g.d(gVar);
        }
    }

    public g(Activity activity) {
        this.a = new WeakReference<>(activity);
        this.f7b = new Handler(Looper.getMainLooper());
        this.f8c = new AtomicBoolean(false);
    }

    public /* synthetic */ g(Activity activity, wh.i iVar) {
        this(activity);
    }

    public static final /* synthetic */ Map b() {
        if (g2.a.d(g.class)) {
            return null;
        }
        try {
            return e;
        } catch (Throwable th) {
            g2.a.b(th, g.class);
            return null;
        }
    }

    public static final /* synthetic */ void c(g gVar) {
        if (g2.a.d(g.class)) {
            return;
        }
        try {
            gVar.g();
        } catch (Throwable th) {
            g2.a.b(th, g.class);
        }
    }

    public static final /* synthetic */ void d(g gVar) {
        if (g2.a.d(g.class)) {
            return;
        }
        try {
            gVar.h();
        } catch (Throwable th) {
            g2.a.b(th, g.class);
        }
    }

    public static final void f(g gVar) {
        if (g2.a.d(g.class)) {
            return;
        }
        try {
            p.g(gVar, "this$0");
            try {
                w1.g gVar2 = w1.g.a;
                View viewE = w1.g.e(gVar.a.get());
                Activity activity = gVar.a.get();
                if (viewE != null && activity != null) {
                    for (View view : c.a(viewE)) {
                        if (!s1.b.g(view)) {
                            String strD = c.d(view);
                            if ((strD.length() > 0) && strD.length() <= 300) {
                                j.a aVar = j.e;
                                String localClassName = activity.getLocalClassName();
                                p.f(localClassName, "activity.localClassName");
                                aVar.d(view, viewE, localClassName);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            g2.a.b(th, g.class);
        }
    }

    public final void e() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            Runnable runnable = new Runnable() { // from class: a2.f
                @Override // java.lang.Runnable
                public final void run() {
                    g.f(this.a);
                }
            };
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                runnable.run();
            } else {
                this.f7b.post(runnable);
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void g() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (this.f8c.getAndSet(true)) {
                return;
            }
            w1.g gVar = w1.g.a;
            View viewE = w1.g.e(this.a.get());
            if (viewE == null) {
                return;
            }
            ViewTreeObserver viewTreeObserver = viewE.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnGlobalLayoutListener(this);
                e();
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void h() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (!this.f8c.getAndSet(false)) {
                return;
            }
            w1.g gVar = w1.g.a;
            View viewE = w1.g.e(this.a.get());
            if (viewE == null) {
                return;
            }
            ViewTreeObserver viewTreeObserver = viewE.getViewTreeObserver();
            if (!viewTreeObserver.isAlive()) {
                return;
            }
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            e();
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }
}
