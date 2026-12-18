package j3;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: ExoPlayerImplInternal.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class c0 implements Handler.Callback, i4.q.a, a5.d.a, i4.r.b, h.a, n0.a {
    public int A;
    public boolean B;
    public boolean C;
    public int D;
    public e E;
    public long F;
    public int G;
    public boolean H;
    public final o0[] a;
    public final p0[] b;
    public final a5.d c;
    public final a5.e d;
    public final f0 e;
    public final c5.c f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e5.j f88g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HandlerThread f89h;
    public final Handler i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u0.c f90j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final u0.b f91k;
    public final long l;
    public final boolean m;
    public final h n;
    public final ArrayList<c> p;
    public final e5.b q;
    public j0 t;
    public i4.r u;
    public o0[] v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public final i0 r = new i0();
    public s0 s = s0.g;
    public final d o = new d();

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    public static final class c implements Comparable<c> {
        public final n0 a;
        public int b;
        public long c;

        @Nullable
        public Object d;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public int compareTo(c cVar) {
            Object obj = this.d;
            if ((obj == null) != (cVar.d == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i = this.b - cVar.b;
            return i != 0 ? i : e5.h0.o(this.c, cVar.c);
        }

        public void b(int i, long j2, Object obj) {
            this.b = i;
            this.c = j2;
            this.d = obj;
        }

        public c(n0 n0Var) {
            this.a = n0Var;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    public static final class d {
        public j0 a;
        public int b;
        public boolean c;
        public int d;

        public d() {
        }

        public boolean d(j0 j0Var) {
            return j0Var != this.a || this.b > 0 || this.c;
        }

        public void e(int i) {
            this.b += i;
        }

        public void f(j0 j0Var) {
            this.a = j0Var;
            this.b = 0;
            this.c = false;
        }

        public void g(int i) {
            if (this.c && this.d != 4) {
                e5.a.a(i == 4);
            } else {
                this.c = true;
                this.d = i;
            }
        }
    }

    public static Format[] o(com.google.android.exoplayer2.trackselection.c cVar) {
        int length = cVar != null ? cVar.length() : 0;
        Format[] formatArr = new Format[length];
        for (int i = 0; i < length; i++) {
            formatArr[i] = cVar.getFormat(i);
        }
        return formatArr;
    }

    public final void J() throws ExoPlaybackException {
        boolean z = false;
        while (u0()) {
            if (z) {
                F();
            }
            g0 g0VarN = this.r.n();
            if (g0VarN == this.r.o()) {
                i0();
            }
            g0 g0VarA = this.r.a();
            F0(g0VarN);
            h0 h0Var = g0VarA.f;
            this.t = g(h0Var.a, h0Var.b, h0Var.c);
            this.o.g(g0VarN.f.f ? 0 : 3);
            E0();
            z = true;
        }
    }

    public synchronized void P() {
        if (!this.w && this.f89h.isAlive()) {
            this.f88g.sendEmptyMessage(7);
            boolean z = false;
            while (!this.w) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public final void Q() {
        S(true, true, true, true, false);
        this.e.onReleased();
        t0(1);
        this.f89h.quit();
        synchronized (this) {
            this.w = true;
            notifyAll();
        }
    }

    public void b(k0 k0Var) {
        h0(k0Var, false);
    }

    @Override // j3.n0.a
    public synchronized void d(n0 n0Var) {
        if (!this.w && this.f89h.isAlive()) {
            this.f88g.obtainMessage(15, n0Var).sendToTarget();
            return;
        }
        e5.k.h("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        n0Var.j(false);
    }

    public final j0 g(i4.r.a aVar, long j2, long j4) {
        this.H = true;
        return this.t.c(aVar, j2, j4, s());
    }

    public final void l0(boolean z) throws ExoPlaybackException {
        this.y = false;
        this.x = z;
        if (!z) {
            A0();
            E0();
            return;
        }
        int i = this.t.e;
        if (i == 3) {
            x0();
            this.f88g.sendEmptyMessage(2);
        } else if (i == 2) {
            this.f88g.sendEmptyMessage(2);
        }
    }

    public final void x0() throws ExoPlaybackException {
        this.y = false;
        this.n.f();
        for (o0 o0Var : this.v) {
            o0Var.start();
        }
    }

    public final void z0(boolean z, boolean z2, boolean z3) {
        S(z || !this.C, true, z2, z2, z2);
        this.o.e(this.D + (z3 ? 1 : 0));
        this.D = 0;
        this.e.onStopped();
        t0(1);
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    public static final class b {
        public final i4.r a;
        public final u0 b;

        public b(i4.r rVar, u0 u0Var) {
            this.a = rVar;
            this.b = u0Var;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    public static final class e {
        public final u0 a;
        public final int b;
        public final long c;

        public e(u0 u0Var, int i, long j2) {
            this.a = u0Var;
            this.b = i;
            this.c = j2;
        }
    }

    public final boolean A() {
        g0 g0VarO = this.r.o();
        if (!g0VarO.d) {
            return false;
        }
        int i = 0;
        while (true) {
            o0[] o0VarArr = this.a;
            if (i >= o0VarArr.length) {
                return true;
            }
            o0 o0Var = o0VarArr[i];
            i4.i0 i0Var = g0VarO.c[i];
            if (o0Var.getStream() != i0Var || (i0Var != null && !o0Var.hasReadStreamToEnd())) {
                return false;
            }
            i++;
        }
    }

    public final void A0() throws ExoPlaybackException {
        this.n.g();
        for (o0 o0Var : this.v) {
            m(o0Var);
        }
    }

    public final boolean B() {
        g0 g0VarI = this.r.i();
        return (g0VarI == null || g0VarI.k() == Long.MIN_VALUE) ? false : true;
    }

    public final void B0() {
        g0 g0VarI = this.r.i();
        boolean z = this.z || (g0VarI != null && g0VarI.a.isLoading());
        j0 j0Var = this.t;
        if (z != j0Var.f97g) {
            this.t = j0Var.a(z);
        }
    }

    public final boolean C() {
        g0 g0VarN = this.r.n();
        long j2 = g0VarN.f.e;
        return g0VarN.d && (j2 == -9223372036854775807L || this.t.m < j2);
    }

    public final void C0(TrackGroupArray trackGroupArray, a5.e eVar) {
        this.e.a(this.a, trackGroupArray, eVar.c);
    }

    public final void D0() throws ExoPlaybackException, IOException {
        i4.r rVar = this.u;
        if (rVar == null) {
            return;
        }
        if (this.D > 0) {
            rVar.maybeThrowSourceInfoRefreshError();
            return;
        }
        I();
        K();
        J();
    }

    public final void E0() throws ExoPlaybackException {
        g0 g0VarN = this.r.n();
        if (g0VarN == null) {
            return;
        }
        long discontinuity = g0VarN.d ? g0VarN.a.readDiscontinuity() : -9223372036854775807L;
        if (discontinuity != -9223372036854775807L) {
            T(discontinuity);
            if (discontinuity != this.t.m) {
                j0 j0Var = this.t;
                this.t = g(j0Var.b, discontinuity, j0Var.d);
                this.o.g(4);
            }
        } else {
            long jH = this.n.h(g0VarN != this.r.o());
            this.F = jH;
            long jY = g0VarN.y(jH);
            H(this.t.m, jY);
            this.t.m = jY;
        }
        this.t.f100k = this.r.i().i();
        this.t.l = s();
    }

    public final void F() {
        if (this.o.d(this.t)) {
            this.i.obtainMessage(0, this.o.b, this.o.c ? this.o.d : -1, this.t).sendToTarget();
            this.o.f(this.t);
        }
    }

    public final void F0(@Nullable g0 g0Var) throws ExoPlaybackException {
        g0 g0VarN = this.r.n();
        if (g0VarN == null || g0Var == g0VarN) {
            return;
        }
        boolean[] zArr = new boolean[this.a.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            o0[] o0VarArr = this.a;
            if (i >= o0VarArr.length) {
                this.t = this.t.g(g0VarN.n(), g0VarN.o());
                l(zArr, i2);
                return;
            }
            o0 o0Var = o0VarArr[i];
            zArr[i] = o0Var.getState() != 0;
            if (g0VarN.o().c(i)) {
                i2++;
            }
            if (zArr[i] && (!g0VarN.o().c(i) || (o0Var.isCurrentStreamFinal() && o0Var.getStream() == g0Var.c[i]))) {
                i(o0Var);
            }
            i++;
        }
    }

    public final void G() throws IOException {
        if (this.r.i() != null) {
            for (o0 o0Var : this.v) {
                if (!o0Var.hasReadStreamToEnd()) {
                    return;
                }
            }
        }
        this.u.maybeThrowSourceInfoRefreshError();
    }

    public final void G0(float f) {
        for (g0 g0VarN = this.r.n(); g0VarN != null; g0VarN = g0VarN.j()) {
            for (com.google.android.exoplayer2.trackselection.c cVar : g0VarN.o().c.b()) {
                if (cVar != null) {
                    cVar.onPlaybackSpeed(f);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x004b, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x007a, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void H(long r8, long r10) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j3.c0.H(long, long):void");
    }

    public final void I() throws ExoPlaybackException, IOException {
        this.r.t(this.F);
        if (this.r.z()) {
            h0 h0VarM = this.r.m(this.F, this.t);
            if (h0VarM == null) {
                G();
            } else {
                g0 g0VarF = this.r.f(this.b, this.c, this.e.getAllocator(), this.u, h0VarM, this.d);
                g0VarF.a.f(this, h0VarM.b);
                if (this.r.n() == g0VarF) {
                    T(g0VarF.m());
                }
                v(false);
            }
        }
        if (!this.z) {
            E();
        } else {
            this.z = B();
            B0();
        }
    }

    public final void K() throws ExoPlaybackException {
        g0 g0VarO = this.r.o();
        if (g0VarO == null) {
            return;
        }
        int i = 0;
        if (g0VarO.j() == null) {
            if (!g0VarO.f.f92g) {
                return;
            }
            while (true) {
                o0[] o0VarArr = this.a;
                if (i >= o0VarArr.length) {
                    return;
                }
                o0 o0Var = o0VarArr[i];
                i4.i0 i0Var = g0VarO.c[i];
                if (i0Var != null && o0Var.getStream() == i0Var && o0Var.hasReadStreamToEnd()) {
                    o0Var.setCurrentStreamFinal();
                }
                i++;
            }
        } else {
            if (!A() || !g0VarO.j().d) {
                return;
            }
            a5.e eVarO = g0VarO.o();
            g0 g0VarB = this.r.b();
            a5.e eVarO2 = g0VarB.o();
            if (g0VarB.a.readDiscontinuity() != -9223372036854775807L) {
                i0();
                return;
            }
            int i2 = 0;
            while (true) {
                o0[] o0VarArr2 = this.a;
                if (i2 >= o0VarArr2.length) {
                    return;
                }
                o0 o0Var2 = o0VarArr2[i2];
                if (eVarO.c(i2) && !o0Var2.isCurrentStreamFinal()) {
                    com.google.android.exoplayer2.trackselection.c cVarA = eVarO2.c.a(i2);
                    boolean zC = eVarO2.c(i2);
                    boolean z = this.b[i2].getTrackType() == 6;
                    q0 q0Var = eVarO.b[i2];
                    q0 q0Var2 = eVarO2.b[i2];
                    if (zC && q0Var2.equals(q0Var) && !z) {
                        o0Var2.d(o(cVarA), g0VarB.c[i2], g0VarB.l());
                    } else {
                        o0Var2.setCurrentStreamFinal();
                    }
                }
                i2++;
            }
        }
    }

    public final void L() {
        for (g0 g0VarN = this.r.n(); g0VarN != null; g0VarN = g0VarN.j()) {
            for (com.google.android.exoplayer2.trackselection.c cVar : g0VarN.o().c.b()) {
                if (cVar != null) {
                    cVar.onDiscontinuity();
                }
            }
        }
    }

    /* JADX INFO: renamed from: M, reason: from bridge method before code generation */
    public void c(i4.q qVar) {
        this.f88g.obtainMessage(10, qVar).sendToTarget();
    }

    public void N(i4.r rVar, boolean z, boolean z2) {
        this.f88g.obtainMessage(0, z ? 1 : 0, z2 ? 1 : 0, rVar).sendToTarget();
    }

    public final void O(i4.r rVar, boolean z, boolean z2) {
        this.D++;
        S(false, true, z, z2, true);
        this.e.onPrepared();
        this.u = rVar;
        t0(2);
        rVar.j(this, this.f.getTransferListener());
        this.f88g.sendEmptyMessage(2);
    }

    public final void R() throws ExoPlaybackException {
        float f = this.n.getPlaybackParameters().a;
        g0 g0VarO = this.r.o();
        boolean z = true;
        for (g0 g0VarN = this.r.n(); g0VarN != null && g0VarN.d; g0VarN = g0VarN.j()) {
            a5.e eVarV = g0VarN.v(f, this.t.a);
            if (!eVarV.a(g0VarN.o())) {
                if (z) {
                    g0 g0VarN2 = this.r.n();
                    boolean zU = this.r.u(g0VarN2);
                    boolean[] zArr = new boolean[this.a.length];
                    long jB = g0VarN2.b(eVarV, this.t.m, zU, zArr);
                    j0 j0Var = this.t;
                    if (j0Var.e != 4 && jB != j0Var.m) {
                        j0 j0Var2 = this.t;
                        this.t = g(j0Var2.b, jB, j0Var2.d);
                        this.o.g(4);
                        T(jB);
                    }
                    boolean[] zArr2 = new boolean[this.a.length];
                    int i = 0;
                    int i2 = 0;
                    while (true) {
                        o0[] o0VarArr = this.a;
                        if (i >= o0VarArr.length) {
                            break;
                        }
                        o0 o0Var = o0VarArr[i];
                        boolean z2 = o0Var.getState() != 0;
                        zArr2[i] = z2;
                        i4.i0 i0Var = g0VarN2.c[i];
                        if (i0Var != null) {
                            i2++;
                        }
                        if (z2) {
                            if (i0Var != o0Var.getStream()) {
                                i(o0Var);
                            } else if (zArr[i]) {
                                o0Var.resetPosition(this.F);
                            }
                        }
                        i++;
                    }
                    this.t = this.t.g(g0VarN2.n(), g0VarN2.o());
                    l(zArr2, i2);
                } else {
                    this.r.u(g0VarN);
                    if (g0VarN.d) {
                        g0VarN.a(eVarV, Math.max(g0VarN.f.b, g0VarN.y(this.F)), false);
                    }
                }
                v(true);
                if (this.t.e != 4) {
                    E();
                    E0();
                    this.f88g.sendEmptyMessage(2);
                    return;
                }
                return;
            }
            if (g0VarN == g0VarO) {
                z = false;
            }
        }
    }

    public final void S(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        i4.r rVar;
        this.f88g.removeMessages(2);
        this.y = false;
        this.n.g();
        this.F = 0L;
        for (o0 o0Var : this.v) {
            try {
                i(o0Var);
            } catch (ExoPlaybackException | RuntimeException e2) {
                e5.k.d("ExoPlayerImplInternal", "Disable failed.", e2);
            }
        }
        if (z) {
            for (o0 o0Var2 : this.a) {
                try {
                    o0Var2.reset();
                } catch (RuntimeException e3) {
                    e5.k.d("ExoPlayerImplInternal", "Reset failed.", e3);
                }
            }
        }
        this.v = new o0[0];
        if (z3) {
            this.E = null;
            z6 = z3;
        } else if (z4) {
            if (this.E == null && !this.t.a.q()) {
                j0 j0Var = this.t;
                j0Var.a.h(j0Var.b.a, this.f91k);
                this.E = new e(u0.a, this.f91k.c, this.t.m + this.f91k.l());
            }
            z6 = true;
        } else {
            z6 = z3;
        }
        this.r.e(!z4);
        this.z = false;
        if (z4) {
            this.r.y(u0.a);
            Iterator<c> it = this.p.iterator();
            while (it.hasNext()) {
                it.next().a.j(false);
            }
            this.p.clear();
        }
        i4.r.a aVarI = z6 ? this.t.i(this.B, this.f90j, this.f91k) : this.t.b;
        long j2 = z6 ? -9223372036854775807L : this.t.m;
        long j4 = z6 ? -9223372036854775807L : this.t.d;
        u0 u0Var = z4 ? u0.a : this.t.a;
        j0 j0Var2 = this.t;
        this.t = new j0(u0Var, aVarI, j2, j4, j0Var2.e, z5 ? null : j0Var2.f, false, z4 ? TrackGroupArray.d : j0Var2.f98h, z4 ? this.d : j0Var2.i, aVarI, j2, 0L, j2);
        if (!z2 || (rVar = this.u) == null) {
            return;
        }
        try {
            rVar.c(this);
        } catch (RuntimeException e4) {
            e5.k.d("ExoPlayerImplInternal", "Failed to release child source.", e4);
        }
        this.u = null;
    }

    public final void T(long j2) throws ExoPlaybackException {
        g0 g0VarN = this.r.n();
        if (g0VarN != null) {
            j2 = g0VarN.z(j2);
        }
        this.F = j2;
        this.n.d(j2);
        for (o0 o0Var : this.v) {
            o0Var.resetPosition(this.F);
        }
        L();
    }

    public final boolean U(c cVar) {
        Object obj = cVar.d;
        if (obj == null) {
            Pair<Object, Long> pairW = W(new e(cVar.a.g(), cVar.a.h(), j.a(cVar.a.e())), false);
            if (pairW == null) {
                return false;
            }
            cVar.b(this.t.a.b(pairW.first), ((Long) pairW.second).longValue(), pairW.first);
            return true;
        }
        int iB = this.t.a.b(obj);
        if (iB == -1) {
            return false;
        }
        cVar.b = iB;
        return true;
    }

    public final void V() {
        for (int size = this.p.size() - 1; size >= 0; size--) {
            if (!U(this.p.get(size))) {
                this.p.get(size).a.j(false);
                this.p.remove(size);
            }
        }
        Collections.sort(this.p);
    }

    @Nullable
    public final Pair<Object, Long> W(e eVar, boolean z) {
        Object objX;
        u0 u0Var = this.t.a;
        u0 u0Var2 = eVar.a;
        if (u0Var.q()) {
            return null;
        }
        if (u0Var2.q()) {
            u0Var2 = u0Var;
        }
        try {
            Pair<Object, Long> pairJ = u0Var2.j(this.f90j, this.f91k, eVar.b, eVar.c);
            if (u0Var == u0Var2 || u0Var.b(pairJ.first) != -1) {
                return pairJ;
            }
            if (z && (objX = X(pairJ.first, u0Var2, u0Var)) != null) {
                return q(u0Var, u0Var.h(objX, this.f91k).c, -9223372036854775807L);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    public final void Y(long j2, long j4) {
        this.f88g.removeMessages(2);
        this.f88g.sendEmptyMessageAtTime(2, j2 + j4);
    }

    public void Z(u0 u0Var, int i, long j2) {
        this.f88g.obtainMessage(3, new e(u0Var, i, j2)).sendToTarget();
    }

    public void a(i4.r rVar, u0 u0Var) {
        this.f88g.obtainMessage(8, new b(rVar, u0Var)).sendToTarget();
    }

    public final void a0(boolean z) throws ExoPlaybackException {
        i4.r.a aVar = this.r.n().f.a;
        long jD0 = d0(aVar, this.t.m, true);
        if (jD0 != this.t.m) {
            this.t = g(aVar, jD0, this.t.d);
            if (z) {
                this.o.g(4);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00e1 */
    /* JADX WARN: Code duplicated, block: B:66:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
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
    public final void b0(e eVar) throws Throwable {
        long jLongValue;
        long jLongValue2;
        boolean z;
        i4.r.a aVarI;
        Throwable th;
        long j2;
        long jA;
        this.o.e(1);
        Pair<Object, Long> pairW = W(eVar, true);
        int i = -9223372036854775807;
        if (pairW == null) {
            aVarI = this.t.i(this.B, this.f90j, this.f91k);
            z = true;
            jLongValue2 = -9223372036854775807L;
            jLongValue = -9223372036854775807L;
        } else {
            Object obj = pairW.first;
            jLongValue = ((Long) pairW.second).longValue();
            i4.r.a aVarV = this.r.v(obj, jLongValue);
            if (aVarV.b()) {
                jLongValue2 = 0;
                z = true;
            } else {
                jLongValue2 = ((Long) pairW.second).longValue();
                z = eVar.c == -9223372036854775807L;
            }
            aVarI = aVarV;
        }
        int i2 = 2;
        try {
            try {
                if (this.u != null && this.D <= 0) {
                    if (jLongValue2 == -9223372036854775807L) {
                        t0(4);
                        S(false, false, true, false, true);
                    } else {
                        i2 = 2;
                        if (aVarI.equals(this.t.b)) {
                            g0 g0VarN = this.r.n();
                            jA = (g0VarN == null || !g0VarN.d || jLongValue2 == 0) ? jLongValue2 : g0VarN.a.a(jLongValue2, this.s);
                            if (j.b(jA) == j.b(this.t.m)) {
                                this.t = g(aVarI, this.t.m, jLongValue);
                                if (z) {
                                    this.o.g(2);
                                    return;
                                }
                                return;
                            }
                        } else {
                            jA = jLongValue2;
                        }
                        long jC0 = c0(aVarI, jA);
                        z |= jLongValue2 != jC0;
                        j2 = jC0;
                    }
                    this.t = g(aVarI, j2, jLongValue);
                    if (z) {
                        this.o.g(i2);
                    }
                }
                this.E = eVar;
                j2 = jLongValue2;
                this.t = g(aVarI, j2, jLongValue);
                if (z) {
                    this.o.g(i2);
                }
            } catch (Throwable th2) {
                th = th2;
                this.t = g(aVarI, jLongValue2, jLongValue);
                if (z) {
                    this.o.g(i);
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            i = 2;
        }
    }

    public final long c0(i4.r.a aVar, long j2) throws ExoPlaybackException {
        return d0(aVar, j2, this.r.n() != this.r.o());
    }

    public void e(i4.q qVar) {
        this.f88g.obtainMessage(9, qVar).sendToTarget();
    }

    public final void h0(k0 k0Var, boolean z) {
        this.f88g.obtainMessage(17, z ? 1 : 0, 0, k0Var).sendToTarget();
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00c9 */
    /* JADX WARN: Code duplicated, block: B:61:0x00d0 */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        Throwable e2;
        ExoPlaybackException exoPlaybackExceptionCreateForUnexpected;
        try {
            switch (message.what) {
                case 0:
                    O((i4.r) message.obj, message.arg1 != 0, message.arg2 != 0);
                    break;
                case 1:
                    l0(message.arg1 != 0);
                    break;
                case 2:
                    j();
                    break;
                case 3:
                    b0((e) message.obj);
                    break;
                case 4:
                    n0((k0) message.obj);
                    break;
                case 5:
                    q0((s0) message.obj);
                    break;
                case 6:
                    z0(false, message.arg1 != 0, true);
                    break;
                case 7:
                    Q();
                    return true;
                case 8:
                    z((b) message.obj);
                    break;
                case 9:
                    w((i4.q) message.obj);
                    break;
                case 10:
                    u((i4.q) message.obj);
                    break;
                case 11:
                    R();
                    break;
                case 12:
                    p0(message.arg1);
                    break;
                case 13:
                    s0(message.arg1 != 0);
                    break;
                case 14:
                    j0(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 15:
                    e0((n0) message.obj);
                    break;
                case 16:
                    g0((n0) message.obj);
                    break;
                case 17:
                    x((k0) message.obj, message.arg1 != 0);
                    break;
                default:
                    return false;
            }
            F();
        } catch (ExoPlaybackException e3) {
            e5.k.d("ExoPlayerImplInternal", n(e3), e3);
            z0(true, false, false);
            this.t = this.t.d(e3);
            F();
        } catch (IOException e4) {
            e5.k.d("ExoPlayerImplInternal", "Source error", e4);
            z0(false, false, false);
            this.t = this.t.d(ExoPlaybackException.createForSource(e4));
            F();
        } catch (OutOfMemoryError e6) {
            e2 = e6;
            e5.k.d("ExoPlayerImplInternal", "Internal runtime error", e2);
            if (e2 instanceof OutOfMemoryError) {
                exoPlaybackExceptionCreateForUnexpected = ExoPlaybackException.createForOutOfMemoryError((OutOfMemoryError) e2);
            } else {
                exoPlaybackExceptionCreateForUnexpected = ExoPlaybackException.createForUnexpected((RuntimeException) e2);
            }
            z0(true, false, false);
            this.t = this.t.d(exoPlaybackExceptionCreateForUnexpected);
            F();
        } catch (RuntimeException e7) {
            e2 = e7;
            e5.k.d("ExoPlayerImplInternal", "Internal runtime error", e2);
            if (e2 instanceof OutOfMemoryError) {
                exoPlaybackExceptionCreateForUnexpected = ExoPlaybackException.createForOutOfMemoryError((OutOfMemoryError) e2);
            } else {
                exoPlaybackExceptionCreateForUnexpected = ExoPlaybackException.createForUnexpected((RuntimeException) e2);
            }
            z0(true, false, false);
            this.t = this.t.d(exoPlaybackExceptionCreateForUnexpected);
            F();
        }
        return true;
    }

    public final void i(o0 o0Var) throws ExoPlaybackException {
        this.n.a(o0Var);
        m(o0Var);
        o0Var.disable();
    }

    public final void i0() {
        for (o0 o0Var : this.a) {
            if (o0Var.getStream() != null) {
                o0Var.setCurrentStreamFinal();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:84:0x011c */
    /* JADX WARN: Code duplicated, block: B:86:0x0121 */
    /* JADX WARN: Code duplicated, block: B:96:0x0145 */
    /* JADX WARN: Code duplicated, block: B:98:0x014d */
    /* JADX WARN: Instruction removed from duplicated block: B:84:0x011c, please report this as an issue */
    public final void j() throws ExoPlaybackException, IOException {
        boolean z;
        boolean z2;
        int i;
        int i2;
        long jUptimeMillis = this.q.uptimeMillis();
        D0();
        int i3 = this.t.e;
        if (i3 == 1 || i3 == 4) {
            this.f88g.removeMessages(2);
            return;
        }
        g0 g0VarN = this.r.n();
        if (g0VarN == null) {
            Y(jUptimeMillis, 10L);
            return;
        }
        e5.e0.a("doSomeWork");
        E0();
        if (g0VarN.d) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            g0VarN.a.discardBuffer(this.t.m - this.l, this.m);
            boolean z3 = true;
            boolean z4 = true;
            int i5 = 0;
            while (true) {
                o0[] o0VarArr = this.a;
                if (i5 >= o0VarArr.length) {
                    break;
                }
                o0 o0Var = o0VarArr[i5];
                if (o0Var.getState() != 0) {
                    o0Var.render(this.F, jElapsedRealtime);
                    z3 = z3 && o0Var.isEnded();
                    boolean z5 = g0VarN.c[i5] != o0Var.getStream();
                    boolean z6 = z5 || (!z5 && g0VarN.j() != null && o0Var.hasReadStreamToEnd()) || o0Var.isReady() || o0Var.isEnded();
                    z4 = z4 && z6;
                    if (!z6) {
                        o0Var.maybeThrowStreamError();
                    }
                }
                i5++;
            }
            z = z3;
            z2 = z4;
        } else {
            g0VarN.a.maybeThrowPrepareError();
            z = true;
            z2 = true;
        }
        long j2 = g0VarN.f.e;
        if (z && g0VarN.d && ((j2 == -9223372036854775807L || j2 <= this.t.m) && g0VarN.f.f92g)) {
            t0(4);
            A0();
        } else {
            if (this.t.e != 2 || !w0(z2)) {
                if (this.t.e == 3 && (this.v.length != 0 ? !z2 : !C())) {
                    this.y = this.x;
                    i = 2;
                    t0(2);
                    A0();
                }
                if (this.t.e == i) {
                    for (o0 o0Var2 : this.v) {
                        o0Var2.maybeThrowStreamError();
                    }
                }
                if ((!this.x && this.t.e == 3) || (i2 = this.t.e) == 2) {
                    Y(jUptimeMillis, 10L);
                } else if (this.v.length != 0 || i2 == 4) {
                    this.f88g.removeMessages(2);
                } else {
                    Y(jUptimeMillis, 1000L);
                }
                e5.e0.c();
            }
            t0(3);
            if (this.x) {
                x0();
            }
        }
        i = 2;
        if (this.t.e == i) {
            while (i < r5) {
                o0Var2.maybeThrowStreamError();
            }
        }
        if (!this.x) {
            if (this.v.length != 0) {
                this.f88g.removeMessages(2);
            } else {
                this.f88g.removeMessages(2);
            }
        } else if (this.v.length != 0) {
            this.f88g.removeMessages(2);
        } else {
            this.f88g.removeMessages(2);
        }
        e5.e0.c();
    }

    public final void j0(boolean z, @Nullable AtomicBoolean atomicBoolean) {
        if (this.C != z) {
            this.C = z;
            if (!z) {
                for (o0 o0Var : this.a) {
                    if (o0Var.getState() == 0) {
                        o0Var.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    public final void k(int i, boolean z, int i2) throws ExoPlaybackException {
        g0 g0VarN = this.r.n();
        o0 o0Var = this.a[i];
        this.v[i2] = o0Var;
        if (o0Var.getState() == 0) {
            a5.e eVarO = g0VarN.o();
            q0 q0Var = eVarO.b[i];
            Format[] formatArrO = o(eVarO.c.a(i));
            boolean z2 = this.x && this.t.e == 3;
            o0Var.e(q0Var, formatArrO, g0VarN.c[i], this.F, !z && z2, g0VarN.l());
            this.n.c(o0Var);
            if (z2) {
                o0Var.start();
            }
        }
    }

    public void k0(boolean z) {
        this.f88g.obtainMessage(1, z ? 1 : 0, 0).sendToTarget();
    }

    public final void l(boolean[] zArr, int i) throws ExoPlaybackException {
        this.v = new o0[i];
        a5.e eVarO = this.r.n().o();
        for (int i2 = 0; i2 < this.a.length; i2++) {
            if (!eVarO.c(i2)) {
                this.a[i2].reset();
            }
        }
        int i3 = 0;
        for (int i5 = 0; i5 < this.a.length; i5++) {
            if (eVarO.c(i5)) {
                k(i5, zArr[i5], i3);
                i3++;
            }
        }
    }

    public void m0(k0 k0Var) {
        this.f88g.obtainMessage(4, k0Var).sendToTarget();
    }

    public final String n(ExoPlaybackException exoPlaybackException) {
        if (exoPlaybackException.type != 1) {
            return "Playback error.";
        }
        return "Renderer error: index=" + exoPlaybackException.rendererIndex + ", type=" + e5.h0.U(this.a[exoPlaybackException.rendererIndex].getTrackType()) + ", format=" + exoPlaybackException.rendererFormat + ", rendererSupport=" + p0.f(exoPlaybackException.rendererFormatSupport);
    }

    public final void n0(k0 k0Var) {
        this.n.b(k0Var);
        h0(this.n.getPlaybackParameters(), true);
    }

    public void o0(int i) {
        this.f88g.obtainMessage(12, i, 0).sendToTarget();
    }

    public void onTrackSelectionsInvalidated() {
        this.f88g.sendEmptyMessage(11);
    }

    public final long p() {
        g0 g0VarO = this.r.o();
        if (g0VarO == null) {
            return 0L;
        }
        long jL = g0VarO.l();
        if (!g0VarO.d) {
            return jL;
        }
        int i = 0;
        while (true) {
            o0[] o0VarArr = this.a;
            if (i >= o0VarArr.length) {
                return jL;
            }
            if (o0VarArr[i].getState() != 0 && this.a[i].getStream() == g0VarO.c[i]) {
                long readingPositionUs = this.a[i].getReadingPositionUs();
                if (readingPositionUs == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jL = Math.max(readingPositionUs, jL);
            }
            i++;
        }
    }

    public final void p0(int i) throws ExoPlaybackException {
        this.A = i;
        if (!this.r.C(i)) {
            a0(true);
        }
        v(false);
    }

    public final Pair<Object, Long> q(u0 u0Var, int i, long j2) {
        return u0Var.j(this.f90j, this.f91k, i, j2);
    }

    public final void q0(s0 s0Var) {
        this.s = s0Var;
    }

    public Looper r() {
        return this.f89h.getLooper();
    }

    public void r0(boolean z) {
        this.f88g.obtainMessage(13, z ? 1 : 0, 0).sendToTarget();
    }

    public final long s() {
        return t(this.t.f100k);
    }

    public final void s0(boolean z) throws ExoPlaybackException {
        this.B = z;
        if (!this.r.D(z)) {
            a0(true);
        }
        v(false);
    }

    public final long t(long j2) {
        g0 g0VarI = this.r.i();
        if (g0VarI == null) {
            return 0L;
        }
        return Math.max(0L, j2 - g0VarI.y(this.F));
    }

    public final void t0(int i) {
        j0 j0Var = this.t;
        if (j0Var.e != i) {
            this.t = j0Var.e(i);
        }
    }

    public final void u(i4.q qVar) {
        if (this.r.s(qVar)) {
            this.r.t(this.F);
            E();
        }
    }

    public final boolean u0() {
        g0 g0VarN;
        g0 g0VarJ;
        if (!this.x || (g0VarN = this.r.n()) == null || (g0VarJ = g0VarN.j()) == null) {
            return false;
        }
        return (g0VarN != this.r.o() || A()) && this.F >= g0VarJ.m();
    }

    public final void v(boolean z) {
        g0 g0VarI = this.r.i();
        i4.r.a aVar = g0VarI == null ? this.t.b : g0VarI.f.a;
        boolean z2 = !this.t.f99j.equals(aVar);
        if (z2) {
            this.t = this.t.b(aVar);
        }
        j0 j0Var = this.t;
        j0Var.f100k = g0VarI == null ? j0Var.m : g0VarI.i();
        this.t.l = s();
        if ((z2 || z) && g0VarI != null && g0VarI.d) {
            C0(g0VarI.n(), g0VarI.o());
        }
    }

    public final void w(i4.q qVar) throws ExoPlaybackException {
        if (this.r.s(qVar)) {
            g0 g0VarI = this.r.i();
            g0VarI.p(this.n.getPlaybackParameters().a, this.t.a);
            C0(g0VarI.n(), g0VarI.o());
            if (g0VarI == this.r.n()) {
                T(g0VarI.f.b);
                F0(null);
            }
            E();
        }
    }

    public final boolean w0(boolean z) {
        if (this.v.length == 0) {
            return C();
        }
        if (!z) {
            return false;
        }
        if (!this.t.f97g) {
            return true;
        }
        g0 g0VarI = this.r.i();
        return (g0VarI.q() && g0VarI.f.f92g) || this.e.shouldStartPlayback(s(), this.n.getPlaybackParameters().a, this.y);
    }

    public final void x(k0 k0Var, boolean z) throws ExoPlaybackException {
        this.i.obtainMessage(1, z ? 1 : 0, 0, k0Var).sendToTarget();
        G0(k0Var.a);
        for (o0 o0Var : this.a) {
            if (o0Var != null) {
                o0Var.c(k0Var.a);
            }
        }
    }

    public final void y() {
        if (this.t.e != 1) {
            t0(4);
        }
        S(false, false, true, false, true);
    }

    public void y0(boolean z) {
        this.f88g.obtainMessage(6, z ? 1 : 0, 0).sendToTarget();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0110 */
    /* JADX WARN: Code duplicated, block: B:48:0x0118 */
    /* JADX WARN: Code duplicated, block: B:50:0x011e */
    /* JADX WARN: Code duplicated, block: B:55:0x013d */
    /* JADX WARN: Code duplicated, block: B:56:0x0140 */
    /* JADX WARN: Code duplicated, block: B:61:0x012c */
    /* JADX WARN: Code duplicated, block: B:63:0x0118 */
    public final void z(b bVar) throws ExoPlaybackException {
        i4.r.a aVar;
        long jLongValue;
        long jLongValue2;
        i4.r.a aVarV;
        g0 g0VarN;
        long j2;
        if (bVar.a != this.u) {
            return;
        }
        this.o.e(this.D);
        this.D = 0;
        u0 u0Var = this.t.a;
        u0 u0Var2 = bVar.b;
        this.r.y(u0Var2);
        this.t = this.t.f(u0Var2);
        V();
        i4.r.a aVar2 = this.t.b;
        long j4 = aVar2.b() ? this.t.d : this.t.m;
        e eVar = this.E;
        if (eVar == null) {
            if (j4 == -9223372036854775807L && !u0Var2.q()) {
                Pair<Object, Long> pairQ = q(u0Var2, u0Var2.a(this.B), -9223372036854775807L);
                i4.r.a aVarV2 = this.r.v(pairQ.first, ((Long) pairQ.second).longValue());
                jLongValue = !aVarV2.b() ? ((Long) pairQ.second).longValue() : j4;
                aVar = aVarV2;
            } else if (u0Var2.b(aVar2.a) == -1) {
                Object objX = X(aVar2.a, u0Var, u0Var2);
                if (objX == null) {
                    y();
                    return;
                } else {
                    Pair<Object, Long> pairQ2 = q(u0Var2, u0Var2.h(objX, this.f91k).c, -9223372036854775807L);
                    jLongValue2 = ((Long) pairQ2.second).longValue();
                    aVarV = this.r.v(pairQ2.first, jLongValue2);
                }
            } else {
                i4.r.a aVarV3 = this.r.v(this.t.b.a, j4);
                if (!this.t.b.b() && !aVarV3.b()) {
                    aVarV3 = this.t.b;
                }
                aVar = aVarV3;
                jLongValue = j4;
            }
            if (this.t.b.equals(aVar) || j4 != jLongValue) {
                g0VarN = this.r.n();
                if (g0VarN != null) {
                    while (g0VarN.j() != null) {
                        g0VarN = g0VarN.j();
                        if (g0VarN.f.a.equals(aVar)) {
                            g0VarN.f = this.r.p(g0VarN.f);
                        }
                    }
                }
                if (aVar.b()) {
                    j2 = 0;
                } else {
                    j2 = jLongValue;
                }
                this.t = g(aVar, c0(aVar, j2), jLongValue);
            } else if (!this.r.B(this.F, p())) {
                a0(false);
            }
            v(false);
        }
        Pair<Object, Long> pairW = W(eVar, true);
        this.E = null;
        if (pairW == null) {
            y();
            return;
        } else {
            jLongValue2 = ((Long) pairW.second).longValue();
            aVarV = this.r.v(pairW.first, jLongValue2);
        }
        aVar = aVarV;
        jLongValue = jLongValue2;
        if (this.t.b.equals(aVar)) {
            g0VarN = this.r.n();
            if (g0VarN != null) {
                while (g0VarN.j() != null) {
                    g0VarN = g0VarN.j();
                    if (g0VarN.f.a.equals(aVar)) {
                        g0VarN.f = this.r.p(g0VarN.f);
                    }
                }
            }
            if (aVar.b()) {
                j2 = 0;
            } else {
                j2 = jLongValue;
            }
            this.t = g(aVar, c0(aVar, j2), jLongValue);
        } else {
            g0VarN = this.r.n();
            if (g0VarN != null) {
                while (g0VarN.j() != null) {
                    g0VarN = g0VarN.j();
                    if (g0VarN.f.a.equals(aVar)) {
                        g0VarN.f = this.r.p(g0VarN.f);
                    }
                }
            }
            if (aVar.b()) {
                j2 = 0;
            } else {
                j2 = jLongValue;
            }
            this.t = g(aVar, c0(aVar, j2), jLongValue);
        }
        v(false);
    }

    public c0(o0[] o0VarArr, a5.d dVar, a5.e eVar, f0 f0Var, c5.c cVar, boolean z, int i, boolean z2, Handler handler, e5.b bVar) {
        this.a = o0VarArr;
        this.c = dVar;
        this.d = eVar;
        this.e = f0Var;
        this.f = cVar;
        this.x = z;
        this.A = i;
        this.B = z2;
        this.i = handler;
        this.q = bVar;
        this.l = f0Var.getBackBufferDurationUs();
        this.m = f0Var.retainBackBufferFromKeyframe();
        this.t = j0.h(-9223372036854775807L, eVar);
        this.b = new p0[o0VarArr.length];
        for (int i2 = 0; i2 < o0VarArr.length; i2++) {
            o0VarArr[i2].setIndex(i2);
            this.b[i2] = o0VarArr[i2].getCapabilities();
        }
        this.n = new h(this, bVar);
        this.p = new ArrayList<>();
        this.v = new o0[0];
        this.f90j = new u0.c();
        this.f91k = new u0.b();
        dVar.b(this, cVar);
        HandlerThread handlerThread = new HandlerThread("ExoPlayerImplInternal:Handler", -16);
        this.f89h = handlerThread;
        handlerThread.start();
        this.f88g = bVar.createHandler(handlerThread.getLooper(), this);
        this.H = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(n0 n0Var) {
        try {
            h(n0Var);
        } catch (ExoPlaybackException e2) {
            e5.k.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
            throw new RuntimeException(e2);
        }
    }

    public final void E() {
        boolean zV0 = v0();
        this.z = zV0;
        if (zV0) {
            this.r.i().d(this.F);
        }
        B0();
    }

    @Nullable
    public final Object X(Object obj, u0 u0Var, u0 u0Var2) {
        int iB = u0Var.b(obj);
        int i = u0Var.i();
        int iD = iB;
        int iB2 = -1;
        for (int i2 = 0; i2 < i && iB2 == -1; i2++) {
            iD = u0Var.d(iD, this.f91k, this.f90j, this.A, this.B);
            if (iD == -1) {
                break;
            }
            iB2 = u0Var2.b(u0Var.m(iD));
        }
        if (iB2 == -1) {
            return null;
        }
        return u0Var2.m(iB2);
    }

    public final long d0(i4.r.a aVar, long j2, boolean z) throws ExoPlaybackException {
        A0();
        this.y = false;
        j0 j0Var = this.t;
        if (j0Var.e != 1 && !j0Var.a.q()) {
            t0(2);
        }
        g0 g0VarN = this.r.n();
        g0 g0VarA = g0VarN;
        while (g0VarA != null) {
            if (aVar.equals(g0VarA.f.a) && g0VarA.d) {
                this.r.u(g0VarA);
                break;
            }
            g0VarA = this.r.a();
        }
        if (z || g0VarN != g0VarA || (g0VarA != null && g0VarA.z(j2) < 0)) {
            for (o0 o0Var : this.v) {
                i(o0Var);
            }
            this.v = new o0[0];
            g0VarN = null;
            if (g0VarA != null) {
                g0VarA.x(0L);
            }
        }
        if (g0VarA != null) {
            F0(g0VarN);
            if (g0VarA.e) {
                long jSeekToUs = g0VarA.a.seekToUs(j2);
                g0VarA.a.discardBuffer(jSeekToUs - this.l, this.m);
                j2 = jSeekToUs;
            }
            T(j2);
            E();
        } else {
            this.r.e(true);
            this.t = this.t.g(TrackGroupArray.d, this.d);
            T(j2);
        }
        v(false);
        this.f88g.sendEmptyMessage(2);
        return j2;
    }

    public final void e0(n0 n0Var) throws ExoPlaybackException {
        if (n0Var.e() == -9223372036854775807L) {
            f0(n0Var);
            return;
        }
        if (this.u != null && this.D <= 0) {
            c cVar = new c(n0Var);
            if (U(cVar)) {
                this.p.add(cVar);
                Collections.sort(this.p);
                return;
            } else {
                n0Var.j(false);
                return;
            }
        }
        this.p.add(new c(n0Var));
    }

    public final void f0(n0 n0Var) throws ExoPlaybackException {
        if (n0Var.c().getLooper() == this.f88g.getLooper()) {
            h(n0Var);
            int i = this.t.e;
            if (i == 3 || i == 2) {
                this.f88g.sendEmptyMessage(2);
                return;
            }
            return;
        }
        this.f88g.obtainMessage(16, n0Var).sendToTarget();
    }

    public final void g0(n0 n0Var) {
        Handler handlerC = n0Var.c();
        if (!handlerC.getLooper().getThread().isAlive()) {
            e5.k.h("TAG", "Trying to send message on a dead thread.");
            n0Var.j(false);
        } else {
            handlerC.post(new b0(this, n0Var));
        }
    }

    public final void h(n0 n0Var) throws ExoPlaybackException {
        if (n0Var.i()) {
            return;
        }
        try {
            n0Var.f().handleMessage(n0Var.getType(), n0Var.d());
        } finally {
            n0Var.j(true);
        }
    }

    public final void m(o0 o0Var) throws ExoPlaybackException {
        if (o0Var.getState() == 2) {
            o0Var.stop();
        }
    }

    public final boolean v0() {
        if (!B()) {
            return false;
        }
        return this.e.shouldContinueLoading(t(this.r.i().k()), this.n.getPlaybackParameters().a);
    }
}
