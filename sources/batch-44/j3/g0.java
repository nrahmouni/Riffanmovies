package j3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroupArray;

/* JADX INFO: compiled from: MediaPeriodHolder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class g0 {
    public final i4.q a;
    public final Object b;
    public final i4.i0[] c;
    public boolean d;
    public boolean e;
    public h0 f;
    public final boolean[] g;
    public final p0[] h;
    public final a5.d i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i4.r f7j;

    @Nullable
    public g0 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TrackGroupArray f8l;
    public a5.e m;
    public long n;

    public long b(a5.e eVar, long j2, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= eVar.a) {
                break;
            }
            boolean[] zArr2 = this.g;
            if (z || !eVar.b(this.m, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        g(this.c);
        f();
        this.m = eVar;
        h();
        a5.c cVar = eVar.c;
        long jD = this.a.d(cVar.b(), this.g, this.c, zArr, j2);
        c(this.c);
        this.e = false;
        int i2 = 0;
        while (true) {
            i4.i0[] i0VarArr = this.c;
            if (i2 >= i0VarArr.length) {
                return jD;
            }
            if (i0VarArr[i2] != null) {
                e5.a.f(eVar.c(i2));
                if (this.h[i2].getTrackType() != 6) {
                    this.e = true;
                }
            } else {
                e5.a.f(cVar.a(i2) == null);
            }
            i2++;
        }
    }

    public final void c(i4.i0[] i0VarArr) {
        int i = 0;
        while (true) {
            p0[] p0VarArr = this.h;
            if (i >= p0VarArr.length) {
                return;
            }
            if (p0VarArr[i].getTrackType() == 6 && this.m.c(i)) {
                i0VarArr[i] = new i4.k();
            }
            i++;
        }
    }

    public final void g(i4.i0[] i0VarArr) {
        int i = 0;
        while (true) {
            p0[] p0VarArr = this.h;
            if (i >= p0VarArr.length) {
                return;
            }
            if (p0VarArr[i].getTrackType() == 6) {
                i0VarArr[i] = null;
            }
            i++;
        }
    }

    public void p(float f, u0 u0Var) throws ExoPlaybackException {
        this.d = true;
        this.f8l = this.a.getTrackGroups();
        long jA = a(v(f, u0Var), this.f.b, false);
        long j2 = this.n;
        h0 h0Var = this.f;
        this.n = j2 + (h0Var.b - jA);
        this.f = h0Var.b(jA);
    }

    public long a(a5.e eVar, long j2, boolean z) {
        return b(eVar, j2, z, new boolean[this.h.length]);
    }

    public long i() {
        if (!this.d) {
            return this.f.b;
        }
        long bufferedPositionUs = this.e ? this.a.getBufferedPositionUs() : Long.MIN_VALUE;
        return bufferedPositionUs == Long.MIN_VALUE ? this.f.e : bufferedPositionUs;
    }

    @Nullable
    public g0 j() {
        return this.k;
    }

    public long k() {
        if (this.d) {
            return this.a.getNextLoadPositionUs();
        }
        return 0L;
    }

    public long l() {
        return this.n;
    }

    public long m() {
        return this.f.b + this.n;
    }

    public TrackGroupArray n() {
        return this.f8l;
    }

    public a5.e o() {
        return this.m;
    }

    public boolean q() {
        return this.d && (!this.e || this.a.getBufferedPositionUs() == Long.MIN_VALUE);
    }

    public final boolean r() {
        return this.k == null;
    }

    public a5.e v(float f, u0 u0Var) throws ExoPlaybackException {
        a5.e eVarE = this.i.e(this.h, n(), this.f.a, u0Var);
        for (com.google.android.exoplayer2.trackselection.c cVar : eVarE.c.b()) {
            if (cVar != null) {
                cVar.onPlaybackSpeed(f);
            }
        }
        return eVarE;
    }

    public void w(@Nullable g0 g0Var) {
        if (g0Var == this.k) {
            return;
        }
        f();
        this.k = g0Var;
        h();
    }

    public void x(long j2) {
        this.n = j2;
    }

    public g0(p0[] p0VarArr, long j2, a5.d dVar, c5.b bVar, i4.r rVar, h0 h0Var, a5.e eVar) {
        this.h = p0VarArr;
        this.n = j2;
        this.i = dVar;
        this.f7j = rVar;
        i4.r.a aVar = h0Var.a;
        this.b = aVar.a;
        this.f = h0Var;
        this.f8l = TrackGroupArray.d;
        this.m = eVar;
        this.c = new i4.i0[p0VarArr.length];
        this.g = new boolean[p0VarArr.length];
        this.a = e(aVar, rVar, bVar, h0Var.b, h0Var.d);
    }

    public static i4.q e(i4.r.a aVar, i4.r rVar, c5.b bVar, long j2, long j5) {
        i4.q qVarH = rVar.h(aVar, bVar, j2);
        if (j5 != -9223372036854775807L && j5 != Long.MIN_VALUE) {
            return new i4.c(qVarH, true, 0L, j5);
        }
        return qVarH;
    }

    public void d(long j2) {
        e5.a.f(r());
        this.a.continueLoading(y(j2));
    }

    public final void f() {
        if (!r()) {
            return;
        }
        int i = 0;
        while (true) {
            a5.e eVar = this.m;
            if (i < eVar.a) {
                boolean zC = eVar.c(i);
                com.google.android.exoplayer2.trackselection.c cVarA = this.m.c.a(i);
                if (zC && cVarA != null) {
                    cVarA.disable();
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void h() {
        if (!r()) {
            return;
        }
        int i = 0;
        while (true) {
            a5.e eVar = this.m;
            if (i < eVar.a) {
                boolean zC = eVar.c(i);
                com.google.android.exoplayer2.trackselection.c cVarA = this.m.c.a(i);
                if (zC && cVarA != null) {
                    cVarA.enable();
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void s(long j2) {
        e5.a.f(r());
        if (this.d) {
            this.a.reevaluateBuffer(y(j2));
        }
    }

    public void t() {
        f();
        u(this.f.d, this.f7j, this.a);
    }

    public long y(long j2) {
        return j2 - l();
    }

    public long z(long j2) {
        return j2 + l();
    }

    public static void u(long j2, i4.r rVar, i4.q qVar) {
        try {
            if (j2 != -9223372036854775807L && j2 != Long.MIN_VALUE) {
                rVar.a(((i4.c) qVar).a);
            } else {
                rVar.a(qVar);
            }
        } catch (RuntimeException e) {
            e5.k.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }
}
