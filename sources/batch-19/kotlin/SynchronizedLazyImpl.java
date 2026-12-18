package kotlin;

import ih.h;
import java.io.Serializable;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: LazyJVM.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
final class SynchronizedLazyImpl<T> implements h<T>, Serializable {
    private volatile Object _value;
    private vh.a<? extends T> initializer;
    private final Object lock;

    public SynchronizedLazyImpl(vh.a<? extends T> aVar, Object obj) {
        p.g(aVar, "initializer");
        this.initializer = aVar;
        this._value = ih.p.a;
        this.lock = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    public T getValue() {
        T t;
        T t2 = (T) this._value;
        ih.p pVar = ih.p.a;
        if (t2 != pVar) {
            return t2;
        }
        synchronized (this.lock) {
            t = (T) this._value;
            if (t == pVar) {
                vh.a<? extends T> aVar = this.initializer;
                p.d(aVar);
                t = (T) aVar.invoke();
                this._value = t;
                this.initializer = null;
            }
        }
        return t;
    }

    public boolean isInitialized() {
        return this._value != ih.p.a;
    }

    public String toString() {
        if (isInitialized()) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }

    public /* synthetic */ SynchronizedLazyImpl(vh.a aVar, Object obj, int i, i iVar) {
        this(aVar, (i & 2) != 0 ? null : obj);
    }
}
