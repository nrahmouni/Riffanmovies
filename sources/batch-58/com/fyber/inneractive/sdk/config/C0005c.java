package com.fyber.inneractive.sdk.config;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import com.facebook.common.R$styleable;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.u0;
import com.fyber.inneractive.sdk.util.w0;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.config.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class C0005c implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ C0007e a;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    public C0005c(C0007e c0007e) {
        this.a = c0007e;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (this.a.e.hasMessages(R$styleable.AppCompatTheme_windowFixedWidthMinor) || this.a.a.get()) {
            return;
        }
        this.a.e.sendEmptyMessageDelayed(R$styleable.AppCompatTheme_windowFixedWidthMinor, 3000L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        com.fyber.inneractive.sdk.cache.session.g gVar;
        this.a.e.removeMessages(R$styleable.AppCompatTheme_windowFixedWidthMinor);
        C0007e c0007e = this.a;
        if (c0007e.a.compareAndSet(true, false)) {
            if (c0007e.b) {
                IAlog.a("onActivityResumed: restartSession", new Object[0]);
                c0007e.b = false;
                Y y = c0007e.d;
                if (y != null) {
                    com.fyber.inneractive.sdk.cache.session.e eVar = y.a;
                    if (eVar != null) {
                        com.fyber.inneractive.sdk.cache.session.i iVar = eVar.a;
                        for (com.fyber.inneractive.sdk.cache.session.enums.c cVar : com.fyber.inneractive.sdk.cache.session.enums.c.values()) {
                            if (cVar != com.fyber.inneractive.sdk.cache.session.enums.c.NONE && (gVar = (com.fyber.inneractive.sdk.cache.session.g) iVar.a.get(cVar)) != null && gVar.a != 0) {
                                eVar.a(cVar, gVar);
                            }
                        }
                        com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.cache.session.d(eVar, com.fyber.inneractive.sdk.cache.session.enums.a.NEW_SESSION, com.fyber.inneractive.sdk.cache.session.enums.c.NONE));
                    }
                    c0007e.d.c.put("SESSION_STAMP", Long.toString(SystemClock.elapsedRealtime()));
                    c0007e.d.b.clear();
                }
            }
            w0 w0Var = c0007e.c;
            if (w0Var != null) {
                w0Var.d = false;
                w0Var.f = 0L;
                u0 u0Var = w0Var.c;
                if (u0Var != null) {
                    u0Var.removeMessages(1932593528);
                }
            }
        }
    }
}
