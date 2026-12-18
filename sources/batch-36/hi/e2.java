package hi;

import kotlin.Result;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class e2 extends s1 {
    public final mh.c<ih.s> e;

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        q((Throwable) obj);
        return ih.s.a;
    }

    @Override // hi.d0
    public void q(Throwable th) {
        mh.c<ih.s> cVar = this.e;
        Result.a aVar = Result.Companion;
        cVar.resumeWith(Result.constructor-impl(ih.s.a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e2(mh.c<? super ih.s> cVar) {
        this.e = cVar;
    }
}
