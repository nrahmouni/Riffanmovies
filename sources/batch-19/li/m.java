package li;

import ih.s;

/* JADX INFO: compiled from: SendingCollector.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class m<T> implements ki.c<T> {
    public final ji.m<T> a;

    public Object emit(T t, mh.c<? super s> cVar) {
        Object objW = this.a.w(t, cVar);
        return objW == nh.a.f() ? objW : s.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(ji.m<? super T> mVar) {
        this.a = mVar;
    }
}
