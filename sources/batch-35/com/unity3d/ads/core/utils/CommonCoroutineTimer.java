package com.unity3d.ads.core.utils;

import hi.h;
import hi.i0;
import hi.i2;
import hi.j0;
import hi.m1;
import hi.o0;
import hi.z;
import ih.s;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import oh.d;
import vh.a;
import vh.p;

/* JADX INFO: compiled from: CommonCoroutineTimer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class CommonCoroutineTimer implements CoroutineTimer {
    private final CoroutineDispatcher dispatcher;
    private final z job;
    private final i0 scope;

    /* JADX INFO: renamed from: com.unity3d.ads.core.utils.CommonCoroutineTimer$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: CommonCoroutineTimer.kt */
    @d(c = "com.unity3d.ads.core.utils.CommonCoroutineTimer$start$1", f = "CommonCoroutineTimer.kt", l = {21, 24}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ a<s> $action;
        public final /* synthetic */ long $delayStartMillis;
        public final /* synthetic */ long $repeatMillis;
        private /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, a<s> aVar, long j2, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$delayStartMillis = j;
            this.$action = aVar;
            this.$repeatMillis = j2;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$delayStartMillis, this.$action, this.$repeatMillis, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            i0 i0Var;
            Object objF = nh.a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1 || i == 2) {
                    i0Var = (i0) this.L$0;
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                i0Var = (i0) this.L$0;
                long j = this.$delayStartMillis;
                this.L$0 = i0Var;
                this.label = 1;
                if (o0.a(j, this) == objF) {
                    return objF;
                }
            }
            while (j0.g(i0Var)) {
                this.$action.invoke();
                long j2 = this.$repeatMillis;
                this.L$0 = i0Var;
                this.label = 2;
                if (o0.a(j2, this) == objF) {
                    return objF;
                }
            }
            return s.a;
        }
    }

    public CommonCoroutineTimer(CoroutineDispatcher coroutineDispatcher) {
        wh.p.g(coroutineDispatcher, "dispatcher");
        this.dispatcher = coroutineDispatcher;
        z zVarB = i2.b(null, 1, null);
        this.job = zVarB;
        this.scope = j0.a(coroutineDispatcher.plus(zVarB));
    }

    public m1 start(long j, long j2, a<s> aVar) {
        wh.p.g(aVar, "action");
        return h.d(this.scope, this.dispatcher, null, new AnonymousClass1(j, aVar, j2, null), 2, null);
    }
}
