package li;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class n<T> implements mh.c<T>, oh.c {
    public final mh.c<T> a;
    public final kotlin.coroutines.d b;

    public oh.c getCallerFrame() {
        mh.c<T> cVar = this.a;
        if (cVar instanceof oh.c) {
            return (oh.c) cVar;
        }
        return null;
    }

    public kotlin.coroutines.d getContext() {
        return this.b;
    }

    public void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n(mh.c<? super T> cVar, kotlin.coroutines.d dVar) {
        this.a = cVar;
        this.b = dVar;
    }
}
