package xi;

import kotlinx.serialization.json.JsonElementSerializer;
import kotlinx.serialization.json.internal.WriteMode;

/* JADX INFO: compiled from: StreamingJsonEncoder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class l0 extends ui.b implements wi.j {
    public final j a;
    public final wi.a b;
    public final WriteMode c;
    public final wi.j[] d;
    public final yi.c e;
    public final wi.e f;
    public boolean g;
    public String h;

    /* JADX INFO: compiled from: StreamingJsonEncoder.kt */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WriteMode.values().length];
            try {
                iArr[WriteMode.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WriteMode.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WriteMode.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public l0(j jVar, wi.a aVar, WriteMode writeMode, wi.j[] jVarArr) {
        wh.p.g(jVar, "composer");
        wh.p.g(aVar, "json");
        wh.p.g(writeMode, "mode");
        this.a = jVar;
        this.b = aVar;
        this.c = writeMode;
        this.d = jVarArr;
        this.e = d().a();
        this.f = d().e();
        int iOrdinal = writeMode.ordinal();
        if (jVarArr != null) {
            wi.j jVar2 = jVarArr[iOrdinal];
            if (jVar2 == null && jVar2 == this) {
                return;
            }
            jVarArr[iOrdinal] = this;
        }
    }

    public <T> void G(ti.f fVar, int i, ri.g<? super T> gVar, T t) {
        wh.p.g(fVar, "descriptor");
        wh.p.g(gVar, "serializer");
        if (t != null || this.f.f()) {
            super.G(fVar, i, gVar, t);
        }
    }

    public boolean H(ti.f fVar, int i) {
        wh.p.g(fVar, "descriptor");
        int i2 = a.$EnumSwitchMapping$0[this.c.ordinal()];
        if (i2 != 1) {
            boolean z = false;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (!this.a.a()) {
                        this.a.e(',');
                    }
                    this.a.c();
                    q(fVar.f(i));
                    this.a.e(':');
                    this.a.o();
                } else {
                    if (i == 0) {
                        this.g = true;
                    }
                    if (i == 1) {
                        this.a.e(',');
                        this.a.o();
                        this.g = false;
                    }
                }
            } else if (this.a.a()) {
                this.g = true;
                this.a.c();
            } else {
                if (i % 2 == 0) {
                    this.a.e(',');
                    this.a.c();
                    z = true;
                } else {
                    this.a.e(':');
                    this.a.o();
                }
                this.g = z;
            }
        } else {
            if (!this.a.a()) {
                this.a.e(',');
            }
            this.a.c();
        }
        return true;
    }

    public final j K() {
        j jVar = this.a;
        return jVar instanceof q ? jVar : new q(jVar.a, this.g);
    }

    public final void L(ti.f fVar) {
        this.a.c();
        String str = this.h;
        wh.p.d(str);
        q(str);
        this.a.e(':');
        this.a.o();
        q(fVar.h());
    }

    public yi.c a() {
        return this.e;
    }

    public ui.d b(ti.f fVar) {
        wi.j jVar;
        wh.p.g(fVar, "descriptor");
        WriteMode writeModeB = q0.b(d(), fVar);
        char c = writeModeB.begin;
        if (c != 0) {
            this.a.e(c);
            this.a.b();
        }
        if (this.h != null) {
            L(fVar);
            this.h = null;
        }
        if (this.c == writeModeB) {
            return this;
        }
        wi.j[] jVarArr = this.d;
        return (jVarArr == null || (jVar = jVarArr[writeModeB.ordinal()]) == null) ? new l0(this.a, d(), writeModeB, this.d) : jVar;
    }

    public void c(ti.f fVar) {
        wh.p.g(fVar, "descriptor");
        if (this.c.end != 0) {
            this.a.p();
            this.a.c();
            this.a.e(this.c.end);
        }
    }

    public wi.a d() {
        return this.b;
    }

    public void f(byte b) {
        if (this.g) {
            q(String.valueOf((int) b));
        } else {
            this.a.d(b);
        }
    }

    public boolean h(ti.f fVar, int i) {
        wh.p.g(fVar, "descriptor");
        return this.f.e();
    }

    public <T> void j(ri.g<? super T> gVar, T t) {
        wh.p.g(gVar, "serializer");
        if (!(gVar instanceof vi.b) || d().e().k()) {
            gVar.serialize(this, t);
            return;
        }
        vi.b bVar = (vi.b) gVar;
        String strC = i0.c(gVar.getDescriptor(), d());
        wh.p.e(t, "null cannot be cast to non-null type kotlin.Any");
        ri.g gVarB = ri.d.b(bVar, this, t);
        i0.a(bVar, gVarB, strC);
        i0.b(gVarB.getDescriptor().getKind());
        this.h = strC;
        gVarB.serialize(this, t);
    }

    public void k(short s) {
        if (this.g) {
            q(String.valueOf((int) s));
        } else {
            this.a.k(s);
        }
    }

    public void l(boolean z) {
        if (this.g) {
            q(String.valueOf(z));
        } else {
            this.a.l(z);
        }
    }

    public void m(float f) {
        if (this.g) {
            q(String.valueOf(f));
        } else {
            this.a.g(f);
        }
        if (this.f.a()) {
            return;
        }
        if (!((Float.isInfinite(f) || Float.isNaN(f)) ? false : true)) {
            throw w.b(Float.valueOf(f), this.a.a.toString());
        }
    }

    public void o(kotlinx.serialization.json.b bVar) {
        wh.p.g(bVar, "element");
        j(JsonElementSerializer.a, bVar);
    }

    public void p(int i) {
        if (this.g) {
            q(String.valueOf(i));
        } else {
            this.a.h(i);
        }
    }

    public void q(String str) {
        wh.p.g(str, "value");
        this.a.m(str);
    }

    public ui.f s(ti.f fVar) {
        wh.p.g(fVar, "descriptor");
        return m0.a(fVar) ? new l0(K(), d(), this.c, (wi.j[]) null) : super.s(fVar);
    }

    public void t(ti.f fVar, int i) {
        wh.p.g(fVar, "enumDescriptor");
        q(fVar.f(i));
    }

    public void u(double d) {
        if (this.g) {
            q(String.valueOf(d));
        } else {
            this.a.f(d);
        }
        if (this.f.a()) {
            return;
        }
        if (!((Double.isInfinite(d) || Double.isNaN(d)) ? false : true)) {
            throw w.b(Double.valueOf(d), this.a.a.toString());
        }
    }

    public void w(long j) {
        if (this.g) {
            q(String.valueOf(j));
        } else {
            this.a.i(j);
        }
    }

    public void x() {
        this.a.j("null");
    }

    public void B(char c) {
        q(String.valueOf(c));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l0(h0 h0Var, wi.a aVar, WriteMode writeMode, wi.j[] jVarArr) {
        this(s.a(h0Var, aVar), aVar, writeMode, jVarArr);
        wh.p.g(h0Var, "output");
        wh.p.g(aVar, "json");
        wh.p.g(writeMode, "mode");
        wh.p.g(jVarArr, "modeReuseCache");
    }
}
