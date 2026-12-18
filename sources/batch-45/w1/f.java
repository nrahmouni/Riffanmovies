package w1;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.RestrictTo;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.a0;
import com.facebook.internal.j0;
import com.facebook.internal.q;
import ih.s;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import o1.t;
import wh.p;

/* JADX INFO: compiled from: ActivityLifecycleTracker.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class f {
    public static final f a = new f();
    public static final String b;
    public static final ScheduledExecutorService c;
    public static volatile ScheduledFuture<?> d;
    public static final Object e;
    public static final AtomicInteger f;
    public static volatile l g;
    public static final AtomicBoolean h;
    public static String i;
    public static long j;
    public static int k;
    public static WeakReference<Activity> l;

    /* JADX INFO: compiled from: ActivityLifecycleTracker.kt */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            p.g(activity, "activity");
            a0.e.b(LoggingBehavior.APP_EVENTS, f.b, "onActivityCreated");
            g.a();
            f.p(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            p.g(activity, "activity");
            a0.e.b(LoggingBehavior.APP_EVENTS, f.b, "onActivityDestroyed");
            f.a.r(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            p.g(activity, "activity");
            a0.e.b(LoggingBehavior.APP_EVENTS, f.b, "onActivityPaused");
            g.a();
            f.a.s(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            p.g(activity, "activity");
            a0.e.b(LoggingBehavior.APP_EVENTS, f.b, "onActivityResumed");
            g.a();
            f.v(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            p.g(activity, "activity");
            p.g(bundle, "outState");
            a0.e.b(LoggingBehavior.APP_EVENTS, f.b, "onActivitySaveInstanceState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            p.g(activity, "activity");
            f.k++;
            a0.e.b(LoggingBehavior.APP_EVENTS, f.b, "onActivityStarted");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            p.g(activity, "activity");
            a0.e.b(LoggingBehavior.APP_EVENTS, f.b, "onActivityStopped");
            AppEventsLogger.b.h();
            f.k--;
        }
    }

    static {
        String canonicalName = f.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.internal.ActivityLifecycleTracker";
        }
        b = canonicalName;
        c = Executors.newSingleThreadScheduledExecutor();
        e = new Object();
        f = new AtomicInteger(0);
        h = new AtomicBoolean(false);
    }

    public static final Activity l() {
        WeakReference<Activity> weakReference = l;
        if (weakReference == null || weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public static final UUID m() {
        l lVar;
        if (g == null || (lVar = g) == null) {
            return null;
        }
        return lVar.d();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final boolean o() {
        return k == 0;
    }

    public static final void p(Activity activity) {
        c.execute(new Runnable() { // from class: w1.d
            @Override // java.lang.Runnable
            public final void run() {
                f.q();
            }
        });
    }

    public static final void q() {
        if (g == null) {
            g = l.g.b();
        }
    }

    public static final void t(final long j2, final String str) {
        p.g(str, "$activityName");
        if (g == null) {
            g = new l(Long.valueOf(j2), null, null, 4, null);
        }
        l lVar = g;
        if (lVar != null) {
            lVar.k(Long.valueOf(j2));
        }
        if (f.get() <= 0) {
            Runnable runnable = new Runnable() { // from class: w1.e
                @Override // java.lang.Runnable
                public final void run() {
                    f.u(j2, str);
                }
            };
            synchronized (e) {
                d = c.schedule(runnable, a.n(), TimeUnit.SECONDS);
                s sVar = s.a;
            }
        }
        long j3 = j;
        h.e(str, j3 > 0 ? (j2 - j3) / ((long) 1000) : 0L);
        l lVar2 = g;
        if (lVar2 == null) {
            return;
        }
        lVar2.m();
    }

    public static final void u(long j2, String str) {
        p.g(str, "$activityName");
        if (g == null) {
            g = new l(Long.valueOf(j2), null, null, 4, null);
        }
        if (f.get() <= 0) {
            m mVar = m.a;
            m.e(str, g, i);
            l.g.a();
            g = null;
        }
        synchronized (e) {
            d = null;
            s sVar = s.a;
        }
    }

    public static final void v(Activity activity) {
        p.g(activity, "activity");
        l = new WeakReference<>(activity);
        f.incrementAndGet();
        a.k();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        j = jCurrentTimeMillis;
        final String strT = j0.t(activity);
        r1.e.l(activity);
        p1.b.d(activity);
        a2.e.h(activity);
        u1.k.b();
        final Context applicationContext = activity.getApplicationContext();
        c.execute(new Runnable() { // from class: w1.c
            @Override // java.lang.Runnable
            public final void run() {
                f.w(jCurrentTimeMillis, strT, applicationContext);
            }
        });
    }

    public static final void w(long j2, String str, Context context) {
        l lVar;
        p.g(str, "$activityName");
        l lVar2 = g;
        Long lE = lVar2 == null ? null : lVar2.e();
        if (g == null) {
            g = new l(Long.valueOf(j2), null, null, 4, null);
            m mVar = m.a;
            String str2 = i;
            p.f(context, "appContext");
            m.c(str, null, str2, context);
        } else if (lE != null) {
            long jLongValue = j2 - lE.longValue();
            if (jLongValue > a.n() * 1000) {
                m mVar2 = m.a;
                m.e(str, g, i);
                String str3 = i;
                p.f(context, "appContext");
                m.c(str, null, str3, context);
                g = new l(Long.valueOf(j2), null, null, 4, null);
            } else if (jLongValue > 1000 && (lVar = g) != null) {
                lVar.h();
            }
        }
        l lVar3 = g;
        if (lVar3 != null) {
            lVar3.k(Long.valueOf(j2));
        }
        l lVar4 = g;
        if (lVar4 == null) {
            return;
        }
        lVar4.m();
    }

    public static final void x(Application application, String str) {
        p.g(application, "application");
        if (h.compareAndSet(false, true)) {
            FeatureManager featureManager = FeatureManager.a;
            FeatureManager.a(FeatureManager.Feature.CodelessEvents, new FeatureManager.a() { // from class: w1.a
                public final void a(boolean z) {
                    f.y(z);
                }
            });
            i = str;
            application.registerActivityLifecycleCallbacks(new a());
        }
    }

    public static final void y(boolean z) {
        if (z) {
            r1.e.f();
        } else {
            r1.e.e();
        }
    }

    public final void k() {
        ScheduledFuture<?> scheduledFuture;
        synchronized (e) {
            if (d != null && (scheduledFuture = d) != null) {
                scheduledFuture.cancel(false);
            }
            d = null;
            s sVar = s.a;
        }
    }

    public final int n() {
        FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
        q qVarF = FetchedAppSettingsManager.f(t.m());
        return qVarF == null ? i.a() : qVarF.i();
    }

    public final void s(Activity activity) {
        AtomicInteger atomicInteger = f;
        if (atomicInteger.decrementAndGet() < 0) {
            atomicInteger.set(0);
            Log.w(b, "Unexpected activity pause without a matching activity resume. Logging data may be incorrect. Make sure you call activateApp from your Application's onCreate method");
        }
        k();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final String strT = j0.t(activity);
        r1.e.k(activity);
        c.execute(new Runnable() { // from class: w1.b
            @Override // java.lang.Runnable
            public final void run() {
                f.t(jCurrentTimeMillis, strT);
            }
        });
    }

    public final void r(Activity activity) {
        r1.e.j(activity);
    }
}
