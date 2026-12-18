package io.bidmachine.util;

import wh.i;

/* JADX INFO: compiled from: ObjectHolder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ObjectHolder<T> {
    private T obj;

    /* JADX WARN: Illegal instructions before constructor call */
    public ObjectHolder() {
        i iVar = null;
        this(iVar, 1, iVar);
    }

    public ObjectHolder(T t) {
        this.obj = t;
    }

    public /* synthetic */ ObjectHolder(Object obj, int i, i iVar) {
        this((i & 1) != 0 ? null : obj);
    }

    public final T getObj() {
        return this.obj;
    }

    public final void setObj(T t) {
        this.obj = t;
    }
}
