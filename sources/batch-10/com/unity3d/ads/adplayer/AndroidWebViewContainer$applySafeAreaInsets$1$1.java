package com.unity3d.ads.adplayer;

import hi.i0;
import ih.s;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: AndroidWebViewContainer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@d(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer$applySafeAreaInsets$1$1", f = "AndroidWebViewContainer.kt", l = {}, m = "invokeSuspend")
public final class AndroidWebViewContainer$applySafeAreaInsets$1$1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
    public final /* synthetic */ String $js;
    private /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AndroidWebViewContainer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidWebViewContainer$applySafeAreaInsets$1$1(AndroidWebViewContainer androidWebViewContainer, String str, c<? super AndroidWebViewContainer$applySafeAreaInsets$1$1> cVar) {
        super(2, cVar);
        this.this$0 = androidWebViewContainer;
        this.$js = str;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        AndroidWebViewContainer$applySafeAreaInsets$1$1 androidWebViewContainer$applySafeAreaInsets$1$1 = new AndroidWebViewContainer$applySafeAreaInsets$1$1(this.this$0, this.$js, cVar);
        androidWebViewContainer$applySafeAreaInsets$1$1.L$0 = obj;
        return androidWebViewContainer$applySafeAreaInsets$1$1;
    }

    public final Object invoke(i0 i0Var, c<? super s> cVar) {
        return ((AndroidWebViewContainer$applySafeAreaInsets$1$1) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) {
        nh.a.f();
        if (this.label == 0) {
            kotlin.c.b(obj);
            AndroidWebViewContainer androidWebViewContainer = this.this$0;
            String str = this.$js;
            try {
                Result.a aVar = Result.Companion;
                androidWebViewContainer.getWebView().evaluateJavascript(str, null);
                Result.constructor-impl(s.a);
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                Result.constructor-impl(kotlin.c.a(th));
            }
            return s.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
