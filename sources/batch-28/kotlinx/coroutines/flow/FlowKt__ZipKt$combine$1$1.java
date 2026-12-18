package kotlinx.coroutines.flow;

import ih.s;
import ki.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import oh.d;
import vh.q;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: compiled from: Zip.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@d(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1", f = "Zip.kt", l = {33, 33}, m = "invokeSuspend")
public final class FlowKt__ZipKt$combine$1$1<R> extends SuspendLambda implements q<c<? super R>, Object[], mh.c<? super s>, Object> {
    public final /* synthetic */ q<T1, T2, mh.c<? super R>, Object> $transform;
    private /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__ZipKt$combine$1$1(q<? super T1, ? super T2, ? super mh.c<? super R>, ? extends Object> qVar, mh.c<? super FlowKt__ZipKt$combine$1$1> cVar) {
        super(3, cVar);
        this.$transform = qVar;
    }

    public final Object invoke(c<? super R> cVar, Object[] objArr, mh.c<? super s> cVar2) {
        FlowKt__ZipKt$combine$1$1 flowKt__ZipKt$combine$1$1 = new FlowKt__ZipKt$combine$1$1(this.$transform, cVar2);
        flowKt__ZipKt$combine$1$1.L$0 = cVar;
        flowKt__ZipKt$combine$1$1.L$1 = objArr;
        return flowKt__ZipKt$combine$1$1.invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) {
        c cVar;
        Object objF = nh.a.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                cVar = (c) this.L$0;
                kotlin.c.b(obj);
            }
            return s.a;
        }
        kotlin.c.b(obj);
        cVar = (c) this.L$0;
        Object[] objArr = (Object[]) this.L$1;
        q<T1, T2, mh.c<? super R>, Object> qVar = this.$transform;
        Object obj2 = objArr[0];
        Object obj3 = objArr[1];
        this.L$0 = cVar;
        this.label = 1;
        obj = qVar.invoke(obj2, obj3, this);
        if (obj == objF) {
            return objF;
        }
        this.L$0 = null;
        this.label = 2;
        if (cVar.emit(obj, this) == objF) {
            return objF;
        }
        return s.a;
    }
}
