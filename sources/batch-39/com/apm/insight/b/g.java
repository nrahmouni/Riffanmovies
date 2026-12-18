package com.apm.insight.b;

import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.work.impl.Scheduler;
import com.apm.insight.runtime.p;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: LooperDispatchMonitor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class g {
    private static int r = 2;
    private c a;
    private int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f30c;
    private int d;
    private int e;
    private f f;
    private long g;
    private long h;
    private int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f31j;
    private String k;
    private String l;
    private com.apm.insight.b.e m;
    private volatile boolean n;
    private boolean o;
    private final p p;
    private volatile boolean q;
    private Runnable s;

    /* JADX INFO: compiled from: LooperDispatchMonitor.java */
    public static class b {
        public a a;
        private int b;

        public final void a(a aVar) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: LooperDispatchMonitor.java */
    public interface c {
    }

    /* JADX INFO: compiled from: LooperDispatchMonitor.java */
    public static class d {
    }

    /* JADX INFO: compiled from: LooperDispatchMonitor.java */
    public static class e {
        public long a;
        public long b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f34c;
        public int d;
        public int e;
        public long f;
        public long g;
        public String h;
        public String i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f35j;
        private d k;

        public final void b() {
            this.d = -1;
            this.e = -1;
            this.f = -1L;
            this.h = null;
            this.f35j = null;
            this.k = null;
            this.i = null;
        }

        public final JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("msg", g.a(this.h));
                jSONObject.put("cpuDuration", this.g);
                jSONObject.put("duration", this.f);
                jSONObject.put("type", this.d);
                jSONObject.put("count", this.e);
                jSONObject.put("messageCount", this.e);
                jSONObject.put("lastDuration", this.b - this.f34c);
                jSONObject.put("start", this.a);
                jSONObject.put("end", this.b);
                jSONObject.put("block_uuid", (Object) null);
                jSONObject.put("sblock_uuid", (Object) null);
                jSONObject.put("belong_frame", false);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            return jSONObject;
        }
    }

    public g() {
        this((byte) 0);
    }

    public static /* synthetic */ b c() {
        return null;
    }

    public static /* synthetic */ p e() {
        return null;
    }

    /* JADX INFO: compiled from: LooperDispatchMonitor.java */
    public static class a {
        public long a;
        public long b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f33c;
        public boolean d;
        public int e;
        public StackTraceElement[] f;

        private a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    /* JADX INFO: compiled from: LooperDispatchMonitor.java */
    public static class f {
        private int a;
        private int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private e f36c;
        private List<e> d = new ArrayList();

        public final e a(int i) {
            e eVar = this.f36c;
            if (eVar != null) {
                eVar.d = i;
                this.f36c = null;
                return eVar;
            }
            e eVar2 = new e();
            eVar2.d = i;
            return eVar2;
        }

        public f(int i) {
            this.a = i;
        }

        public final void a(e eVar) {
            int size = this.d.size();
            int i = this.a;
            if (size < i) {
                this.d.add(eVar);
                this.b = this.d.size();
                return;
            }
            int i2 = this.b % i;
            this.b = i2;
            e eVar2 = this.d.set(i2, eVar);
            eVar2.b();
            this.f36c = eVar2;
            this.b++;
        }

        public final List<e> a() {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            if (this.d.size() == this.a) {
                for (int i2 = this.b; i2 < this.d.size(); i2++) {
                    arrayList.add(this.d.get(i2));
                }
                while (i < this.b - 1) {
                    arrayList.add(this.d.get(i));
                    i++;
                }
            } else {
                while (i < this.d.size()) {
                    arrayList.add(this.d.get(i));
                    i++;
                }
            }
            return arrayList;
        }
    }

    private g(byte b2) {
        this.b = 0;
        this.f30c = 0;
        this.d = 100;
        this.e = Scheduler.MAX_GREEDY_SCHEDULER_LIMIT;
        this.g = -1L;
        this.h = -1L;
        this.i = -1;
        this.f31j = -1L;
        this.n = false;
        this.o = false;
        this.q = false;
        this.s = new Runnable() { // from class: com.apm.insight.b.g.2
            private long b;
            private long a = 0L;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f32c = -1;
            private int d = 0;
            private int e = 0;

            @Override // java.lang.Runnable
            public final void run() {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (g.c().a == null) {
                    a aVar = new a((byte) 0);
                    if (this.f32c == g.this.f30c) {
                        this.d++;
                    } else {
                        this.d = 0;
                        this.e = 0;
                        this.b = jUptimeMillis;
                    }
                    this.f32c = g.this.f30c;
                    int i = this.d;
                    if (i > 0 && i - this.e >= g.r && this.a != 0 && jUptimeMillis - this.b > 700 && g.this.q) {
                        aVar.f = Looper.getMainLooper().getThread().getStackTrace();
                        this.e = this.d;
                    }
                    aVar.d = g.this.q;
                    aVar.f33c = (jUptimeMillis - this.a) - 300;
                    aVar.a = jUptimeMillis;
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    this.a = jUptimeMillis2;
                    aVar.b = jUptimeMillis2 - jUptimeMillis;
                    aVar.e = g.this.f30c;
                    g.e().a(g.this.s, 300L);
                    g.c().a(aVar);
                    return;
                }
                throw null;
            }
        };
        this.a = new c() { // from class: com.apm.insight.b.g.1
        };
        this.p = null;
    }

    public static /* synthetic */ int d(g gVar) {
        int i = gVar.b;
        gVar.b = i + 1;
        return i;
    }

    public final JSONArray b() {
        JSONArray jSONArray = new JSONArray();
        try {
            int i = 0;
            for (e eVar : this.f.a()) {
                if (eVar != null) {
                    i++;
                    jSONArray.put(eVar.a().put("id", i));
                }
            }
        } catch (Throwable unused) {
        }
        return jSONArray;
    }

    public final void a() {
        if (this.n) {
            return;
        }
        this.n = true;
        this.d = 100;
        this.e = 300;
        this.f = new f(100);
        this.m = new com.apm.insight.b.e() { // from class: com.apm.insight.b.g.3
            @Override // com.apm.insight.b.e
            public final boolean a() {
                return true;
            }

            @Override // com.apm.insight.b.e
            public final void a(String str) {
                g.this.q = true;
                g.this.l = str;
                super.a(str);
                g.a(g.this, true, com.apm.insight.b.e.a);
            }

            @Override // com.apm.insight.b.e
            public final void b(String str) {
                super.b(str);
                g.d(g.this);
                g.a(g.this, false, com.apm.insight.b.e.a);
                g gVar = g.this;
                gVar.k = gVar.l;
                g.this.l = "no message running";
                g.this.q = false;
            }
        };
        h.a();
        h.a(this.m);
        j.a(j.a());
    }

    private void a(int i, long j2, String str) {
        a(i, j2, str, true);
    }

    private void a(int i, long j2, String str, boolean z) {
        this.o = true;
        e eVarA = this.f.a(i);
        eVarA.f = j2 - this.g;
        if (z) {
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            eVarA.g = jCurrentThreadTimeMillis - this.f31j;
            this.f31j = jCurrentThreadTimeMillis;
        } else {
            eVarA.g = -1L;
        }
        eVarA.e = this.b;
        eVarA.h = str;
        eVarA.i = this.k;
        eVarA.a = this.g;
        eVarA.b = j2;
        eVarA.f34c = this.h;
        this.f.a(eVarA);
        this.b = 0;
        this.g = j2;
    }

    public final e a(long j2) {
        e eVar = new e();
        eVar.h = this.l;
        eVar.i = this.k;
        eVar.f = j2 - this.h;
        eVar.g = 0 - this.f31j;
        eVar.e = this.b;
        return eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.String] */
    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "unknown message";
        }
        try {
            String[] strArrSplit = str.split(":");
            String str2 = strArrSplit.length == 2 ? strArrSplit[1] : "";
            ?? Contains = str.contains("{");
            try {
                if (Contains == 0 || !str.contains("}")) {
                    Contains = str;
                } else {
                    String str3 = str.split("\\{")[0];
                    str = str3 + str.split("\\}")[1];
                    Contains = str3;
                }
                if (str.contains("@")) {
                    String[] strArrSplit2 = str.split("@");
                    if (strArrSplit2.length > 1) {
                        str = strArrSplit2[0];
                    }
                }
                if (str.contains("(") && str.contains(")") && !str.endsWith(" null")) {
                    String[] strArrSplit3 = str.split("\\(");
                    if (strArrSplit3.length > 1) {
                        str = strArrSplit3[1];
                    }
                    str = str.replace(")", "");
                }
                if (str.startsWith(" ")) {
                    str = str.replace(" ", "");
                }
                return str + str2;
            } catch (Throwable unused) {
                return Contains;
            }
        } catch (Throwable unused2) {
            return str;
        }
    }

    public static /* synthetic */ void a(g gVar, boolean z, long j2) {
        int i = gVar.f30c + 1;
        gVar.f30c = i;
        gVar.f30c = i & 65535;
        gVar.o = false;
        if (gVar.g < 0) {
            gVar.g = j2;
        }
        if (gVar.h < 0) {
            gVar.h = j2;
        }
        if (gVar.i < 0) {
            gVar.i = Process.myTid();
            gVar.f31j = SystemClock.currentThreadTimeMillis();
        }
        long j3 = j2 - gVar.g;
        int i2 = gVar.e;
        if (j3 > i2) {
            long j4 = gVar.h;
            if (j2 - j4 <= i2) {
                gVar.a(9, j2, gVar.l);
            } else if (z) {
                if (gVar.b == 0) {
                    gVar.a(1, j2, "no message running");
                } else {
                    gVar.a(9, j4, gVar.k);
                    gVar.a(1, j2, "no message running", false);
                }
            } else if (gVar.b == 0) {
                gVar.a(8, j2, gVar.l, true);
            } else {
                gVar.a(9, j4, gVar.k, false);
                gVar.a(8, j2, gVar.l, true);
            }
        }
        gVar.h = j2;
    }
}
