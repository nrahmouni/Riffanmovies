package sg.bigo.ads.controller.e;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import sg.bigo.ads.BigoAdSdk;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdConfig;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.a.j;
import sg.bigo.ads.api.a.l;
import sg.bigo.ads.api.core.r;
import sg.bigo.ads.common.utils.k;
import sg.bigo.ads.common.utils.p;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.t;
import sg.bigo.ads.core.e.a.c.AnonymousClass3;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a implements sg.bigo.ads.controller.e<sg.bigo.ads.api.b, sg.bigo.ads.api.core.c, l>, sg.bigo.ads.controller.f.a.InterfaceC0029a {

    @NonNull
    public final Context a;
    public final sg.bigo.ads.controller.b.d b;
    public final sg.bigo.ads.controller.b.h c;
    public final sg.bigo.ads.controller.a.b d;

    @NonNull
    public final d e;

    @NonNull
    public final e f;

    @Nullable
    public f g;
    public final LinkedList<C0028a<? extends sg.bigo.ads.api.b>> h;
    public final SparseArray<C0028a<sg.bigo.ads.controller.g.i>> i;
    public long j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final b f45l;
    private Context n;
    private final sg.bigo.ads.controller.b o;
    private final AtomicBoolean m = new AtomicBoolean(false);
    public boolean k = true;

    /* JADX INFO: renamed from: sg.bigo.ads.controller.e.a$4, reason: invalid class name */
    public class AnonymousClass4 implements sg.bigo.ads.common.n.a {
        public AnonymousClass4() {
        }

        public final void a(Throwable th2) {
            sg.bigo.ads.core.d.b.a(3000, 10100, Log.getStackTraceString(th2));
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.controller.e.a$5, reason: invalid class name */
    public class AnonymousClass5 implements Runnable {
        public final /* synthetic */ Runnable a;

        public AnonymousClass5(Runnable runnable) {
            this.a = runnable;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0225 */
        /* JADX WARN: Code duplicated, block: B:25:0x022b */
        /* JADX WARN: Code duplicated, block: B:28:0x0253 */
        /* JADX WARN: Code duplicated, block: B:29:0x0259 */
        /* JADX WARN: Code duplicated, block: B:32:0x02a1 */
        /* JADX WARN: Code duplicated, block: B:33:0x02a6 */
        /* JADX WARN: Code duplicated, block: B:36:0x02f2 */
        /* JADX WARN: Code duplicated, block: B:39:0x0390 */
        /* JADX WARN: Code duplicated, block: B:42:0x03a5 */
        @Override // java.lang.Runnable
        public final void run() {
            String str;
            sg.bigo.ads.core.d.c cVarA;
            Context context;
            sg.bigo.ads.core.d.a.a aVar;
            sg.bigo.ads.controller.d.f fVar;
            d dVar;
            sg.bigo.ads.core.b.b bVarA;
            Context context2;
            sg.bigo.ads.core.b.a.a aVar2;
            sg.bigo.ads.controller.d.b bVar;
            d dVar2;
            sg.bigo.ads.common.h.a.a aVar3;
            j jVarN;
            sg.bigo.ads.core.player.b bVarA2;
            Context context3;
            boolean zA;
            Runnable runnable;
            final a aVar4 = a.this;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            HashMap map = new HashMap();
            d dVar3 = aVar4.e;
            dVar3.d = dVar3.b.getPackageName();
            dVar3.e = sg.bigo.ads.common.utils.c.a(dVar3.b);
            dVar3.f = sg.bigo.ads.common.utils.c.b(dVar3.b);
            dVar3.g = sg.bigo.ads.common.aa.b.b(dVar3.b);
            dVar3.h = q.d(Build.MANUFACTURER);
            dVar3.i = q.d(Build.MODEL);
            dVar3.j = sg.bigo.ads.common.aa.b.d(dVar3.b);
            Point pointD = sg.bigo.ads.common.utils.e.d(dVar3.b);
            dVar3.k = pointD.x + "x" + pointD.y;
            float fA = sg.bigo.ads.common.utils.e.a(dVar3.b);
            dVar3.l = (int) (10.0f * fA);
            if (fA > 0.0f) {
                dVar3.m = Math.round(pointD.x / fA) + "x" + Math.round(pointD.y / fA);
            }
            PackageInfo packageInfoE = sg.bigo.ads.common.utils.c.e(dVar3.b, "com.google.android.gms");
            if (packageInfoE != null) {
                dVar3.n = packageInfoE.versionName;
            }
            dVar3.o = sg.bigo.ads.common.aa.b.f(dVar3.b);
            dVar3.p = sg.bigo.ads.common.aa.a.a();
            dVar3.q = sg.bigo.ads.common.aa.a.b();
            dVar3.r = p.b(dVar3.b);
            dVar3.t = sg.bigo.ads.common.utils.c.f(dVar3.b, dVar3.d);
            dVar3.s = sg.bigo.ads.common.z.a.a();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            map.put("1", String.valueOf(jElapsedRealtime3));
            sg.bigo.ads.common.t.a.a(0, 3, "AdController", "The init step 1 cost: " + String.valueOf(jElapsedRealtime3));
            sg.bigo.ads.a aVarA = BigoAdSdk.a(aVar4.a);
            if (q.a(aVarA.a)) {
                aVarA.a = aVar4.e.a.getAppKey();
            }
            long jElapsedRealtime4 = SystemClock.elapsedRealtime();
            long jElapsedRealtime5 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
            map.put("2", String.valueOf(jElapsedRealtime5));
            sg.bigo.ads.common.t.a.a(0, 3, "AdController", "The init step 2 cost: " + String.valueOf(jElapsedRealtime5));
            if (TextUtils.equals(aVar4.e.a.getAppKey(), aVarA.a)) {
                aVar4.d.a.b(aVar4.a);
                aVar4.b.b(aVar4.a);
                aVar4.c.b(aVar4.a);
            }
            long jElapsedRealtime6 = SystemClock.elapsedRealtime();
            long jElapsedRealtime7 = SystemClock.elapsedRealtime() - jElapsedRealtime4;
            map.put("3", String.valueOf(jElapsedRealtime7));
            sg.bigo.ads.common.t.a.a(0, 3, "AdController", "The init step 3 cost: " + String.valueOf(jElapsedRealtime7));
            aVar4.b.B();
            h.a().a(aVar4.b.J());
            sg.bigo.ads.common.g.a.a.a(aVar4.a, new sg.bigo.ads.common.g.a.a.a() { // from class: sg.bigo.ads.controller.e.a.7
                public final void a() {
                    sg.bigo.ads.common.g.a.a.b("tb_addata", "end_time < " + System.currentTimeMillis(), null);
                    t.a();
                }

                public final void a(String str2) {
                    sg.bigo.ads.core.d.b.a(3000, 10101, str2);
                }
            });
            long jElapsedRealtime8 = SystemClock.elapsedRealtime();
            long jElapsedRealtime9 = SystemClock.elapsedRealtime() - jElapsedRealtime6;
            map.put("4", String.valueOf(jElapsedRealtime9));
            sg.bigo.ads.common.t.a.a(0, 3, "AdController", "The init step 4 cost: " + String.valueOf(jElapsedRealtime9));
            sg.bigo.ads.core.e.a.c cVarA2 = sg.bigo.ads.core.e.a.c.a();
            Context context4 = aVar4.a;
            r rVar = aVar4.b.a;
            sg.bigo.ads.controller.d.d dVar4 = new sg.bigo.ads.controller.d.d(aVar4.d);
            cVarA2.e = context4;
            if (!cVarA2.b.getAndSet(true)) {
                cVarA2.c = rVar;
                cVarA2.d = dVar4;
                if (rVar.a) {
                    sg.bigo.ads.common.n.d.a(1, cVarA2.new AnonymousClass3());
                } else {
                    str = "config invalid";
                }
                cVarA = sg.bigo.ads.core.d.c.a();
                context = aVar4.a;
                aVar = aVar4.b.f;
                fVar = new sg.bigo.ads.controller.d.f(aVar4.e, aVar4.d);
                dVar = aVar4.e;
                if (cVarA.c.getAndSet(true)) {
                    sg.bigo.ads.common.t.a.a(0, 3, "Stats", "already init.");
                } else {
                    cVarA.a = aVar;
                    cVarA.d = dVar;
                    cVarA.b = new sg.bigo.ads.core.d.b.b(context, aVar, fVar, dVar);
                }
                bVarA = sg.bigo.ads.core.b.b.a();
                context2 = aVar4.a;
                aVar2 = aVar4.b.g;
                bVar = new sg.bigo.ads.controller.d.b(aVar4.e, aVar4.d);
                dVar2 = aVar4.e;
                if (bVarA.b.getAndSet(true)) {
                    sg.bigo.ads.common.t.a.a(0, 3, "Callback", "already init.");
                } else {
                    bVarA.a = new sg.bigo.ads.core.b.b.a(context2, aVar2, bVar, dVar2);
                }
                sg.bigo.ads.common.form.b bVarA3 = sg.bigo.ads.common.form.b.a();
                sg.bigo.ads.controller.d.c cVar = new sg.bigo.ads.controller.d.c(aVar4.e, aVar4.d);
                bVarA3.a.set(true);
                bVarA3.b = cVar;
                sg.bigo.ads.core.d.a.a().a = new sg.bigo.ads.controller.d.e(aVar4.e, aVar4.d);
                sg.bigo.ads.controller.b.d dVar5 = aVar4.b;
                aVar3 = dVar5.e;
                jVarN = dVar5.n();
                bVarA2 = sg.bigo.ads.core.player.b.a();
                context3 = aVar4.a;
                zA = jVarN.a(12);
                bVarA2.c = context3;
                if (bVarA2.b.getAndSet(true)) {
                    sg.bigo.ads.common.h.b.a("already init.", null);
                } else {
                    bVarA2.i = aVar3;
                    bVarA2.g = new sg.bigo.ads.common.h.b(context3, aVar3, zA, bVarA2);
                    bVarA2.h = new sg.bigo.ads.core.player.a(bVarA2);
                    bVarA2.d = new ArrayList();
                    bVarA2.e = new ArrayList();
                    bVarA2.f = new Hashtable();
                    bVarA2.c();
                    sg.bigo.ads.common.p.h.a.a.a(aVar3);
                    sg.bigo.ads.common.p.d.a.a().a(aVar3);
                    sg.bigo.ads.common.p.h.a.a.d(context3);
                    sg.bigo.ads.common.p.d.a.a().d(context3);
                }
                if (jVarN.a(15)) {
                    sg.bigo.ads.common.aa.b.i(aVar4.a);
                }
                long jElapsedRealtime10 = SystemClock.elapsedRealtime();
                long jElapsedRealtime11 = SystemClock.elapsedRealtime() - jElapsedRealtime8;
                map.put("5", String.valueOf(jElapsedRealtime11));
                sg.bigo.ads.common.t.a.a(0, 3, "AdController", "The init step 5 cost: " + String.valueOf(jElapsedRealtime11));
                sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.controller.e.a.8
                    @Override // java.lang.Runnable
                    public final void run() {
                        sg.bigo.ads.core.c.c cVar2 = sg.bigo.ads.core.c.c.a.a;
                        a aVar5 = a.this;
                        cVar2.a(aVar5.a, aVar5.b.I());
                    }
                });
                long jElapsedRealtime12 = SystemClock.elapsedRealtime();
                long jElapsedRealtime13 = SystemClock.elapsedRealtime() - jElapsedRealtime10;
                map.put("6", String.valueOf(jElapsedRealtime13));
                sg.bigo.ads.common.t.a.a(0, 3, "AdController", "The init step 6 cost: " + String.valueOf(jElapsedRealtime13));
                sg.bigo.ads.controller.f.a.a(aVar4.a, aVar4);
                sg.bigo.ads.common.aa.b.g(aVar4.a);
                aVar4.f45l.a();
                aVar4.d.a(8000L, "[sdk init]");
                long jElapsedRealtime14 = SystemClock.elapsedRealtime() - jElapsedRealtime12;
                map.put("7", String.valueOf(jElapsedRealtime14));
                sg.bigo.ads.common.t.a.a(0, 3, "AdController", "The init step 7 cost: " + String.valueOf(jElapsedRealtime14));
                if (sg.bigo.ads.api.a.i.a.x()) {
                    sg.bigo.ads.controller.a.b.d.a.a().a(aVar4.d, aVar4.e, aVar4.b, aVar4.c, aVar4.f);
                }
                runnable = this.a;
                if (runnable != null) {
                    runnable.run();
                }
                a.a(a.this, 0, map);
            }
            str = "already init";
            sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", str);
            cVarA = sg.bigo.ads.core.d.c.a();
            context = aVar4.a;
            aVar = aVar4.b.f;
            fVar = new sg.bigo.ads.controller.d.f(aVar4.e, aVar4.d);
            dVar = aVar4.e;
            if (cVarA.c.getAndSet(true)) {
                sg.bigo.ads.common.t.a.a(0, 3, "Stats", "already init.");
            } else {
                cVarA.a = aVar;
                cVarA.d = dVar;
                cVarA.b = new sg.bigo.ads.core.d.b.b(context, aVar, fVar, dVar);
            }
            bVarA = sg.bigo.ads.core.b.b.a();
            context2 = aVar4.a;
            aVar2 = aVar4.b.g;
            bVar = new sg.bigo.ads.controller.d.b(aVar4.e, aVar4.d);
            dVar2 = aVar4.e;
            if (bVarA.b.getAndSet(true)) {
                sg.bigo.ads.common.t.a.a(0, 3, "Callback", "already init.");
            } else {
                bVarA.a = new sg.bigo.ads.core.b.b.a(context2, aVar2, bVar, dVar2);
            }
            sg.bigo.ads.common.form.b bVarA4 = sg.bigo.ads.common.form.b.a();
            sg.bigo.ads.controller.d.c cVar2 = new sg.bigo.ads.controller.d.c(aVar4.e, aVar4.d);
            bVarA4.a.set(true);
            bVarA4.b = cVar2;
            sg.bigo.ads.core.d.a.a().a = new sg.bigo.ads.controller.d.e(aVar4.e, aVar4.d);
            sg.bigo.ads.controller.b.d dVar6 = aVar4.b;
            aVar3 = dVar6.e;
            jVarN = dVar6.n();
            bVarA2 = sg.bigo.ads.core.player.b.a();
            context3 = aVar4.a;
            zA = jVarN.a(12);
            bVarA2.c = context3;
            if (bVarA2.b.getAndSet(true)) {
                sg.bigo.ads.common.h.b.a("already init.", null);
            } else {
                bVarA2.i = aVar3;
                bVarA2.g = new sg.bigo.ads.common.h.b(context3, aVar3, zA, bVarA2);
                bVarA2.h = new sg.bigo.ads.core.player.a(bVarA2);
                bVarA2.d = new ArrayList();
                bVarA2.e = new ArrayList();
                bVarA2.f = new Hashtable();
                bVarA2.c();
                sg.bigo.ads.common.p.h.a.a.a(aVar3);
                sg.bigo.ads.common.p.d.a.a().a(aVar3);
                sg.bigo.ads.common.p.h.a.a.d(context3);
                sg.bigo.ads.common.p.d.a.a().d(context3);
            }
            if (jVarN.a(15)) {
                sg.bigo.ads.common.aa.b.i(aVar4.a);
            }
            long jElapsedRealtime15 = SystemClock.elapsedRealtime();
            long jElapsedRealtime16 = SystemClock.elapsedRealtime() - jElapsedRealtime8;
            map.put("5", String.valueOf(jElapsedRealtime16));
            sg.bigo.ads.common.t.a.a(0, 3, "AdController", "The init step 5 cost: " + String.valueOf(jElapsedRealtime16));
            sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.controller.e.a.8
                @Override // java.lang.Runnable
                public final void run() {
                    sg.bigo.ads.core.c.c cVar3 = sg.bigo.ads.core.c.c.a.a;
                    a aVar5 = a.this;
                    cVar3.a(aVar5.a, aVar5.b.I());
                }
            });
            long jElapsedRealtime17 = SystemClock.elapsedRealtime();
            long jElapsedRealtime18 = SystemClock.elapsedRealtime() - jElapsedRealtime15;
            map.put("6", String.valueOf(jElapsedRealtime18));
            sg.bigo.ads.common.t.a.a(0, 3, "AdController", "The init step 6 cost: " + String.valueOf(jElapsedRealtime18));
            sg.bigo.ads.controller.f.a.a(aVar4.a, aVar4);
            sg.bigo.ads.common.aa.b.g(aVar4.a);
            aVar4.f45l.a();
            aVar4.d.a(8000L, "[sdk init]");
            long jElapsedRealtime19 = SystemClock.elapsedRealtime() - jElapsedRealtime17;
            map.put("7", String.valueOf(jElapsedRealtime19));
            sg.bigo.ads.common.t.a.a(0, 3, "AdController", "The init step 7 cost: " + String.valueOf(jElapsedRealtime19));
            if (sg.bigo.ads.api.a.i.a.x()) {
                sg.bigo.ads.controller.a.b.d.a.a().a(aVar4.d, aVar4.e, aVar4.b, aVar4.c, aVar4.f);
            }
            runnable = this.a;
            if (runnable != null) {
                runnable.run();
            }
            a.a(a.this, 0, map);
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.controller.e.a$6, reason: invalid class name */
    public class AnonymousClass6 implements sg.bigo.ads.common.n.a {
        public AnonymousClass6() {
        }

        public final void a(Throwable th2) {
            String name = Thread.currentThread().getName();
            if (name.contains("ReportNet") || name.contains("Stat-Worker")) {
                return;
            }
            sg.bigo.ads.core.d.b.a(3000, 10100, Log.getStackTraceString(th2));
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.controller.e.a$9, reason: invalid class name */
    public class AnonymousClass9 implements Runnable {
        public final /* synthetic */ sg.bigo.ads.api.b a;
        public final /* synthetic */ C0028a b;

        public AnonymousClass9(sg.bigo.ads.api.b bVar, C0028a c0028a) {
            this.a = bVar;
            this.b = c0028a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.f()) {
                ((sg.bigo.ads.api.b) this.b.a).b(0);
                a.a(a.this, this.b);
            } else {
                a.this.f45l.b();
                a.this.f.a(new e.a() { // from class: sg.bigo.ads.controller.e.a.9.1
                    /* JADX WARN: Multi-variable type inference failed */
                    public final void a(int i) {
                        a.a(a.this, 1, (Map) null);
                        ((sg.bigo.ads.api.b) AnonymousClass9.this.b.a).b(i);
                        AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                        a.a(a.this, anonymousClass9.b);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public final void a(int i, int i2, String str) {
                        ((sg.bigo.ads.api.b) AnonymousClass9.this.b.a).b(i);
                        if (a.this.b.N()) {
                            AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                            a.a(a.this, anonymousClass9.b);
                        } else {
                            AnonymousClass9 anonymousClass10 = AnonymousClass9.this;
                            a.this.a(anonymousClass10.b, 1008, i2, str);
                        }
                    }
                }, 1);
            }
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.controller.e.a$a, reason: collision with other inner class name */
    public static class C0028a<T> {

        @NonNull
        public final T a;

        @NonNull
        public final sg.bigo.ads.controller.c b;
        public boolean c;
        public boolean d;
        public int e;
        public int f;
        public sg.bigo.ads.api.core.q g;

        private C0028a(@NonNull T t3, @NonNull sg.bigo.ads.controller.c cVar) {
            this.e = 1;
            this.f = 0;
            this.a = t3;
            this.b = cVar;
        }

        public /* synthetic */ C0028a(Object obj, sg.bigo.ads.controller.c cVar, byte b) {
            this(obj, cVar);
        }
    }

    public class b implements Runnable {
        private volatile int b = 0;
        private boolean c = true;

        public b() {
        }

        public static /* synthetic */ void a(b bVar) {
            if (bVar.b == 2) {
                sg.bigo.ads.common.t.a.a(0, 3, "PrefetchConfigTask", "Task resumed.");
                bVar.a();
            }
        }

        public final void a() {
            if (this.b == 0 || this.b == 2) {
                sg.bigo.ads.common.t.a.a(0, 3, "PrefetchConfigTask", "Task set.");
                sg.bigo.ads.common.n.d.a(3, this, 5000L);
                this.b = 1;
            }
        }

        public final void b() {
            if (this.b == 1 || this.b == 2) {
                if (this.b == 1) {
                    sg.bigo.ads.common.n.d.a(this);
                }
                sg.bigo.ads.common.t.a.a(0, 3, "PrefetchConfigTask", "Task canceled.");
                this.b = 3;
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!sg.bigo.ads.common.f.b.e()) {
                b();
                return;
            }
            if (!this.c || a.this.k) {
                sg.bigo.ads.common.t.a.a(0, 3, "PrefetchConfigTask", "Start to execute task.");
                this.b = 4;
                a.this.f.a(new e.a() { // from class: sg.bigo.ads.controller.e.a.b.1
                    public final void a(int i) {
                        a.a(a.this, 1, (Map) null);
                    }

                    public final void a(int i, int i2, String str) {
                    }
                }, 0);
            } else {
                this.c = false;
                sg.bigo.ads.common.t.a.b("PrefetchConfigTask", "The network is unavailable now. Task paused.");
                this.b = 2;
            }
        }
    }

    public a(@NonNull Context context, @NonNull AdConfig adConfig) {
        sg.bigo.ads.controller.b bVar = new sg.bigo.ads.controller.b() { // from class: sg.bigo.ads.controller.e.a.1
            public final void a(int i, int i2, int i3, @NonNull String str, @Nullable Object obj) {
                sg.bigo.ads.common.t.a.a(0, "AdController", "sdk config fetch error, seq=" + i + ", code=" + i2 + ", subCode=" + i3 + ", message=" + str);
            }

            public final void a(int i, @NonNull String str) {
                sg.bigo.ads.common.t.a.a(0, 3, "AdController", "sdk config fetch success, seqId=" + i + ", data=" + str);
            }
        };
        this.o = bVar;
        this.a = context;
        sg.bigo.ads.controller.b.d dVar = new sg.bigo.ads.controller.b.d(context);
        this.b = dVar;
        sg.bigo.ads.api.a.i.a = dVar;
        sg.bigo.ads.controller.b.h hVar = new sg.bigo.ads.controller.b.h(context);
        this.c = hVar;
        d dVar2 = new d(context, adConfig, dVar);
        this.e = dVar2;
        sg.bigo.ads.controller.a.b bVar2 = new sg.bigo.ads.controller.a.b(context, dVar2, dVar);
        this.d = bVar2;
        bVar2.g = bVar;
        sg.bigo.ads.common.u.a.e.a(bVar2.a.m);
        sg.bigo.ads.common.u.g.a = new sg.bigo.ads.common.u.a.a(dVar2);
        this.f = new e(context, dVar, hVar, dVar2, bVar2);
        sg.bigo.ads.api.a.h hVar2 = sg.bigo.ads.api.a.i.a;
        if (hVar2 != null) {
            sg.bigo.ads.api.a.b bVarQ = hVar2.q();
            if (bVarQ instanceof sg.bigo.ads.controller.b.b) {
                ((sg.bigo.ads.controller.b.b) bVarQ).a = hVar;
            }
        }
        this.h = new LinkedList<>();
        this.i = new SparseArray<>();
        this.f45l = new b();
    }

    public static /* synthetic */ void a(a aVar, int i, Map map) {
        if (q.a(aVar.e.c.F()) || aVar.m.getAndSet(true)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jI = sg.bigo.ads.common.x.a.i();
        long jElapsedRealtime = aVar.j == 0 ? -1L : SystemClock.elapsedRealtime() - aVar.j;
        if (jCurrentTimeMillis - jI >= 300000) {
            sg.bigo.ads.core.d.b.a(jElapsedRealtime, i, sg.bigo.ads.common.x.a.r(), sg.bigo.ads.common.m.b.e(), (Map<String, String>) map);
            sg.bigo.ads.common.x.a.c(jCurrentTimeMillis);
            sg.bigo.ads.core.d.b.a();
            sg.bigo.ads.core.d.b.a(aVar.e);
        }
    }

    public static /* synthetic */ void a(a aVar, final C0028a c0028a) {
        if (aVar.b.H()) {
            sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.controller.e.a.10
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    Ad adA;
                    sg.bigo.ads.api.b bVar = (sg.bigo.ads.api.b) c0028a.a;
                    l lVarA = a.this.c.a(bVar);
                    if ((lVarA != null ? lVarA.w() : false) || bVar.g()) {
                        a.this.h.addFirst(c0028a);
                    } else {
                        if (lVarA != null && (adA = sg.bigo.ads.ad.b.a.a.a(lVarA)) != null) {
                            sg.bigo.ads.controller.c cVar = c0028a.b;
                            if ((cVar instanceof sg.bigo.ads.controller.a) && (((sg.bigo.ads.controller.a) cVar).a instanceof sg.bigo.ads.controller.d)) {
                                sg.bigo.ads.controller.c cVar2 = ((sg.bigo.ads.controller.a) cVar).a;
                                if (cVar2 instanceof sg.bigo.ads.controller.d) {
                                    ((sg.bigo.ads.controller.d) cVar2).a(lVarA, adA);
                                }
                            }
                        }
                        a.this.h.offer(c0028a);
                    }
                    a.this.a();
                }
            });
        } else {
            aVar.a(c0028a, AdError.ERROR_CODE_INTERNAL_ERROR, 10004, "The country where the ad request comes from is not supported, please change your country to RU or US and have a try. Besides, check your COPPA setup on bigo's console. The app will fail to send an ad request if it's targeted children under 13.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @WorkerThread
    public final void a() {
        C0028a<? extends sg.bigo.ads.api.b> c0028aPoll;
        int i;
        int i2;
        String str;
        sg.bigo.ads.controller.g.i cVar;
        boolean z;
        sg.bigo.ads.api.core.c cVarA;
        sg.bigo.ads.api.a.h hVar;
        int i3;
        sg.bigo.ads.api.a.h hVar2;
        while (this.i.size() < this.b.D() && (c0028aPoll = this.h.poll()) != null) {
            l lVarA = this.c.a((sg.bigo.ads.api.b) c0028aPoll.a);
            String str2 = ((sg.bigo.ads.api.b) c0028aPoll.a).b;
            byte b2 = 0;
            if (lVarA == null) {
                sg.bigo.ads.common.t.a.a(0, "AdController", "scheduleRequest error, slot is empty, slot id=" + ((sg.bigo.ads.api.b) c0028aPoll.a).a);
                i = 1014;
                i2 = 10006;
                str = "The slot id is inactive or invalid, please make sure the id is aligned with app id. If ids are correct, please wait for at least 30 minutes then try again";
            } else if (!lVarA.m()) {
                sg.bigo.ads.common.t.a.a(0, "AdController", "schedule next request, slot is disable, slot id=" + ((sg.bigo.ads.api.b) c0028aPoll.a).a);
                i = 1015;
                i2 = 10005;
                str = "The switch of the slot is turned off. Please check slot setup.";
            } else if (((sg.bigo.ads.api.b) c0028aPoll.a).a(lVarA.b())) {
                sg.bigo.ads.common.t.a.a(0, "AdController", "schedule next request, this slot id is ad type " + lVarA.b() + ", request as type " + ((sg.bigo.ads.api.b) c0028aPoll.a).c());
                i = 1016;
                i2 = 10007;
                str = "The ad type of this slot isn't consistent with the method to querying an ad.";
            } else {
                boolean zW = lVarA.w();
                if (!zW && !TextUtils.isEmpty(str2)) {
                    sg.bigo.ads.common.t.a.a(0, "AdController", "requsting an ordinary ad with server bidding payload.");
                }
                if (c0028aPoll.c && (hVar2 = sg.bigo.ads.api.a.i.a) != null && hVar2.q().f(lVarA.l()) > 1) {
                    sg.bigo.ads.common.t.a.a(0, "AdController", "schedule next request, slot is timeout, slot id=" + ((sg.bigo.ads.api.b) c0028aPoll.a).a);
                    i3 = 10207;
                } else {
                    if (!c0028aPoll.d || (hVar = sg.bigo.ads.api.a.i.a) == null || hVar.q().g(lVarA.l()) <= 1) {
                        if (sg.bigo.ads.api.core.b.d(lVarA.b())) {
                            sg.bigo.ads.common.x.a.j(lVarA.l());
                            int iA = lVarA.q().a("splash_impression_limit");
                            if (iA <= 0) {
                                z = true;
                            } else {
                                z = sg.bigo.ads.common.x.a.i(lVarA.l()) < iA;
                                if (!z) {
                                    sg.bigo.ads.common.t.a.b("AdController", "The maximum number of ad impressions for the day (" + iA + ") has been reached.");
                                }
                            }
                            if (!z) {
                                i = 1017;
                                i2 = 10008;
                                str = "The impressions of the ad has reached the limit. You can change this setup on bigo's console";
                            } else if (!zW && (cVarA = sg.bigo.ads.controller.c.a.a(lVarA, ((sg.bigo.ads.api.b) c0028aPoll.a).g)) != null) {
                                if (cVarA.J()) {
                                    sg.bigo.ads.controller.c.a.a(lVarA.l());
                                } else {
                                    sg.bigo.ads.common.t.a.a("AdController", "Succeed to load splash ads from local db.");
                                    sg.bigo.ads.api.core.g.a aVar = new sg.bigo.ads.api.core.g.a(cVarA, lVarA, (sg.bigo.ads.api.b) c0028aPoll.a, this.a, b());
                                    aVar.a = this.e;
                                    c0028aPoll.b.a(-1, c0028aPoll.a, new sg.bigo.ads.api.core.g[]{aVar.a()});
                                }
                            }
                        }
                        sg.bigo.ads.api.a.h hVar3 = sg.bigo.ads.api.a.i.a;
                        if (hVar3 != null && hVar3.t() && !this.k) {
                            a(c0028aPoll, AdError.ERROR_CODE_NETWORK_ERROR, 3006, "no network connection");
                            return;
                        }
                        sg.bigo.ads.controller.b.d dVar = this.b;
                        d dVar2 = this.e;
                        sg.bigo.ads.controller.a.b bVar = this.d;
                        sg.bigo.ads.api.b bVar2 = (sg.bigo.ads.api.b) c0028aPoll.a;
                        if (bVar2.e()) {
                            cVar = new sg.bigo.ads.controller.g.j(dVar, dVar2, bVar, bVar2, lVarA, this);
                        } else {
                            cVar = lVarA.w() ? new sg.bigo.ads.controller.g.c(dVar, dVar2, bVar2, lVarA, this) : new sg.bigo.ads.controller.g.b(dVar, dVar2, bVar, bVar2, lVarA, this);
                        }
                        this.i.put(cVar.a(), new C0028a<>(cVar, c0028aPoll.b, b2));
                        sg.bigo.ads.api.b.a aVar2 = ((sg.bigo.ads.api.b) c0028aPoll.a).g;
                        if (aVar2.k == 0) {
                            aVar2.k = System.currentTimeMillis();
                        }
                        c0028aPoll.e = 2;
                        if (cVar instanceof sg.bigo.ads.controller.g.b) {
                            c0028aPoll.g = ((sg.bigo.ads.controller.g.a) ((sg.bigo.ads.controller.g.b) cVar)).h;
                        }
                        cVar.b();
                        Map mapA = sg.bigo.ads.core.b.a.a("load", lVarA, (sg.bigo.ads.api.b) c0028aPoll.a, null, Integer.valueOf(lVarA.v()));
                        mapA.put("is_server_request", 1);
                        sg.bigo.ads.core.b.b.a().a("load", mapA);
                        return;
                    }
                    sg.bigo.ads.common.t.a.a(0, "AdController", "schedule next request, slot is loaded with cache, slot id=" + ((sg.bigo.ads.api.b) c0028aPoll.a).a);
                    i3 = 10208;
                }
                a(c0028aPoll, AdError.ERROR_CODE_TIMEOUT_STRATEGY, i3, "no fill");
            }
            a(c0028aPoll, i, i2, str);
        }
    }

    public final /* synthetic */ void a(final int i, final int i2, final int i3, @NonNull final String str, @Nullable Object obj) {
        final l lVar = (l) obj;
        sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.controller.e.a.3
            @Override // java.lang.Runnable
            public final void run() {
                C0028a<sg.bigo.ads.controller.g.i> c0028a = a.this.i.get(i);
                if (c0028a != null) {
                    sg.bigo.ads.api.b bVarK = c0028a.a.k();
                    a.this.i.remove(i);
                    int i4 = i2;
                    String str2 = str;
                    if (i4 == 1005) {
                        if (i3 == -6) {
                            i4 = AdError.ERROR_CODE_NO_FILL;
                            str2 = "The sdk integration and ad request are successful, but no ad wins at this time.";
                        } else {
                            str2 = "Error from server: " + str;
                        }
                    }
                    c0028a.b.a(i, i4, i3, str2, Pair.create(bVarK, lVar));
                }
                a.this.a();
            }
        });
    }

    public final /* synthetic */ void a(final int i, @NonNull Object obj, @NonNull Object[] objArr) {
        final sg.bigo.ads.api.b bVar = (sg.bigo.ads.api.b) obj;
        final sg.bigo.ads.api.core.c[] cVarArr = (sg.bigo.ads.api.core.c[]) objArr;
        sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.controller.e.a.2
            @Override // java.lang.Runnable
            public final void run() {
                C0028a<sg.bigo.ads.controller.g.i> c0028a = a.this.i.get(i);
                if (c0028a != null) {
                    a.this.i.remove(i);
                    if (!k.a(cVarArr)) {
                        sg.bigo.ads.api.core.g[] gVarArr = new sg.bigo.ads.api.core.g[cVarArr.length];
                        int i2 = 0;
                        while (true) {
                            sg.bigo.ads.api.core.c[] cVarArr2 = cVarArr;
                            if (i2 >= cVarArr2.length) {
                                break;
                            }
                            sg.bigo.ads.api.core.c cVar = cVarArr2[i2];
                            l lVarL = c0028a.a.l();
                            sg.bigo.ads.api.b bVar2 = bVar;
                            a aVar = a.this;
                            sg.bigo.ads.api.core.g.a aVar2 = new sg.bigo.ads.api.core.g.a(cVar, lVarL, bVar2, aVar.a, aVar.b());
                            aVar2.a = a.this.e;
                            gVarArr[i2] = aVar2.a();
                            if (sg.bigo.ads.api.core.b.d(cVar.x())) {
                                t.a();
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("slot", cVar.b());
                                contentValues.put("log_id", Long.valueOf(cVar.Z()));
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                contentValues.put("start_time", Long.valueOf(jCurrentTimeMillis));
                                contentValues.put("end_time", Long.valueOf((cVar.L() * 1000) + jCurrentTimeMillis));
                                JSONObject jSONObjectAf = cVar.af();
                                contentValues.put("ad_data", jSONObjectAf == null ? "" : jSONObjectAf.toString());
                                contentValues.put("mtime", Long.valueOf(jCurrentTimeMillis));
                                sg.bigo.ads.common.g.a.a.b("tb_addata", contentValues);
                            }
                            i2++;
                        }
                        c0028a.b.a(i, bVar, gVarArr);
                    }
                }
                a.this.a();
            }
        });
    }

    public final void a(String str, String str2) {
        this.d.a(str, str2);
    }

    public final void a(@NonNull final C0028a<? extends sg.bigo.ads.api.b> c0028a, final int i, final int i2, final String str) {
        sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.controller.e.a.11
            @Override // java.lang.Runnable
            public final void run() {
                c0028a.b.a(0, i, i2, str, new Pair(c0028a.a, null));
            }
        });
    }

    @Override // sg.bigo.ads.controller.f.a.InterfaceC0029a
    public final void a(boolean z) {
        this.k = z;
        if (z) {
            sg.bigo.ads.common.aa.b.a();
            b.a(this.f45l);
        }
    }

    public final Context b() {
        try {
            if (Build.VERSION.SDK_INT < 30) {
                return this.a;
            }
            Context context = this.n;
            if (context != null) {
                return context;
            }
            Context contextA = i.a(this.a.createDisplayContext(((DisplayManager) this.a.getSystemService(DisplayManager.class)).getDisplay(0)), AdError.ERROR_CODE_INVALID_REQUEST, null);
            this.n = contextA;
            return contextA;
        } catch (Throwable unused) {
            return this.a;
        }
    }
}
