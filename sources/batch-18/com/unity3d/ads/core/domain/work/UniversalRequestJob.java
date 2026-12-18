package com.unity3d.ads.core.domain.work;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataSource;
import com.unity3d.ads.core.domain.events.UniversalRequestEventSender;
import com.unity3d.ads.datastore.UniversalRequestStoreOuterClass;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import com.unity3d.services.core.di.IServiceComponent;
import com.unity3d.services.core.di.IServiceProvider;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import ih.h;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import mh.c;
import oh.d;
import vh.a;
import wh.p;
import wh.s;

/* JADX INFO: compiled from: UniversalRequestJob.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class UniversalRequestJob extends CoroutineWorker implements IServiceComponent {
    public RequestPolicy requestPolicy;
    private final h universalRequestDataSource$delegate;
    private final h universalRequestEventSender$delegate;
    private final WorkerParameters workerParams;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.work.UniversalRequestJob$doWork$1, reason: invalid class name */
    /* JADX INFO: compiled from: UniversalRequestJob.kt */
    @d(c = "com.unity3d.ads.core.domain.work.UniversalRequestJob", f = "UniversalRequestJob.kt", l = {25, 28, 31}, m = "doWork$suspendImpl")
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
            this.label |= Integer.MIN_VALUE;
            return UniversalRequestJob.doWork$suspendImpl(UniversalRequestJob.this, this);
        }
    }

    public Object doWork(c<? super ListenableWorker.Result> cVar) {
        return doWork$suspendImpl(this, cVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UniversalRequestJob(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        p.g(context, "context");
        p.g(workerParameters, "workerParams");
        this.workerParams = workerParameters;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final String str = "";
        this.universalRequestEventSender$delegate = b.a(lazyThreadSafetyMode, new a<UniversalRequestEventSender>() { // from class: com.unity3d.ads.core.domain.work.UniversalRequestJob$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.events.UniversalRequestEventSender, java.lang.Object] */
            public final UniversalRequestEventSender invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, s.b(UniversalRequestEventSender.class));
            }
        });
        this.universalRequestDataSource$delegate = b.a(lazyThreadSafetyMode, new a<UniversalRequestDataSource>() { // from class: com.unity3d.ads.core.domain.work.UniversalRequestJob$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.data.datasource.UniversalRequestDataSource, java.lang.Object] */
            public final UniversalRequestDataSource invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, s.b(UniversalRequestDataSource.class));
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00bf */
    /* JADX WARN: Code duplicated, block: B:41:0x00d0 */
    /* JADX WARN: Code duplicated, block: B:43:0x00db */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.unity3d.ads.core.domain.work.UniversalRequestJob] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.unity3d.ads.core.domain.work.UniversalRequestJob, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.unity3d.ads.core.domain.work.UniversalRequestJob, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v8, types: [com.unity3d.ads.core.data.datasource.UniversalRequestDataSource] */
    public static /* synthetic */ Object doWork$suspendImpl(UniversalRequestJob universalRequestJob, c<? super ListenableWorker.Result> cVar) {
        AnonymousClass1 anonymousClass1;
        Object obj;
        ?? r8;
        ?? r2;
        ?? universalRequestDataSource;
        ?? r3;
        String str;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object obj2 = anonymousClass1.result;
        Object objF = nh.a.f();
        ?? r4 = anonymousClass1.label;
        try {
            if (r4 != 0) {
                if (r4 == 1) {
                    String str2 = (String) anonymousClass1.L$1;
                    UniversalRequestJob universalRequestJob2 = (UniversalRequestJob) anonymousClass1.L$0;
                    kotlin.c.b(obj2);
                    r3 = universalRequestJob2;
                    str = str2;
                } else if (r4 == 2) {
                    String str3 = (String) anonymousClass1.L$1;
                    UniversalRequestJob universalRequestJob3 = (UniversalRequestJob) anonymousClass1.L$0;
                    kotlin.c.b(obj2);
                    r4 = universalRequestJob3;
                    universalRequestJob = str3;
                    obj = Result.constructor-impl(ih.s.a);
                    r2 = r4;
                    r8 = universalRequestJob;
                    if (Result.isSuccess-impl(obj)) {
                        ListenableWorker.Result resultRetry = ListenableWorker.Result.retry();
                        p.f(resultRetry, "{\n            Result.retry()\n        }");
                        return resultRetry;
                    }
                    universalRequestDataSource = r2.getUniversalRequestDataSource();
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 3;
                    if (universalRequestDataSource.remove(r8, anonymousClass1) == objF) {
                        return objF;
                    }
                } else {
                    if (r4 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.c.b(obj2);
                }
                ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
                p.f(resultSuccess, "{\n            universalR…esult.success()\n        }");
                return resultSuccess;
            }
            kotlin.c.b(obj2);
            String string = ((UniversalRequestJob) universalRequestJob).workerParams.getInputData().getString(UniversalRequestWorkerData.KEY_UNIVERSAL_REQUEST_ID);
            if (string == null) {
                ListenableWorker.Result resultSuccess2 = ListenableWorker.Result.success();
                p.f(resultSuccess2, "success()");
                return resultSuccess2;
            }
            UniversalRequestDataSource universalRequestDataSource2 = universalRequestJob.getUniversalRequestDataSource();
            anonymousClass1.L$0 = universalRequestJob;
            anonymousClass1.L$1 = string;
            anonymousClass1.label = 1;
            Object obj3 = universalRequestDataSource2.get(anonymousClass1);
            if (obj3 == objF) {
                return objF;
            }
            r3 = universalRequestJob;
            str = string;
            obj2 = obj3;
            UniversalRequestOuterClass.UniversalRequest from = UniversalRequestOuterClass.UniversalRequest.parseFrom(((UniversalRequestStoreOuterClass.UniversalRequestStore) obj2).getUniversalRequestMapOrThrow(str));
            Result.a aVar = Result.Companion;
            UniversalRequestEventSender universalRequestEventSender = r3.getUniversalRequestEventSender();
            p.f(from, "universalRequest");
            RequestPolicy requestPolicy = r3.getRequestPolicy();
            anonymousClass1.L$0 = r3;
            anonymousClass1.L$1 = str;
            anonymousClass1.label = 2;
            r4 = r3;
            universalRequestJob = str;
            if (universalRequestEventSender.invoke(from, requestPolicy, anonymousClass1) == objF) {
                return objF;
            }
            obj = Result.constructor-impl(ih.s.a);
            r2 = r4;
            r8 = universalRequestJob;
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            obj = Result.constructor-impl(kotlin.c.a(th));
            r2 = r4;
            r8 = universalRequestJob;
        }
        if (Result.isSuccess-impl(obj)) {
            ListenableWorker.Result resultRetry2 = ListenableWorker.Result.retry();
            p.f(resultRetry2, "{\n            Result.retry()\n        }");
            return resultRetry2;
        }
        universalRequestDataSource = r2.getUniversalRequestDataSource();
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.label = 3;
        if (universalRequestDataSource.remove(r8, anonymousClass1) == objF) {
            return objF;
        }
        ListenableWorker.Result resultSuccess3 = ListenableWorker.Result.success();
        p.f(resultSuccess3, "{\n            universalR…esult.success()\n        }");
        return resultSuccess3;
    }

    public final RequestPolicy getRequestPolicy() {
        RequestPolicy requestPolicy = this.requestPolicy;
        if (requestPolicy != null) {
            return requestPolicy;
        }
        p.y("requestPolicy");
        return null;
    }

    public final UniversalRequestDataSource getUniversalRequestDataSource() {
        return (UniversalRequestDataSource) this.universalRequestDataSource$delegate.getValue();
    }

    public final UniversalRequestEventSender getUniversalRequestEventSender() {
        return (UniversalRequestEventSender) this.universalRequestEventSender$delegate.getValue();
    }

    public final WorkerParameters getWorkerParams() {
        return this.workerParams;
    }

    public final void setRequestPolicy(RequestPolicy requestPolicy) {
        p.g(requestPolicy, "<set-?>");
        this.requestPolicy = requestPolicy;
    }

    public IServiceProvider getServiceProvider() {
        return IServiceComponent.DefaultImpls.getServiceProvider(this);
    }
}
