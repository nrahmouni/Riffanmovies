package com.facebook.appevents;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.LoggingBehavior;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.j0;
import com.facebook.internal.k0;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* JADX INFO: compiled from: AppEventsLoggerImpl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class o {
    public static final a c = new a(null);
    public static final String d;
    public static ScheduledThreadPoolExecutor e;
    public static AppEventsLogger.FlushBehavior f;
    public static final Object g;
    public static String h;
    public static boolean i;
    public static String j;
    public final String a;
    public AccessTokenAppIdPair b;

    /* JADX INFO: compiled from: AppEventsLoggerImpl.kt */
    public static final class a {

        /* JADX INFO: renamed from: com.facebook.appevents.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AppEventsLoggerImpl.kt */
        public static final class C0001a implements com.facebook.internal.w.a {
            public void a(String str) {
                o.c.t(str);
            }
        }

        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public static final void n(Context context, o oVar) {
            wh.p.g(context, "$context");
            wh.p.g(oVar, "$logger");
            Bundle bundle = new Bundle();
            String[] strArr = {"com.facebook.core.Core", "com.facebook.login.Login", "com.facebook.share.Share", "com.facebook.places.Places", "com.facebook.messenger.Messenger", "com.facebook.applinks.AppLinks", "com.facebook.marketing.Marketing", "com.facebook.gamingservices.GamingServices", "com.facebook.all.All", "com.android.billingclient.api.BillingClient", "com.android.vending.billing.IInAppBillingService"};
            String[] strArr2 = {"core_lib_included", "login_lib_included", "share_lib_included", "places_lib_included", "messenger_lib_included", "applinks_lib_included", "marketing_lib_included", "gamingservices_lib_included", "all_lib_included", "billing_client_lib_included", "billing_service_lib_included"};
            int i = 0;
            int i2 = 0;
            while (true) {
                int i3 = i + 1;
                String str = strArr[i];
                String str2 = strArr2[i];
                try {
                    Class.forName(str);
                    bundle.putInt(str2, 1);
                    i2 |= 1 << i;
                } catch (ClassNotFoundException unused) {
                }
                if (i3 > 10) {
                    break;
                } else {
                    i = i3;
                }
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            if (sharedPreferences.getInt("kitsBitmask", 0) != i2) {
                sharedPreferences.edit().putInt("kitsBitmask", i2).apply();
                oVar.o("fb_sdk_initialize", null, bundle);
            }
        }

        public static final void p() {
            HashSet hashSet = new HashSet();
            Iterator it = k.p().iterator();
            while (it.hasNext()) {
                hashSet.add(((AccessTokenAppIdPair) it.next()).getApplicationId());
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                FetchedAppSettingsManager.n((String) it2.next(), true);
            }
        }

        public final void f(Application application, String str) {
            wh.p.g(application, "application");
            if (!o1.t.F()) {
                throw new FacebookException("The Facebook sdk must be initialized before calling activateApp");
            }
            b.d();
            a0.e();
            if (str == null) {
                str = o1.t.m();
            }
            o1.t.K(application, str);
            w1.f.x(application, str);
        }

        public final String i(Context context) {
            wh.p.g(context, "context");
            if (o.a() == null) {
                synchronized (o.e()) {
                    if (o.a() == null) {
                        o.h(context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("anonymousAppDeviceGUID", null));
                        if (o.a() == null) {
                            UUID uuidRandomUUID = UUID.randomUUID();
                            wh.p.f(uuidRandomUUID, "randomUUID()");
                            o.h(wh.p.p("XZ", uuidRandomUUID));
                            context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString("anonymousAppDeviceGUID", o.a()).apply();
                        }
                    }
                    ih.s sVar = ih.s.a;
                }
            }
            String strA = o.a();
            if (strA != null) {
                return strA;
            }
            throw new IllegalStateException("Required value was null.".toString());
        }

        public final String k() {
            com.facebook.internal.w wVar = com.facebook.internal.w.a;
            com.facebook.internal.w.d(new C0001a());
            return o1.t.l().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("install_referrer", null);
        }

        public final void m(Context context, String str) {
            wh.p.g(context, "context");
            if (o1.t.p()) {
                o oVar = new o(context, str, (AccessToken) null);
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = o.b();
                if (scheduledThreadPoolExecutorB == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                scheduledThreadPoolExecutorB.execute(new n(context, oVar));
            }
        }

        public final void r(String str) {
            com.facebook.internal.a0.e.b(LoggingBehavior.DEVELOPER_ERRORS, "AppEvents", str);
        }

        public final void g() {
            if (j() != AppEventsLogger.FlushBehavior.EXPLICIT_ONLY) {
                k kVar = k.a;
                k.l(FlushReason.EAGER_FLUSHING_EVENT);
            }
        }

        public final Executor h() {
            if (o.b() == null) {
                o();
            }
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = o.b();
            if (scheduledThreadPoolExecutorB != null) {
                return scheduledThreadPoolExecutorB;
            }
            throw new IllegalStateException("Required value was null.".toString());
        }

        public final AppEventsLogger.FlushBehavior j() {
            AppEventsLogger.FlushBehavior flushBehaviorC;
            synchronized (o.e()) {
                flushBehaviorC = o.c();
            }
            return flushBehaviorC;
        }

        public final String l() {
            String strD;
            synchronized (o.e()) {
                strD = o.d();
            }
            return strD;
        }

        public final void o() {
            synchronized (o.e()) {
                if (o.b() != null) {
                    return;
                }
                o.i(new ScheduledThreadPoolExecutor(1));
                ih.s sVar = ih.s.a;
                m mVar = new m();
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = o.b();
                if (scheduledThreadPoolExecutorB != null) {
                    scheduledThreadPoolExecutorB.scheduleAtFixedRate(mVar, 0L, 86400L, TimeUnit.SECONDS);
                    return;
                }
                throw new IllegalStateException("Required value was null.".toString());
            }
        }

        public final void q(AppEvent appEvent, AccessTokenAppIdPair accessTokenAppIdPair) {
            k.g(accessTokenAppIdPair, appEvent);
            FeatureManager featureManager = FeatureManager.a;
            if (FeatureManager.g(FeatureManager.Feature.OnDevicePostInstallEventProcessing) && y1.c.d()) {
                y1.c.e(accessTokenAppIdPair.getApplicationId(), appEvent);
            }
            if (!appEvent.getIsImplicit() && !o.f()) {
                if (wh.p.b(appEvent.getName(), "fb_mobile_activate_app")) {
                    o.g(true);
                } else {
                    com.facebook.internal.a0.e.b(LoggingBehavior.APP_EVENTS, "AppEvents", "Warning: Please call AppEventsLogger.activateApp(...)from the long-lived activity's onResume() methodbefore logging other app events.");
                }
            }
        }

        public final void s() {
            k.s();
        }

        public final void t(String str) {
            SharedPreferences sharedPreferences = o1.t.l().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            if (str != null) {
                sharedPreferences.edit().putString("install_referrer", str).apply();
            }
        }
    }

    public o(String str, String str2, AccessToken accessToken) {
        wh.p.g(str, "activityName");
        k0.m();
        this.a = str;
        accessToken = accessToken == null ? AccessToken.l.e() : accessToken;
        if (accessToken == null || accessToken.n() || !(str2 == null || wh.p.b(str2, accessToken.c()))) {
            if (str2 == null) {
                j0 j0Var = j0.a;
                str2 = j0.F(o1.t.l());
            }
            if (str2 == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            this.b = new AccessTokenAppIdPair(null, str2);
        } else {
            this.b = new AccessTokenAppIdPair(accessToken);
        }
        c.o();
    }

    public final void m(String str, Double d2, Bundle bundle, boolean z, UUID uuid) {
        if (g2.a.d(this) || str == null) {
            return;
        }
        try {
            if (str.length() == 0) {
                return;
            }
            com.facebook.internal.p pVar = com.facebook.internal.p.a;
            if (com.facebook.internal.p.d("app_events_killswitch", o1.t.m(), false)) {
                com.facebook.internal.a0.e.c(LoggingBehavior.APP_EVENTS, "AppEvents", "KillSwitch is enabled and fail to log app event: %s", new Object[]{str});
                return;
            }
            try {
                c.q(new AppEvent(this.a, str, d2, bundle, z, w1.f.o(), uuid), this.b);
            } catch (FacebookException e2) {
                com.facebook.internal.a0.e.c(LoggingBehavior.APP_EVENTS, "AppEvents", "Invalid app event: %s", new Object[]{e2.toString()});
            } catch (JSONException e3) {
                com.facebook.internal.a0.e.c(LoggingBehavior.APP_EVENTS, "AppEvents", "JSON encoding for app event failed: '%s'", new Object[]{e3.toString()});
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    static {
        String canonicalName = o.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.AppEventsLoggerImpl";
        }
        d = canonicalName;
        f = AppEventsLogger.FlushBehavior.AUTO;
        g = new Object();
    }

    public static final /* synthetic */ String a() {
        if (g2.a.d(o.class)) {
            return null;
        }
        try {
            return h;
        } catch (Throwable th) {
            g2.a.b(th, o.class);
            return null;
        }
    }

    public static final /* synthetic */ ScheduledThreadPoolExecutor b() {
        if (g2.a.d(o.class)) {
            return null;
        }
        try {
            return e;
        } catch (Throwable th) {
            g2.a.b(th, o.class);
            return null;
        }
    }

    public static final /* synthetic */ AppEventsLogger.FlushBehavior c() {
        if (g2.a.d(o.class)) {
            return null;
        }
        try {
            return f;
        } catch (Throwable th) {
            g2.a.b(th, o.class);
            return null;
        }
    }

    public static final /* synthetic */ String d() {
        if (g2.a.d(o.class)) {
            return null;
        }
        try {
            return j;
        } catch (Throwable th) {
            g2.a.b(th, o.class);
            return null;
        }
    }

    public static final /* synthetic */ Object e() {
        if (g2.a.d(o.class)) {
            return null;
        }
        try {
            return g;
        } catch (Throwable th) {
            g2.a.b(th, o.class);
            return null;
        }
    }

    public static final /* synthetic */ boolean f() {
        if (g2.a.d(o.class)) {
            return false;
        }
        try {
            return i;
        } catch (Throwable th) {
            g2.a.b(th, o.class);
            return false;
        }
    }

    public static final /* synthetic */ void g(boolean z) {
        if (g2.a.d(o.class)) {
            return;
        }
        try {
            i = z;
        } catch (Throwable th) {
            g2.a.b(th, o.class);
        }
    }

    public static final /* synthetic */ void h(String str) {
        if (g2.a.d(o.class)) {
            return;
        }
        try {
            h = str;
        } catch (Throwable th) {
            g2.a.b(th, o.class);
        }
    }

    public static final /* synthetic */ void i(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        if (g2.a.d(o.class)) {
            return;
        }
        try {
            e = scheduledThreadPoolExecutor;
        } catch (Throwable th) {
            g2.a.b(th, o.class);
        }
    }

    public final void j() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            k kVar = k.a;
            k.l(FlushReason.EXPLICIT);
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void k(String str, double d2, Bundle bundle) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            m(str, Double.valueOf(d2), bundle, false, w1.f.m());
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void l(String str, Bundle bundle) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            m(str, null, bundle, false, w1.f.m());
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void n(String str, String str2) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("_is_suggested_event", "1");
            bundle.putString("_button_text", str2);
            l(str, bundle);
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void o(String str, Double d2, Bundle bundle) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            m(str, d2, bundle, true, w1.f.m());
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void p(String str, BigDecimal bigDecimal, Currency currency, Bundle bundle) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (bigDecimal != null && currency != null) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                Bundle bundle2 = bundle;
                bundle2.putString("fb_currency", currency.getCurrencyCode());
                m(str, Double.valueOf(bigDecimal.doubleValue()), bundle2, true, w1.f.m());
                return;
            }
            j0 j0Var = j0.a;
            j0.e0(d, "purchaseAmount and currency cannot be null");
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void q(BigDecimal bigDecimal, Currency currency, Bundle bundle, boolean z) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (bigDecimal == null) {
                c.r("purchaseAmount cannot be null");
                return;
            }
            if (currency == null) {
                c.r("currency cannot be null");
                return;
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle;
            bundle2.putString("fb_currency", currency.getCurrencyCode());
            m("fb_mobile_purchase", Double.valueOf(bigDecimal.doubleValue()), bundle2, z, w1.f.m());
            c.g();
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void r(BigDecimal bigDecimal, Currency currency, Bundle bundle) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            q(bigDecimal, currency, bundle, true);
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public o(Context context, String str, AccessToken accessToken) {
        this(j0.t(context), str, accessToken);
    }
}
