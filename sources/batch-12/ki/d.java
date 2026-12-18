package ki;

import hi.i0;
import hi.m1;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt__ChannelsKt;
import kotlinx.coroutines.flow.FlowKt__CollectKt;
import kotlinx.coroutines.flow.FlowKt__DelayKt;
import kotlinx.coroutines.flow.FlowKt__DistinctKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt;
import kotlinx.coroutines.flow.FlowKt__LimitKt;
import kotlinx.coroutines.flow.FlowKt__MergeKt;
import kotlinx.coroutines.flow.FlowKt__ReduceKt;
import kotlinx.coroutines.flow.FlowKt__ShareKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d {
    public static final <T> b<T> A(b<? extends T> bVar, vh.p<? super c<? super T>, ? super mh.c<? super ih.s>, ? extends Object> pVar) {
        return FlowKt__EmittersKt.e(bVar, pVar);
    }

    public static final <T> l<T> B(l<? extends T> lVar, vh.p<? super c<? super T>, ? super mh.c<? super ih.s>, ? extends Object> pVar) {
        return FlowKt__ShareKt.e(lVar, pVar);
    }

    public static final <T> l<T> C(b<? extends T> bVar, i0 i0Var, kotlinx.coroutines.flow.a aVar, int i) {
        return FlowKt__ShareKt.f(bVar, i0Var, aVar, i);
    }

    public static final <T> Object D(b<? extends T> bVar, mh.c<? super T> cVar) {
        return FlowKt__ReduceKt.c(bVar, cVar);
    }

    public static final <T> b<T> E(b<? extends T> bVar, int i) {
        return FlowKt__LimitKt.d(bVar, i);
    }

    public static final <T, R> b<R> F(b<? extends T> bVar, vh.q<? super c<? super R>, ? super T, ? super mh.c<? super ih.s>, ? extends Object> qVar) {
        return FlowKt__MergeKt.b(bVar, qVar);
    }

    public static final <T, R> b<R> G(b<? extends T> bVar, vh.q<? super c<? super R>, ? super T, ? super mh.c<? super Boolean>, ? extends Object> qVar) {
        return FlowKt__LimitKt.e(bVar, qVar);
    }

    public static final <T> l<T> a(g<T> gVar) {
        return FlowKt__ShareKt.a(gVar);
    }

    public static final <T> q<T> b(h<T> hVar) {
        return FlowKt__ShareKt.b(hVar);
    }

    public static final <T> b<T> c(b<? extends T> bVar, int i, BufferOverflow bufferOverflow) {
        return f.a(bVar, i, bufferOverflow);
    }

    public static final <T> b<T> e(vh.p<? super ji.j<? super T>, ? super mh.c<? super ih.s>, ? extends Object> pVar) {
        return e.a(pVar);
    }

    public static final <T> b<T> f(b<? extends T> bVar, vh.q<? super c<? super T>, ? super Throwable, ? super mh.c<? super ih.s>, ? extends Object> qVar) {
        return FlowKt__ErrorsKt.a(bVar, qVar);
    }

    public static final <T> Object g(b<? extends T> bVar, c<? super T> cVar, mh.c<? super Throwable> cVar2) {
        return FlowKt__ErrorsKt.b(bVar, cVar, cVar2);
    }

    public static final <T> b<T> h(vh.p<? super ji.j<? super T>, ? super mh.c<? super ih.s>, ? extends Object> pVar) {
        return e.b(pVar);
    }

    public static final Object i(b<?> bVar, mh.c<? super ih.s> cVar) {
        return FlowKt__CollectKt.a(bVar, cVar);
    }

    public static final <T> Object j(b<? extends T> bVar, vh.p<? super T, ? super mh.c<? super ih.s>, ? extends Object> pVar, mh.c<? super ih.s> cVar) {
        return FlowKt__CollectKt.b(bVar, pVar, cVar);
    }

    public static final <T> b<T> k(b<? extends T> bVar, long j2) {
        return FlowKt__DelayKt.a(bVar, j2);
    }

    public static final <T> b<T> l(b<? extends T> bVar) {
        return FlowKt__DistinctKt.a(bVar);
    }

    public static final <T> b<T> m(b<? extends T> bVar, vh.p<? super T, ? super mh.c<? super Boolean>, ? extends Object> pVar) {
        return FlowKt__LimitKt.b(bVar, pVar);
    }

    public static final <T> Object n(c<? super T> cVar, ji.l<? extends T> lVar, mh.c<? super ih.s> cVar2) {
        return FlowKt__ChannelsKt.b(cVar, lVar, cVar2);
    }

    public static final <T> Object o(c<? super T> cVar, b<? extends T> bVar, mh.c<? super ih.s> cVar2) {
        return FlowKt__CollectKt.c(cVar, bVar, cVar2);
    }

    public static final void p(c<?> cVar) {
        FlowKt__EmittersKt.b(cVar);
    }

    public static final <T> b<T> q(b<? extends T> bVar) {
        return FlowKt__TransformKt.a(bVar);
    }

    public static final <T> Object r(b<? extends T> bVar, mh.c<? super T> cVar) {
        return FlowKt__ReduceKt.a(bVar, cVar);
    }

    public static final <T> Object s(b<? extends T> bVar, vh.p<? super T, ? super mh.c<? super Boolean>, ? extends Object> pVar, mh.c<? super T> cVar) {
        return FlowKt__ReduceKt.b(bVar, pVar, cVar);
    }

    public static final <T> b<T> t(vh.p<? super c<? super T>, ? super mh.c<? super ih.s>, ? extends Object> pVar) {
        return e.c(pVar);
    }

    public static final <T1, T2, R> b<R> u(b<? extends T1> bVar, b<? extends T2> bVar2, vh.q<? super T1, ? super T2, ? super mh.c<? super R>, ? extends Object> qVar) {
        return FlowKt__ZipKt.b(bVar, bVar2, qVar);
    }

    public static final <T> b<T> v(T t) {
        return e.d(t);
    }

    public static final <T> m1 w(b<? extends T> bVar, i0 i0Var) {
        return FlowKt__CollectKt.d(bVar, i0Var);
    }

    public static final <T, R> b<R> x(b<? extends T> bVar, vh.p<? super T, ? super mh.c<? super R>, ? extends Object> pVar) {
        return FlowKt__MergeKt.a(bVar, pVar);
    }

    public static final <T> b<T> y(b<? extends T> bVar, vh.q<? super c<? super T>, ? super Throwable, ? super mh.c<? super ih.s>, ? extends Object> qVar) {
        return FlowKt__EmittersKt.d(bVar, qVar);
    }

    public static final <T> b<T> z(b<? extends T> bVar, vh.p<? super T, ? super mh.c<? super ih.s>, ? extends Object> pVar) {
        return FlowKt__TransformKt.b(bVar, pVar);
    }
}
