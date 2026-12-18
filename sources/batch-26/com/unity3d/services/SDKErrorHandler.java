package com.unity3d.services;

import com.unity3d.ads.core.configuration.AlternativeFlowReader;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.request.metrics.AdOperationMetric;
import com.unity3d.services.core.request.metrics.Metric;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import hi.g0;
import hi.h;
import hi.i0;
import hi.j0;
import ih.s;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.b;
import mh.c;
import nh.a;
import oh.d;
import vh.p;
import wh.i;

/* JADX INFO: compiled from: SDKErrorHandler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class SDKErrorHandler implements g0 {
    public static final Companion Companion = new Companion(null);
    public static final String UNITY_PACKAGE = "com.unity3d";
    public static final String UNKNOWN_FILE = "unknown";
    private final AlternativeFlowReader alternativeFlowReader;
    private final CoroutineDispatcher ioDispatcher;
    private final g0.b key;
    private final i0 scope;
    private final SDKMetricsSender sdkMetricsSender;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: compiled from: SDKErrorHandler.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.SDKErrorHandler$sendDiagnostic$1, reason: invalid class name */
    /* JADX INFO: compiled from: SDKErrorHandler.kt */
    @d(c = "com.unity3d.services.SDKErrorHandler$sendDiagnostic$1", f = "SDKErrorHandler.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ String $name;
        public final /* synthetic */ String $reason;
        public final /* synthetic */ String $scopeName;
        public final /* synthetic */ String $stackTrace;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, String str3, String str4, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$name = str;
            this.$reason = str2;
            this.$stackTrace = str3;
            this.$scopeName = str4;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return SDKErrorHandler.this.new AnonymousClass1(this.$name, this.$reason, this.$stackTrace, this.$scopeName, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                SendDiagnosticEvent.DefaultImpls.invoke$default(SDKErrorHandler.this.sendDiagnosticEvent, this.$name, null, kotlin.collections.a.k(new Pair[]{ih.i.a(AdOperationMetric.REASON, this.$reason), ih.i.a("reason_debug", this.$stackTrace), ih.i.a("coroutine_name", this.$scopeName)}), null, null, null, 58, null);
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public SDKErrorHandler(CoroutineDispatcher coroutineDispatcher, AlternativeFlowReader alternativeFlowReader, SendDiagnosticEvent sendDiagnosticEvent, SDKMetricsSender sDKMetricsSender) {
        wh.p.g(coroutineDispatcher, "ioDispatcher");
        wh.p.g(alternativeFlowReader, "alternativeFlowReader");
        wh.p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        wh.p.g(sDKMetricsSender, "sdkMetricsSender");
        this.ioDispatcher = coroutineDispatcher;
        this.alternativeFlowReader = alternativeFlowReader;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.sdkMetricsSender = sDKMetricsSender;
        this.scope = j0.h(j0.a(coroutineDispatcher), new b("SDKErrorHandler"));
        this.key = g0.W7;
    }

    private final String retrieveCoroutineName(kotlin.coroutines.d dVar) {
        String strR;
        b bVar = (b) dVar.get(b.b);
        return (bVar == null || (strR = bVar.r()) == null) ? "unknown" : strR;
    }

    private final void sendDiagnostic(String str, String str2, String str3, String str4) {
        h.d(this.scope, null, null, new AnonymousClass1(str, str2, str4, str3, null), 3, null);
    }

    private final void sendMetric(Metric metric) {
        this.sdkMetricsSender.sendMetric(metric);
    }

    /* JADX INFO: renamed from: getKey, reason: from bridge method before code generation */
    public g0.b m17getKey() {
        return this.key;
    }

    @Override // hi.g0
    public void handleException(kotlin.coroutines.d dVar, Throwable th) {
        String str;
        wh.p.g(dVar, "context");
        wh.p.g(th, "exception");
        String strRetrieveCoroutineName = retrieveCoroutineName(dVar);
        if (th instanceof NullPointerException) {
            str = "native_exception_npe";
        } else if (th instanceof OutOfMemoryError) {
            str = "native_exception_oom";
        } else if (th instanceof IllegalStateException) {
            str = "native_exception_ise";
        } else if (th instanceof SecurityException) {
            str = "native_exception_se";
        } else {
            str = th instanceof RuntimeException ? "native_exception_re" : "native_exception";
        }
        String str2 = str;
        boolean zInvoke = this.alternativeFlowReader.invoke();
        String strRetrieveUnityCrashValue = ExceptionExtensionsKt.retrieveUnityCrashValue(th);
        DeviceLog.error("Unity Ads SDK encountered an exception: " + strRetrieveUnityCrashValue);
        if (zInvoke) {
            sendDiagnostic(str2, strRetrieveUnityCrashValue, strRetrieveCoroutineName, ExceptionExtensionsKt.getShortenedStackTrace(th, 15));
        } else {
            sendMetric(new Metric(str2, strRetrieveUnityCrashValue, null, 4, null));
        }
    }

    public <R> R fold(R r, p<? super R, ? super kotlin.coroutines.d.b, ? extends R> pVar) {
        return (R) g0.a.a(this, r, pVar);
    }

    public <E extends kotlin.coroutines.d.b> E get(kotlin.coroutines.d.c<E> cVar) {
        return (E) g0.a.b(this, cVar);
    }

    public kotlin.coroutines.d minusKey(kotlin.coroutines.d.c<?> cVar) {
        return g0.a.c(this, cVar);
    }

    public kotlin.coroutines.d plus(kotlin.coroutines.d dVar) {
        return g0.a.d(this, dVar);
    }
}
