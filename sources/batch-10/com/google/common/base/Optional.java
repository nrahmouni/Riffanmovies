package com.google.common.base;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;
import k5.e;
import k5.l;
import k5.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    public class a implements Iterable<T> {
        public final /* synthetic */ Iterable a;

        /* JADX INFO: renamed from: com.google.common.base.Optional$a$a, reason: collision with other inner class name */
        public class C0000a extends AbstractIterator<T> {
            public final Iterator<? extends Optional<? extends T>> c;

            public C0000a() {
                this.c = (Iterator) l.m(a.this.a.iterator());
            }

            public T a() {
                while (this.c.hasNext()) {
                    Optional<? extends T> next = this.c.next();
                    if (next.isPresent()) {
                        return next.get();
                    }
                }
                return (T) b();
            }
        }

        public a(Iterable iterable) {
            this.a = iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return new C0000a();
        }
    }

    public abstract Set<T> asSet();

    public abstract boolean equals(Object obj);

    public abstract T get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    public abstract Optional<T> or(Optional<? extends T> optional);

    public abstract T or(T t);

    public abstract T or(p<? extends T> pVar);

    public abstract T orNull();

    public abstract String toString();

    public abstract <V> Optional<V> transform(e<? super T, V> eVar);

    public static <T> Optional<T> fromNullable(T t) {
        return t == null ? absent() : new Present(t);
    }

    public static <T> Optional<T> of(T t) {
        return new Present(l.m(t));
    }

    public static <T> Optional<T> absent() {
        return Absent.withType();
    }

    public static <T> Iterable<T> presentInstances(Iterable<? extends Optional<? extends T>> iterable) {
        l.m(iterable);
        return new a(iterable);
    }
}
