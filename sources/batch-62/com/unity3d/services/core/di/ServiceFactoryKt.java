package com.unity3d.services.core.di;

import ih.h;
import vh.a;
import wh.p;

/* JADX INFO: compiled from: ServiceFactory.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class ServiceFactoryKt {
    public static final <T> h<T> factoryOf(a<? extends T> aVar) {
        p.g(aVar, "initializer");
        return new Factory(aVar);
    }
}
