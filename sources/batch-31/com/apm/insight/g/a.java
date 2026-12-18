package com.apm.insight.g;

import android.os.Looper;
import android.os.SystemClock;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.ICrashFilter;
import com.apm.insight.IOOMCallback;
import com.apm.insight.e;
import com.apm.insight.k.h;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.a.f;
import com.apm.insight.runtime.j;
import com.apm.insight.runtime.l;
import com.apm.insight.runtime.m;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* JADX INFO: compiled from: CrashCatchDispatcher.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a implements Thread.UncaughtExceptionHandler {
    private static a a;
    private static volatile boolean i;
    private static volatile ThreadLocal<Boolean> j = new ThreadLocal<>();
    private static volatile long l = 10000L;
    private static ArrayList<b> m = new ArrayList<>();
    private Thread.UncaughtExceptionHandler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f48c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f49d;
    private volatile int e = 0;
    private volatile int f = 0;
    private ConcurrentHashMap<String, Object> g = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Object> h = new ConcurrentHashMap<>();
    private JSONArray k;

    public static a a() {
        if (a == null) {
            a = new a();
        }
        return a;
    }

    private void c(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }

    private void d() {
        synchronized (this) {
            this.f--;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        while (this.f != 0 && SystemClock.uptimeMillis() - jUptimeMillis < l) {
            SystemClock.sleep(50L);
        }
    }

    private static int f() {
        int iA = 0;
        for (int i2 = 0; i2 < m.size(); i2++) {
            try {
                try {
                    iA |= m.get(i2).a();
                } catch (Throwable th) {
                    com.apm.insight.c.a();
                    j.a(th, "NPTH_CATCH");
                }
            } catch (Throwable unused) {
            }
        }
        return iA;
    }

    private static Throwable g() {
        for (int i2 = 0; i2 < m.size(); i2++) {
            try {
                m.get(i2);
            } catch (Throwable unused) {
            }
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return null;
        }
        try {
            Looper.loop();
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    public final void b(c cVar) {
        this.f49d = cVar;
    }

    private static boolean b(Thread thread, Throwable th) {
        ICrashFilter iCrashFilterB = e.b().b();
        if (iCrashFilterB != null) {
            try {
                if (!iCrashFilterB.onJavaCrashFilter(th, thread)) {
                    return false;
                }
            } catch (Throwable unused) {
            }
        }
        return true;
    }

    private a() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != this) {
            this.b = defaultUncaughtExceptionHandler;
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    public static void c(final String str) {
        if (str == null) {
            return;
        }
        try {
            m.a().a(new Runnable() { // from class: com.apm.insight.g.a.3
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        com.apm.insight.entity.a aVar = new com.apm.insight.entity.a();
                        aVar.a("data", str);
                        aVar.a("userdefine", 1);
                        com.apm.insight.entity.a aVarA = f.a().a(CrashType.CUSTOM_JAVA, aVar);
                        if (aVarA != null) {
                            com.apm.insight.k.d.a().c(aVarA.c());
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    private static void e() {
        File fileA = com.apm.insight.l.j.a(e.g());
        File fileA2 = com.apm.insight.l.j.a();
        if (com.apm.insight.l.f.b(fileA) && com.apm.insight.l.f.b(fileA2)) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        while (!h.a() && SystemClock.uptimeMillis() - jUptimeMillis < l) {
            try {
                SystemClock.sleep(500L);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        do {
            th = a(thread, th);
        } while (th != null);
    }

    public static boolean c() {
        Boolean bool = j.get();
        return bool != null && bool.booleanValue();
    }

    public final void a(c cVar) {
        this.f48c = cVar;
    }

    public final boolean b(String str) {
        return this.g.containsKey(str);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01d0 */
    /* JADX WARN: Code duplicated, block: B:109:0x01d5 */
    /* JADX WARN: Code duplicated, block: B:110:0x01d7 */
    /* JADX WARN: Code duplicated, block: B:116:0x01e9 */
    /* JADX WARN: Code duplicated, block: B:162:0x01ea */
    /* JADX WARN: Code duplicated, block: B:24:0x0067 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    /* JADX WARN: Type inference failed for: r0v25, types: [int] */
    /* JADX WARN: Type inference failed for: r0v27, types: [int] */
    /* JADX WARN: Type inference failed for: r0v41, types: [int] */
    /* JADX WARN: Type inference failed for: r0v43, types: [int] */
    /* JADX WARN: Type inference failed for: r20v0, types: [com.apm.insight.g.a] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23, types: [int] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10, types: [long] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [long] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2, types: [long] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [long] */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.apm.insight.g.c] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class c5g5rj.w888ba$agw53h
    	at c5g5rj.w888ba.v3uzmn(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:17)
    	at usa6cy.vk34n7.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
    	at rk6g8a.aq9rv5.ur5k65(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
    	at hxx7mf.aq9rv5.apply(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:32)
     */
    private Throwable a(Thread thread, Throwable th) {
        boolean zC;
        boolean z;
        Throwable th2;
        boolean z2;
        ?? r2;
        ?? r5;
        ?? r4;
        ?? ValueOf;
        ?? r6;
        CrashType crashType;
        String strA;
        c cVar;
        boolean z3;
        if (this.e >= 3) {
            return null;
        }
        this.e++;
        this.f++;
        if (i) {
            j.set(Boolean.TRUE);
        }
        i = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z4 = false;
        boolean z5 = (com.apm.insight.runtime.a.b.c() == -1 || jCurrentTimeMillis - com.apm.insight.runtime.a.b.c() <= e.i().getLaunchCrashInterval()) && !(e.n() && e.q() == 0);
        try {
            zC = com.apm.insight.l.m.c(th);
            if (zC) {
                try {
                    if (com.apm.insight.l.m.d(th)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } catch (Throwable unused) {
                    z = false;
                }
            } else {
                z3 = false;
            }
            z = z3;
        } catch (Throwable unused2) {
            zC = false;
        }
        try {
            try {
                try {
                    String strA2 = e.a(jCurrentTimeMillis, z5 ? CrashType.LAUNCH : CrashType.JAVA, zC, false);
                    File file = new File(com.apm.insight.l.j.a(e.g()), strA2);
                    ?? r7 = "logEventStack";
                    String strA3 = a(new File(file, "logEventStack"), th, thread, z);
                    boolean z6 = (f() & 1) != 0 || (strA3 != null && e.i().isCrashIgnored(strA3));
                    try {
                        JSONArray jSONArrayA = com.apm.insight.entity.b.a(th, thread, file);
                        this.k = jSONArrayA;
                        boolean z7 = jSONArrayA == null;
                        if (z7 || z6) {
                            if (z5) {
                                try {
                                    crashType = CrashType.LAUNCH;
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    z2 = false;
                                    ValueOf = z;
                                    r7 = jCurrentTimeMillis;
                                    r6 = 1;
                                    z4 = z6;
                                    r2 = ValueOf;
                                    r4 = r6;
                                    r5 = r7;
                                    try {
                                        if (!com.apm.insight.l.m.c(th2)) {
                                            com.apm.insight.a.a(th2);
                                        }
                                        if (!z4) {
                                            if (r2 != 0 && !z2) {
                                                a(thread, th, z5, r5);
                                            }
                                            e();
                                            d();
                                            c(thread, th);
                                            return null;
                                        }
                                        synchronized (this) {
                                            this.f -= r4;
                                            this.e -= r4;
                                        }
                                        return g();
                                    } catch (Throwable th4) {
                                        if (!z4) {
                                            try {
                                                if (r2 != 0 && !z2) {
                                                    a(thread, th, z5, r5);
                                                }
                                                e();
                                                d();
                                                c(thread, th);
                                            } catch (Throwable unused3) {
                                            }
                                            throw th4;
                                        }
                                        synchronized (this) {
                                            this.f -= r4;
                                            this.e -= r4;
                                            return g();
                                        }
                                    }
                                }
                            } else {
                                crashType = CrashType.JAVA;
                            }
                            strA = e.a(jCurrentTimeMillis, crashType, zC, true);
                            File file2 = new File(com.apm.insight.l.j.a(e.g()), strA);
                            file.renameTo(file2);
                            new File(file2, "logEventStack");
                            r6 = "logEventStack";
                        } else {
                            strA = strA2;
                            r6 = z7;
                        }
                        com.apm.insight.a.d();
                        com.apm.insight.k.b.a().b();
                        z2 = com.apm.insight.runtime.a.a(new String[]{"exception_modules", "oom_callback"}) == 1;
                        try {
                            if (z && z2) {
                                r6 = z5;
                                r7 = jCurrentTimeMillis;
                                a(thread, th, r6, r7);
                            }
                            ValueOf = String.valueOf(z5);
                            com.apm.insight.a.a("[uncaughtException] isLaunchCrash=".concat(ValueOf));
                            com.apm.insight.a.a.a();
                            boolean zB = b(thread, th);
                            try {
                                if (zB && (cVar = this.f48c) != null && z5) {
                                    ValueOf = z;
                                    r7 = jCurrentTimeMillis;
                                    r6 = 1;
                                    cVar.a(jCurrentTimeMillis, thread, th, strA, strA3, z6);
                                    com.apm.insight.a.a("[uncaughtException] mLaunchCrashDisposer " + th.toString());
                                } else {
                                    ValueOf = z;
                                    r7 = jCurrentTimeMillis;
                                    r6 = 1;
                                    if (zB) {
                                        ?? r8 = this.f49d;
                                        ValueOf = ValueOf;
                                        r6 = r6;
                                        r7 = r7;
                                        if (r8 != 0) {
                                            r8.a(r7, thread, th, strA, strA3, z6);
                                            com.apm.insight.a.a("[uncaughtException] mLaunchCrashDisposer " + th.toString());
                                            ValueOf = ValueOf;
                                            r6 = r6;
                                            r7 = r7;
                                        }
                                    }
                                }
                                if (!z6) {
                                    if (ValueOf != 0 && !z2) {
                                        a(thread, th, z5, r7);
                                    }
                                    e();
                                    d();
                                    c(thread, th);
                                    return null;
                                }
                                synchronized (this) {
                                    this.f -= r6;
                                    this.e -= r6;
                                }
                                return g();
                            } catch (Throwable th5) {
                                th2 = th5;
                                z4 = z6;
                                r2 = ValueOf;
                                r4 = r6;
                                r5 = r7;
                                try {
                                    if (!com.apm.insight.l.m.c(th2)) {
                                        com.apm.insight.a.a(th2);
                                    }
                                    if (!z4) {
                                        if (r2 != 0) {
                                            a(thread, th, z5, r5);
                                        }
                                        e();
                                    } else {
                                        synchronized (this) {
                                            this.f -= r4;
                                            this.e -= r4;
                                            return g();
                                        }
                                    }
                                } catch (Throwable th6) {
                                    if (!z4) {
                                        try {
                                            if (r2 != 0 && !z2) {
                                                a(thread, th, z5, r5);
                                            }
                                            e();
                                            d();
                                            c(thread, th);
                                        } catch (Throwable unused4) {
                                        }
                                        throw th6;
                                    }
                                    synchronized (this) {
                                        this.f -= r4;
                                        this.e -= r4;
                                        return g();
                                    }
                                }
                            }
                        } catch (Throwable th7) {
                            th2 = th7;
                            ValueOf = z;
                            r7 = jCurrentTimeMillis;
                            r6 = 1;
                            z4 = z6;
                            r2 = ValueOf;
                            r4 = r6;
                            r5 = r7;
                            try {
                                if (!com.apm.insight.l.m.c(th2)) {
                                    com.apm.insight.a.a(th2);
                                }
                                if (!z4) {
                                    if (r2 != 0) {
                                        a(thread, th, z5, r5);
                                    }
                                    e();
                                    d();
                                    c(thread, th);
                                    return null;
                                }
                                synchronized (this) {
                                    this.f -= r4;
                                    this.e -= r4;
                                    return g();
                                }
                            } catch (Throwable th8) {
                                if (!z4) {
                                    try {
                                        if (r2 != 0 && !z2) {
                                            a(thread, th, z5, r5);
                                        }
                                        e();
                                        d();
                                        c(thread, th);
                                    } catch (Throwable unused5) {
                                    }
                                    throw th8;
                                }
                                synchronized (this) {
                                    this.f -= r4;
                                    this.e -= r4;
                                    return g();
                                }
                            }
                        }
                    } catch (Throwable th9) {
                        th2 = th9;
                        ValueOf = z;
                        r7 = jCurrentTimeMillis;
                        r6 = 1;
                        z2 = false;
                    }
                } catch (Throwable th10) {
                    th2 = th10;
                    r2 = z;
                    r5 = jCurrentTimeMillis;
                    r4 = 1;
                    z2 = false;
                }
            } catch (Throwable unused6) {
            }
        } catch (Throwable th11) {
            th2 = th11;
            z2 = false;
            r2 = z;
            r5 = jCurrentTimeMillis;
            r4 = 1;
        }
    }

    public static boolean b() {
        return i;
    }

    private String a(File file, Throwable th, Thread thread, boolean z) {
        String absolutePath = file.getAbsolutePath();
        this.h.put(file.getName(), file);
        try {
            file.getParentFile().mkdirs();
            file.createNewFile();
            NativeImpl.c(absolutePath);
        } catch (Throwable unused) {
        }
        String strA = null;
        if (z) {
            int iH = NativeImpl.h(absolutePath);
            if (iH > 0) {
                try {
                    NativeImpl.a(iH, com.apm.insight.l.a.c(e.g()));
                    NativeImpl.a(iH, "\n");
                    NativeImpl.a(iH, th.getMessage());
                    NativeImpl.a(iH, "\n");
                    NativeImpl.a(iH, th.getClass().getName());
                    if (th.getMessage() != null) {
                        NativeImpl.a(iH, ": ");
                        NativeImpl.a(iH, th.getMessage());
                    }
                    NativeImpl.a(iH, "\n");
                    NativeImpl.a(iH, thread.getName());
                    NativeImpl.a(iH, "\n");
                } catch (Throwable unused2) {
                }
                try {
                    NativeImpl.a(iH, "stack:");
                    NativeImpl.a(iH, "\n");
                } catch (Throwable unused3) {
                }
                com.apm.insight.l.m.a(th, iH);
                NativeImpl.b(iH);
            }
        } else {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file, true);
                try {
                    fileOutputStream.write((com.apm.insight.l.a.c(e.g()) + "\n").getBytes());
                    fileOutputStream.write((th.getMessage() + "\n").getBytes());
                    fileOutputStream.write((th + "\n").getBytes());
                    fileOutputStream.write((thread.getName() + "\n").getBytes());
                } catch (Throwable unused4) {
                }
                try {
                    fileOutputStream.write("stack:\n".getBytes());
                } catch (Throwable unused5) {
                }
                try {
                    strA = com.apm.insight.l.m.a(th, new PrintStream(fileOutputStream), Looper.getMainLooper() == Looper.myLooper() ? new com.apm.insight.l.e.a() { // from class: com.apm.insight.g.a.1
                        private boolean a = false;

                        public final boolean a(String str) {
                            if (!this.a && str.contains("android.os.Looper.loop")) {
                                this.a = true;
                            }
                            return !this.a;
                        }
                    } : new com.apm.insight.l.e.a());
                    com.apm.insight.a.a(fileOutputStream);
                } catch (Throwable th2) {
                    try {
                        th.printStackTrace(new PrintStream(fileOutputStream));
                    } catch (Throwable th3) {
                        try {
                            fileOutputStream.write("err:\n".getBytes());
                            fileOutputStream.write((th2 + "\n").getBytes());
                            fileOutputStream.write((th3 + "\n").getBytes());
                        } catch (Throwable unused6) {
                        }
                    }
                }
                com.apm.insight.a.a(fileOutputStream);
            } catch (Throwable unused7) {
            }
        }
        return strA;
    }

    public final void a(Thread thread, Throwable th, boolean z, com.apm.insight.entity.a aVar) {
        List<ICrashCallback> listC;
        CrashType crashType;
        if (z) {
            listC = l.a().b();
            crashType = CrashType.LAUNCH;
        } else {
            listC = l.a().c();
            crashType = CrashType.JAVA;
        }
        for (ICrashCallback iCrashCallback : listC) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            try {
                if (iCrashCallback instanceof com.apm.insight.b) {
                    ((com.apm.insight.b) iCrashCallback).a(crashType, com.apm.insight.l.m.a(th), thread, this.k);
                } else {
                    iCrashCallback.onCrash(crashType, com.apm.insight.l.m.a(th), thread);
                }
                aVar.b("callback_cost_" + iCrashCallback.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
            } catch (Throwable th2) {
                com.apm.insight.a.b(th2);
                aVar.b("callback_err_" + iCrashCallback.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
            }
        }
    }

    private void a(Thread thread, Throwable th, boolean z, long j2) {
        List<IOOMCallback> listA = l.a().a();
        CrashType crashType = z ? CrashType.LAUNCH : CrashType.JAVA;
        for (IOOMCallback iOOMCallback : listA) {
            try {
                if (iOOMCallback instanceof com.apm.insight.b) {
                    ((com.apm.insight.b) iOOMCallback).a(crashType, th, thread, j2, this.k);
                } else {
                    iOOMCallback.onCrash(crashType, th, thread, j2);
                }
            } catch (Throwable th2) {
                com.apm.insight.a.b(th2);
            }
        }
    }

    public final void a(String str) {
        this.g.put(str, new Object());
    }

    public static void a(final Throwable th) {
        if (th == null) {
            return;
        }
        try {
            m.a().a(new Runnable() { // from class: com.apm.insight.g.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        com.apm.insight.entity.a aVarA = com.apm.insight.entity.a.a(System.currentTimeMillis(), e.g(), th);
                        aVarA.a("userdefine", 1);
                        com.apm.insight.entity.a aVarA2 = f.a().a(CrashType.CUSTOM_JAVA, aVarA);
                        if (aVarA2 != null) {
                            com.apm.insight.k.d.a().c(aVarA2.c());
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public static void a(long j2) {
        l = j2;
    }
}
