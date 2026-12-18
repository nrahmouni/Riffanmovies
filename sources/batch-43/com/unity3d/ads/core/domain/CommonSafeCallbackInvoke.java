package com.unity3d.ads.core.domain;

import com.unity3d.services.core.misc.Utilities;
import hi.i0;
import hi.j;
import hi.j0;
import ih.s;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: CommonSafeCallbackInvoke.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class CommonSafeCallbackInvoke implements SafeCallbackInvoke {
    private final CoroutineDispatcher mainDispatcher;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonSafeCallbackInvoke$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: CommonSafeCallbackInvoke.kt */
    @d(c = "com.unity3d.ads.core.domain.CommonSafeCallbackInvoke$invoke$1", f = "CommonSafeCallbackInvoke.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ vh.a<s> $block;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(vh.a<s> aVar, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$block = aVar;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new AnonymousClass1(this.$block, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                Utilities.wrapCustomerListener(new a(this.$block));
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public CommonSafeCallbackInvoke(CoroutineDispatcher coroutineDispatcher) {
        wh.p.g(coroutineDispatcher, "mainDispatcher");
        this.mainDispatcher = coroutineDispatcher;
    }

    public void invoke(vh.a<s> aVar) {
        wh.p.g(aVar, "block");
        j.d(j0.a(this.mainDispatcher), null, null, new AnonymousClass1(aVar, null), 3, null);
    }
}
