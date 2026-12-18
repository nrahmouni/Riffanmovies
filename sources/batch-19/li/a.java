package li;

import ih.s;
import java.util.Arrays;
import ki.q;
import kotlin.Result;
import li.c;
import wh.p;

/* JADX INFO: compiled from: AbstractSharedFlow.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class a<S extends c<?>> {
    public S[] a;
    public int b;
    public int c;
    public o d;

    public final q<Integer> e() {
        o oVar;
        synchronized (this) {
            oVar = this.d;
            if (oVar == null) {
                oVar = new o(this.b);
                this.d = oVar;
            }
        }
        return oVar;
    }

    public final S h() {
        S s;
        o oVar;
        synchronized (this) {
            S[] sArr = this.a;
            if (sArr == null) {
                sArr = (S[]) j(2);
                this.a = sArr;
            } else if (this.b >= sArr.length) {
                Object[] objArrCopyOf = Arrays.copyOf(sArr, sArr.length * 2);
                p.f(objArrCopyOf, "copyOf(this, newSize)");
                this.a = (S[]) ((c[]) objArrCopyOf);
                sArr = (S[]) ((c[]) objArrCopyOf);
            }
            int i = this.c;
            do {
                s = sArr[i];
                if (s == null) {
                    s = (S) i();
                    sArr[i] = s;
                }
                i++;
                if (i >= sArr.length) {
                    i = 0;
                }
                p.e(s, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
            } while (!s.a(this));
            this.c = i;
            this.b++;
            oVar = this.d;
        }
        if (oVar != null) {
            oVar.Z(1);
        }
        return s;
    }

    public abstract S i();

    public abstract S[] j(int i);

    public final void k(S s) {
        o oVar;
        int i;
        mh.c<s>[] cVarArrB;
        synchronized (this) {
            int i2 = this.b - 1;
            this.b = i2;
            oVar = this.d;
            if (i2 == 0) {
                this.c = 0;
            }
            p.e(s, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
            cVarArrB = s.b(this);
        }
        for (mh.c<s> cVar : cVarArrB) {
            if (cVar != null) {
                Result.a aVar = Result.Companion;
                cVar.resumeWith(Result.constructor-impl(s.a));
            }
        }
        if (oVar != null) {
            oVar.Z(-1);
        }
    }

    public final int l() {
        return this.b;
    }

    public final S[] m() {
        return this.a;
    }
}
