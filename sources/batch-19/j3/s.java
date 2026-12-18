package j3;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.IllegalSeekPositionException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: ExoPlayerImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class s extends d {
    public final a5.e b;
    public final o0[] c;
    public final a5.d d;
    public final Handler e;
    public final c0 f;
    public final Handler g;
    public final CopyOnWriteArrayList<d.a> h;
    public final u0.b i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayDeque<Runnable> f27j;
    public i4.r k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f28l;
    public int m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f29o;
    public int p;
    public boolean q;
    public boolean r;
    public int s;
    public k0 t;
    public s0 u;
    public j0 v;
    public int w;
    public int x;
    public long y;

    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            s.this.C(message);
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    public static final class b implements Runnable {
        public final j0 a;
        public final CopyOnWriteArrayList<d.a> b;
        public final a5.d c;
        public final boolean d;
        public final int e;
        public final int f;
        public final boolean g;
        public final boolean h;
        public final boolean i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f30j;
        public final boolean k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f31l;
        public final boolean m;
        public final boolean n;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(m0.b bVar) {
            bVar.j(this.a.a, this.f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(m0.b bVar) {
            bVar.onPositionDiscontinuity(this.e);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(m0.b bVar) {
            bVar.a(this.a.f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(m0.b bVar) {
            j0 j0Var = this.a;
            bVar.u(j0Var.h, j0Var.i.c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(m0.b bVar) {
            bVar.onLoadingChanged(this.a.g);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(m0.b bVar) {
            bVar.onPlayerStateChanged(this.m, this.a.e);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(m0.b bVar) {
            bVar.onIsPlayingChanged(this.a.e == 3);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f30j || this.f == 0) {
                s.F(this.b, new t(this));
            }
            if (this.d) {
                s.F(this.b, new u(this));
            }
            if (this.i) {
                s.F(this.b, new v(this));
            }
            if (this.f31l) {
                this.c.d(this.a.i.d);
                s.F(this.b, new w(this));
            }
            if (this.k) {
                s.F(this.b, new x(this));
            }
            if (this.h) {
                s.F(this.b, new y(this));
            }
            if (this.n) {
                s.F(this.b, new z(this));
            }
            if (this.g) {
                s.F(this.b, new a0());
            }
        }

        public b(j0 j0Var, j0 j0Var2, CopyOnWriteArrayList<d.a> copyOnWriteArrayList, a5.d dVar, boolean z, int i, int i2, boolean z2, boolean z3, boolean z4) {
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            this.a = j0Var;
            this.b = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
            this.c = dVar;
            this.d = z;
            this.e = i;
            this.f = i2;
            this.g = z2;
            this.m = z3;
            this.n = z4;
            if (j0Var2.e != j0Var.e) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.h = z5;
            ExoPlaybackException exoPlaybackException = j0Var2.f;
            ExoPlaybackException exoPlaybackException2 = j0Var.f;
            if (exoPlaybackException != exoPlaybackException2 && exoPlaybackException2 != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.i = z6;
            if (j0Var2.a != j0Var.a) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.f30j = z7;
            if (j0Var2.g != j0Var.g) {
                z8 = true;
            } else {
                z8 = false;
            }
            this.k = z8;
            this.f31l = j0Var2.i != j0Var.i;
        }
    }

    @SuppressLint({"HandlerLeak"})
    public s(o0[] o0VarArr, a5.d dVar, f0 f0Var, c5.c cVar, e5.b bVar, Looper looper) {
        e5.k.f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.11.7] [" + e5.h0.e + "]");
        e5.a.f(o0VarArr.length > 0);
        this.c = (o0[]) e5.a.e(o0VarArr);
        this.d = (a5.d) e5.a.e(dVar);
        this.f28l = false;
        this.n = 0;
        this.f29o = false;
        this.h = new CopyOnWriteArrayList<>();
        a5.e eVar = new a5.e(new q0[o0VarArr.length], new com.google.android.exoplayer2.trackselection.c[o0VarArr.length], null);
        this.b = eVar;
        this.i = new u0.b();
        this.t = k0.e;
        this.u = s0.g;
        this.m = 0;
        a aVar = new a(looper);
        this.e = aVar;
        this.v = j0.h(0L, eVar);
        this.f27j = new ArrayDeque<>();
        c0 c0Var = new c0(o0VarArr, dVar, eVar, f0Var, cVar, this.f28l, this.n, this.f29o, aVar, bVar);
        this.f = c0Var;
        this.g = new Handler(c0Var.r());
    }

    public final void V(j0 j0Var, boolean z, int i, int i2, boolean z2) {
        boolean zI = i();
        j0 j0Var2 = this.v;
        this.v = j0Var;
        O(new b(j0Var, j0Var2, this.h, this.d, z, i, i2, z2, this.f28l, zI != i()));
    }

    @Nullable
    public m0.c getTextComponent() {
        return null;
    }

    @Nullable
    public m0.d getVideoComponent() {
        return null;
    }

    public void setPlayWhenReady(boolean z) {
        S(z, 0);
    }

    public static /* synthetic */ void J(boolean z, boolean z2, int i, boolean z3, int i2, boolean z4, boolean z5, m0.b bVar) {
        if (z) {
            bVar.onPlayerStateChanged(z2, i);
        }
        if (z3) {
            bVar.onPlaybackSuppressionReasonChanged(i2);
        }
        if (z4) {
            bVar.onIsPlayingChanged(z5);
        }
    }

    public final j0 A(boolean z, boolean z2, boolean z3, int i) {
        if (z) {
            this.w = 0;
            this.x = 0;
            this.y = 0L;
        } else {
            this.w = getCurrentWindowIndex();
            this.x = x();
            this.y = getCurrentPosition();
        }
        boolean z4 = z || z2;
        i4.r.a aVarI = z4 ? this.v.i(this.f29o, ((d) this).a, this.i) : this.v.b;
        long j2 = z4 ? 0L : this.v.m;
        return new j0(z2 ? u0.a : this.v.a, aVarI, j2, z4 ? -9223372036854775807L : this.v.d, i, z3 ? null : this.v.f, false, z2 ? TrackGroupArray.d : this.v.h, z2 ? this.b : this.v.i, aVarI, j2, 0L, j2);
    }

    public a5.d B() {
        return this.d;
    }

    public void C(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException();
            }
            E((k0) message.obj, message.arg1 != 0);
        } else {
            j0 j0Var = (j0) message.obj;
            int i2 = message.arg1;
            int i3 = message.arg2;
            D(j0Var, i2, i3 != -1, i3);
        }
    }

    public final void D(j0 j0Var, int i, boolean z, int i2) {
        int i3 = this.p - i;
        this.p = i3;
        if (i3 == 0) {
            if (j0Var.c == -9223372036854775807L) {
                j0Var = j0Var.c(j0Var.b, 0L, j0Var.d, j0Var.l);
            }
            j0 j0Var2 = j0Var;
            if (!this.v.a.q() && j0Var2.a.q()) {
                this.x = 0;
                this.w = 0;
                this.y = 0L;
            }
            int i4 = this.q ? 0 : 2;
            boolean z2 = this.r;
            this.q = false;
            this.r = false;
            V(j0Var2, z, i2, i4, z2);
        }
    }

    public final void E(k0 k0Var, boolean z) {
        if (z) {
            this.s--;
        }
        if (this.s != 0 || this.t.equals(k0Var)) {
            return;
        }
        this.t = k0Var;
        N(new p(k0Var));
    }

    public final void N(d.b bVar) {
        O(new r(new CopyOnWriteArrayList(this.h), bVar));
    }

    public final void O(Runnable runnable) {
        boolean z = !this.f27j.isEmpty();
        this.f27j.addLast(runnable);
        if (z) {
            return;
        }
        while (!this.f27j.isEmpty()) {
            this.f27j.peekFirst().run();
            this.f27j.removeFirst();
        }
    }

    public void Q(i4.r rVar, boolean z, boolean z2) {
        this.k = rVar;
        j0 j0VarA = A(z, z2, true, 2);
        this.q = true;
        this.p++;
        this.f.N(rVar, z, z2);
        V(j0VarA, false, 4, 1, false);
    }

    public void R() {
        e5.k.f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.11.7] [" + e5.h0.e + "] [" + d0.b() + "]");
        this.k = null;
        this.f.P();
        this.e.removeCallbacksAndMessages(null);
        this.v = A(false, false, false, 1);
    }

    public void T(@Nullable k0 k0Var) {
        if (k0Var == null) {
            k0Var = k0.e;
        }
        if (this.t.equals(k0Var)) {
            return;
        }
        this.s++;
        this.t = k0Var;
        this.f.m0(k0Var);
        N(new o(k0Var));
    }

    public final boolean U() {
        return this.v.a.q() || this.p > 0;
    }

    public void a(m0.b bVar) {
        this.h.addIfAbsent(new d.a(bVar));
    }

    public void e(m0.b bVar) {
        for (d.a aVar : this.h) {
            if (aVar.a.equals(bVar)) {
                aVar.b();
                this.h.remove(aVar);
            }
        }
    }

    public u0 getCurrentTimeline() {
        return this.v.a;
    }

    public TrackGroupArray getCurrentTrackGroups() {
        return this.v.h;
    }

    public a5.c getCurrentTrackSelections() {
        return this.v.i.c;
    }

    public boolean getPlayWhenReady() {
        return this.f28l;
    }

    public int getPlaybackState() {
        return this.v.e;
    }

    public int getPlaybackSuppressionReason() {
        return this.m;
    }

    public int getRendererType(int i) {
        return this.c[i].getTrackType();
    }

    public int getRepeatMode() {
        return this.n;
    }

    public boolean getShuffleModeEnabled() {
        return this.f29o;
    }

    public long getTotalBufferedDuration() {
        return j.b(this.v.l);
    }

    public void seekTo(int i, long j2) {
        u0 u0Var = this.v.a;
        if (i < 0 || (!u0Var.q() && i >= u0Var.p())) {
            throw new IllegalSeekPositionException(u0Var, i, j2);
        }
        this.r = true;
        this.p++;
        if (isPlayingAd()) {
            e5.k.h("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            this.e.obtainMessage(0, 1, -1, this.v).sendToTarget();
            return;
        }
        this.w = i;
        if (u0Var.q()) {
            this.y = j2 == -9223372036854775807L ? 0L : j2;
            this.x = 0;
        } else {
            long jB = j2 == -9223372036854775807L ? u0Var.n(i, ((d) this).a).b() : j.a(j2);
            Pair pairJ = u0Var.j(((d) this).a, this.i, i, jB);
            this.y = j.b(jB);
            this.x = u0Var.b(pairJ.first);
        }
        this.f.Z(u0Var, i, j.a(j2));
        N(new l());
    }

    public void setRepeatMode(int i) {
        if (this.n != i) {
            this.n = i;
            this.f.o0(i);
            N(new q(i));
        }
    }

    public void setShuffleModeEnabled(boolean z) {
        if (this.f29o != z) {
            this.f29o = z;
            this.f.r0(z);
            N(new n(z));
        }
    }

    public void stop(boolean z) {
        if (z) {
            this.k = null;
        }
        j0 j0VarA = A(z, z, z, 1);
        this.p++;
        this.f.y0(z);
        V(j0VarA, false, 4, 1, false);
    }

    public n0 u(n0.b bVar) {
        return new n0(this.f, bVar, this.v.a, getCurrentWindowIndex(), this.g);
    }

    public Looper v() {
        return this.e.getLooper();
    }

    @Nullable
    public ExoPlaybackException y() {
        return this.v.f;
    }

    public k0 z() {
        return this.t;
    }

    public static void F(CopyOnWriteArrayList<d.a> copyOnWriteArrayList, d.b bVar) {
        Iterator<d.a> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
    }

    public final long P(i4.r.a aVar, long j2) {
        long jB = j.b(j2);
        this.v.a.h(aVar.a, this.i);
        return jB + this.i.k();
    }

    public void S(boolean z, int i) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean zI = i();
        if (this.f28l && this.m == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && i == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 != z3) {
            this.f.k0(z3);
        }
        if (this.f28l != z) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (this.m != i) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f28l = z;
        this.m = i;
        boolean zI2 = i();
        if (zI != zI2) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z4 || z5 || z6) {
            N(new m(z4, z, this.v.e, z5, i, z6, zI2));
        }
    }

    public long getBufferedPosition() {
        if (isPlayingAd()) {
            j0 j0Var = this.v;
            if (j0Var.j.equals(j0Var.b)) {
                return j.b(this.v.k);
            }
            return getDuration();
        }
        return w();
    }

    public long getContentPosition() {
        if (isPlayingAd()) {
            j0 j0Var = this.v;
            j0Var.a.h(j0Var.b.a, this.i);
            j0 j0Var2 = this.v;
            if (j0Var2.d == -9223372036854775807L) {
                return j0Var2.a.n(getCurrentWindowIndex(), ((d) this).a).a();
            }
            return this.i.k() + j.b(this.v.d);
        }
        return getCurrentPosition();
    }

    public int getCurrentAdGroupIndex() {
        if (isPlayingAd()) {
            return this.v.b.b;
        }
        return -1;
    }

    public int getCurrentAdIndexInAdGroup() {
        if (isPlayingAd()) {
            return this.v.b.c;
        }
        return -1;
    }

    public long getCurrentPosition() {
        if (U()) {
            return this.y;
        }
        if (this.v.b.b()) {
            return j.b(this.v.m);
        }
        j0 j0Var = this.v;
        return P(j0Var.b, j0Var.m);
    }

    public int getCurrentWindowIndex() {
        if (U()) {
            return this.w;
        }
        j0 j0Var = this.v;
        return j0Var.a.h(j0Var.b.a, this.i).c;
    }

    public long getDuration() {
        if (isPlayingAd()) {
            j0 j0Var = this.v;
            i4.r.a aVar = j0Var.b;
            j0Var.a.h(aVar.a, this.i);
            return j.b(this.i.b(aVar.b, aVar.c));
        }
        return g();
    }

    public boolean isPlayingAd() {
        if (!U() && this.v.b.b()) {
            return true;
        }
        return false;
    }

    public long w() {
        if (U()) {
            return this.y;
        }
        j0 j0Var = this.v;
        if (j0Var.j.d != j0Var.b.d) {
            return j0Var.a.n(getCurrentWindowIndex(), ((d) this).a).c();
        }
        long j2 = j0Var.k;
        if (this.v.j.b()) {
            j0 j0Var2 = this.v;
            u0.b bVarH = j0Var2.a.h(j0Var2.j.a, this.i);
            long jF = bVarH.f(this.v.j.b);
            if (jF == Long.MIN_VALUE) {
                j2 = bVarH.d;
            } else {
                j2 = jF;
            }
        }
        return P(this.v.j, j2);
    }

    public int x() {
        if (U()) {
            return this.x;
        }
        j0 j0Var = this.v;
        return j0Var.a.b(j0Var.b.a);
    }
}
