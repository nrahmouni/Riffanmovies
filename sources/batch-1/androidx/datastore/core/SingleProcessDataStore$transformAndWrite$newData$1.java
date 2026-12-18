package androidx.datastore.core;

import hi.i0;
import ih.s;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import nh.a;
import oh.d;
import vh.p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: SingleProcessDataStore.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@d(c = "androidx.datastore.core.SingleProcessDataStore$transformAndWrite$newData$1", f = "SingleProcessDataStore.kt", l = {402}, m = "invokeSuspend")
public final class SingleProcessDataStore$transformAndWrite$newData$1<T> extends SuspendLambda implements p<i0, c<? super T>, Object> {
    public final /* synthetic */ T $curData;
    public final /* synthetic */ p<T, c<? super T>, Object> $transform;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SingleProcessDataStore$transformAndWrite$newData$1(p<? super T, ? super c<? super T>, ? extends Object> pVar, T t, c<? super SingleProcessDataStore$transformAndWrite$newData$1> cVar) {
        super(2, cVar);
        this.$transform = pVar;
        this.$curData = t;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        return new SingleProcessDataStore$transformAndWrite$newData$1(this.$transform, this.$curData, cVar);
    }

    public final Object invoke(i0 i0Var, c<? super T> cVar) {
        return ((SingleProcessDataStore$transformAndWrite$newData$1) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = a.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                kotlin.c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            kotlin.c.b(obj);
            p<T, c<? super T>, Object> pVar = this.$transform;
            T t = this.$curData;
            this.label = 1;
            obj = pVar.invoke(t, this);
            if (obj == objF) {
                return objF;
            }
        }
        return obj;
    }
}
