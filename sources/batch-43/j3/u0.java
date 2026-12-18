package j3;

import android.util.Pair;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: Timeline.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class u0 {
    public static final u0 a = new a();

    /* JADX INFO: compiled from: Timeline.java */
    public class a extends u0 {
        @Override // j3.u0
        public int b(Object obj) {
            return -1;
        }

        @Override // j3.u0
        public int i() {
            return 0;
        }

        @Override // j3.u0
        public int p() {
            return 0;
        }

        @Override // j3.u0
        public b g(int i, b bVar, boolean z) {
            throw new IndexOutOfBoundsException();
        }

        @Override // j3.u0
        public Object m(int i) {
            throw new IndexOutOfBoundsException();
        }

        @Override // j3.u0
        public c o(int i, c cVar, long j) {
            throw new IndexOutOfBoundsException();
        }
    }

    /* JADX INFO: compiled from: Timeline.java */
    public static final class b {

        @Nullable
        public Object a;

        @Nullable
        public Object b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f217d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f218e;
        public j4.a f = j4.a.f;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !b.class.equals(obj.getClass())) {
                return false;
            }
            b bVar = (b) obj;
            return e5.h0.c(this.a, bVar.a) && e5.h0.c(this.b, bVar.b) && this.c == bVar.c && this.f217d == bVar.f217d && this.f218e == bVar.f218e && e5.h0.c(this.f, bVar.f);
        }

        public int a(int i) {
            return this.f.c[i].a;
        }

        public long b(int i, int i2) {
            j4.a.a aVar = this.f.c[i];
            if (aVar.a != -1) {
                return aVar.d[i2];
            }
            return -9223372036854775807L;
        }

        public int c() {
            return this.f.a;
        }

        public int d(long j) {
            return this.f.a(j, this.f217d);
        }

        public int e(long j) {
            return this.f.b(j, this.f217d);
        }

        public long f(int i) {
            return this.f.b[i];
        }

        public long g() {
            return this.f.d;
        }

        public long h() {
            return this.f217d;
        }

        public int hashCode() {
            Object obj = this.a;
            int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.b;
            int iHashCode2 = (((iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31) + this.c) * 31;
            long j = this.f217d;
            int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.f218e;
            int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            j4.a aVar = this.f;
            return i2 + (aVar != null ? aVar.hashCode() : 0);
        }

        public int i(int i) {
            return this.f.c[i].a();
        }

        public int j(int i, int i2) {
            return this.f.c[i].b(i2);
        }

        public long k() {
            return j.b(this.f218e);
        }

        public long l() {
            return this.f218e;
        }

        public boolean m(int i) {
            return !this.f.c[i].c();
        }

        public boolean n(int i, int i2) {
            j4.a.a aVar = this.f.c[i];
            return (aVar.a == -1 || aVar.c[i2] == 0) ? false : true;
        }

        public b o(@Nullable Object obj, @Nullable Object obj2, int i, long j, long j2) {
            return p(obj, obj2, i, j, j2, j4.a.f);
        }

        public b p(@Nullable Object obj, @Nullable Object obj2, int i, long j, long j2, j4.a aVar) {
            this.a = obj;
            this.b = obj2;
            this.c = i;
            this.f217d = j;
            this.f218e = j2;
            this.f = aVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: Timeline.java */
    public static final class c {
        public static final Object n = new Object();
        public Object a = n;

        @Nullable
        public Object b;

        @Nullable
        public Object c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f219d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f220e;
        public boolean f;
        public boolean g;
        public boolean h;
        public int i;
        public int j;
        public long k;
        public long l;
        public long m;

        public c e(Object obj, @Nullable Object obj2, @Nullable Object obj3, long j, long j2, boolean z, boolean z2, boolean z3, long j4, long j5, int i, int i2, long j6) {
            this.a = obj;
            this.b = obj2;
            this.c = obj3;
            this.f219d = j;
            this.f220e = j2;
            this.f = z;
            this.g = z2;
            this.h = z3;
            this.k = j4;
            this.l = j5;
            this.i = i;
            this.j = i2;
            this.m = j6;
            return this;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !c.class.equals(obj.getClass())) {
                return false;
            }
            c cVar = (c) obj;
            return e5.h0.c(this.a, cVar.a) && e5.h0.c(this.b, cVar.b) && e5.h0.c(this.c, cVar.c) && this.f219d == cVar.f219d && this.f220e == cVar.f220e && this.f == cVar.f && this.g == cVar.g && this.h == cVar.h && this.k == cVar.k && this.l == cVar.l && this.i == cVar.i && this.j == cVar.j && this.m == cVar.m;
        }

        public long a() {
            return j.b(this.k);
        }

        public long b() {
            return this.k;
        }

        public long c() {
            return j.b(this.l);
        }

        public long d() {
            return this.m;
        }

        public int hashCode() {
            int iHashCode = (217 + this.a.hashCode()) * 31;
            Object obj = this.b;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.c;
            int iHashCode3 = (iHashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31;
            long j = this.f219d;
            int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.f220e;
            int i2 = (((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31;
            long j4 = this.k;
            int i3 = (i2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.l;
            int i5 = (((((i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.i) * 31) + this.j) * 31;
            long j6 = this.m;
            return i5 + ((int) (j6 ^ (j6 >>> 32)));
        }
    }

    public abstract int b(Object obj);

    public int e(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == c(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == c(z) ? a(z) : i + 1;
        }
        throw new IllegalStateException();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        if (u0Var.p() != p() || u0Var.i() != i()) {
            return false;
        }
        c cVar = new c();
        b bVar = new b();
        c cVar2 = new c();
        b bVar2 = new b();
        for (int i = 0; i < p(); i++) {
            if (!n(i, cVar).equals(u0Var.n(i, cVar2))) {
                return false;
            }
        }
        for (int i2 = 0; i2 < i(); i2++) {
            if (!g(i2, bVar, true).equals(u0Var.g(i2, bVar2, true))) {
                return false;
            }
        }
        return true;
    }

    public final b f(int i, b bVar) {
        return g(i, bVar, false);
    }

    public abstract b g(int i, b bVar, boolean z);

    public abstract int i();

    public int l(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == a(z)) {
                return -1;
            }
            return i - 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == a(z) ? c(z) : i - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object m(int i);

    public abstract c o(int i, c cVar, long j);

    public abstract int p();

    public int hashCode() {
        c cVar = new c();
        b bVar = new b();
        int iP = 217 + p();
        for (int i = 0; i < p(); i++) {
            iP = (iP * 31) + n(i, cVar).hashCode();
        }
        int i2 = (iP * 31) + i();
        for (int i3 = 0; i3 < i(); i3++) {
            i2 = (i2 * 31) + g(i3, bVar, true).hashCode();
        }
        return i2;
    }

    public final Pair<Object, Long> j(c cVar, b bVar, int i, long j) {
        return (Pair) e5.a.e(k(cVar, bVar, i, j, 0L));
    }

    public final c n(int i, c cVar) {
        return o(i, cVar, 0L);
    }

    public int a(boolean z) {
        if (q()) {
            return -1;
        }
        return 0;
    }

    public int c(boolean z) {
        if (q()) {
            return -1;
        }
        return p() - 1;
    }

    public final int d(int i, b bVar, c cVar, int i2, boolean z) {
        int i3 = f(i, bVar).c;
        if (n(i3, cVar).j == i) {
            int iE = e(i3, i2, z);
            if (iE == -1) {
                return -1;
            }
            return n(iE, cVar).i;
        }
        return i + 1;
    }

    public b h(Object obj, b bVar) {
        return g(b(obj), bVar, true);
    }

    @Nullable
    public final Pair<Object, Long> k(c cVar, b bVar, int i, long j, long j2) {
        e5.a.c(i, 0, p());
        o(i, cVar, j2);
        if (j == -9223372036854775807L) {
            j = cVar.b();
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = cVar.i;
        long jD = cVar.d() + j;
        long jH = g(i2, bVar, true).h();
        while (jH != -9223372036854775807L && jD >= jH && i2 < cVar.j) {
            jD -= jH;
            i2++;
            jH = g(i2, bVar, true).h();
        }
        return Pair.create(e5.a.e(bVar.b), Long.valueOf(jD));
    }

    public final boolean q() {
        if (p() == 0) {
            return true;
        }
        return false;
    }

    public final boolean r(int i, b bVar, c cVar, int i2, boolean z) {
        if (d(i, bVar, cVar, i2, z) == -1) {
            return true;
        }
        return false;
    }
}
