package kotlinx.coroutines;

import hi.i0;
import hi.l2;
import hi.m1;
import hi.o0;
import hi.p0;
import hi.p1;
import kotlin.jvm.internal.Ref;
import kotlin.time.DurationUnit;
import mi.z;
import vh.p;

/* JADX INFO: compiled from: Timeout.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class TimeoutKt {
    /* JADX WARN: Code duplicated, block: B:9:0x0018 */
    /* JADX WARN: Instruction removed from duplicated block: B:9:0x0018, please report this as an issue */
    public static final TimeoutCancellationException a(long j2, d dVar, m1 m1Var) {
        String strN;
        p0 p0Var = dVar instanceof p0 ? (p0) dVar : null;
        if (p0Var != null) {
            gi.b.a aVar = gi.b.b;
            strN = p0Var.n(gi.d.t(j2, DurationUnit.MILLISECONDS));
            if (strN == null) {
                strN = "Timed out waiting for " + j2 + " ms";
            }
        } else {
            strN = "Timed out waiting for " + j2 + " ms";
        }
        return new TimeoutCancellationException(strN, m1Var);
    }

    public static final <U, T extends U> Object b(l2<U, ? super T> l2Var, p<? super i0, ? super mh.c<? super T>, ? extends Object> pVar) {
        p1.f(l2Var, o0.c(((z) l2Var).d.getContext()).o(l2Var.e, l2Var, l2Var.getContext()));
        return ni.b.d(l2Var, l2Var, pVar);
    }

    public static final <T> Object c(long j2, p<? super i0, ? super mh.c<? super T>, ? extends Object> pVar, mh.c<? super T> cVar) {
        if (j2 <= 0) {
            throw new TimeoutCancellationException("Timed out immediately");
        }
        Object objB = b(new l2(j2, cVar), pVar);
        if (objB == nh.a.f()) {
            oh.f.c(cVar);
        }
        return objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final <T> Object d(long j2, p<? super i0, ? super mh.c<? super T>, ? extends Object> pVar, mh.c<? super T> cVar) {
        TimeoutKt$withTimeoutOrNull$1 timeoutKt$withTimeoutOrNull$1;
        TimeoutCancellationException e;
        Ref.ObjectRef objectRef;
        if (cVar instanceof TimeoutKt$withTimeoutOrNull$1) {
            timeoutKt$withTimeoutOrNull$1 = (TimeoutKt$withTimeoutOrNull$1) cVar;
            int i = timeoutKt$withTimeoutOrNull$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timeoutKt$withTimeoutOrNull$1.label = i - Integer.MIN_VALUE;
            } else {
                timeoutKt$withTimeoutOrNull$1 = new TimeoutKt$withTimeoutOrNull$1(cVar);
            }
        } else {
            timeoutKt$withTimeoutOrNull$1 = new TimeoutKt$withTimeoutOrNull$1(cVar);
        }
        Object obj = timeoutKt$withTimeoutOrNull$1.result;
        Object objF = nh.a.f();
        int i2 = timeoutKt$withTimeoutOrNull$1.label;
        if (i2 == 0) {
            kotlin.c.b(obj);
            if (j2 <= 0) {
                return null;
            }
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                timeoutKt$withTimeoutOrNull$1.L$0 = pVar;
                timeoutKt$withTimeoutOrNull$1.L$1 = objectRef2;
                timeoutKt$withTimeoutOrNull$1.J$0 = j2;
                timeoutKt$withTimeoutOrNull$1.label = 1;
                l2 l2Var = new l2(j2, timeoutKt$withTimeoutOrNull$1);
                objectRef2.element = l2Var;
                Object objB = b(l2Var, pVar);
                if (objB == nh.a.f()) {
                    oh.f.c(timeoutKt$withTimeoutOrNull$1);
                }
                return objB == objF ? objF : objB;
            } catch (TimeoutCancellationException e2) {
                e = e2;
                objectRef = objectRef2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) timeoutKt$withTimeoutOrNull$1.L$1;
            try {
                kotlin.c.b(obj);
                return obj;
            } catch (TimeoutCancellationException e3) {
                e = e3;
            }
        }
        if (e.coroutine == objectRef.element) {
            return null;
        }
        throw e;
    }

    public static final <T> Object e(long j2, p<? super i0, ? super mh.c<? super T>, ? extends Object> pVar, mh.c<? super T> cVar) {
        return d(o0.d(j2), pVar, cVar);
    }
}
