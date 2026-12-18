package o1;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import com.facebook.LoggingBehavior;
import com.facebook.Profile;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.appevents.internal.AppEventsLoggerUtility;
import com.facebook.internal.BoltsMeasurementEventListener;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppSettingsManager;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import jh.p0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FacebookSdk.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t {
    public static Executor d;
    public static volatile String e;
    public static volatile String f;
    public static volatile String g;
    public static volatile Boolean h;
    public static volatile boolean j;
    public static boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static com.facebook.internal.z<File> f2l;
    public static Context m;
    public static boolean q;
    public static boolean r;
    public static boolean s;
    public static boolean x;
    public static final t a = new t();
    public static final String b = t.class.getCanonicalName();
    public static final HashSet<LoggingBehavior> c = p0.c(new LoggingBehavior[]{LoggingBehavior.DEVELOPER_ERRORS});
    public static AtomicLong i = new AtomicLong(65536L);
    public static int n = 64206;
    public static final ReentrantLock o = new ReentrantLock();
    public static String p = com.facebook.internal.g0.a();
    public static final AtomicBoolean t = new AtomicBoolean(false);
    public static volatile String u = "instagram.com";
    public static volatile String v = "facebook.com";
    public static a w = new s();

    /* JADX INFO: compiled from: FacebookSdk.kt */
    @VisibleForTesting
    public interface a {
        GraphRequest a(AccessToken accessToken, String str, JSONObject jSONObject, GraphRequest.b bVar);
    }

    /* JADX INFO: compiled from: FacebookSdk.kt */
    public interface b {
        void onInitialized();
    }

    public static final String B() {
        return "15.2.0";
    }

    public static final void j() {
        x = true;
    }

    public static final String v() {
        return "fb.gg";
    }

    public static final GraphRequest C(AccessToken accessToken, String str, JSONObject jSONObject, GraphRequest.b bVar) {
        return GraphRequest.n.A(accessToken, str, jSONObject, bVar);
    }

    public static final boolean D() {
        return j;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final synchronized boolean E() {
        return x;
    }

    public static final boolean F() {
        return t.get();
    }

    public static final boolean G() {
        return k;
    }

    public static final boolean H(LoggingBehavior loggingBehavior) {
        boolean z;
        wh.p.g(loggingBehavior, "behavior");
        HashSet<LoggingBehavior> hashSet = c;
        synchronized (hashSet) {
            z = D() && hashSet.contains(loggingBehavior);
        }
        return z;
    }

    public static final void I(Context context) {
        if (context == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            wh.p.f(applicationInfo, "try {\n          context.packageManager.getApplicationInfo(\n              context.packageName, PackageManager.GET_META_DATA)\n        } catch (e: PackageManager.NameNotFoundException) {\n          return\n        }");
            if (applicationInfo.metaData == null) {
                return;
            }
            if (e == null) {
                Object obj = applicationInfo.metaData.get("com.facebook.sdk.ApplicationId");
                if (obj instanceof String) {
                    String str = (String) obj;
                    Locale locale = Locale.ROOT;
                    wh.p.f(locale, "ROOT");
                    String lowerCase = str.toLowerCase(locale);
                    wh.p.f(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    if (fi.y.O(lowerCase, "fb", false, 2, null)) {
                        String strSubstring = str.substring(2);
                        wh.p.f(strSubstring, "(this as java.lang.String).substring(startIndex)");
                        e = strSubstring;
                    } else {
                        e = str;
                    }
                } else if (obj instanceof Number) {
                    throw new FacebookException("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                }
            }
            if (f == null) {
                f = applicationInfo.metaData.getString("com.facebook.sdk.ApplicationName");
            }
            if (g == null) {
                g = applicationInfo.metaData.getString("com.facebook.sdk.ClientToken");
            }
            if (n == 64206) {
                n = applicationInfo.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
            }
            if (h == null) {
                h = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    @VisibleForTesting(otherwise = 3)
    public static final void K(Context context, String str) {
        if (g2.a.d(t.class)) {
            return;
        }
        try {
            wh.p.g(context, "context");
            wh.p.g(str, "applicationId");
            t().execute(new k(context.getApplicationContext(), str));
            FeatureManager featureManager = FeatureManager.a;
            if (FeatureManager.g(FeatureManager.Feature.OnDeviceEventProcessing) && y1.c.d()) {
                y1.c.g(str, "com.facebook.sdk.attributionTracking");
            }
        } catch (Throwable th2) {
            g2.a.b(th2, t.class);
        }
    }

    public static final void L(Context context, String str) {
        wh.p.g(str, "$applicationId");
        t tVar = a;
        wh.p.f(context, "applicationContext");
        tVar.J(context, str);
    }

    public static final synchronized void M(Context context) {
        wh.p.g(context, "applicationContext");
        N(context, null);
    }

    public static final synchronized void N(Context context, b bVar) {
        wh.p.g(context, "applicationContext");
        AtomicBoolean atomicBoolean = t;
        if (atomicBoolean.get()) {
            if (bVar != null) {
                bVar.onInitialized();
            }
            return;
        }
        com.facebook.internal.k0.f(context, false);
        com.facebook.internal.k0.g(context, false);
        Context applicationContext = context.getApplicationContext();
        wh.p.f(applicationContext, "applicationContext.applicationContext");
        m = applicationContext;
        AppEventsLogger.b.c(context);
        Context context2 = m;
        if (context2 == null) {
            wh.p.y("applicationContext");
            throw null;
        }
        I(context2);
        String str = e;
        if (str == null || str.length() == 0) {
            throw new FacebookException("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
        }
        String str2 = g;
        if (str2 == null || str2.length() == 0) {
            throw new FacebookException("A valid Facebook app client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk.");
        }
        atomicBoolean.set(true);
        if (o()) {
            j();
        }
        Context context3 = m;
        if (context3 == null) {
            wh.p.y("applicationContext");
            throw null;
        }
        if ((context3 instanceof Application) && k0.d()) {
            w1.f fVar = w1.f.a;
            Context context4 = m;
            if (context4 == null) {
                wh.p.y("applicationContext");
                throw null;
            }
            w1.f.x((Application) context4, e);
        }
        FetchedAppSettingsManager.g();
        com.facebook.internal.d0.z();
        BoltsMeasurementEventListener.a aVar = BoltsMeasurementEventListener.b;
        Context context5 = m;
        if (context5 == null) {
            wh.p.y("applicationContext");
            throw null;
        }
        aVar.a(context5);
        f2l = new com.facebook.internal.z<>(new l());
        FeatureManager featureManager = FeatureManager.a;
        FeatureManager.a(FeatureManager.Feature.Instrument, new m());
        FeatureManager.a(FeatureManager.Feature.AppEvents, new n());
        FeatureManager.a(FeatureManager.Feature.ChromeCustomTabsPrefetching, new o());
        FeatureManager.a(FeatureManager.Feature.IgnoreAppSwitchToLoggedOut, new p());
        FeatureManager.a(FeatureManager.Feature.BypassAppSwitch, new q());
        t().execute(new FutureTask(new r(bVar)));
    }

    public static final File O() {
        Context context = m;
        if (context != null) {
            return context.getCacheDir();
        }
        wh.p.y("applicationContext");
        throw null;
    }

    public static final void P(boolean z) {
        if (z) {
            d2.f.d();
        }
    }

    public static final void Q(boolean z) {
        if (z) {
            com.facebook.appevents.v.a();
        }
    }

    public static final void R(boolean z) {
        if (z) {
            q = true;
        }
    }

    public static final void S(boolean z) {
        if (z) {
            r = true;
        }
    }

    public static final void T(boolean z) {
        if (z) {
            s = true;
        }
    }

    public static final Void U(b bVar) {
        f.f.e().j();
        c0.d.a().d();
        if (AccessToken.l.g()) {
            Profile.b bVar2 = Profile.h;
            if (bVar2.b() == null) {
                bVar2.a();
            }
        }
        if (bVar != null) {
            bVar.onInitialized();
        }
        AppEventsLogger.a aVar = AppEventsLogger.b;
        aVar.f(l(), e);
        k0.k();
        Context applicationContext = l().getApplicationContext();
        wh.p.f(applicationContext, "getApplicationContext().applicationContext");
        aVar.g(applicationContext).b();
        return null;
    }

    public static final Executor t() {
        ReentrantLock reentrantLock = o;
        reentrantLock.lock();
        try {
            if (d == null) {
                d = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            ih.s sVar = ih.s.a;
            reentrantLock.unlock();
            Executor executor = d;
            if (executor != null) {
                return executor;
            }
            throw new IllegalStateException("Required value was null.".toString());
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static final String u() {
        return v;
    }

    public static final String w() {
        com.facebook.internal.j0 j0Var = com.facebook.internal.j0.a;
        String str = b;
        wh.v vVar = wh.v.a;
        String str2 = String.format("getGraphApiVersion: %s", Arrays.copyOf(new Object[]{p}, 1));
        wh.p.f(str2, "java.lang.String.format(format, *args)");
        com.facebook.internal.j0.e0(str, str2);
        return p;
    }

    public static final String x() {
        AccessToken accessTokenE = AccessToken.l.e();
        return com.facebook.internal.j0.B(accessTokenE != null ? accessTokenE.h() : null);
    }

    public static final String y() {
        return u;
    }

    public static final boolean z(Context context) {
        wh.p.g(context, "context");
        com.facebook.internal.k0.m();
        return context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }

    public static final long A() {
        com.facebook.internal.k0.m();
        return i.get();
    }

    public static final boolean k() {
        return k0.b();
    }

    public static final Context l() {
        com.facebook.internal.k0.m();
        Context context = m;
        if (context != null) {
            return context;
        }
        wh.p.y("applicationContext");
        throw null;
    }

    public static final String m() {
        com.facebook.internal.k0.m();
        String str = e;
        if (str != null) {
            return str;
        }
        throw new FacebookException("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
    }

    public static final String n() {
        com.facebook.internal.k0.m();
        return f;
    }

    public static final boolean o() {
        return k0.c();
    }

    public static final boolean p() {
        return k0.d();
    }

    public static final int q() {
        com.facebook.internal.k0.m();
        return n;
    }

    public static final String r() {
        com.facebook.internal.k0.m();
        String str = g;
        if (str != null) {
            return str;
        }
        throw new FacebookException("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
    }

    public static final boolean s() {
        return k0.e();
    }

    public final void J(Context context, String str) {
        try {
            if (g2.a.d(this)) {
                return;
            }
            try {
                com.facebook.internal.b bVarE = com.facebook.internal.b.f.e(context);
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                String strP = wh.p.p(str, "ping");
                long j2 = sharedPreferences.getLong(strP, 0L);
                try {
                    AppEventsLoggerUtility appEventsLoggerUtility = AppEventsLoggerUtility.a;
                    JSONObject jSONObjectA = AppEventsLoggerUtility.a(AppEventsLoggerUtility.GraphAPIActivityType.MOBILE_INSTALL_EVENT, bVarE, AppEventsLogger.b.c(context), z(context), context);
                    wh.v vVar = wh.v.a;
                    String str2 = String.format("%s/activities", Arrays.copyOf(new Object[]{str}, 1));
                    wh.p.f(str2, "java.lang.String.format(format, *args)");
                    GraphRequest graphRequestA = w.a(null, str2, jSONObjectA, null);
                    if (j2 == 0 && graphRequestA.k().b() == null) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putLong(strP, System.currentTimeMillis());
                        editorEdit.apply();
                    }
                } catch (JSONException e2) {
                    throw new FacebookException("An error occurred while publishing install.", e2);
                }
            } catch (Exception e3) {
                com.facebook.internal.j0.d0("Facebook-publish", e3);
            }
        } catch (Throwable th2) {
            g2.a.b(th2, this);
        }
    }
}
