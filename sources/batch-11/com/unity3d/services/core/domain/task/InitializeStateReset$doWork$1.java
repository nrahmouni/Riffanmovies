package com.unity3d.services.core.domain.task;

import io.bidmachine.media3.common.C;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import mh.c;
import nh.a;
import oh.d;

/* JADX INFO: compiled from: InitializeStateReset.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@d(c = "com.unity3d.services.core.domain.task.InitializeStateReset", f = "InitializeStateReset.kt", l = {33}, m = "doWork-gIAlu-s$suspendImpl")
public final class InitializeStateReset$doWork$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InitializeStateReset this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeStateReset$doWork$1(InitializeStateReset initializeStateReset, c<? super InitializeStateReset$doWork$1> cVar) {
        super(cVar);
        this.this$0 = initializeStateReset;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= C.VIDEO_CHANGE_FRAME_RATE_STRATEGY_OFF;
        Object objM0doWorkgIAlus$suspendImpl = InitializeStateReset.m0doWorkgIAlus$suspendImpl(this.this$0, null, this);
        return objM0doWorkgIAlus$suspendImpl == a.f() ? objM0doWorkgIAlus$suspendImpl : Result.box-impl(objM0doWorkgIAlus$suspendImpl);
    }
}
