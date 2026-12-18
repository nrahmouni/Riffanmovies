package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class jm {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private jo f928;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private boolean f925 = false;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Handler f927 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private jh f926 = new jf() { // from class: com.ironsource.adqualitysdk.sdk.i.jm.4
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            jm.m1005(jm.this);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            jm.m1005(jm.this);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            jm.m1004(jm.this, activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            jm.m1007(jm.this, activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            jm.m1005(jm.this);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            jm.m1005(jm.this);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            jm.m1005(jm.this);
        }
    };

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ boolean m1008(jm jmVar) {
        jmVar.f925 = true;
        return true;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ void m1004(jm jmVar, final Activity activity) {
        jmVar.f927.postDelayed(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jm.2
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m1010() {
                jm.m1008(jm.this);
                if (jm.this.f928 != null) {
                    jm.this.f928.ﻛ(activity);
                }
            }
        }, 500L);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ void m1005(jm jmVar) {
        jmVar.f927.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m1007(jm jmVar, Activity activity) {
        if (jmVar.f925) {
            jmVar.f925 = false;
            jo joVar = jmVar.f928;
            if (joVar != null) {
                joVar.ﾒ(activity);
            }
        }
        jmVar.f927.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m1009() {
        this.f927.removeCallbacksAndMessages(null);
        if (this.f926 != null) {
            ji.ｋ().ﻐ(this.f926);
            this.f926 = null;
        }
    }

    public jm(jo joVar) {
        this.f928 = joVar;
        ji.ｋ().ﻛ(this.f926);
    }
}
