package com.ironsource.mediationsdk.testSuite;

import android.app.Activity;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.ironsource.fu;
import com.ironsource.ki;
import com.ironsource.ru;
import com.ironsource.wu;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import e7.a;
import e7.b;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class TestSuiteActivity extends Activity implements ki {
    private RelativeLayout a;
    private wu b;
    private ru c;

    private final String a() {
        Bundle extras;
        if (getIntent() == null || getIntent().getExtras() == null || (extras = getIntent().getExtras()) == null) {
            return null;
        }
        return extras.getString("controllerUrl");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(TestSuiteActivity testSuiteActivity) {
        p.g(testSuiteActivity, "this$0");
        testSuiteActivity.finish();
    }

    private final JSONObject b() {
        String strB = new fu().b(this);
        try {
            return strB == null || strB.length() == 0 ? IronSourceVideoBridge.jsonObjectInit() : IronSourceVideoBridge.jsonObjectInit(strB);
        } catch (Exception unused) {
            return IronSourceVideoBridge.jsonObjectInit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(TestSuiteActivity testSuiteActivity) {
        p.g(testSuiteActivity, "this$0");
        wu wuVar = testSuiteActivity.b;
        wu wuVar2 = null;
        if (wuVar == null) {
            p.y("mWebViewWrapper");
            wuVar = null;
        }
        if (wuVar.c().getParent() == null) {
            RelativeLayout relativeLayout = testSuiteActivity.a;
            if (relativeLayout == null) {
                p.y("mContainer");
                relativeLayout = null;
            }
            wu wuVar3 = testSuiteActivity.b;
            if (wuVar3 == null) {
                p.y("mWebViewWrapper");
                wuVar3 = null;
            }
            relativeLayout.removeView(wuVar3.d());
            RelativeLayout relativeLayout2 = testSuiteActivity.a;
            if (relativeLayout2 == null) {
                p.y("mContainer");
                relativeLayout2 = null;
            }
            wu wuVar4 = testSuiteActivity.b;
            if (wuVar4 == null) {
                p.y("mWebViewWrapper");
                wuVar4 = null;
            }
            relativeLayout2.addView(wuVar4.c(), testSuiteActivity.c());
            wu wuVar5 = testSuiteActivity.b;
            if (wuVar5 == null) {
                p.y("mWebViewWrapper");
            } else {
                wuVar2 = wuVar5;
            }
            wuVar2.b();
        }
    }

    private final RelativeLayout.LayoutParams c() {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.supersonicads", me);
        return super.dispatchTouchEvent(me);
    }

    public final RelativeLayout getContainer() {
        RelativeLayout relativeLayout = this.a;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        p.y("mContainer");
        return null;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
    }

    public void onClosed() {
        runOnUiThread(new b(this));
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.a = relativeLayout;
        setContentView(relativeLayout, c());
        wu wuVar = new wu(this, this, b(), a());
        this.b = wuVar;
        ru ruVar = new ru(wuVar);
        this.c = ruVar;
        ruVar.d();
        RelativeLayout relativeLayout2 = this.a;
        wu wuVar2 = null;
        if (relativeLayout2 == null) {
            p.y("mContainer");
            relativeLayout2 = null;
        }
        wu wuVar3 = this.b;
        if (wuVar3 == null) {
            p.y("mWebViewWrapper");
        } else {
            wuVar2 = wuVar3;
        }
        relativeLayout2.addView(wuVar2.d(), c());
    }

    @Override // android.app.Activity
    public void onDestroy() {
        ru ruVar = this.c;
        wu wuVar = null;
        if (ruVar == null) {
            p.y("mNativeBridge");
            ruVar = null;
        }
        ruVar.a();
        RelativeLayout relativeLayout = this.a;
        if (relativeLayout == null) {
            p.y("mContainer");
            relativeLayout = null;
        }
        relativeLayout.removeAllViews();
        wu wuVar2 = this.b;
        if (wuVar2 == null) {
            p.y("mWebViewWrapper");
        } else {
            wuVar = wuVar2;
        }
        wuVar.a();
        super.onDestroy();
    }

    public void onUIReady() {
        runOnUiThread(new a(this));
    }
}
