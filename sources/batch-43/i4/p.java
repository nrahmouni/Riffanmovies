package i4;

import android.util.Pair;
import androidx.annotation.Nullable;
import j3.u0;
import java.io.IOException;

/* JADX INFO: compiled from: MaskingMediaSource.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class p extends e<Void> {
    public final r i;
    public final boolean j;
    public final u0.c k = new u0.c();
    public final u0.b l = new u0.b();
    public b m;

    @Nullable
    public o n;

    @Nullable
    public b0.a o;
    public boolean p;
    public boolean q;

    /* JADX INFO: compiled from: MaskingMediaSource.java */
    public static final class a extends u0 {

        @Nullable
        public final Object b;

        @Override // j3.u0
        public u0.b g(int i, u0.b bVar, boolean z) {
            return bVar.o(0, b.f140e, 0, -9223372036854775807L, 0L);
        }

        @Override // j3.u0
        public int i() {
            return 1;
        }

        @Override // j3.u0
        public int p() {
            return 1;
        }

        @Override // j3.u0
        public int b(Object obj) {
            return obj == b.f140e ? 0 : -1;
        }

        @Override // j3.u0
        public Object m(int i) {
            return b.f140e;
        }

        @Override // j3.u0
        public u0.c o(int i, u0.c cVar, long j) {
            return cVar.e(u0.c.n, this.b, null, -9223372036854775807L, -9223372036854775807L, false, true, false, 0L, -9223372036854775807L, 0, 0, 0L);
        }

        public a(@Nullable Object obj) {
            this.b = obj;
        }
    }

    /* JADX INFO: compiled from: MaskingMediaSource.java */
    public static final class b extends m {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Object f140e = new Object();
        public final Object c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f141d;

        public static b u(@Nullable Object obj) {
            return new b(new a(obj), u0.c.n, f140e);
        }

        public static b v(u0 u0Var, Object obj, Object obj2) {
            return new b(u0Var, obj, obj2);
        }

        @Override // j3.u0
        public int b(Object obj) {
            u0 u0Var = this.b;
            if (f140e.equals(obj)) {
                obj = this.f141d;
            }
            return u0Var.b(obj);
        }

        @Override // j3.u0
        public u0.b g(int i, u0.b bVar, boolean z) {
            this.b.g(i, bVar, z);
            if (e5.h0.c(bVar.b, this.f141d)) {
                bVar.b = f140e;
            }
            return bVar;
        }

        @Override // j3.u0
        public Object m(int i) {
            Object objM = this.b.m(i);
            return e5.h0.c(objM, this.f141d) ? f140e : objM;
        }

        @Override // j3.u0
        public u0.c o(int i, u0.c cVar, long j) {
            this.b.o(i, cVar, j);
            if (e5.h0.c(cVar.a, this.c)) {
                cVar.a = u0.c.n;
            }
            return cVar;
        }

        public b t(u0 u0Var) {
            return new b(u0Var, this.c, this.f141d);
        }

        public b(u0 u0Var, Object obj, Object obj2) {
            super(u0Var);
            this.c = obj;
            this.f141d = obj2;
        }
    }

    @Override // i4.r
    public void a(q qVar) {
        ((o) qVar).k();
        if (qVar == this.n) {
            ((b0.a) e5.a.e(this.o)).J();
            this.o = null;
            this.n = null;
        }
    }

    @Override // i4.r
    public void maybeThrowSourceInfoRefreshError() throws IOException {
    }

    @Override // i4.b
    public void u() {
        this.q = false;
        this.p = false;
        super.u();
    }

    public boolean F(r.a aVar) {
        o oVar = this.n;
        return oVar == null || !aVar.equals(oVar.b);
    }

    @Override // i4.r
    /* JADX INFO: renamed from: G, reason: from bridge method before code generation */
    public o h(r.a aVar, c5.b bVar, long j) {
        o oVar = new o(this.i, aVar, bVar, j);
        if (this.q) {
            oVar.b(aVar.a(I(aVar.a)));
        } else {
            this.n = oVar;
            b0.a aVarM = m(0, aVar, 0L);
            this.o = aVarM;
            aVarM.I();
            if (!this.p) {
                this.p = true;
                D(null, this.i);
            }
        }
        return oVar;
    }

    public final Object H(Object obj) {
        return this.m.f141d.equals(obj) ? b.f140e : obj;
    }

    public final Object I(Object obj) {
        return obj.equals(b.f140e) ? this.m.f141d : obj;
    }

    @Nullable
    /* JADX INFO: renamed from: J, reason: from bridge method before code generation */
    public r.a y(Void r1, r.a aVar) {
        return aVar.a(H(aVar.a));
    }

    public u0 K() {
        return this.m;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a */
    /* JADX INFO: renamed from: L, reason: from bridge method before code generation */
    public void C(Void r10, r rVar, u0 u0Var) {
        long j;
        if (this.q) {
            this.m = this.m.t(u0Var);
        } else if (u0Var.q()) {
            this.m = b.v(u0Var, u0.c.n, b.f140e);
        } else {
            u0Var.n(0, this.k);
            long jB = this.k.b();
            o oVar = this.n;
            if (oVar != null) {
                long jG = oVar.g();
                if (jG != 0) {
                    j = jG;
                } else {
                    j = jB;
                }
            } else {
                j = jB;
            }
            u0.c cVar = this.k;
            Object obj = cVar.a;
            Pair<Object, Long> pairJ = u0Var.j(cVar, this.l, 0, j);
            Object obj2 = pairJ.first;
            long jLongValue = ((Long) pairJ.second).longValue();
            this.m = b.v(u0Var, obj, obj2);
            o oVar2 = this.n;
            if (oVar2 != null) {
                oVar2.j(jLongValue);
                r.a aVar = oVar2.b;
                oVar2.b(aVar.a(I(aVar.a)));
            }
        }
        this.q = true;
        t(this.m);
    }

    @Override // i4.r
    @Nullable
    public Object getTag() {
        return this.i.getTag();
    }

    public p(r rVar, boolean z) {
        this.i = rVar;
        this.j = z;
        this.m = b.u(rVar.getTag());
    }

    @Override // i4.b
    public void s(@Nullable c5.q qVar) {
        super.s(qVar);
        if (!this.j) {
            this.p = true;
            D(null, this.i);
        }
    }
}
