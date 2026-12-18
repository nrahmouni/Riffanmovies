package kotlinx.coroutines.flow.internal;

import ih.s;
import ki.c;
import kotlin.coroutines.d;
import kotlinx.coroutines.internal.ThreadContextKt;
import nh.a;
import vh.p;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class UndispatchedContextCollector<T> implements c<T> {
    public final d a;
    public final Object b;
    public final p<T, mh.c<? super s>, Object> c;

    public Object emit(T t, mh.c<? super s> cVar) {
        Object objB = li.d.b(this.a, t, this.b, this.c, cVar);
        return objB == a.f() ? objB : s.a;
    }

    public UndispatchedContextCollector(c<? super T> cVar, d dVar) {
        this.a = dVar;
        this.b = ThreadContextKt.b(dVar);
        this.c = new UndispatchedContextCollector$emitRef$1(cVar, null);
    }
}
