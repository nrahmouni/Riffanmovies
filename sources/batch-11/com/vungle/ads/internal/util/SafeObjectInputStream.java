package com.vungle.ads.internal.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.List;
import wh.p;

/* JADX INFO: compiled from: SafeObjectInputStream.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SafeObjectInputStream extends ObjectInputStream {
    private final List<Class<?>> allowed;

    @Override // java.io.ObjectInputStream
    public Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws ClassNotFoundException, IOException {
        p.g(objectStreamClass, "desc");
        Class<?> clsResolveClass = super.resolveClass(objectStreamClass);
        if (this.allowed == null || Number.class.isAssignableFrom(clsResolveClass) || p.b(String.class, clsResolveClass) || p.b(Boolean.class, clsResolveClass) || clsResolveClass.isArray() || this.allowed.contains(clsResolveClass)) {
            p.f(clsResolveClass, "c");
            return clsResolveClass;
        }
        throw new IOException("Deserialization is not allowed for " + objectStreamClass.getName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SafeObjectInputStream(InputStream inputStream, List<? extends Class<?>> list) {
        super(inputStream);
        this.allowed = list;
    }
}
