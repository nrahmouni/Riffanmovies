package com.google.common.collect;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class MultimapBuilder<K0, V0> {

    public static final class ArrayListSupplier<V> implements k5.p<List<V>>, Serializable {
        private final int expectedValuesPerKey;

        @Override // k5.p
        public List<V> get() {
            return new ArrayList(this.expectedValuesPerKey);
        }

        public ArrayListSupplier(int i) {
            this.expectedValuesPerKey = j1.b(i, "expectedValuesPerKey");
        }
    }

    public static final class LinkedHashSetSupplier<V> implements k5.p<Set<V>>, Serializable {
        private final int expectedValuesPerKey;

        @Override // k5.p
        public Set<V> get() {
            return h2.e(this.expectedValuesPerKey);
        }

        public LinkedHashSetSupplier(int i) {
            this.expectedValuesPerKey = j1.b(i, "expectedValuesPerKey");
        }
    }

    public class a extends e<Object> {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // com.google.common.collect.MultimapBuilder.e
        public <K, V> Map<K, Collection<V>> c() {
            return h2.c(this.a);
        }
    }

    public class b extends e<Object> {
        public final /* synthetic */ int a;

        public b(int i) {
            this.a = i;
        }

        @Override // com.google.common.collect.MultimapBuilder.e
        public <K, V> Map<K, Collection<V>> c() {
            return h2.d(this.a);
        }
    }

    public class c extends e<K0> {
        public final /* synthetic */ Comparator a;

        public c(Comparator comparator) {
            this.a = comparator;
        }

        @Override // com.google.common.collect.MultimapBuilder.e
        public <K extends K0, V> Map<K, Collection<V>> c() {
            return new TreeMap(this.a);
        }
    }

    public static abstract class d<K0, V0> extends MultimapBuilder<K0, V0> {
        public d() {
            super(null);
        }

        public abstract <K extends K0, V extends V0> z1<K, V> g();
    }

    public static abstract class e<K0> {

        public class a extends d<K0, Object> {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // com.google.common.collect.MultimapBuilder.d
            public <K extends K0, V> z1<K, V> g() {
                return Multimaps.b(e.this.c(), new ArrayListSupplier(this.a));
            }
        }

        public class b extends f<K0, Object> {
            public final /* synthetic */ int a;

            public b(int i) {
                this.a = i;
            }

            @Override // com.google.common.collect.MultimapBuilder.f
            public <K extends K0, V> k2<K, V> g() {
                return Multimaps.c(e.this.c(), new LinkedHashSetSupplier(this.a));
            }
        }

        public d<K0, Object> a() {
            return b(2);
        }

        public abstract <K extends K0, V> Map<K, Collection<V>> c();

        public f<K0, Object> d() {
            return e(2);
        }

        public d<K0, Object> b(int i) {
            j1.b(i, "expectedValuesPerKey");
            return new a(i);
        }

        public f<K0, Object> e(int i) {
            j1.b(i, "expectedValuesPerKey");
            return new b(i);
        }
    }

    public static abstract class f<K0, V0> extends MultimapBuilder<K0, V0> {
        public f() {
            super(null);
        }

        public abstract <K extends K0, V extends V0> k2<K, V> g();
    }

    public MultimapBuilder() {
    }

    public static e<Object> a() {
        return b(8);
    }

    public static e<Object> b(int i) {
        j1.b(i, "expectedKeys");
        return new a(i);
    }

    public static e<Object> c() {
        return d(8);
    }

    public static e<Object> d(int i) {
        j1.b(i, "expectedKeys");
        return new b(i);
    }

    public /* synthetic */ MultimapBuilder(a aVar) {
        this();
    }

    public static e<Comparable> e() {
        return f(Ordering.natural());
    }

    public static <K0> e<K0> f(Comparator<K0> comparator) {
        k5.l.m(comparator);
        return new c(comparator);
    }
}
