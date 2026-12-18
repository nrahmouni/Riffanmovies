package ih;

import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import wh.w;

/* JADX INFO: compiled from: DeepRecursive.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c<T, R> extends b<T, R> implements mh.c<R> {
    public vh.q<? super b<?, ?>, Object, ? super mh.c<Object>, ? extends Object> a;
    public Object b;
    public mh.c<Object> c;
    public Object d;

    public void resumeWith(Object obj) {
        this.c = null;
        this.d = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(vh.q<? super b<T, R>, ? super T, ? super mh.c<? super R>, ? extends Object> qVar, T t) {
        super(null);
        wh.p.g(qVar, "block");
        this.a = qVar;
        this.b = t;
        wh.p.e(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.c = this;
        this.d = kotlin.a.a();
    }

    @Override // ih.b
    public Object a(T t, mh.c<? super R> cVar) {
        wh.p.e(cVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.c = cVar;
        this.b = t;
        Object objF = nh.a.f();
        if (objF == nh.a.f()) {
            oh.f.c(cVar);
        }
        return objF;
    }

    public final R b() {
        while (true) {
            R r = (R) this.d;
            mh.c<Object> cVar = this.c;
            if (cVar == null) {
                kotlin.c.b(r);
                return r;
            }
            if (Result.equals-impl0(kotlin.a.a(), r)) {
                try {
                    vh.q<? super b<?, ?>, Object, ? super mh.c<Object>, ? extends Object> qVar = this.a;
                    Object obj = this.b;
                    Object objE = !(qVar instanceof BaseContinuationImpl) ? IntrinsicsKt__IntrinsicsJvmKt.e(qVar, this, obj, cVar) : ((vh.q) w.d(qVar, 3)).invoke(this, obj, cVar);
                    if (objE != nh.a.f()) {
                        cVar.resumeWith(Result.constructor-impl(objE));
                    }
                } catch (Throwable th) {
                    Result.a aVar = Result.Companion;
                    cVar.resumeWith(Result.constructor-impl(kotlin.c.a(th)));
                }
            } else {
                this.d = kotlin.a.a();
                cVar.resumeWith(r);
            }
        }
    }

    public kotlin.coroutines.d getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }
}
