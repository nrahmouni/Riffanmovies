package com.inmobi.ads.rendering;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.google.android.gms.ads.internal.overlay.a;
import com.green.hand.library.R$styleable;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.media.E3;
import com.inmobi.media.I6;
import com.inmobi.media.K9;
import com.inmobi.media.Kb;
import com.inmobi.media.N3;
import com.inmobi.media.P;
import com.inmobi.media.P4;
import com.inmobi.media.Pd;
import com.inmobi.media.Q3;
import com.inmobi.media.R4;
import com.inmobi.media.S4;
import com.inmobi.media.T4;
import com.inmobi.media.U3;
import com.inmobi.media.Y3;
import com.inmobi.media.Ya;
import com.inmobi.media.ab;
import com.inmobi.media.c5;
import com.inmobi.media.f5;
import com.inmobi.media.g5;
import com.inmobi.media.t3;
import com.inmobi.media.t6;
import com.inmobi.media.w;
import com.inmobi.media.w5;
import com.inmobi.media.x;
import com.inmobi.media.y2;
import com.inmobi.media.y3;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import ih.s;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import wh.p;
import y6.b;
import y6.c;
import y6.d;
import y6.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@SuppressLint({"ClickableViewAccessibility"})
public final class InMobiAdActivity extends Activity {
    public static final SparseArray k = new SparseArray();
    public static Ya l;
    public static ab m;
    public R4 a;
    public P4 b;
    public Ya c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public f5 h;
    public Pd i;
    public OnBackInvokedCallback j;

    public static final void a(InMobiAdActivity inMobiAdActivity) {
        p.g(inMobiAdActivity, "this$0");
        inMobiAdActivity.a();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch("com.inmobi", me);
        return super.dispatchTouchEvent(me);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0191 */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        t6 t6Var;
        AdConfig adConfig;
        s sVar;
        ab abVar;
        Exception e;
        String str;
        String str2;
        t6 t6Var2;
        Object obj;
        super.onCreate(bundle);
        f5 f5Var = this.h;
        if (f5Var != null) {
            p.f("InMobiAdActivity", "TAG");
            ((g5) f5Var).a("InMobiAdActivity", "onCreate called");
        }
        if (!Kb.q()) {
            finish();
            f5 f5Var2 = this.h;
            if (f5Var2 != null) {
                p.f("InMobiAdActivity", "TAG");
                ((g5) f5Var2).b("InMobiAdActivity", "session not found. close");
            }
            I6.a((byte) 2, "InMobi", "Session not found, AdActivity will be closed");
            return;
        }
        this.f = false;
        if (Build.VERSION.SDK_INT >= 29) {
            N3.b(this);
        }
        this.d = getIntent().getIntExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", R$styleable.AppCompatTheme_textAppearanceLargePopupMenu);
        this.a = new R4(this);
        String stringExtra = getIntent().getStringExtra("loggerCacheKey");
        if (stringExtra != null) {
            HashMap map = S4.a;
            p.g(stringExtra, "key");
            try {
                WeakReference weakReference = (WeakReference) S4.a.get(stringExtra);
                obj = weakReference != null ? weakReference.get() : null;
                if (obj == null) {
                    obj = null;
                }
            } catch (ClassCastException unused) {
            }
            this.h = (f5) obj;
        }
        int i = this.d;
        if (i != 100) {
            if (i != 102) {
                return;
            }
            P4 p4 = new P4(this);
            f5 f5Var3 = this.h;
            if (f5Var3 != null) {
                p.g(f5Var3, "logger");
                p4.h = f5Var3;
            }
            R4 r4 = this.a;
            if (r4 == null) {
                p.y("orientationHandler");
                r4 = null;
            }
            r4.getClass();
            p.g(p4, "orientationListener");
            r4.b.add(p4);
            r4.a();
            this.b = p4;
            Intent intent = getIntent();
            p.f(intent, "getIntent(...)");
            p4.a(intent, k);
            return;
        }
        String stringExtra2 = getIntent().getStringExtra("com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL");
        long longExtra = getIntent().getLongExtra("placementId", Long.MIN_VALUE);
        long longExtra2 = getIntent().getLongExtra("viewTouchTimestamp", -1L);
        boolean booleanExtra = getIntent().getBooleanExtra("allowAutoRedirection", false);
        String stringExtra3 = getIntent().getStringExtra("impressionId");
        String stringExtra4 = getIntent().getStringExtra("creativeId");
        boolean booleanExtra2 = getIntent().getBooleanExtra("supportLockScreen", false);
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                t6Var2 = (t6) getIntent().getParcelableExtra("lpTelemetryControlInfo", t6.class);
                t6Var = t6Var2;
            } else {
                Parcelable parcelableExtra = getIntent().getParcelableExtra("lpTelemetryControlInfo");
                if (parcelableExtra instanceof t6) {
                    t6Var2 = (t6) parcelableExtra;
                    t6Var = t6Var2;
                } else {
                    t6Var = null;
                }
            }
        } catch (Exception unused2) {
        }
        if (booleanExtra2) {
            p.f("InMobiAdActivity", "TAG");
            getWindow().requestFeature(1);
            if (E3.a.w()) {
                a.a(this, true);
            } else {
                getWindow().addFlags(524288);
            }
        }
        ab listener = Ya.O0;
        Ya ya = l;
        if (ya != null) {
            listener = ya.getListener();
            adConfig = ya.getAdConfig();
            sVar = s.a;
        } else {
            adConfig = null;
            sVar = null;
        }
        if (sVar == null) {
            HashMap map2 = y3.a;
            Config configA = y3.a(Kb.b(), "ads");
            p.e(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
            adConfig = (AdConfig) configA;
            abVar = m;
            if (abVar != null) {
                p.d(abVar);
            } else {
                abVar = listener;
            }
        } else {
            abVar = listener;
        }
        AdConfig adConfig2 = adConfig;
        try {
            ab abVar2 = abVar;
            abVar = null;
            str = "TAG";
            str2 = "InMobiAdActivity";
            t6 t6Var3 = t6Var;
            try {
                Ya ya2 = new Ya(this, (byte) 1, null, stringExtra3, true, null, longExtra2 + 4, null, this.h, 164);
                this.c = ya2;
                ya2.setPlacementId(longExtra);
                Ya ya3 = this.c;
                if (ya3 != null) {
                    ya3.setCreativeId(stringExtra4);
                }
                Ya ya4 = this.c;
                if (ya4 != null) {
                    ya4.setAllowAutoRedirection(booleanExtra);
                }
                Ya ya5 = this.c;
                try {
                    if (ya5 != null) {
                        if (adConfig2 == null) {
                            p.y("adConfig");
                            adConfig2 = null;
                        }
                        abVar = abVar2;
                        ya5.a(abVar, adConfig2);
                    } else {
                        abVar = abVar2;
                    }
                    Ya ya6 = this.c;
                    if (ya6 != null) {
                        ya6.setLandingPageTelemetryControlInfoOnWebViewClient(t6Var3);
                    }
                    RelativeLayout relativeLayout = new RelativeLayout(this);
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                    layoutParams.addRule(10);
                    layoutParams.addRule(2, 65533);
                    relativeLayout.setBackgroundColor(-1);
                    relativeLayout.addView(this.c, layoutParams);
                    a(relativeLayout);
                    setContentView(relativeLayout);
                    Ya ya7 = this.c;
                    if (ya7 != null) {
                        p.d(stringExtra2);
                        ya7.loadUrl(stringExtra2);
                    }
                    Ya ya8 = this.c;
                    if (ya8 != null) {
                        ya8.setFullScreenActivityContext(this);
                    }
                    R4 r5 = this.a;
                    if (r5 == null) {
                        p.y("orientationHandler");
                        r5 = null;
                    }
                    Ya ya9 = this.c;
                    p.d(ya9);
                    r5.getClass();
                    p.g(ya9, "orientationListener");
                    r5.b.add(ya9);
                    r5.a();
                } catch (Exception e2) {
                    e = e2;
                    f5 f5Var4 = this.h;
                    if (f5Var4 != null) {
                        String str3 = str2;
                        p.f(str3, str);
                        ((g5) f5Var4).a(str3, "Exception while initializing In-App browser", e);
                    }
                    w5 w5Var = w5.a;
                    w5.d.a(c5.a(e, "event"));
                    abVar.c();
                    finish();
                }
            } catch (Exception e3) {
                e = e3;
                abVar = abVar2;
            }
        } catch (Exception e4) {
            e = e4;
            str = "TAG";
            str2 = "InMobiAdActivity";
        }
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        P4 p4;
        R4 r4;
        f5 f5Var = this.h;
        if (f5Var != null) {
            p.f("InMobiAdActivity", "TAG");
            ((g5) f5Var).c("InMobiAdActivity", "multiWindow mode - " + z);
        }
        super.onMultiWindowModeChanged(z);
        if (z || (p4 = this.b) == null) {
            return;
        }
        x xVar = p4.b;
        K9 orientationProperties = (xVar == null || !(xVar instanceof Ya)) ? null : ((Ya) xVar).getOrientationProperties();
        if (orientationProperties == null || (r4 = this.a) == null) {
            return;
        }
        r4.a(orientationProperties);
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        p.g(intent, "intent");
        f5 f5Var = this.h;
        if (f5Var != null) {
            p.f("InMobiAdActivity", "TAG");
            ((g5) f5Var).c("InMobiAdActivity", "onNewIntent");
        }
        super.onNewIntent(intent);
        this.f = false;
        this.c = null;
        setIntent(intent);
        P4 p4 = this.b;
        if (p4 != null) {
            SparseArray sparseArray = k;
            p.g(intent, "intent");
            p.g(sparseArray, "adContainers");
            p4.a(intent, sparseArray);
            P p = p4.c;
            if (p != null) {
                p.g();
            }
        }
    }

    public static final boolean b(InMobiAdActivity inMobiAdActivity, View view, MotionEvent motionEvent) {
        U3 u3;
        p.g(inMobiAdActivity, "this$0");
        if (motionEvent.getAction() != 1) {
            if (motionEvent.getAction() == 0) {
                view.setBackgroundColor(-16711681);
            }
            return true;
        }
        view.setBackgroundColor(-7829368);
        Ya ya = inMobiAdActivity.c;
        if (ya != null && (u3 = ya.o0) != null) {
            U3.a(u3, 6, true, null, 12);
        }
        Ya ya2 = inMobiAdActivity.c;
        if (ya2 != null) {
            ya2.reload();
        }
        return true;
    }

    public static final boolean c(InMobiAdActivity inMobiAdActivity, View view, MotionEvent motionEvent) {
        U3 u3;
        p.g(inMobiAdActivity, "this$0");
        if (motionEvent.getAction() != 1) {
            if (motionEvent.getAction() == 0) {
                view.setBackgroundColor(-16711681);
            }
            return true;
        }
        view.setBackgroundColor(-7829368);
        Ya ya = inMobiAdActivity.c;
        if (ya == null || !ya.canGoBack()) {
            Ya ya2 = inMobiAdActivity.c;
            if (ya2 != null && (u3 = ya2.o0) != null) {
                U3.a(u3, 5, true, null, 12);
            }
            inMobiAdActivity.e = true;
            inMobiAdActivity.finish();
        } else {
            Ya ya3 = inMobiAdActivity.c;
            if (ya3 != null) {
                ya3.goBack();
            }
        }
        return true;
    }

    public static final boolean d(InMobiAdActivity inMobiAdActivity, View view, MotionEvent motionEvent) {
        Ya ya;
        p.g(inMobiAdActivity, "this$0");
        if (motionEvent.getAction() != 1) {
            if (motionEvent.getAction() == 0) {
                view.setBackgroundColor(-16711681);
            }
            return true;
        }
        view.setBackgroundColor(-7829368);
        Ya ya2 = inMobiAdActivity.c;
        if (ya2 != null && ya2.canGoForward() && (ya = inMobiAdActivity.c) != null) {
            ya.goForward();
        }
        return true;
    }

    public final void a(RelativeLayout relativeLayout) {
        float f = N3.d().c;
        LinearLayout linearLayout = new LinearLayout(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, (int) (48 * f));
        linearLayout.setOrientation(0);
        linearLayout.setId(65533);
        linearLayout.setWeightSum(100.0f);
        linearLayout.setBackgroundResource(R.drawable.bottom_bar);
        linearLayout.setBackgroundColor(-7829368);
        relativeLayout.setBackgroundColor(-7829368);
        layoutParams.addRule(12);
        if (y2.a(this)) {
            Pd pd = this.i;
            if (pd != null) {
                pd.a();
            }
            this.i = new Pd(this, new T4(layoutParams), this.h);
        }
        relativeLayout.addView(linearLayout, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams2.weight = 25.0f;
        t3 t3Var = new t3(this, (byte) 2, this.h);
        t3Var.setOnTouchListener(new y6.a(this));
        linearLayout.addView(t3Var, layoutParams2);
        t3 t3Var2 = new t3(this, (byte) 3, this.h);
        t3Var2.setOnTouchListener(new b(this));
        linearLayout.addView(t3Var2, layoutParams2);
        t3 t3Var3 = new t3(this, (byte) 4, this.h);
        t3Var3.setOnTouchListener(new c(this));
        linearLayout.addView(t3Var3, layoutParams2);
        t3 t3Var4 = new t3(this, (byte) 6, this.h);
        t3Var4.setOnTouchListener(new d(this));
        linearLayout.addView(t3Var4, layoutParams2);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        p.g(configuration, "newConfig");
        f5 f5Var = this.h;
        if (f5Var != null) {
            p.f("InMobiAdActivity", "TAG");
            ((g5) f5Var).c("InMobiAdActivity", "onConfigChanged");
        }
        super.onConfigurationChanged(configuration);
        R4 r4 = this.a;
        if (r4 != null) {
            r4.b();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        Ya ya;
        U3 u3;
        w fullScreenEventsListener;
        f5 f5Var = this.h;
        if (f5Var != null) {
            p.f("InMobiAdActivity", "TAG");
            ((g5) f5Var).c("InMobiAdActivity", "onDestroy");
        }
        if (this.e) {
            int i = this.d;
            if (100 == i) {
                Ya ya2 = this.c;
                if (ya2 != null && (fullScreenEventsListener = ya2.getFullScreenEventsListener()) != null) {
                    try {
                        fullScreenEventsListener.b(this.c);
                        Ya ya3 = this.c;
                        p.d(ya3);
                        ya3.b();
                        R4 r4 = this.a;
                        if (r4 == null) {
                            p.y("orientationHandler");
                            r4 = null;
                        }
                        Ya ya4 = this.c;
                        p.d(ya4);
                        r4.getClass();
                        p.g(ya4, "orientationListener");
                        r4.b.remove(ya4);
                        r4.a();
                        this.c = null;
                    } catch (Exception unused) {
                    }
                }
            } else if (102 == i) {
                P4 p4 = this.b;
                if (p4 != null) {
                    R4 r5 = this.a;
                    if (r5 == null) {
                        p.y("orientationHandler");
                        r5 = null;
                    }
                    r5.getClass();
                    p.g(p4, "orientationListener");
                    r5.b.remove(p4);
                    r5.a();
                    P p = p4.c;
                    if (p != null) {
                        p.b();
                    }
                    RelativeLayout relativeLayout = p4.d;
                    if (relativeLayout != null) {
                        relativeLayout.removeAllViews();
                    }
                    Q3 q3 = p4.e;
                    if (q3 != null) {
                        Y3 y3 = q3.c;
                        if (y3 != null) {
                            y3.destroy();
                        }
                        q3.c = null;
                        q3.d = null;
                        q3.e = null;
                        Pd pd = q3.g;
                        if (pd != null) {
                            pd.a();
                        }
                        q3.removeAllViews();
                    }
                    p4.a.clear();
                    p4.b = null;
                    p4.c = null;
                    p4.d = null;
                    p4.e = null;
                }
                this.b = null;
            }
        } else {
            int i2 = this.d;
            if (100 != i2 && 102 == i2) {
                P4 p5 = this.b;
                if (p5 != null) {
                    R4 r6 = this.a;
                    if (r6 == null) {
                        p.y("orientationHandler");
                        r6 = null;
                    }
                    r6.getClass();
                    p.g(p5, "orientationListener");
                    r6.b.remove(p5);
                    r6.a();
                    P p2 = p5.c;
                    if (p2 != null) {
                        p2.b();
                    }
                    RelativeLayout relativeLayout2 = p5.d;
                    if (relativeLayout2 != null) {
                        relativeLayout2.removeAllViews();
                    }
                    Q3 q4 = p5.e;
                    if (q4 != null) {
                        Y3 y4 = q4.c;
                        if (y4 != null) {
                            y4.destroy();
                        }
                        q4.c = null;
                        q4.d = null;
                        q4.e = null;
                        Pd pd2 = q4.g;
                        if (pd2 != null) {
                            pd2.a();
                        }
                        q4.removeAllViews();
                    }
                    p5.a.clear();
                    p5.b = null;
                    p5.c = null;
                    p5.d = null;
                    p5.e = null;
                }
                this.b = null;
            }
            if (100 == this.d && (ya = this.c) != null && (u3 = ya.o0) != null) {
                U3.a(u3, 9, true, null, 12);
            }
        }
        Pd pd3 = this.i;
        if (pd3 != null) {
            pd3.a();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onResume() {
        P4 p4;
        P p;
        w fullScreenEventsListener;
        f5 f5Var = this.h;
        if (f5Var != null) {
            p.f("InMobiAdActivity", "TAG");
            ((g5) f5Var).c("InMobiAdActivity", "onResume");
        }
        super.onResume();
        if (this.e) {
            return;
        }
        int i = this.d;
        if (100 != i) {
            if (102 != i || (p4 = this.b) == null || (p = p4.c) == null) {
                return;
            }
            p.c();
            return;
        }
        Ya ya = this.c;
        if (ya == null || (fullScreenEventsListener = ya.getFullScreenEventsListener()) == null) {
            return;
        }
        try {
            if (this.f) {
                return;
            }
            this.f = true;
            fullScreenEventsListener.a(this.c);
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        P4 p4;
        Window window;
        f5 f5Var = this.h;
        if (f5Var != null) {
            p.f("InMobiAdActivity", "TAG");
            ((g5) f5Var).c("InMobiAdActivity", "onStart");
        }
        super.onStart();
        E3 e3 = E3.a;
        if (e3.B()) {
            if (this.j == null) {
                this.j = new e(this);
            }
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            OnBackInvokedCallback onBackInvokedCallback = this.j;
            if (onBackInvokedCallback == null) {
                p.y("backInvokedCallback");
                onBackInvokedCallback = null;
            }
            onBackInvokedDispatcher.registerOnBackInvokedCallback(0, onBackInvokedCallback);
        }
        if (this.e || 102 != this.d || (p4 = this.b) == null) {
            return;
        }
        P p = p4.c;
        if (p != null) {
            p.g();
        }
        x xVar = p4.b;
        if (xVar != null) {
            if ((xVar instanceof Ya ? ((Ya) xVar).H0 : false) && !e3.z() && e3.F()) {
                Object obj = p4.a.get();
                InMobiAdActivity inMobiAdActivity = obj instanceof InMobiAdActivity ? (InMobiAdActivity) obj : null;
                if (inMobiAdActivity == null || (window = inMobiAdActivity.getWindow()) == null) {
                    return;
                }
                window.getDecorView().setSystemUiVisibility(5638);
            }
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        P4 p4;
        P p;
        f5 f5Var = this.h;
        if (f5Var != null) {
            p.f("InMobiAdActivity", "TAG");
            ((g5) f5Var).c("InMobiAdActivity", "onStop");
        }
        super.onStop();
        if (E3.a.B() && this.j != null) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            OnBackInvokedCallback onBackInvokedCallback = this.j;
            if (onBackInvokedCallback == null) {
                p.y("backInvokedCallback");
                onBackInvokedCallback = null;
            }
            onBackInvokedDispatcher.unregisterOnBackInvokedCallback(onBackInvokedCallback);
        }
        if (this.e || (p4 = this.b) == null || (p = p4.c) == null) {
            return;
        }
        p.d();
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        a();
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        p.g(configuration, "newConfig");
        super.onMultiWindowModeChanged(z, configuration);
        onMultiWindowModeChanged(z);
    }

    public static final boolean a(InMobiAdActivity inMobiAdActivity, View view, MotionEvent motionEvent) {
        U3 u3;
        p.g(inMobiAdActivity, "this$0");
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            Ya ya = inMobiAdActivity.c;
            if (ya != null && (u3 = ya.o0) != null) {
                U3.a(u3, 5, true, null, 12);
            }
            inMobiAdActivity.e = true;
            inMobiAdActivity.finish();
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public final void a() {
        U3 u3;
        P p;
        f5 f5Var = this.h;
        if (f5Var != null) {
            p.f("InMobiAdActivity", "TAG");
            ((g5) f5Var).c("InMobiAdActivity", "onBackPressed");
        }
        int i = this.d;
        if (i == 102) {
            f5 f5Var2 = this.h;
            if (f5Var2 != null) {
                p.f("InMobiAdActivity", "TAG");
                ((g5) f5Var2).c("InMobiAdActivity", "back pressed on ad");
            }
            P4 p4 = this.b;
            if (p4 == null || (p = p4.c) == null) {
                return;
            }
            p.a();
            return;
        }
        if (i == 100) {
            f5 f5Var3 = this.h;
            if (f5Var3 != null) {
                p.f("InMobiAdActivity", "TAG");
                ((g5) f5Var3).c("InMobiAdActivity", "back pressed in browser");
            }
            Ya ya = this.c;
            if (ya != null && (u3 = ya.o0) != null) {
                U3.a(u3, 7, true, null, 12);
            }
            this.e = true;
            finish();
        }
    }
}
