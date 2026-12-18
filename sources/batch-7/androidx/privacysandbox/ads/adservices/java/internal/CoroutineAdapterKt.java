package androidx.privacysandbox.ads.adservices.java.internal;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import hi.m0;
import ih.s;
import java.util.concurrent.CancellationException;
import o5.i;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: CoroutineAdapter.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CoroutineAdapterKt {
    public static final <T> i<T> asListenableFuture(m0<? extends T> m0Var, Object obj) {
        p.g(m0Var, "<this>");
        i<T> future = CallbackToFutureAdapter.getFuture(new a(m0Var, obj));
        p.f(future, "getFuture { completer ->…        }\n    }\n    tag\n}");
        return future;
    }

    public static /* synthetic */ i asListenableFuture$default(m0 m0Var, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = "Deferred.asListenableFuture";
        }
        return asListenableFuture(m0Var, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object asListenableFuture$lambda$0(final m0 m0Var, Object obj, final CallbackToFutureAdapter.Completer completer) {
        p.g(m0Var, "$this_asListenableFuture");
        p.g(completer, "completer");
        m0Var.s(new l<Throwable, s>() { // from class: androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt$asListenableFuture$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((Throwable) obj2);
                return s.a;
            }

            public final void invoke(Throwable th) {
                if (th == null) {
                    completer.set(m0Var.h());
                } else if (th instanceof CancellationException) {
                    completer.setCancelled();
                } else {
                    completer.setException(th);
                }
            }
        });
        return obj;
    }
}
