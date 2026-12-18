package kotlin.coroutines.jvm.internal;

import ih.s;
import java.io.Serializable;
import kotlin.Result;
import kotlin.coroutines.d;
import mh.c;
import nh.a;
import oh.e;
import oh.f;
import wh.p;

/* JADX INFO: compiled from: ContinuationImpl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class BaseContinuationImpl implements c<Object>, oh.c, Serializable {
    private final c<Object> completion;

    public c<s> create(c<?> cVar) {
        p.g(cVar, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public abstract /* synthetic */ d getContext();

    public abstract Object invokeSuspend(Object obj);

    public void releaseIntercepted() {
    }

    public final void resumeWith(Object obj) {
        c<Object> cVar = this;
        while (true) {
            f.b(cVar);
            BaseContinuationImpl baseContinuationImpl = (BaseContinuationImpl) cVar;
            c<Object> cVar2 = baseContinuationImpl.completion;
            p.d(cVar2);
            try {
                Object objInvokeSuspend = baseContinuationImpl.invokeSuspend(obj);
                if (objInvokeSuspend == a.f()) {
                    return;
                } else {
                    obj = Result.m12constructorimpl(objInvokeSuspend);
                }
            } catch (Throwable th) {
                Result.a aVar = Result.Companion;
                obj = Result.m12constructorimpl(kotlin.c.a(th));
            }
            baseContinuationImpl.releaseIntercepted();
            if (!(cVar2 instanceof BaseContinuationImpl)) {
                cVar2.resumeWith(obj);
                return;
            }
            cVar = cVar2;
        }
    }

    public c<s> create(Object obj, c<?> cVar) {
        p.g(cVar, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public oh.c getCallerFrame() {
        c<Object> cVar = this.completion;
        if (cVar instanceof oh.c) {
            return (oh.c) cVar;
        }
        return null;
    }

    public final c<Object> getCompletion() {
        return this.completion;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public BaseContinuationImpl(c<Object> cVar) {
        this.completion = cVar;
    }

    public StackTraceElement getStackTraceElement() {
        return e.d(this);
    }
}
