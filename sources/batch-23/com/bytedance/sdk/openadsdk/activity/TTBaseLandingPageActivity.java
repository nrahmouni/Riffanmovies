package com.bytedance.sdk.openadsdk.activity;

import android.os.SystemClock;
import android.view.MotionEvent;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class TTBaseLandingPageActivity extends TTBaseActivity {
    private long IlO;
    private long MY;

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.bytedance.sdk", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        long j = this.IlO;
        if (j > 0) {
            com.bytedance.sdk.openadsdk.utils.Cc.IlO(j);
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.MY > 0) {
            this.IlO += SystemClock.elapsedRealtime() - this.MY;
            this.MY = 0L;
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (com.bytedance.sdk.openadsdk.utils.Cc.EO()) {
            this.MY = SystemClock.elapsedRealtime();
        }
    }
}
