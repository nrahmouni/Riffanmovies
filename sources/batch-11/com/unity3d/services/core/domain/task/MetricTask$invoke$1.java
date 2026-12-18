package com.unity3d.services.core.domain.task;

import io.bidmachine.media3.common.C;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import mh.c;
import nh.a;
import oh.d;

/* JADX INFO: compiled from: MetricTask.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@d(c = "com.unity3d.services.core.domain.task.MetricTask", f = "MetricTask.kt", l = {24}, m = "invoke-gIAlu-s$suspendImpl")
public final class MetricTask$invoke$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MetricTask<P, R> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MetricTask$invoke$1(MetricTask<? super P, R> metricTask, c<? super MetricTask$invoke$1> cVar) {
        super(cVar);
        this.this$0 = metricTask;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= C.VIDEO_CHANGE_FRAME_RATE_STRATEGY_OFF;
        Object objM3invokegIAlus$suspendImpl = MetricTask.m3invokegIAlus$suspendImpl(this.this$0, null, this);
        return objM3invokegIAlus$suspendImpl == a.f() ? objM3invokegIAlus$suspendImpl : Result.box-impl(objM3invokegIAlus$suspendImpl);
    }
}
