package com.applovin.impl;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class z1 {
    private static volatile ExecutorService g;
    public final com.applovin.impl.sdk.k a;
    public final com.applovin.impl.sdk.o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y1.b f127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f128d = Collections.synchronizedMap(new HashMap());
    private final Set e = Collections.synchronizedSet(new HashSet());
    private static final int f = (int) TimeUnit.SECONDS.toMillis(30L);
    private static final Object h = new Object();

    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: com.applovin.impl.z1$a$a, reason: collision with other inner class name */
        public class C0011a implements Thread.UncaughtExceptionHandler {
            public C0011a() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                z1.this.a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    z1.this.a.O().a("HealthEventsReporter", "Caught unhandled exception", th);
                }
            }
        }

        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "AppLovinSdk:health_events_reporter");
            thread.setDaemon(true);
            thread.setPriority(((Integer) z1.this.a.a(l4.Q)).intValue());
            thread.setUncaughtExceptionHandler(new C0011a());
            return thread;
        }
    }

    private void a() {
        if (g != null) {
            return;
        }
        synchronized (h) {
            if (g != null) {
                return;
            }
            g = Executors.newFixedThreadPool(1, new a());
        }
    }

    private void c(y1 y1Var, List list) {
        HttpURLConnection httpURLConnection;
        Throwable th;
        if (y1Var.a() == y1.b.a || y1Var.a() == y1.b.b || y1Var.a() == y1.b.d || !a7.a(((Integer) this.a.a(l4.z)).intValue())) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            try {
                httpURLConnection = (HttpURLConnection) a(y1Var, map).openConnection();
                try {
                    int i = f;
                    httpURLConnection.setConnectTimeout(i);
                    httpURLConnection.setReadTimeout(i);
                    httpURLConnection.setDefaultUseCaches(false);
                    httpURLConnection.setAllowUserInteraction(false);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setInstanceFollowRedirects(true);
                    httpURLConnection.setDoOutput(false);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("AppLovin-Event-Type", y1Var.b());
                    int iHttpUrlConnectionGetResponseCode = AppLovinNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                    if (com.applovin.impl.sdk.o.a()) {
                        this.b.a("HealthEventsReporter", y1Var.b() + " reported with code " + iHttpUrlConnectionGetResponseCode + " and extra parameters " + map);
                    }
                    this.f128d.put(y1Var, Long.valueOf(System.currentTimeMillis()));
                    a7.a(httpURLConnection, this.a);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        if (com.applovin.impl.sdk.o.a()) {
                            this.b.d("HealthEventsReporter", "Failed to report " + y1Var.b() + " with extra parameters " + map, th);
                        }
                        a7.a(httpURLConnection, this.a);
                    } catch (Throwable th3) {
                        a7.a(httpURLConnection, this.a);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                httpURLConnection = null;
                th = th4;
            }
        }
    }

    public void d(y1 y1Var, Map map) {
        a(y1Var, map, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(String str, y1 y1Var, JSONObject jSONObject) {
        Throwable th;
        HttpURLConnection httpURLConnection = null;
        try {
            URL url = new URL(str);
            byte[] bytes = jSONObject.toString().getBytes("UTF-8");
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) url.openConnection();
            try {
                int i = f;
                httpURLConnection2.setConnectTimeout(i);
                httpURLConnection2.setReadTimeout(i);
                httpURLConnection2.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                httpURLConnection2.setDefaultUseCaches(false);
                httpURLConnection2.setAllowUserInteraction(false);
                httpURLConnection2.setUseCaches(false);
                httpURLConnection2.setInstanceFollowRedirects(true);
                httpURLConnection2.setDoOutput(true);
                httpURLConnection2.setFixedLengthStreamingMode(bytes.length);
                httpURLConnection2.setRequestMethod("POST");
                httpURLConnection2.setRequestProperty("AppLovin-Event-Type", y1Var.b());
                OutputStream outputStreamUrlConnectionGetOutputStream = AppLovinNetworkBridge.urlConnectionGetOutputStream(httpURLConnection2);
                outputStreamUrlConnectionGetOutputStream.write(bytes);
                outputStreamUrlConnectionGetOutputStream.close();
                int iHttpUrlConnectionGetResponseCode = AppLovinNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection2);
                if (com.applovin.impl.sdk.o.a()) {
                    this.b.a("HealthEventsReporter", y1Var.b() + " reported with code " + iHttpUrlConnectionGetResponseCode);
                }
                this.f128d.put(y1Var, Long.valueOf(System.currentTimeMillis()));
                a7.a(httpURLConnection2, this.a);
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = httpURLConnection2;
                try {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.b.d("HealthEventsReporter", "Failed to report " + y1Var.b(), th);
                    }
                } finally {
                    a7.a(httpURLConnection, this.a);
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private void d(y1 y1Var, List list) {
        String str = (String) this.a.a(l4.A);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        double dA = y1Var.a(this.a);
        if (a7.a(dA)) {
            if (((Boolean) this.a.a(l4.G)).booleanValue()) {
                a(str, y1Var, a(y1Var, dA, list));
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                g.execute(new sf(this, str, y1Var, a(y1Var, dA, Collections.singletonList((Map) it.next()))));
            }
        }
    }

    public z1(com.applovin.impl.sdk.k kVar, y1.b bVar) {
        this.a = kVar;
        this.b = kVar.O();
        this.f127c = bVar;
        a();
    }

    public void a(y1 y1Var, String str) {
        a(y1Var, str, new HashMap());
    }

    public void a(y1 y1Var, String str, Map map) {
        map.put("source", str);
        d(y1Var, map);
    }

    public void a(y1 y1Var, String str, Map map, String str2) {
        if (!StringUtils.isValidString(str2) || this.e.add(str2)) {
            map.put("source", str);
            a(y1Var, str, map);
        }
    }

    public void a(y1 y1Var, Map map, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(map);
        a(y1Var, arrayList, j);
    }

    public void a(y1 y1Var, List list, long j) {
        if (a(y1Var, j)) {
            return;
        }
        try {
            if (a7.h()) {
                g.execute(new tf(this, y1Var, list));
            } else {
                b(y1Var, list);
            }
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.b.d("HealthEventsReporter", "Failed to report " + y1Var.b() + " with extra parameters collection " + list, th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(y1 y1Var, List list) {
        if (AppLovinSdkUtils.isEmulator()) {
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.b.a("HealthEventsReporter", "Reporting " + y1Var.b() + " with extra parameters collection " + list);
        }
        if (this.f127c != y1Var.a()) {
            g1.a("Health event " + y1Var.b() + " category: " + y1Var.a() + " does not match the reporter category: " + this.f127c, new Object[0]);
        }
        c(y1Var, list);
        d(y1Var, list);
    }

    private Map c(y1 y1Var, Map map) {
        HashMap map2 = new HashMap(map);
        if (y1Var == y1.u0) {
            map2.remove("details");
        }
        return map2;
    }

    private Map b(y1 y1Var, Map map) {
        HashMap map2 = new HashMap();
        map2.put("type", y1Var.b());
        if (y1Var == y1.q0 || y1Var == y1.F0 || y1Var == y1.D0) {
            if (((Boolean) this.a.a(l4.d4)).booleanValue()) {
                CollectionUtils.putStringIfValid("wvvc", String.valueOf(a8.d()), map2);
                CollectionUtils.putStringIfValid("wvv", a8.c(), map2);
                CollectionUtils.putStringIfValid("wvpn", a8.b(), map2);
            }
            CollectionUtils.putStringIfValid("oglv", this.a.B().I(), map2);
        }
        Map mapL = this.a.B().L();
        map2.put("platform", String.valueOf(mapL.get("platform")));
        map2.put("country_code", String.valueOf(mapL.get("country_code")));
        map2.put("cc", this.a.w().getCountryCode());
        map2.put("applovin_random_token", this.a.h0());
        map2.put("compass_random_token", this.a.v());
        map2.put("model", Build.MODEL);
        map2.put("brand", Build.MANUFACTURER);
        map2.put("brand_name", Build.BRAND);
        map2.put("hardware", Build.HARDWARE);
        map2.put("revision", Build.DEVICE);
        map2.put("os", Build.VERSION.RELEASE);
        map2.put("api_level", String.valueOf(Build.VERSION.SDK_INT));
        map2.put("sdk_version", String.valueOf(AppLovinSdk.VERSION));
        CollectionUtils.putStringIfValid("ad_review_sdk_version", i.b(), map2);
        map2.put("md", (String) this.a.a(l4.t));
        b(map2);
        a(map2);
        if (map != null) {
            map2.putAll(c(y1Var, map));
        }
        return map2;
    }

    private URL a(y1 y1Var, Map map) throws UnsupportedEncodingException {
        StringBuilder sb = new StringBuilder("https://ms.applovin.com/1.0/sdk/error");
        sb.append("?");
        Iterator it = b(y1Var, map).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String strEncode = URLEncoder.encode((String) entry.getKey(), "UTF-8");
            String strEncode2 = URLEncoder.encode((String) entry.getValue(), "UTF-8");
            sb.append(strEncode);
            sb.append("=");
            sb.append(strEncode2);
            if (it.hasNext()) {
                sb.append("&");
            }
        }
        return new URL(sb.toString());
    }

    private JSONObject a(y1 y1Var, double d2, List list) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putLong(jSONObject, "ts_ms", System.currentTimeMillis());
        if (y1Var == y1.q0 || y1Var == y1.F0 || y1Var == y1.D0) {
            if (((Boolean) this.a.a(l4.d4)).booleanValue()) {
                JsonUtils.putStringIfValid(jSONObject, "wvvc", String.valueOf(a8.d()));
                JsonUtils.putStringIfValid(jSONObject, "wvv", a8.c());
                JsonUtils.putStringIfValid(jSONObject, "wvpn", a8.b());
            }
            JsonUtils.putStringIfValid(jSONObject, "oglv", this.a.B().I());
        }
        JSONObject jSONObject2 = new JSONObject();
        Map mapL = this.a.B().L();
        JsonUtils.putObject(jSONObject2, "platform", mapL.get("platform"));
        JsonUtils.putObject(jSONObject2, "os", mapL.get("os"));
        JsonUtils.putObject(jSONObject2, "brand", mapL.get("brand"));
        JsonUtils.putObject(jSONObject2, "model", mapL.get("model"));
        JsonUtils.putObject(jSONObject2, "revision", mapL.get("revision"));
        JsonUtils.putObject(jSONObject2, "country_code", mapL.get("country_code"));
        JsonUtils.putObject(jSONObject2, "cc", this.a.w().getCountryCode());
        JsonUtils.putObject(jSONObject2, "applovin_random_token", this.a.h0());
        JsonUtils.putObject(jSONObject2, "ad_review_sdk_version", StringUtils.emptyIfNull(i.b()));
        Map mapD = this.a.B().D();
        JsonUtils.putObject(jSONObject2, "sdk_version", mapD.get("sdk_version"));
        JsonUtils.putObject(jSONObject2, "plugin_version", this.a.a(l4.B3));
        JsonUtils.putObject(jSONObject2, "app_version", mapD.get("app_version"));
        JsonUtils.putObject(jSONObject2, "package_name", mapD.get("package_name"));
        JsonUtils.putObject(jSONObject2, "first_install", Boolean.toString(Boolean.TRUE.equals((Boolean) mapD.get("first_install_v2"))));
        JsonUtils.putObject(jSONObject2, "md", this.a.a(l4.t));
        JsonUtils.putObject(jSONObject2, "mediation_provider", this.a.V());
        SessionTracker sessionTrackerM0 = this.a.m0();
        JsonUtils.putObject(jSONObject2, "app_state", sessionTrackerM0.getCurrentApplicationState().b());
        JsonUtils.putObject(jSONObject2, "app_state_duration_ms", Long.valueOf(sessionTrackerM0.getCurrentApplicationStateDurationMillis()));
        JsonUtils.putObject(jSONObject2, "session_id", sessionTrackerM0.getSessionId());
        JsonUtils.putObject(jSONObject2, "session_duration_ms", Long.valueOf(System.currentTimeMillis() - com.applovin.impl.sdk.k.n()));
        JsonUtils.putObject(jSONObject, "shared_fields", jSONObject2);
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            JSONObject jSONObject3 = new JSONObject();
            JsonUtils.putDouble(jSONObject3, "ts_ms", System.currentTimeMillis());
            JsonUtils.putString(jSONObject3, "type", y1Var.b());
            JsonUtils.putDouble(jSONObject3, "weight", d2);
            JsonUtils.putString(jSONObject3, "level", "DEBUG");
            a(map);
            JsonUtils.putAll(jSONObject3, map);
            jSONArray.put(jSONObject3);
        }
        JsonUtils.putObject(jSONObject, "events", jSONArray);
        return jSONObject;
    }

    private void b(Map map) {
        String packageName;
        PackageInfo packageInfo;
        try {
            PackageManager packageManager = com.applovin.impl.sdk.k.o().getPackageManager();
            packageName = com.applovin.impl.sdk.k.o().getPackageName();
            try {
                packageInfo = packageManager.getPackageInfo(packageName, 0);
            } catch (Throwable unused) {
                packageInfo = null;
            }
        } catch (Throwable unused2) {
            packageName = "";
        }
        map.put("package_name", packageName);
        map.put("app_version", packageInfo != null ? packageInfo.versionName : "");
        map.put("app_version_code", String.valueOf(packageInfo != null ? packageInfo.versionCode : 0));
    }

    private void a(Map map) {
        if (map == null) {
            return;
        }
        Object objA = this.a.I().a();
        if (objA instanceof com.applovin.impl.sdk.ad.b) {
            map.put("fs_ad_network", "AppLovin");
            map.put("fs_ad_creative_id", Long.toString(((com.applovin.impl.sdk.ad.b) objA).getAdIdNumber()));
        } else if (objA instanceof q2) {
            q2 q2Var = (q2) objA;
            map.put("fs_ad_network", q2Var.getNetworkName());
            map.put("fs_ad_creative_id", q2Var.getCreativeId());
        } else {
            map.put("fs_ad_network", "None");
            map.put("fs_ad_creative_id", "None");
        }
    }

    private boolean a(y1 y1Var, long j) {
        Long l = (Long) this.f128d.get(y1Var);
        return System.currentTimeMillis() - (l != null ? l.longValue() : -1L) < j;
    }
}
