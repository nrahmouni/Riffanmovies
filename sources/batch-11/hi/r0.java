package hi;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutinesInternalError;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class r0<T> extends oi.g {
    public int c;

    public void a(Object obj, Throwable th) {
    }

    public abstract mh.c<T> c();

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T g(Object obj) {
        return obj;
    }

    public abstract Object i();

    public Throwable f(Object obj) {
        b0 b0Var = obj instanceof b0 ? (b0) obj : null;
        if (b0Var != null) {
            return b0Var.a;
        }
        return null;
    }

    public final void h(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            ih.d.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        wh.p.d(th);
        h0.a(c().getContext(), new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2;
        oi.h hVar = ((oi.g) this).b;
        try {
            mh.c<T> cVarC = c();
            wh.p.e(cVarC, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            mi.i iVar = (mi.i) cVarC;
            mh.c cVar = iVar.e;
            Object obj3 = iVar.g;
            kotlin.coroutines.d context = cVar.getContext();
            Object objC = ThreadContextKt.c(context, obj3);
            m2 m2VarG = objC != ThreadContextKt.a ? CoroutineContextKt.g(cVar, context, objC) : null;
            try {
                kotlin.coroutines.d context2 = cVar.getContext();
                Object objI = i();
                Throwable thF = f(objI);
                m1 m1Var = (thF == null && s0.b(this.c)) ? (m1) context2.get(m1.X7) : null;
                if (m1Var != null && !m1Var.isActive()) {
                    CancellationException cancellationExceptionD = m1Var.D();
                    a(objI, cancellationExceptionD);
                    Result.a aVar = Result.Companion;
                    cVar.resumeWith(Result.constructor-impl(kotlin.c.a(cancellationExceptionD)));
                } else if (thF != null) {
                    Result.a aVar2 = Result.Companion;
                    cVar.resumeWith(Result.constructor-impl(kotlin.c.a(thF)));
                } else {
                    Result.a aVar3 = Result.Companion;
                    cVar.resumeWith(Result.constructor-impl(g(objI)));
                }
                ih.s sVar = ih.s.a;
                if (m2VarG == null || m2VarG.W0()) {
                    ThreadContextKt.a(context, objC);
                }
                try {
                    hVar.a();
                    obj2 = Result.constructor-impl(ih.s.a);
                } catch (Throwable th) {
                    Result.a aVar4 = Result.Companion;
                    obj2 = Result.constructor-impl(kotlin.c.a(th));
                }
                h(null, Result.exceptionOrNull-impl(obj2));
            } catch (Throwable th2) {
                if (m2VarG == null || m2VarG.W0()) {
                    ThreadContextKt.a(context, objC);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                Result.a aVar5 = Result.Companion;
                hVar.a();
                obj = Result.constructor-impl(ih.s.a);
            } catch (Throwable th4) {
                Result.a aVar6 = Result.Companion;
                obj = Result.constructor-impl(kotlin.c.a(th4));
            }
            h(th3, Result.exceptionOrNull-impl(obj));
        }
    }

    public r0(int i) {
        this.c = i;
    }
}
