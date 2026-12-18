package com.ironsource;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.widget.RelativeLayout;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class tu implements du.c, du.d, du.b {
    private final WeakReference<TestSuiteActivity> a;
    private final Handler b;
    private RelativeLayout c;
    private IronSourceBannerLayout d;

    public tu(TestSuiteActivity testSuiteActivity, Handler handler) {
        wh.p.g(testSuiteActivity, "activity");
        wh.p.g(handler, "handler");
        this.a = new WeakReference<>(testSuiteActivity);
        this.b = handler;
    }

    private final RelativeLayout a(TestSuiteActivity testSuiteActivity) {
        RelativeLayout relativeLayout = new RelativeLayout(testSuiteActivity);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        return relativeLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(tu tuVar) {
        RelativeLayout container;
        wh.p.g(tuVar, "this$0");
        RelativeLayout relativeLayout = tuVar.c;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        TestSuiteActivity testSuiteActivityF = tuVar.f();
        if (testSuiteActivityF != null && (container = testSuiteActivityF.getContainer()) != null) {
            container.removeView(tuVar.c);
        }
        tuVar.c = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(tu tuVar, TestSuiteActivity testSuiteActivity) {
        wh.p.g(tuVar, "this$0");
        RelativeLayout relativeLayout = tuVar.c;
        if (relativeLayout != null) {
            relativeLayout.addView(tuVar.d);
        }
        testSuiteActivity.getContainer().addView(tuVar.c);
    }

    private final TestSuiteActivity f() {
        return this.a.get();
    }

    public void a(double d) {
        final TestSuiteActivity testSuiteActivityF;
        if (this.c != null || (testSuiteActivityF = f()) == null) {
            return;
        }
        IronSourceBannerLayout ironSourceBannerLayout = this.d;
        if (ironSourceBannerLayout != null) {
            ironSourceBannerLayout.setLayoutParams(vu.a.a((Context) testSuiteActivityF));
        }
        this.c = a(testSuiteActivityF);
        this.b.post(new Runnable() { // from class: com.ironsource.q10
            @Override // java.lang.Runnable
            public final void run() {
                tu.a(this.a, testSuiteActivityF);
            }
        });
    }

    public void a(ju juVar) {
        wh.p.g(juVar, "loadAdConfig");
        qu quVar = qu.a;
        quVar.a(IronSource.AD_UNIT.INTERSTITIAL, juVar);
        quVar.g();
    }

    public void a(ju juVar, String str, int i, int i2) {
        wh.p.g(juVar, "loadAdConfig");
        wh.p.g(str, "description");
        b();
        qu quVar = qu.a;
        quVar.a(IronSource.AD_UNIT.BANNER, juVar);
        TestSuiteActivity testSuiteActivityF = f();
        if (testSuiteActivityF != null) {
            IronSourceBannerLayout ironSourceBannerLayoutA = quVar.a(testSuiteActivityF, quVar.a(str, i, i2));
            this.d = ironSourceBannerLayoutA;
            quVar.b(ironSourceBannerLayoutA);
        }
    }

    public boolean a() {
        return qu.a.f();
    }

    public void b() {
        IronSourceBannerLayout ironSourceBannerLayout = this.d;
        if (ironSourceBannerLayout != null) {
            qu.a.a(ironSourceBannerLayout);
        }
        this.b.post(new r10(this));
        this.d = null;
    }

    public void b(ju juVar) {
        wh.p.g(juVar, "loadAdConfig");
        qu quVar = qu.a;
        quVar.a(IronSource.AD_UNIT.REWARDED_VIDEO, juVar);
        quVar.h();
    }

    public void c() {
        qu.a.a((Activity) this.a.get());
    }

    public void d() {
        qu.a.b((Activity) this.a.get());
    }

    public boolean e() {
        return qu.a.e();
    }
}
