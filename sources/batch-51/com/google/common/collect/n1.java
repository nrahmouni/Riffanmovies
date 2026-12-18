package com.google.common.collect;

import com.google.common.base.Optional;
import java.util.Iterator;

/* JADX INFO: compiled from: FluentIterable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class n1<E> implements Iterable<E> {
    public final Optional<Iterable<E>> a = Optional.absent();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FluentIterable.java */
    public class a<T> extends n1<T> {
        public final /* synthetic */ Iterable[] b;

        /* JADX INFO: renamed from: com.google.common.collect.n1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FluentIterable.java */
        public class C0000a extends com.google.common.collect.a<Iterator<? extends T>> {
            public C0000a(int i) {
                super(i);
            }

            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public Iterator<? extends T> a(int i) {
                return a.this.b[i].iterator();
            }
        }

        public a(Iterable[] iterableArr) {
            this.b = iterableArr;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.d(new C0000a(this.b.length));
        }
    }

    public static <T> n1<T> c(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        return e(iterable, iterable2);
    }

    public static <T> n1<T> e(Iterable<? extends T>... iterableArr) {
        for (Iterable<? extends T> iterable : iterableArr) {
            k5.l.m(iterable);
        }
        return new a(iterableArr);
    }

    public final Iterable<E> f() {
        return (Iterable) this.a.or(this);
    }

    public String toString() {
        return y1.p(f());
    }
}
