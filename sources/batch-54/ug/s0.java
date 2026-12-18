package ug;

import io.reactivex.internal.functions.Functions;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ObservableInternalHelper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class s0 {

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    public static final class a<T> implements Callable<zg.a<T>> {
        public final fg.k<T> a;
        public final int b;

        @Override // java.util.concurrent.Callable
        public zg.a<T> call() {
            return this.a.replay(this.b);
        }

        public a(fg.k<T> kVar, int i) {
            this.a = kVar;
            this.b = i;
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    public static final class b<T> implements Callable<zg.a<T>> {
        public final fg.k<T> a;
        public final int b;
        public final long c;
        public final TimeUnit d;
        public final fg.s e;

        @Override // java.util.concurrent.Callable
        public zg.a<T> call() {
            return this.a.replay(this.b, this.c, this.d, this.e);
        }

        public b(fg.k<T> kVar, int i, long j4, TimeUnit timeUnit, fg.s sVar) {
            this.a = kVar;
            this.b = i;
            this.c = j4;
            this.d = timeUnit;
            this.e = sVar;
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    public static final class c<T, U> implements lg.o<T, fg.p<U>> {
        public final lg.o<? super T, ? extends Iterable<? extends U>> a;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public fg.p<U> apply(T t) throws Exception {
            return new l0((Iterable) ng.a.e(this.a.apply(t), "The mapper returned a null Iterable"));
        }

        public c(lg.o<? super T, ? extends Iterable<? extends U>> oVar) {
            this.a = oVar;
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    public static final class d<U, R, T> implements lg.o<U, R> {
        public final lg.c<? super T, ? super U, ? extends R> a;
        public final T b;

        public R apply(U u) throws Exception {
            return (R) this.a.apply(this.b, u);
        }

        public d(lg.c<? super T, ? super U, ? extends R> cVar, T t) {
            this.a = cVar;
            this.b = t;
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    public static final class e<T, R, U> implements lg.o<T, fg.p<R>> {
        public final lg.c<? super T, ? super U, ? extends R> a;
        public final lg.o<? super T, ? extends fg.p<? extends U>> b;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public fg.p<R> apply(T t) throws Exception {
            return new w0((fg.p) ng.a.e(this.b.apply(t), "The mapper returned a null ObservableSource"), new d(this.a, t));
        }

        public e(lg.c<? super T, ? super U, ? extends R> cVar, lg.o<? super T, ? extends fg.p<? extends U>> oVar) {
            this.a = cVar;
            this.b = oVar;
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    public static final class f<T, U> implements lg.o<T, fg.p<T>> {
        public final lg.o<? super T, ? extends fg.p<U>> a;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public fg.p<T> apply(T t) throws Exception {
            return new o1((fg.p) ng.a.e(this.a.apply(t), "The itemDelay returned a null ObservableSource"), 1L).map(Functions.l(t)).defaultIfEmpty(t);
        }

        public f(lg.o<? super T, ? extends fg.p<U>> oVar) {
            this.a = oVar;
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    public static final class g<T> implements lg.a {
        public final fg.r<T> a;

        public void run() throws Exception {
            this.a.onComplete();
        }

        public g(fg.r<T> rVar) {
            this.a = rVar;
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    public static final class h<T> implements lg.g<Throwable> {
        public final fg.r<T> a;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void accept(Throwable th) throws Exception {
            this.a.onError(th);
        }

        public h(fg.r<T> rVar) {
            this.a = rVar;
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    public static final class i<T> implements lg.g<T> {
        public final fg.r<T> a;

        public void accept(T t) throws Exception {
            this.a.onNext(t);
        }

        public i(fg.r<T> rVar) {
            this.a = rVar;
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    public static final class j<T> implements Callable<zg.a<T>> {
        public final fg.k<T> a;

        @Override // java.util.concurrent.Callable
        public zg.a<T> call() {
            return this.a.replay();
        }

        public j(fg.k<T> kVar) {
            this.a = kVar;
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    public static final class k<T, R> implements lg.o<fg.k<T>, fg.p<R>> {
        public final lg.o<? super fg.k<T>, ? extends fg.p<R>> a;
        public final fg.s b;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public fg.p<R> apply(fg.k<T> kVar) throws Exception {
            return fg.k.wrap((fg.p) ng.a.e(this.a.apply(kVar), "The selector returned a null ObservableSource")).observeOn(this.b);
        }

        public k(lg.o<? super fg.k<T>, ? extends fg.p<R>> oVar, fg.s sVar) {
            this.a = oVar;
            this.b = sVar;
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    public static final class l<T, S> implements lg.c<S, fg.d<T>, S> {
        public final lg.b<S, fg.d<T>> a;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public S apply(S s, fg.d<T> dVar) throws Exception {
            this.a.accept(s, dVar);
            return s;
        }

        public l(lg.b<S, fg.d<T>> bVar) {
            this.a = bVar;
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    public static final class m<T, S> implements lg.c<S, fg.d<T>, S> {
        public final lg.g<fg.d<T>> a;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public S apply(S s, fg.d<T> dVar) throws Exception {
            this.a.accept(dVar);
            return s;
        }

        public m(lg.g<fg.d<T>> gVar) {
            this.a = gVar;
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    public static final class n<T> implements Callable<zg.a<T>> {
        public final fg.k<T> a;
        public final long b;
        public final TimeUnit c;
        public final fg.s d;

        @Override // java.util.concurrent.Callable
        public zg.a<T> call() {
            return this.a.replay(this.b, this.c, this.d);
        }

        public n(fg.k<T> kVar, long j4, TimeUnit timeUnit, fg.s sVar) {
            this.a = kVar;
            this.b = j4;
            this.c = timeUnit;
            this.d = sVar;
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    public static final class o<T, R> implements lg.o<List<fg.p<? extends T>>, fg.p<? extends R>> {
        public final lg.o<? super Object[], ? extends R> a;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public fg.p<? extends R> apply(List<fg.p<? extends T>> list) {
            return fg.k.zipIterable(list, this.a, false, fg.k.bufferSize());
        }

        public o(lg.o<? super Object[], ? extends R> oVar) {
            this.a = oVar;
        }
    }

    public static <T, U> lg.o<T, fg.p<U>> a(lg.o<? super T, ? extends Iterable<? extends U>> oVar) {
        return new c(oVar);
    }

    public static <T, U, R> lg.o<T, fg.p<R>> b(lg.o<? super T, ? extends fg.p<? extends U>> oVar, lg.c<? super T, ? super U, ? extends R> cVar) {
        return new e(cVar, oVar);
    }

    public static <T, U> lg.o<T, fg.p<T>> c(lg.o<? super T, ? extends fg.p<U>> oVar) {
        return new f(oVar);
    }

    public static <T> lg.a d(fg.r<T> rVar) {
        return new g(rVar);
    }

    public static <T> lg.g<Throwable> e(fg.r<T> rVar) {
        return new h(rVar);
    }

    public static <T> lg.g<T> f(fg.r<T> rVar) {
        return new i(rVar);
    }

    public static <T> Callable<zg.a<T>> g(fg.k<T> kVar) {
        return new j(kVar);
    }

    public static <T> Callable<zg.a<T>> h(fg.k<T> kVar, int i2) {
        return new a(kVar, i2);
    }

    public static <T> Callable<zg.a<T>> i(fg.k<T> kVar, int i2, long j4, TimeUnit timeUnit, fg.s sVar) {
        return new b(kVar, i2, j4, timeUnit, sVar);
    }

    public static <T> Callable<zg.a<T>> j(fg.k<T> kVar, long j4, TimeUnit timeUnit, fg.s sVar) {
        return new n(kVar, j4, timeUnit, sVar);
    }

    public static <T, R> lg.o<fg.k<T>, fg.p<R>> k(lg.o<? super fg.k<T>, ? extends fg.p<R>> oVar, fg.s sVar) {
        return new k(oVar, sVar);
    }

    public static <T, S> lg.c<S, fg.d<T>, S> l(lg.b<S, fg.d<T>> bVar) {
        return new l(bVar);
    }

    public static <T, S> lg.c<S, fg.d<T>, S> m(lg.g<fg.d<T>> gVar) {
        return new m(gVar);
    }

    public static <T, R> lg.o<List<fg.p<? extends T>>, fg.p<? extends R>> n(lg.o<? super Object[], ? extends R> oVar) {
        return new o(oVar);
    }
}
