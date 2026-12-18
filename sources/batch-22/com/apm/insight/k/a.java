package com.apm.insight.k;

import android.util.Log;
import androidx.annotation.Nullable;
import com.apm.insight.runtime.m;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ApmConfigFetcher.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a {
    private static Runnable a = new Runnable() { // from class: com.apm.insight.k.a.1
        @Override // java.lang.Runnable
        public final void run() {
            if (com.apm.insight.l.k.b(com.apm.insight.e.g())) {
                a.i();
            }
            if (a.f26b > 0) {
                if (com.apm.insight.l.a.b(com.apm.insight.e.g())) {
                    m.a().a(a.a, 15000L);
                } else {
                    m.a().a(a.a, 60000L);
                }
            }
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f26b = 0;

    public static boolean c() {
        return false;
    }

    public static void d() {
    }

    public static void a() {
        f26b = 40;
        m.a().a(a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void i() {
        int i = f26b;
        if (i > 0) {
            f26b = i - 1;
        }
        com.apm.insight.a.a("try fetchApmConfig");
        if (!com.apm.insight.l.a.b(com.apm.insight.e.g())) {
            j.c();
            if (j.a()) {
                f26b = 0;
            }
            return;
        }
        JSONArray jSONArrayOptJSONArray = null;
        try {
            byte[] bArrH = h();
            if (bArrH != null) {
                jSONArrayOptJSONArray = new JSONObject(new String(bArrH)).optJSONArray("data");
            }
        } catch (Throwable th) {
            if (com.apm.insight.e.i().isDebugMode()) {
                Log.e("npth", "npth NPTH Catch Error", th);
            }
        }
        com.apm.insight.a.a("after fetchApmConfig net ".concat(String.valueOf(jSONArrayOptJSONArray)));
        if (jSONArrayOptJSONArray == null) {
            f26b -= 10;
        } else {
            com.apm.insight.runtime.a.a(jSONArrayOptJSONArray, true);
            f26b = 0;
        }
    }

    public static void b() {
        if (!j.b()) {
            j.c();
        }
        if (com.apm.insight.l.k.b(com.apm.insight.e.g()) && j.g()) {
            i();
        }
    }

    @Nullable
    private static byte[] h() {
        try {
            return e.a(com.apm.insight.e.i().getConfigUrl(), com.apm.insight.entity.b.a().toString().getBytes());
        } catch (Throwable th) {
            com.apm.insight.a.a(th);
            return null;
        }
    }
}
