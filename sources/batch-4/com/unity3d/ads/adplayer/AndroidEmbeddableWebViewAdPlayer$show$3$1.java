package com.unity3d.ads.adplayer;

import hi.i0;
import ih.s;
import java.util.Map;
import ki.q;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: AndroidEmbeddableWebViewAdPlayer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@d(c = "com.unity3d.ads.adplayer.AndroidEmbeddableWebViewAdPlayer$show$3$1", f = "AndroidEmbeddableWebViewAdPlayer.kt", l = {97, 98}, m = "invokeSuspend")
public final class AndroidEmbeddableWebViewAdPlayer$show$3$1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
    public final /* synthetic */ ShowOptions $showOptions;
    public int label;
    public final /* synthetic */ AndroidEmbeddableWebViewAdPlayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidEmbeddableWebViewAdPlayer$show$3$1(AndroidEmbeddableWebViewAdPlayer androidEmbeddableWebViewAdPlayer, ShowOptions showOptions, c<? super AndroidEmbeddableWebViewAdPlayer$show$3$1> cVar) {
        super(2, cVar);
        this.this$0 = androidEmbeddableWebViewAdPlayer;
        this.$showOptions = showOptions;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        return new AndroidEmbeddableWebViewAdPlayer$show$3$1(this.this$0, this.$showOptions, cVar);
    }

    public final Object invoke(i0 i0Var, c<? super s> cVar) {
        return ((AndroidEmbeddableWebViewAdPlayer$show$3$1) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = nh.a.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
            } else {
                kotlin.c.b(obj);
            }
            throw new KotlinNothingValueException();
        }
        kotlin.c.b(obj);
        WebViewAdPlayer webViewAdPlayer = this.this$0.webViewAdPlayer;
        Map unityAdsShowOptions = ((AndroidShowOptions) this.$showOptions).getUnityAdsShowOptions();
        this.label = 1;
        if (webViewAdPlayer.requestShow(unityAdsShowOptions, this) == objF) {
            return objF;
        }
        q appActive = this.this$0.lifecycleDataSource.getAppActive();
        final AndroidEmbeddableWebViewAdPlayer androidEmbeddableWebViewAdPlayer = this.this$0;
        ki.c cVar = new ki.c() { // from class: com.unity3d.ads.adplayer.AndroidEmbeddableWebViewAdPlayer$show$3$1.1
            public /* bridge */ /* synthetic */ Object emit(Object obj2, c cVar2) {
                return emit(((Boolean) obj2).booleanValue(), (c<? super s>) cVar2);
            }

            public final Object emit(boolean z, c<? super s> cVar2) {
                Object objSendFocusChange = androidEmbeddableWebViewAdPlayer.webViewAdPlayer.sendFocusChange(z, cVar2);
                return objSendFocusChange == nh.a.f() ? objSendFocusChange : s.a;
            }
        };
        this.label = 2;
        if (appActive.collect(cVar, this) == objF) {
            return objF;
        }
        throw new KotlinNothingValueException();
    }
}
