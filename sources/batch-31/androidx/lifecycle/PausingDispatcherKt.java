package androidx.lifecycle;

import hi.i0;
import hi.m1;
import hi.u0;
import ih.s;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import vh.p;

/* JADX INFO: compiled from: PausingDispatcher.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class PausingDispatcherKt {
    public static final <T> Object whenCreated(LifecycleOwner lifecycleOwner, p<? super i0, ? super mh.c<? super T>, ? extends Object> pVar, mh.c<? super T> cVar) {
        return whenCreated(lifecycleOwner.getLifecycle(), pVar, cVar);
    }

    public static final <T> Object whenResumed(LifecycleOwner lifecycleOwner, p<? super i0, ? super mh.c<? super T>, ? extends Object> pVar, mh.c<? super T> cVar) {
        return whenResumed(lifecycleOwner.getLifecycle(), pVar, cVar);
    }

    public static final <T> Object whenStarted(LifecycleOwner lifecycleOwner, p<? super i0, ? super mh.c<? super T>, ? extends Object> pVar, mh.c<? super T> cVar) {
        return whenStarted(lifecycleOwner.getLifecycle(), pVar, cVar);
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2, reason: invalid class name */
    /* JADX INFO: compiled from: PausingDispatcher.kt */
    @oh.d(c = "androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2", f = "PausingDispatcher.kt", l = {203}, m = "invokeSuspend")
    public static final class AnonymousClass2<T> extends SuspendLambda implements p<i0, mh.c<? super T>, Object> {
        public final /* synthetic */ p<i0, mh.c<? super T>, Object> $block;
        public final /* synthetic */ Lifecycle.State $minState;
        public final /* synthetic */ Lifecycle $this_whenStateAtLeast;
        private /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Lifecycle lifecycle, Lifecycle.State state, p<? super i0, ? super mh.c<? super T>, ? extends Object> pVar, mh.c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$this_whenStateAtLeast = lifecycle;
            this.$minState = state;
            this.$block = pVar;
        }

        public final mh.c<s> create(Object obj, mh.c<?> cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_whenStateAtLeast, this.$minState, this.$block, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(i0 i0Var, mh.c<? super T> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th;
            LifecycleController lifecycleController;
            Object objF = nh.a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    lifecycleController = (LifecycleController) this.L$0;
                    try {
                        kotlin.c.b(obj);
                        lifecycleController.finish();
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        lifecycleController.finish();
                        throw th;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
            m1 m1Var = (m1) ((i0) this.L$0).getCoroutineContext().get(m1.X7);
            if (m1Var != null) {
                PausingDispatcher pausingDispatcher = new PausingDispatcher();
                LifecycleController lifecycleController2 = new LifecycleController(this.$this_whenStateAtLeast, this.$minState, pausingDispatcher.dispatchQueue, m1Var);
                try {
                    p<i0, mh.c<? super T>, Object> pVar = this.$block;
                    this.L$0 = lifecycleController2;
                    this.label = 1;
                    obj = hi.h.g(pausingDispatcher, pVar, this);
                    if (obj == objF) {
                        return objF;
                    }
                    lifecycleController = lifecycleController2;
                    lifecycleController.finish();
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    lifecycleController = lifecycleController2;
                    lifecycleController.finish();
                    throw th;
                }
            }
            throw new IllegalStateException("when[State] methods should have a parent job".toString());
        }
    }

    public static final <T> Object whenCreated(Lifecycle lifecycle, p<? super i0, ? super mh.c<? super T>, ? extends Object> pVar, mh.c<? super T> cVar) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.CREATED, pVar, cVar);
    }

    public static final <T> Object whenResumed(Lifecycle lifecycle, p<? super i0, ? super mh.c<? super T>, ? extends Object> pVar, mh.c<? super T> cVar) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.RESUMED, pVar, cVar);
    }

    public static final <T> Object whenStarted(Lifecycle lifecycle, p<? super i0, ? super mh.c<? super T>, ? extends Object> pVar, mh.c<? super T> cVar) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.STARTED, pVar, cVar);
    }

    public static final <T> Object whenStateAtLeast(Lifecycle lifecycle, Lifecycle.State state, p<? super i0, ? super mh.c<? super T>, ? extends Object> pVar, mh.c<? super T> cVar) {
        return hi.h.g(u0.c().r(), new AnonymousClass2(lifecycle, state, pVar, null), cVar);
    }
}
