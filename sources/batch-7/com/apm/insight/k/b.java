package com.apm.insight.k;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.entity.Header;
import com.apm.insight.l.n;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.m;
import com.apm.insight.runtime.o;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: CrashFileCollector.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b {
    private static volatile b b;
    private Context a;
    private C0003b f;
    private HashMap<String, C0003b> g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<File> f17c = new ArrayList();
    private List<File> d = new ArrayList();
    private int e = -1;
    private volatile boolean h = false;
    private Runnable i = new Runnable() { // from class: com.apm.insight.k.b.1
        @Override // java.lang.Runnable
        public final void run() {
            b.this.f();
        }
    };
    private Runnable j = new Runnable() { // from class: com.apm.insight.k.b.2
        @Override // java.lang.Runnable
        public final void run() {
            b.this.d();
        }
    };

    private void e() {
        this.h = true;
        this.g = null;
        NativeImpl.j();
    }

    /* JADX INFO: renamed from: com.apm.insight.k.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CrashFileCollector.java */
    public static class C0003b {
        public String a;
        public a d;
        public a e;
        public List<a> b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<a> f21c = new ArrayList();
        public boolean f = false;
        public int g = 0;

        public C0003b(String str) {
            this.a = str;
        }
    }

    public static b a() {
        if (b == null) {
            synchronized (b.class) {
                if (b == null) {
                    b = new b(com.apm.insight.e.g());
                }
            }
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.h || this.g == null) {
            return;
        }
        if (!com.apm.insight.l.k.b(this.a)) {
            e();
        }
        if (this.e == -1) {
            if (com.apm.insight.runtime.a.a() && com.apm.insight.runtime.a.f()) {
                this.e = 1;
            } else {
                this.e = 0;
            }
        }
        boolean z = this.e == 1;
        com.apm.insight.runtime.f fVar = new com.apm.insight.runtime.f(this.a);
        Iterator<C0003b> it = this.g.values().iterator();
        while (it.hasNext()) {
            b(it.next(), z, fVar);
        }
        Iterator<C0003b> it2 = this.g.values().iterator();
        while (it2.hasNext()) {
            a(it2.next(), z, fVar);
        }
        Iterator<C0003b> it3 = this.g.values().iterator();
        while (it3.hasNext()) {
            com.apm.insight.l.f.a(com.apm.insight.l.j.a(this.a, it3.next().a));
        }
        fVar.a();
        com.apm.insight.runtime.b.a();
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (this.h) {
            return;
        }
        if (!com.apm.insight.l.k.b(this.a) || (System.currentTimeMillis() - com.apm.insight.e.j() <= 5000 && com.apm.insight.e.i().isApmExists() && !Npth.hasCrash())) {
            m.a().a(this.i, 5000L);
        } else {
            d();
        }
    }

    private void g() {
        File[] fileArrListFiles = com.apm.insight.l.j.i(this.a).listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (int i = 0; i < fileArrListFiles.length && i < 5; i++) {
            File file = fileArrListFiles[i];
            if (file.getName().endsWith(".atmp")) {
                com.apm.insight.a.a.a();
                file.getAbsolutePath();
            } else {
                try {
                    com.apm.insight.f.b bVarC = com.apm.insight.l.f.c(file.getAbsolutePath());
                    if (bVarC != null) {
                        if (bVarC.b() != null) {
                            bVarC.b().put("upload_scene", "launch_scan");
                        }
                        if (e.a(e.d(), bVarC.e(), bVarC.d(), bVarC.f(), bVarC.g())) {
                            com.apm.insight.l.f.a(file);
                            String strC = bVarC.c();
                            if (!TextUtils.isEmpty(strC)) {
                                com.apm.insight.l.f.a(new File(strC));
                            }
                        }
                    } else {
                        com.apm.insight.l.f.a(file);
                    }
                } catch (Throwable th) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                }
            }
        }
    }

    public final void b() {
        try {
            if (!this.h && com.apm.insight.l.a.b(com.apm.insight.e.g())) {
                m.a().a(this.j);
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean c() {
        return this.h;
    }

    private b(Context context) {
        this.a = context;
    }

    private void b(HashMap<String, C0003b> map) {
        File[] fileArrListFiles = com.apm.insight.l.j.d(this.a).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (int i = 0; i < fileArrListFiles.length && i < 5; i++) {
            File file = fileArrListFiles[i];
            try {
                if (!file.isDirectory()) {
                    com.apm.insight.l.f.a(file);
                } else if (file.getName().endsWith("G")) {
                    String name = file.getName();
                    C0003b c0003b = map.get(name);
                    if (c0003b == null) {
                        c0003b = new C0003b(name);
                        map.put(name, c0003b);
                    }
                    c0003b.f21c.add(new a(file, CrashType.NATIVE));
                } else {
                    com.apm.insight.l.f.a(file);
                }
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                com.apm.insight.l.f.a(file);
            }
        }
    }

    /* JADX INFO: compiled from: CrashFileCollector.java */
    public static class a {
        public File a;
        public long b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f20c;

        @Nullable
        public CrashType d;
        public String e;

        public a(File file, @Nullable CrashType crashType) {
            this.b = -1L;
            this.f20c = -1L;
            this.a = file;
            this.d = crashType;
            this.e = file.getName();
        }

        public a(File file, long j, @Nullable CrashType crashType) {
            this.f20c = -1L;
            this.a = file;
            this.b = j;
            this.d = crashType;
            this.e = file.getName();
        }
    }

    public final void a(boolean z) {
        if (!Npth.isStopUpload() && z) {
            if (this.f == null) {
                this.f = new C0003b("old_uuid");
                HashMap<String, C0003b> map = new HashMap<>();
                this.g = map;
                a(map);
                a(this.g, this.f);
                com.apm.insight.l.f.a(com.apm.insight.l.j.b(this.a));
                b(this.g);
                b(this.f, true, null);
                a(this.f, true, null);
                this.f = null;
                if (this.g.isEmpty()) {
                    e();
                } else {
                    f();
                }
            }
            g();
            com.apm.insight.a.c();
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00f4 */
    /* JADX WARN: Code duplicated, block: B:65:0x0109 */
    /* JADX WARN: Code duplicated, block: B:66:0x010e */
    /* JADX WARN: Code duplicated, block: B:69:0x0130 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    private void b(final C0003b c0003b, boolean z, @Nullable com.apm.insight.runtime.f fVar) {
        Throwable th;
        c.a aVar;
        long jB;
        if (c0003b.f21c.size() <= 1 && c0003b.f21c.isEmpty()) {
            c0003b.e = c0003b.d;
            return;
        }
        ?? B = com.apm.insight.l.k.b(this.a);
        c0003b.e = c0003b.d;
        com.apm.insight.nativecrash.a aVar2 = new com.apm.insight.nativecrash.a(this.a);
        Iterator<a> it = c0003b.f21c.iterator();
        while (it.hasNext()) {
            a next = it.next();
            final File file = next.a;
            try {
                aVar2.a(file);
                JSONObject jSONObjectA = a(aVar2);
                try {
                    if (jSONObjectA != null && jSONObjectA.length() != 0) {
                        if (jSONObjectA.length() == 0) {
                            it = it;
                            it = B == true ? 1 : 0;
                            B = it;
                            it = it;
                        } else if (!z) {
                            long jOptLong = jSONObjectA.optLong("crash_time");
                            try {
                                a aVar3 = c0003b.e;
                                if (aVar3 == null) {
                                    c0003b.e = next;
                                    c0003b.f = true;
                                    if (fVar != null && !fVar.a("default")) {
                                        aVar2.i();
                                    } else {
                                        it = it;
                                        it = B == true ? 1 : 0;
                                        com.apm.insight.entity.a.a(jSONObjectA, "filters", "start_uuid", c0003b.a);
                                        com.apm.insight.entity.a.a(jSONObjectA, "filters", "crash_thread_name", jSONObjectA.optString("crash_thread_name", "unknown"));
                                        if (it != null) {
                                            aVar = new c.a(jSONObjectA, CrashType.NATIVE);
                                            o oVarA = o.a();
                                            if (aVar.b() == -1) {
                                                jB = System.currentTimeMillis();
                                            } else {
                                                jB = aVar.b();
                                            }
                                            com.apm.insight.entity.b.a(jSONObjectA, com.apm.insight.entity.b.a(aVar.c(), aVar.a(), oVarA.b(jB)), new com.apm.insight.entity.b.a() { // from class: com.apm.insight.k.b.4
                                                public final void a(JSONObject jSONObject) {
                                                    d.a();
                                                    d.a(jSONObject, file, com.apm.insight.l.j.a(b.this.a, c0003b.a));
                                                }
                                            });
                                            if (!aVar2.i()) {
                                                aVar2.f();
                                            }
                                        }
                                        c.a(CrashType.NATIVE, jSONObjectA);
                                        B = it;
                                        it = it;
                                    }
                                } else {
                                    it = it;
                                    try {
                                        if (c0003b.f) {
                                            it = B == true ? 1 : 0;
                                            com.apm.insight.entity.a.a(jSONObjectA, "filters", "aid", String.valueOf(jSONObjectA.optJSONObject("header").opt("aid")));
                                            jSONObjectA.optJSONObject("header").put("aid", 2010);
                                            com.apm.insight.entity.a.a(jSONObjectA, "filters", "start_uuid", c0003b.a);
                                            com.apm.insight.entity.a.a(jSONObjectA, "filters", "crash_thread_name", jSONObjectA.optString("crash_thread_name", "unknown"));
                                            if (it != null) {
                                                aVar = new c.a(jSONObjectA, CrashType.NATIVE);
                                                o oVarA2 = o.a();
                                                if (aVar.b() == -1) {
                                                    jB = System.currentTimeMillis();
                                                } else {
                                                    jB = aVar.b();
                                                }
                                                com.apm.insight.entity.b.a(jSONObjectA, com.apm.insight.entity.b.a(aVar.c(), aVar.a(), oVarA2.b(jB)), new com.apm.insight.entity.b.a() { // from class: com.apm.insight.k.b.4
                                                    public final void a(JSONObject jSONObject) {
                                                        d.a();
                                                        d.a(jSONObject, file, com.apm.insight.l.j.a(b.this.a, c0003b.a));
                                                    }
                                                });
                                                if (!aVar2.i()) {
                                                    aVar2.f();
                                                }
                                            }
                                            c.a(CrashType.NATIVE, jSONObjectA);
                                            B = it;
                                            it = it;
                                        } else {
                                            it = B == true ? 1 : 0;
                                            try {
                                                if (jOptLong < aVar3.b) {
                                                    c0003b.e = next;
                                                    if (fVar != null && !fVar.a("default")) {
                                                        aVar2.i();
                                                        B = it;
                                                        it = it;
                                                    } else {
                                                        a(file);
                                                        c0003b.f = true;
                                                        com.apm.insight.entity.a.a(jSONObjectA, "filters", "start_uuid", c0003b.a);
                                                        com.apm.insight.entity.a.a(jSONObjectA, "filters", "crash_thread_name", jSONObjectA.optString("crash_thread_name", "unknown"));
                                                        if (it != null) {
                                                            aVar = new c.a(jSONObjectA, CrashType.NATIVE);
                                                            o oVarA3 = o.a();
                                                            if (aVar.b() == -1) {
                                                                jB = System.currentTimeMillis();
                                                            } else {
                                                                jB = aVar.b();
                                                            }
                                                            com.apm.insight.entity.b.a(jSONObjectA, com.apm.insight.entity.b.a(aVar.c(), aVar.a(), oVarA3.b(jB)), new com.apm.insight.entity.b.a() { // from class: com.apm.insight.k.b.4
                                                                public final void a(JSONObject jSONObject) {
                                                                    d.a();
                                                                    d.a(jSONObject, file, com.apm.insight.l.j.a(b.this.a, c0003b.a));
                                                                }
                                                            });
                                                            if (!aVar2.i()) {
                                                                aVar2.f();
                                                            }
                                                        }
                                                        c.a(CrashType.NATIVE, jSONObjectA);
                                                        B = it;
                                                        it = it;
                                                    }
                                                } else {
                                                    com.apm.insight.entity.a.a(jSONObjectA, "filters", "aid", String.valueOf(jSONObjectA.optJSONObject("header").opt("aid")));
                                                    jSONObjectA.optJSONObject("header").put("aid", 2010);
                                                    com.apm.insight.entity.a.a(jSONObjectA, "filters", "start_uuid", c0003b.a);
                                                    com.apm.insight.entity.a.a(jSONObjectA, "filters", "crash_thread_name", jSONObjectA.optString("crash_thread_name", "unknown"));
                                                    if (it != null) {
                                                        aVar = new c.a(jSONObjectA, CrashType.NATIVE);
                                                        o oVarA4 = o.a();
                                                        if (aVar.b() == -1) {
                                                            jB = System.currentTimeMillis();
                                                        } else {
                                                            jB = aVar.b();
                                                        }
                                                        com.apm.insight.entity.b.a(jSONObjectA, com.apm.insight.entity.b.a(aVar.c(), aVar.a(), oVarA4.b(jB)), new com.apm.insight.entity.b.a() { // from class: com.apm.insight.k.b.4
                                                            public final void a(JSONObject jSONObject) {
                                                                d.a();
                                                                d.a(jSONObject, file, com.apm.insight.l.j.a(b.this.a, c0003b.a));
                                                            }
                                                        });
                                                        if (!aVar2.i()) {
                                                            aVar2.f();
                                                        }
                                                    }
                                                    c.a(CrashType.NATIVE, jSONObjectA);
                                                    B = it;
                                                    it = it;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                com.apm.insight.c.a();
                                                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                                com.apm.insight.l.f.a(file);
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        it = B == true ? 1 : 0;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                it = B == true ? 1 : 0;
                                com.apm.insight.c.a();
                                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                com.apm.insight.l.f.a(file);
                                B = it;
                                it = it;
                            }
                        } else {
                            it = it;
                            it = B == true ? 1 : 0;
                            if (fVar != null && !fVar.a("default")) {
                                aVar2.i();
                            } else {
                                com.apm.insight.entity.a.a(jSONObjectA, "filters", "start_uuid", c0003b.a);
                                com.apm.insight.entity.a.a(jSONObjectA, "filters", "crash_thread_name", jSONObjectA.optString("crash_thread_name", "unknown"));
                                if (it != null) {
                                    aVar = new c.a(jSONObjectA, CrashType.NATIVE);
                                    o oVarA5 = o.a();
                                    if (aVar.b() == -1) {
                                        jB = System.currentTimeMillis();
                                    } else {
                                        jB = aVar.b();
                                    }
                                    com.apm.insight.entity.b.a(jSONObjectA, com.apm.insight.entity.b.a(aVar.c(), aVar.a(), oVarA5.b(jB)), new com.apm.insight.entity.b.a() { // from class: com.apm.insight.k.b.4
                                        public final void a(JSONObject jSONObject) {
                                            d.a();
                                            d.a(jSONObject, file, com.apm.insight.l.j.a(b.this.a, c0003b.a));
                                        }
                                    });
                                    if (!aVar2.i()) {
                                        aVar2.f();
                                    }
                                }
                                c.a(CrashType.NATIVE, jSONObjectA);
                            }
                            B = it;
                            it = it;
                        }
                    } else {
                        it = it;
                        it = B == true ? 1 : 0;
                        aVar2.i();
                        B = it;
                        it = it;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }
    }

    private void a(HashMap<String, C0003b> map) {
        File[] fileArrListFiles = com.apm.insight.l.j.f(this.a).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (int i = 0; i < fileArrListFiles.length && i < 5; i++) {
            File file = fileArrListFiles[i];
            try {
                if (!file.isDirectory()) {
                    com.apm.insight.l.f.a(file);
                } else if (file.getName().endsWith("G")) {
                    String name = file.getName();
                    C0003b c0003b = map.get(name);
                    if (c0003b == null) {
                        c0003b = new C0003b(name);
                        map.put(name, c0003b);
                    }
                    JSONArray jSONArrayA = com.apm.insight.nativecrash.b.a(com.apm.insight.l.j.l(file), com.apm.insight.l.j.m(file));
                    int length = jSONArrayA.length();
                    c0003b.g = length;
                    if (length > 0) {
                        try {
                            com.apm.insight.l.f.a(com.apm.insight.l.j.n(file), jSONArrayA);
                        } catch (Throwable unused) {
                        }
                    }
                } else {
                    com.apm.insight.l.f.a(file);
                }
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                com.apm.insight.l.f.a(file);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c3 */
    private void a(HashMap<String, C0003b> map, C0003b c0003b) {
        byte b2;
        CrashType crashType;
        File[] fileArrListFiles = com.apm.insight.l.j.a(this.a).listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        Arrays.sort(fileArrListFiles, Collections.reverseOrder());
        char c2 = 0;
        int i = 0;
        while (i < fileArrListFiles.length) {
            File file = fileArrListFiles[i];
            try {
                if (com.apm.insight.e.a.a().a(file.getAbsolutePath())) {
                    com.apm.insight.l.f.a(file);
                } else if (!com.apm.insight.l.f.e(file) && !com.apm.insight.g.a.a().b(file.getName())) {
                    if (file.isFile()) {
                        com.apm.insight.l.f.a(file);
                    } else {
                        String name = file.getName();
                        if (name.endsWith("G")) {
                            String[] strArrSplit = name.split("_");
                            if (strArrSplit.length < 5) {
                                c0003b.b.add(new a(file, null));
                            } else {
                                try {
                                    long j = Long.parseLong(strArrSplit[c2]);
                                    long j2 = Long.parseLong(strArrSplit[4]);
                                    String str = strArrSplit[2];
                                    String str2 = strArrSplit[1];
                                    int iHashCode = str2.hashCode();
                                    if (iHashCode != -1109843021) {
                                        if (iHashCode != 96741) {
                                            if (iHashCode == 3254818 && str2.equals("java")) {
                                                b2 = 1;
                                            } else {
                                                b2 = -1;
                                            }
                                        } else if (str2.equals("anr")) {
                                            b2 = 2;
                                        } else {
                                            b2 = -1;
                                        }
                                    } else if (str2.equals("launch")) {
                                        b2 = 0;
                                    } else {
                                        b2 = -1;
                                    }
                                    if (b2 == 0) {
                                        crashType = CrashType.LAUNCH;
                                    } else if (b2 != 1) {
                                        crashType = b2 != 2 ? null : CrashType.ANR;
                                    } else {
                                        crashType = CrashType.JAVA;
                                    }
                                    C0003b c0003b2 = map.get(str);
                                    if (c0003b2 == null) {
                                        c0003b2 = new C0003b(str);
                                        map.put(str, c0003b2);
                                    }
                                    a aVar = new a(file, j, crashType);
                                    aVar.f20c = j2;
                                    a aVar2 = c0003b2.d;
                                    if ((aVar2 == null || aVar2.b > aVar.b) && crashType != null && crashType != CrashType.ANR && !name.contains("ignore")) {
                                        c0003b2.d = aVar;
                                    }
                                    c0003b2.b.add(aVar);
                                } catch (Throwable unused) {
                                    c0003b.b.add(new a(file, null));
                                    com.apm.insight.c.a();
                                    com.apm.insight.runtime.j.a(new RuntimeException("err format crashTime:".concat(name)), "NPTH_CATCH");
                                }
                            }
                        } else {
                            com.apm.insight.l.f.a(file);
                        }
                    }
                }
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
            i++;
            c2 = 0;
        }
    }

    private static JSONObject a(com.apm.insight.nativecrash.a aVar) {
        JSONObject jSONObjectB = aVar.b();
        if (jSONObjectB != null && jSONObjectB.length() != 0) {
            return jSONObjectB;
        }
        if (com.apm.insight.e.d()) {
            aVar.j();
        }
        if (!aVar.a()) {
            aVar.i();
            return null;
        }
        if (!aVar.d()) {
            aVar.i();
            return null;
        }
        if (aVar.e()) {
            aVar.i();
            return null;
        }
        aVar.c();
        return aVar.h();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ac */
    /* JADX WARN: Code duplicated, block: B:39:0x00c0 */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce */
    /* JADX WARN: Code duplicated, block: B:59:0x0113 */
    /* JADX WARN: Code duplicated, block: B:62:0x0127 */
    /* JADX WARN: Code duplicated, block: B:66:0x0152 */
    /* JADX WARN: Code duplicated, block: B:87:0x00b1 */
    private void a(final C0003b c0003b, boolean z, @Nullable com.apm.insight.runtime.f fVar) {
        Throwable th;
        Iterator<a> it;
        final File file;
        File fileA;
        JSONArray jSONArray;
        JSONObject jSONObjectOptJSONObject;
        CrashType crashType;
        Throwable th2;
        if (c0003b.b.isEmpty()) {
            return;
        }
        if (c0003b.e == null) {
            c0003b.e = c0003b.d;
        }
        for (Iterator<a> it2 = c0003b.b.iterator(); it2.hasNext(); it2 = it) {
            a next = it2.next();
            try {
                File file2 = next.a;
                CrashType crashType2 = next.d;
                it = it2;
                try {
                    final com.apm.insight.f.b bVarA = a(file2, crashType2, c0003b.a, next.b, next.f20c);
                    if (bVarA == null) {
                        com.apm.insight.l.f.a(file2);
                    } else {
                        JSONObject jSONObjectB = bVarA.b();
                        if (jSONObjectB == null) {
                            com.apm.insight.l.f.a(file2);
                        } else {
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectB.optJSONObject("header");
                            if (jSONObjectOptJSONObject2 == null) {
                                com.apm.insight.l.f.a(file2);
                            } else if (crashType2 == null) {
                                file = file2;
                                if (new File(file, file2.getName()).exists() || file.getName().split("_").length < 5) {
                                    if (e.b(bVarA.a(), jSONObjectB.toString()).a()) {
                                        com.apm.insight.l.f.a(file);
                                    }
                                } else {
                                    fileA = com.apm.insight.entity.b.a(file);
                                    if (!fileA.exists()) {
                                        com.apm.insight.l.f.a(file);
                                    } else {
                                        try {
                                            jSONArray = new JSONArray(com.apm.insight.l.f.a(fileA, "\n"));
                                            if (crashType2 == CrashType.LAUNCH) {
                                                jSONObjectOptJSONObject = ((JSONArray) jSONObjectB.opt("data")).optJSONObject(0);
                                            } else {
                                                jSONObjectOptJSONObject = jSONObjectB;
                                            }
                                            if ((z && c0003b.e != next) || next.e.contains("ignore")) {
                                                try {
                                                    com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "aid", String.valueOf(jSONObjectOptJSONObject2.opt("aid")));
                                                    crashType = crashType2;
                                                    try {
                                                        com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "has_ignore", String.valueOf(next.e.contains("ignore")));
                                                        jSONObjectOptJSONObject2.put("aid", 2010);
                                                    } catch (Throwable th3) {
                                                        th2 = th3;
                                                        com.apm.insight.c.a();
                                                        com.apm.insight.runtime.j.a(th2, "NPTH_CATCH");
                                                    }
                                                } catch (Throwable th4) {
                                                    th2 = th4;
                                                    crashType = crashType2;
                                                }
                                                com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "start_uuid", c0003b.a);
                                                com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "leak_threads_count", String.valueOf(c0003b.g));
                                                com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "crash_thread_name", jSONObjectOptJSONObject.optString("crash_thread_name", "unknown"));
                                                try {
                                                    com.apm.insight.entity.b.a(jSONObjectB, jSONArray, new com.apm.insight.entity.b.a() { // from class: com.apm.insight.k.b.3
                                                        public final void a(JSONObject jSONObject) {
                                                            e.a(bVarA.a(), jSONObject.toString(), new File[]{new File(file, "logZip"), com.apm.insight.l.j.a(b.this.a, c0003b.a)});
                                                        }
                                                    });
                                                    if (!com.apm.insight.l.f.a(file)) {
                                                        com.apm.insight.e.a.a().a(com.apm.insight.d.a.b(file.getAbsolutePath()));
                                                    }
                                                    c.a(crashType, jSONObjectB);
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    com.apm.insight.c.a();
                                                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                                    com.apm.insight.l.f.a(next.a);
                                                }
                                            } else {
                                                crashType = crashType2;
                                                if (fVar == null && !fVar.a(jSONObjectOptJSONObject.optString("crash_md5", "default"))) {
                                                    com.apm.insight.l.f.a(next.a);
                                                } else {
                                                    com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "start_uuid", c0003b.a);
                                                    com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "leak_threads_count", String.valueOf(c0003b.g));
                                                    com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "crash_thread_name", jSONObjectOptJSONObject.optString("crash_thread_name", "unknown"));
                                                    try {
                                                        com.apm.insight.entity.b.a(jSONObjectB, jSONArray, new com.apm.insight.entity.b.a() { // from class: com.apm.insight.k.b.3
                                                            public final void a(JSONObject jSONObject) {
                                                                e.a(bVarA.a(), jSONObject.toString(), new File[]{new File(file, "logZip"), com.apm.insight.l.j.a(b.this.a, c0003b.a)});
                                                            }
                                                        });
                                                        if (!com.apm.insight.l.f.a(file)) {
                                                            com.apm.insight.e.a.a().a(com.apm.insight.d.a.b(file.getAbsolutePath()));
                                                        }
                                                        c.a(crashType, jSONObjectB);
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        com.apm.insight.c.a();
                                                        com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                                        com.apm.insight.l.f.a(next.a);
                                                    }
                                                }
                                            }
                                        } catch (Throwable unused) {
                                        }
                                    }
                                }
                            } else {
                                file = file2;
                                fileA = com.apm.insight.entity.b.a(file);
                                if (!fileA.exists()) {
                                    com.apm.insight.l.f.a(file);
                                } else {
                                    try {
                                        jSONArray = new JSONArray(com.apm.insight.l.f.a(fileA, "\n"));
                                        if (crashType2 == CrashType.LAUNCH) {
                                            jSONObjectOptJSONObject = ((JSONArray) jSONObjectB.opt("data")).optJSONObject(0);
                                        } else {
                                            jSONObjectOptJSONObject = jSONObjectB;
                                        }
                                        if (z) {
                                            crashType = crashType2;
                                            if (fVar == null) {
                                                com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "start_uuid", c0003b.a);
                                                com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "leak_threads_count", String.valueOf(c0003b.g));
                                                com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "crash_thread_name", jSONObjectOptJSONObject.optString("crash_thread_name", "unknown"));
                                                try {
                                                    com.apm.insight.entity.b.a(jSONObjectB, jSONArray, new com.apm.insight.entity.b.a() { // from class: com.apm.insight.k.b.3
                                                        public final void a(JSONObject jSONObject) {
                                                            e.a(bVarA.a(), jSONObject.toString(), new File[]{new File(file, "logZip"), com.apm.insight.l.j.a(b.this.a, c0003b.a)});
                                                        }
                                                    });
                                                    if (!com.apm.insight.l.f.a(file)) {
                                                        com.apm.insight.e.a.a().a(com.apm.insight.d.a.b(file.getAbsolutePath()));
                                                    }
                                                    c.a(crashType, jSONObjectB);
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    com.apm.insight.c.a();
                                                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                                    com.apm.insight.l.f.a(next.a);
                                                }
                                            } else {
                                                com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "start_uuid", c0003b.a);
                                                com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "leak_threads_count", String.valueOf(c0003b.g));
                                                com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "crash_thread_name", jSONObjectOptJSONObject.optString("crash_thread_name", "unknown"));
                                                try {
                                                    com.apm.insight.entity.b.a(jSONObjectB, jSONArray, new com.apm.insight.entity.b.a() { // from class: com.apm.insight.k.b.3
                                                        public final void a(JSONObject jSONObject) {
                                                            e.a(bVarA.a(), jSONObject.toString(), new File[]{new File(file, "logZip"), com.apm.insight.l.j.a(b.this.a, c0003b.a)});
                                                        }
                                                    });
                                                    if (!com.apm.insight.l.f.a(file)) {
                                                        com.apm.insight.e.a.a().a(com.apm.insight.d.a.b(file.getAbsolutePath()));
                                                    }
                                                    c.a(crashType, jSONObjectB);
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    com.apm.insight.c.a();
                                                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                                    com.apm.insight.l.f.a(next.a);
                                                }
                                            }
                                        } else {
                                            crashType = crashType2;
                                            if (fVar == null) {
                                                com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "start_uuid", c0003b.a);
                                                com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "leak_threads_count", String.valueOf(c0003b.g));
                                                com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "crash_thread_name", jSONObjectOptJSONObject.optString("crash_thread_name", "unknown"));
                                                try {
                                                    com.apm.insight.entity.b.a(jSONObjectB, jSONArray, new com.apm.insight.entity.b.a() { // from class: com.apm.insight.k.b.3
                                                        public final void a(JSONObject jSONObject) {
                                                            e.a(bVarA.a(), jSONObject.toString(), new File[]{new File(file, "logZip"), com.apm.insight.l.j.a(b.this.a, c0003b.a)});
                                                        }
                                                    });
                                                    if (!com.apm.insight.l.f.a(file)) {
                                                        com.apm.insight.e.a.a().a(com.apm.insight.d.a.b(file.getAbsolutePath()));
                                                    }
                                                    c.a(crashType, jSONObjectB);
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    com.apm.insight.c.a();
                                                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                                    com.apm.insight.l.f.a(next.a);
                                                }
                                            } else {
                                                com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "start_uuid", c0003b.a);
                                                com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "leak_threads_count", String.valueOf(c0003b.g));
                                                com.apm.insight.entity.a.a(jSONObjectOptJSONObject, "filters", "crash_thread_name", jSONObjectOptJSONObject.optString("crash_thread_name", "unknown"));
                                                try {
                                                    com.apm.insight.entity.b.a(jSONObjectB, jSONArray, new com.apm.insight.entity.b.a() { // from class: com.apm.insight.k.b.3
                                                        public final void a(JSONObject jSONObject) {
                                                            e.a(bVarA.a(), jSONObject.toString(), new File[]{new File(file, "logZip"), com.apm.insight.l.j.a(b.this.a, c0003b.a)});
                                                        }
                                                    });
                                                    if (!com.apm.insight.l.f.a(file)) {
                                                        com.apm.insight.e.a.a().a(com.apm.insight.d.a.b(file.getAbsolutePath()));
                                                    }
                                                    c.a(crashType, jSONObjectB);
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    com.apm.insight.c.a();
                                                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                                                    com.apm.insight.l.f.a(next.a);
                                                }
                                            }
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th11) {
                    th = th11;
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                    com.apm.insight.l.f.a(next.a);
                }
            } catch (Throwable th12) {
                th = th12;
                it = it2;
            }
        }
    }

    private static boolean a(File file) {
        String[] list = file.list();
        if (list == null) {
            return false;
        }
        for (String str : list) {
            if (!TextUtils.isEmpty(str) && str.endsWith("")) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    private com.apm.insight.f.b a(File file, CrashType crashType, String str, long j, long j2) {
        Throwable th;
        com.apm.insight.f.b bVar;
        try {
            try {
                if (file.isFile()) {
                    com.apm.insight.l.f.a(file);
                    return null;
                }
                boolean z = crashType == CrashType.LAUNCH;
                if (crashType == null) {
                    try {
                        return com.apm.insight.l.f.b(new File(file, file.getName()).getAbsolutePath());
                    } catch (Throwable th2) {
                        th = th2;
                        bVar = null;
                        com.apm.insight.l.f.a(file);
                        com.apm.insight.c.a();
                        com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                        return bVar;
                    }
                }
                com.apm.insight.f.b bVarA = com.apm.insight.l.f.a(file, crashType);
                try {
                    JSONObject jSONObjectB = bVarA.b();
                    try {
                        if (bVarA.b() != null) {
                            if (crashType == CrashType.ANR) {
                                return bVarA;
                            }
                            jSONObjectB.put("crash_time", j);
                            jSONObjectB.put("app_start_time", j2);
                            JSONObject jSONObjectOptJSONObject = jSONObjectB.optJSONObject("header");
                            if (jSONObjectOptJSONObject == null) {
                                jSONObjectOptJSONObject = Header.a(j).f();
                            } else if (z) {
                                jSONObjectB.remove("header");
                            }
                            String strOptString = jSONObjectOptJSONObject.optString("sdk_version_name", null);
                            if (strOptString == null) {
                                strOptString = "2007-20250613121539";
                            }
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "sdk_version", strOptString);
                            JSONArray jSONArrayOptJSONArray = jSONObjectB.optJSONArray("logcat");
                            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                                jSONObjectB.put("logcat", com.apm.insight.runtime.h.a(str));
                            }
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "has_dump", "true");
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "has_logcat", String.valueOf(!com.apm.insight.a.a(jSONObjectB, "logcat")));
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "memory_leak", String.valueOf(com.apm.insight.entity.a.a(str)));
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "fd_leak", String.valueOf(com.apm.insight.entity.a.b(str)));
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "threads_leak", String.valueOf(com.apm.insight.entity.a.c(str)));
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "is_64_devices", String.valueOf(Header.a()));
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "is_64_runtime", String.valueOf(NativeImpl.f()));
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "is_x86_devices", String.valueOf(Header.b()));
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "has_meminfo_file", String.valueOf(com.apm.insight.l.j.d(str).exists()));
                            com.apm.insight.entity.a.a(jSONObjectB, "filters", "is_root", String.valueOf(com.apm.insight.nativecrash.a.k()));
                            jSONObjectB.put("launch_did", com.apm.insight.i.a.a(this.a));
                            jSONObjectB.put("crash_uuid", file.getName());
                            try {
                                long j3 = Long.parseLong(com.apm.insight.runtime.b.a(j, str));
                                com.apm.insight.entity.a.a(jSONObjectB, "filters", "lastAliveTime", Math.abs(j3 - j) < 60000 ? "< 60s" : "> 60s");
                                jSONObjectB.put("lastAliveTime", String.valueOf(j3));
                            } catch (Throwable unused) {
                                jSONObjectB.put("lastAliveTime", "unknown");
                                com.apm.insight.entity.a.a(jSONObjectB, "filters", "lastAliveTime", "unknown");
                            }
                            jSONObjectB.put("has_dump", "true");
                            if (jSONObjectB.opt("storage") == null) {
                                com.apm.insight.e.g();
                                com.apm.insight.entity.a.a(jSONObjectB, n.a());
                            }
                            if (Header.b(jSONObjectOptJSONObject)) {
                                com.apm.insight.entity.a.a(jSONObjectB, "filters", "unauthentic_version", "unauthentic_version");
                            }
                            com.apm.insight.entity.d.b(jSONObjectB);
                            bVarA.b().put("upload_scene", "launch_scan");
                            if (z) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObjectB.put("event_type", "start_crash");
                                jSONObjectB.put("stack", jSONObjectB.remove("data"));
                                jSONObject.put("data", new JSONArray().put(jSONObjectB));
                                jSONObject.put("header", jSONObjectOptJSONObject);
                                bVarA.a(jSONObject);
                            } else {
                                jSONObjectB.put("isJava", 1);
                            }
                        } else {
                            com.apm.insight.l.f.a(file);
                        }
                        return bVarA;
                    } catch (Throwable th3) {
                        th = th3;
                        bVar = bVarA;
                        com.apm.insight.l.f.a(file);
                        com.apm.insight.c.a();
                        com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                        return bVar;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            bVar = null;
        }
        com.apm.insight.l.f.a(file);
        com.apm.insight.c.a();
        com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
        return bVar;
    }
}
