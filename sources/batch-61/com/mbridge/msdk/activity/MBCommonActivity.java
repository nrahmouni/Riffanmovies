package com.mbridge.msdk.activity;

import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.foundation.webview.b;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class MBCommonActivity extends DomainMBCommonActivity {
    public static final /* synthetic */ int e = 0;
    private boolean d = false;

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.mintegral.msdk", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        super.onCreate(bundle);
    }

    @Override // android.app.Activity
    public void finish() {
        BrowserView browserView = ((DomainMBCommonActivity) this).browserView;
        if (browserView != null) {
            browserView.setListener(null);
            ((DomainMBCommonActivity) this).browserView.destroy();
        }
        BrowserView browserView2 = (BrowserView) b.a.remove(((DomainMBCommonActivity) this).a);
        if (browserView2 != null) {
            browserView2.setListener(null);
            browserView2.destroy();
        }
        this.d = true;
        super.finish();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!this.d) {
            BrowserView browserView = ((DomainMBCommonActivity) this).browserView;
            if (browserView != null) {
                browserView.setListener(null);
                ((DomainMBCommonActivity) this).browserView.destroy();
            }
            BrowserView browserView2 = (BrowserView) b.a.remove(((DomainMBCommonActivity) this).a);
            if (browserView2 != null) {
                browserView2.setListener(null);
                browserView2.destroy();
            }
        }
    }
}
