package androidx.lifecycle;

import hi.i0;
import hi.m1;
import ih.s;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import vh.p;

/* JADX INFO: compiled from: Lifecycle.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class LifecycleCoroutineScope implements i0 {
    public abstract /* synthetic */ kotlin.coroutines.d getCoroutineContext();

    public abstract Lifecycle getLifecycle$lifecycle_common();

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1, reason: invalid class name */
    /* JADX INFO: compiled from: Lifecycle.kt */
    @oh.d(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1", f = "Lifecycle.kt", l = {337}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<i0, mh.c<? super s>, Object> {
        public final /* synthetic */ p<i0, mh.c<? super s>, Object> $block;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(p<? super i0, ? super mh.c<? super s>, ? extends Object> pVar, mh.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$block = pVar;
        }

        public final mh.c<s> create(Object obj, mh.c<?> cVar) {
            return LifecycleCoroutineScope.this.new AnonymousClass1(this.$block, cVar);
        }

        public final Object invoke(i0 i0Var, mh.c<? super s> cVar) {
            return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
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
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                p<i0, mh.c<? super s>, Object> pVar = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenCreated(lifecycle$lifecycle_common, pVar, this) == objF) {
                    return objF;
                }
            }
            return s.a;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Lifecycle.kt */
    @oh.d(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1", f = "Lifecycle.kt", l = {375}, m = "invokeSuspend")
    public static final class C00311 extends SuspendLambda implements p<i0, mh.c<? super s>, Object> {
        public final /* synthetic */ p<i0, mh.c<? super s>, Object> $block;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C00311(p<? super i0, ? super mh.c<? super s>, ? extends Object> pVar, mh.c<? super C00311> cVar) {
            super(2, cVar);
            this.$block = pVar;
        }

        public final mh.c<s> create(Object obj, mh.c<?> cVar) {
            return LifecycleCoroutineScope.this.new C00311(this.$block, cVar);
        }

        public final Object invoke(i0 i0Var, mh.c<? super s> cVar) {
            return ((C00311) create(i0Var, cVar)).invokeSuspend(s.a);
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
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                p<i0, mh.c<? super s>, Object> pVar = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenResumed(lifecycle$lifecycle_common, pVar, this) == objF) {
                    return objF;
                }
            }
            return s.a;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Lifecycle.kt */
    @oh.d(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1", f = "Lifecycle.kt", l = {356}, m = "invokeSuspend")
    public static final class C00321 extends SuspendLambda implements p<i0, mh.c<? super s>, Object> {
        public final /* synthetic */ p<i0, mh.c<? super s>, Object> $block;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C00321(p<? super i0, ? super mh.c<? super s>, ? extends Object> pVar, mh.c<? super C00321> cVar) {
            super(2, cVar);
            this.$block = pVar;
        }

        public final mh.c<s> create(Object obj, mh.c<?> cVar) {
            return LifecycleCoroutineScope.this.new C00321(this.$block, cVar);
        }

        public final Object invoke(i0 i0Var, mh.c<? super s> cVar) {
            return ((C00321) create(i0Var, cVar)).invokeSuspend(s.a);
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
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                p<i0, mh.c<? super s>, Object> pVar = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenStarted(lifecycle$lifecycle_common, pVar, this) == objF) {
                    return objF;
                }
            }
            return s.a;
        }
    }

    public final m1 launchWhenCreated(p<? super i0, ? super mh.c<? super s>, ? extends Object> pVar) {
        wh.p.g(pVar, "block");
        return hi.h.d(this, null, null, new AnonymousClass1(pVar, null), 3, null);
    }

    public final m1 launchWhenResumed(p<? super i0, ? super mh.c<? super s>, ? extends Object> pVar) {
        wh.p.g(pVar, "block");
        return hi.h.d(this, null, null, new C00311(pVar, null), 3, null);
    }

    public final m1 launchWhenStarted(p<? super i0, ? super mh.c<? super s>, ? extends Object> pVar) {
        wh.p.g(pVar, "block");
        return hi.h.d(this, null, null, new C00321(pVar, null), 3, null);
    }
}
