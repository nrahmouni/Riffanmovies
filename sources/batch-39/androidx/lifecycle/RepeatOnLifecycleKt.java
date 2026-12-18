package androidx.lifecycle;

import hi.i0;
import hi.j0;
import hi.m1;
import hi.n;
import hi.o;
import hi.u0;
import hi.x1;
import ih.s;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref;
import vh.p;

/* JADX INFO: compiled from: RepeatOnLifecycle.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class RepeatOnLifecycleKt {
    public static final Object repeatOnLifecycle(Lifecycle lifecycle, Lifecycle.State state, p<? super i0, ? super mh.c<? super s>, ? extends Object> pVar, mh.c<? super s> cVar) {
        if (!(state != Lifecycle.State.INITIALIZED)) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.".toString());
        }
        if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
            return s.a;
        }
        Object objE = j0.e(new AnonymousClass3(lifecycle, state, pVar, null), cVar);
        return objE == nh.a.f() ? objE : s.a;
    }

    /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3, reason: invalid class name */
    /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
    @oh.d(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", f = "RepeatOnLifecycle.kt", l = {84}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends SuspendLambda implements p<i0, mh.c<? super s>, Object> {
        public final /* synthetic */ p<i0, mh.c<? super s>, Object> $block;
        public final /* synthetic */ Lifecycle.State $state;
        public final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
        private /* synthetic */ Object L$0;
        public int label;

        /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
        @oh.d(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", f = "RepeatOnLifecycle.kt", l = {166}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends SuspendLambda implements p<i0, mh.c<? super s>, Object> {
            public final /* synthetic */ i0 $$this$coroutineScope;
            public final /* synthetic */ p<i0, mh.c<? super s>, Object> $block;
            public final /* synthetic */ Lifecycle.State $state;
            public final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
            public Object L$0;
            public Object L$1;
            public Object L$2;
            public Object L$3;
            public Object L$4;
            public Object L$5;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(Lifecycle lifecycle, Lifecycle.State state, i0 i0Var, p<? super i0, ? super mh.c<? super s>, ? extends Object> pVar, mh.c<? super AnonymousClass1> cVar) {
                super(2, cVar);
                this.$this_repeatOnLifecycle = lifecycle;
                this.$state = state;
                this.$$this$coroutineScope = i0Var;
                this.$block = pVar;
            }

            public final mh.c<s> create(Object obj, mh.c<?> cVar) {
                return new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, this.$$this$coroutineScope, this.$block, cVar);
            }

            public final Object invoke(i0 i0Var, mh.c<? super s> cVar) {
                return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
            }

            /* JADX WARN: Code duplicated, block: B:25:0x00b2 */
            /* JADX WARN: Code duplicated, block: B:28:0x00bc */
            /* JADX WARN: Code duplicated, block: B:35:0x00cd */
            /* JADX WARN: Code duplicated, block: B:38:0x00d7 */
            public final Object invokeSuspend(Object obj) throws Throwable {
                Throwable th;
                Ref.ObjectRef objectRef;
                Ref.ObjectRef objectRef2;
                m1 m1Var;
                LifecycleEventObserver lifecycleEventObserver;
                m1 m1Var2;
                LifecycleEventObserver lifecycleEventObserver2;
                Object objF = nh.a.f();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    objectRef2 = (Ref.ObjectRef) this.L$1;
                    objectRef = (Ref.ObjectRef) this.L$0;
                    try {
                        kotlin.c.b(obj);
                        m1Var2 = (m1) objectRef.element;
                        if (m1Var2 != null) {
                            m1.a.a(m1Var2, null, 1, null);
                        }
                        lifecycleEventObserver2 = (LifecycleEventObserver) objectRef2.element;
                        if (lifecycleEventObserver2 != null) {
                            this.$this_repeatOnLifecycle.removeObserver(lifecycleEventObserver2);
                        }
                        return s.a;
                    } catch (Throwable th2) {
                        th = th2;
                        m1Var = (m1) objectRef.element;
                        if (m1Var != null) {
                            m1.a.a(m1Var, null, 1, null);
                        }
                        lifecycleEventObserver = (LifecycleEventObserver) objectRef2.element;
                        if (lifecycleEventObserver != null) {
                            this.$this_repeatOnLifecycle.removeObserver(lifecycleEventObserver);
                        }
                        throw th;
                    }
                }
                kotlin.c.b(obj);
                if (this.$this_repeatOnLifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                    return s.a;
                }
                final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                try {
                    Lifecycle.State state = this.$state;
                    Lifecycle lifecycle = this.$this_repeatOnLifecycle;
                    final i0 i0Var = this.$$this$coroutineScope;
                    final p<i0, mh.c<? super s>, Object> pVar = this.$block;
                    this.L$0 = objectRef3;
                    this.L$1 = objectRef4;
                    this.L$2 = state;
                    this.L$3 = lifecycle;
                    this.L$4 = i0Var;
                    this.L$5 = pVar;
                    this.label = 1;
                    final o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(this), 1);
                    oVar.E();
                    Lifecycle.Event.Companion companion = Lifecycle.Event.Companion;
                    final Lifecycle.Event eventUpTo = companion.upTo(state);
                    final Lifecycle.Event eventDownFrom = companion.downFrom(state);
                    final qi.a aVarB = qi.b.b(false, 1, null);
                    LifecycleEventObserver lifecycleEventObserver3 = new LifecycleEventObserver() { // from class: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1

                        /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
                        @oh.d(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {171, 110}, m = "invokeSuspend")
                        public static final class AnonymousClass1 extends SuspendLambda implements p<i0, mh.c<? super s>, Object> {
                            public final /* synthetic */ p<i0, mh.c<? super s>, Object> $block;
                            public final /* synthetic */ qi.a $mutex;
                            public Object L$0;
                            public Object L$1;
                            public int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            public AnonymousClass1(qi.a aVar, p<? super i0, ? super mh.c<? super s>, ? extends Object> pVar, mh.c<? super AnonymousClass1> cVar) {
                                super(2, cVar);
                                this.$mutex = aVar;
                                this.$block = pVar;
                            }

                            public final mh.c<s> create(Object obj, mh.c<?> cVar) {
                                return new AnonymousClass1(this.$mutex, this.$block, cVar);
                            }

                            public final Object invoke(i0 i0Var, mh.c<? super s> cVar) {
                                return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object] */
                            /* JADX WARN: Type inference failed for: r0v1 */
                            /* JADX WARN: Type inference failed for: r0v10 */
                            /* JADX WARN: Type inference failed for: r0v2, types: [qi.a] */
                            /* JADX WARN: Type inference failed for: r0v4 */
                            /* JADX WARN: Type inference failed for: r0v5 */
                            /* JADX WARN: Type inference failed for: r0v6, types: [qi.a] */
                            public final Object invokeSuspend(Object obj) throws Throwable {
                                Throwable th;
                                qi.a aVar;
                                p<i0, mh.c<? super s>, Object> pVar;
                                ?? F = nh.a.f();
                                int i = this.label;
                                try {
                                    try {
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    qi.a aVar2 = (qi.a) this.L$0;
                                                    kotlin.c.b(obj);
                                                    F = aVar2;
                                                } else {
                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                            } else {
                                                pVar = (p) this.L$1;
                                                qi.a aVar3 = (qi.a) this.L$0;
                                                kotlin.c.b(obj);
                                                aVar = aVar3;
                                            }
                                            s sVar = s.a;
                                            F.b(null);
                                            return s.a;
                                        }
                                        kotlin.c.b(obj);
                                        aVar = this.$mutex;
                                        pVar = this.$block;
                                        this.L$0 = aVar;
                                        this.L$1 = pVar;
                                        this.label = 1;
                                        if (aVar.a(null, this) == F) {
                                            return F;
                                        }
                                        RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 = new RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1(pVar, null);
                                        this.L$0 = aVar;
                                        this.L$1 = null;
                                        this.label = 2;
                                        if (j0.e(repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1, this) == F) {
                                            return F;
                                        }
                                        F = aVar;
                                        s sVar2 = s.a;
                                        F.b(null);
                                        return s.a;
                                    } catch (Throwable th2) {
                                        F = aVar;
                                        th = th2;
                                        F.b(null);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                        }

                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            wh.p.g(lifecycleOwner, "<anonymous parameter 0>");
                            wh.p.g(event, "event");
                            if (event == eventUpTo) {
                                objectRef3.element = hi.h.d(i0Var, null, null, new AnonymousClass1(aVarB, pVar, null), 3, null);
                                return;
                            }
                            if (event == eventDownFrom) {
                                m1 m1Var3 = (m1) objectRef3.element;
                                if (m1Var3 != null) {
                                    m1.a.a(m1Var3, null, 1, null);
                                }
                                objectRef3.element = null;
                            }
                            if (event == Lifecycle.Event.ON_DESTROY) {
                                n<s> nVar = oVar;
                                Result.a aVar = Result.Companion;
                                nVar.resumeWith(Result.constructor-impl(s.a));
                            }
                        }
                    };
                    objectRef4.element = lifecycleEventObserver3;
                    wh.p.e(lifecycleEventObserver3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleEventObserver");
                    lifecycle.addObserver(lifecycleEventObserver3);
                    Object objY = oVar.y();
                    if (objY == nh.a.f()) {
                        oh.f.c(this);
                    }
                    if (objY == objF) {
                        return objF;
                    }
                    objectRef = objectRef3;
                    objectRef2 = objectRef4;
                    m1Var2 = (m1) objectRef.element;
                    if (m1Var2 != null) {
                        m1.a.a(m1Var2, null, 1, null);
                    }
                    lifecycleEventObserver2 = (LifecycleEventObserver) objectRef2.element;
                    if (lifecycleEventObserver2 != null) {
                        this.$this_repeatOnLifecycle.removeObserver(lifecycleEventObserver2);
                    }
                    return s.a;
                } catch (Throwable th3) {
                    th = th3;
                    objectRef = objectRef3;
                    objectRef2 = objectRef4;
                    m1Var = (m1) objectRef.element;
                    if (m1Var != null) {
                        m1.a.a(m1Var, null, 1, null);
                    }
                    lifecycleEventObserver = (LifecycleEventObserver) objectRef2.element;
                    if (lifecycleEventObserver != null) {
                        this.$this_repeatOnLifecycle.removeObserver(lifecycleEventObserver);
                    }
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Lifecycle lifecycle, Lifecycle.State state, p<? super i0, ? super mh.c<? super s>, ? extends Object> pVar, mh.c<? super AnonymousClass3> cVar) {
            super(2, cVar);
            this.$this_repeatOnLifecycle = lifecycle;
            this.$state = state;
            this.$block = pVar;
        }

        public final mh.c<s> create(Object obj, mh.c<?> cVar) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$this_repeatOnLifecycle, this.$state, this.$block, cVar);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        public final Object invoke(i0 i0Var, mh.c<? super s> cVar) {
            return ((AnonymousClass3) create(i0Var, cVar)).invokeSuspend(s.a);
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
                i0 i0Var = (i0) this.L$0;
                x1 x1VarR = u0.c().r();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, i0Var, this.$block, null);
                this.label = 1;
                if (hi.h.g(x1VarR, anonymousClass1, this) == objF) {
                    return objF;
                }
            }
            return s.a;
        }
    }

    public static final Object repeatOnLifecycle(LifecycleOwner lifecycleOwner, Lifecycle.State state, p<? super i0, ? super mh.c<? super s>, ? extends Object> pVar, mh.c<? super s> cVar) {
        Object objRepeatOnLifecycle = repeatOnLifecycle(lifecycleOwner.getLifecycle(), state, pVar, cVar);
        return objRepeatOnLifecycle == nh.a.f() ? objRepeatOnLifecycle : s.a;
    }
}
