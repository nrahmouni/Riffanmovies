package ei;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SequencesJVM.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a<T> implements g<T> {
    public final AtomicReference<g<T>> a;

    public a(g<? extends T> gVar) {
        wh.p.g(gVar, "sequence");
        this.a = new AtomicReference<>(gVar);
    }

    @Override // ei.g
    public Iterator<T> iterator() {
        g<T> andSet = this.a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
