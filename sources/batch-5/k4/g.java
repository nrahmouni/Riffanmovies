package k4;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.Loader;
import i4.b0;
import i4.h0;
import i4.i0;
import i4.j0;
import j3.e0;
import j3.s0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k4.h;

/* JADX INFO: compiled from: ChunkSampleStream.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class g<T extends h> implements i0, j0, Loader.b<d>, Loader.f {
    public final int a;

    @Nullable
    public final int[] b;

    @Nullable
    public final Format[] c;
    public final boolean[] d;
    public final T e;
    public final j0.a<g<T>> f;
    public final b0.a g;
    public final c5.n h;
    public final Loader i = new Loader("Loader:ChunkSampleStream");
    public final f j = new f();
    public final ArrayList<k4.a> k;
    public final List<k4.a> l;
    public final h0 m;
    public final h0[] n;
    public final c o;
    public Format p;

    @Nullable
    public b<T> q;
    public long r;
    public long s;
    public int t;
    public long u;
    public boolean v;

    /* JADX INFO: compiled from: ChunkSampleStream.java */
    public final class a implements i0 {
        public final g<T> a;
        public final h0 b;
        public final int c;
        public boolean d;

        public void maybeThrowError() throws IOException {
        }

        public a(g<T> gVar, h0 h0Var, int i) {
            this.a = gVar;
            this.b = h0Var;
            this.c = i;
        }

        public final void a() {
            if (this.d) {
                return;
            }
            g.this.g.l(g.this.b[this.c], g.this.c[this.c], 0, null, g.this.s);
            this.d = true;
        }

        public int b(e0 e0Var, m3.e eVar, boolean z) {
            if (g.this.s()) {
                return -3;
            }
            a();
            h0 h0Var = this.b;
            g gVar = g.this;
            return h0Var.K(e0Var, eVar, z, gVar.v, gVar.u);
        }

        public void c() {
            e5.a.f(g.this.d[this.c]);
            g.this.d[this.c] = false;
        }

        public boolean isReady() {
            return !g.this.s() && this.b.E(g.this.v);
        }

        public int skipData(long j) {
            if (g.this.s()) {
                return 0;
            }
            a();
            return (!g.this.v || j <= this.b.v()) ? this.b.e(j) : this.b.f();
        }
    }

    /* JADX INFO: compiled from: ChunkSampleStream.java */
    public interface b<T extends h> {
        void b(g<T> gVar);
    }

    public g<T>.a C(long j, int i) {
        for (int i2 = 0; i2 < this.n.length; i2++) {
            if (this.b[i2] == i) {
                e5.a.f(!this.d[i2]);
                this.d[i2] = true;
                this.n[i2].S(j, true);
                return new a(this, this.n[i2], i2);
            }
        }
        throw new IllegalStateException();
    }

    public final void m(int i) {
        int iMin = Math.min(y(i, 0), this.t);
        if (iMin > 0) {
            e5.h0.p0(this.k, 0, iMin);
            this.t -= iMin;
        }
    }

    public void z() {
        A(null);
    }

    public void A(@Nullable b<T> bVar) {
        this.q = bVar;
        this.m.J();
        for (h0 h0Var : this.n) {
            h0Var.J();
        }
        this.i.l(this);
    }

    public void B(long j) {
        boolean zS;
        this.s = j;
        if (s()) {
            this.r = j;
            return;
        }
        k4.a aVar = null;
        int i = 0;
        for (int i2 = 0; i2 < this.k.size(); i2++) {
            k4.a aVar2 = this.k.get(i2);
            long j2 = aVar2.f;
            if (j2 == j && aVar2.j == -9223372036854775807L) {
                aVar = aVar2;
                break;
            } else {
                if (j2 > j) {
                    break;
                }
            }
        }
        if (aVar != null) {
            zS = this.m.R(aVar.g(0));
            this.u = 0L;
        } else {
            zS = this.m.S(j, j < getNextLoadPositionUs());
            this.u = this.s;
        }
        if (zS) {
            this.t = y(this.m.x(), 0);
            h0[] h0VarArr = this.n;
            int length = h0VarArr.length;
            while (i < length) {
                h0VarArr[i].S(j, true);
                i++;
            }
            return;
        }
        this.r = j;
        this.v = false;
        this.k.clear();
        this.t = 0;
        if (this.i.i()) {
            this.i.e();
            return;
        }
        this.i.f();
        this.m.O();
        h0[] h0VarArr2 = this.n;
        int length2 = h0VarArr2.length;
        while (i < length2) {
            h0VarArr2[i].O();
            i++;
        }
    }

    public long a(long j, s0 s0Var) {
        return this.e.a(j, s0Var);
    }

    public boolean continueLoading(long j) {
        List<k4.a> listEmptyList;
        long j2;
        if (this.v || this.i.i() || this.i.h()) {
            return false;
        }
        boolean zS = s();
        if (zS) {
            listEmptyList = Collections.emptyList();
            j2 = this.r;
        } else {
            listEmptyList = this.l;
            j2 = p().g;
        }
        this.e.g(j, j2, listEmptyList, this.j);
        f fVar = this.j;
        boolean z = fVar.b;
        d dVar = fVar.a;
        fVar.a();
        if (z) {
            this.r = -9223372036854775807L;
            this.v = true;
            return true;
        }
        if (dVar == null) {
            return false;
        }
        if (r(dVar)) {
            k4.a aVar = (k4.a) dVar;
            if (zS) {
                long j3 = aVar.f;
                long j4 = this.r;
                if (j3 == j4) {
                    j4 = 0;
                }
                this.u = j4;
                this.r = -9223372036854775807L;
            }
            aVar.i(this.o);
            this.k.add(aVar);
        } else if (dVar instanceof k) {
            ((k) dVar).e(this.o);
        }
        this.g.F(dVar.a, dVar.b, this.a, dVar.c, dVar.d, dVar.e, dVar.f, dVar.g, this.i.m(dVar, this, this.h.getMinimumLoadableRetryCount(dVar.b)));
        return true;
    }

    public long getBufferedPositionUs() {
        if (this.v) {
            return Long.MIN_VALUE;
        }
        if (s()) {
            return this.r;
        }
        long jMax = this.s;
        k4.a aVarP = p();
        if (!aVarP.f()) {
            if (this.k.size() > 1) {
                ArrayList<k4.a> arrayList = this.k;
                aVarP = arrayList.get(arrayList.size() - 2);
            } else {
                aVarP = null;
            }
        }
        if (aVarP != null) {
            jMax = Math.max(jMax, aVarP.g);
        }
        return Math.max(jMax, this.m.v());
    }

    public boolean isLoading() {
        return this.i.i();
    }

    public void maybeThrowError() throws IOException {
        this.i.maybeThrowError();
        this.m.G();
        if (this.i.i()) {
            return;
        }
        this.e.maybeThrowError();
    }

    public final k4.a n(int i) {
        k4.a aVar = this.k.get(i);
        ArrayList<k4.a> arrayList = this.k;
        e5.h0.p0(arrayList, i, arrayList.size());
        this.t = Math.max(this.t, this.k.size());
        int i2 = 0;
        this.m.q(aVar.g(0));
        while (true) {
            h0[] h0VarArr = this.n;
            if (i2 >= h0VarArr.length) {
                return aVar;
            }
            h0 h0Var = h0VarArr[i2];
            i2++;
            h0Var.q(aVar.g(i2));
        }
    }

    public T o() {
        return this.e;
    }

    public void onLoaderReleased() {
        this.m.M();
        for (h0 h0Var : this.n) {
            h0Var.M();
        }
        b<T> bVar = this.q;
        if (bVar != null) {
            bVar.b(this);
        }
    }

    public final k4.a p() {
        ArrayList<k4.a> arrayList = this.k;
        return arrayList.get(arrayList.size() - 1);
    }

    public final boolean q(int i) {
        int iX;
        k4.a aVar = this.k.get(i);
        if (this.m.x() > aVar.g(0)) {
            return true;
        }
        int i2 = 0;
        do {
            h0[] h0VarArr = this.n;
            if (i2 >= h0VarArr.length) {
                return false;
            }
            iX = h0VarArr[i2].x();
            i2++;
        } while (iX <= aVar.g(i2));
        return true;
    }

    public final boolean r(d dVar) {
        return dVar instanceof k4.a;
    }

    public void reevaluateBuffer(long j) {
        int size;
        int preferredQueueSize;
        if (this.i.i() || this.i.h() || s() || (size = this.k.size()) <= (preferredQueueSize = this.e.getPreferredQueueSize(j, this.l))) {
            return;
        }
        while (true) {
            if (preferredQueueSize >= size) {
                preferredQueueSize = size;
                break;
            } else if (!q(preferredQueueSize)) {
                break;
            } else {
                preferredQueueSize++;
            }
        }
        if (preferredQueueSize == size) {
            return;
        }
        long j2 = p().g;
        k4.a aVarN = n(preferredQueueSize);
        if (this.k.isEmpty()) {
            this.r = this.s;
        }
        this.v = false;
        this.g.N(this.a, aVarN.f, j2);
    }

    public boolean s() {
        return this.r != -9223372036854775807L;
    }

    public final void t() {
        int iY = y(this.m.x(), this.t - 1);
        while (true) {
            int i = this.t;
            if (i > iY) {
                return;
            }
            this.t = i + 1;
            u(i);
        }
    }

    public final void u(int i) {
        k4.a aVar = this.k.get(i);
        Format format = aVar.c;
        if (!format.equals(this.p)) {
            this.g.l(this.a, format, aVar.d, aVar.e, aVar.f);
        }
        this.p = format;
    }

    /* JADX INFO: renamed from: v, reason: from bridge method before code generation */
    public void e(d dVar, long j, long j2, boolean z) {
        this.g.w(dVar.a, dVar.d(), dVar.c(), dVar.b, this.a, dVar.c, dVar.d, dVar.e, dVar.f, dVar.g, j, j2, dVar.a());
        if (z) {
            return;
        }
        this.m.O();
        for (h0 h0Var : this.n) {
            h0Var.O();
        }
        this.f.c(this);
    }

    /* JADX INFO: renamed from: w, reason: from bridge method before code generation */
    public void g(d dVar, long j, long j2) {
        this.e.d(dVar);
        this.g.z(dVar.a, dVar.d(), dVar.c(), dVar.b, this.a, dVar.c, dVar.d, dVar.e, dVar.f, dVar.g, j, j2, dVar.a());
        this.f.c(this);
    }

    /* JADX INFO: renamed from: x, reason: from bridge method before code generation */
    public Loader.c l(d dVar, long j, long j2, IOException iOException, int i) {
        long jA = dVar.a();
        boolean zR = r(dVar);
        int size = this.k.size() - 1;
        boolean z = (jA != 0 && zR && q(size)) ? false : true;
        Loader.c cVarG = null;
        if (this.e.f(dVar, z, iOException, z ? this.h.a(dVar.b, j2, iOException, i) : -9223372036854775807L)) {
            if (z) {
                cVarG = Loader.f;
                if (zR) {
                    e5.a.f(n(size) == dVar);
                    if (this.k.isEmpty()) {
                        this.r = this.s;
                    }
                }
            } else {
                e5.k.h("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            }
        }
        if (cVarG == null) {
            long jB = this.h.b(dVar.b, j2, iOException, i);
            cVarG = jB != -9223372036854775807L ? Loader.g(false, jB) : Loader.g;
        }
        Loader.c cVar = cVarG;
        boolean z2 = !cVar.c();
        this.g.C(dVar.a, dVar.d(), dVar.c(), dVar.b, this.a, dVar.c, dVar.d, dVar.e, dVar.f, dVar.g, j, j2, jA, iOException, z2);
        if (z2) {
            this.f.c(this);
        }
        return cVar;
    }

    public final int y(int i, int i2) {
        do {
            i2++;
            if (i2 >= this.k.size()) {
                return this.k.size() - 1;
            }
        } while (this.k.get(i2).g(0) <= i);
        return i2 - 1;
    }

    public g(int i, @Nullable int[] iArr, @Nullable Format[] formatArr, T t, j0.a<g<T>> aVar, c5.b bVar, long j, com.google.android.exoplayer2.drm.a<?> aVar2, c5.n nVar, b0.a aVar3) {
        int length;
        this.a = i;
        this.b = iArr;
        this.c = formatArr;
        this.e = t;
        this.f = aVar;
        this.g = aVar3;
        this.h = nVar;
        ArrayList<k4.a> arrayList = new ArrayList<>();
        this.k = arrayList;
        this.l = Collections.unmodifiableList(arrayList);
        int i2 = 0;
        if (iArr == null) {
            length = 0;
        } else {
            length = iArr.length;
        }
        this.n = new h0[length];
        this.d = new boolean[length];
        int i3 = length + 1;
        int[] iArr2 = new int[i3];
        h0[] h0VarArr = new h0[i3];
        h0 h0Var = new h0(bVar, (Looper) e5.a.e(Looper.myLooper()), aVar2);
        this.m = h0Var;
        iArr2[0] = i;
        h0VarArr[0] = h0Var;
        while (i2 < length) {
            h0 h0Var2 = new h0(bVar, (Looper) e5.a.e(Looper.myLooper()), com.google.android.exoplayer2.drm.a.a());
            this.n[i2] = h0Var2;
            int i4 = i2 + 1;
            h0VarArr[i4] = h0Var2;
            iArr2[i4] = iArr[i2];
            i2 = i4;
        }
        this.o = new c(iArr2, h0VarArr);
        this.r = j;
        this.s = j;
    }

    public int b(e0 e0Var, m3.e eVar, boolean z) {
        if (s()) {
            return -3;
        }
        t();
        return this.m.K(e0Var, eVar, z, this.v, this.u);
    }

    public void discardBuffer(long j, boolean z) {
        if (s()) {
            return;
        }
        int iT = this.m.t();
        this.m.m(j, z, true);
        int iT2 = this.m.t();
        if (iT2 > iT) {
            long jU = this.m.u();
            int i = 0;
            while (true) {
                h0[] h0VarArr = this.n;
                if (i >= h0VarArr.length) {
                    break;
                }
                h0VarArr[i].m(jU, z, this.d[i]);
                i++;
            }
        }
        m(iT2);
    }

    public long getNextLoadPositionUs() {
        if (s()) {
            return this.r;
        }
        if (this.v) {
            return Long.MIN_VALUE;
        }
        return p().g;
    }

    public boolean isReady() {
        if (!s() && this.m.E(this.v)) {
            return true;
        }
        return false;
    }

    public int skipData(long j) {
        int iE;
        if (s()) {
            return 0;
        }
        if (this.v && j > this.m.v()) {
            iE = this.m.f();
        } else {
            iE = this.m.e(j);
        }
        t();
        return iE;
    }
}
