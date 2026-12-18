package androidx.work;

import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.LayoutState;
import hi.o;
import java.util.concurrent.ExecutionException;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import mh.c;
import nh.a;
import o5.i;
import oh.d;
import oh.f;
import wh.n;
import wh.p;

/* JADX INFO: compiled from: Operation.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class OperationKt {

    /* JADX INFO: renamed from: androidx.work.OperationKt$await$1, reason: invalid class name */
    /* JADX INFO: compiled from: Operation.kt */
    @d(c = "androidx.work.OperationKt", f = "Operation.kt", l = {MotionEventCompat.AXIS_GENERIC_8}, m = "await")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= LayoutState.INVALID_LAYOUT;
            return OperationKt.await(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final Object await(Operation operation, c<? super Operation.State.SUCCESS> cVar) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object obj;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i = anonymousClass1.label;
            if ((i & LayoutState.INVALID_LAYOUT) != 0) {
                anonymousClass1.label = i - LayoutState.INVALID_LAYOUT;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object objY = anonymousClass1.result;
        Object objF = a.f();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            kotlin.c.b(objY);
            i result = operation.getResult();
            p.f(result, "result");
            if (result.isDone()) {
                try {
                    obj = result.get();
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    if (cause == null) {
                        throw e;
                    }
                    throw cause;
                }
            } else {
                anonymousClass1.L$0 = result;
                anonymousClass1.label = 1;
                o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(anonymousClass1), 1);
                oVar.E();
                result.addListener(new ListenableFutureKt.await.2.1(oVar, result), DirectExecutor.INSTANCE);
                objY = oVar.y();
                if (objY == a.f()) {
                    f.c(anonymousClass1);
                }
                if (objY == objF) {
                    return objF;
                }
            }
            p.f(obj, "result.await()");
            return obj;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.c.b(objY);
        obj = objY;
        p.f(obj, "result.await()");
        return obj;
    }

    private static final Object await$$forInline(Operation operation, c<? super Operation.State.SUCCESS> cVar) throws Throwable {
        Object objY;
        i result = operation.getResult();
        p.f(result, "result");
        if (result.isDone()) {
            try {
                objY = result.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    throw e;
                }
                throw cause;
            }
        } else {
            n.c(0);
            o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
            oVar.E();
            result.addListener(new ListenableFutureKt.await.2.1(oVar, result), DirectExecutor.INSTANCE);
            objY = oVar.y();
            if (objY == a.f()) {
                f.c(cVar);
            }
            n.c(1);
        }
        p.f(objY, "result.await()");
        return objY;
    }
}
