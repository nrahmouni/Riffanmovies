package kotlinx.coroutines.flow.internal;

import hi.h;
import hi.i0;
import hi.m1;
import ih.s;
import ki.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineStart;
import mh.c;
import nh.a;
import oh.d;
import vh.p;
import vh.q;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@d(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", f = "Merge.kt", l = {27}, m = "invokeSuspend")
public final class ChannelFlowTransformLatest$flowCollect$3 extends SuspendLambda implements p<i0, c<? super s>, Object> {
    public final /* synthetic */ ki.c<R> $collector;
    private /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ChannelFlowTransformLatest<T, R> this$0;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: Merge.kt */
    public static final class AnonymousClass1<T> implements ki.c {
        public final /* synthetic */ Ref.ObjectRef<m1> a;
        public final /* synthetic */ i0 b;
        public final /* synthetic */ ChannelFlowTransformLatest<T, R> c;
        public final /* synthetic */ ki.c<R> d;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Ref.ObjectRef<m1> objectRef, i0 i0Var, ChannelFlowTransformLatest<T, R> channelFlowTransformLatest, ki.c<? super R> cVar) {
            this.a = objectRef;
            this.b = i0Var;
            this.c = channelFlowTransformLatest;
            this.d = cVar;
        }

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: Merge.kt */
        @d(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", f = "Merge.kt", l = {34}, m = "invokeSuspend")
        public static final class AnonymousClass2 extends SuspendLambda implements p<i0, c<? super s>, Object> {
            public final /* synthetic */ ki.c<R> $collector;
            public final /* synthetic */ T $value;
            public int label;
            public final /* synthetic */ ChannelFlowTransformLatest<T, R> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass2(ChannelFlowTransformLatest<T, R> channelFlowTransformLatest, ki.c<? super R> cVar, T t, c<? super AnonymousClass2> cVar2) {
                super(2, cVar2);
                this.this$0 = channelFlowTransformLatest;
                this.$collector = cVar;
                this.$value = t;
            }

            public final c<s> create(Object obj, c<?> cVar) {
                return new AnonymousClass2(this.this$0, this.$collector, this.$value, cVar);
            }

            public final Object invoke(i0 i0Var, c<? super s> cVar) {
                return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
            }

            public final Object invokeSuspend(Object obj) throws Throwable {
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
                    q qVar = this.this$0.e;
                    Object obj2 = this.$collector;
                    T t = this.$value;
                    this.label = 1;
                    if (qVar.invoke(obj2, t, this) == objF) {
                        return objF;
                    }
                }
                return s.a;
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013 */
        public final Object emit(T t, c<? super s> cVar) throws Throwable {
            ChannelFlowTransformLatest$flowCollect$3$1$emit$1 channelFlowTransformLatest$flowCollect$3$1$emit$1;
            AnonymousClass1<T> anonymousClass1;
            if (cVar instanceof ChannelFlowTransformLatest$flowCollect$3$1$emit$1) {
                channelFlowTransformLatest$flowCollect$3$1$emit$1 = (ChannelFlowTransformLatest$flowCollect$3$1$emit$1) cVar;
                int i = channelFlowTransformLatest$flowCollect$3$1$emit$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    channelFlowTransformLatest$flowCollect$3$1$emit$1.label = i - Integer.MIN_VALUE;
                } else {
                    channelFlowTransformLatest$flowCollect$3$1$emit$1 = new ChannelFlowTransformLatest$flowCollect$3$1$emit$1(this, cVar);
                }
            } else {
                channelFlowTransformLatest$flowCollect$3$1$emit$1 = new ChannelFlowTransformLatest$flowCollect$3$1$emit$1(this, cVar);
            }
            Object obj = channelFlowTransformLatest$flowCollect$3$1$emit$1.result;
            Object objF = a.f();
            int i2 = channelFlowTransformLatest$flowCollect$3$1$emit$1.label;
            if (i2 == 0) {
                kotlin.c.b(obj);
                m1 m1Var = (m1) this.a.element;
                if (m1Var != null) {
                    m1Var.a(new ChildCancelledException());
                    channelFlowTransformLatest$flowCollect$3$1$emit$1.L$0 = this;
                    channelFlowTransformLatest$flowCollect$3$1$emit$1.L$1 = t;
                    channelFlowTransformLatest$flowCollect$3$1$emit$1.L$2 = m1Var;
                    channelFlowTransformLatest$flowCollect$3$1$emit$1.label = 1;
                    if (m1Var.u(channelFlowTransformLatest$flowCollect$3$1$emit$1) == objF) {
                        return objF;
                    }
                }
                anonymousClass1 = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                t = (T) channelFlowTransformLatest$flowCollect$3$1$emit$1.L$1;
                anonymousClass1 = (AnonymousClass1) channelFlowTransformLatest$flowCollect$3$1$emit$1.L$0;
                kotlin.c.b(obj);
            }
            anonymousClass1.a.element = h.d(anonymousClass1.b, null, CoroutineStart.UNDISPATCHED, new AnonymousClass2(anonymousClass1.c, anonymousClass1.d, t, null), 1, null);
            return s.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChannelFlowTransformLatest$flowCollect$3(ChannelFlowTransformLatest<T, R> channelFlowTransformLatest, ki.c<? super R> cVar, c<? super ChannelFlowTransformLatest$flowCollect$3> cVar2) {
        super(2, cVar2);
        this.this$0 = channelFlowTransformLatest;
        this.$collector = cVar;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        ChannelFlowTransformLatest$flowCollect$3 channelFlowTransformLatest$flowCollect$3 = new ChannelFlowTransformLatest$flowCollect$3(this.this$0, this.$collector, cVar);
        channelFlowTransformLatest$flowCollect$3.L$0 = obj;
        return channelFlowTransformLatest$flowCollect$3;
    }

    public final Object invoke(i0 i0Var, c<? super s> cVar) {
        return ((ChannelFlowTransformLatest$flowCollect$3) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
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
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ChannelFlowTransformLatest<T, R> channelFlowTransformLatest = this.this$0;
            b bVar = ((ChannelFlowOperator) channelFlowTransformLatest).d;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(objectRef, i0Var, channelFlowTransformLatest, this.$collector);
            this.label = 1;
            if (bVar.collect(anonymousClass1, this) == objF) {
                return objF;
            }
        }
        return s.a;
    }
}
