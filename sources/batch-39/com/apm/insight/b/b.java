package com.apm.insight.b;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.Npth;
import com.apm.insight.entity.Header;
import com.apm.insight.l.m;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.l;
import com.apm.insight.runtime.n;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ANRManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class b {
    private static volatile boolean z = true;
    private c a;
    private final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f25c;
    private JSONObject g;
    private JSONObject h;
    private JSONArray m;
    private JSONObject n;
    private JSONArray q;
    private JSONArray r;
    private JSONObject s;
    private boolean t;
    private volatile boolean v;
    private long d = -1L;
    private File e = null;
    private boolean f = true;
    private String i = "unknown";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f26j = "unknown";
    private String k = "unknown";
    private String l = "npth_inner_default";
    private int o = 0;
    private long p = -1L;
    private final Object u = new Object();
    private long w = -1L;
    private long x = 0L;
    private final Runnable y = new Runnable() { // from class: com.apm.insight.b.b.1
        @Override // java.lang.Runnable
        public final void run() {
            try {
                b.this.g();
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
        }
    };
    private int A = 0;
    private List<Pattern> B = null;
    private Pattern C = null;
    private File D = null;

    private static String a(float f) {
        if (f <= 0.0f) {
            return "0%";
        }
        if (f <= 0.1f) {
            return "0% - 10%";
        }
        if (f <= 0.3f) {
            return "10% - 30%";
        }
        if (f <= 0.6f) {
            return "30% - 60%";
        }
        return f <= 0.9f ? "60% - 90%" : "90% - 100%";
    }

    public final void b() {
        if (this.f25c) {
            this.f25c = false;
            c cVar = this.a;
            if (cVar != null) {
                cVar.b();
            }
            this.a = null;
        }
    }

    public final void c() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.a();
        }
    }

    private File i() {
        if (this.D == null) {
            this.D = new File(this.b.getFilesDir(), "has_anr_signal_" + com.apm.insight.l.a.c(this.b).replaceAll(":", "_"));
        }
        return this.D;
    }

    public final void a() {
        if (this.f25c) {
            return;
        }
        this.a = new c(this);
        this.d = com.apm.insight.e.j();
        this.f25c = true;
    }

    public final void d() {
        synchronized (this.u) {
        }
        this.y.run();
    }

    public final boolean g() {
        String str;
        String str2;
        JSONArray jSONArrayB;
        JSONArray jSONArrayA;
        JSONObject jSONObject;
        boolean z2;
        JSONObject jSONObjectA;
        boolean z3;
        String str3;
        String str4;
        JSONArray jSONArray;
        final long j2;
        JSONObject jSONObjectA2;
        JSONObject jSONObject2;
        String str5;
        boolean zB = com.apm.insight.runtime.i.a().b();
        long jUptimeMillis = SystemClock.uptimeMillis();
        a(jUptimeMillis);
        String strA = d.a(this.b);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str6 = "normal";
        TextUtils.isEmpty(strA);
        if (TextUtils.isEmpty(strA)) {
            str = "unknown";
            str2 = "unknown";
            jSONArrayB = null;
            jSONArrayA = null;
            jSONObject = null;
            z2 = false;
            jSONObjectA = null;
            z3 = false;
            str3 = "normal";
            str4 = "unknown";
            jSONArray = null;
            j2 = jCurrentTimeMillis;
            jSONObjectA2 = null;
        } else {
            synchronized (this.u) {
            }
            if (this.g == null || System.currentTimeMillis() - this.d > 20000) {
                if (this.v) {
                    this.v = false;
                    str6 = "trace_after";
                }
                b(jUptimeMillis);
            } else {
                str6 = "trace_last";
            }
            JSONObject jSONObject3 = this.g;
            String str7 = this.i;
            String str8 = this.f26j;
            String str9 = this.k;
            JSONArray jSONArray2 = this.m;
            JSONArray jSONArray3 = this.r;
            JSONArray jSONArray4 = this.q;
            JSONObject jSONObject4 = this.s;
            JSONObject jSONObject5 = this.h;
            z3 = this.t;
            long j3 = this.p;
            this.g = null;
            this.m = null;
            this.q = null;
            this.h = null;
            this.r = null;
            this.i = "unknown";
            this.f26j = "unknown";
            this.k = "unknown";
            this.o = 0;
            jSONArrayA = jSONArray4;
            str2 = str9;
            str4 = str7;
            jSONArray = jSONArray2;
            jSONObjectA = jSONObject5;
            jSONObject = jSONObject4;
            jSONArrayB = jSONArray3;
            str = str8;
            str3 = str6;
            j2 = j3;
            jSONObjectA2 = jSONObject3;
            z2 = true;
        }
        if (TextUtils.isEmpty(strA)) {
            if (this.g == null || System.currentTimeMillis() - this.d <= 20000) {
                if (this.g == null || System.currentTimeMillis() - this.d <= 2000 || !NativeImpl.h()) {
                    return false;
                }
                com.apm.insight.l.f.a(i());
                return false;
            }
            this.g = null;
            this.m = null;
            this.q = null;
            this.h = null;
            this.r = null;
            this.i = "unknown";
            this.f26j = "unknown";
            this.k = "unknown";
            this.o = 0;
            this.e = null;
            return false;
        }
        if (jSONObjectA2 == null) {
            try {
                if (jSONArrayA == null) {
                    try {
                        jSONArrayB = f.b().b();
                        jSONArrayA = j.a(jUptimeMillis);
                        jSONObject2 = jSONObjectA2;
                        jSONObjectA = f.b().a(jUptimeMillis).a();
                        JSONObject jSONObject6 = new JSONObject();
                        try {
                            com.apm.insight.l.a.a(this.b, jSONObject6);
                            jSONObject = jSONObject6;
                        } catch (Throwable unused) {
                            jSONObject = jSONObject6;
                            jSONObjectA2 = jSONObject2;
                        }
                    } catch (Throwable unused2) {
                        jSONObject2 = jSONObjectA2;
                    }
                } else {
                    jSONObject2 = jSONObjectA2;
                }
                jSONObjectA2 = d.a();
            } catch (Throwable unused3) {
            }
        }
        JSONObject jSONObject7 = jSONObjectA;
        if (jSONObjectA2 != null && jSONObjectA2.length() > 0) {
            try {
                jSONObjectA2.put("pid", Process.myPid());
                jSONObjectA2.put("package", this.b.getPackageName());
                jSONObjectA2.put("is_remote_process", 0);
                jSONObjectA2.put("is_new_stack", 10);
                com.apm.insight.entity.a aVar = new com.apm.insight.entity.a(new JSONObject());
                String str10 = str2;
                aVar.a("data", jSONObjectA2.toString());
                JSONObject jSONObject8 = jSONObjectA2;
                aVar.a("is_anr", 1);
                aVar.a("anrType", str3);
                if (com.apm.insight.e.x()) {
                    aVar.a("history_message", jSONArrayB);
                    aVar.a("current_message", jSONObject7);
                    aVar.a("pending_messages", jSONArrayA);
                }
                aVar.a("anr_time", Long.valueOf(System.currentTimeMillis()));
                aVar.a("crash_time", Long.valueOf(j2));
                com.apm.insight.c.a.b();
                aVar.c(jSONObject);
                aVar.a("anr_info", strA);
                if (jSONArray != null) {
                    aVar.a("dump_trace", jSONArray);
                }
                JSONObject jSONObject9 = this.n;
                aVar.a("all_thread_stacks", (jSONObject9 == null || jSONObject9.length() == 0) ? m.b(null) : this.n);
                com.apm.insight.runtime.a.f fVarA = com.apm.insight.runtime.a.f.a();
                CrashType crashType = CrashType.ANR;
                com.apm.insight.entity.a aVarA = fVarA.a(crashType, aVar);
                aVarA.a("is_background", Boolean.valueOf(z3));
                aVarA.a("logcat", com.apm.insight.runtime.h.a(com.apm.insight.e.f()));
                aVarA.a("has_dump", "true");
                aVarA.a("crash_uuid", com.apm.insight.e.a(j2, crashType, false, false));
                JSONObject jSONObjectOptJSONObject = aVarA.c().optJSONObject("filters");
                JSONObject jSONObjectC = aVarA.c();
                com.apm.insight.entity.d.b(jSONObjectC);
                try {
                    if (jSONObjectOptJSONObject == null) {
                        try {
                            jSONObjectC = new JSONObject();
                            aVarA.a("filters", jSONObjectC);
                        } catch (Throwable unused4) {
                            jSONObjectC = jSONObjectOptJSONObject;
                        }
                    } else {
                        jSONObjectC = jSONObjectOptJSONObject;
                    }
                    jSONObjectC.put("anrType", str3);
                    jSONObjectC.put("max_utm_thread", str4);
                    jSONObjectC.put("max_stm_thread", str);
                    jSONObjectC.put("max_utm_stm_thread", str10);
                    jSONObjectC.put("max_utm_thread_version", this.l);
                    long j4 = j2 - com.apm.insight.e.j();
                    if (j4 < 30000) {
                        str5 = "0 - 30s";
                    } else if (j4 < 60000) {
                        str5 = "30s - 1min";
                    } else if (j4 < 120000) {
                        str5 = "1min - 2min";
                    } else if (j4 < 300000) {
                        str5 = "2min - 5min";
                    } else if (j4 < 600000) {
                        str5 = "5min - 10min";
                    } else if (j4 < 1800000) {
                        str5 = "10min - 30min";
                    } else {
                        str5 = j4 < 3600000 ? "30min - 1h" : "1h - ";
                    }
                    jSONObjectC.put("crash_length", str5);
                    jSONObjectC.put("disable_looper_monitor", String.valueOf(com.apm.insight.runtime.a.c()));
                    jSONObjectC.put("npth_force_apm_crash", String.valueOf(com.apm.insight.c.a.b()));
                    jSONObjectC.put("sdk_version", "2007-20250613121539");
                    jSONObjectC.put("has_logcat", String.valueOf(aVarA.a()));
                    jSONObjectC.put("memory_leak", String.valueOf(com.apm.insight.entity.a.a(com.apm.insight.e.f())));
                    jSONObjectC.put("fd_leak", String.valueOf(com.apm.insight.entity.a.b(com.apm.insight.e.f())));
                    jSONObjectC.put("threads_leak", String.valueOf(com.apm.insight.entity.a.c(com.apm.insight.e.f())));
                    jSONObjectC.put("is_64_devices", String.valueOf(Header.a()));
                    jSONObjectC.put("is_64_runtime", String.valueOf(NativeImpl.f()));
                    jSONObjectC.put("is_x86_devices", String.valueOf(Header.b()));
                    jSONObjectC.put("has_meminfo_file", String.valueOf(com.apm.insight.l.j.d(com.apm.insight.e.f()).exists()));
                    jSONObjectC.put("is_root", com.apm.insight.nativecrash.a.k() ? "true" : "false");
                    jSONObjectC.put("anr_normal_trace", String.valueOf(!this.v));
                    jSONObjectC.put("anr_no_run", String.valueOf(zB));
                    jSONObjectC.put("crash_after_crash", Npth.hasCrash() ? "true" : "false");
                    jSONObjectC.put("from_file", String.valueOf(d.b()));
                    jSONObjectC.put("has_dump", "true");
                    jSONObjectC.put("from_kill", "false");
                    jSONObjectC.put("last_resume_activity", com.apm.insight.runtime.a.b.d().h());
                    int i = this.o;
                    if (i > 0) {
                        jSONObjectC.put("may_have_stack_overflow", String.valueOf(i));
                    }
                    try {
                        a(strA, jSONObjectC);
                    } catch (Throwable th) {
                        com.apm.insight.c.a();
                        com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                    }
                } catch (Throwable unused5) {
                    jSONObjectOptJSONObject = jSONObjectC;
                    jSONObjectC = jSONObjectOptJSONObject;
                }
                com.apm.insight.a.a.a();
                CrashType crashType2 = CrashType.LAUNCH;
                com.apm.insight.e.e();
                try {
                    if (com.apm.insight.a.e().length() > 1024) {
                        aVarA.a("has_system_traces", "true");
                    }
                } catch (Throwable unused6) {
                }
                try {
                    JSONArray jSONArrayA2 = com.apm.insight.nativecrash.b.a(com.apm.insight.l.j.e(com.apm.insight.e.f()), com.apm.insight.l.j.f(com.apm.insight.e.f()));
                    jSONObjectC.put("leak_threads_count", String.valueOf(jSONArrayA2.length()));
                    if (jSONArrayA2.length() > 0) {
                        com.apm.insight.l.f.a(com.apm.insight.l.j.g(com.apm.insight.e.f()), jSONArrayA2);
                    }
                } catch (Throwable unused7) {
                }
                String strOptString = jSONObject8.optString("mainStackFromTrace");
                JSONArray jSONArrayA3 = com.apm.insight.entity.b.a(strOptString);
                com.apm.insight.entity.b.a(aVarA.c(), jSONArrayA3, new com.apm.insight.entity.b.a() { // from class: com.apm.insight.b.b.2
                    public final void a(JSONObject jSONObject10) {
                        com.apm.insight.k.d.a().a(jSONObject10, j2, b.this.f);
                    }
                });
                b(strOptString, jSONArrayA3);
            } catch (Throwable th2) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th2, "NPTH_CATCH");
            }
        }
        return z2;
    }

    public b(Context context) {
        this.b = context;
    }

    private JSONObject c(@NonNull JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArrayB = com.apm.insight.a.b(jSONArray);
        if (jSONArrayB.length() != jSONArray.length()) {
            this.o++;
        }
        try {
            jSONObject.put("thread_number", 1);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < jSONArrayB.length(); i++) {
                sb.append(jSONArrayB.getString(i));
                sb.append('\n');
            }
            jSONObject.put("mainStackFromTrace", sb.toString());
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private static boolean h() {
        boolean z2 = !com.apm.insight.l.a.a();
        if (z2 && com.apm.insight.runtime.a.b.d().e() <= 2000) {
            return false;
        }
        return z2;
    }

    public final void e() {
        if (NativeImpl.h()) {
            try {
                com.apm.insight.l.f.a(i(), String.valueOf(this.A + 1), false);
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
        }
        this.w = SystemClock.uptimeMillis();
        this.v = true;
    }

    public final void f() {
        File fileI = i();
        try {
            int iIntValue = Integer.decode(com.apm.insight.l.f.a(fileI.getAbsolutePath(), "\n")).intValue();
            this.A = iIntValue;
            if (iIntValue >= 2) {
                NativeImpl.a(false);
            } else {
                NativeImpl.a(true);
            }
        } catch (IOException unused) {
            NativeImpl.a(true);
        } catch (Throwable unused2) {
            com.apm.insight.l.f.a(fileI);
        }
    }

    private boolean a(long j2) {
        if (this.v) {
            this.v = false;
            b(j2);
        }
        return false;
    }

    private void b(long j2) {
        if (this.x != this.w) {
            try {
                this.p = System.currentTimeMillis();
                if (com.apm.insight.e.x()) {
                    this.r = f.b().b();
                    this.q = j.a(j2);
                    this.h = f.b().a(j2).a();
                }
                JSONObject jSONObject = new JSONObject();
                this.s = jSONObject;
                com.apm.insight.l.a.a(this.b, jSONObject);
                this.t = h();
                this.f = !Npth.hasCrash();
            } catch (Throwable unused) {
            }
            try {
                this.d = this.p;
                String strB = com.apm.insight.l.j.b();
                File file = new File(new File(com.apm.insight.l.j.f(this.b), strB), "trace_" + com.apm.insight.l.a.c(this.b).replace(':', '_') + ".txt");
                file.getParentFile().mkdirs();
                com.apm.insight.l.f.a(file, com.apm.insight.l.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);
                n.a("anr_trace", strB);
                NativeImpl.i(file.getAbsolutePath());
                try {
                    JSONArray jSONArrayA = com.apm.insight.l.f.a(file.getAbsolutePath());
                    this.m = jSONArrayA;
                    a(jSONArrayA);
                } catch (IOException unused2) {
                } catch (Throwable th) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                }
                if (this.g == null) {
                    this.g = d.a();
                }
            } catch (Throwable th2) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th2, "NPTH_CATCH");
            }
            com.apm.insight.a.d();
        } else {
            try {
                this.d = this.p;
                String strB2 = com.apm.insight.l.j.b();
                File file2 = new File(new File(com.apm.insight.l.j.f(this.b), strB2), "trace" + com.apm.insight.l.a.c(this.b).replace(':', '_') + ".txt");
                file2.getParentFile().mkdirs();
                com.apm.insight.l.f.a(file2, com.apm.insight.l.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);
                n.a("anr_trace", strB2);
                NativeImpl.i(file2.getAbsolutePath());
                try {
                    JSONArray jSONArrayA2 = com.apm.insight.l.f.a(file2.getAbsolutePath());
                    this.m = jSONArrayA2;
                    a(jSONArrayA2);
                } catch (IOException unused3) {
                } catch (Throwable th3) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th3, "NPTH_CATCH");
                }
                if (this.g == null) {
                    this.g = d.a();
                }
            } catch (Throwable th4) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th4, "NPTH_CATCH");
            }
        }
        long j3 = this.w;
        this.x = j3;
        this.w = -1L;
        if (j3 == -1) {
            this.x = (-1) - 1;
        }
    }

    private void a(JSONArray jSONArray) {
        int[] iArrB;
        int[] iArrB2;
        if (jSONArray == null) {
            return;
        }
        this.g = null;
        this.n = null;
        this.o = 0;
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        JSONArray jSONArray4 = new JSONArray();
        this.i = "unknown";
        this.f26j = "unknown";
        this.k = "unknown";
        int[] iArr = {0, 0, 0};
        JSONArray jSONArray5 = jSONArray4;
        String strTrim = null;
        boolean z2 = false;
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i);
            if (TextUtils.isEmpty(strOptString)) {
                if (jSONArray5.length() > 0 && !TextUtils.isEmpty(strTrim)) {
                    if (this.g == null && "main".equals(strTrim)) {
                        this.g = c(jSONArray5);
                    } else {
                        jSONArray2.put(a(strTrim, jSONArray5));
                    }
                    try {
                        if (!"main".equals(strTrim)) {
                            strTrim = strTrim.substring(0, strTrim.indexOf(40)).trim();
                        }
                    } catch (Throwable unused) {
                    }
                    String str = strTrim;
                    if (!a(str)) {
                        try {
                            iArrB2 = b(jSONArray5);
                        } catch (IllegalArgumentException e) {
                            com.apm.insight.c.a();
                            com.apm.insight.runtime.j.a(e, "NPTH_CATCH");
                            iArrB2 = null;
                        } catch (Throwable unused2) {
                            iArrB2 = null;
                        }
                        if (iArrB2 != null) {
                            int i2 = iArrB2[0];
                            if (i2 > iArr[0]) {
                                iArr[0] = i2;
                                this.i = str;
                            }
                            int i3 = iArrB2[1];
                            if (i3 > iArr[1]) {
                                iArr[1] = i3;
                                this.f26j = str;
                            }
                            int i4 = iArrB2[2];
                            if (i4 > iArr[2]) {
                                iArr[2] = i4;
                                this.k = str;
                            }
                        }
                    }
                }
                if (jSONArray5.length() > 0) {
                    jSONArray5 = new JSONArray();
                }
                strTrim = null;
            } else if (!z2) {
                if (strOptString.startsWith("DALVIK THREADS") || strOptString.startsWith("suspend") || strOptString.startsWith("\"")) {
                    z2 = true;
                }
                jSONArray3.put(strOptString);
            } else if (z2) {
                if (strOptString.contains(" prio=")) {
                    if (jSONArray5.length() > 0 && !TextUtils.isEmpty(strTrim)) {
                        if (this.g == null && "main".equals(strTrim)) {
                            this.g = c(jSONArray5);
                        } else {
                            jSONArray2.put(a(strTrim, jSONArray5));
                        }
                        try {
                            if (!"main".equals(strTrim)) {
                                strTrim = strTrim.substring(0, strTrim.indexOf(40)).trim();
                            }
                        } catch (Throwable unused3) {
                        }
                        String str2 = strTrim;
                        if (!a(str2)) {
                            try {
                                iArrB = b(jSONArray5);
                            } catch (IllegalArgumentException e2) {
                                com.apm.insight.c.a();
                                com.apm.insight.runtime.j.a(e2, "NPTH_CATCH");
                                iArrB = null;
                            } catch (Throwable unused4) {
                                iArrB = null;
                            }
                            if (iArrB != null) {
                                int i5 = iArrB[0];
                                if (i5 > iArr[0]) {
                                    iArr[0] = i5;
                                    this.i = str2;
                                }
                                int i6 = iArrB[1];
                                if (i6 > iArr[1]) {
                                    iArr[1] = i6;
                                    this.f26j = str2;
                                }
                                int i7 = iArrB[2];
                                if (i7 > iArr[2]) {
                                    iArr[2] = i7;
                                    this.k = str2;
                                }
                            }
                        }
                    }
                    String strSubstring = strOptString.substring(1, strOptString.indexOf(34, 1));
                    strTrim = "main".equals(strSubstring) ? strSubstring : strSubstring + "  (" + strOptString.substring(strOptString.indexOf(34, 2) + 1) + " )";
                    if (jSONArray5.length() > 0) {
                        jSONArray5 = new JSONArray();
                    }
                    jSONArray5.put(strOptString);
                } else if (TextUtils.isEmpty(strTrim)) {
                    jSONArray3.put(strOptString);
                } else {
                    jSONArray5.put(strOptString);
                }
            }
        }
        if (jSONArray2.length() > 0) {
            this.m = jSONArray3;
            try {
                JSONObject jSONObject = new JSONObject();
                this.n = jSONObject;
                jSONObject.put("thread_all_count", jSONArray2.length());
                this.n.put("thread_stacks", jSONArray2);
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
    }

    @Nullable
    private int[] b(@NonNull JSONArray jSONArray) throws IllegalArgumentException {
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i);
            int iIndexOf = (strOptString == null || strOptString.isEmpty()) ? -1 : strOptString.indexOf("utm=");
            if (iIndexOf > 0) {
                if (this.C == null) {
                    this.C = Pattern.compile("[^0-9]+");
                }
                String[] strArrSplit = this.C.split(strOptString.substring(iIndexOf));
                if (strArrSplit == null || strArrSplit.length < 2) {
                    return null;
                }
                try {
                    int iIntValue = Integer.decode(strArrSplit[1]).intValue();
                    int iIntValue2 = Integer.decode(strArrSplit[2]).intValue();
                    return new int[]{iIntValue, iIntValue2, iIntValue + iIntValue2};
                } catch (Throwable unused) {
                    throw new IllegalArgumentException("Err stack line: ".concat(strOptString));
                }
            }
        }
        return null;
    }

    private static String b(float f) {
        return a(f / 100.0f);
    }

    private static void b(String str, JSONArray jSONArray) {
        for (ICrashCallback iCrashCallback : l.a().e()) {
            try {
                if (iCrashCallback instanceof com.apm.insight.b) {
                    ((com.apm.insight.b) iCrashCallback).a(CrashType.ANR, str, null, jSONArray);
                } else {
                    iCrashCallback.onCrash(CrashType.ANR, str, null);
                }
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
        }
    }

    private boolean a(String str) {
        if (this.B == null) {
            JSONArray jSONArrayB = com.apm.insight.runtime.a.b();
            if (jSONArrayB != null) {
                this.B = new LinkedList();
                this.l = jSONArrayB.optString(0);
                for (int i = 1; i < jSONArrayB.length(); i++) {
                    try {
                        this.B.add(Pattern.compile(jSONArrayB.optString(i)));
                    } catch (Throwable unused) {
                    }
                }
            }
            if (this.B == null) {
                LinkedList linkedList = new LinkedList();
                this.B = linkedList;
                linkedList.add(Pattern.compile("^main$"));
                this.B.add(Pattern.compile("^default_npth_thread$"));
                this.B.add(Pattern.compile("^RenderThread$"));
                this.B.add(Pattern.compile("^Jit thread pool worker thread.*$"));
            }
        }
        Iterator<Pattern> it = this.B.iterator();
        while (it.hasNext()) {
            if (it.next().matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    private JSONObject a(String str, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArrayB = com.apm.insight.a.b(jSONArray);
        if (jSONArrayB.length() != jSONArray.length()) {
            this.o++;
        }
        try {
            jSONObject.put("thread_name", str);
            jSONObject.put("thread_stack", jSONArrayB);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0200 */
    /* JADX WARN: Code duplicated, block: B:103:0x0206 */
    /* JADX WARN: Code duplicated, block: B:105:0x020b */
    /* JADX WARN: Code duplicated, block: B:107:0x020e */
    /* JADX WARN: Code duplicated, block: B:109:0x0211 */
    /* JADX WARN: Code duplicated, block: B:111:0x0214 */
    /* JADX WARN: Code duplicated, block: B:114:0x021b */
    /* JADX WARN: Code duplicated, block: B:115:0x0220 */
    /* JADX WARN: Code duplicated, block: B:116:0x0225 */
    /* JADX WARN: Code duplicated, block: B:117:0x022a */
    /* JADX WARN: Code duplicated, block: B:118:0x0230 */
    /* JADX WARN: Code duplicated, block: B:120:0x0240 */
    /* JADX WARN: Code duplicated, block: B:121:0x0244 */
    /* JADX WARN: Code duplicated, block: B:123:0x024c */
    /* JADX WARN: Code duplicated, block: B:124:0x024e */
    /* JADX WARN: Code duplicated, block: B:126:0x0258 */
    /* JADX WARN: Code duplicated, block: B:127:0x025c */
    /* JADX WARN: Code duplicated, block: B:129:0x0266 */
    /* JADX WARN: Code duplicated, block: B:130:0x026a */
    /* JADX WARN: Code duplicated, block: B:132:0x0272 */
    /* JADX WARN: Code duplicated, block: B:133:0x0276 */
    /* JADX WARN: Code duplicated, block: B:135:0x027e */
    /* JADX WARN: Code duplicated, block: B:136:0x0282 */
    /* JADX WARN: Code duplicated, block: B:138:0x0287 */
    /* JADX WARN: Code duplicated, block: B:141:0x02a8 */
    /* JADX WARN: Code duplicated, block: B:142:0x02ab */
    /* JADX WARN: Code duplicated, block: B:148:0x02d6 */
    /* JADX WARN: Code duplicated, block: B:152:0x02dd */
    /* JADX WARN: Code duplicated, block: B:185:0x0396 */
    /* JADX WARN: Code duplicated, block: B:187:0x03a8 */
    /* JADX WARN: Code duplicated, block: B:190:0x03ac */
    /* JADX WARN: Code duplicated, block: B:192:0x03bd */
    /* JADX WARN: Code duplicated, block: B:199:0x03f5 */
    /* JADX WARN: Code duplicated, block: B:208:0x0452 */
    /* JADX WARN: Code duplicated, block: B:209:0x0456 */
    /* JADX WARN: Code duplicated, block: B:212:0x046d */
    /* JADX WARN: Code duplicated, block: B:213:0x0471 */
    /* JADX WARN: Code duplicated, block: B:216:0x0488 */
    /* JADX WARN: Code duplicated, block: B:218:0x048c */
    /* JADX WARN: Code duplicated, block: B:234:0x0429 */
    /* JADX WARN: Code duplicated, block: B:236:0x040c */
    /* JADX WARN: Code duplicated, block: B:238:0x03bd */
    /* JADX WARN: Code duplicated, block: B:239:0x02e5 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v12 */
    /* JADX WARN: Type inference failed for: r20v13 */
    /* JADX WARN: Type inference failed for: r20v14 */
    /* JADX WARN: Type inference failed for: r20v15 */
    /* JADX WARN: Type inference failed for: r20v16 */
    /* JADX WARN: Type inference failed for: r20v17 */
    /* JADX WARN: Type inference failed for: r20v18 */
    /* JADX WARN: Type inference failed for: r20v19 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v23 */
    /* JADX WARN: Type inference failed for: r20v28 */
    /* JADX WARN: Type inference failed for: r20v29 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v30 */
    /* JADX WARN: Type inference failed for: r20v31 */
    /* JADX WARN: Type inference failed for: r20v32 */
    /* JADX WARN: Type inference failed for: r20v33 */
    /* JADX WARN: Type inference failed for: r20v34 */
    /* JADX WARN: Type inference failed for: r20v35 */
    /* JADX WARN: Type inference failed for: r20v36 */
    /* JADX WARN: Type inference failed for: r20v37 */
    /* JADX WARN: Type inference failed for: r20v38 */
    /* JADX WARN: Type inference failed for: r20v39 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v40 */
    /* JADX WARN: Type inference failed for: r20v41 */
    /* JADX WARN: Type inference failed for: r20v42 */
    /* JADX WARN: Type inference failed for: r20v43 */
    /* JADX WARN: Type inference failed for: r20v44 */
    /* JADX WARN: Type inference failed for: r20v45 */
    /* JADX WARN: Type inference failed for: r20v46 */
    /* JADX WARN: Type inference failed for: r20v47 */
    /* JADX WARN: Type inference failed for: r20v48 */
    /* JADX WARN: Type inference failed for: r20v49 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v50 */
    /* JADX WARN: Type inference failed for: r20v51 */
    /* JADX WARN: Type inference failed for: r20v52 */
    /* JADX WARN: Type inference failed for: r20v53 */
    /* JADX WARN: Type inference failed for: r20v54 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r6v27, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v29, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v31, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v33, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v35, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v42, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v49, types: [java.lang.String] */
    private void a(String str, JSONObject jSONObject) throws JSONException {
        HashMap map;
        HashMap map2;
        String str2;
        char c2;
        ?? r20;
        char c3;
        char c4;
        ?? r21;
        ?? r22;
        boolean z2;
        String str3;
        String strTrim;
        String[] strArrSplit;
        int i;
        String string;
        HashMap map3;
        int i2;
        char c6;
        ?? r10;
        String str4;
        char c7;
        char c8;
        char c9;
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        ?? r23;
        ?? r24;
        float fFloatValue;
        String str5;
        char c16;
        ?? r25;
        SystemClock.uptimeMillis();
        String[] strArrSplit2 = str.split("\n");
        float[] fArr = {-1.0f, -1.0f, -1.0f};
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        HashMap map6 = new HashMap();
        HashMap map7 = new HashMap();
        HashMap map8 = new HashMap();
        int length = strArrSplit2.length;
        String str6 = "unknown";
        String strTrim2 = "unknown";
        String str7 = strTrim2;
        int i3 = 0;
        char c17 = 0;
        boolean z3 = false;
        while (true) {
            if (i3 >= length) {
                map5 = map5;
                map = map6;
                map2 = map7;
                map8 = map8;
                break;
            }
            String strTrim3 = strArrSplit2[i3];
            if (!TextUtils.isEmpty(strTrim3)) {
                if (c17 == 0) {
                    map5 = map5;
                    map = map6;
                    map2 = map7;
                    map8 = map8;
                    str2 = str6;
                    c3 = c17;
                    c2 = 3;
                    String strTrim4 = strTrim3.trim();
                    r22 = r20;
                    if (strTrim4.startsWith("tag:")) {
                        strTrim2 = strTrim4.replace("tag:", "").trim();
                        c4 = 4;
                        c17 = 1;
                        r20 = r20;
                    } else {
                        c17 = c3;
                        r21 = r22;
                        c4 = 4;
                        r20 = r21;
                    }
                } else if (c17 == 1) {
                    map5 = map5;
                    map = map6;
                    map2 = map7;
                    map8 = map8;
                    str2 = str6;
                    c3 = c17;
                    strTrim3 = strTrim3.trim();
                    String lowerCase = strTrim3.toLowerCase();
                    if (lowerCase.startsWith("shortmsg")) {
                        strTrim3.substring(strTrim3.indexOf(58));
                        z2 = false;
                    } else {
                        if (lowerCase.startsWith("reason:")) {
                            strTrim3.substring(strTrim3.indexOf(58));
                            z2 = true;
                        } else {
                            c2 = 3;
                            r22 = r20;
                            if (lowerCase.contains("appfreeze")) {
                                c17 = '\n';
                                str7 = "AppFreeze";
                                r21 = r20;
                            } else {
                                c17 = c3;
                                r21 = r22;
                            }
                        }
                        c4 = 4;
                        r20 = r21;
                    }
                    if (lowerCase.contains("input dispatch")) {
                        str3 = "Input dispatching timed out";
                        str7 = str3;
                    } else if (lowerCase.contains("broadcast of intent")) {
                        str3 = "Broadcast of Intent";
                        str7 = str3;
                    } else if (lowerCase.contains("executing service")) {
                        if ("null".equalsIgnoreCase(strTrim2)) {
                            strTrim2 = strTrim3.substring(strTrim3.indexOf("service ") + 8).trim();
                        }
                        str7 = "executing service";
                    } else if (lowerCase.contains("service.startforeground")) {
                        str3 = "not call Service.startForeground";
                        str7 = str3;
                    } else {
                        str7 = str2;
                    }
                    if (z2) {
                        c4 = 4;
                        c2 = 3;
                        c17 = 2;
                        r20 = r20;
                    } else {
                        strTrim = strTrim3.trim();
                        if (strTrim.startsWith("Load:")) {
                            strArrSplit = strTrim.replace("Load:", "").trim().split("/");
                            c2 = 3;
                            if (3 == strArrSplit.length) {
                                for (i = 0; i < strArrSplit.length; i++) {
                                    fArr[i] = Float.valueOf(strArrSplit[i]).floatValue();
                                }
                            }
                            c17 = 3;
                            r21 = r20;
                        } else {
                            c2 = 3;
                            r22 = r20;
                            c17 = c3;
                            r21 = r22;
                        }
                        c4 = 4;
                        r20 = r21;
                    }
                } else if (c17 == 2) {
                    map5 = map5;
                    map = map6;
                    map2 = map7;
                    map8 = map8;
                    str2 = str6;
                    c3 = c17;
                    strTrim = strTrim3.trim();
                    if (strTrim.startsWith("Load:")) {
                        strArrSplit = strTrim.replace("Load:", "").trim().split("/");
                        c2 = 3;
                        if (3 == strArrSplit.length) {
                            while (i < strArrSplit.length) {
                                fArr[i] = Float.valueOf(strArrSplit[i]).floatValue();
                            }
                        }
                        c17 = 3;
                        r21 = r20;
                    } else {
                        c2 = 3;
                        r22 = r20;
                        c17 = c3;
                        r21 = r22;
                    }
                    c4 = 4;
                    r20 = r21;
                } else if (c17 != 3) {
                    map5 = map5;
                    map = map6;
                    map2 = map7;
                    map8 = map8;
                    c2 = 3;
                    str2 = str6;
                    c3 = c17;
                    r22 = r20;
                    c17 = c3;
                    r21 = r22;
                    c4 = 4;
                    r20 = r21;
                } else {
                    String[] strArrSplit3 = strTrim3.split("\\s");
                    str2 = str6;
                    c3 = c17;
                    if (strArrSplit3.length >= 2) {
                        if ("CPU".equalsIgnoreCase(strArrSplit3[0]) && "usage".equalsIgnoreCase(strArrSplit3[1])) {
                            if (strTrim3.contains("ago")) {
                                z3 = true;
                            }
                            if (map4.isEmpty() && map5.isEmpty() && map6.isEmpty() && map8.isEmpty() && map7.isEmpty()) {
                                map5 = map5;
                                map = map6;
                                map2 = map7;
                                map8 = map8;
                                c17 = c3;
                                c4 = 4;
                                c2 = 3;
                                r20 = r20;
                            }
                        } else if (map4.isEmpty() || map5.isEmpty() || map6.isEmpty() || map8.isEmpty() || map7.isEmpty()) {
                            if (map4.isEmpty() && strArrSplit3[1].equalsIgnoreCase("TOTAL:")) {
                                string = "";
                                map3 = map4;
                                map = map6;
                            } else if (strTrim3.contains(this.b.getPackageName())) {
                                string = "";
                                int i4 = 0;
                                while (i4 < strArrSplit3.length) {
                                    String str8 = string;
                                    if (strArrSplit3[i4].contains(this.b.getPackageName())) {
                                        StringBuilder sb = new StringBuilder();
                                        String str9 = strArrSplit3[i4];
                                        sb.append(str9.substring(str9.indexOf(47) + 1, strArrSplit3[i4].length() - 1));
                                        sb.append('_');
                                        string = sb.toString();
                                    } else {
                                        string = str8;
                                    }
                                    i4++;
                                    this = this;
                                    map6 = map6;
                                }
                                map = map6;
                                map3 = map;
                            } else {
                                map = map6;
                                if (map5.isEmpty() && strTrim3.contains("system_server:")) {
                                    string = "";
                                    map3 = map5;
                                } else if (map8.isEmpty() && strTrim3.contains("kswapd")) {
                                    string = "";
                                    map3 = map8;
                                } else if (map7.isEmpty() && strTrim3.contains("dex2oat")) {
                                    string = "";
                                    map3 = map7;
                                } else {
                                    string = "";
                                    map3 = null;
                                }
                            }
                            if (map3 != null) {
                                int i5 = 0;
                                while (!strArrSplit3[i5].contains("%") && (i5 = i5 + 1) < strArrSplit3.length) {
                                }
                                try {
                                    float fFloatValue2 = Float.valueOf(strArrSplit3[i5].replace("%", "")).floatValue();
                                    map2 = map7;
                                    try {
                                        String str10 = string + "total";
                                        try {
                                            if (map3 != map4) {
                                                fFloatValue2 /= com.apm.insight.l.d.d();
                                            }
                                            map3.put(str10, Float.valueOf(fFloatValue2));
                                            while (true) {
                                                if (i2 < r10.length) {
                                                    map5 = map5;
                                                    break;
                                                }
                                                str4 = "kernel";
                                                if (c6 != 0) {
                                                    map5 = map5;
                                                    if (c6 != 1) {
                                                        c7 = 5;
                                                        c10 = c7;
                                                        c9 = c6;
                                                        if ("kernel".equalsIgnoreCase(r10[i2])) {
                                                            c8 = 2;
                                                            r10 = c7;
                                                        } else {
                                                            c12 = c10;
                                                            c11 = c9;
                                                            if ("iowait".equalsIgnoreCase(r10[i2])) {
                                                                str4 = "iowait";
                                                                c8 = 3;
                                                                r10 = c10;
                                                            } else {
                                                                c14 = c12;
                                                                c13 = c11;
                                                                if ("irq".equalsIgnoreCase(r10[i2])) {
                                                                    str4 = "irq";
                                                                    c8 = 4;
                                                                    r10 = c12;
                                                                } else {
                                                                    r25 = c14;
                                                                    c16 = c13;
                                                                    if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                                        str4 = "softirq";
                                                                        c8 = c14;
                                                                        r10 = c14;
                                                                    } else {
                                                                        r23 = r25;
                                                                        c15 = c16;
                                                                        if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                                            c8 = 6;
                                                                            str4 = "softirq";
                                                                            r10 = r25;
                                                                        } else {
                                                                            c8 = c15;
                                                                            str4 = null;
                                                                            r10 = r23;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else if (c6 != 2) {
                                                        c9 = c6 == (true ? 1 : 0) ? 1 : 0;
                                                        c10 = 5;
                                                        c12 = c10;
                                                        c11 = c9;
                                                        if ("iowait".equalsIgnoreCase(r10[i2])) {
                                                            str4 = "iowait";
                                                            c8 = 3;
                                                            r10 = c10;
                                                        } else {
                                                            c14 = c12;
                                                            c13 = c11;
                                                            if ("irq".equalsIgnoreCase(r10[i2])) {
                                                                str4 = "irq";
                                                                c8 = 4;
                                                                r10 = c12;
                                                            } else {
                                                                r25 = c14;
                                                                c16 = c13;
                                                                if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                                    str4 = "softirq";
                                                                    c8 = c14;
                                                                    r10 = c14;
                                                                } else {
                                                                    r23 = r25;
                                                                    c15 = c16;
                                                                    if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                                        c8 = 6;
                                                                        str4 = "softirq";
                                                                        r10 = r25;
                                                                    } else {
                                                                        c8 = c15;
                                                                        str4 = null;
                                                                        r10 = r23;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else if (c6 != 3) {
                                                        c11 = c6 == (true ? 1 : 0) ? 1 : 0;
                                                        c12 = 5;
                                                        c14 = c12;
                                                        c13 = c11;
                                                        if ("irq".equalsIgnoreCase(r10[i2])) {
                                                            str4 = "irq";
                                                            c8 = 4;
                                                            r10 = c12;
                                                        } else {
                                                            r25 = c14;
                                                            c16 = c13;
                                                            if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                                str4 = "softirq";
                                                                c8 = c14;
                                                                r10 = c14;
                                                            } else {
                                                                r23 = r25;
                                                                c15 = c16;
                                                                if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                                    c8 = 6;
                                                                    str4 = "softirq";
                                                                    r10 = r25;
                                                                } else {
                                                                    c8 = c15;
                                                                    str4 = null;
                                                                    r10 = r23;
                                                                }
                                                            }
                                                        }
                                                    } else if (c6 != 4) {
                                                        char c18 = c6 == (true ? 1 : 0) ? 1 : 0;
                                                        r25 = r20;
                                                        c16 = c18;
                                                        r23 = r20;
                                                        c15 = c18;
                                                        if (c6 != 5) {
                                                            c8 = c15;
                                                            str4 = null;
                                                            r10 = r23;
                                                        } else {
                                                            r23 = r25;
                                                            c15 = c16;
                                                            if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                                c8 = 6;
                                                                str4 = "softirq";
                                                                r10 = r25;
                                                            } else {
                                                                c8 = c15;
                                                                str4 = null;
                                                                r10 = r23;
                                                            }
                                                        }
                                                    } else {
                                                        c13 = c6 == (true ? 1 : 0) ? 1 : 0;
                                                        c14 = 5;
                                                        r25 = c14;
                                                        c16 = c13;
                                                        if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                            str4 = "softirq";
                                                            c8 = c14;
                                                            r10 = c14;
                                                        } else {
                                                            r23 = r25;
                                                            c15 = c16;
                                                            if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                                c8 = 6;
                                                                str4 = "softirq";
                                                                r10 = r25;
                                                            } else {
                                                                c8 = c15;
                                                                str4 = null;
                                                                r10 = r23;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    map5 = map5;
                                                    c7 = 5;
                                                    r10 = 5;
                                                    if ("user".equalsIgnoreCase(r10[i2])) {
                                                        str4 = "user";
                                                        c8 = 1;
                                                    } else {
                                                        c10 = c7;
                                                        c9 = c6;
                                                        if ("kernel".equalsIgnoreCase(r10[i2])) {
                                                            c8 = 2;
                                                            r10 = c7;
                                                        } else {
                                                            c12 = c10;
                                                            c11 = c9;
                                                            if ("iowait".equalsIgnoreCase(r10[i2])) {
                                                                str4 = "iowait";
                                                                c8 = 3;
                                                                r10 = c10;
                                                            } else {
                                                                c14 = c12;
                                                                c13 = c11;
                                                                if ("irq".equalsIgnoreCase(r10[i2])) {
                                                                    str4 = "irq";
                                                                    c8 = 4;
                                                                    r10 = c12;
                                                                } else {
                                                                    r25 = c14;
                                                                    c16 = c13;
                                                                    if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                                        str4 = "softirq";
                                                                        c8 = c14;
                                                                        r10 = c14;
                                                                    } else {
                                                                        r23 = r25;
                                                                        c15 = c16;
                                                                        if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                                            c8 = 6;
                                                                            str4 = "softirq";
                                                                            r10 = r25;
                                                                        } else {
                                                                            c8 = c15;
                                                                            str4 = null;
                                                                            r10 = r23;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                if (str4 != null) {
                                                    try {
                                                        fFloatValue = Float.valueOf(r10[i2 - 1].replace("%", "")).floatValue();
                                                        str5 = string + str4;
                                                        try {
                                                            if (map3 == map4) {
                                                                fFloatValue /= com.apm.insight.l.d.d();
                                                            }
                                                            map3.put(str5, Float.valueOf(fFloatValue));
                                                            r24 = r10;
                                                        } catch (Throwable unused) {
                                                            map3.put(string + str4, Float.valueOf(-1.0f));
                                                            r20 = r10;
                                                        }
                                                    } catch (Throwable unused2) {
                                                        r10 = r10;
                                                    }
                                                } else {
                                                    r24 = r10;
                                                }
                                                r20 = r24;
                                                if (c8 < 6) {
                                                    break;
                                                }
                                                i2 += 3;
                                                r10 = r20;
                                                map5 = map5;
                                                c6 = c8;
                                                r20 = r20;
                                            }
                                        } catch (Throwable unused3) {
                                            map3.put(string + "total", Float.valueOf(-1.0f));
                                        }
                                    } catch (Throwable unused4) {
                                        map8 = map8;
                                        map3.put(string + "total", Float.valueOf(-1.0f));
                                        i2 = i5 + 3;
                                        c6 = 0;
                                        r10 = strArrSplit3;
                                        r20 = r20;
                                        while (true) {
                                            if (i2 < r10.length) {
                                                map5 = map5;
                                                break;
                                            }
                                            str4 = "kernel";
                                            if (c6 != 0) {
                                                map5 = map5;
                                                if (c6 != 1) {
                                                    c7 = 5;
                                                    c10 = c7;
                                                    c9 = c6;
                                                    if ("kernel".equalsIgnoreCase(r10[i2])) {
                                                        c8 = 2;
                                                        r10 = c7;
                                                    } else {
                                                        c12 = c10;
                                                        c11 = c9;
                                                        if ("iowait".equalsIgnoreCase(r10[i2])) {
                                                            str4 = "iowait";
                                                            c8 = 3;
                                                            r10 = c10;
                                                        } else {
                                                            c14 = c12;
                                                            c13 = c11;
                                                            if ("irq".equalsIgnoreCase(r10[i2])) {
                                                                str4 = "irq";
                                                                c8 = 4;
                                                                r10 = c12;
                                                            } else {
                                                                r25 = c14;
                                                                c16 = c13;
                                                                if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                                    str4 = "softirq";
                                                                    c8 = c14;
                                                                    r10 = c14;
                                                                } else {
                                                                    r23 = r25;
                                                                    c15 = c16;
                                                                    if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                                        c8 = 6;
                                                                        str4 = "softirq";
                                                                        r10 = r25;
                                                                    } else {
                                                                        c8 = c15;
                                                                        str4 = null;
                                                                        r10 = r23;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else if (c6 != 2) {
                                                    c9 = c6 == (true ? 1 : 0) ? 1 : 0;
                                                    c10 = 5;
                                                    c12 = c10;
                                                    c11 = c9;
                                                    if ("iowait".equalsIgnoreCase(r10[i2])) {
                                                        str4 = "iowait";
                                                        c8 = 3;
                                                        r10 = c10;
                                                    } else {
                                                        c14 = c12;
                                                        c13 = c11;
                                                        if ("irq".equalsIgnoreCase(r10[i2])) {
                                                            str4 = "irq";
                                                            c8 = 4;
                                                            r10 = c12;
                                                        } else {
                                                            r25 = c14;
                                                            c16 = c13;
                                                            if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                                str4 = "softirq";
                                                                c8 = c14;
                                                                r10 = c14;
                                                            } else {
                                                                r23 = r25;
                                                                c15 = c16;
                                                                if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                                    c8 = 6;
                                                                    str4 = "softirq";
                                                                    r10 = r25;
                                                                } else {
                                                                    c8 = c15;
                                                                    str4 = null;
                                                                    r10 = r23;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else if (c6 != 3) {
                                                    c11 = c6 == (true ? 1 : 0) ? 1 : 0;
                                                    c12 = 5;
                                                    c14 = c12;
                                                    c13 = c11;
                                                    if ("irq".equalsIgnoreCase(r10[i2])) {
                                                        str4 = "irq";
                                                        c8 = 4;
                                                        r10 = c12;
                                                    } else {
                                                        r25 = c14;
                                                        c16 = c13;
                                                        if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                            str4 = "softirq";
                                                            c8 = c14;
                                                            r10 = c14;
                                                        } else {
                                                            r23 = r25;
                                                            c15 = c16;
                                                            if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                                c8 = 6;
                                                                str4 = "softirq";
                                                                r10 = r25;
                                                            } else {
                                                                c8 = c15;
                                                                str4 = null;
                                                                r10 = r23;
                                                            }
                                                        }
                                                    }
                                                } else if (c6 != 4) {
                                                    char c19 = c6 == (true ? 1 : 0) ? 1 : 0;
                                                    r25 = r20;
                                                    c16 = c19;
                                                    r23 = r20;
                                                    c15 = c19;
                                                    if (c6 != 5) {
                                                        c8 = c15;
                                                        str4 = null;
                                                        r10 = r23;
                                                    } else {
                                                        r23 = r25;
                                                        c15 = c16;
                                                        if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                            c8 = 6;
                                                            str4 = "softirq";
                                                            r10 = r25;
                                                        } else {
                                                            c8 = c15;
                                                            str4 = null;
                                                            r10 = r23;
                                                        }
                                                    }
                                                } else {
                                                    c13 = c6 == (true ? 1 : 0) ? 1 : 0;
                                                    c14 = 5;
                                                    r25 = c14;
                                                    c16 = c13;
                                                    if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                        str4 = "softirq";
                                                        c8 = c14;
                                                        r10 = c14;
                                                    } else {
                                                        r23 = r25;
                                                        c15 = c16;
                                                        if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                            c8 = 6;
                                                            str4 = "softirq";
                                                            r10 = r25;
                                                        } else {
                                                            c8 = c15;
                                                            str4 = null;
                                                            r10 = r23;
                                                        }
                                                    }
                                                }
                                            } else {
                                                map5 = map5;
                                                c7 = 5;
                                                r10 = 5;
                                                if ("user".equalsIgnoreCase(r10[i2])) {
                                                    str4 = "user";
                                                    c8 = 1;
                                                } else {
                                                    c10 = c7;
                                                    c9 = c6;
                                                    if ("kernel".equalsIgnoreCase(r10[i2])) {
                                                        c8 = 2;
                                                        r10 = c7;
                                                    } else {
                                                        c12 = c10;
                                                        c11 = c9;
                                                        if ("iowait".equalsIgnoreCase(r10[i2])) {
                                                            str4 = "iowait";
                                                            c8 = 3;
                                                            r10 = c10;
                                                        } else {
                                                            c14 = c12;
                                                            c13 = c11;
                                                            if ("irq".equalsIgnoreCase(r10[i2])) {
                                                                str4 = "irq";
                                                                c8 = 4;
                                                                r10 = c12;
                                                            } else {
                                                                r25 = c14;
                                                                c16 = c13;
                                                                if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                                    str4 = "softirq";
                                                                    c8 = c14;
                                                                    r10 = c14;
                                                                } else {
                                                                    r23 = r25;
                                                                    c15 = c16;
                                                                    if ("softirq".equalsIgnoreCase(r10[i2])) {
                                                                        c8 = 6;
                                                                        str4 = "softirq";
                                                                        r10 = r25;
                                                                    } else {
                                                                        c8 = c15;
                                                                        str4 = null;
                                                                        r10 = r23;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            if (str4 != null) {
                                                try {
                                                    fFloatValue = Float.valueOf(r10[i2 - 1].replace("%", "")).floatValue();
                                                    str5 = string + str4;
                                                    try {
                                                        if (map3 == map4) {
                                                            fFloatValue /= com.apm.insight.l.d.d();
                                                        }
                                                        map3.put(str5, Float.valueOf(fFloatValue));
                                                        r24 = r10;
                                                    } catch (Throwable unused5) {
                                                        map3.put(string + str4, Float.valueOf(-1.0f));
                                                        r20 = r10;
                                                    }
                                                } catch (Throwable unused6) {
                                                    r10 = r10;
                                                }
                                            } else {
                                                r24 = r10;
                                            }
                                            r20 = r24;
                                            if (c8 < 6) {
                                                break;
                                                break;
                                            }
                                            i2 += 3;
                                            r10 = r20;
                                            map5 = map5;
                                            c6 = c8;
                                            r20 = r20;
                                        }
                                        c2 = 3;
                                        r22 = r20;
                                        c17 = c3;
                                        r21 = r22;
                                        c4 = 4;
                                        r20 = r21;
                                        if (c17 < c4) {
                                            break;
                                            jSONObject.put("anr_tag", strTrim2);
                                            jSONObject.put("anr_has_ago", String.valueOf(z3));
                                            jSONObject.put("anr_reason", str7);
                                            a(map, jSONObject, "app");
                                            a(map4, jSONObject, "total");
                                            if (map5.isEmpty()) {
                                                jSONObject.put("npth_anr_systemserver_total", "not found");
                                            } else {
                                                jSONObject.put("npth_anr_systemserver_total", b(com.apm.insight.l.c.AnonymousClass1.a(map5).floatValue()));
                                            }
                                            if (map8.isEmpty()) {
                                                jSONObject.put("npth_anr_kswapd_total", "not found");
                                            } else {
                                                jSONObject.put("npth_anr_kswapd_total", b(com.apm.insight.l.c.AnonymousClass1.a(map8).floatValue()));
                                            }
                                            if (map2.isEmpty()) {
                                                jSONObject.put("npth_anr_dex2oat_total", "not found");
                                            } else {
                                                jSONObject.put("npth_anr_dex2oat_total", b(com.apm.insight.l.c.AnonymousClass1.a(map2).floatValue()));
                                            }
                                        }
                                        i3++;
                                        strArrSplit2 = strArrSplit2;
                                        length = length;
                                        str6 = str2;
                                        map6 = map;
                                        map7 = map2;
                                        map8 = map8;
                                        map5 = map5;
                                    }
                                } catch (Throwable unused7) {
                                    map2 = map7;
                                }
                                i2 = i5 + 3;
                                c6 = 0;
                                r10 = strArrSplit3;
                                r20 = r20;
                            }
                            c2 = 3;
                            r22 = r20;
                            c17 = c3;
                            r21 = r22;
                            c4 = 4;
                            r20 = r21;
                        }
                        map5 = map5;
                        map = map6;
                        map2 = map7;
                        map8 = map8;
                        c4 = 4;
                        c2 = 3;
                        c17 = 4;
                        r20 = r20;
                    } else {
                        map = map6;
                    }
                    map2 = map7;
                    map8 = map8;
                    c2 = 3;
                    r22 = r20;
                    c17 = c3;
                    r21 = r22;
                    c4 = 4;
                    r20 = r21;
                }
                if (c17 < c4) {
                    break;
                }
            } else {
                map5 = map5;
                map = map6;
                map2 = map7;
                map8 = map8;
                str2 = str6;
                c2 = 3;
            }
            i3++;
            strArrSplit2 = strArrSplit2;
            length = length;
            str6 = str2;
            map6 = map;
            map7 = map2;
            map8 = map8;
            map5 = map5;
        }
        jSONObject.put("anr_tag", strTrim2);
        jSONObject.put("anr_has_ago", String.valueOf(z3));
        jSONObject.put("anr_reason", str7);
        a(map, jSONObject, "app");
        a(map4, jSONObject, "total");
        if (map5.isEmpty()) {
            jSONObject.put("npth_anr_systemserver_total", "not found");
        } else {
            jSONObject.put("npth_anr_systemserver_total", b(com.apm.insight.l.c.AnonymousClass1.a(map5).floatValue()));
        }
        if (map8.isEmpty()) {
            jSONObject.put("npth_anr_kswapd_total", "not found");
        } else {
            jSONObject.put("npth_anr_kswapd_total", b(com.apm.insight.l.c.AnonymousClass1.a(map8).floatValue()));
        }
        if (map2.isEmpty()) {
            jSONObject.put("npth_anr_dex2oat_total", "not found");
        } else {
            jSONObject.put("npth_anr_dex2oat_total", b(com.apm.insight.l.c.AnonymousClass1.a(map2).floatValue()));
        }
    }

    private static void a(HashMap<String, Float> map, JSONObject jSONObject, String str) throws JSONException {
        String strConcat = "npth_anr_".concat(String.valueOf(str));
        if (map.isEmpty()) {
            jSONObject.put(strConcat + "_total", "not found");
            return;
        }
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = 0.0f;
        float fFloatValue4 = 0.0f;
        float fFloatValue5 = 0.0f;
        for (Map.Entry<String, Float> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key.endsWith("user")) {
                fFloatValue += entry.getValue().floatValue();
            } else if (key.endsWith("kernel")) {
                fFloatValue2 += entry.getValue().floatValue();
            } else if (key.endsWith("iowait")) {
                fFloatValue3 += entry.getValue().floatValue();
            } else if (key.endsWith("irq")) {
                fFloatValue4 += entry.getValue().floatValue();
            } else if (key.endsWith("softirq")) {
                fFloatValue5 += entry.getValue().floatValue();
            }
        }
        float f = fFloatValue + fFloatValue2 + fFloatValue3 + fFloatValue4 + fFloatValue5;
        jSONObject.put(strConcat + "_total", b(f));
        jSONObject.put(strConcat + "_kernel_user_ratio", a(fFloatValue2, f));
        jSONObject.put(strConcat + "_iowait_user_ratio", a(fFloatValue3, f));
    }

    private static String a(float f, float f2) {
        if (f2 > 0.0f) {
            return a(f / f2);
        }
        return f > 0.0f ? "100%" : "0%";
    }
}
