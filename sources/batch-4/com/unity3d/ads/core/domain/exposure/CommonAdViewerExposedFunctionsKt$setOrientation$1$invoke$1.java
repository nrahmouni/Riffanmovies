package com.unity3d.ads.core.domain.exposure;

import com.vungle.ads.internal.protos.Sdk;
import ih.s;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import mh.c;
import oh.d;

/* JADX INFO: compiled from: CommonAdViewerExposedFunctions.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@d(c = "com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$setOrientation$1", f = "CommonAdViewerExposedFunctions.kt", l = {Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE}, m = "invoke")
public final class CommonAdViewerExposedFunctionsKt$setOrientation$1$invoke$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CommonAdViewerExposedFunctionsKt.C00841 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonAdViewerExposedFunctionsKt$setOrientation$1$invoke$1(CommonAdViewerExposedFunctionsKt.C00841 c00841, c<? super CommonAdViewerExposedFunctionsKt$setOrientation$1$invoke$1> cVar) {
        super(cVar);
        this.this$0 = c00841;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.invoke((Object[]) null, (c<? super s>) this);
    }
}
