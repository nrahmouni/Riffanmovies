package com.safedk.android.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class b implements Application.ActivityLifecycleCallbacks {
    private static final String a = "LifecycleManager";
    private static b b = null;
    private static final Object c = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f20h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinkedHashSet<WeakReference<Activity>> f21d = new LinkedHashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList<WeakReference<Activity>> f22e = new ArrayList<>();
    private int f = 0;
    private boolean g = true;
    private Set<a> i = Collections.newSetFromMap(new ConcurrentHashMap());

    private b() {
    }

    public ArrayList<WeakReference<Activity>> getAppActivities() {
        return this.f22e;
    }

    public static synchronized b getInstance() {
        if (b == null) {
            b = new b();
        }
        return b;
    }

    public void AddActivity(Activity activity) {
        this.f21d.add(new WeakReference<>(activity));
        if (!BrandSafetyUtils.d(activity.getClass())) {
            this.f22e.add(new WeakReference<>(activity));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Activity] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v17, types: [android.app.Activity, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    public Activity getForegroundActivity() {
        Throwable th;
        ?? r0;
        Throwable th2;
        ?? r3;
        String str = null;
        try {
            if (this.f21d.size() > 0) {
                synchronized (this.f21d) {
                    try {
                        r0 = (Activity) ((WeakReference) this.f21d.toArray()[this.f21d.size() - 1]).get();
                        try {
                            if (r0 != 0) {
                                try {
                                    str = a;
                                    Logger.d(a, "getForegroundActivity Foreground activity is " + r0);
                                } catch (Throwable th3) {
                                    th = th3;
                                    r0 = r0;
                                    Logger.e(a, "Exception in getForegroundActivity : " + th.getMessage(), th);
                                    new CrashReporter().caughtException(th);
                                }
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            r3 = r0;
                            while (true) {
                                try {
                                    try {
                                        throw th2;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        r0 = r3;
                                        Logger.e(a, "Exception in getForegroundActivity : " + th.getMessage(), th);
                                        new CrashReporter().caughtException(th);
                                        return r0;
                                    }
                                } catch (Throwable th6) {
                                    th2 = th6;
                                }
                            }
                        }
                    } catch (Throwable th7) {
                        th2 = th7;
                        r3 = 0;
                    }
                }
            } else {
                Logger.d(a, "No foreground activity found");
                r0 = 0;
            }
        } catch (Throwable th8) {
            th = th8;
            r0 = str;
        }
        return r0;
    }

    public boolean isInBackground() {
        return this.g;
    }

    public synchronized boolean isInterstitialActivity(Context activity) {
        boolean z = false;
        synchronized (this) {
            if (this.f != 0 && this.f == System.identityHashCode(activity)) {
                z = true;
            }
        }
        return z;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (f20h) {
            Logger.d(a, "onActivityCreated " + activity.toString());
            if (!BrandSafetyUtils.d(activity.getClass())) {
                this.f22e.add(new WeakReference<>(activity));
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        try {
            if (f20h) {
                Logger.d(a, "onActivityStarted " + activity.toString());
                synchronized (this.f21d) {
                    this.f21d.add(new WeakReference<>(activity));
                }
                if (this.f21d.size() == 1) {
                    c();
                }
            }
        } catch (Throwable th) {
            Logger.e(a, "onActivityStarted failed", th);
            new CrashReporter().caughtException(th);
        }
    }

    private String a() {
        StringBuilder sb = new StringBuilder("{ ");
        synchronized (this.f21d) {
            Iterator<WeakReference<Activity>> it = this.f21d.iterator();
            while (it.hasNext()) {
                sb.append(it.next().get()).append(" ");
            }
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        try {
            if (f20h) {
                Logger.d(a, "onActivityResumed " + activity.toString() + ", isActive=" + f20h + ", foregroundActivities=" + a());
                boolean zA = false;
                if (BrandSafetyUtils.d(activity.getClass())) {
                    this.f = System.identityHashCode(activity);
                    zA = SafeDK.getInstance().a(activity);
                } else {
                    SafeDK.getInstance().d(activity);
                }
                if (!zA || BrandSafetyUtils.c(activity.getClass())) {
                    SafeDK.getInstance().c(activity);
                }
            }
        } catch (Throwable th) {
            Logger.e(a, "onActivityResumed failed", th);
            new CrashReporter().caughtException(th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        try {
            if (f20h) {
                Logger.d(a, "onActivityPaused " + activity.toString());
                if (BrandSafetyUtils.d(activity.getClass())) {
                    SafeDK.getInstance().b(activity);
                } else {
                    SafeDK.getInstance().e(activity);
                }
            }
        } catch (Throwable th) {
            Logger.e(a, "onActivityPaused failed", th);
            new CrashReporter().caughtException(th);
        }
    }

    public synchronized void removeActivity(Activity activity, Collection<WeakReference<Activity>> collection) {
        for (WeakReference<Activity> weakReference : collection) {
            if (weakReference.get() == activity) {
                collection.remove(weakReference);
                weakReference.clear();
                break;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        try {
            if (f20h) {
                Logger.d(a, "onActivityStopped " + activity.toString());
                synchronized (this.f21d) {
                    removeActivity(activity, this.f21d);
                }
                Logger.d(a, "onActivityStopped foregroundActivities=" + a());
                if (this.f21d.size() == 0) {
                    b();
                }
            }
        } catch (Throwable th) {
            Logger.e(a, "onActivityStopped failed", th);
            new CrashReporter().caughtException(th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        if (f20h) {
            Logger.d(a, "onActivitySaveInstanceState " + activity.toString());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (f20h) {
            Logger.d(a, "onActivityDestroyed " + activity.toString());
            if (BrandSafetyUtils.d(activity.getClass())) {
                SafeDK.getInstance().a(activity.toString());
            } else {
                removeActivity(activity, this.f22e);
            }
        }
    }

    private void a(boolean z) {
        this.g = z;
    }

    private void b() {
        Logger.d(a, "Identified background");
        a(true);
        for (a aVar : this.i) {
            Logger.d(a, "notifyBackground to " + aVar.getClass().getCanonicalName());
            aVar.g();
        }
    }

    private void c() {
        Logger.d(a, "Identified foreground");
        a(false);
        Iterator<a> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().h();
        }
    }

    public synchronized void registerBackgroundForegroundListener(a listener) {
        try {
            if (f20h && !this.i.contains(listener) && !a(listener)) {
                Logger.d(a, "Adding " + listener.getClass() + " to listen to BG FG events");
                this.i.add(listener);
                if (isInBackground()) {
                    listener.g();
                } else {
                    listener.h();
                }
            }
        } catch (Throwable th) {
            Logger.e(a, "Failed to add listener to BG/FG events", th);
            new CrashReporter().caughtException(th);
        }
    }

    private boolean a(a aVar) {
        Logger.d(a, "listenersContainsType started, listener is " + aVar.getClass());
        ArrayList arrayList = new ArrayList();
        if (this.i != null) {
            Logger.d(a, "listenersContainsType iteration listener is " + aVar.getClass());
            Iterator<a> it = this.i.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getClass().getCanonicalName());
            }
        }
        return arrayList.contains(aVar.getClass().getCanonicalName());
    }

    public synchronized void clearBackgroundForegroundListeners() {
        Logger.d(a, "Clearing Background Foreground listeners collection");
        this.i = Collections.newSetFromMap(new ConcurrentHashMap());
    }

    public static void setActiveMode(boolean enable) {
        f20h = enable;
        Logger.d(a, "setting active mode to " + enable);
    }
}
