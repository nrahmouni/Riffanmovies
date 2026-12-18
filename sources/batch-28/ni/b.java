package ni;

import hi.b0;
import hi.u1;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.internal.ThreadContextKt;
import mh.c;
import mi.z;
import oh.f;
import vh.l;
import vh.p;
import wh.w;

/* JADX INFO: compiled from: Undispatched.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class b {
    public static final <T, R> Object c(z<? super T> zVar, R r, p<? super R, ? super c<? super T>, ? extends Object> pVar) throws Throwable {
        Object b0Var;
        try {
            b0Var = ((p) w.d(pVar, 2)).invoke(r, zVar);
        } catch (Throwable th) {
            b0Var = new b0(th, false, 2, null);
        }
        if (b0Var == nh.a.f()) {
            return nh.a.f();
        }
        Object objV0 = zVar.v0(b0Var);
        if (objV0 == u1.b) {
            return nh.a.f();
        }
        if (objV0 instanceof b0) {
            throw ((b0) objV0).a;
        }
        return u1.h(objV0);
    }

    public static final <T, R> Object d(z<? super T> zVar, R r, p<? super R, ? super c<? super T>, ? extends Object> pVar) throws Throwable {
        Object b0Var;
        try {
            b0Var = ((p) w.d(pVar, 2)).invoke(r, zVar);
        } catch (Throwable th) {
            b0Var = new b0(th, false, 2, null);
        }
        if (b0Var == nh.a.f()) {
            return nh.a.f();
        }
        Object objV0 = zVar.v0(b0Var);
        if (objV0 == u1.b) {
            return nh.a.f();
        }
        if (objV0 instanceof b0) {
            Throwable th2 = ((b0) objV0).a;
            if (((th2 instanceof TimeoutCancellationException) && ((TimeoutCancellationException) th2).coroutine == zVar) ? false : true) {
                throw th2;
            }
            if (b0Var instanceof b0) {
                throw ((b0) b0Var).a;
            }
        } else {
            b0Var = u1.h(objV0);
        }
        return b0Var;
    }

    public static final <T> void a(l<? super c<? super T>, ? extends Object> lVar, c<? super T> cVar) {
        c cVarA = f.a(cVar);
        try {
            d context = cVar.getContext();
            Object objC = ThreadContextKt.c(context, null);
            try {
                Object objInvoke = ((l) w.d(lVar, 1)).invoke(cVarA);
                ThreadContextKt.a(context, objC);
                if (objInvoke != nh.a.f()) {
                    cVarA.resumeWith(Result.constructor-impl(objInvoke));
                }
            } catch (Throwable th) {
                ThreadContextKt.a(context, objC);
                throw th;
            }
        } catch (Throwable th2) {
            Result.a aVar = Result.Companion;
            cVarA.resumeWith(Result.constructor-impl(kotlin.c.a(th2)));
        }
    }

    public static final <R, T> void b(p<? super R, ? super c<? super T>, ? extends Object> pVar, R r, c<? super T> cVar) {
        c cVarA = f.a(cVar);
        try {
            d context = cVar.getContext();
            Object objC = ThreadContextKt.c(context, null);
            try {
                Object objInvoke = ((p) w.d(pVar, 2)).invoke(r, cVarA);
                ThreadContextKt.a(context, objC);
                if (objInvoke != nh.a.f()) {
                    cVarA.resumeWith(Result.constructor-impl(objInvoke));
                }
            } catch (Throwable th) {
                ThreadContextKt.a(context, objC);
                throw th;
            }
        } catch (Throwable th2) {
            Result.a aVar = Result.Companion;
            cVarA.resumeWith(Result.constructor-impl(kotlin.c.a(th2)));
        }
    }
}
