package com.applovin.adview;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.window.OnBackInvokedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.a2;
import com.applovin.impl.a7;
import com.applovin.impl.adview.activity.FullscreenAdService;
import com.applovin.impl.c0;
import com.applovin.impl.d;
import com.applovin.impl.e;
import com.applovin.impl.g;
import com.applovin.impl.h2;
import com.applovin.impl.i1;
import com.applovin.impl.k0;
import com.applovin.impl.l4;
import com.applovin.impl.n4;
import com.applovin.impl.r1;
import com.applovin.impl.r7;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.y1;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class AppLovinFullscreenActivity extends Activity implements i1 {
    private static final Set i = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Object f42j = new Object();

    @SuppressLint({"StaticFieldLeak"})
    public static h2 parentInterstitialWrapper;
    private k a;
    private r1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f43c = new AtomicBoolean(true);
    private com.applovin.impl.adview.activity.a d;
    private b e;
    private boolean f;
    private c0 g;
    private long h;

    public class a implements r1.f {
        public void a(r1 r1Var) {
            AppLovinFullscreenActivity.this.b = r1Var;
            r1Var.x();
        }

        public a() {
        }

        public void a(String str, Throwable th) {
            com.applovin.impl.sdk.ad.b bVarF = AppLovinFullscreenActivity.parentInterstitialWrapper.f();
            h2.a(bVarF, AppLovinFullscreenActivity.parentInterstitialWrapper.c(), str, th, AppLovinFullscreenActivity.this);
            HashMap mapHashMap = CollectionUtils.hashMap("source", "createAppLovinFullscreenActivity");
            CollectionUtils.putStringIfValid("error_message", str, mapHashMap);
            CollectionUtils.putStringIfValid("top_main_method", th.toString(), mapHashMap);
            AppLovinFullscreenActivity.this.a.g().a(y1.s, bVarF, mapHashMap);
        }
    }

    public static class b implements OnBackInvokedCallback {
        private final Runnable a;

        @Override // android.window.OnBackInvokedCallback
        public void onBackInvoked() {
            this.a.run();
        }

        public b(Runnable runnable) {
            this.a = runnable;
        }
    }

    private void b() {
        k kVar = this.a;
        if (kVar == null || !((Boolean) kVar.a(l4.Y1)).booleanValue()) {
            return;
        }
        Long l = (Long) this.a.a(l4.Z1);
        this.g = c0.a(l.longValue(), true, this.a, new com.applovin.adview.a(this, l));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        r1 r1Var = this.b;
        if (r1Var != null) {
            r1Var.r();
        }
        if (a7.e(getApplicationContext())) {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.applovin", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null && parentInterstitialWrapper == null) {
            o.j("AppLovinFullscreenActivity", "Dismissing ad. Activity was destroyed while in background.");
            dismiss("activity_destroyed_while_in_background");
            return;
        }
        try {
            requestWindowFeature(1);
        } catch (Throwable th) {
            o.c("AppLovinFullscreenActivity", "Failed to request window feature", th);
        }
        getWindow().setFlags(1024, 1024);
        getWindow().addFlags(16777216);
        getWindow().addFlags(128);
        View viewFindViewById = findViewById(R.id.content);
        viewFindViewById.setBackgroundColor(-16777216);
        if (TextUtils.isEmpty(getIntent().getStringExtra("com.applovin.interstitial.sdk_key"))) {
            h2 h2Var = parentInterstitialWrapper;
            if (h2Var != null && h2Var.f() != null) {
                h2.a(parentInterstitialWrapper.f(), parentInterstitialWrapper.c(), "Empty SDK key", null, this);
            }
            finish();
            return;
        }
        k kVarA = AppLovinSdk.getInstance(this).a();
        this.a = kVarA;
        this.f = ((Boolean) kVarA.a(l4.q2)).booleanValue();
        viewFindViewById.setFitsSystemWindows(true);
        if (k0.b()) {
            r7.a(viewFindViewById, this.a);
        }
        h2 h2Var2 = parentInterstitialWrapper;
        if (h2Var2 != null && h2Var2.f() != null) {
            com.applovin.impl.sdk.ad.b bVarF = parentInterstitialWrapper.f();
            if (bVarF.C0()) {
                g.a(bVarF, this, this.a);
            }
        }
        d.a(this.f, this);
        if (k0.j() && ((Boolean) this.a.a(l4.E5)).booleanValue()) {
            this.e = new b(new c(this));
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.e);
        }
        a();
        b();
        Integer num = (Integer) this.a.a(l4.d6);
        if (num.intValue() > 0) {
            synchronized (f42j) {
                Set set = i;
                set.add(this);
                a7.a("AppLovinFullscreenActivity", set.size(), num.intValue(), this.a.E());
            }
        }
        h2 h2Var3 = parentInterstitialWrapper;
        if (h2Var3 != null) {
            r1.a(h2Var3.f(), parentInterstitialWrapper.b(), parentInterstitialWrapper.c(), parentInterstitialWrapper.d(), parentInterstitialWrapper.h(), this.a, this, new a());
            return;
        }
        Intent intent = new Intent(this, (Class<?>) FullscreenAdService.class);
        com.applovin.impl.adview.activity.a aVar = new com.applovin.impl.adview.activity.a(this, this.a);
        this.d = aVar;
        bindService(intent, aVar, 1);
        if (k0.h()) {
            String str = (String) this.a.n0().getExtraParameters().get("disable_set_data_dir_suffix");
            if (StringUtils.isValidString(str) && Boolean.parseBoolean(str)) {
                return;
            }
            try {
                androidx.webkit.internal.k.a(String.valueOf(Process.myPid()));
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        k kVar = this.a;
        if (kVar != null && ((Boolean) kVar.a(l4.X1)).booleanValue()) {
            this.a.p0().b(n4.J);
            this.a.p0().b(n4.L);
            this.a.p0().b(n4.M);
        }
        if (this.g != null) {
            this.a.p0().b(n4.K);
            this.g.a();
            this.g = null;
        }
        com.applovin.impl.adview.activity.a aVar = this.d;
        if (aVar != null) {
            try {
                unbindService(aVar);
            } catch (Throwable unused) {
            }
        }
        r1 r1Var = this.b;
        if (r1Var != null) {
            if (r1Var.h()) {
                this.b.s();
            } else {
                long jC = this.b.c();
                if (jC >= 0) {
                    if (jC == 0) {
                        this.b.d(true);
                    }
                    AppLovinSdkUtils.runOnUiThreadDelayed(new com.applovin.adview.b(this, parentInterstitialWrapper), jC);
                } else {
                    a(this.b, false, false);
                }
            }
        }
        parentInterstitialWrapper = null;
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        r1 r1Var = this.b;
        if (r1Var != null) {
            r1Var.a(i2, keyEvent);
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (this.b != null) {
            if (!this.f43c.getAndSet(false)) {
                this.b.b(z);
            }
            if (z) {
                d.a(this.f, this);
            }
        }
        super.onWindowFocusChanged(z);
    }

    public void setPresenter(@Nullable r1 r1Var) {
        this.b = r1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(h2 h2Var) {
        boolean z = this.b.z();
        boolean z2 = false;
        if (z) {
            boolean zI = h2Var.i();
            if (!zI) {
                this.b.d(false);
            }
            z2 = zI;
        }
        a(this.b, z, z2);
    }

    public void dismiss(String str) {
        if (k0.j() && this.e != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.e);
            this.e = null;
        }
        r1 r1Var = this.b;
        if (r1Var != null) {
            r1Var.a(str);
        } else {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        r1 r1Var = this.b;
        if (r1Var != null) {
            r1Var.a(configuration);
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        r1 r1Var = this.b;
        if (r1Var != null) {
            r1Var.t();
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        r1 r1Var;
        try {
            super.onResume();
            if (!this.f43c.get() && (r1Var = this.b) != null) {
                r1Var.u();
            }
        } catch (IllegalArgumentException e) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("AppLovinFullscreenActivity", "Error was encountered in onResume().", e);
            }
            this.a.E().a("AppLovinFullscreenActivity", "onResume", e);
            dismiss("activity_on_resume_error");
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        r1 r1Var = this.b;
        if (r1Var != null) {
            r1Var.v();
        }
    }

    private void a(r1 r1Var, boolean z, boolean z2) {
        r1Var.a("activity_destroyed_by_app_relaunch");
        if (this.a != null) {
            HashMap mapHashMap = CollectionUtils.hashMap("source", "onDestroyAppLovinFullScreenActivity");
            h2 h2Var = parentInterstitialWrapper;
            com.applovin.impl.sdk.ad.b bVarF = h2Var != null ? h2Var.f() : null;
            mapHashMap.putAll(a2.a(bVarF));
            JSONObject jSONObject = new JSONObject();
            JsonUtils.putBoolean(jSONObject, "reshow_attempted", z);
            JsonUtils.putBoolean(jSONObject, "reshow_success", z2);
            if (bVarF != null) {
                JsonUtils.putInt(jSONObject, "reshow_count", bVarF.b0());
            }
            mapHashMap.put("details", jSONObject.toString());
            this.a.E().d(y1.j0, mapHashMap);
        }
        r1Var.s();
    }

    private void a() {
        h2 h2Var;
        k kVar = this.a;
        if (kVar == null || !((Boolean) kVar.a(l4.X1)).booleanValue() || (h2Var = parentInterstitialWrapper) == null || h2Var.f() == null) {
            return;
        }
        com.applovin.impl.sdk.ad.b bVarF = parentInterstitialWrapper.f();
        List listJ = bVarF.j();
        if (CollectionUtils.isEmpty(listJ)) {
            return;
        }
        e eVar = (e) listJ.get(0);
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putStringIfValid(jSONObject, "app_killed_postback_url", eVar.c());
        JsonUtils.putStringIfValid(jSONObject, "app_killed_postback_backup_url", eVar.a());
        this.a.p0().b(n4.L, jSONObject.toString());
        this.a.p0().b(n4.J, Long.valueOf(System.currentTimeMillis()));
        this.a.p0().b(n4.M, CollectionUtils.toJsonString(a2.a(bVarF), "{}"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) {
        this.h += l.longValue();
        this.a.p0().b(n4.K, Long.valueOf(this.h));
    }
}
