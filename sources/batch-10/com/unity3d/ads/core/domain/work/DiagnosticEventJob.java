package com.unity3d.ads.core.domain.work;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.google.protobuf.ByteString;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataSource;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.datastore.UniversalRequestStoreOuterClass;
import com.unity3d.services.core.di.IServiceComponent;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import ih.h;
import kotlin.LazyThreadSafetyMode;
import kotlin.b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import mh.c;
import oh.d;
import vh.a;
import wh.p;
import wh.s;

/* JADX INFO: compiled from: DiagnosticEventJob.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class DiagnosticEventJob extends UniversalRequestJob {
    private final h diagnosticEventRequestWorkModifier$delegate;
    private final h getDiagnosticRequestPolicy$delegate;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.work.DiagnosticEventJob$doWork$1, reason: invalid class name */
    /* JADX INFO: compiled from: DiagnosticEventJob.kt */
    @d(c = "com.unity3d.ads.core.domain.work.DiagnosticEventJob", f = "DiagnosticEventJob.kt", l = {22, 25, 27}, m = "doWork")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Cue.TYPE_UNSET;
            return DiagnosticEventJob.this.doWork(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticEventJob(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        p.g(context, "context");
        p.g(workerParameters, "workerParams");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final String str = "other_req";
        this.getDiagnosticRequestPolicy$delegate = b.a(lazyThreadSafetyMode, new a<GetRequestPolicy>() { // from class: com.unity3d.ads.core.domain.work.DiagnosticEventJob$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetRequestPolicy, java.lang.Object] */
            public final GetRequestPolicy invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, s.b(GetRequestPolicy.class));
            }
        });
        final String str2 = "";
        this.diagnosticEventRequestWorkModifier$delegate = b.a(lazyThreadSafetyMode, new a<DiagnosticEventRequestWorkModifier>() { // from class: com.unity3d.ads.core.domain.work.DiagnosticEventJob$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.work.DiagnosticEventRequestWorkModifier, java.lang.Object] */
            public final DiagnosticEventRequestWorkModifier invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str2, s.b(DiagnosticEventRequestWorkModifier.class));
            }
        });
    }

    private final DiagnosticEventRequestWorkModifier getDiagnosticEventRequestWorkModifier() {
        return (DiagnosticEventRequestWorkModifier) this.diagnosticEventRequestWorkModifier$delegate.getValue();
    }

    private final GetRequestPolicy getGetDiagnosticRequestPolicy() {
        return (GetRequestPolicy) this.getDiagnosticRequestPolicy$delegate.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c3 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object doWork(c<? super ListenableWorker.Result> cVar) {
        AnonymousClass1 anonymousClass1;
        String string;
        DiagnosticEventJob diagnosticEventJob;
        DiagnosticEventJob diagnosticEventJob2;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i = anonymousClass1.label;
            if ((i & Cue.TYPE_UNSET) != 0) {
                anonymousClass1.label = i - Cue.TYPE_UNSET;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object objDoWork = anonymousClass1.result;
        Object objF = nh.a.f();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                string = (String) anonymousClass1.L$1;
                diagnosticEventJob = (DiagnosticEventJob) anonymousClass1.L$0;
                kotlin.c.b(objDoWork);
            } else if (i2 == 2) {
                diagnosticEventJob2 = (DiagnosticEventJob) anonymousClass1.L$0;
                kotlin.c.b(objDoWork);
                diagnosticEventJob2.setRequestPolicy(diagnosticEventJob2.getGetDiagnosticRequestPolicy().invoke());
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 3;
                objDoWork = super.doWork(anonymousClass1);
                if (objDoWork == objF) {
                    return objF;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(objDoWork);
            }
            return objDoWork;
        }
        kotlin.c.b(objDoWork);
        string = getWorkerParams().getInputData().getString("universalRequestId");
        if (string == null) {
            ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
            p.f(resultSuccess, "success()");
            return resultSuccess;
        }
        UniversalRequestDataSource universalRequestDataSource = getUniversalRequestDataSource();
        anonymousClass1.L$0 = this;
        anonymousClass1.L$1 = string;
        anonymousClass1.label = 1;
        objDoWork = universalRequestDataSource.get(anonymousClass1);
        if (objDoWork == objF) {
            return objF;
        }
        diagnosticEventJob = this;
        UniversalRequestOuterClass.UniversalRequest from = UniversalRequestOuterClass.UniversalRequest.parseFrom(((UniversalRequestStoreOuterClass.UniversalRequestStore) objDoWork).getUniversalRequestMapOrThrow(string));
        DiagnosticEventRequestWorkModifier diagnosticEventRequestWorkModifier = diagnosticEventJob.getDiagnosticEventRequestWorkModifier();
        p.f(from, "universalRequest");
        UniversalRequestOuterClass.UniversalRequest universalRequestInvoke = diagnosticEventRequestWorkModifier.invoke(from);
        UniversalRequestDataSource universalRequestDataSource2 = diagnosticEventJob.getUniversalRequestDataSource();
        ByteString byteString = universalRequestInvoke.toByteString();
        p.f(byteString, "modifiedUniversalRequest.toByteString()");
        anonymousClass1.L$0 = diagnosticEventJob;
        anonymousClass1.L$1 = null;
        anonymousClass1.label = 2;
        if (universalRequestDataSource2.set(string, byteString, anonymousClass1) == objF) {
            return objF;
        }
        diagnosticEventJob2 = diagnosticEventJob;
        diagnosticEventJob2.setRequestPolicy(diagnosticEventJob2.getGetDiagnosticRequestPolicy().invoke());
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 3;
        objDoWork = super.doWork(anonymousClass1);
        if (objDoWork == objF) {
            return objF;
        }
        return objDoWork;
    }
}
