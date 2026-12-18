package io.bidmachine.rendering.utils;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class ObjectHolder<T> {
    private Object a;

    public ObjectHolder() {
        this(null);
    }

    @Nullable
    public T get() {
        return (T) this.a;
    }

    public void set(@Nullable T t) {
        this.a = t;
    }

    public ObjectHolder(@Nullable T t) {
        this.a = t;
    }
}
