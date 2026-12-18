package kotlinx.serialization.json.internal;

import ih.n;
import ih.q;
import ih.s;
import kotlinx.serialization.json.JsonElementSerializer;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.b;
import ri.g;
import ti.f;
import ti.h;
import vh.l;
import vi.d1;
import wh.i;
import wh.p;
import wi.e;
import wi.j;
import wi.m;
import xi.c0;
import xi.d;
import xi.e0;
import xi.g0;
import xi.i0;
import xi.m0;
import xi.q0;
import xi.w;
import xi.z;
import yi.c;

/* JADX INFO: compiled from: TreeJsonEncoder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class AbstractJsonTreeEncoder extends d1 implements j {
    public final wi.a b;
    public final l<b, s> c;
    public final e d;
    public String e;

    /* JADX INFO: compiled from: TreeJsonEncoder.kt */
    public static final class a extends ui.b {
        public final c a;
        public final /* synthetic */ String c;

        public a(String str) {
            this.c = str;
            this.a = AbstractJsonTreeEncoder.this.d().a();
        }

        public final void K(String str) {
            p.g(str, "s");
            AbstractJsonTreeEncoder.this.s0(this.c, new m(str, false));
        }

        public c a() {
            return this.a;
        }

        @Override // ui.b
        public void f(byte b) {
            K(ih.j.e(ih.j.b(b)));
        }

        @Override // ui.b
        public void k(short s) {
            K(q.e(q.b(s)));
        }

        @Override // ui.b
        public void p(int i) {
            K(d.a(ih.l.b(i)));
        }

        @Override // ui.b
        public void w(long j4) {
            K(xi.e.a(n.b(j4)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractJsonTreeEncoder(wi.a aVar, l<? super b, s> lVar) {
        this.b = aVar;
        this.c = lVar;
        this.d = aVar.e();
    }

    public /* synthetic */ AbstractJsonTreeEncoder(wi.a aVar, l lVar, i iVar) {
        this(aVar, lVar);
    }

    public void C() {
    }

    public String a0(String str, String str2) {
        p.g(str, "parentName");
        p.g(str2, "childName");
        return str2;
    }

    public abstract b r0();

    public abstract void s0(String str, b bVar);

    public void U(f fVar) {
        p.g(fVar, "descriptor");
        this.c.invoke(r0());
    }

    public final c a() {
        return this.b.a();
    }

    public ui.d b(f fVar) {
        AbstractJsonTreeEncoder c0Var;
        p.g(fVar, "descriptor");
        l<b, s> lVar = W() == null ? this.c : new l<b, s>() { // from class: kotlinx.serialization.json.internal.AbstractJsonTreeEncoder$beginStructure$consumer$1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((b) obj);
                return s.a;
            }

            public final void invoke(b bVar) {
                p.g(bVar, "node");
                AbstractJsonTreeEncoder abstractJsonTreeEncoder = this.this$0;
                abstractJsonTreeEncoder.s0(AbstractJsonTreeEncoder.e0(abstractJsonTreeEncoder), bVar);
            }
        };
        h kind = fVar.getKind();
        if (p.b(kind, ti.i.b.a) ? true : kind instanceof ti.d) {
            c0Var = new e0(this.b, lVar);
        } else if (p.b(kind, ti.i.c.a)) {
            wi.a aVar = this.b;
            f fVarA = q0.a(fVar.d(0), aVar.a());
            h kind2 = fVarA.getKind();
            if ((kind2 instanceof ti.e) || p.b(kind2, h.b.a)) {
                c0Var = new g0(this.b, lVar);
            } else {
                if (!aVar.e().b()) {
                    throw w.d(fVarA);
                }
                c0Var = new e0(this.b, lVar);
            }
        } else {
            c0Var = new c0(this.b, lVar);
        }
        String str = this.e;
        if (str != null) {
            p.d(str);
            c0Var.s0(str, wi.h.c(fVar.h()));
            this.e = null;
        }
        return c0Var;
    }

    @Override // wi.j
    public final wi.a d() {
        return this.b;
    }

    /* JADX INFO: renamed from: f0, reason: from bridge method before code generation */
    public void J(String str, boolean z) {
        p.g(str, "tag");
        s0(str, wi.h.a(Boolean.valueOf(z)));
    }

    /* JADX INFO: renamed from: g0, reason: from bridge method before code generation */
    public void K(String str, byte b) {
        p.g(str, "tag");
        s0(str, wi.h.b(Byte.valueOf(b)));
    }

    @Override // ui.d
    public boolean h(f fVar, int i) {
        p.g(fVar, "descriptor");
        return this.d.e();
    }

    /* JADX INFO: renamed from: h0, reason: from bridge method before code generation */
    public void L(String str, char c) {
        p.g(str, "tag");
        s0(str, wi.h.c(String.valueOf(c)));
    }

    /* JADX INFO: renamed from: i0, reason: from bridge method before code generation */
    public void M(String str, double d) {
        p.g(str, "tag");
        s0(str, wi.h.b(Double.valueOf(d)));
        if (this.d.a()) {
            return;
        }
        if (!((Double.isInfinite(d) || Double.isNaN(d)) ? false : true)) {
            throw w.c(Double.valueOf(d), str, r0().toString());
        }
    }

    public <T> void j(g<? super T> gVar, T t) {
        p.g(gVar, "serializer");
        if (W() == null && TreeJsonEncoderKt.a(q0.a(gVar.getDescriptor(), a()))) {
            z zVar = new z(this.b, this.c);
            zVar.j(gVar, t);
            zVar.U(gVar.getDescriptor());
        } else {
            if (!(gVar instanceof vi.b) || d().e().k()) {
                gVar.serialize(this, t);
                return;
            }
            vi.b bVar = (vi.b) gVar;
            String strC = i0.c(gVar.getDescriptor(), d());
            p.e(t, "null cannot be cast to non-null type kotlin.Any");
            g gVarB = ri.d.b(bVar, this, t);
            i0.a(bVar, gVarB, strC);
            i0.b(gVarB.getDescriptor().getKind());
            this.e = strC;
            gVarB.serialize(this, t);
        }
    }

    /* JADX INFO: renamed from: j0, reason: from bridge method before code generation */
    public void N(String str, f fVar, int i) {
        p.g(str, "tag");
        p.g(fVar, "enumDescriptor");
        s0(str, wi.h.c(fVar.f(i)));
    }

    /* JADX INFO: renamed from: k0, reason: from bridge method before code generation */
    public void O(String str, float f) {
        p.g(str, "tag");
        s0(str, wi.h.b(Float.valueOf(f)));
        if (this.d.a()) {
            return;
        }
        if (!((Float.isInfinite(f) || Float.isNaN(f)) ? false : true)) {
            throw w.c(Float.valueOf(f), str, r0().toString());
        }
    }

    /* JADX INFO: renamed from: l0, reason: from bridge method before code generation */
    public ui.f P(String str, f fVar) {
        p.g(str, "tag");
        p.g(fVar, "inlineDescriptor");
        return m0.a(fVar) ? new a(str) : super.P(str, fVar);
    }

    /* JADX INFO: renamed from: m0, reason: from bridge method before code generation */
    public void Q(String str, int i) {
        p.g(str, "tag");
        s0(str, wi.h.b(Integer.valueOf(i)));
    }

    /* JADX INFO: renamed from: n0, reason: from bridge method before code generation */
    public void R(String str, long j4) {
        p.g(str, "tag");
        s0(str, wi.h.b(Long.valueOf(j4)));
    }

    @Override // wi.j
    public void o(b bVar) {
        p.g(bVar, "element");
        j(JsonElementSerializer.a, bVar);
    }

    public void o0(String str) {
        p.g(str, "tag");
        s0(str, JsonNull.c);
    }

    /* JADX INFO: renamed from: p0, reason: from bridge method before code generation */
    public void S(String str, short s) {
        p.g(str, "tag");
        s0(str, wi.h.b(Short.valueOf(s)));
    }

    /* JADX INFO: renamed from: q0, reason: from bridge method before code generation */
    public void T(String str, String str2) {
        p.g(str, "tag");
        p.g(str2, "value");
        s0(str, wi.h.c(str2));
    }

    public static final /* synthetic */ String e0(AbstractJsonTreeEncoder abstractJsonTreeEncoder) {
        return (String) abstractJsonTreeEncoder.V();
    }

    public void x() {
        String str = (String) W();
        if (str == null) {
            this.c.invoke(JsonNull.c);
        } else {
            o0(str);
        }
    }
}
