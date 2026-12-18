package kotlin;

import ih.h;
import java.io.Serializable;

/* JADX INFO: compiled from: Lazy.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class InitializedLazyImpl<T> implements h<T>, Serializable {
    private final T value;

    public boolean isInitialized() {
        return true;
    }

    public T getValue() {
        return this.value;
    }

    public InitializedLazyImpl(T t) {
        this.value = t;
    }

    public String toString() {
        return String.valueOf(getValue());
    }
}
