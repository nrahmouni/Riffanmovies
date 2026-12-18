package o1;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.facebook.FacebookSdkNotInitializedException;
import com.facebook.GraphRequest;
import com.facebook.internal.FetchedAppSettingsManager;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: UserSettingsManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class k0 {
    public static final k0 a = new k0();
    public static final String b = k0.class.getName();
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final AtomicBoolean d = new AtomicBoolean(false);
    public static final a e = new a(true, "com.facebook.sdk.AutoInitEnabled");
    public static final a f = new a(true, "com.facebook.sdk.AutoLogAppEventsEnabled");
    public static final a g = new a(true, "com.facebook.sdk.AdvertiserIDCollectionEnabled");
    public static final a h = new a(false, "auto_event_setup_enabled");
    public static final a i = new a(true, "com.facebook.sdk.MonitorEnabled");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static SharedPreferences f44j;

    /* JADX INFO: compiled from: UserSettingsManager.kt */
    public static final class a {
        public boolean a;
        public String b;
        public Boolean c;
        public long d;

        public a(boolean z, String str) {
            wh.p.g(str, "key");
            this.a = z;
            this.b = str;
        }

        public final boolean a() {
            return this.a;
        }

        public final String b() {
            return this.b;
        }

        public final long c() {
            return this.d;
        }

        public final Boolean d() {
            return this.c;
        }

        public final boolean e() {
            Boolean bool = this.c;
            return bool == null ? this.a : bool.booleanValue();
        }

        public final void f(long j2) {
            this.d = j2;
        }

        public final void g(Boolean bool) {
            this.c = bool;
        }
    }

    public static final boolean b() {
        if (g2.a.d(k0.class)) {
            return false;
        }
        try {
            a.h();
            return g.e();
        } catch (Throwable th) {
            g2.a.b(th, k0.class);
            return false;
        }
    }

    public static final boolean c() {
        if (g2.a.d(k0.class)) {
            return false;
        }
        try {
            a.h();
            return e.e();
        } catch (Throwable th) {
            g2.a.b(th, k0.class);
            return false;
        }
    }

    public static final boolean d() {
        if (g2.a.d(k0.class)) {
            return false;
        }
        try {
            a.h();
            return f.e();
        } catch (Throwable th) {
            g2.a.b(th, k0.class);
            return false;
        }
    }

    public static final boolean e() {
        if (g2.a.d(k0.class)) {
            return false;
        }
        try {
            a.h();
            return h.e();
        } catch (Throwable th) {
            g2.a.b(th, k0.class);
            return false;
        }
    }

    public static final void g(long j2) {
        if (g2.a.d(k0.class)) {
            return;
        }
        try {
            if (g.e()) {
                FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
                com.facebook.internal.q qVarN = FetchedAppSettingsManager.n(t.m(), false);
                if (qVarN != null && qVarN.b()) {
                    com.facebook.internal.b bVarE = com.facebook.internal.b.f.e(t.l());
                    String strH = (bVarE == null || bVarE.h() == null) ? null : bVarE.h();
                    if (strH != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("advertiser_id", strH);
                        bundle.putString("fields", "auto_event_setup_enabled");
                        GraphRequest graphRequestX = GraphRequest.n.x(null, "app", null);
                        graphRequestX.G(bundle);
                        JSONObject jSONObjectC = graphRequestX.k().c();
                        if (jSONObjectC != null) {
                            a aVar = h;
                            aVar.g(Boolean.valueOf(jSONObjectC.optBoolean("auto_event_setup_enabled", false)));
                            aVar.f(j2);
                            a.p(aVar);
                        }
                    }
                }
            }
            d.set(false);
        } catch (Throwable th) {
            g2.a.b(th, k0.class);
        }
    }

    public static final void k() {
        if (g2.a.d(k0.class)) {
            return;
        }
        try {
            Context contextL = t.l();
            ApplicationInfo applicationInfo = contextL.getPackageManager().getApplicationInfo(contextL.getPackageName(), 128);
            wh.p.f(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle == null || !bundle.getBoolean("com.facebook.sdk.AutoAppLinkEnabled", false)) {
                return;
            }
            com.facebook.appevents.x xVar = new com.facebook.appevents.x(contextL);
            Bundle bundle2 = new Bundle();
            if (!com.facebook.internal.j0.P()) {
                bundle2.putString("SchemeWarning", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                Log.w(b, "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
            }
            xVar.d("fb_auto_applink", bundle2);
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Throwable th) {
            g2.a.b(th, k0.class);
        }
    }

    public final void l() {
        int i2;
        int i3;
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (c.get() && t.F()) {
                Context contextL = t.l();
                int i4 = 0;
                int i5 = ((e.e() ? 1 : 0) << 0) | 0 | ((f.e() ? 1 : 0) << 1) | ((g.e() ? 1 : 0) << 2) | ((i.e() ? 1 : 0) << 3);
                SharedPreferences sharedPreferences = f44j;
                if (sharedPreferences == null) {
                    wh.p.y("userSettingPref");
                    throw null;
                }
                int i6 = sharedPreferences.getInt("com.facebook.sdk.USER_SETTINGS_BITMASK", 0);
                if (i6 != i5) {
                    SharedPreferences sharedPreferences2 = f44j;
                    if (sharedPreferences2 == null) {
                        wh.p.y("userSettingPref");
                        throw null;
                    }
                    sharedPreferences2.edit().putInt("com.facebook.sdk.USER_SETTINGS_BITMASK", i5).apply();
                    try {
                        ApplicationInfo applicationInfo = contextL.getPackageManager().getApplicationInfo(contextL.getPackageName(), 128);
                        wh.p.f(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
                        if (applicationInfo.metaData != null) {
                            String[] strArr = {"com.facebook.sdk.AutoInitEnabled", "com.facebook.sdk.AutoLogAppEventsEnabled", "com.facebook.sdk.AdvertiserIDCollectionEnabled", "com.facebook.sdk.MonitorEnabled"};
                            boolean[] zArr = {true, true, true, true};
                            int i7 = 0;
                            i2 = 0;
                            i3 = 0;
                            while (true) {
                                int i8 = i7 + 1;
                                try {
                                    i2 |= (applicationInfo.metaData.containsKey(strArr[i7]) ? 1 : 0) << i7;
                                    i3 |= (applicationInfo.metaData.getBoolean(strArr[i7], zArr[i7]) ? 1 : 0) << i7;
                                    if (i8 > 3) {
                                        break;
                                    } else {
                                        i7 = i8;
                                    }
                                } catch (PackageManager.NameNotFoundException unused) {
                                    i4 = i3;
                                    i3 = i4;
                                }
                            }
                            i4 = i2;
                        } else {
                            i3 = 0;
                        }
                    } catch (PackageManager.NameNotFoundException unused2) {
                        i2 = 0;
                    }
                    com.facebook.appevents.x xVar = new com.facebook.appevents.x(contextL);
                    Bundle bundle = new Bundle();
                    bundle.putInt("usage", i4);
                    bundle.putInt("initial", i3);
                    bundle.putInt("previous", i6);
                    bundle.putInt("current", i5);
                    xVar.b(bundle);
                }
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void n(a aVar) {
        String str = "";
        if (g2.a.d(this)) {
            return;
        }
        try {
            o();
            try {
                SharedPreferences sharedPreferences = f44j;
                if (sharedPreferences == null) {
                    wh.p.y("userSettingPref");
                    throw null;
                }
                String string = sharedPreferences.getString(aVar.b(), "");
                if (string != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    aVar.g(Boolean.valueOf(jSONObject.getBoolean("value")));
                    aVar.f(jSONObject.getLong("last_timestamp"));
                }
            } catch (JSONException e2) {
                com.facebook.internal.j0 j0Var = com.facebook.internal.j0.a;
                com.facebook.internal.j0.d0(b, e2);
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void f() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            a aVar = h;
            n(aVar);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (aVar.d() != null && jCurrentTimeMillis - aVar.c() < 604800000) {
                return;
            }
            aVar.g(null);
            aVar.f(0L);
            if (!d.compareAndSet(false, true)) {
                return;
            }
            t.t().execute(new j0(jCurrentTimeMillis));
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void h() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (!t.F() || !c.compareAndSet(false, true)) {
                return;
            }
            SharedPreferences sharedPreferences = t.l().getSharedPreferences("com.facebook.sdk.USER_SETTINGS", 0);
            wh.p.f(sharedPreferences, "FacebookSdk.getApplicationContext()\n            .getSharedPreferences(USER_SETTINGS, Context.MODE_PRIVATE)");
            f44j = sharedPreferences;
            i(f, g, e);
            f();
            m();
            l();
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void i(a... aVarArr) {
        if (g2.a.d(this)) {
            return;
        }
        int i2 = 0;
        try {
            int length = aVarArr.length;
            while (i2 < length) {
                a aVar = aVarArr[i2];
                i2++;
                if (aVar == h) {
                    f();
                } else if (aVar.d() == null) {
                    n(aVar);
                    if (aVar.d() == null) {
                        j(aVar);
                    }
                } else {
                    p(aVar);
                }
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void j(a aVar) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            o();
            try {
                Context contextL = t.l();
                ApplicationInfo applicationInfo = contextL.getPackageManager().getApplicationInfo(contextL.getPackageName(), 128);
                wh.p.f(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null && bundle.containsKey(aVar.b())) {
                    aVar.g(Boolean.valueOf(applicationInfo.metaData.getBoolean(aVar.b(), aVar.a())));
                    return;
                }
                return;
            } catch (PackageManager.NameNotFoundException e2) {
                com.facebook.internal.j0 j0Var = com.facebook.internal.j0.a;
                com.facebook.internal.j0.d0(b, e2);
                return;
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
        g2.a.b(th, this);
    }

    public final void m() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            Context contextL = t.l();
            ApplicationInfo applicationInfo = contextL.getPackageManager().getApplicationInfo(contextL.getPackageName(), 128);
            wh.p.f(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                if (!bundle.containsKey("com.facebook.sdk.AutoLogAppEventsEnabled")) {
                    Log.w(b, "Please set a value for AutoLogAppEventsEnabled. Set the flag to TRUE if you want to collect app install, app launch and in-app purchase events automatically. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.");
                }
                if (!applicationInfo.metaData.containsKey("com.facebook.sdk.AdvertiserIDCollectionEnabled")) {
                    Log.w(b, "You haven't set a value for AdvertiserIDCollectionEnabled. Set the flag to TRUE if you want to collect Advertiser ID for better advertising and analytics results. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.");
                }
                if (!b()) {
                    Log.w(b, "The value for AdvertiserIDCollectionEnabled is currently set to FALSE so you're sending app events without collecting Advertiser ID. This can affect the quality of your advertising and analytics results.");
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void o() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (c.get()) {
            } else {
                throw new FacebookSdkNotInitializedException("The UserSettingManager has not been initialized successfully");
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void p(a aVar) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            o();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("value", aVar.d());
                jSONObject.put("last_timestamp", aVar.c());
                SharedPreferences sharedPreferences = f44j;
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putString(aVar.b(), jSONObject.toString()).apply();
                    l();
                } else {
                    wh.p.y("userSettingPref");
                    throw null;
                }
            } catch (Exception e2) {
                com.facebook.internal.j0 j0Var = com.facebook.internal.j0.a;
                com.facebook.internal.j0.d0(b, e2);
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }
}
