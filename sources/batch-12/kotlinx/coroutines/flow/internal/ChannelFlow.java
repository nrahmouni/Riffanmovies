package kotlinx.coroutines.flow.internal;

import hi.i0;
import hi.j0;
import hi.k0;
import ih.s;
import java.util.ArrayList;
import jh.b0;
import ji.j;
import ji.l;
import ki.b;
import ki.c;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProduceKt;
import li.i;
import nh.a;
import vh.p;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ChannelFlow<T> implements i<T> {
    public final d a;
    public final int b;
    public final BufferOverflow c;

    public Object collect(c<? super T> cVar, mh.c<? super s> cVar2) {
        return g(this, cVar, cVar2);
    }

    public String f() {
        return null;
    }

    public abstract Object h(j<? super T> jVar, mh.c<? super s> cVar);

    public abstract ChannelFlow<T> i(d dVar, int i, BufferOverflow bufferOverflow);

    public b<T> j() {
        return null;
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.ChannelFlow$collect$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChannelFlow.kt */
    @oh.d(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", f = "ChannelFlow.kt", l = {123}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<i0, mh.c<? super s>, Object> {
        public final /* synthetic */ c<T> $collector;
        private /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ ChannelFlow<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(c<? super T> cVar, ChannelFlow<T> channelFlow, mh.c<? super AnonymousClass2> cVar2) {
            super(2, cVar2);
            this.$collector = cVar;
            this.this$0 = channelFlow;
        }

        public final mh.c<s> create(Object obj, mh.c<?> cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$collector, this.this$0, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(i0 i0Var, mh.c<? super s> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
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
                i0 i0Var = (i0) this.L$0;
                c<T> cVar = this.$collector;
                l<T> lVarM = this.this$0.m(i0Var);
                this.label = 1;
                if (ki.d.n(cVar, lVarM, this) == objF) {
                    return objF;
                }
            }
            return s.a;
        }
    }

    public static /* synthetic */ <T> Object g(ChannelFlow<T> channelFlow, c<? super T> cVar, mh.c<? super s> cVar2) {
        Object objE = j0.e(new AnonymousClass2(cVar, channelFlow, null), cVar2);
        return objE == a.f() ? objE : s.a;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013 */
    public b<T> d(d dVar, int i, BufferOverflow bufferOverflow) {
        d dVarPlus = dVar.plus(this.a);
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            int i2 = this.b;
            if (i2 != -3) {
                if (i == -3) {
                    i = i2;
                } else if (i2 != -2) {
                    if (i != -2 && (i2 = i2 + i) < 0) {
                        i = Integer.MAX_VALUE;
                    } else {
                        i = i2;
                    }
                }
            }
            bufferOverflow = this.c;
        }
        return (wh.p.b(dVarPlus, this.a) && i == this.b && bufferOverflow == this.c) ? this : i(dVarPlus, i, bufferOverflow);
    }

    public final p<j<? super T>, mh.c<? super s>, Object> k() {
        return new ChannelFlow$collectToFun$1(this, null);
    }

    public final int l() {
        int i = this.b;
        if (i == -3) {
            return -2;
        }
        return i;
    }

    public l<T> m(i0 i0Var) {
        return ProduceKt.d(i0Var, this.a, l(), this.c, CoroutineStart.ATOMIC, null, k(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strF = f();
        if (strF != null) {
            arrayList.add(strF);
        }
        if (this.a != EmptyCoroutineContext.INSTANCE) {
            arrayList.add("context=" + this.a);
        }
        if (this.b != -3) {
            arrayList.add("capacity=" + this.b);
        }
        if (this.c != BufferOverflow.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.c);
        }
        return k0.a(this) + '[' + b0.f0(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }

    public ChannelFlow(d dVar, int i, BufferOverflow bufferOverflow) {
        this.a = dVar;
        this.b = i;
        this.c = bufferOverflow;
    }
}
