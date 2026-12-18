package com.unity3d.services.core.domain.task;

import ih.s;
import io.bidmachine.media3.extractor.ts.TsExtractor;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import mh.c;
import nh.a;
import oh.d;

/* JADX INFO: compiled from: InitializeStateError.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@d(c = "com.unity3d.services.core.domain.task.InitializeStateError", f = "InitializeStateError.kt", l = {TsExtractor.TS_STREAM_TYPE_H264}, m = "doWork-gIAlu-s")
public final class InitializeStateError$doWork$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InitializeStateError this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeStateError$doWork$1(InitializeStateError initializeStateError, c<? super InitializeStateError$doWork$1> cVar) {
        super(cVar);
        this.this$0 = initializeStateError;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM4doWorkgIAlus = this.this$0.m4doWorkgIAlus((InitializeStateError.Params) null, (c<? super Result<s>>) this);
        return objM4doWorkgIAlus == a.f() ? objM4doWorkgIAlus : Result.box-impl(objM4doWorkgIAlus);
    }
}
