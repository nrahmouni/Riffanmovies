package com.unity3d.services.core.di;

import ih.h;
import vh.a;
import wh.p;

/* JADX INFO: compiled from: ServiceFactory.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
final class Factory<T> implements h<T> {
    private final a<T> initializer;

    public boolean isInitialized() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Factory(a<? extends T> aVar) {
        p.g(aVar, "initializer");
        this.initializer = aVar;
    }

    public T getValue() {
        return (T) this.initializer.invoke();
    }
}
