package com.facebook.login;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.appevents.x;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: LoginLogger.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class o {
    public static final a d = new a(null);
    public static final ScheduledExecutorService e = Executors.newSingleThreadScheduledExecutor();
    public final String a;
    public final x b;
    public String c;

    /* JADX INFO: compiled from: LoginLogger.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final Bundle b(String str) {
            Bundle bundle = new Bundle();
            bundle.putLong("1_timestamp_ms", System.currentTimeMillis());
            bundle.putString("0_auth_logger_id", str);
            bundle.putString("3_method", "");
            bundle.putString("2_result", "");
            bundle.putString("5_error_message", "");
            bundle.putString("4_error_code", "");
            bundle.putString("6_extras", "");
            return bundle;
        }
    }

    public o(Context context, String str) {
        PackageInfo packageInfo;
        wh.p.g(context, "context");
        wh.p.g(str, "applicationId");
        this.a = str;
        this.b = new x(context, str);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (packageInfo = packageManager.getPackageInfo("com.facebook.katana", 0)) == null) {
                return;
            }
            this.c = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static final void h(o oVar, Bundle bundle) {
        if (g2.a.d(o.class)) {
            return;
        }
        try {
            wh.p.g(oVar, "this$0");
            wh.p.g(bundle, "$bundle");
            oVar.b.g("fb_mobile_login_heartbeat", bundle);
        } catch (Throwable th) {
            g2.a.b(th, o.class);
        }
    }

    public static /* synthetic */ void k(o oVar, String str, String str2, String str3, int i, Object obj) {
        if (g2.a.d(o.class)) {
            return;
        }
        if ((i & 4) != 0) {
            str3 = "";
        }
        try {
            oVar.j(str, str2, str3);
        } catch (Throwable th) {
            g2.a.b(th, o.class);
        }
    }

    public final String b() {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            return this.a;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final void c(String str, String str2, String str3, String str4, String str5, Map<String, String> map, String str6) {
        boolean z;
        if (!g2.a.d(this)) {
            try {
                Bundle bundleB = d.b(str);
                if (str3 != null) {
                    bundleB.putString("2_result", str3);
                }
                if (str4 != null) {
                    bundleB.putString("5_error_message", str4);
                }
                if (str5 != null) {
                    bundleB.putString("4_error_code", str5);
                }
                if (map != null && (!map.isEmpty())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        if (entry.getKey() != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    bundleB.putString("6_extras", new JSONObject(linkedHashMap).toString());
                }
                bundleB.putString("3_method", str2);
                this.b.g(str6, bundleB);
            } catch (Throwable th) {
                g2.a.b(th, this);
            }
        }
    }

    public final void d(String str, String str2, String str3) {
        if (!g2.a.d(this)) {
            try {
                Bundle bundleB = d.b(str);
                bundleB.putString("3_method", str2);
                this.b.g(str3, bundleB);
            } catch (Throwable th) {
                g2.a.b(th, this);
            }
        }
    }

    public final void e(String str, String str2, String str3) {
        if (!g2.a.d(this)) {
            try {
                Bundle bundleB = d.b(str);
                bundleB.putString("3_method", str2);
                this.b.g(str3, bundleB);
            } catch (Throwable th) {
                g2.a.b(th, this);
            }
        }
    }

    public final void f(String str, Map<String, String> map, LoginClient.Result.Code code, Map<String, String> map2, Exception exc, String str2) {
        String message;
        if (g2.a.d(this)) {
            return;
        }
        try {
            wh.p.g(map, "loggingExtras");
            Bundle bundleB = d.b(str);
            if (code != null) {
                bundleB.putString("2_result", code.getLoggingValue());
            }
            JSONObject jSONObject = null;
            if (exc == null) {
                message = null;
            } else {
                message = exc.getMessage();
            }
            if (message != null) {
                bundleB.putString("5_error_message", exc.getMessage());
            }
            if (!map.isEmpty()) {
                jSONObject = new JSONObject(map);
            }
            if (map2 != null) {
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                try {
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (key != null) {
                            jSONObject.put(key, value);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
            if (jSONObject != null) {
                bundleB.putString("6_extras", jSONObject.toString());
            }
            this.b.g(str2, bundleB);
            if (code == LoginClient.Result.Code.SUCCESS) {
                g(str);
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void g(String str) {
        if (!g2.a.d(this)) {
            try {
                final Bundle bundleB = d.b(str);
                e.schedule(new Runnable() { // from class: com.facebook.login.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.h(this.a, bundleB);
                    }
                }, 5L, TimeUnit.SECONDS);
            } catch (Throwable th) {
                g2.a.b(th, this);
            }
        }
    }

    public final void i(LoginClient.Request request, String str) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            wh.p.g(request, "pendingLoginRequest");
            Bundle bundleB = d.b(request.b());
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("login_behavior", request.j().toString());
                jSONObject.put("request_code", LoginClient.m.b());
                jSONObject.put("permissions", TextUtils.join(",", request.n()));
                jSONObject.put("default_audience", request.g().toString());
                jSONObject.put("isReauthorize", request.s());
                String str2 = this.c;
                if (str2 != null) {
                    jSONObject.put("facebookVersion", str2);
                }
                if (request.k() != null) {
                    jSONObject.put("target_app", request.k().toString());
                }
                bundleB.putString("6_extras", jSONObject.toString());
            } catch (JSONException unused) {
            }
            this.b.g(str, bundleB);
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final void j(String str, String str2, String str3) {
        if (!g2.a.d(this)) {
            try {
                Bundle bundleB = d.b("");
                bundleB.putString("2_result", LoginClient.Result.Code.ERROR.getLoggingValue());
                bundleB.putString("5_error_message", str2);
                bundleB.putString("3_method", str3);
                this.b.g(str, bundleB);
            } catch (Throwable th) {
                g2.a.b(th, this);
            }
        }
    }
}
