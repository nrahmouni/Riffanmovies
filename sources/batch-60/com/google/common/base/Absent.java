package com.google.common.base;

import java.util.Collections;
import java.util.Set;
import k5.e;
import k5.l;
import k5.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class Absent<T> extends Optional<T> {
    public static final Absent<Object> INSTANCE = new Absent<>();
    private static final long serialVersionUID = 0;

    public boolean equals(Object obj) {
        return obj == this;
    }

    public int hashCode() {
        return 2040732332;
    }

    public boolean isPresent() {
        return false;
    }

    public T or(T t) {
        return (T) l.n(t, "use Optional.orNull() instead of Optional.or(null)");
    }

    public T orNull() {
        return null;
    }

    public String toString() {
        return "Optional.absent()";
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public static <T> Optional<T> withType() {
        return INSTANCE;
    }

    public T get() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    public Optional<T> or(Optional<? extends T> optional) {
        return (Optional) l.m(optional);
    }

    private Absent() {
    }

    public Set<T> asSet() {
        return Collections.emptySet();
    }

    public T or(p<? extends T> pVar) {
        return (T) l.n(pVar.get(), "use Optional.orNull() instead of a Supplier that returns null");
    }

    public <V> Optional<V> transform(e<? super T, V> eVar) {
        l.m(eVar);
        return Optional.absent();
    }
}
