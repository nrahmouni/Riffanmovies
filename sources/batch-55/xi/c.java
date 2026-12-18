package xi;

import kotlin.KotlinNothingValueException;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.internal.JsonNamesMapKt;
import kotlinx.serialization.json.internal.JsonTreeDecoder;
import vi.c1;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class c extends c1 implements wi.f {
    public final wi.a c;
    public final kotlinx.serialization.json.b d;
    public final wi.e e;

    public c(wi.a aVar, kotlinx.serialization.json.b bVar) {
        this.c = aVar;
        this.d = bVar;
        this.e = d().e();
    }

    public /* synthetic */ c(wi.a aVar, kotlinx.serialization.json.b bVar, wh.i iVar) {
        this(aVar, bVar);
    }

    public String Z(String str, String str2) {
        wh.p.g(str, "parentName");
        wh.p.g(str2, "childName");
        return str2;
    }

    public void c(ti.f fVar) {
        wh.p.g(fVar, "descriptor");
    }

    public abstract kotlinx.serialization.json.b e0(String str);

    public abstract kotlinx.serialization.json.b s0();

    public ui.c b(ti.f fVar) {
        wh.p.g(fVar, "descriptor");
        kotlinx.serialization.json.b bVarF0 = f0();
        ti.h kind = fVar.getKind();
        if (wh.p.b(kind, ti.i.b.a) ? true : kind instanceof ti.d) {
            wi.a aVarD = d();
            if (bVarF0 instanceof kotlinx.serialization.json.a) {
                return new d0(aVarD, (kotlinx.serialization.json.a) bVarF0);
            }
            throw w.e(-1, "Expected " + wh.s.b(kotlinx.serialization.json.a.class) + " as the serialized body of " + fVar.h() + ", but had " + wh.s.b(bVarF0.getClass()));
        }
        if (!wh.p.b(kind, ti.i.c.a)) {
            wi.a aVarD2 = d();
            if (bVarF0 instanceof JsonObject) {
                return new JsonTreeDecoder(aVarD2, (JsonObject) bVarF0, null, null, 12, null);
            }
            throw w.e(-1, "Expected " + wh.s.b(JsonObject.class) + " as the serialized body of " + fVar.h() + ", but had " + wh.s.b(bVarF0.getClass()));
        }
        wi.a aVarD3 = d();
        ti.f fVarA = q0.a(fVar.d(0), aVarD3.a());
        ti.h kind2 = fVarA.getKind();
        if ((kind2 instanceof ti.e) || wh.p.b(kind2, ti.h.b.a)) {
            wi.a aVarD4 = d();
            if (bVarF0 instanceof JsonObject) {
                return new f0(aVarD4, (JsonObject) bVarF0);
            }
            throw w.e(-1, "Expected " + wh.s.b(JsonObject.class) + " as the serialized body of " + fVar.h() + ", but had " + wh.s.b(bVarF0.getClass()));
        }
        if (!aVarD3.e().b()) {
            throw w.d(fVarA);
        }
        wi.a aVarD5 = d();
        if (bVarF0 instanceof kotlinx.serialization.json.a) {
            return new d0(aVarD5, (kotlinx.serialization.json.a) bVarF0);
        }
        throw w.e(-1, "Expected " + wh.s.b(kotlinx.serialization.json.a.class) + " as the serialized body of " + fVar.h() + ", but had " + wh.s.b(bVarF0.getClass()));
    }

    @Override // wi.f
    public wi.a d() {
        return this.c;
    }

    public final wi.m d0(kotlinx.serialization.json.c cVar, String str) {
        wi.m mVar = cVar instanceof wi.m ? (wi.m) cVar : null;
        if (mVar != null) {
            return mVar;
        }
        throw w.e(-1, "Unexpected 'null' when " + str + " was expected");
    }

    public <T> T e(ri.a<T> aVar) {
        wh.p.g(aVar, "deserializer");
        return (T) i0.d(this, aVar);
    }

    /* JADX INFO: renamed from: g0, reason: from bridge method before code generation */
    public boolean J(String str) {
        wh.p.g(str, "tag");
        kotlinx.serialization.json.c cVarR0 = r0(str);
        if (!d().e().l() && d0(cVarR0, "boolean").f()) {
            throw w.f(-1, "Boolean literal for key '" + str + "' should be unquoted.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON.", f0().toString());
        }
        try {
            Boolean boolE = wi.h.e(cVarR0);
            if (boolE != null) {
                return boolE.booleanValue();
            }
            throw new IllegalArgumentException();
        } catch (IllegalArgumentException unused) {
            t0("boolean");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: h0, reason: from bridge method before code generation */
    public byte K(String str) {
        wh.p.g(str, "tag");
        try {
            int iJ = wi.h.j(r0(str));
            boolean z2 = false;
            if (-128 <= iJ && iJ <= 127) {
                z2 = true;
            }
            Byte bValueOf = z2 ? Byte.valueOf((byte) iJ) : null;
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            t0("byte");
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            t0("byte");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: i0, reason: from bridge method before code generation */
    public char L(String str) {
        wh.p.g(str, "tag");
        try {
            return fi.d0.j1(r0(str).e());
        } catch (IllegalArgumentException unused) {
            t0("char");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: j0, reason: from bridge method before code generation */
    public double M(String str) {
        wh.p.g(str, "tag");
        try {
            double dG = wi.h.g(r0(str));
            if (!d().e().a()) {
                if (!((Double.isInfinite(dG) || Double.isNaN(dG)) ? false : true)) {
                    throw w.a(Double.valueOf(dG), str, f0().toString());
                }
            }
            return dG;
        } catch (IllegalArgumentException unused) {
            t0("double");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: k0, reason: from bridge method before code generation */
    public int N(String str, ti.f fVar) {
        wh.p.g(str, "tag");
        wh.p.g(fVar, "enumDescriptor");
        return JsonNamesMapKt.f(fVar, d(), r0(str).e(), null, 4, null);
    }

    /* JADX INFO: renamed from: l0, reason: from bridge method before code generation */
    public float O(String str) {
        wh.p.g(str, "tag");
        try {
            float fI = wi.h.i(r0(str));
            if (!d().e().a()) {
                if (!((Float.isInfinite(fI) || Float.isNaN(fI)) ? false : true)) {
                    throw w.a(Float.valueOf(fI), str, f0().toString());
                }
            }
            return fI;
        } catch (IllegalArgumentException unused) {
            t0("float");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: m0, reason: from bridge method before code generation */
    public ui.e P(String str, ti.f fVar) {
        wh.p.g(str, "tag");
        wh.p.g(fVar, "inlineDescriptor");
        return m0.a(fVar) ? new v(new n0(r0(str).e()), d()) : super.P(str, fVar);
    }

    /* JADX INFO: renamed from: n0, reason: from bridge method before code generation */
    public int Q(String str) {
        wh.p.g(str, "tag");
        try {
            return wi.h.j(r0(str));
        } catch (IllegalArgumentException unused) {
            t0("int");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: o0, reason: from bridge method before code generation */
    public long R(String str) {
        wh.p.g(str, "tag");
        try {
            return wi.h.m(r0(str));
        } catch (IllegalArgumentException unused) {
            t0("long");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: p0, reason: from bridge method before code generation */
    public short S(String str) {
        wh.p.g(str, "tag");
        try {
            int iJ = wi.h.j(r0(str));
            boolean z2 = false;
            if (-32768 <= iJ && iJ <= 32767) {
                z2 = true;
            }
            Short shValueOf = z2 ? Short.valueOf((short) iJ) : null;
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            t0("short");
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            t0("short");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: q0, reason: from bridge method before code generation */
    public String T(String str) {
        wh.p.g(str, "tag");
        kotlinx.serialization.json.c cVarR0 = r0(str);
        if (d().e().l() || d0(cVarR0, "string").f()) {
            if (cVarR0 instanceof JsonNull) {
                throw w.f(-1, "Unexpected 'null' value instead of string literal", f0().toString());
            }
            return cVarR0.e();
        }
        throw w.f(-1, "String literal for key '" + str + "' should be quoted.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON.", f0().toString());
    }

    public final kotlinx.serialization.json.c r0(String str) {
        wh.p.g(str, "tag");
        kotlinx.serialization.json.b bVarE0 = e0(str);
        kotlinx.serialization.json.c cVar = bVarE0 instanceof kotlinx.serialization.json.c ? (kotlinx.serialization.json.c) bVarE0 : null;
        if (cVar != null) {
            return cVar;
        }
        throw w.f(-1, "Expected JsonPrimitive at " + str + ", found " + bVarE0, f0().toString());
    }

    public final Void t0(String str) {
        throw w.f(-1, "Failed to parse '" + str + '\'', f0().toString());
    }

    public boolean G() {
        return !(f0() instanceof JsonNull);
    }

    public yi.c a() {
        return d().a();
    }

    public final kotlinx.serialization.json.b f0() {
        kotlinx.serialization.json.b bVarE0;
        String str = (String) U();
        if (str == null || (bVarE0 = e0(str)) == null) {
            return s0();
        }
        return bVarE0;
    }

    @Override // wi.f
    public kotlinx.serialization.json.b v() {
        return f0();
    }
}
