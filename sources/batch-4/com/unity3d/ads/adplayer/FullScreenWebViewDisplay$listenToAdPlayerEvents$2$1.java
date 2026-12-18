package com.unity3d.ads.adplayer;

import androidx.lifecycle.LifecycleOwnerKt;
import hi.h;
import hi.i0;
import hi.j0;
import hi.n;
import ih.s;
import ki.c;
import ki.g;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: FullScreenWebViewDisplay.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@d(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1", f = "FullScreenWebViewDisplay.kt", l = {}, m = "invokeSuspend")
public final class FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1 extends SuspendLambda implements p<c<? super DisplayMessage>, mh.c<? super s>, Object> {
    public final /* synthetic */ n<s> $continuation;
    public int label;
    public final /* synthetic */ FullScreenWebViewDisplay this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1(FullScreenWebViewDisplay fullScreenWebViewDisplay, n<? super s> nVar, mh.c<? super FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1> cVar) {
        super(2, cVar);
        this.this$0 = fullScreenWebViewDisplay;
        this.$continuation = nVar;
    }

    public final mh.c<s> create(Object obj, mh.c<?> cVar) {
        return new FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1(this.this$0, this.$continuation, cVar);
    }

    public final Object invoke(c<? super DisplayMessage> cVar, mh.c<? super s> cVar2) {
        return ((FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1) create(cVar, cVar2)).invokeSuspend(s.a);
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: FullScreenWebViewDisplay.kt */
    @d(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1", f = "FullScreenWebViewDisplay.kt", l = {102}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<i0, mh.c<? super s>, Object> {
        public final /* synthetic */ n<s> $continuation;
        private /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ FullScreenWebViewDisplay this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(FullScreenWebViewDisplay fullScreenWebViewDisplay, n<? super s> nVar, mh.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.this$0 = fullScreenWebViewDisplay;
            this.$continuation = nVar;
        }

        public final mh.c<s> create(Object obj, mh.c<?> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$continuation, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(i0 i0Var, mh.c<? super s> cVar) {
            return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            i0 i0Var;
            Object objF = nh.a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    i0Var = (i0) this.L$0;
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                i0 i0Var2 = (i0) this.L$0;
                g displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                DisplayMessage.WebViewInstanceRequest webViewInstanceRequest = new DisplayMessage.WebViewInstanceRequest(this.this$0.opportunityId);
                this.L$0 = i0Var2;
                this.label = 1;
                if (displayMessages.emit(webViewInstanceRequest, this) == objF) {
                    return objF;
                }
                i0Var = i0Var2;
            }
            j0.f(i0Var);
            n<s> nVar = this.$continuation;
            Result.a aVar = Result.Companion;
            s sVar = s.a;
            nVar.resumeWith(Result.constructor-impl(sVar));
            return sVar;
        }
    }

    public final Object invokeSuspend(Object obj) {
        nh.a.f();
        if (this.label == 0) {
            kotlin.c.b(obj);
            h.d(LifecycleOwnerKt.getLifecycleScope(this.this$0), this.this$0.getDispatchers().getDefault(), null, new AnonymousClass1(this.this$0, this.$continuation, null), 2, null);
            return s.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
