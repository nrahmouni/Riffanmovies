package androidx.lifecycle;

import hi.i0;
import hi.p1;
import hi.u0;
import ih.s;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import vh.p;

/* JADX INFO: compiled from: Lifecycle.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class LifecycleCoroutineScopeImpl extends LifecycleCoroutineScope implements LifecycleEventObserver {
    private final kotlin.coroutines.d coroutineContext;
    private final Lifecycle lifecycle;

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1, reason: invalid class name */
    /* JADX INFO: compiled from: Lifecycle.kt */
    @oh.d(c = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1", f = "Lifecycle.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<i0, mh.c<? super s>, Object> {
        private /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(mh.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
        }

        public final mh.c<s> create(Object obj, mh.c<?> cVar) {
            AnonymousClass1 anonymousClass1 = LifecycleCoroutineScopeImpl.this.new AnonymousClass1(cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(i0 i0Var, mh.c<? super s> cVar) {
            return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                i0 i0Var = (i0) this.L$0;
                if (LifecycleCoroutineScopeImpl.this.getLifecycle$lifecycle_common().getCurrentState().compareTo(Lifecycle.State.INITIALIZED) >= 0) {
                    LifecycleCoroutineScopeImpl.this.getLifecycle$lifecycle_common().addObserver(LifecycleCoroutineScopeImpl.this);
                } else {
                    p1.d(i0Var.getCoroutineContext(), null, 1, null);
                }
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public LifecycleCoroutineScopeImpl(Lifecycle lifecycle, kotlin.coroutines.d dVar) {
        wh.p.g(lifecycle, "lifecycle");
        wh.p.g(dVar, "coroutineContext");
        this.lifecycle = lifecycle;
        this.coroutineContext = dVar;
        if (getLifecycle$lifecycle_common().getCurrentState() == Lifecycle.State.DESTROYED) {
            p1.d(getCoroutineContext(), null, 1, null);
        }
    }

    public kotlin.coroutines.d getCoroutineContext() {
        return this.coroutineContext;
    }

    public Lifecycle getLifecycle$lifecycle_common() {
        return this.lifecycle;
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        wh.p.g(lifecycleOwner, "source");
        wh.p.g(event, "event");
        if (getLifecycle$lifecycle_common().getCurrentState().compareTo(Lifecycle.State.DESTROYED) <= 0) {
            getLifecycle$lifecycle_common().removeObserver(this);
            p1.d(getCoroutineContext(), null, 1, null);
        }
    }

    public final void register() {
        hi.h.d(this, u0.c().r(), null, new AnonymousClass1(null), 2, null);
    }
}
