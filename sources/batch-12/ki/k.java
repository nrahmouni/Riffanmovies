package ki;

import kotlinx.coroutines.flow.AbstractFlow;

/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k<T> extends AbstractFlow<T> {
    public final vh.p<c<? super T>, mh.c<? super ih.s>, Object> a;

    public Object f(c<? super T> cVar, mh.c<? super ih.s> cVar2) {
        Object objInvoke = this.a.invoke(cVar, cVar2);
        return objInvoke == nh.a.f() ? objInvoke : ih.s.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(vh.p<? super c<? super T>, ? super mh.c<? super ih.s>, ? extends Object> pVar) {
        this.a = pVar;
    }
}
