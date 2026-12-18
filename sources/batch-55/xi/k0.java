package xi;

import kotlin.KotlinNothingValueException;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.json.internal.JsonElementMarker;
import kotlinx.serialization.json.internal.JsonNamesMapKt;
import kotlinx.serialization.json.internal.JsonTreeReader;
import kotlinx.serialization.json.internal.WriteMode;

/* JADX INFO: compiled from: StreamingJsonDecoder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class k0 extends ui.a implements wi.f {
    public final wi.a a;
    public final WriteMode b;
    public final xi.a c;
    public final yi.c d;
    public int e;
    public a f;
    public final wi.e g;
    public final JsonElementMarker h;

    /* JADX INFO: compiled from: StreamingJsonDecoder.kt */
    public /* synthetic */ class b {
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
            try {
                iArr[WriteMode.OBJ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final boolean S(a aVar, String str) {
        if (aVar == null || !wh.p.b(aVar.a, str)) {
            return false;
        }
        aVar.a = null;
        return true;
    }

    public Void h() {
        return null;
    }

    /* JADX INFO: compiled from: StreamingJsonDecoder.kt */
    public static final class a {
        public String a;

        public a(String str) {
            this.a = str;
        }
    }

    public k0(wi.a aVar, WriteMode writeMode, xi.a aVar2, ti.f fVar, a aVar3) {
        wh.p.g(aVar, "json");
        wh.p.g(writeMode, "mode");
        wh.p.g(aVar2, "lexer");
        wh.p.g(fVar, "descriptor");
        this.a = aVar;
        this.b = writeMode;
        this.c = aVar2;
        this.d = aVar.a();
        this.e = -1;
        this.f = aVar3;
        wi.e eVarE = aVar.e();
        this.g = eVarE;
        this.h = eVarE.f() ? null : new JsonElementMarker(fVar);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class c5g5rj.w888ba$agw53h
    	at c5g5rj.w888ba.v3uzmn(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:17)
    	at usa6cy.vk34n7.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
    	at rk6g8a.aq9rv5.ur5k65(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
    	at hxx7mf.aq9rv5.apply(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:32)
     */
    public <T> T A(ti.f fVar, int i, ri.a<T> aVar, T t) {
        wh.p.g(fVar, "descriptor");
        wh.p.g(aVar, "deserializer");
        boolean z2 = this.b == WriteMode.MAP && (i & 1) == 0;
        if (z2) {
            this.c.b.d();
        }
        T t2 = (T) super.A(fVar, i, aVar, t);
        if (z2) {
            this.c.b.f(t2);
        }
        return t2;
    }

    public boolean C() {
        return this.g.l() ? this.c.i() : this.c.g();
    }

    public int E(ti.f fVar) {
        wh.p.g(fVar, "enumDescriptor");
        return JsonNamesMapKt.e(fVar, this.a, q(), " at path " + this.c.b.a());
    }

    public boolean G() {
        JsonElementMarker jsonElementMarker = this.h;
        return !(jsonElementMarker != null ? jsonElementMarker.b() : false) && this.c.M();
    }

    public byte H() {
        long jP = this.c.p();
        byte b2 = (byte) jP;
        if (jP == b2) {
            return b2;
        }
        xi.a.y(this.c, "Failed to parse byte for input '" + jP + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final void K() {
        if (this.c.E() != 4) {
            return;
        }
        xi.a.y(this.c, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final boolean L(ti.f fVar, int i) {
        String strF;
        wi.a aVar = this.a;
        ti.f fVarD = fVar.d(i);
        if (fVarD.b() || !(!this.c.M())) {
            if (!wh.p.b(fVarD.getKind(), ti.h.b.a) || (strF = this.c.F(this.g.l())) == null || JsonNamesMapKt.d(fVarD, aVar, strF) != -3) {
                return false;
            }
            this.c.q();
        }
        return true;
    }

    public final int M() {
        boolean zL = this.c.L();
        if (!this.c.f()) {
            if (!zL) {
                return -1;
            }
            xi.a.y(this.c, "Unexpected trailing comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i = this.e;
        if (i != -1 && !zL) {
            xi.a.y(this.c, "Expected end of the array or comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i2 = i + 1;
        this.e = i2;
        return i2;
    }

    public final int N() {
        int i = this.e;
        boolean zL = false;
        boolean z2 = i % 2 != 0;
        if (!z2) {
            this.c.o(':');
        } else if (i != -1) {
            zL = this.c.L();
        }
        if (!this.c.f()) {
            if (!zL) {
                return -1;
            }
            xi.a.y(this.c, "Expected '}', but had ',' instead", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (z2) {
            if (this.e == -1) {
                xi.a aVar = this.c;
                boolean z3 = !zL;
                int i2 = aVar.a;
                if (!z3) {
                    xi.a.y(aVar, "Unexpected trailing comma", i2, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            } else {
                xi.a aVar2 = this.c;
                int i3 = aVar2.a;
                if (!zL) {
                    xi.a.y(aVar2, "Expected comma after the key-value pair", i3, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        int i4 = this.e + 1;
        this.e = i4;
        return i4;
    }

    public final int O(ti.f fVar) {
        boolean zL;
        boolean zL2 = this.c.L();
        while (this.c.f()) {
            String strP = P();
            this.c.o(':');
            int iD = JsonNamesMapKt.d(fVar, this.a, strP);
            boolean z2 = false;
            if (iD == -3) {
                z2 = true;
                zL = false;
            } else {
                if (!this.g.d() || !L(fVar, iD)) {
                    JsonElementMarker jsonElementMarker = this.h;
                    if (jsonElementMarker != null) {
                        jsonElementMarker.c(iD);
                    }
                    return iD;
                }
                zL = this.c.L();
            }
            zL2 = z2 ? Q(strP) : zL;
        }
        if (zL2) {
            xi.a.y(this.c, "Unexpected trailing comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        JsonElementMarker jsonElementMarker2 = this.h;
        if (jsonElementMarker2 != null) {
            return jsonElementMarker2.d();
        }
        return -1;
    }

    public final String P() {
        return this.g.l() ? this.c.t() : this.c.k();
    }

    public final boolean Q(String str) {
        if (this.g.g() || S(this.f, str)) {
            this.c.H(this.g.l());
        } else {
            this.c.A(str);
        }
        return this.c.L();
    }

    public yi.c a() {
        return this.d;
    }

    public ui.c b(ti.f fVar) {
        wh.p.g(fVar, "descriptor");
        WriteMode writeModeB = q0.b(this.a, fVar);
        this.c.b.c(fVar);
        this.c.o(writeModeB.begin);
        K();
        int i = b.$EnumSwitchMapping$0[writeModeB.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return new k0(this.a, writeModeB, this.c, fVar, this.f);
        }
        return (this.b == writeModeB && this.a.e().f()) ? this : new k0(this.a, writeModeB, this.c, fVar, this.f);
    }

    public void c(ti.f fVar) {
        wh.p.g(fVar, "descriptor");
        if (this.a.e().g() && fVar.e() == 0) {
            R(fVar);
        }
        this.c.o(this.b.end);
        this.c.b.b();
    }

    @Override // wi.f
    public final wi.a d() {
        return this.a;
    }

    public <T> T e(ri.a<T> aVar) {
        wh.p.g(aVar, "deserializer");
        try {
            if ((aVar instanceof vi.b) && !this.a.e().k()) {
                String strC = i0.c(aVar.getDescriptor(), this.a);
                String strL = this.c.l(strC, this.g.l());
                ri.a aVarC = strL != null ? ((vi.b) aVar).c(this, strL) : null;
                if (aVarC == null) {
                    return (T) i0.d(this, aVar);
                }
                this.f = new a(strC);
                return (T) aVarC.deserialize(this);
            }
            return (T) aVar.deserialize(this);
        } catch (MissingFieldException e) {
            throw new MissingFieldException(e.getMissingFields(), e.getMessage() + " at path: " + this.c.b.a(), e);
        }
    }

    public ui.e f(ti.f fVar) {
        wh.p.g(fVar, "descriptor");
        return m0.a(fVar) ? new v(this.c, this.a) : super.f(fVar);
    }

    public long i() {
        return this.c.p();
    }

    public short k() {
        long jP = this.c.p();
        short s = (short) jP;
        if (jP == s) {
            return s;
        }
        xi.a.y(this.c, "Failed to parse short for input '" + jP + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public double l() {
        xi.a aVar = this.c;
        String strS = aVar.s();
        try {
            double d = Double.parseDouble(strS);
            if (!this.a.e().a()) {
                if (!((Double.isInfinite(d) || Double.isNaN(d)) ? false : true)) {
                    w.j(this.c, Double.valueOf(d));
                    throw new KotlinNothingValueException();
                }
            }
            return d;
        } catch (IllegalArgumentException unused) {
            xi.a.y(aVar, "Failed to parse type 'double' for input '" + strS + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    public char o() {
        String strS = this.c.s();
        if (strS.length() == 1) {
            return strS.charAt(0);
        }
        xi.a.y(this.c, "Expected single char, but got '" + strS + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public int p(ti.f fVar) {
        int iN;
        wh.p.g(fVar, "descriptor");
        int i = b.$EnumSwitchMapping$0[this.b.ordinal()];
        if (i != 2) {
            iN = i != 4 ? M() : O(fVar);
        } else {
            iN = N();
        }
        if (this.b != WriteMode.MAP) {
            this.c.b.g(iN);
        }
        return iN;
    }

    public String q() {
        return this.g.l() ? this.c.t() : this.c.q();
    }

    @Override // wi.f
    public kotlinx.serialization.json.b v() {
        return new JsonTreeReader(this.a.e(), this.c).e();
    }

    public int w() {
        long jP = this.c.p();
        int i = (int) jP;
        if (jP == i) {
            return i;
        }
        xi.a.y(this.c, "Failed to parse int for input '" + jP + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public float z() {
        xi.a aVar = this.c;
        String strS = aVar.s();
        try {
            float f = Float.parseFloat(strS);
            if (!this.a.e().a()) {
                if (!((Float.isInfinite(f) || Float.isNaN(f)) ? false : true)) {
                    w.j(this.c, Float.valueOf(f));
                    throw new KotlinNothingValueException();
                }
            }
            return f;
        } catch (IllegalArgumentException unused) {
            xi.a.y(aVar, "Failed to parse type 'float' for input '" + strS + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    public final void R(ti.f fVar) {
        while (p(fVar) != -1) {
        }
    }
}
