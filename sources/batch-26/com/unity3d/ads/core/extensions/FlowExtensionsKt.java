package com.unity3d.ads.core.extensions;

import com.safedk.android.utils.LimitedConcurrentHashMap;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import hi.h;
import hi.i0;
import hi.o0;
import ih.s;
import ji.j;
import ji.m;
import ki.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.AdaptedFunctionReference;
import mh.c;
import oh.d;
import vh.a;
import vh.p;

/* JADX INFO: compiled from: FlowExtensions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class FlowExtensionsKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1, reason: invalid class name */
    /* JADX INFO: compiled from: FlowExtensions.kt */
    @d(c = "com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1", f = "FlowExtensions.kt", l = {LimitedConcurrentHashMap.a, 17}, m = "invokeSuspend")
    public static final class AnonymousClass1<T> extends SuspendLambda implements p<j<? super T>, c<? super s>, Object> {
        public final /* synthetic */ boolean $active;
        public final /* synthetic */ p<a<s>, c<? super s>, Object> $block;
        public final /* synthetic */ b<T> $this_timeoutAfter;
        public final /* synthetic */ long $timeoutMillis;
        private /* synthetic */ Object L$0;
        public int label;

        /* JADX INFO: renamed from: com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: FlowExtensions.kt */
        public /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements a<s> {
            public AnonymousClass2(Object obj) {
                super(0, obj, j.class, MRAIDPresenter.CLOSE, "close(Ljava/lang/Throwable;)Z", 8);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m15invoke();
                return s.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m15invoke() {
                m.a.a((j) ((AdaptedFunctionReference) this).receiver, null, 1, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(long j, boolean z, p<? super a<s>, ? super c<? super s>, ? extends Object> pVar, b<? extends T> bVar, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$timeoutMillis = j;
            this.$active = z;
            this.$block = pVar;
            this.$this_timeoutAfter = bVar;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$timeoutMillis, this.$active, this.$block, this.$this_timeoutAfter, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(j<? super T> jVar, c<? super s> cVar) {
            return ((AnonymousClass1) create(jVar, cVar)).invokeSuspend(s.a);
        }

        /* JADX INFO: renamed from: com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: FlowExtensions.kt */
        @d(c = "com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1$1", f = "FlowExtensions.kt", l = {10}, m = "invokeSuspend")
        public static final class C00101 extends SuspendLambda implements p<i0, c<? super s>, Object> {
            public final /* synthetic */ j<T> $$this$channelFlow;
            public final /* synthetic */ b<T> $this_timeoutAfter;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00101(b<? extends T> bVar, j<? super T> jVar, c<? super C00101> cVar) {
                super(2, cVar);
                this.$this_timeoutAfter = bVar;
                this.$$this$channelFlow = jVar;
            }

            public final c<s> create(Object obj, c<?> cVar) {
                return new C00101(this.$this_timeoutAfter, this.$$this$channelFlow, cVar);
            }

            public final Object invoke(i0 i0Var, c<? super s> cVar) {
                return ((C00101) create(i0Var, cVar)).invokeSuspend(s.a);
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
                    b<T> bVar = this.$this_timeoutAfter;
                    final j<T> jVar = this.$$this$channelFlow;
                    ki.c cVar = new ki.c() { // from class: com.unity3d.ads.core.extensions.FlowExtensionsKt.timeoutAfter.1.1.1
                        public final Object emit(T t, c<? super s> cVar2) {
                            Object objW = jVar.w(t, cVar2);
                            return objW == nh.a.f() ? objW : s.a;
                        }
                    };
                    this.label = 1;
                    if (bVar.collect(cVar, this) == objF) {
                        return objF;
                    }
                }
                m.a.a(this.$$this$channelFlow, null, 1, null);
                return s.a;
            }
        }

        public final Object invokeSuspend(Object obj) {
            j jVar;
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
                    jVar = (j) this.L$0;
                    kotlin.c.b(obj);
                }
                return s.a;
            }
            kotlin.c.b(obj);
            jVar = (j) this.L$0;
            h.d(jVar, null, null, new C00101(this.$this_timeoutAfter, jVar, null), 3, null);
            long j = this.$timeoutMillis;
            this.L$0 = jVar;
            this.label = 1;
            if (o0.a(j, this) == objF) {
                return objF;
            }
            if (this.$active) {
                p<a<s>, c<? super s>, Object> pVar = this.$block;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(jVar);
                this.L$0 = null;
                this.label = 2;
                if (pVar.invoke(anonymousClass2, this) == objF) {
                    return objF;
                }
            }
            return s.a;
        }
    }

    public static final <T> b<T> timeoutAfter(b<? extends T> bVar, long j, boolean z, p<? super a<s>, ? super c<? super s>, ? extends Object> pVar) {
        wh.p.g(bVar, "<this>");
        wh.p.g(pVar, "block");
        return ki.d.h(new AnonymousClass1(j, z, pVar, bVar, null));
    }

    public static /* synthetic */ b timeoutAfter$default(b bVar, long j, boolean z, p pVar, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return timeoutAfter(bVar, j, z, pVar);
    }
}
