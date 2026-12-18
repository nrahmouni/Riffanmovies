package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.InitializeEventsMetricSender;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.domain.task.BaseParams;
import com.unity3d.services.core.request.metrics.Metric;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import ih.s;
import io.bidmachine.media3.common.C;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.jvm.internal.Ref;
import mh.c;
import nh.a;
import wh.p;

/* JADX INFO: compiled from: MetricTask.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class MetricTask<P extends BaseParams, R> implements BaseTask<P, R> {
    private long duration;
    private String taskStatus = "unknown";

    private final int getStatePrefixLength() {
        return 15;
    }

    public String getMetricName() {
        return null;
    }

    /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
    public Object m4invokegIAlus(P p, c<? super Result<? extends R>> cVar) {
        return m3invokegIAlus$suspendImpl(this, p, cVar);
    }

    private final Metric getMetric() {
        return new Metric(getMetricName(), Long.valueOf(this.duration), getMetricTagsForState());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX INFO: renamed from: invoke-gIAlu-s$suspendImpl, reason: not valid java name */
    public static /* synthetic */ Object m3invokegIAlus$suspendImpl(MetricTask<? super P, R> metricTask, P p, c<? super Result<? extends R>> cVar) {
        MetricTask$invoke$1 metricTask$invoke$1;
        long jNanoTime;
        MetricTask<? super P, R> metricTask2;
        Ref.ObjectRef objectRef;
        TimeUnit timeUnit;
        Object obj;
        Ref.ObjectRef objectRef2;
        if (cVar instanceof MetricTask$invoke$1) {
            metricTask$invoke$1 = (MetricTask$invoke$1) cVar;
            int i = metricTask$invoke$1.label;
            if ((i & C.VIDEO_CHANGE_FRAME_RATE_STRATEGY_OFF) != 0) {
                metricTask$invoke$1.label = i - C.VIDEO_CHANGE_FRAME_RATE_STRATEGY_OFF;
            } else {
                metricTask$invoke$1 = new MetricTask$invoke$1(metricTask, cVar);
            }
        } else {
            metricTask$invoke$1 = new MetricTask$invoke$1(metricTask, cVar);
        }
        Object obj2 = metricTask$invoke$1.result;
        Object objF = a.f();
        int i2 = metricTask$invoke$1.label;
        if (i2 == 0) {
            kotlin.c.b(obj2);
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            jNanoTime = System.nanoTime();
            metricTask$invoke$1.L$0 = metricTask;
            metricTask$invoke$1.L$1 = objectRef3;
            metricTask$invoke$1.L$2 = objectRef3;
            metricTask$invoke$1.L$3 = metricTask;
            metricTask$invoke$1.L$4 = timeUnit2;
            metricTask$invoke$1.J$0 = jNanoTime;
            metricTask$invoke$1.label = 1;
            Object obj3 = BaseTask.DefaultImpls.invoke-gIAlu-s(metricTask, p, metricTask$invoke$1);
            if (obj3 == objF) {
                return objF;
            }
            metricTask2 = metricTask;
            objectRef = objectRef3;
            timeUnit = timeUnit2;
            obj = obj3;
            objectRef2 = objectRef;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j = metricTask$invoke$1.J$0;
            timeUnit = (TimeUnit) metricTask$invoke$1.L$4;
            MetricTask<? super P, R> metricTask3 = (MetricTask) metricTask$invoke$1.L$3;
            objectRef = (Ref.ObjectRef) metricTask$invoke$1.L$2;
            Ref.ObjectRef objectRef4 = (Ref.ObjectRef) metricTask$invoke$1.L$1;
            metricTask2 = (MetricTask) metricTask$invoke$1.L$0;
            kotlin.c.b(obj2);
            obj = ((Result) obj2).unbox-impl();
            metricTask = metricTask3;
            objectRef2 = objectRef4;
            jNanoTime = j;
        }
        objectRef.element = obj;
        s sVar = s.a;
        ((MetricTask) metricTask).duration = timeUnit.toMillis(System.nanoTime() - jNanoTime);
        metricTask2.captureMetric(objectRef2.element);
        return objectRef2.element;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getMetricNameForInitializeTask(String str) {
        p.g(str, "name");
        return "native_" + str + "_task_" + this.taskStatus + "_time";
    }

    public final String getMetricNameForTask(Object obj) {
        p.g(obj, "task");
        String simpleName = obj.getClass().getSimpleName();
        p.f(simpleName, "className");
        if (simpleName.length() == 0) {
            return null;
        }
        p.f(simpleName, "className");
        String strSubstring = simpleName.substring(getStatePrefixLength());
        p.f(strSubstring, "this as java.lang.String).substring(startIndex)");
        String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
        p.f(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        StringBuilder sb = new StringBuilder(7 + lowerCase.length() + 6);
        sb.append("native_");
        sb.append(lowerCase);
        sb.append("_state");
        return sb.toString();
    }

    public final String getTaskStatus() {
        return this.taskStatus;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setTaskStatus(String str) {
        p.g(str, "<set-?>");
        this.taskStatus = str;
    }

    private final void captureMetric(Object obj) {
        String str;
        if (Result.isSuccess-impl(obj)) {
            str = "success";
        } else {
            str = "failure";
        }
        this.taskStatus = str;
        sendMetric();
    }

    private final Map<String, String> getMetricTagsForState() {
        Map<String, String> retryTags = InitializeEventsMetricSender.getInstance().getRetryTags();
        p.f(retryTags, "getInstance().retryTags");
        return retryTags;
    }

    private final SDKMetricsSender getSDKMetrics() {
        return (SDKMetricsSender) getServiceProvider().getRegistry().getService("", wh.s.b(SDKMetricsSender.class));
    }

    private final void sendMetric() {
        boolean z;
        String metricName = getMetricName();
        if (metricName != null && metricName.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return;
        }
        getSDKMetrics().sendMetric(getMetric());
    }

    public IServiceProvider getServiceProvider() {
        return BaseTask.DefaultImpls.getServiceProvider(this);
    }
}
