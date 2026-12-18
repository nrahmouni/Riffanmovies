package dj;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import ej.j;
import ej.k;
import ej.m;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import tv.cjump.jni.NativeBitmapFactory;

/* JADX INFO: compiled from: CacheManagingDrawTask.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a extends e {
    public int v;
    public b w;
    public ej.e x;
    public final Object y;
    public int z;

    /* JADX INFO: renamed from: dj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CacheManagingDrawTask.java */
    public class RunnableC0001a implements Runnable {
        public RunnableC0001a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((e) a.this).e.e();
        }
    }

    /* JADX INFO: compiled from: CacheManagingDrawTask.java */
    public class b implements j {
        public HandlerThread a;
        public fj.e b = new fj.e();
        public fj.h c;
        public gj.b<fj.f> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f24e;
        public int f;
        public int g;
        public f h;
        public boolean i;

        /* JADX INFO: renamed from: dj.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CacheManagingDrawTask.java */
        public class C0002a extends k.c<ej.c> {
            public C0002a() {
            }

            /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
            public int a(ej.c cVar) {
                b.this.t(true, cVar, null);
                return 0;
            }
        }

        /* JADX INFO: renamed from: dj.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CacheManagingDrawTask.java */
        public class C0003b extends k.c<ej.c> {
            public C0003b() {
            }

            /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
            public int a(ej.c cVar) {
                if (cVar.r()) {
                    b.this.t(true, cVar, null);
                    return 2;
                }
                return 0;
            }
        }

        /* JADX INFO: compiled from: CacheManagingDrawTask.java */
        public class c extends k.c<ej.c> {
            public c() {
            }

            /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
            public int a(ej.c cVar) {
                if (!cVar.v()) {
                    return 1;
                }
                m mVar = cVar.x;
                if (((dj.e) a.this).a.z.c == -1 && mVar != null && !mVar.h() && mVar.size() / a.this.v < ((dj.e) a.this).a.z.d) {
                    return 0;
                }
                if (!b.this.i) {
                    synchronized (a.this.y) {
                        try {
                            try {
                                a.this.y.wait(30L);
                            } catch (InterruptedException e2) {
                                e2.printStackTrace();
                                return 1;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                b.this.t(false, cVar, null);
                return 2;
            }
        }

        /* JADX INFO: compiled from: CacheManagingDrawTask.java */
        public class d extends k.b<ej.c, ej.c> {
            public int a = 0;
            public ej.c b;
            public final /* synthetic */ int c;
            public final /* synthetic */ ej.c d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ boolean f25e;
            public final /* synthetic */ int f;

            public d(int i, ej.c cVar, boolean z, int i2) {
                this.c = i;
                this.d = cVar;
                this.f25e = z;
                this.f = i2;
            }

            /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
            public int a(ej.c cVar) {
                int i = this.a;
                this.a = i + 1;
                if (i >= this.c) {
                    return 1;
                }
                m mVarE = cVar.e();
                if (mVarE != null && mVarE.get() != null) {
                    float f = cVar.o;
                    ej.c cVar2 = this.d;
                    if (f == cVar2.o && cVar.p == cVar2.p && cVar.j == cVar2.j && cVar.l == cVar2.l && cVar.f == cVar2.f && cVar.c.equals(cVar2.c) && cVar.e == this.d.e) {
                        this.b = cVar;
                        return 1;
                    }
                    if (this.f25e) {
                        return 0;
                    }
                    if (!cVar.v()) {
                        return 1;
                    }
                    if (mVarE.h()) {
                        return 0;
                    }
                    float fD = mVarE.d() - this.d.o;
                    float fA = mVarE.a() - this.d.p;
                    if (fD >= 0.0f) {
                        int i2 = this.f;
                        if (fD <= i2 && fA >= 0.0f && fA <= i2) {
                            this.b = cVar;
                            return 1;
                        }
                    }
                }
                return 0;
            }

            /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
            public ej.c d() {
                return this.b;
            }
        }

        /* JADX INFO: compiled from: CacheManagingDrawTask.java */
        public class e extends k.c<ej.c> {
            public final /* synthetic */ int a;
            public final /* synthetic */ boolean b;

            public e(int i, boolean z) {
                this.a = i;
                this.b = z;
            }

            /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
            public int a(ej.c cVar) {
                if (b.this.i || b.this.f + this.a <= b.this.f24e) {
                    return 1;
                }
                if (!cVar.v() && !cVar.n()) {
                    return this.b ? 1 : 0;
                }
                b.this.t(false, cVar, null);
                return 2;
            }
        }

        /* JADX INFO: compiled from: CacheManagingDrawTask.java */
        public class f extends Handler {
            public boolean a;
            public boolean b;
            public boolean c;
            public boolean d;

            /* JADX INFO: renamed from: dj.a$b$f$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CacheManagingDrawTask.java */
            public class C0004a extends k.c<ej.c> {
                public C0004a() {
                }

                /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
                public int a(ej.c cVar) {
                    if (f.this.a || f.this.d) {
                        return 1;
                    }
                    if (!cVar.m()) {
                        DanmakuContext danmakuContext = ((dj.e) a.this).a;
                        danmakuContext.x.b(cVar, 0, 0, null, true, danmakuContext);
                    }
                    if (cVar.n()) {
                        return 0;
                    }
                    if (!cVar.p()) {
                        cVar.y(((dj.e) a.this).b, true);
                    }
                    if (!cVar.t()) {
                        cVar.z(((dj.e) a.this).b, true);
                    }
                    return 0;
                }
            }

            /* JADX INFO: renamed from: dj.a$b$f$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CacheManagingDrawTask.java */
            public class C0005b extends k.c<ej.c> {
                public int a = 0;
                public int b = 0;
                public final /* synthetic */ ej.c c;
                public final /* synthetic */ boolean d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f27e;
                public final /* synthetic */ long f;
                public final /* synthetic */ long g;
                public final /* synthetic */ long h;

                public C0005b(ej.c cVar, boolean z, int i, long j, long j2, long j3) {
                    this.c = cVar;
                    this.d = z;
                    this.f27e = i;
                    this.f = j;
                    this.g = j2;
                    this.h = j3;
                }

                /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
                public int a(ej.c cVar) {
                    if (f.this.a || f.this.d || this.c.b() < ((dj.e) a.this).g.a) {
                        return 1;
                    }
                    m mVarE = cVar.e();
                    if (mVarE != null && mVarE.get() != null) {
                        return 0;
                    }
                    if (!this.d && (cVar.v() || !cVar.r())) {
                        return 0;
                    }
                    if (!cVar.m()) {
                        DanmakuContext danmakuContext = ((dj.e) a.this).a;
                        danmakuContext.x.b(cVar, this.a, this.f27e, null, true, danmakuContext);
                    }
                    if (cVar.n == 0 && cVar.n()) {
                        return 0;
                    }
                    if (cVar.getType() == 1) {
                        int iB = (int) ((cVar.b() - this.f) / ((dj.e) a.this).a.y.f);
                        if (this.b == iB) {
                            this.a++;
                        } else {
                            this.a = 0;
                            this.b = iB;
                        }
                    }
                    if (!this.d && !f.this.b) {
                        try {
                            synchronized (a.this.y) {
                                a.this.y.wait(this.g);
                            }
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                            return 1;
                        }
                    }
                    f.this.g(cVar, false);
                    if (!this.d) {
                        long jB = kj.b.b() - this.h;
                        b bVar = b.this;
                        fj.d dVar = ((dj.e) a.this).a.y;
                        if (jB >= ((long) bVar.g) * 3800) {
                            return 1;
                        }
                    }
                    return 0;
                }
            }

            public void f() {
                sendEmptyMessage(1);
                sendEmptyMessageDelayed(4, ((dj.e) a.this).a.y.f);
            }

            public void k() {
                this.a = true;
                sendEmptyMessage(6);
            }

            public void o(long j) {
                removeMessages(3);
                this.c = true;
                sendEmptyMessage(18);
                a.this.x.update(((dj.e) a.this).g.a + j);
                sendEmptyMessage(3);
            }

            public void p() {
                this.d = true;
            }

            public f(Looper looper) {
                super(looper);
            }

            /* JADX WARN: Code duplicated, block: B:41:0x0127 */
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                switch (i) {
                    case 1:
                        b.this.v();
                        for (int i2 = 0; i2 < 300; i2++) {
                            b.this.d.a(new fj.f());
                        }
                        break;
                    case 2:
                        e((ej.c) message.obj);
                        return;
                    case 3:
                        removeMessages(3);
                        a aVar = a.this;
                        boolean z = !(((dj.e) aVar).e == null || ((dj.e) aVar).l) || this.c;
                        m(z);
                        if (z) {
                            this.c = false;
                        }
                        a aVar2 = a.this;
                        h.a aVar3 = ((dj.e) aVar2).e;
                        if (aVar3 == null || ((dj.e) aVar2).l) {
                            return;
                        }
                        aVar3.b();
                        ((dj.e) a.this).l = true;
                        return;
                    case 4:
                        b.this.r();
                        return;
                    case 5:
                        Long l = (Long) message.obj;
                        if (l != null) {
                            long jLongValue = l.longValue();
                            long j = a.this.x.a;
                            a.this.x.update(jLongValue);
                            this.c = true;
                            long jX = b.this.x();
                            if (jLongValue <= j) {
                                long j2 = jX - jLongValue;
                                b bVar = b.this;
                                if (j2 > ((dj.e) a.this).a.y.f) {
                                    b.this.v();
                                } else {
                                    bVar.r();
                                }
                            } else {
                                b.this.v();
                            }
                            m(true);
                            q();
                            return;
                        }
                        return;
                    case 6:
                        removeCallbacksAndMessages(null);
                        this.a = true;
                        b.this.u();
                        b.this.p();
                        getLooper().quit();
                        return;
                    case 7:
                        b.this.u();
                        ej.e eVar = a.this.x;
                        a aVar4 = a.this;
                        eVar.update(((dj.e) aVar4).g.a - ((dj.e) aVar4).a.y.f);
                        this.c = true;
                        return;
                    case 8:
                        b.this.v();
                        a.this.x.update(((dj.e) a.this).g.a);
                        return;
                    case 9:
                        b.this.v();
                        a.this.x.update(((dj.e) a.this).g.a);
                        a.this.f();
                        return;
                    default:
                        switch (i) {
                            case 17:
                                ej.c cVar = (ej.c) message.obj;
                                if (cVar != null) {
                                    m mVarE = cVar.e();
                                    if (!((cVar.I & 1) != 0) && mVarE != null && mVarE.get() != null && !mVarE.h()) {
                                        a aVar5 = a.this;
                                        cVar.x = kj.a.a(cVar, ((dj.e) aVar5).b, (fj.f) cVar.x, ((dj.e) aVar5).a.z.a);
                                        b.this.B(cVar, 0, true);
                                    } else if (cVar.y) {
                                        b.this.o(cVar);
                                        h(cVar);
                                    } else {
                                        if (mVarE != null && mVarE.h()) {
                                            mVarE.destroy();
                                        }
                                        b.this.t(true, cVar, null);
                                        e(cVar);
                                    }
                                }
                                break;
                            case 18:
                                this.d = false;
                                break;
                        }
                        return;
                }
                long jI = i();
                if (jI <= 0) {
                    jI = ((dj.e) a.this).a.y.f / 2;
                }
                sendEmptyMessageDelayed(16, jI);
            }

            public final long i() {
                long j = a.this.x.a;
                b bVar = b.this;
                a aVar = a.this;
                long j2 = ((dj.e) aVar).g.a;
                DanmakuContext danmakuContext = ((dj.e) aVar).a;
                if (j <= j2 - danmakuContext.y.f) {
                    if (danmakuContext.z.c != -1) {
                        bVar.v();
                    }
                    a.this.x.update(((dj.e) a.this).g.a);
                    sendEmptyMessage(3);
                    return 0L;
                }
                float fY = bVar.y();
                ej.c cVarFirst = b.this.b.first();
                long jB = cVarFirst != null ? cVarFirst.b() - ((dj.e) a.this).g.a : 0L;
                a aVar2 = a.this;
                long j3 = ((dj.e) aVar2).a.y.f;
                long j4 = 2 * j3;
                if (fY < 0.6f && jB > j3) {
                    aVar2.x.update(((dj.e) a.this).g.a);
                    removeMessages(3);
                    sendEmptyMessage(3);
                    return 0L;
                }
                if (fY > 0.4f && jB < (-j4)) {
                    removeMessages(4);
                    sendEmptyMessage(4);
                    return 0L;
                }
                if (fY >= 0.9f) {
                    return 0L;
                }
                long j5 = aVar2.x.a - ((dj.e) a.this).g.a;
                if (cVarFirst != null && cVarFirst.v()) {
                    a aVar3 = a.this;
                    if (j5 < (-((dj.e) aVar3).a.y.f)) {
                        aVar3.x.update(((dj.e) a.this).g.a);
                        sendEmptyMessage(8);
                        sendEmptyMessage(3);
                        return 0L;
                    }
                }
                if (j5 > j4) {
                    return 0L;
                }
                removeMessages(3);
                sendEmptyMessage(3);
                return 0L;
            }

            public void j(boolean z) {
                this.b = !z;
            }

            public final void l() {
                k kVarE;
                try {
                    a aVar = a.this;
                    long j = ((dj.e) aVar).g.a;
                    long j2 = ((dj.e) aVar).a.y.f;
                    kVarE = ((dj.e) aVar).c.e(j - j2, (2 * j2) + j);
                } catch (Exception unused) {
                    kVarE = null;
                }
                if (kVarE == null || kVarE.isEmpty()) {
                    return;
                }
                kVarE.g(new C0004a());
            }

            public final long m(boolean z) {
                k kVarE;
                boolean z2;
                l();
                long j = a.this.x.a - 30;
                b bVar = b.this;
                long j2 = j + (((dj.e) a.this).a.y.f * ((long) bVar.g));
                if (j2 < ((dj.e) a.this).g.a) {
                    return 0L;
                }
                long jB = kj.b.b();
                k kVar = null;
                int i = 0;
                boolean z3 = false;
                while (true) {
                    try {
                        boolean z4 = z3;
                        kVarE = ((dj.e) a.this).c.e(j, j2);
                        z2 = z4;
                    } catch (Exception unused) {
                        kj.b.a(10L);
                        kVarE = kVar;
                        z2 = true;
                    }
                    i++;
                    if (i >= 3 || kVarE != null || !z2) {
                        break;
                    }
                    k kVar2 = kVarE;
                    z3 = z2;
                    kVar = kVar2;
                }
                if (kVarE == null) {
                    a.this.x.update(j2);
                    return 0L;
                }
                ej.c cVarFirst = kVarE.first();
                ej.c cVarLast = kVarE.last();
                if (cVarFirst == null || cVarLast == null) {
                    a.this.x.update(j2);
                    return 0L;
                }
                long jB2 = cVarFirst.b();
                a aVar = a.this;
                long j3 = jB2 - ((dj.e) aVar).g.a;
                kVarE.g(new C0005b(cVarLast, z, kVarE.size(), j, z ? 0L : Math.min(100L, j3 < 0 ? 30L : ((j3 * 10) / ((dj.e) aVar).a.y.f) + 30), jB));
                long jB3 = kj.b.b() - jB;
                a.this.x.update(j2);
                return jB3;
            }

            public final void n(ej.c cVar, fj.f fVar) {
                if (fVar == null) {
                    fVar = (fj.f) cVar.x;
                }
                cVar.x = null;
                if (fVar == null) {
                    return;
                }
                fVar.destroy();
                b.this.d.a(fVar);
            }

            public void q() {
                sendEmptyMessage(18);
                this.a = false;
                removeMessages(16);
                sendEmptyMessage(16);
                sendEmptyMessageDelayed(4, ((dj.e) a.this).a.y.f);
            }

            public final void e(ej.c cVar) {
                if (!cVar.v()) {
                    if (cVar.b() <= a.this.x.a + ((dj.e) a.this).a.y.f || cVar.y) {
                        if (cVar.n == 0 && cVar.n()) {
                            return;
                        }
                        m mVarE = cVar.e();
                        if (mVarE == null || mVarE.get() == null) {
                            g(cVar, true);
                        }
                    }
                }
            }

            public final byte g(ej.c cVar, boolean z) {
                fj.f fVar;
                if (!cVar.p()) {
                    cVar.y(((dj.e) a.this).b, true);
                }
                fj.f fVar2 = null;
                try {
                    b bVar = b.this;
                    ej.c cVarW = bVar.w(cVar, true, ((dj.e) a.this).a.z.f);
                    if (cVarW != null) {
                        fVar = (fj.f) cVarW.x;
                    } else {
                        fVar = null;
                    }
                    try {
                        if (fVar != null) {
                            fVar.l();
                            cVar.x = fVar;
                            a.this.w.B(cVar, 0, z);
                            return (byte) 0;
                        }
                        b bVar2 = b.this;
                        ej.c cVarW2 = bVar2.w(cVar, false, ((dj.e) a.this).a.z.g);
                        if (cVarW2 != null) {
                            fVar = (fj.f) cVarW2.x;
                        }
                        if (fVar != null) {
                            cVarW2.x = null;
                            a aVar = a.this;
                            cVar.x = kj.a.a(cVar, ((dj.e) aVar).b, fVar, ((dj.e) aVar).a.z.a);
                            a.this.w.B(cVar, 0, z);
                            return (byte) 0;
                        }
                        int iF = kj.a.f((int) cVar.o, (int) cVar.p, ((dj.e) a.this).a.z.a / 8);
                        if (iF * 2 > a.this.v) {
                            return (byte) 1;
                        }
                        if (!z && b.this.f + iF > b.this.f24e) {
                            a.this.w.q(iF, false);
                            return (byte) 1;
                        }
                        fj.f fVar3 = (fj.f) b.this.d.acquire();
                        a aVar2 = a.this;
                        fj.f fVarA = kj.a.a(cVar, ((dj.e) aVar2).b, fVar3, ((dj.e) aVar2).a.z.a);
                        cVar.x = fVarA;
                        boolean zB = a.this.w.B(cVar, b.this.I(cVar), z);
                        if (!zB) {
                            n(cVar, fVarA);
                        }
                        return !zB ? (byte) 1 : (byte) 0;
                    } catch (Exception unused) {
                        fVar2 = fVar;
                        n(cVar, fVar2);
                        return (byte) 1;
                    } catch (OutOfMemoryError unused2) {
                        fVar2 = fVar;
                        n(cVar, fVar2);
                        return (byte) 1;
                    }
                } catch (Exception unused3) {
                } catch (OutOfMemoryError unused4) {
                }
            }

            public boolean h(ej.c cVar) {
                fj.f fVarA;
                if (!cVar.p()) {
                    cVar.y(((dj.e) a.this).b, true);
                }
                try {
                    fVarA = (fj.f) b.this.d.acquire();
                    try {
                        a aVar = a.this;
                        fVarA = kj.a.a(cVar, ((dj.e) aVar).b, fVarA, ((dj.e) aVar).a.z.a);
                        cVar.x = fVarA;
                        return true;
                    } catch (Exception unused) {
                        if (fVarA != null) {
                            b.this.d.a(fVarA);
                        }
                        cVar.x = null;
                        return false;
                    } catch (OutOfMemoryError unused2) {
                        if (fVarA != null) {
                            b.this.d.a(fVarA);
                        }
                        cVar.x = null;
                        return false;
                    }
                } catch (Exception unused3) {
                    fVarA = null;
                } catch (OutOfMemoryError unused4) {
                    fVarA = null;
                }
            }
        }

        public void n() {
            this.i = false;
            if (this.a == null) {
                HandlerThread handlerThread = new HandlerThread("DFM Cache-Building Thread");
                this.a = handlerThread;
                handlerThread.start();
            }
            if (this.h == null) {
                this.h = new f(this.a.getLooper());
            }
            this.h.f();
        }

        public void s() {
            this.i = true;
            synchronized (a.this.y) {
                a.this.y.notifyAll();
            }
            f fVar = this.h;
            if (fVar != null) {
                fVar.removeCallbacksAndMessages(null);
                this.h.k();
                this.h = null;
            }
            HandlerThread handlerThread = this.a;
            if (handlerThread != null) {
                try {
                    handlerThread.join();
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                this.a.quit();
                this.a = null;
            }
        }

        public b(int i, int i2) {
            fj.h hVar = new fj.h();
            this.c = hVar;
            this.d = gj.e.a(hVar, 800);
            this.i = false;
            this.f = 0;
            this.f24e = i;
            this.g = i2;
        }

        public void A(Runnable runnable) {
            f fVar = this.h;
            if (fVar == null) {
                return;
            }
            fVar.post(runnable);
        }

        public final boolean B(ej.c cVar, int i, boolean z) {
            if (i > 0) {
                q(i, z);
            }
            this.b.a(cVar);
            this.f += i;
            return true;
        }

        public void C(long j) {
            f fVar = this.h;
            if (fVar != null) {
                fVar.o(j);
            }
        }

        public void D() {
            f fVar = this.h;
            if (fVar == null) {
                return;
            }
            fVar.removeMessages(3);
            this.h.removeMessages(18);
            this.h.p();
            this.h.removeMessages(7);
            this.h.sendEmptyMessage(7);
        }

        public void E() {
            f fVar = this.h;
            if (fVar == null) {
                return;
            }
            fVar.removeMessages(4);
            this.h.sendEmptyMessage(4);
        }

        public void F() {
            f fVar = this.h;
            if (fVar == null) {
                return;
            }
            fVar.removeMessages(9);
            this.h.sendEmptyMessage(9);
        }

        public void G() {
            f fVar = this.h;
            if (fVar != null) {
                fVar.q();
            } else {
                n();
            }
        }

        public void H(long j) {
            f fVar = this.h;
            if (fVar == null) {
                return;
            }
            fVar.p();
            this.h.removeMessages(3);
            this.h.obtainMessage(5, Long.valueOf(j)).sendToTarget();
        }

        public int I(ej.c cVar) {
            m mVar = cVar.x;
            if (mVar == null || mVar.h()) {
                return 0;
            }
            return cVar.x.size();
        }

        public void a(ej.c cVar) {
            f fVar = this.h;
            if (fVar != null) {
                if (!cVar.y || !cVar.z) {
                    fVar.obtainMessage(2, cVar).sendToTarget();
                } else {
                    if (cVar.v()) {
                        return;
                    }
                    this.h.h(cVar);
                }
            }
        }

        public final long o(ej.c cVar) {
            m mVar = cVar.x;
            if (mVar == null) {
                return 0L;
            }
            if (mVar.h()) {
                mVar.c();
                cVar.x = null;
                return 0L;
            }
            long jI = I(cVar);
            mVar.destroy();
            cVar.x = null;
            return jI;
        }

        public final void p() {
            while (true) {
                fj.f fVar = (fj.f) this.d.acquire();
                if (fVar == null) {
                    return;
                } else {
                    fVar.destroy();
                }
            }
        }

        public final void q(int i, boolean z) {
            this.b.g(new e(i, z));
        }

        public final void r() {
            this.b.g(new c());
        }

        public final void u() {
            fj.e eVar = this.b;
            if (eVar != null) {
                eVar.g(new C0002a());
                this.b.clear();
            }
            this.f = 0;
        }

        public final void v() {
            fj.e eVar = this.b;
            if (eVar != null) {
                eVar.g(new C0003b());
            }
        }

        public final ej.c w(ej.c cVar, boolean z, int i) {
            d dVar = new d(i, cVar, z, (!z ? ((dj.e) a.this).b.n() * 2 : 0) + ((dj.e) a.this).a.z.e);
            this.b.g(dVar);
            return (ej.c) dVar.d();
        }

        public long x() {
            ej.c cVarFirst;
            fj.e eVar = this.b;
            if (eVar == null || eVar.size() <= 0 || (cVarFirst = this.b.first()) == null) {
                return 0L;
            }
            return cVarFirst.b();
        }

        public float y() {
            int i = this.f24e;
            if (i == 0) {
                return 0.0f;
            }
            return this.f / i;
        }

        public void z(int i) {
            f fVar = this.h;
            if (fVar != null) {
                fVar.j(i == 1);
            }
        }

        public void t(boolean z, ej.c cVar, ej.c cVar2) {
            m mVarE = cVar.e();
            if (mVarE != null) {
                long jO = o(cVar);
                if (cVar.v()) {
                    ((dj.e) a.this).a.b().t().f(cVar);
                }
                if (jO <= 0) {
                    return;
                }
                this.f = (int) (((long) this.f) - jO);
                this.d.a((fj.f) mVarE);
            }
        }
    }

    public void o(ej.e eVar) {
        ((e) this).g = eVar;
        ej.e eVar2 = new ej.e();
        this.x = eVar2;
        eVar2.update(eVar.a);
    }

    public void prepare() {
        hj.a aVar = ((e) this).d;
        if (aVar == null) {
            return;
        }
        p(aVar);
        this.w.n();
    }

    public a(ej.e eVar, DanmakuContext danmakuContext, h.a aVar) {
        super(eVar, danmakuContext, aVar);
        this.v = 2;
        this.y = new Object();
        NativeBitmapFactory.f();
        int iMax = (int) Math.max(4194304.0f, Runtime.getRuntime().maxMemory() * danmakuContext.z.b);
        this.v = iMax;
        b bVar = new b(iMax, 3);
        this.w = bVar;
        ((e) this).f.c(bVar);
    }

    public void a(ej.c cVar) {
        super.a(cVar);
        b bVar = this.w;
        if (bVar == null) {
            return;
        }
        bVar.a(cVar);
    }

    public ij.a.b g(ej.a aVar) {
        b bVar;
        ij.a.b bVarG = super.g(aVar);
        synchronized (this.y) {
            this.y.notify();
        }
        if (bVarG != null && (bVar = this.w) != null && bVarG.k - bVarG.l < -20) {
            bVar.E();
            this.w.C(-((e) this).a.y.f);
        }
        return bVarG;
    }

    public void i() {
        super.i();
        t();
        ((e) this).f.c(null);
        b bVar = this.w;
        if (bVar != null) {
            bVar.s();
            this.w = null;
        }
        NativeBitmapFactory.g();
    }

    public void onPlayStateChanged(int i) {
        super.onPlayStateChanged(i);
        b bVar = this.w;
        if (bVar != null) {
            bVar.z(i);
        }
    }

    public boolean q(DanmakuContext danmakuContext, DanmakuContext.DanmakuConfigTag danmakuConfigTag, Object... objArr) {
        b bVar;
        Object obj;
        b bVar2;
        if (!super.n(danmakuContext, danmakuConfigTag, objArr)) {
            if (DanmakuContext.DanmakuConfigTag.SCROLL_SPEED_FACTOR.equals(danmakuConfigTag)) {
                ((e) this).b.a(((e) this).a.c);
                f();
            } else if (danmakuConfigTag.isVisibilityRelatedTag()) {
                if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null && ((!(obj instanceof Boolean) || ((Boolean) obj).booleanValue()) && (bVar2 = this.w) != null)) {
                    bVar2.C(0L);
                }
                f();
            } else if (!DanmakuContext.DanmakuConfigTag.TRANSPARENCY.equals(danmakuConfigTag) && !DanmakuContext.DanmakuConfigTag.SCALE_TEXTSIZE.equals(danmakuConfigTag) && !DanmakuContext.DanmakuConfigTag.DANMAKU_STYLE.equals(danmakuConfigTag)) {
                b bVar3 = this.w;
                if (bVar3 != null) {
                    bVar3.F();
                    this.w.C(0L);
                }
            } else {
                if (DanmakuContext.DanmakuConfigTag.SCALE_TEXTSIZE.equals(danmakuConfigTag)) {
                    ((e) this).b.a(((e) this).a.c);
                }
                b bVar4 = this.w;
                if (bVar4 != null) {
                    bVar4.D();
                    this.w.C(-((e) this).a.y.f);
                }
            }
        }
        if (((e) this).e != null && (bVar = this.w) != null) {
            bVar.A(new RunnableC0001a());
            return true;
        }
        return true;
    }

    public void r(ej.c cVar) {
        super.r(cVar);
        b bVar = this.w;
        if (bVar != null) {
            int i = this.z + 1;
            this.z = i;
            if (i > 5) {
                bVar.E();
                this.z = 0;
                return;
            }
            return;
        }
        m mVarE = cVar.e();
        if (mVarE != null) {
            if (mVarE.h()) {
                mVarE.c();
            } else {
                mVarE.destroy();
            }
            cVar.x = null;
        }
    }

    public void seek(long j) {
        super.seek(j);
        if (this.w == null) {
            start();
        }
        this.w.H(j);
    }

    public void start() {
        super.start();
        NativeBitmapFactory.f();
        b bVar = this.w;
        if (bVar == null) {
            b bVar2 = new b(this.v, 3);
            this.w = bVar2;
            bVar2.n();
            ((e) this).f.c(this.w);
            return;
        }
        bVar.G();
    }
}
