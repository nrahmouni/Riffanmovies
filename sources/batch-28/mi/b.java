package mi;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: Atomic.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class b<T> extends w {
    public static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_consensus");
    private volatile Object _consensus = a.a;

    public abstract void b(T t, Object obj);

    public abstract Object d(T t);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mi.w
    public final Object a(Object obj) {
        Object objC = a.get(this);
        if (objC == a.a) {
            objC = c(d(obj));
        }
        b(obj, objC);
        return objC;
    }

    public final Object c(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        Object obj3 = a.a;
        if (obj2 != obj3) {
            return obj2;
        }
        return androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, obj3, obj) ? obj : atomicReferenceFieldUpdater.get(this);
    }
}
