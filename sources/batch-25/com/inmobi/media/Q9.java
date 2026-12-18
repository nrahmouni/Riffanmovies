package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.squareup.picasso.Picasso;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Q9 implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        wh.p.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        wh.p.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        wh.p.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        wh.p.g(activity, "activity");
        wh.p.g(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        wh.p.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        wh.p.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        WeakReference weakReferenceA;
        wh.p.g(activity, "activity");
        synchronized (R9.a()) {
            if (R9.c() != null && (weakReferenceA = R9.a(R9.a, activity)) != null) {
                activity.getApplication().unregisterActivityLifecycleCallbacks(this);
                R9.b().remove(weakReferenceA);
                if (R9.b().isEmpty()) {
                    wh.p.f(R9.d(), "access$getTAG$p(...)");
                    Objects.toString(R9.c());
                    Picasso picassoC = R9.c();
                    if (picassoC != null) {
                        picassoC.shutdown();
                    }
                    R9.a(null);
                }
            }
            ih.s sVar = ih.s.a;
        }
    }
}
