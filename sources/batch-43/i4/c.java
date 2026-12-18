package i4;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroupArray;
import j3.s0;
import java.io.IOException;

/* JADX INFO: compiled from: ClippingMediaPeriod.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class c implements q, q.a {
    public final q a;

    @Nullable
    public q.a b;
    public a[] c = new a[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f134e;
    public long f;

    /* JADX INFO: compiled from: ClippingMediaPeriod.java */
    public final class a implements i0 {
        public final i0 a;
        public boolean b;

        public void a() {
            this.b = false;
        }

        public a(i0 i0Var) {
            this.a = i0Var;
        }

        public int b(j3.e0 e0Var, m3.e eVar, boolean z) {
            if (c.this.g()) {
                return -3;
            }
            if (this.b) {
                eVar.setFlags(4);
                return -4;
            }
            int iB = this.a.b(e0Var, eVar, z);
            if (iB == -5) {
                Format format = (Format) e5.a.e(e0Var.c);
                int i = format.y;
                if (i != 0 || format.z != 0) {
                    c cVar = c.this;
                    if (cVar.f134e != 0) {
                        i = 0;
                    }
                    e0Var.c = format.g(i, cVar.f == Long.MIN_VALUE ? format.z : 0);
                }
                return -5;
            }
            c cVar2 = c.this;
            long j = cVar2.f;
            if (j == Long.MIN_VALUE || ((iB != -4 || eVar.d < j) && !(iB == -3 && cVar2.getBufferedPositionUs() == Long.MIN_VALUE && !eVar.c))) {
                return iB;
            }
            eVar.clear();
            eVar.setFlags(4);
            this.b = true;
            return -4;
        }

        public boolean isReady() {
            return !c.this.g() && this.a.isReady();
        }

        public void maybeThrowError() throws IOException {
            this.a.maybeThrowError();
        }

        public int skipData(long j) {
            if (c.this.g()) {
                return -3;
            }
            return this.a.skipData(j);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0043 */
    /* JADX WARN: Code duplicated, block: B:27:0x0063 */
    public long d(com.google.android.exoplayer2.trackselection.c[] cVarArr, boolean[] zArr, i0[] i0VarArr, boolean[] zArr2, long j) {
        long j2;
        boolean z;
        this.c = new a[i0VarArr.length];
        i0[] i0VarArr2 = new i0[i0VarArr.length];
        int i = 0;
        while (true) {
            i0 i0Var = null;
            if (i >= i0VarArr.length) {
                break;
            }
            a[] aVarArr = this.c;
            a aVar = (a) i0VarArr[i];
            aVarArr[i] = aVar;
            if (aVar != null) {
                i0Var = aVar.a;
            }
            i0VarArr2[i] = i0Var;
            i++;
        }
        long jD = this.a.d(cVarArr, zArr, i0VarArr2, zArr2, j);
        if (g()) {
            long j4 = this.f134e;
            if (j == j4 && i(j4, cVarArr)) {
                j2 = jD;
            } else {
                j2 = -9223372036854775807L;
            }
        } else {
            j2 = -9223372036854775807L;
        }
        this.f133d = j2;
        if (jD != j) {
            if (jD >= this.f134e) {
                long j5 = this.f;
                z = j5 == Long.MIN_VALUE || jD <= j5;
            }
        }
        e5.a.f(z);
        for (int i2 = 0; i2 < i0VarArr.length; i2++) {
            i0 i0Var2 = i0VarArr2[i2];
            if (i0Var2 == null) {
                this.c[i2] = null;
            } else {
                a[] aVarArr2 = this.c;
                a aVar2 = aVarArr2[i2];
                if (aVar2 == null || aVar2.a != i0Var2) {
                    aVarArr2[i2] = new a(i0Var2);
                }
            }
            i0VarArr[i2] = this.c[i2];
        }
        return jD;
    }

    public static boolean i(long j, com.google.android.exoplayer2.trackselection.c[] cVarArr) {
        if (j != 0) {
            for (com.google.android.exoplayer2.trackselection.c cVar : cVarArr) {
                if (cVar != null && !e5.n.l(cVar.getSelectedFormat().i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public long a(long j, s0 s0Var) {
        long j2 = this.f134e;
        if (j == j2) {
            return j2;
        }
        return this.a.a(j, b(j, s0Var));
    }

    public final s0 b(long j, s0 s0Var) {
        long jR = e5.h0.r(s0Var.a, 0L, j - this.f134e);
        long j2 = s0Var.b;
        long j4 = this.f;
        long jR2 = e5.h0.r(j2, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        return (jR == s0Var.a && jR2 == s0Var.b) ? s0Var : new s0(jR, jR2);
    }

    public boolean continueLoading(long j) {
        return this.a.continueLoading(j);
    }

    public void discardBuffer(long j, boolean z) {
        this.a.discardBuffer(j, z);
    }

    public void e(q qVar) {
        ((q.a) e5.a.e(this.b)).e(this);
    }

    public void f(q.a aVar, long j) {
        this.b = aVar;
        this.a.f(this, j);
    }

    public boolean g() {
        return this.f133d != -9223372036854775807L;
    }

    public long getBufferedPositionUs() {
        long bufferedPositionUs = this.a.getBufferedPositionUs();
        if (bufferedPositionUs != Long.MIN_VALUE) {
            long j = this.f;
            if (j == Long.MIN_VALUE || bufferedPositionUs < j) {
                return bufferedPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    public long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.a.getNextLoadPositionUs();
        if (nextLoadPositionUs != Long.MIN_VALUE) {
            long j = this.f;
            if (j == Long.MIN_VALUE || nextLoadPositionUs < j) {
                return nextLoadPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    public TrackGroupArray getTrackGroups() {
        return this.a.getTrackGroups();
    }

    /* JADX INFO: renamed from: h, reason: from bridge method before code generation */
    public void c(q qVar) {
        ((q.a) e5.a.e(this.b)).c(this);
    }

    public boolean isLoading() {
        return this.a.isLoading();
    }

    public void maybeThrowPrepareError() throws IOException {
        this.a.maybeThrowPrepareError();
    }

    public void reevaluateBuffer(long j) {
        this.a.reevaluateBuffer(j);
    }

    public c(q qVar, boolean z, long j, long j2) {
        long j4;
        this.a = qVar;
        if (z) {
            j4 = j;
        } else {
            j4 = -9223372036854775807L;
        }
        this.f133d = j4;
        this.f134e = j;
        this.f = j2;
    }

    public long readDiscontinuity() {
        boolean z;
        if (g()) {
            long j = this.f133d;
            this.f133d = -9223372036854775807L;
            long discontinuity = readDiscontinuity();
            if (discontinuity != -9223372036854775807L) {
                return discontinuity;
            }
            return j;
        }
        long discontinuity2 = this.a.readDiscontinuity();
        if (discontinuity2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        boolean z2 = true;
        if (discontinuity2 >= this.f134e) {
            z = true;
        } else {
            z = false;
        }
        e5.a.f(z);
        long j2 = this.f;
        if (j2 != Long.MIN_VALUE && discontinuity2 > j2) {
            z2 = false;
        }
        e5.a.f(z2);
        return discontinuity2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034 */
    public long seekToUs(long j) {
        this.f133d = -9223372036854775807L;
        boolean z = false;
        for (a aVar : this.c) {
            if (aVar != null) {
                aVar.a();
            }
        }
        long jSeekToUs = this.a.seekToUs(j);
        if (jSeekToUs != j) {
            if (jSeekToUs >= this.f134e) {
                long j2 = this.f;
                if (j2 == Long.MIN_VALUE || jSeekToUs <= j2) {
                    z = true;
                }
            }
        } else {
            z = true;
        }
        e5.a.f(z);
        return jSeekToUs;
    }
}
