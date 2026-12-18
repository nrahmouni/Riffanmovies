package com.applovin.impl;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class r1 implements c2.a, AppLovinBroadcastManager.Receiver, com.applovin.impl.adview.a.b {
    public int A;
    public boolean B;
    private ContentObserver C;
    private Float D;
    public AppLovinAdClickListener E;
    public AppLovinAdDisplayListener F;
    public AppLovinAdVideoPlaybackListener G;
    public final c2 H;
    public t6 I;
    public t6 J;
    public boolean K;
    private final d0 L;
    private boolean M;
    public final com.applovin.impl.sdk.ad.b a;
    public final com.applovin.impl.sdk.k b;
    public final com.applovin.impl.sdk.o c;
    public Activity d;
    private final int e;
    private final Handler f;
    private final com.applovin.impl.b g;
    private final com.applovin.impl.sdk.i.a h;
    public AppLovinAdView i;
    public com.applovin.impl.adview.k j;
    public final com.applovin.impl.adview.g k;
    public final com.applovin.impl.adview.g l;
    public final long m;
    private final AtomicBoolean n;
    private final AtomicBoolean o;
    private boolean p;
    public long q;
    public long r;
    private boolean s;
    public boolean t;
    public int u;
    public boolean v;
    private int w;
    private final ArrayList x;
    public int y;
    public int z;

    public class a implements AppLovinAdDisplayListener {
        public a() {
        }

        public void adDisplayed(AppLovinAd appLovinAd) {
            com.applovin.impl.sdk.o oVar = r1.this.c;
            if (com.applovin.impl.sdk.o.a()) {
                r1.this.c.a("AppLovinFullscreenActivity", "Web content rendered");
            }
        }

        public void adHidden(AppLovinAd appLovinAd) {
            com.applovin.impl.sdk.o oVar = r1.this.c;
            if (com.applovin.impl.sdk.o.a()) {
                r1.this.c.a("AppLovinFullscreenActivity", "Closing from WebView");
            }
            r1.this.a("web_view");
        }
    }

    public class b implements com.applovin.impl.sdk.i.a {
        public b() {
        }

        public void a(int i) {
            r1 r1Var = r1.this;
            if (r1Var.A != com.applovin.impl.sdk.i.h) {
                r1Var.B = true;
            }
            com.applovin.impl.adview.b bVarF = r1Var.i.getController().f();
            if (bVarF == null) {
                com.applovin.impl.sdk.o oVar = r1.this.c;
                if (com.applovin.impl.sdk.o.a()) {
                    r1.this.c.k("AppLovinFullscreenActivity", "Unable to handle ringer mode change: no valid web view.");
                }
            } else if (com.applovin.impl.sdk.i.a(i) && !com.applovin.impl.sdk.i.a(r1.this.A)) {
                bVarF.a("javascript:al_muteSwitchOn();");
            } else if (i == 2) {
                bVarF.a("javascript:al_muteSwitchOff();");
            }
            r1.this.A = i;
        }
    }

    public class c extends com.applovin.impl.b {
        public final /* synthetic */ com.applovin.impl.sdk.k a;

        public c(com.applovin.impl.sdk.k kVar) {
            this.a = kVar;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (!r1.this.A() && a(activity)) {
                r1.this.e();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (r1.this.A() && a(activity)) {
                r1.this.e();
            }
        }

        private boolean a(Activity activity) {
            return activity.getClass().getName().equals(a7.a(activity.getApplicationContext(), "AppLovinFullscreenActivity", this.a));
        }
    }

    public class d extends ContentObserver {
        public final /* synthetic */ com.applovin.impl.sdk.k a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Handler handler, com.applovin.impl.sdk.k kVar) {
            super(handler);
            this.a = kVar;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            Float fB = this.a.q().b();
            if (fB == null || r1.this.D == null || fB.equals(r1.this.D)) {
                return;
            }
            String str = fB.floatValue() > r1.this.D.floatValue() ? "volume_up" : "volume_down";
            JSONObject jSONObject = new JSONObject();
            JsonUtils.putDouble(jSONObject, "volume", fB.floatValue());
            r1.this.e("javascript:al_onVolumeChangedEvent('" + str + "'," + jSONObject + ");");
            r1.this.D = fB;
        }
    }

    public class e extends com.applovin.impl.b {
        public final /* synthetic */ g4 a;

        public e(g4 g4Var) {
            this.a = g4Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (activity instanceof AppLovinFullscreenActivity) {
                this.a.b(null);
                r1.this.b.e().b(this);
            }
        }
    }

    public interface f {
        void a(r1 r1Var);

        void a(String str, Throwable th);
    }

    public class g implements AppLovinAdClickListener, View.OnClickListener {
        private g() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a() {
            r1.this.q = SystemClock.elapsedRealtime();
        }

        public /* synthetic */ g(r1 r1Var, a aVar) {
            this();
        }

        public void adClicked(AppLovinAd appLovinAd) {
            com.applovin.impl.sdk.o oVar = r1.this.c;
            if (com.applovin.impl.sdk.o.a()) {
                r1.this.c.a("AppLovinFullscreenActivity", "Clicking through graphic");
            }
            l2.a(r1.this.E, appLovinAd);
            r1.this.z++;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            r1 r1Var = r1.this;
            if (view != r1Var.k || !((Boolean) r1Var.b.a(l4.V1)).booleanValue()) {
                com.applovin.impl.sdk.o oVar = r1.this.c;
                if (com.applovin.impl.sdk.o.a()) {
                    r1.this.c.b("AppLovinFullscreenActivity", "Unhandled click on widget: " + view);
                    return;
                }
                return;
            }
            r1.e(r1.this);
            if (r1.this.a.a1()) {
                r1.this.e("javascript:al_onCloseButtonTapped(" + r1.this.w + "," + r1.this.y + "," + r1.this.z + ");");
            }
            List listP = r1.this.a.P();
            com.applovin.impl.sdk.o oVar2 = r1.this.c;
            if (com.applovin.impl.sdk.o.a()) {
                r1.this.c.a("AppLovinFullscreenActivity", "Handling close button tap " + r1.this.w + " with multi close delay: " + listP);
            }
            if (listP == null || listP.size() <= r1.this.w) {
                r1.this.a("native_close_button");
                return;
            }
            r1.this.x.add(Long.valueOf(SystemClock.elapsedRealtime() - r1.this.q));
            List listN = r1.this.a.N();
            if (listN != null && listN.size() > r1.this.w) {
                r1 r1Var2 = r1.this;
                r1Var2.k.a((com.applovin.impl.adview.e.a) listN.get(r1Var2.w));
            }
            com.applovin.impl.sdk.o oVar3 = r1.this.c;
            if (com.applovin.impl.sdk.o.a()) {
                r1.this.c.a("AppLovinFullscreenActivity", "Scheduling next close button with delay: " + listP.get(r1.this.w));
            }
            r1.this.k.setVisibility(8);
            r1 r1Var3 = r1.this;
            r1Var3.a(r1Var3.k, ((Integer) listP.get(r1Var3.w)).intValue(), new bd(this));
        }
    }

    public static /* synthetic */ int e(r1 r1Var) {
        int i = r1Var.w;
        r1Var.w = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() {
        if (this.a.b0() <= this.e && !com.applovin.impl.d.a(this.d)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.d("AppLovinFullscreenActivity", "Ad reshow timed out. Will attempt to bring existing ad activity to front.");
            }
            this.p = false;
            long jC = this.a.c();
            if (jC > 0) {
                a(jC).a(g4.h, new uc(this));
            } else {
                f("app_relaunch_reshow_timed_out");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        if (this.a.N0().getAndSet(true)) {
            return;
        }
        this.b.q0().a(new a6(this.a, this.b), r5.b.e);
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.applovin");
        p0.startActivity(p1);
    }

    public abstract void B();

    public abstract void a(ViewGroup viewGroup);

    public abstract void b(long j);

    public void g() {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.d("AppLovinFullscreenActivity", "Handling render process crash");
        }
        this.t = true;
    }

    public boolean h() {
        return this.s;
    }

    public boolean i() {
        return AppLovinAdType.INCENTIVIZED == this.a.getType();
    }

    public boolean j() {
        return this.d instanceof AppLovinFullscreenActivity;
    }

    public void m() {
        if (!this.p && this.o.compareAndSet(false, true)) {
            l2.b(this.F, this.a);
            this.b.I().b(this.a);
            HashMap map = new HashMap();
            com.applovin.impl.sdk.ad.b bVar = this.a;
            if (bVar != null) {
                CollectionUtils.putStringIfValid("source", bVar.F(), map);
                CollectionUtils.putStringIfValid("details", a2.b(this.a), map);
            }
            this.b.g().a(y1.t, this.a, map);
        }
    }

    public abstract void n();

    public abstract void w();

    public abstract void x();

    private void C() {
        if (this.h != null) {
            this.b.q().a(this.h);
        }
        if (this.g != null) {
            this.b.e().a(this.g);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        a("backup_close_button");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (!A()) {
            f("app_relaunch");
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.c.d("AppLovinFullscreenActivity", "App relaunch detected with launcher activity. Will attempt to re-show the ad");
        }
        this.p = true;
        long jF = this.a.f();
        if (jF < 0) {
            return;
        }
        a(new rc(this), jF);
    }

    private void f(String str) {
        if (this.o.get()) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new wc(this, str));
    }

    public long c() {
        com.applovin.impl.sdk.ad.b bVar = this.a;
        if (bVar == null) {
            return -1L;
        }
        return bVar.g();
    }

    public void d(boolean z) {
        this.p = z;
    }

    public void o() {
        t6 t6Var = this.I;
        if (t6Var != null) {
            t6Var.d();
        }
    }

    public void p() {
        t6 t6Var = this.I;
        if (t6Var != null) {
            t6Var.e();
        }
    }

    public void q() {
        com.applovin.impl.adview.b bVarF;
        if (this.i == null || !this.a.F0() || (bVarF = this.i.getController().f()) == null) {
            return;
        }
        this.L.a(bVarF, new sc(this));
    }

    public void s() {
        AppLovinAdView appLovinAdView = this.i;
        if (appLovinAdView != null) {
            ViewParent parent = appLovinAdView.getParent();
            this.i.destroy();
            this.i = null;
            if ((parent instanceof ViewGroup) && j()) {
                ((ViewGroup) parent).removeAllViews();
            }
        }
        n();
        m();
        this.E = null;
        this.F = null;
        this.G = null;
        this.d = null;
        AppLovinBroadcastManager.unregisterReceiver(this);
    }

    public boolean z() {
        return this.p;
    }

    public r1(com.applovin.impl.sdk.ad.b bVar, Activity activity, Map map, com.applovin.impl.sdk.k kVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        Handler handler = new Handler(Looper.getMainLooper());
        this.f = handler;
        this.m = SystemClock.elapsedRealtime();
        this.n = new AtomicBoolean();
        this.o = new AtomicBoolean();
        this.q = -1L;
        this.w = 0;
        this.x = new ArrayList();
        this.y = 0;
        this.z = 0;
        this.A = com.applovin.impl.sdk.i.h;
        this.M = false;
        this.a = bVar;
        this.b = kVar;
        this.c = kVar.O();
        this.d = activity;
        this.e = bVar.b0();
        this.E = appLovinAdClickListener;
        this.F = appLovinAdDisplayListener;
        this.G = appLovinAdVideoPlaybackListener;
        c2 c2Var = new c2(activity, kVar);
        this.H = c2Var;
        c2Var.a(this);
        this.L = new d0(kVar);
        g gVar = new g(this, null);
        if (((Boolean) kVar.a(l4.r2)).booleanValue()) {
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.render_process_gone"));
        }
        if (((Boolean) kVar.a(l4.x2)).booleanValue()) {
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.al_onPoststitialShow_evaluation_error"));
        }
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_shown"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_hidden"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_failure"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_intent_launch_success"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_intent_launch_failure"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.external_redirect_success"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.external_redirect_failure"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.preload_success"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.preload_failure"));
        p1 p1Var = new p1(kVar.y0(), AppLovinAdSize.INTERSTITIAL, activity);
        this.i = p1Var;
        p1Var.setAdClickListener(gVar);
        this.i.setAdDisplayListener(new a());
        bVar.h().putString("ad_view_address", r7.a(this.i));
        this.i.getController().a(this);
        x1 x1Var = new x1(map, kVar);
        if (x1Var.c()) {
            this.j = new com.applovin.impl.adview.k(x1Var, activity);
        }
        kVar.k().trackImpression(bVar);
        List listP = bVar.P();
        if (bVar.s() < 0 && listP == null) {
            this.k = null;
        } else {
            com.applovin.impl.adview.g gVar2 = new com.applovin.impl.adview.g(bVar.q(), activity);
            this.k = gVar2;
            gVar2.setVisibility(8);
            gVar2.setOnClickListener(gVar);
        }
        com.applovin.impl.adview.g gVar3 = new com.applovin.impl.adview.g(com.applovin.impl.adview.e.a.c, activity);
        this.l = gVar3;
        gVar3.setOnClickListener(new tc(this));
        if (bVar.e1()) {
            this.h = new b();
        } else {
            this.h = null;
        }
        this.g = new c(kVar);
        if (bVar.d1()) {
            this.D = kVar.q().b();
            this.C = new d(handler, kVar);
            activity.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI.buildUpon().appendPath("volume_music_speaker").build(), false, this.C);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A() {
        if (c() >= 0) {
            return true;
        }
        return false;
    }

    public static void a(com.applovin.impl.sdk.ad.b bVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, Map map, com.applovin.impl.sdk.k kVar, Activity activity, f fVar) {
        r1 u1Var;
        if (bVar instanceof b7) {
            try {
                u1Var = new u1(bVar, activity, map, kVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
            } catch (Throwable th) {
                fVar.a("Failed to create FullscreenVastVideoAdPresenter with sdk: " + kVar + " and throwable: " + th.getMessage(), th);
                return;
            }
        } else if (bVar.hasVideoUrl()) {
            try {
                u1Var = new v1(bVar, activity, map, kVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
            } catch (Throwable th2) {
                fVar.a("Failed to create FullscreenVideoAdPresenter with sdk: " + kVar + " and throwable: " + th2.getMessage(), th2);
                return;
            }
        } else {
            try {
                u1Var = new s1(bVar, activity, map, kVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
            } catch (Throwable th3) {
                fVar.a("Failed to create FullscreenGraphicAdPresenter with sdk: " + kVar + " and throwable: " + th3.getMessage(), th3);
                return;
            }
        }
        u1Var.C();
        fVar.a(u1Var);
    }

    public void b(boolean z) {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.d("AppLovinFullscreenActivity", "onWindowFocusChanged(boolean) - " + z);
        }
        d("javascript:al_onWindowFocusChanged( " + z + " );");
        t6 t6Var = this.J;
        if (t6Var != null) {
            if (z) {
                t6Var.e();
            } else {
                t6Var.d();
            }
        }
    }

    public void d(String str) {
        if (this.a.J0()) {
            a(str, 0L);
        }
    }

    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (action == null) {
        }
        switch (action) {
            case "com.applovin.al_onPoststitialShow_evaluation_error":
                f();
                break;
            case "com.applovin.custom_intent_launch_failure":
            case "com.applovin.custom_intent_launch_success":
                a(action, map);
                break;
            case "com.applovin.external_redirect_success":
            case "com.applovin.external_redirect_failure":
                c(action, map);
                break;
            case "com.applovin.custom_tabs_failure":
            case "com.applovin.custom_tabs_hidden":
            case "com.applovin.custom_tabs_shown":
                b(action, map);
                break;
            case "com.applovin.render_process_gone":
                if (!this.t) {
                    g();
                    break;
                }
                break;
            case "com.applovin.preload_success":
            case "com.applovin.preload_failure":
                d(action, map);
                break;
        }
    }

    public void r() {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.d("AppLovinFullscreenActivity", "onBackPressed()");
        }
        if (this.M) {
            a("back_button");
        }
        if (this.a.a1()) {
            e("javascript:onBackPressed();");
        }
    }

    public void t() {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.d("AppLovinFullscreenActivity", "onPause()");
        }
        d("javascript:al_onAppPaused();");
        if (this.H.b()) {
            this.H.a();
        }
        o();
    }

    public void u() {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.d("AppLovinFullscreenActivity", "onResume()");
        }
        d("javascript:al_onAppResumed();");
        p();
        if (this.H.b()) {
            this.H.a();
        }
    }

    public void v() {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.d("AppLovinFullscreenActivity", "onStop()");
        }
    }

    public void y() {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.d("AppLovinFullscreenActivity", "Setting ad fully watched");
        }
        this.K = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(String str) {
        com.applovin.impl.sdk.o.h("AppLovinFullscreenActivity", "Dismissing on-screen ad due to " + str);
        try {
            a(str);
        } catch (Throwable th) {
            com.applovin.impl.sdk.o.c("AppLovinFullscreenActivity", "Failed to dismiss ad.", th);
            try {
                m();
            } catch (Throwable unused) {
            }
        }
    }

    public void f() {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.d("AppLovinFullscreenActivity", "Handling al_onPoststitialShow evaluation error");
        }
    }

    public int d() {
        int iU = this.a.u();
        return (iU <= 0 && ((Boolean) this.b.a(l4.o2)).booleanValue()) ? this.u + 1 : iU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str) {
        com.applovin.impl.adview.b bVarF;
        AppLovinAdView appLovinAdView = this.i;
        if (appLovinAdView == null || (bVarF = appLovinAdView.getController().f()) == null) {
            return;
        }
        bVarF.a(str);
    }

    private void d(String str, Map map) {
        e(b8.d(str, map));
    }

    public void c(boolean z) {
        a(z, ((Long) this.b.a(l4.p2)).longValue());
        if (!this.a.E0()) {
            l2.a(this.F, this.a);
        }
        this.b.I().a(this.a);
        if (!this.a.E0() && (this.a.hasVideoUrl() || i())) {
            l2.a(this.G, this.a);
        }
        new a4(this.d).a(this.a);
        this.a.setHasShown(true);
    }

    public void e(String str) {
        a(str, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(com.applovin.impl.adview.g gVar, Runnable runnable) {
        r7.a(gVar, 400L, new ad(gVar, runnable));
    }

    private void b(String str, Map map) {
        e(b8.b(str, map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, Void r2, Void r3) {
        if (z) {
            return;
        }
        f("app_relaunch_bring_to_front_failed");
    }

    private g4 a(long j) {
        g4 g4Var = new g4("bringAdActivityToFront");
        e eVar = new e(g4Var);
        this.b.e().a(eVar);
        Intent intent = new Intent(this.d, (Class<?>) AppLovinFullscreenActivity.class);
        intent.setFlags(131072);
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.d, intent);
        a(new vc(this, eVar, g4Var), j);
        return g4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(com.applovin.impl.adview.g gVar, Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread(new qc(gVar, runnable));
    }

    public void c(long j) {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a("AppLovinFullscreenActivity", "Scheduling report reward in " + TimeUnit.MILLISECONDS.toSeconds(j) + " seconds...");
        }
        this.I = t6.a(j, this.b, new zc(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.applovin.impl.b bVar, g4 g4Var) {
        this.b.e().b(bVar);
        if (g4Var.c()) {
            return;
        }
        g4Var.a(null);
    }

    private void c(String str, Map map) {
        e(b8.c(str, map));
    }

    public boolean a(boolean z) {
        List listA = a7.a(z, this.a, this.b, this.d);
        if (listA.isEmpty()) {
            return false;
        }
        if (((Boolean) this.b.a(l4.s5)).booleanValue()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.b("AppLovinFullscreenActivity", "Dismissing ad due to missing resources: " + listA);
            }
            if (((Boolean) this.b.a(l4.v5)).booleanValue()) {
                AppLovinAdDisplayListener appLovinAdDisplayListener = this.F;
                if (appLovinAdDisplayListener instanceof f2) {
                    l2.a(appLovinAdDisplayListener, "Missing ad resources");
                }
            } else {
                h2.a(this.a, this.F, "Missing ad resources", null, null);
            }
            a("missing_ad_resources");
            String str = "Missing ad resources: " + listA;
            HashMap mapHashMap = CollectionUtils.hashMap("error_message", str);
            CollectionUtils.putStringIfValid("details", "Failing ad display", mapHashMap);
            this.b.E().a(y1.r0, "missingCachedAdResources", mapHashMap);
            HashMap mapHashMap2 = CollectionUtils.hashMap("source", "missingCachedAdResources");
            CollectionUtils.putStringIfValid("error_message", str, mapHashMap2);
            this.b.g().a(y1.s, this.a, mapHashMap2);
            return ((Boolean) this.b.a(l4.u5)).booleanValue();
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.c.b("AppLovinFullscreenActivity", "Streaming ad due to missing ad resources: " + listA);
        }
        this.a.S0();
        HashMap map = new HashMap();
        CollectionUtils.putStringIfValid("error_message", "Missing ad resources: " + listA, map);
        CollectionUtils.putStringIfValid("details", "Streaming ad", map);
        this.b.E().a(y1.r0, "missingCachedAdResources", map);
        return false;
    }

    public void a(String str) {
        this.s = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.m;
        if (com.applovin.impl.sdk.o.a()) {
            this.c.d("AppLovinFullscreenActivity", "Dismissing ad after " + TimeUnit.MILLISECONDS.toSeconds(jElapsedRealtime) + " seconds from source: " + str);
        }
        com.applovin.impl.sdk.ad.b bVar = this.a;
        if (bVar != null) {
            bVar.getAdEventTracker().f();
        }
        this.f.removeCallbacksAndMessages(null);
        com.applovin.impl.sdk.ad.b bVar2 = this.a;
        a("javascript:al_onPoststitialDismiss();", bVar2 != null ? bVar2.G() : 0L);
        if (((Boolean) this.b.a(l4.l6)).booleanValue()) {
            com.applovin.impl.sdk.ad.b bVar3 = this.a;
            if (bVar3 != null) {
                bVar3.a(str);
            }
            n();
        }
        m();
        this.L.b();
        if (this.h != null) {
            this.b.q().b(this.h);
        }
        if (this.g != null) {
            this.b.e().b(this.g);
        }
        if (this.C != null) {
            this.d.getContentResolver().unregisterContentObserver(this.C);
            this.C = null;
        }
        if (j()) {
            this.d.finish();
            return;
        }
        this.b.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.b.O().a("AppLovinFullscreenActivity", "Fullscreen ad shown in container view dismissed, destroying the presenter.");
        }
        s();
    }

    public void a(Configuration configuration) {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.d("AppLovinFullscreenActivity", "onConfigurationChanged(Configuration) -  " + configuration);
        }
    }

    public void a(int i, KeyEvent keyEvent) {
        if (this.c == null || !com.applovin.impl.sdk.o.a()) {
            return;
        }
        this.c.d("AppLovinFullscreenActivity", "onKeyDown(int, KeyEvent) -  " + i + ", " + keyEvent);
    }

    public void a(String str, long j) {
        if (j < 0 || !StringUtils.isValidString(str)) {
            return;
        }
        a(new xc(this, str), j);
    }

    public void a(com.applovin.impl.adview.g gVar, long j, Runnable runnable) {
        if (j >= ((Long) this.b.a(l4.U1)).longValue()) {
            return;
        }
        this.J = t6.a(TimeUnit.SECONDS.toMillis(j), this.b, new yc(gVar, runnable));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.applovin.impl.adview.g gVar, Runnable runnable) {
        gVar.bringToFront();
        runnable.run();
    }

    public void a(int i, boolean z, boolean z2, long j) {
        if (!this.p && this.n.compareAndSet(false, true)) {
            if (this.a.hasVideoUrl() || i()) {
                l2.a(this.G, this.a, i, z2);
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.m;
            this.b.k().trackVideoEnd(this.a, TimeUnit.MILLISECONDS.toSeconds(jElapsedRealtime), i, z);
            long jElapsedRealtime2 = this.q != -1 ? SystemClock.elapsedRealtime() - this.q : -1L;
            this.b.k().trackFullScreenAdClosed(this.a, jElapsedRealtime2, this.x, j, this.B, this.A);
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a("AppLovinFullscreenActivity", "Video ad ended at percent: " + i + "%, elapsedTime: " + jElapsedRealtime + "ms, skipTimeMillis: " + j + "ms, closeTimeMillis: " + jElapsedRealtime2 + "ms");
            }
        }
    }

    public void a(com.applovin.impl.adview.a aVar) {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a("AppLovinFullscreenActivity", "Fully watched from ad web view...");
        }
        this.K = true;
    }

    public void a(boolean z, long j) {
        if (this.a.T0()) {
            a(z ? "javascript:al_mute();" : "javascript:al_unmute();", j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        if (((Boolean) this.b.a(l4.M0)).booleanValue()) {
            this.b.H().c(this.a, com.applovin.impl.sdk.k.o());
        }
        Map mapA = a2.a(this.a);
        mapA.putAll(a2.a(this.a));
        this.b.E().d(y1.q0, mapA);
        if (((Boolean) this.b.a(l4.P5)).booleanValue()) {
            y();
        }
        if (((Boolean) this.b.a(l4.L5)).booleanValue()) {
            a("black_view_auto_dismiss");
            return;
        }
        this.M = ((Boolean) this.b.a(l4.M5)).booleanValue();
        if (((Boolean) this.b.a(l4.N5)).booleanValue()) {
            B();
        }
    }

    private void a(String str, Map map) {
        e(b8.a(str, map));
    }

    public void a(Runnable runnable, long j) {
        AppLovinSdkUtils.runOnUiThreadDelayed(runnable, j, this.f);
    }
}
