package io.reactivex.internal.functions;

import io.reactivex.exceptions.OnErrorNotImplementedException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class Functions {
    public static final lg.o<Object, Object> a = new u();
    public static final Runnable b = new q();
    public static final lg.a c = new n();
    public static final lg.g<Object> d = new o();
    public static final lg.g<Throwable> e = new s();
    public static final lg.g<Throwable> f = new d0();
    public static final lg.p g = new p();
    public static final lg.q<Object> h = new i0();
    public static final lg.q<Object> i = new t();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Callable<Object> f16j = new c0();
    public static final Comparator<Object> k = new y();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final lg.g<mm.c> f17l = new x();

    public enum HashSetCallable implements Callable<Set<Object>> {
        INSTANCE;

        @Override // java.util.concurrent.Callable
        public Set<Object> call() throws Exception {
            return new HashSet();
        }
    }

    public enum NaturalComparator implements Comparator<Object> {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    public static final class a<T> implements lg.g<T> {
        public final lg.a a;

        public void accept(T t) throws Exception {
            this.a.run();
        }

        public a(lg.a aVar) {
            this.a = aVar;
        }
    }

    public static final class a0<T> implements lg.g<Throwable> {
        public final lg.g<? super fg.j<T>> a;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void accept(Throwable th) throws Exception {
            this.a.accept(fg.j.b(th));
        }

        public a0(lg.g<? super fg.j<T>> gVar) {
            this.a = gVar;
        }
    }

    public static final class b0<T> implements lg.g<T> {
        public final lg.g<? super fg.j<T>> a;

        public void accept(T t) throws Exception {
            this.a.accept(fg.j.c(t));
        }

        public b0(lg.g<? super fg.j<T>> gVar) {
            this.a = gVar;
        }
    }

    public static final class c0 implements Callable<Object> {
        @Override // java.util.concurrent.Callable
        public Object call() {
            return null;
        }
    }

    public static final class d0 implements lg.g<Throwable> {
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void accept(Throwable th) {
            bh.a.s(new OnErrorNotImplementedException(th));
        }
    }

    public static final class e0<T> implements lg.o<T, dh.b<T>> {
        public final TimeUnit a;
        public final fg.s b;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public dh.b<T> apply(T t) throws Exception {
            return new dh.b<>(t, this.b.b(this.a), this.a);
        }

        public e0(TimeUnit timeUnit, fg.s sVar) {
            this.a = timeUnit;
            this.b = sVar;
        }
    }

    public static final class f0<K, T> implements lg.b<Map<K, T>, T> {
        public final lg.o<? super T, ? extends K> a;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void accept(Map<K, T> map, T t) throws Exception {
            map.put(this.a.apply(t), t);
        }

        public f0(lg.o<? super T, ? extends K> oVar) {
            this.a = oVar;
        }
    }

    public static final class g0<K, V, T> implements lg.b<Map<K, V>, T> {
        public final lg.o<? super T, ? extends V> a;
        public final lg.o<? super T, ? extends K> b;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void accept(Map<K, V> map, T t) throws Exception {
            map.put(this.b.apply(t), this.a.apply(t));
        }

        public g0(lg.o<? super T, ? extends V> oVar, lg.o<? super T, ? extends K> oVar2) {
            this.a = oVar;
            this.b = oVar2;
        }
    }

    public static final class h0<K, V, T> implements lg.b<Map<K, Collection<V>>, T> {
        public final lg.o<? super K, ? extends Collection<? super V>> a;
        public final lg.o<? super T, ? extends V> b;
        public final lg.o<? super T, ? extends K> c;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void accept(Map<K, Collection<V>> map, T t) throws Exception {
            Object objApply = this.c.apply(t);
            Collection collection = (Collection) map.get(objApply);
            if (collection == null) {
                collection = (Collection) this.a.apply(objApply);
                map.put(objApply, collection);
            }
            collection.add(this.b.apply(t));
        }

        public h0(lg.o<? super K, ? extends Collection<? super V>> oVar, lg.o<? super T, ? extends V> oVar2, lg.o<? super T, ? extends K> oVar3) {
            this.a = oVar;
            this.b = oVar2;
            this.c = oVar3;
        }
    }

    public static final class i0 implements lg.q<Object> {
        public boolean test(Object obj) {
            return true;
        }
    }

    public static final class j<T> implements Callable<List<T>> {
        public final int a;

        @Override // java.util.concurrent.Callable
        public List<T> call() throws Exception {
            return new ArrayList(this.a);
        }

        public j(int i) {
            this.a = i;
        }
    }

    public static final class k<T> implements lg.q<T> {
        public final lg.e a;

        public boolean test(T t) throws Exception {
            return !this.a.a();
        }

        public k(lg.e eVar) {
            this.a = eVar;
        }
    }

    public static final class l<T, U> implements lg.o<T, U> {
        public final Class<U> a;

        public U apply(T t) throws Exception {
            return this.a.cast(t);
        }

        public l(Class<U> cls) {
            this.a = cls;
        }
    }

    public static final class m<T, U> implements lg.q<T> {
        public final Class<U> a;

        public boolean test(T t) throws Exception {
            return this.a.isInstance(t);
        }

        public m(Class<U> cls) {
            this.a = cls;
        }
    }

    public static final class n implements lg.a {
        public void run() {
        }

        public String toString() {
            return "EmptyAction";
        }
    }

    public static final class o implements lg.g<Object> {
        public void accept(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }
    }

    public static final class p implements lg.p {
    }

    public static final class q implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
        }

        public String toString() {
            return "EmptyRunnable";
        }
    }

    public static final class r<T> implements lg.q<T> {
        public final T a;

        public boolean test(T t) throws Exception {
            return ng.a.c(t, this.a);
        }

        public r(T t) {
            this.a = t;
        }
    }

    public static final class t implements lg.q<Object> {
        public boolean test(Object obj) {
            return false;
        }
    }

    public static final class u implements lg.o<Object, Object> {
        public Object apply(Object obj) {
            return obj;
        }

        public String toString() {
            return "IdentityFunction";
        }
    }

    public static final class v<T, U> implements Callable<U>, lg.o<T, U> {
        public final U a;

        public U apply(T t) throws Exception {
            return this.a;
        }

        @Override // java.util.concurrent.Callable
        public U call() throws Exception {
            return this.a;
        }

        public v(U u) {
            this.a = u;
        }
    }

    public static final class w<T> implements lg.o<List<T>, List<T>> {
        public final Comparator<? super T> a;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public List<T> apply(List<T> list) {
            Collections.sort(list, this.a);
            return list;
        }

        public w(Comparator<? super T> comparator) {
            this.a = comparator;
        }
    }

    public static final class y implements Comparator<Object> {
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    public static final class z<T> implements lg.a {
        public final lg.g<? super fg.j<T>> a;

        public void run() throws Exception {
            this.a.accept(fg.j.a());
        }

        public z(lg.g<? super fg.j<T>> gVar) {
            this.a = gVar;
        }
    }

    public static final class b<T1, T2, R> implements lg.o<Object[], R> {
        public final lg.c<? super T1, ? super T2, ? extends R> a;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 2) {
                return (R) this.a.apply(objArr[0], objArr[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
        }

        public b(lg.c<? super T1, ? super T2, ? extends R> cVar) {
            this.a = cVar;
        }
    }

    public static final class c<T1, T2, T3, R> implements lg.o<Object[], R> {
        public final lg.h<T1, T2, T3, R> a;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 3) {
                return (R) this.a.a(objArr[0], objArr[1], objArr[2]);
            }
            throw new IllegalArgumentException("Array of size 3 expected but got " + objArr.length);
        }

        public c(lg.h<T1, T2, T3, R> hVar) {
            this.a = hVar;
        }
    }

    public static final class d<T1, T2, T3, T4, R> implements lg.o<Object[], R> {
        public final lg.i<T1, T2, T3, T4, R> a;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 4) {
                return (R) this.a.a(objArr[0], objArr[1], objArr[2], objArr[3]);
            }
            throw new IllegalArgumentException("Array of size 4 expected but got " + objArr.length);
        }

        public d(lg.i<T1, T2, T3, T4, R> iVar) {
            this.a = iVar;
        }
    }

    public static final class e<T1, T2, T3, T4, T5, R> implements lg.o<Object[], R> {
        public final lg.j<T1, T2, T3, T4, T5, R> a;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 5) {
                return (R) this.a.a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
            }
            throw new IllegalArgumentException("Array of size 5 expected but got " + objArr.length);
        }

        public e(lg.j<T1, T2, T3, T4, T5, R> jVar) {
            this.a = jVar;
        }
    }

    public static final class f<T1, T2, T3, T4, T5, T6, R> implements lg.o<Object[], R> {
        public final lg.k<T1, T2, T3, T4, T5, T6, R> a;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 6) {
                return (R) this.a.a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]);
            }
            throw new IllegalArgumentException("Array of size 6 expected but got " + objArr.length);
        }

        public f(lg.k<T1, T2, T3, T4, T5, T6, R> kVar) {
            this.a = kVar;
        }
    }

    public static final class g<T1, T2, T3, T4, T5, T6, T7, R> implements lg.o<Object[], R> {
        public final lg.l<T1, T2, T3, T4, T5, T6, T7, R> a;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 7) {
                return (R) this.a.a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6]);
            }
            throw new IllegalArgumentException("Array of size 7 expected but got " + objArr.length);
        }

        public g(lg.l<T1, T2, T3, T4, T5, T6, T7, R> lVar) {
            this.a = lVar;
        }
    }

    public static final class h<T1, T2, T3, T4, T5, T6, T7, T8, R> implements lg.o<Object[], R> {
        public final lg.m<T1, T2, T3, T4, T5, T6, T7, T8, R> a;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 8) {
                return (R) this.a.a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7]);
            }
            throw new IllegalArgumentException("Array of size 8 expected but got " + objArr.length);
        }

        public h(lg.m<T1, T2, T3, T4, T5, T6, T7, T8, R> mVar) {
            this.a = mVar;
        }
    }

    public static final class i<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> implements lg.o<Object[], R> {
        public final lg.n<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> a;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 9) {
                return (R) this.a.a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7], objArr[8]);
            }
            throw new IllegalArgumentException("Array of size 9 expected but got " + objArr.length);
        }

        public i(lg.n<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> nVar) {
            this.a = nVar;
        }
    }

    public static final class s implements lg.g<Throwable> {
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void accept(Throwable th) {
            bh.a.s(th);
        }
    }

    public static <T1, T2, T3, T4, T5, T6, T7, R> lg.o<Object[], R> A(lg.l<T1, T2, T3, T4, T5, T6, T7, R> lVar) {
        ng.a.e(lVar, "f is null");
        return new g(lVar);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> lg.o<Object[], R> B(lg.m<T1, T2, T3, T4, T5, T6, T7, T8, R> mVar) {
        ng.a.e(mVar, "f is null");
        return new h(mVar);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> lg.o<Object[], R> C(lg.n<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> nVar) {
        ng.a.e(nVar, "f is null");
        return new i(nVar);
    }

    public static <T, K> lg.b<Map<K, T>, T> D(lg.o<? super T, ? extends K> oVar) {
        return new f0(oVar);
    }

    public static <T, K, V> lg.b<Map<K, V>, T> E(lg.o<? super T, ? extends K> oVar, lg.o<? super T, ? extends V> oVar2) {
        return new g0(oVar2, oVar);
    }

    public static <T, K, V> lg.b<Map<K, Collection<V>>, T> F(lg.o<? super T, ? extends K> oVar, lg.o<? super T, ? extends V> oVar2, lg.o<? super K, ? extends Collection<? super V>> oVar3) {
        return new h0(oVar3, oVar2, oVar);
    }

    public static <T> lg.g<T> a(lg.a aVar) {
        return new a(aVar);
    }

    public static <T> lg.q<T> b() {
        return (lg.q<T>) i;
    }

    public static <T> lg.q<T> c() {
        return (lg.q<T>) h;
    }

    public static <T, U> lg.o<T, U> d(Class<U> cls) {
        return new l(cls);
    }

    public static <T> Callable<List<T>> e(int i2) {
        return new j(i2);
    }

    public static <T> Callable<Set<T>> f() {
        return HashSetCallable.INSTANCE;
    }

    public static <T> lg.g<T> g() {
        return (lg.g<T>) d;
    }

    public static <T> lg.q<T> h(T t2) {
        return new r(t2);
    }

    public static <T> lg.o<T, T> i() {
        return (lg.o<T, T>) a;
    }

    public static <T, U> lg.q<T> j(Class<U> cls) {
        return new m(cls);
    }

    public static <T> Callable<T> k(T t2) {
        return new v(t2);
    }

    public static <T, U> lg.o<T, U> l(U u2) {
        return new v(u2);
    }

    public static <T> lg.o<List<T>, List<T>> m(Comparator<? super T> comparator) {
        return new w(comparator);
    }

    public static <T> Comparator<T> n() {
        return NaturalComparator.INSTANCE;
    }

    public static <T> Comparator<T> o() {
        return (Comparator<T>) k;
    }

    public static <T> lg.a p(lg.g<? super fg.j<T>> gVar) {
        return new z(gVar);
    }

    public static <T> lg.g<Throwable> q(lg.g<? super fg.j<T>> gVar) {
        return new a0(gVar);
    }

    public static <T> lg.g<T> r(lg.g<? super fg.j<T>> gVar) {
        return new b0(gVar);
    }

    public static <T> Callable<T> s() {
        return (Callable<T>) f16j;
    }

    public static <T> lg.q<T> t(lg.e eVar) {
        return new k(eVar);
    }

    public static <T> lg.o<T, dh.b<T>> u(TimeUnit timeUnit, fg.s sVar) {
        return new e0(timeUnit, sVar);
    }

    public static <T1, T2, R> lg.o<Object[], R> v(lg.c<? super T1, ? super T2, ? extends R> cVar) {
        ng.a.e(cVar, "f is null");
        return new b(cVar);
    }

    public static <T1, T2, T3, R> lg.o<Object[], R> w(lg.h<T1, T2, T3, R> hVar) {
        ng.a.e(hVar, "f is null");
        return new c(hVar);
    }

    public static <T1, T2, T3, T4, R> lg.o<Object[], R> x(lg.i<T1, T2, T3, T4, R> iVar) {
        ng.a.e(iVar, "f is null");
        return new d(iVar);
    }

    public static <T1, T2, T3, T4, T5, R> lg.o<Object[], R> y(lg.j<T1, T2, T3, T4, T5, R> jVar) {
        ng.a.e(jVar, "f is null");
        return new e(jVar);
    }

    public static <T1, T2, T3, T4, T5, T6, R> lg.o<Object[], R> z(lg.k<T1, T2, T3, T4, T5, T6, R> kVar) {
        ng.a.e(kVar, "f is null");
        return new f(kVar);
    }

    public static final class x implements lg.g<mm.c> {
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void accept(mm.c cVar) throws Exception {
            cVar.request(Long.MAX_VALUE);
        }
    }
}
