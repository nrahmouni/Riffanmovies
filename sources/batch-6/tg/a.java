package tg;

import fg.b;
import fg.c;
import fg.i;
import fg.r;
import fg.v;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.operators.maybe.MaybeToObservable;
import io.reactivex.internal.operators.single.SingleToObservable;
import java.util.concurrent.Callable;
import lg.o;

/* JADX INFO: compiled from: ScalarXMapZHelper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    public static <T> boolean a(Object obj, o<? super T, ? extends c> oVar, b bVar) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) obj).call();
            c cVar = objCall != null ? (c) ng.a.e(oVar.apply(objCall), "The mapper returned a null CompletableSource") : null;
            if (cVar == null) {
                EmptyDisposable.complete(bVar);
            } else {
                cVar.a(bVar);
            }
            return true;
        } catch (Throwable th2) {
            kg.a.b(th2);
            EmptyDisposable.error(th2, bVar);
            return true;
        }
    }

    public static <T, R> boolean b(Object obj, o<? super T, ? extends i<? extends R>> oVar, r<? super R> rVar) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) obj).call();
            i iVar = objCall != null ? (i) ng.a.e(oVar.apply(objCall), "The mapper returned a null MaybeSource") : null;
            if (iVar == null) {
                EmptyDisposable.complete(rVar);
            } else {
                iVar.a(MaybeToObservable.b(rVar));
            }
            return true;
        } catch (Throwable th2) {
            kg.a.b(th2);
            EmptyDisposable.error(th2, rVar);
            return true;
        }
    }

    public static <T, R> boolean c(Object obj, o<? super T, ? extends v<? extends R>> oVar, r<? super R> rVar) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) obj).call();
            v vVar = objCall != null ? (v) ng.a.e(oVar.apply(objCall), "The mapper returned a null SingleSource") : null;
            if (vVar == null) {
                EmptyDisposable.complete(rVar);
            } else {
                vVar.c(SingleToObservable.b(rVar));
            }
            return true;
        } catch (Throwable th2) {
            kg.a.b(th2);
            EmptyDisposable.error(th2, rVar);
            return true;
        }
    }
}
