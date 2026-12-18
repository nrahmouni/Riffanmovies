package com.facebook.ads.internal.view.rewardedvideo;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.facebook.ads.redexgen.X.Ef;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class EndCardV2ScreenshotRecyclerAdapter$1 implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ Ef A00;

    public EndCardV2ScreenshotRecyclerAdapter$1(Ef ef) {
        this.A00 = ef;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (activity == Ef.A03(this.A00).A0E()) {
            Ef.A01(this.A00).removeCallbacks(Ef.A06(this.A00));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Ef.A01(this.A00).post(Ef.A06(this.A00));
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
}
