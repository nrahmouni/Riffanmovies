package kotlin;

import ih.h;
import java.io.Serializable;
import wh.p;

/* JADX INFO: compiled from: Lazy.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class UnsafeLazyImpl<T> implements h<T>, Serializable {
    private Object _value;
    private vh.a<? extends T> initializer;

    public UnsafeLazyImpl(vh.a<? extends T> aVar) {
        p.g(aVar, "initializer");
        this.initializer = aVar;
        this._value = ih.p.a;
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    public T getValue() {
        if (this._value == ih.p.a) {
            vh.a<? extends T> aVar = this.initializer;
            p.d(aVar);
            this._value = aVar.invoke();
            this.initializer = null;
        }
        return (T) this._value;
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
}
