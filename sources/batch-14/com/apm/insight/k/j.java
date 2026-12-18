package com.apm.insight.k;

import android.util.Log;
import androidx.annotation.NonNull;
import com.apm.insight.runtime.m;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: compiled from: NpthConfigFetcher.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class j {
    private static File a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f54b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f55c;
    private static Map<String, String> d;

    public static boolean a() {
        return f54b;
    }

    public static void a(JSONArray jSONArray) {
        try {
            com.apm.insight.l.f.a(new File(com.apm.insight.l.j.j(com.apm.insight.e.g()), "apminsight/configCrash/configFile"), jSONArray);
        } catch (IOException unused) {
        }
        try {
            com.apm.insight.l.f.a(h(), d);
        } catch (Throwable unused2) {
        }
    }

    public static boolean b() {
        return f55c;
    }

    public static void c() {
        if (f54b) {
            return;
        }
        f55c = true;
        File file = new File(com.apm.insight.l.j.j(com.apm.insight.e.g()), "apminsight/configCrash/configFile");
        if (file.exists()) {
            try {
                com.apm.insight.runtime.a.a(new JSONArray(com.apm.insight.l.f.a(file, "\n")), false);
                f54b = true;
            } catch (Throwable unused) {
                com.apm.insight.runtime.a.a(null, false);
            }
        }
    }

    public static void f() {
        Map<String, String> map = d;
        if (map != null) {
            map.clear();
        }
    }

    @NonNull
    private static File h() {
        if (a == null) {
            a = new File(com.apm.insight.l.j.j(com.apm.insight.e.g()), "apminsight/configCrash/configInvalid");
        }
        return a;
    }

    public static void d() {
        c();
        if (g()) {
            a.a();
        }
    }

    public static void e() {
        m.a().a(new Runnable() { // from class: com.apm.insight.k.j.1
            @Override // java.lang.Runnable
            public final void run() {
                if (j.g()) {
                    a.a();
                }
            }
        });
    }

    public static boolean g() {
        File fileH = h();
        try {
            Map<String, String> mapC = d;
            if (mapC == null) {
                mapC = com.apm.insight.l.f.c(fileH);
            }
            d = mapC;
            if (mapC == null) {
                d = new HashMap();
                return true;
            }
            if (mapC.size() < com.apm.insight.entity.b.c()) {
                return true;
            }
            Iterator it = com.apm.insight.entity.b.d().iterator();
            while (it.hasNext()) {
                if (!d.containsKey((String) it.next())) {
                    return true;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z = false;
            for (Map.Entry<String, String> entry : d.entrySet()) {
                try {
                    if (jCurrentTimeMillis - Long.decode(entry.getValue()).longValue() > com.apm.insight.runtime.d.d(entry.getKey())) {
                        z = true;
                    }
                } catch (Throwable th) {
                    com.apm.insight.a.a(th);
                }
            }
            if (z) {
                com.apm.insight.a.a("config should be updated");
            } else {
                com.apm.insight.a.a("config should not be updated");
            }
            return z;
        } catch (Throwable th2) {
            Log.e("npth", "err", th2);
            return true;
        }
    }

    public static void a(String str) {
        if (d == null) {
            d = new HashMap();
        }
        d.put(str, String.valueOf(System.currentTimeMillis()));
    }
}
