package m4;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import e5.h0;
import java.util.List;

/* JADX INFO: compiled from: SegmentBase.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class j {

    @Nullable
    public final h a;
    public final long b;
    public final long c;

    /* JADX INFO: compiled from: SegmentBase.java */
    public static abstract class a extends j {
        public final long d;
        public final long e;

        @Nullable
        public final List<d> f;

        public abstract int d(long j2);

        public abstract h h(i iVar, long j2);

        public long c() {
            return this.d;
        }

        public final long e(long j2, long j4) {
            List<d> list = this.f;
            if (list != null) {
                return (list.get((int) (j2 - this.d)).b * te.i.MAX_MATCHING_FRAME_DIFFERENCE_NS) / this.b;
            }
            int iD = d(j4);
            return (iD == -1 || j2 != (c() + ((long) iD)) - 1) ? (this.e * te.i.MAX_MATCHING_FRAME_DIFFERENCE_NS) / this.b : j4 - g(j2);
        }

        public final long g(long j2) {
            List<d> list = this.f;
            return h0.r0(list != null ? list.get((int) (j2 - this.d)).a - this.c : (j2 - this.d) * this.e, te.i.MAX_MATCHING_FRAME_DIFFERENCE_NS, this.b);
        }

        public boolean i() {
            return this.f != null;
        }

        public a(@Nullable h hVar, long j2, long j4, long j5, long j6, @Nullable List<d> list) {
            super(hVar, j2, j4);
            this.d = j5;
            this.e = j6;
            this.f = list;
        }

        public long f(long j2, long j4) {
            long jC = c();
            long jD = d(j4);
            if (jD == 0) {
                return jC;
            }
            if (this.f == null) {
                long j5 = this.d + (j2 / ((this.e * te.i.MAX_MATCHING_FRAME_DIFFERENCE_NS) / this.b));
                if (j5 >= jC) {
                    if (jD == -1) {
                        return j5;
                    }
                    return Math.min(j5, (jC + jD) - 1);
                }
                return jC;
            }
            long j6 = (jD + jC) - 1;
            long j8 = jC;
            while (j8 <= j6) {
                long j10 = ((j6 - j8) / 2) + j8;
                long jG = g(j10);
                if (jG < j2) {
                    j8 = j10 + 1;
                } else if (jG > j2) {
                    j6 = j10 - 1;
                } else {
                    return j10;
                }
            }
            if (j8 == jC) {
                return j8;
            }
            return j6;
        }
    }

    /* JADX INFO: compiled from: SegmentBase.java */
    public static class b extends a {

        @Nullable
        public final List<h> g;

        @Override // m4.j.a
        public boolean i() {
            return true;
        }

        @Override // m4.j.a
        public int d(long j2) {
            return this.g.size();
        }

        @Override // m4.j.a
        public h h(i iVar, long j2) {
            return this.g.get((int) (j2 - this.d));
        }

        public b(h hVar, long j2, long j4, long j5, long j6, @Nullable List<d> list, @Nullable List<h> list2) {
            super(hVar, j2, j4, j5, j6, list);
            this.g = list2;
        }
    }

    /* JADX INFO: compiled from: SegmentBase.java */
    public static class c extends a {

        @Nullable
        public final l g;

        @Nullable
        public final l h;
        public final long i;

        public c(h hVar, long j2, long j4, long j5, long j6, long j8, @Nullable List<d> list, @Nullable l lVar, @Nullable l lVar2) {
            super(hVar, j2, j4, j5, j8, list);
            this.g = lVar;
            this.h = lVar2;
            this.i = j6;
        }

        @Override // m4.j.a
        public h h(i iVar, long j2) {
            List<d> list = this.f;
            long j4 = list != null ? list.get((int) (j2 - this.d)).a : (j2 - this.d) * this.e;
            l lVar = this.h;
            Format format = iVar.b;
            return new h(lVar.a(format.a, j2, format.e, j4), 0L, -1L);
        }

        @Override // m4.j
        @Nullable
        public h a(i iVar) {
            l lVar = this.g;
            if (lVar == null) {
                return super.a(iVar);
            }
            Format format = iVar.b;
            return new h(lVar.a(format.a, 0L, format.e, 0L), 0L, -1L);
        }

        @Override // m4.j.a
        public int d(long j2) {
            List<d> list = this.f;
            if (list != null) {
                return list.size();
            }
            long j4 = this.i;
            if (j4 != -1) {
                return (int) ((j4 - this.d) + 1);
            }
            if (j2 != -9223372036854775807L) {
                return (int) h0.l(j2, (this.e * te.i.MAX_MATCHING_FRAME_DIFFERENCE_NS) / this.b);
            }
            return -1;
        }
    }

    /* JADX INFO: compiled from: SegmentBase.java */
    public static class d {
        public final long a;
        public final long b;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.a == dVar.a && this.b == dVar.b;
        }

        public int hashCode() {
            return (((int) this.a) * 31) + ((int) this.b);
        }

        public d(long j2, long j4) {
            this.a = j2;
            this.b = j4;
        }
    }

    /* JADX INFO: compiled from: SegmentBase.java */
    public static class e extends j {
        public final long d;
        public final long e;

        public e(@Nullable h hVar, long j2, long j4, long j5, long j6) {
            super(hVar, j2, j4);
            this.d = j5;
            this.e = j6;
        }

        @Nullable
        public h c() {
            long j2 = this.e;
            if (j2 <= 0) {
                return null;
            }
            return new h(null, this.d, j2);
        }

        public e() {
            this(null, 1L, 0L, 0L, 0L);
        }
    }

    @Nullable
    public h a(i iVar) {
        return this.a;
    }

    public long b() {
        return h0.r0(this.c, te.i.MAX_MATCHING_FRAME_DIFFERENCE_NS, this.b);
    }

    public j(@Nullable h hVar, long j2, long j4) {
        this.a = hVar;
        this.b = j2;
        this.c = j4;
    }
}
