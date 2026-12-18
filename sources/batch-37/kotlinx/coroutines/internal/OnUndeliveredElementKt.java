package kotlinx.coroutines.internal;

import hi.h0;
import ih.s;
import kotlin.coroutines.d;
import vh.l;

/* JADX INFO: compiled from: OnUndeliveredElement.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class OnUndeliveredElementKt {
    public static final <E> void b(l<? super E, s> lVar, E e, d dVar) {
        UndeliveredElementException undeliveredElementExceptionC = c(lVar, e, null);
        if (undeliveredElementExceptionC != null) {
            h0.a(dVar, undeliveredElementExceptionC);
        }
    }

    public static final <E> l<Throwable, s> a(final l<? super E, s> lVar, final E e, final d dVar) {
        return new l<Throwable, s>() { // from class: kotlinx.coroutines.internal.OnUndeliveredElementKt$bindCancellationFun$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return s.a;
            }

            public final void invoke(Throwable th2) {
                OnUndeliveredElementKt.b(lVar, e, dVar);
            }
        };
    }

    public static /* synthetic */ UndeliveredElementException d(l lVar, Object obj, UndeliveredElementException undeliveredElementException, int i, Object obj2) {
        if ((i & 2) != 0) {
            undeliveredElementException = null;
        }
        return c(lVar, obj, undeliveredElementException);
    }

    public static final <E> UndeliveredElementException c(l<? super E, s> lVar, E e, UndeliveredElementException undeliveredElementException) {
        try {
            lVar.invoke(e);
        } catch (Throwable th2) {
            if (undeliveredElementException != null && undeliveredElementException.getCause() != th2) {
                ih.d.a(undeliveredElementException, th2);
            } else {
                return new UndeliveredElementException("Exception in undelivered element handler for " + e, th2);
            }
        }
        return undeliveredElementException;
    }
}
