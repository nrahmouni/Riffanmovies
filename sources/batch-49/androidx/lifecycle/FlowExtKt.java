package androidx.lifecycle;

import hi.i0;
import ih.s;
import ji.j;
import ji.m;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import vh.p;

/* JADX INFO: compiled from: FlowExt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class FlowExtKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1, reason: invalid class name */
    /* JADX INFO: compiled from: FlowExt.kt */
    @oh.d(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", f = "FlowExt.kt", l = {91}, m = "invokeSuspend")
    public static final class AnonymousClass1<T> extends SuspendLambda implements p<j<? super T>, mh.c<? super s>, Object> {
        public final /* synthetic */ Lifecycle $lifecycle;
        public final /* synthetic */ Lifecycle.State $minActiveState;
        public final /* synthetic */ ki.b<T> $this_flowWithLifecycle;
        private /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Lifecycle lifecycle, Lifecycle.State state, ki.b<? extends T> bVar, mh.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$lifecycle = lifecycle;
            this.$minActiveState = state;
            this.$this_flowWithLifecycle = bVar;
        }

        public final mh.c<s> create(Object obj, mh.c<?> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$lifecycle, this.$minActiveState, this.$this_flowWithLifecycle, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(j<? super T> jVar, mh.c<? super s> cVar) {
            return ((AnonymousClass1) create(jVar, cVar)).invokeSuspend(s.a);
        }

        /* JADX INFO: renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: FlowExt.kt */
        @oh.d(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1", f = "FlowExt.kt", l = {92}, m = "invokeSuspend")
        public static final class C00021 extends SuspendLambda implements p<i0, mh.c<? super s>, Object> {
            public final /* synthetic */ j<T> $$this$callbackFlow;
            public final /* synthetic */ ki.b<T> $this_flowWithLifecycle;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00021(ki.b<? extends T> bVar, j<? super T> jVar, mh.c<? super C00021> cVar) {
                super(2, cVar);
                this.$this_flowWithLifecycle = bVar;
                this.$$this$callbackFlow = jVar;
            }

            public final mh.c<s> create(Object obj, mh.c<?> cVar) {
                return new C00021(this.$this_flowWithLifecycle, this.$$this$callbackFlow, cVar);
            }

            public final Object invoke(i0 i0Var, mh.c<? super s> cVar) {
                return ((C00021) create(i0Var, cVar)).invokeSuspend(s.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = nh.a.f();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        kotlin.c.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    kotlin.c.b(obj);
                    ki.b<T> bVar = this.$this_flowWithLifecycle;
                    final j<T> jVar = this.$$this$callbackFlow;
                    ki.c cVar = new ki.c() { // from class: androidx.lifecycle.FlowExtKt.flowWithLifecycle.1.1.1
                        public final Object emit(T t, mh.c<? super s> cVar2) {
                            Object objW = jVar.w(t, cVar2);
                            return objW == nh.a.f() ? objW : s.a;
                        }
                    };
                    this.label = 1;
                    if (bVar.collect(cVar, this) == objF) {
                        return objF;
                    }
                }
                return s.a;
            }
        }

        public final Object invokeSuspend(Object obj) {
            j jVar;
            Object objF = nh.a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    jVar = (j) this.L$0;
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                j jVar2 = (j) this.L$0;
                Lifecycle lifecycle = this.$lifecycle;
                Lifecycle.State state = this.$minActiveState;
                C00021 c00021 = new C00021(this.$this_flowWithLifecycle, jVar2, null);
                this.L$0 = jVar2;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c00021, this) == objF) {
                    return objF;
                }
                jVar = jVar2;
            }
            m.a.a(jVar, null, 1, null);
            return s.a;
        }
    }

    public static final <T> ki.b<T> flowWithLifecycle(ki.b<? extends T> bVar, Lifecycle lifecycle, Lifecycle.State state) {
        wh.p.g(bVar, "<this>");
        wh.p.g(lifecycle, "lifecycle");
        wh.p.g(state, "minActiveState");
        return ki.d.e(new AnonymousClass1(lifecycle, state, bVar, null));
    }

    public static /* synthetic */ ki.b flowWithLifecycle$default(ki.b bVar, Lifecycle lifecycle, Lifecycle.State state, int i, Object obj) {
        if ((i & 2) != 0) {
            state = Lifecycle.State.STARTED;
        }
        return flowWithLifecycle(bVar, lifecycle, state);
    }
}
