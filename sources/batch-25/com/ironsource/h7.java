package com.ironsource;

import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class h7 {
    public static final a c = new a(null);
    private final b a;
    private final i6 b;

    public static final class a {

        /* JADX INFO: renamed from: com.ironsource.h7$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0003a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[c.values().length];
                try {
                    iArr[c.TIMED_LOAD.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[c.TIMED_SHOW.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final h7 a(m1 m1Var, v6 v6Var, b bVar, i6 i6Var, i7 i7Var, m6 m6Var) {
            wh.p.g(m1Var, "adTools");
            wh.p.g(v6Var, "bannerContainer");
            wh.p.g(bVar, "config");
            wh.p.g(i6Var, "bannerAdProperties");
            wh.p.g(i7Var, "bannerStrategyListener");
            wh.p.g(m6Var, "createBannerAdUnitFactory");
            int i = C0003a.a[bVar.e().ordinal()];
            if (i == 1) {
                return new av(m1Var, v6Var, bVar, i6Var, i7Var, m6Var);
            }
            if (i == 2) {
                return new bv(m1Var, v6Var, bVar, i6Var, i7Var, m6Var);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public static final class b {
        private final c a;
        private final long b;
        private final boolean c;

        public b(c cVar, long j, boolean z) {
            wh.p.g(cVar, "strategyType");
            this.a = cVar;
            this.b = j;
            this.c = z;
        }

        public static /* synthetic */ b a(b bVar, c cVar, long j, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                cVar = bVar.a;
            }
            if ((i & 2) != 0) {
                j = bVar.b;
            }
            if ((i & 4) != 0) {
                z = bVar.c;
            }
            return bVar.a(cVar, j, z);
        }

        public final b a(c cVar, long j, boolean z) {
            wh.p.g(cVar, "strategyType");
            return new b(cVar, j, z);
        }

        public final c a() {
            return this.a;
        }

        public final long b() {
            return this.b;
        }

        public final boolean c() {
            return this.c;
        }

        public final long d() {
            return this.b;
        }

        public final c e() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && this.b == bVar.b && this.c == bVar.c;
        }

        public final boolean f() {
            return this.c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v5 */
        public int hashCode() {
            int iHashCode = ((this.a.hashCode() * 31) + Long.hashCode(this.b)) * 31;
            boolean z = this.c;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode + r1;
        }

        public String toString() {
            return "Config(strategyType=" + this.a + ", refreshInterval=" + this.b + ", isAutoRefreshEnabled=" + this.c + ')';
        }
    }

    public enum c {
        TIMED_LOAD,
        TIMED_SHOW
    }

    public h7(b bVar, i6 i6Var) {
        wh.p.g(bVar, "config");
        wh.p.g(i6Var, "bannerAdProperties");
        this.a = bVar;
        this.b = i6Var;
    }

    public abstract void c();

    public final long d() {
        Long lJ = this.b.j();
        return lJ != null ? lJ.longValue() : this.a.d();
    }

    public final boolean e() {
        Boolean boolI = this.b.i();
        return boolI != null ? boolI.booleanValue() : this.a.f();
    }

    public abstract void f();

    public abstract void g();

    public abstract void h();
}
