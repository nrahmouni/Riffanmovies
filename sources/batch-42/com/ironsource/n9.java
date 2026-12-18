package com.ironsource;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class n9 {
    private static final String k = "1.0.6";
    public static String l = "";
    private final rf a;
    private String b;
    private String c;
    private String d;
    private String e;
    private ContextProvider f;
    public Thread.UncaughtExceptionHandler g;
    public String h;
    private String i;
    private boolean j;

    public class a implements com.ironsource.b {
        public a() {
        }

        public void a() {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            StringBuilder sb = new StringBuilder(128);
            for (Thread thread : allStackTraces.keySet()) {
                StackTraceElement[] stackTrace = thread.getStackTrace();
                if (stackTrace != null && stackTrace.length > 0) {
                    sb.append("*** Thread Name ");
                    sb.append(thread.getName());
                    sb.append(" Thread ID ");
                    sb.append(thread.getId());
                    sb.append(og.r);
                    sb.append("(");
                    sb.append(thread.getState().toString());
                    sb.append(")");
                    sb.append(" ***\n");
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        sb.append(stackTraceElement.toString());
                        sb.append(og.r);
                        sb.append(thread.getState().toString());
                        sb.append("\n");
                    }
                }
            }
            n9.l = sb.toString();
        }

        public void b() {
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;

        public b(Context context, String str) {
            this.a = context;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String strP = n9.this.a.p(this.a);
                if (!TextUtils.isEmpty(strP)) {
                    n9.this.c = strP;
                }
                String strA = n9.this.a.a(this.a);
                if (!TextUtils.isEmpty(strA)) {
                    n9.this.e = strA;
                }
                SharedPreferences.Editor editorEdit = this.a.getSharedPreferences(og.g, 0).edit();
                editorEdit.putString(og.h, n9.this.c);
                editorEdit.putString(og.x, this.b);
                editorEdit.apply();
            } catch (Exception e) {
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    public class c extends o9 {
        public c(JSONObject jSONObject) {
            super(jSONObject);
        }
    }

    @SuppressLint({"StaticFieldLeak"})
    public static class d {
        public static volatile n9 a = new n9(null);

        private d() {
        }
    }

    private n9() {
        this.j = false;
        this.a = qm.S().f();
        this.f = ContextProvider.getInstance();
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        this.g = defaultUncaughtExceptionHandler;
        this.i = og.r;
        this.h = og.q;
        Thread.setDefaultUncaughtExceptionHandler(new l9(defaultUncaughtExceptionHandler));
    }

    public /* synthetic */ n9(a aVar) {
        this();
    }

    private String a(Context context) {
        ConnectivityManager connectivityManager;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return "none";
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities == null) {
                return "none";
            }
            if (networkCapabilities.hasTransport(1)) {
                return "wifi";
            }
            return networkCapabilities.hasTransport(0) ? "cellular" : "none";
        } catch (Exception e) {
            IronLog.INTERNAL.error(e.toString());
            return "none";
        }
    }

    private void a(Context context, HashSet<String> hashSet) {
        String strA = a(a());
        if (strA.equals("none")) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(og.g, 0);
        String string = sharedPreferences.getString(og.h, this.c);
        String string2 = sharedPreferences.getString(og.x, this.d);
        List<ic> listB = ea.b();
        IronLog.INTERNAL.verbose("reportList size " + listB.size());
        for (ic icVar : listB) {
            JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
            String strB = icVar.b();
            String strE = icVar.e();
            String strD = icVar.d();
            String packageName = context.getPackageName();
            JSONObject jSONObjectJsonObjectInit2 = IronSourceVideoBridge.jsonObjectInit();
            try {
                ActivityManager.MemoryInfo memoryInfoZ = this.a.z(context);
                if (memoryInfoZ != null) {
                    jSONObjectJsonObjectInit2.put(og.O, this.a.c(memoryInfoZ));
                    jSONObjectJsonObjectInit2.put("lowM", this.a.b(memoryInfoZ));
                    jSONObjectJsonObjectInit2.put("mThreshold", this.a.a(memoryInfoZ));
                }
                String strI = this.a.i();
                if (strI != null) {
                    jSONObjectJsonObjectInit2.put("osArch", strI);
                }
                jSONObjectJsonObjectInit2.put(og.l, strB);
                jSONObjectJsonObjectInit2.put(og.m, strE);
                jSONObjectJsonObjectInit2.put(og.n, strD);
                jSONObjectJsonObjectInit2.put(og.z, k);
                jSONObjectJsonObjectInit2.put("SDKVersion", VersionInfo.VERSION);
                jSONObjectJsonObjectInit2.put(og.H, this.a.b(context));
                jSONObjectJsonObjectInit2.put(og.J, a4.b(context, packageName));
                jSONObjectJsonObjectInit2.put(og.D, this.a.p());
                jSONObjectJsonObjectInit2.put(og.o, strA);
                jSONObjectJsonObjectInit2.put(og.E, this.a.l());
                jSONObjectJsonObjectInit2.put(og.B, this.a.e());
                jSONObjectJsonObjectInit2.put(og.N, this.a.h(context));
                jSONObjectJsonObjectInit2.put(og.C, this.a.m());
                jSONObjectJsonObjectInit2.put(og.L, string);
                jSONObjectJsonObjectInit2.put(og.A, this.a.g());
                jSONObjectJsonObjectInit2.put(og.p, System.getProperties());
                jSONObjectJsonObjectInit2.put("bundleId", packageName);
                jSONObjectJsonObjectInit2.put(og.x, string2);
                if (!TextUtils.isEmpty(this.e)) {
                    jSONObjectJsonObjectInit2.put(og.I, Boolean.parseBoolean(this.e));
                }
                if (hashSet == null || hashSet.isEmpty()) {
                    jSONObjectJsonObjectInit = jSONObjectJsonObjectInit2;
                } else {
                    for (String str : hashSet) {
                        try {
                            if (jSONObjectJsonObjectInit2.has(str)) {
                                jSONObjectJsonObjectInit.put(str, jSONObjectJsonObjectInit2.opt(str));
                            }
                        } catch (Exception e) {
                            IronLog.INTERNAL.error(e.toString());
                        }
                    }
                }
            } catch (Exception unused) {
            }
            if (jSONObjectJsonObjectInit.length() == 0) {
                Log.d("ISCrashReport", " Is Empty");
            } else {
                new Thread(new c(jSONObjectJsonObjectInit)).start();
            }
        }
        ea.a();
    }

    public static List<ic> c() {
        return null;
    }

    public static n9 d() {
        return d.a;
    }

    public Context a() {
        return this.f.getApplicationContext();
    }

    public void a(Throwable th) {
        IronLog.INTERNAL.verbose("isInitialized=" + this.j);
        if (!this.j || th == null) {
            return;
        }
        new ic(new m9(th).b(), VersionInfo.MAVEN_GROUP + System.currentTimeMillis(), og.j).a();
    }

    public void a(HashSet<String> hashSet, String str, String str2, boolean z, String str3, int i, boolean z2) {
        Context applicationContext = this.f.getApplicationContext();
        if (applicationContext != null) {
            Log.d("automation_log", "init ISCrashReporter");
            if (!TextUtils.isEmpty(str2)) {
                this.i = str2;
            }
            if (!TextUtils.isEmpty(str)) {
                this.h = str;
            }
            this.d = str3;
            if (z) {
                new com.ironsource.a(i).a(z2).b(true).a(new a()).start();
            }
            a(applicationContext, hashSet);
            new Thread(new b(applicationContext, str3)).start();
        }
        this.j = true;
        IronLog.INTERNAL.verbose("initialized");
    }

    public String b() {
        return k;
    }

    public String e() {
        return this.i;
    }
}
