package dj;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.DisplayMetrics;
import android.view.Choreographer;
import ej.k;
import java.util.LinkedList;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import tv.cjump.jni.DanDeviceUtils;

/* JADX INFO: compiled from: DrawHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class c extends Handler {
    public boolean A;
    public boolean B;
    public boolean C;
    public DanmakuContext a;
    public e b;
    public long c;
    public boolean d;
    public long e;
    public boolean f;
    public d g;
    public ej.e h;
    public hj.a i;
    public h j;
    public g k;
    public boolean l;
    public ej.a m;
    public final ij.a.b n;
    public LinkedList<Long> o;
    public i p;
    public boolean q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f459x;
    public long y;
    public boolean z;

    /* JADX INFO: compiled from: DrawHandler.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.c = 0L;
            c.this.f = true;
            if (c.this.g != null) {
                c.this.g.d();
            }
        }
    }

    /* JADX INFO: compiled from: DrawHandler.java */
    public class b extends i {
        public b(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            long jB = kj.b.b();
            while (!a() && !c.this.d) {
                long jB2 = kj.b.b();
                if (c.this.t - (kj.b.b() - jB) <= 1 || c.this.C) {
                    long jV = c.this.V(jB2);
                    if (jV < 0 && !c.this.C) {
                        kj.b.a(60 - jV);
                    } else {
                        long jB3 = c.this.k.b();
                        if (jB3 > c.this.s) {
                            c.this.h.a(jB3);
                            c.this.o.clear();
                        }
                        if (!c.this.l) {
                            c.this.a0(10000000L);
                        } else if (c.this.n.p && c.this.B) {
                            long j = c.this.n.o - c.this.h.a;
                            if (j > 500) {
                                c.this.H();
                                c.this.a0(j - 10);
                            }
                        }
                    }
                    jB = jB2;
                } else {
                    kj.b.a(1L);
                }
            }
        }
    }

    /* JADX INFO: renamed from: dj.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DrawHandler.java */
    public class C0035c implements h.a {
        public final /* synthetic */ Runnable a;

        public C0035c(Runnable runnable) {
            this.a = runnable;
        }

        public void a(ej.c cVar) {
            if (c.this.g != null) {
                c.this.g.a(cVar);
            }
        }

        public void b() {
            c.this.D();
            this.a.run();
        }

        public void d() {
            if (c.this.g != null) {
                c.this.g.c();
            }
        }

        public void e() {
            c.this.O();
        }

        public void c(ej.c cVar) {
            if (cVar.v()) {
                return;
            }
            long jB = cVar.b() - c.this.A();
            if (jB < c.this.a.y.f && (c.this.A || c.this.n.p)) {
                c.this.H();
            } else if (jB > 0 && jB <= c.this.a.y.f) {
                c.this.sendEmptyMessageDelayed(11, jB);
            }
        }
    }

    /* JADX INFO: compiled from: DrawHandler.java */
    public interface d {
        void a(ej.c cVar);

        void b(ej.e eVar);

        void c();

        void d();
    }

    /* JADX INFO: compiled from: DrawHandler.java */
    @TargetApi(16)
    public class e implements Choreographer.FrameCallback {
        public e() {
        }

        public /* synthetic */ e(c cVar, a aVar) {
            this();
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            c.this.sendEmptyMessage(2);
        }
    }

    public void I() {
        removeMessages(3);
        W();
        sendEmptyMessage(7);
    }

    public void J() {
        this.f = false;
        if (this.a.A == 0) {
            this.b = new e(this, null);
        }
        this.q = this.a.A == 1;
        sendEmptyMessage(5);
    }

    public void L() {
        this.d = true;
        sendEmptyMessage(6);
    }

    public final synchronized void M() {
        i iVar = this.p;
        this.p = null;
        if (iVar != null) {
            synchronized (this.j) {
                this.j.notifyAll();
            }
            iVar.c();
            try {
                iVar.join(2000L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
    }

    public final synchronized void N() {
        this.o.addLast(Long.valueOf(kj.b.b()));
        if (this.o.size() > 500) {
            this.o.removeFirst();
        }
    }

    public void P() {
        removeMessages(7);
        sendEmptyMessage(3);
    }

    public void Q(Long l) {
        this.w = true;
        this.f459x = l.longValue();
        removeMessages(2);
        removeMessages(3);
        removeMessages(4);
        obtainMessage(4, l).sendToTarget();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x01eb */
    /* JADX WARN: Code duplicated, block: B:101:0x01ef */
    /* JADX WARN: Code duplicated, block: B:52:0x00e0 */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6 */
    /* JADX WARN: Code duplicated, block: B:58:0x00f9 */
    /* JADX WARN: Code duplicated, block: B:61:0x0103 */
    /* JADX WARN: Code duplicated, block: B:63:0x010e */
    /* JADX WARN: Code duplicated, block: B:65:0x0112 */
    /* JADX WARN: Code duplicated, block: B:68:0x0119 */
    /* JADX WARN: Code duplicated, block: B:71:0x0126 */
    /* JADX WARN: Code duplicated, block: B:88:0x0171 */
    /* JADX WARN: Code duplicated, block: B:89:0x0178 */
    /* JADX WARN: Code duplicated, block: B:92:0x017f */
    /* JADX WARN: Code duplicated, block: B:94:0x01a8 */
    /* JADX WARN: Code duplicated, block: B:98:0x01bf */
    @Override // android.os.Handler
    public void handleMessage(Message message) {
        h hVar;
        Long l;
        h hVar2;
        Long l2;
        h hVar3;
        hj.a aVar;
        h hVar4;
        boolean z;
        g gVar;
        h hVar5;
        int i = message.what;
        switch (i) {
            case 1:
                l2 = (Long) message.obj;
                if (l2 != null) {
                    this.c = l2.longValue();
                } else {
                    this.c = 0L;
                }
                if (i == 4) {
                    this.d = true;
                    M();
                    l = (Long) message.obj;
                    long jLongValue = l.longValue();
                    ej.e eVar = this.h;
                    this.e -= jLongValue - eVar.a;
                    eVar.update(l.longValue());
                    this.a.w.d();
                    hVar2 = this.j;
                    if (hVar2 != null) {
                        hVar2.seek(l.longValue());
                    }
                    this.c = l.longValue();
                }
                removeMessages(7);
                this.d = false;
                if (this.f) {
                    sendEmptyMessageDelayed(3, 100L);
                } else {
                    this.n.d();
                    this.o.clear();
                    long jB = kj.b.b();
                    long j = this.c;
                    this.e = jB - j;
                    this.h.update(j);
                    removeMessages(3);
                    sendEmptyMessage(2);
                    this.j.start();
                    H();
                    this.w = false;
                    hVar = this.j;
                    if (hVar != null) {
                        hVar.onPlayStateChanged(1);
                    }
                }
                break;
            case 2:
                byte b2 = this.a.A;
                if (b2 == 0) {
                    X();
                } else if (b2 == 1) {
                    Z();
                } else if (b2 == 2) {
                    Y();
                }
                break;
            case 3:
                removeMessages(7);
                this.d = false;
                if (this.f) {
                    sendEmptyMessageDelayed(3, 100L);
                } else {
                    this.n.d();
                    this.o.clear();
                    long jB2 = kj.b.b();
                    long j2 = this.c;
                    this.e = jB2 - j2;
                    this.h.update(j2);
                    removeMessages(3);
                    sendEmptyMessage(2);
                    this.j.start();
                    H();
                    this.w = false;
                    hVar = this.j;
                    if (hVar != null) {
                        hVar.onPlayStateChanged(1);
                    }
                }
                break;
            case 4:
                if (i == 4) {
                    this.d = true;
                    M();
                    l = (Long) message.obj;
                    long jLongValue2 = l.longValue();
                    ej.e eVar2 = this.h;
                    this.e -= jLongValue2 - eVar2.a;
                    eVar2.update(l.longValue());
                    this.a.w.d();
                    hVar2 = this.j;
                    if (hVar2 != null) {
                        hVar2.seek(l.longValue());
                    }
                    this.c = l.longValue();
                }
                removeMessages(7);
                this.d = false;
                if (this.f) {
                    sendEmptyMessageDelayed(3, 100L);
                } else {
                    this.n.d();
                    this.o.clear();
                    long jB3 = kj.b.b();
                    long j3 = this.c;
                    this.e = jB3 - j3;
                    this.h.update(j3);
                    removeMessages(3);
                    sendEmptyMessage(2);
                    this.j.start();
                    H();
                    this.w = false;
                    hVar = this.j;
                    if (hVar != null) {
                        hVar.onPlayStateChanged(1);
                    }
                }
                break;
            case 5:
                this.e = kj.b.b();
                if (this.i != null && this.k.d()) {
                    K(new a());
                } else {
                    sendEmptyMessageDelayed(5, 100L);
                }
                break;
            case 6:
                if (i == 6) {
                    removeCallbacksAndMessages(null);
                }
                this.d = true;
                W();
                this.c = this.h.a;
                if (this.q) {
                    H();
                    M();
                }
                if (this.b != null) {
                    Choreographer.getInstance().removeFrameCallback(this.b);
                }
                if (i == 6) {
                    hVar3 = this.j;
                    if (hVar3 != null) {
                        hVar3.i();
                    }
                    aVar = this.i;
                    if (aVar != null) {
                        aVar.f();
                    }
                    if (getLooper() != Looper.getMainLooper()) {
                        getLooper().quit();
                    }
                }
                break;
            case 7:
                removeMessages(3);
                removeMessages(2);
                hVar4 = this.j;
                if (hVar4 != null) {
                    hVar4.onPlayStateChanged(2);
                }
                if (i == 6) {
                    removeCallbacksAndMessages(null);
                }
                this.d = true;
                W();
                this.c = this.h.a;
                if (this.q) {
                    H();
                    M();
                }
                if (this.b != null) {
                    Choreographer.getInstance().removeFrameCallback(this.b);
                }
                if (i == 6) {
                    hVar3 = this.j;
                    if (hVar3 != null) {
                        hVar3.i();
                    }
                    aVar = this.i;
                    if (aVar != null) {
                        aVar.f();
                    }
                    if (getLooper() != Looper.getMainLooper()) {
                        getLooper().quit();
                    }
                }
                break;
            case 8:
                this.l = true;
                Long l3 = (Long) message.obj;
                h hVar6 = this.j;
                if (hVar6 == null) {
                    z = false;
                } else if (l3 == null) {
                    this.h.update(A());
                    this.j.f();
                    z = false;
                } else {
                    hVar6.start();
                    this.j.seek(l3.longValue());
                    this.j.f();
                    z = true;
                }
                if (this.d && (gVar = this.k) != null) {
                    gVar.b();
                }
                H();
                if (!z) {
                }
                l2 = (Long) message.obj;
                if (l2 != null) {
                    this.c = l2.longValue();
                } else {
                    this.c = 0L;
                }
                if (i == 4) {
                    this.d = true;
                    M();
                    l = (Long) message.obj;
                    long jLongValue3 = l.longValue();
                    ej.e eVar3 = this.h;
                    this.e -= jLongValue3 - eVar3.a;
                    eVar3.update(l.longValue());
                    this.a.w.d();
                    hVar2 = this.j;
                    if (hVar2 != null) {
                        hVar2.seek(l.longValue());
                    }
                    this.c = l.longValue();
                }
                removeMessages(7);
                this.d = false;
                if (this.f) {
                    sendEmptyMessageDelayed(3, 100L);
                } else {
                    this.n.d();
                    this.o.clear();
                    long jB4 = kj.b.b();
                    long j4 = this.c;
                    this.e = jB4 - j4;
                    this.h.update(j4);
                    removeMessages(3);
                    sendEmptyMessage(2);
                    this.j.start();
                    H();
                    this.w = false;
                    hVar = this.j;
                    if (hVar != null) {
                        hVar.onPlayStateChanged(1);
                    }
                }
                break;
            case 9:
                this.l = false;
                g gVar2 = this.k;
                if (gVar2 != null) {
                    gVar2.clear();
                }
                h hVar7 = this.j;
                if (hVar7 != null) {
                    hVar7.f();
                    this.j.j();
                }
                Boolean bool = (Boolean) message.obj;
                if (bool.booleanValue() && (hVar5 = this.j) != null) {
                    hVar5.i();
                }
                if (!bool.booleanValue()) {
                }
                removeMessages(3);
                removeMessages(2);
                hVar4 = this.j;
                if (hVar4 != null) {
                    hVar4.onPlayStateChanged(2);
                }
                if (i == 6) {
                    removeCallbacksAndMessages(null);
                }
                this.d = true;
                W();
                this.c = this.h.a;
                if (this.q) {
                    H();
                    M();
                }
                if (this.b != null) {
                    Choreographer.getInstance().removeFrameCallback(this.b);
                }
                if (i == 6) {
                    hVar3 = this.j;
                    if (hVar3 != null) {
                        hVar3.i();
                    }
                    aVar = this.i;
                    if (aVar != null) {
                        aVar.f();
                    }
                    if (getLooper() != Looper.getMainLooper()) {
                        getLooper().quit();
                    }
                }
                break;
            case 10:
                DanmakuContext danmakuContext = this.a;
                danmakuContext.y.f(danmakuContext);
                Boolean bool2 = (Boolean) message.obj;
                if (bool2 != null && bool2.booleanValue()) {
                    this.a.w.d();
                    this.a.w.g();
                    this.j.h();
                    break;
                }
                break;
            case 11:
                H();
                break;
            case 12:
                if (this.d && this.k != null) {
                    this.j.f();
                    this.k.b();
                    H();
                    break;
                }
                break;
            case 13:
                h hVar8 = this.j;
                if (hVar8 != null) {
                    hVar8.e(A());
                }
                break;
            case 14:
                h hVar9 = this.j;
                if (hVar9 != null) {
                    hVar9.d();
                }
                break;
        }
    }

    public final synchronized long y() {
        int size = this.o.size();
        if (size <= 0) {
            return 0L;
        }
        Long lPeekFirst = this.o.peekFirst();
        Long lPeekLast = this.o.peekLast();
        if (lPeekFirst != null && lPeekLast != null) {
            return (lPeekLast.longValue() - lPeekFirst.longValue()) / ((long) size);
        }
        return 0L;
    }

    public long A() {
        long jB;
        long j;
        if (!this.f) {
            return 0L;
        }
        if (this.w) {
            return this.f459x;
        }
        if (this.d || !this.A) {
            jB = this.h.a;
            j = this.y;
        } else {
            jB = kj.b.b();
            j = this.e;
        }
        return jB - j;
    }

    public k B() {
        h hVar = this.j;
        if (hVar != null) {
            return hVar.c(A());
        }
        return null;
    }

    public long C(boolean z) {
        if (!this.l) {
            return this.h.a;
        }
        this.l = false;
        removeMessages(8);
        removeMessages(9);
        obtainMessage(9, Boolean.valueOf(z)).sendToTarget();
        return this.h.a;
    }

    public final void D() {
        long jMax = Math.max(33L, (long) (16 * 2.5f));
        this.r = jMax;
        this.s = (long) (jMax * 2.5f);
        long jMax2 = Math.max(16L, 15L);
        this.t = jMax2;
        this.u = jMax2 + 3;
    }

    public boolean E() {
        return this.f;
    }

    public boolean F() {
        return this.d;
    }

    public void G(int i, int i2) {
        ej.a aVar = this.m;
        if (aVar == null) {
            return;
        }
        if (aVar.getWidth() == i && this.m.getHeight() == i2) {
            return;
        }
        this.m.q(i, i2);
        obtainMessage(10, Boolean.TRUE).sendToTarget();
    }

    public final void H() {
        if (this.A) {
            h hVar = this.j;
            if (hVar != null) {
                hVar.f();
            }
            if (this.q) {
                synchronized (this) {
                    this.o.clear();
                }
                synchronized (this.j) {
                    this.j.notifyAll();
                }
            } else {
                this.o.clear();
                removeMessages(2);
                sendEmptyMessage(2);
            }
            this.A = false;
        }
    }

    public final void K(Runnable runnable) {
        if (this.j == null) {
            this.j = w(this.k.e(), this.h, this.k.getContext(), this.k.getViewWidth(), this.k.getViewHeight(), this.k.isHardwareAccelerated(), new C0035c(runnable));
        } else {
            runnable.run();
        }
    }

    public final void O() {
        if (this.d && this.l) {
            removeMessages(12);
            sendEmptyMessageDelayed(12, 100L);
        }
    }

    public void R(d dVar) {
        this.g = dVar;
    }

    public void S(DanmakuContext danmakuContext) {
        this.a = danmakuContext;
    }

    public void T(hj.a aVar) {
        this.i = aVar;
        ej.e eVarC = aVar.c();
        if (eVarC != null) {
            this.h = eVarC;
        }
    }

    public void U(Long l) {
        if (this.l) {
            return;
        }
        this.l = true;
        removeMessages(8);
        removeMessages(9);
        obtainMessage(8, l).sendToTarget();
    }

    public final long V(long j) {
        long jB = 0;
        if (!this.w && !this.z) {
            this.z = true;
            long j2 = j - this.e;
            if (this.C) {
                d dVar = this.g;
                if (dVar != null) {
                    dVar.b(this.h);
                    jB = this.h.b();
                }
            } else if (!this.l || this.n.p || this.A) {
                this.h.update(j2);
                this.y = 0L;
                d dVar2 = this.g;
                if (dVar2 != null) {
                    dVar2.b(this.h);
                }
            } else {
                long j3 = j2 - this.h.a;
                long jMax = Math.max(this.t, y());
                if (j3 <= 2000) {
                    long j4 = this.n.m;
                    long j5 = this.r;
                    if (j4 <= j5 && jMax <= j5) {
                        long j6 = this.t;
                        long jMin = Math.min(this.r, Math.max(j6, jMax + (j3 / j6)));
                        long j7 = this.v;
                        long j8 = jMin - j7;
                        if (j8 > 3 && j8 < 8 && j7 >= this.t && j7 <= this.r) {
                            jMin = j7;
                        }
                        long j9 = j3 - jMin;
                        this.v = jMin;
                        j3 = jMin;
                        jB = j9;
                    }
                }
                this.y = jB;
                this.h.a(j3);
                d dVar3 = this.g;
                if (dVar3 != null) {
                    dVar3.b(this.h);
                }
                jB = j3;
            }
            this.z = false;
        }
        return jB;
    }

    public final void W() {
        if (this.A) {
            V(kj.b.b());
        }
    }

    @TargetApi(16)
    public final void X() {
        if (this.d) {
            return;
        }
        Choreographer.getInstance().postFrameCallback(this.b);
        if (V(kj.b.b()) < 0) {
            removeMessages(2);
            return;
        }
        long jB = this.k.b();
        removeMessages(2);
        if (jB > this.s) {
            this.h.a(jB);
            this.o.clear();
        }
        if (!this.l) {
            a0(10000000L);
            return;
        }
        ij.a.b bVar = this.n;
        if (bVar.p && this.B) {
            long j = bVar.o - this.h.a;
            if (j > 500) {
                a0(j - 10);
            }
        }
    }

    public final void Y() {
        if (this.d) {
            return;
        }
        long jV = V(kj.b.b());
        if (jV < 0 && !this.C) {
            removeMessages(2);
            sendEmptyMessageDelayed(2, 60 - jV);
            return;
        }
        long jB = this.k.b();
        removeMessages(2);
        if (jB > this.s) {
            this.h.a(jB);
            this.o.clear();
        }
        if (!this.l) {
            a0(10000000L);
            return;
        }
        ij.a.b bVar = this.n;
        if (bVar.p && this.B) {
            long j = bVar.o - this.h.a;
            if (j > 500) {
                a0(j - 10);
                return;
            }
        }
        long j2 = this.t;
        if (jB < j2) {
            sendEmptyMessageDelayed(2, j2 - jB);
        } else {
            sendEmptyMessage(2);
        }
    }

    public final void Z() {
        if (this.p != null) {
            return;
        }
        b bVar = new b("DFM Update");
        this.p = bVar;
        bVar.start();
    }

    public void u(ej.c cVar) {
        if (this.j != null) {
            cVar.H = this.a.w;
            cVar.B(this.h);
            this.j.a(cVar);
            obtainMessage(11).sendToTarget();
        }
    }

    public final void v(g gVar) {
        this.k = gVar;
    }

    public final h w(boolean z, ej.e eVar, Context context, int i, int i2, boolean z2, h.a aVar) {
        ej.a aVarB = this.a.b();
        this.m = aVarB;
        aVarB.q(i, i2);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.m.d(displayMetrics.density, displayMetrics.densityDpi, displayMetrics.scaledDensity);
        this.m.a(this.a.c);
        this.m.l(z2);
        h aVar2 = z ? new dj.a(eVar, this.a, aVar) : new dj.e(eVar, this.a, aVar);
        aVar2.b(this.i);
        aVar2.prepare();
        obtainMessage(10, Boolean.FALSE).sendToTarget();
        return aVar2;
    }

    public ij.a.b x(Canvas canvas) {
        if (this.j == null) {
            return this.n;
        }
        if (!this.A) {
            this.a.getClass();
        }
        this.m.v(canvas);
        this.n.e(this.j.g(this.m));
        N();
        return this.n;
    }

    public DanmakuContext z() {
        return this.a;
    }

    public c(Looper looper, g gVar, boolean z) {
        super(looper);
        this.c = 0L;
        this.d = true;
        this.h = new ej.e();
        this.l = true;
        this.n = new ij.a.b();
        this.o = new LinkedList<>();
        this.r = 30L;
        this.s = 60L;
        this.t = 16L;
        this.B = true ^ DanDeviceUtils.f();
        v(gVar);
        if (z) {
            U(null);
        } else {
            C(false);
        }
        this.l = z;
    }

    public final void a0(long j) {
        if (!F() && E() && !this.w) {
            this.n.q = kj.b.b();
            this.A = true;
            if (this.q) {
                if (this.p == null) {
                    return;
                }
                try {
                    synchronized (this.j) {
                        try {
                            if (j == 10000000) {
                                this.j.wait();
                            } else {
                                this.j.wait(j);
                            }
                            sendEmptyMessage(11);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (j == 10000000) {
                removeMessages(11);
                removeMessages(2);
            } else {
                removeMessages(11);
                removeMessages(2);
                sendEmptyMessageDelayed(11, j);
            }
        }
    }
}
