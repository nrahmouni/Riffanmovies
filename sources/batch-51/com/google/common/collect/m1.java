package com.google.common.collect;

import com.google.common.primitives.Ints;
import java.util.Comparator;

/* JADX INFO: compiled from: ComparisonChain.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class m1 {
    public static final m1 a = new a();
    public static final m1 b = new b(-1);
    public static final m1 c = new b(1);

    /* JADX INFO: compiled from: ComparisonChain.java */
    public class a extends m1 {
        public a() {
            super(null);
        }

        @Override // com.google.common.collect.m1
        public int j() {
            return 0;
        }

        public m1 l(int i) {
            if (i < 0) {
                return m1.b;
            }
            return i > 0 ? m1.c : m1.a;
        }

        @Override // com.google.common.collect.m1
        public m1 d(int i, int i2) {
            return l(Ints.e(i, i2));
        }

        @Override // com.google.common.collect.m1
        public m1 e(long j, long j2) {
            return l(n5.f.a(j, j2));
        }

        @Override // com.google.common.collect.m1
        public m1 f(Comparable<?> comparable, Comparable<?> comparable2) {
            return l(comparable.compareTo(comparable2));
        }

        @Override // com.google.common.collect.m1
        public <T> m1 g(T t, T t2, Comparator<T> comparator) {
            return l(comparator.compare(t, t2));
        }

        @Override // com.google.common.collect.m1
        public m1 h(boolean z, boolean z2) {
            return l(n5.a.a(z, z2));
        }

        @Override // com.google.common.collect.m1
        public m1 i(boolean z, boolean z2) {
            return l(n5.a.a(z2, z));
        }
    }

    /* JADX INFO: compiled from: ComparisonChain.java */
    public static final class b extends m1 {
        public final int d;

        public b(int i) {
            super(null);
            this.d = i;
        }

        @Override // com.google.common.collect.m1
        public m1 d(int i, int i2) {
            return this;
        }

        @Override // com.google.common.collect.m1
        public m1 e(long j, long j2) {
            return this;
        }

        @Override // com.google.common.collect.m1
        public m1 f(Comparable<?> comparable, Comparable<?> comparable2) {
            return this;
        }

        @Override // com.google.common.collect.m1
        public <T> m1 g(T t, T t2, Comparator<T> comparator) {
            return this;
        }

        @Override // com.google.common.collect.m1
        public m1 h(boolean z, boolean z2) {
            return this;
        }

        @Override // com.google.common.collect.m1
        public m1 i(boolean z, boolean z2) {
            return this;
        }

        @Override // com.google.common.collect.m1
        public int j() {
            return this.d;
        }
    }

    public m1() {
    }

    public abstract m1 d(int i, int i2);

    public abstract m1 e(long j, long j2);

    public abstract m1 f(Comparable<?> comparable, Comparable<?> comparable2);

    public abstract <T> m1 g(T t, T t2, Comparator<T> comparator);

    public abstract m1 h(boolean z, boolean z2);

    public abstract m1 i(boolean z, boolean z2);

    public abstract int j();

    public static m1 k() {
        return a;
    }

    public /* synthetic */ m1(a aVar) {
        this();
    }
}
