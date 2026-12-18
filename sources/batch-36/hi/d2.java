package hi;

import kotlin.Result;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class d2<T> extends s1 {
    public final o<T> e;

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        q((Throwable) obj);
        return ih.s.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d2(o<? super T> oVar) {
        this.e = oVar;
    }

    @Override // hi.d0
    public void q(Throwable th) {
        Object objM0 = r().m0();
        if (objM0 instanceof b0) {
            o<T> oVar = this.e;
            Result.a aVar = Result.Companion;
            oVar.resumeWith(Result.constructor-impl(kotlin.c.a(((b0) objM0).a)));
        } else {
            o<T> oVar2 = this.e;
            Result.a aVar2 = Result.Companion;
            oVar2.resumeWith(Result.constructor-impl(u1.h(objM0)));
        }
    }
}
