package rg;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.ScalarSubscription;
import java.util.concurrent.Callable;
import lg.o;

/* JADX INFO: compiled from: FlowableScalarXMap.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class e {

    /* JADX INFO: compiled from: FlowableScalarXMap.java */
    public static final class a<T, R> extends fg.e<R> {
        public final T b;
        public final o<? super T, ? extends mm.a<? extends R>> c;

        public void n(mm.b<? super R> bVar) {
            try {
                mm.a aVar = (mm.a) ng.a.e(this.c.apply(this.b), "The mapper returned a null Publisher");
                if (!(aVar instanceof Callable)) {
                    aVar.a(bVar);
                    return;
                }
                try {
                    Object objCall = ((Callable) aVar).call();
                    if (objCall == null) {
                        EmptySubscription.complete(bVar);
                    } else {
                        bVar.onSubscribe(new ScalarSubscription(bVar, objCall));
                    }
                } catch (Throwable th) {
                    kg.a.b(th);
                    EmptySubscription.error(th, bVar);
                }
            } catch (Throwable th2) {
                EmptySubscription.error(th2, bVar);
            }
        }

        public a(T t, o<? super T, ? extends mm.a<? extends R>> oVar) {
            this.b = t;
            this.c = oVar;
        }
    }

    public static <T, U> fg.e<U> a(T t, o<? super T, ? extends mm.a<? extends U>> oVar) {
        return bh.a.l(new a(t, oVar));
    }

    public static <T, R> boolean b(mm.a<T> aVar, mm.b<? super R> bVar, o<? super T, ? extends mm.a<? extends R>> oVar) {
        if (!(aVar instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) aVar).call();
            if (objCall == null) {
                EmptySubscription.complete(bVar);
                return true;
            }
            try {
                mm.a aVar2 = (mm.a) ng.a.e(oVar.apply(objCall), "The mapper returned a null Publisher");
                if (aVar2 instanceof Callable) {
                    try {
                        Object objCall2 = ((Callable) aVar2).call();
                        if (objCall2 == null) {
                            EmptySubscription.complete(bVar);
                            return true;
                        }
                        bVar.onSubscribe(new ScalarSubscription(bVar, objCall2));
                    } catch (Throwable th) {
                        kg.a.b(th);
                        EmptySubscription.error(th, bVar);
                        return true;
                    }
                } else {
                    aVar2.a(bVar);
                }
                return true;
            } catch (Throwable th2) {
                kg.a.b(th2);
                EmptySubscription.error(th2, bVar);
                return true;
            }
        } catch (Throwable th3) {
            kg.a.b(th3);
            EmptySubscription.error(th3, bVar);
            return true;
        }
    }
}
