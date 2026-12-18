package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class h1 implements Application.ActivityLifecycleCallbacks {
    public final f1 a;
    public WeakReference b;
    public final /* synthetic */ Context c;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        wh.p.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        wh.p.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        wh.p.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        wh.p.g(activity, "activity");
        wh.p.g(bundle, "outState");
    }

    public h1(Context context) {
        this.c = context;
        Looper mainLooper = Looper.getMainLooper();
        wh.p.f(mainLooper, "getMainLooper(...)");
        this.a = new f1(mainLooper);
    }

    public static final void a(Context context, h1 h1Var) {
        wh.p.g(context, "$context");
        wh.p.g(h1Var, "this$0");
        if (i1.a(i1.a, context) || h1Var.b != null) {
            return;
        }
        h1Var.a.sendEmptyMessageDelayed(1001, 3000L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        wh.p.g(activity, "activity");
        WeakReference weakReference = this.b;
        if (!wh.p.b(weakReference != null ? (Activity) weakReference.get() : null, activity)) {
            this.b = new WeakReference(activity);
        }
        this.a.removeMessages(1001);
        this.a.sendEmptyMessage(1002);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        wh.p.g(activity, "activity");
        WeakReference weakReference = this.b;
        if (!wh.p.b(weakReference != null ? (Activity) weakReference.get() : null, activity)) {
            this.b = new WeakReference(activity);
        }
        this.a.removeMessages(1001);
        this.a.sendEmptyMessage(1002);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        wh.p.g(activity, "activity");
        WeakReference weakReference = this.b;
        if (wh.p.b(weakReference != null ? (Activity) weakReference.get() : null, activity)) {
            this.a.sendEmptyMessageDelayed(1001, 3000L);
        } else if (this.b == null) {
            Kb.a(new z6.h5(this.c, this));
        }
    }
}
