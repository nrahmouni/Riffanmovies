package mi;

/* JADX INFO: compiled from: ConcurrentLinkedList.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class d {
    public static final d0 a = new d0("CLOSED");

    public static final <S extends a0<S>> Object c(S s, long j, vh.p<? super Long, ? super S, ? extends S> pVar) {
        while (true) {
            if (((a0) s).c >= j && !s.h()) {
                return b0.a(s);
            }
            Object objF = s.f();
            if (objF == a) {
                return b0.a(a);
            }
            a0 a0Var = (a0) ((e) objF);
            if (a0Var == null) {
                a0Var = (a0) pVar.invoke(Long.valueOf(((a0) s).c + 1), s);
                if (s.l(a0Var)) {
                    if (s.h()) {
                        s.k();
                    }
                }
            }
            s = (S) a0Var;
        }
    }

    public static final <N extends e<N>> N b(N n) {
        while (true) {
            Object objF = n.f();
            if (objF == a) {
                return n;
            }
            e eVar = (e) objF;
            if (eVar == null) {
                if (n.j()) {
                    return n;
                }
            } else {
                n = (N) eVar;
            }
        }
    }
}
