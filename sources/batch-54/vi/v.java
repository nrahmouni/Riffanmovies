package vi;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class v<E, C extends Collection<? extends E>, B> extends u<E, C, B> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ri.b<E> bVar) {
        super(bVar, null);
        wh.p.g(bVar, "element");
    }

    @Override // vi.a
    /* JADX INFO: renamed from: n, reason: from bridge method before code generation */
    public Iterator<E> d(C c) {
        wh.p.g(c, "<this>");
        return c.iterator();
    }

    @Override // vi.a
    /* JADX INFO: renamed from: o, reason: from bridge method before code generation */
    public int e(C c) {
        wh.p.g(c, "<this>");
        return c.size();
    }
}
