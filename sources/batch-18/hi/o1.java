package hi;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class o1 extends t1 implements z {
    public final boolean c;

    public o1(m1 m1Var) {
        super(true);
        p0(m1Var);
        this.c = S0();
    }

    @Override // hi.t1
    public boolean j0() {
        return true;
    }

    public boolean complete() {
        return u0(ih.s.a);
    }

    @Override // hi.t1
    public boolean i0() {
        return this.c;
    }

    public final boolean S0() {
        u uVar;
        t1 t1VarR;
        u uVar2;
        t tVarL0 = l0();
        if (tVarL0 instanceof u) {
            uVar = (u) tVarL0;
        } else {
            uVar = null;
        }
        if (uVar != null && (t1VarR = uVar.r()) != null) {
            while (!t1VarR.i0()) {
                t tVarL1 = t1VarR.l0();
                if (tVarL1 instanceof u) {
                    uVar2 = (u) tVarL1;
                } else {
                    uVar2 = null;
                }
                if (uVar2 == null || (t1VarR = uVar2.r()) == null) {
                }
            }
            return true;
        }
        return false;
    }
}
