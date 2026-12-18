package wh;

import java.util.List;
import jh.b0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.KVariance;

/* JADX INFO: compiled from: TypeReference.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class y implements di.n {
    public static final a e = new a(null);
    public final di.e a;
    public final List<di.o> b;
    public final di.n c;
    public final int d;

    /* JADX INFO: compiled from: TypeReference.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: TypeReference.kt */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public y(di.e eVar, List<di.o> list, di.n nVar, int i) {
        p.g(eVar, "classifier");
        p.g(list, "arguments");
        this.a = eVar;
        this.b = list;
        this.c = nVar;
        this.d = i;
    }

    public static final CharSequence i(y yVar, di.o oVar) {
        p.g(oVar, "it");
        return yVar.g(oVar);
    }

    public boolean c() {
        return (this.d & 1) != 0;
    }

    public di.e d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof y) {
            y yVar = (y) obj;
            if (p.b(d(), yVar.d()) && p.b(getArguments(), yVar.getArguments()) && p.b(this.c, yVar.c) && this.d == yVar.d) {
                return true;
            }
        }
        return false;
    }

    public List<di.o> getArguments() {
        return this.b;
    }

    public final String j(Class<?> cls) {
        if (p.b(cls, boolean[].class)) {
            return "kotlin.BooleanArray";
        }
        if (p.b(cls, char[].class)) {
            return "kotlin.CharArray";
        }
        if (p.b(cls, byte[].class)) {
            return "kotlin.ByteArray";
        }
        if (p.b(cls, short[].class)) {
            return "kotlin.ShortArray";
        }
        if (p.b(cls, int[].class)) {
            return "kotlin.IntArray";
        }
        if (p.b(cls, float[].class)) {
            return "kotlin.FloatArray";
        }
        if (p.b(cls, long[].class)) {
            return "kotlin.LongArray";
        }
        return p.b(cls, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
    }

    public final int k() {
        return this.d;
    }

    public final di.n l() {
        return this.c;
    }

    public String toString() {
        return h(false) + " (Kotlin reflection is not available)";
    }

    public final String g(di.o oVar) {
        y yVar;
        String strValueOf;
        int i;
        if (oVar.a() == null) {
            return "*";
        }
        di.n type = oVar.getType();
        if (type instanceof y) {
            yVar = (y) type;
        } else {
            yVar = null;
        }
        if (yVar == null || (strValueOf = yVar.h(true)) == null) {
            strValueOf = String.valueOf(oVar.getType());
        }
        KVariance kVarianceA = oVar.a();
        if (kVarianceA == null) {
            i = -1;
        } else {
            i = b.$EnumSwitchMapping$0[kVarianceA.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return "out " + strValueOf;
                }
                throw new NoWhenBranchMatchedException();
            }
            return "in " + strValueOf;
        }
        return strValueOf;
    }

    public final String h(boolean z) {
        di.c cVar;
        String name;
        String strF0;
        di.e eVarD = d();
        Class<?> clsA = null;
        if (eVarD instanceof di.c) {
            cVar = (di.c) eVarD;
        } else {
            cVar = null;
        }
        if (cVar != null) {
            clsA = uh.a.a(cVar);
        }
        if (clsA == null) {
            name = d().toString();
        } else if ((this.d & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (clsA.isArray()) {
            name = j(clsA);
        } else if (z && clsA.isPrimitive()) {
            di.e eVarD2 = d();
            p.e(eVarD2, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            name = uh.a.b((di.c) eVarD2).getName();
        } else {
            name = clsA.getName();
        }
        String str = "";
        if (getArguments().isEmpty()) {
            strF0 = "";
        } else {
            strF0 = b0.f0(getArguments(), ", ", "<", ">", 0, null, new x(this), 24, null);
        }
        if (c()) {
            str = "?";
        }
        String str2 = name + strF0 + str;
        di.n nVar = this.c;
        if (nVar instanceof y) {
            String strH = ((y) nVar).h(true);
            if (!p.b(strH, str2)) {
                if (p.b(strH, str2 + '?')) {
                    return str2 + '!';
                }
                return '(' + str2 + ".." + strH + ')';
            }
            return str2;
        }
        return str2;
    }

    public int hashCode() {
        return (((d().hashCode() * 31) + getArguments().hashCode()) * 31) + Integer.hashCode(this.d);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y(di.e eVar, List<di.o> list, boolean z) {
        this(eVar, list, null, z ? 1 : 0);
        p.g(eVar, "classifier");
        p.g(list, "arguments");
    }
}
