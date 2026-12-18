package kotlin.sequences;

import ei.g;
import ei.i;
import ih.s;
import java.util.Iterator;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import mh.c;
import nh.a;
import oh.d;
import vh.p;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: compiled from: _Sequences.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@d(c = "kotlin.sequences.SequencesKt___SequencesKt$runningFold$1", f = "_Sequences.kt", l = {2311, 2315}, m = "invokeSuspend")
public final class SequencesKt___SequencesKt$runningFold$1<R> extends RestrictedSuspendLambda implements p<i<? super R>, c<? super s>, Object> {
    public final /* synthetic */ R $initial;
    public final /* synthetic */ p<R, T, R> $operation;
    public final /* synthetic */ g<T> $this_runningFold;
    private /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SequencesKt___SequencesKt$runningFold$1(R r, g<? extends T> gVar, p<? super R, ? super T, ? extends R> pVar, c<? super SequencesKt___SequencesKt$runningFold$1> cVar) {
        super(2, cVar);
        this.$initial = r;
        this.$this_runningFold = gVar;
        this.$operation = pVar;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        SequencesKt___SequencesKt$runningFold$1 sequencesKt___SequencesKt$runningFold$1 = new SequencesKt___SequencesKt$runningFold$1(this.$initial, this.$this_runningFold, this.$operation, cVar);
        sequencesKt___SequencesKt$runningFold$1.L$0 = obj;
        return sequencesKt___SequencesKt$runningFold$1;
    }

    public final Object invoke(i<? super R> iVar, c<? super s> cVar) {
        return ((SequencesKt___SequencesKt$runningFold$1) create(iVar, cVar)).invokeSuspend(s.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0053 */
    /* JADX WARN: Code duplicated, block: B:23:0x006b */
    /* JADX WARN: Code duplicated, block: B:24:? */
    public final Object invokeSuspend(Object obj) {
        i iVar;
        Object objInvoke;
        i iVar2;
        Iterator it;
        Object objF = a.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    it = (Iterator) this.L$2;
                    Object obj2 = this.L$1;
                    iVar2 = (i) this.L$0;
                    kotlin.c.b(obj);
                    objInvoke = obj2;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                iVar = (i) this.L$0;
                kotlin.c.b(obj);
            }
            while (it.hasNext()) {
                objInvoke = this.$operation.invoke(objInvoke, it.next());
                this.L$0 = iVar2;
                this.L$1 = objInvoke;
                this.L$2 = it;
                this.label = 2;
                if (iVar2.a(objInvoke, this) == objF) {
                    return objF;
                }
            }
            return s.a;
        }
        kotlin.c.b(obj);
        iVar = (i) this.L$0;
        R r = this.$initial;
        this.L$0 = iVar;
        this.label = 1;
        if (iVar.a(r, this) == objF) {
            return objF;
        }
        objInvoke = this.$initial;
        iVar2 = iVar;
        it = this.$this_runningFold.iterator();
        while (it.hasNext()) {
            objInvoke = this.$operation.invoke(objInvoke, it.next());
            this.L$0 = iVar2;
            this.L$1 = objInvoke;
            this.L$2 = it;
            this.label = 2;
            if (iVar2.a(objInvoke, this) == objF) {
                return objF;
            }
        }
        return s.a;
    }
}
