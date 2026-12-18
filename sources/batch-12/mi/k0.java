package mi;

import hi.j2;

/* JADX INFO: compiled from: ThreadContext.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k0 {
    public final kotlin.coroutines.d a;
    public final Object[] b;
    public final j2<Object>[] c;
    public int d;

    public final void a(j2<?> j2Var, Object obj) {
        Object[] objArr = this.b;
        int i = this.d;
        objArr[i] = obj;
        j2<Object>[] j2VarArr = this.c;
        this.d = i + 1;
        wh.p.e(j2Var, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        j2VarArr[i] = j2Var;
    }

    public final void b(kotlin.coroutines.d dVar) {
        int length = this.c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            j2<Object> j2Var = this.c[length];
            wh.p.d(j2Var);
            j2Var.g(dVar, this.b[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }

    public k0(kotlin.coroutines.d dVar, int i) {
        this.a = dVar;
        this.b = new Object[i];
        this.c = new j2[i];
    }
}
