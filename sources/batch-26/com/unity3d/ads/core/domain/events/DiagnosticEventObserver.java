package com.unity3d.ads.core.domain.events;

import androidx.work.Constraints;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkRequest;
import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataSource;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad;
import com.unity3d.ads.core.domain.work.BackgroundWorker;
import com.unity3d.ads.core.domain.work.DiagnosticEventJob;
import com.unity3d.ads.core.domain.work.UniversalRequestWorkerData;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.UniversalRequestKt;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import hi.i0;
import hi.j0;
import ih.s;
import java.util.List;
import java.util.UUID;
import ki.h;
import ki.r;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import nh.a;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: DiagnosticEventObserver.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class DiagnosticEventObserver {
    private final BackgroundWorker backgroundWorker;
    private final CoroutineDispatcher defaultDispatcher;
    private final DiagnosticEventRepository diagnosticEventRepository;
    private final GetDiagnosticEventBatchRequest getDiagnosticEventBatchRequest;
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;
    private final h<Boolean> isRunning;
    private final UniversalRequestDataSource universalRequestDataSource;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.events.DiagnosticEventObserver$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: DiagnosticEventObserver.kt */
    @d(c = "com.unity3d.ads.core.domain.events.DiagnosticEventObserver$invoke$2", f = "DiagnosticEventObserver.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public int label;

        public AnonymousClass2(c<? super AnonymousClass2> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return DiagnosticEventObserver.this.new AnonymousClass2(cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        /* JADX INFO: renamed from: com.unity3d.ads.core.domain.events.DiagnosticEventObserver$invoke$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: DiagnosticEventObserver.kt */
        @d(c = "com.unity3d.ads.core.domain.events.DiagnosticEventObserver$invoke$2$2", f = "DiagnosticEventObserver.kt", l = {42, 45}, m = "invokeSuspend")
        public static final class C00082 extends SuspendLambda implements p<List<? extends DiagnosticEventRequestOuterClass.DiagnosticEvent>, c<? super s>, Object> {
            public /* synthetic */ Object L$0;
            public int label;
            public final /* synthetic */ DiagnosticEventObserver this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00082(DiagnosticEventObserver diagnosticEventObserver, c<? super C00082> cVar) {
                super(2, cVar);
                this.this$0 = diagnosticEventObserver;
            }

            public final c<s> create(Object obj, c<?> cVar) {
                C00082 c00082 = new C00082(this.this$0, cVar);
                c00082.L$0 = obj;
                return c00082;
            }

            public final Object invoke(List<DiagnosticEventRequestOuterClass.DiagnosticEvent> list, c<? super s> cVar) {
                return ((C00082) create(list, cVar)).invokeSuspend(s.a);
            }

            public final Object invokeSuspend(Object obj) {
                String str;
                Object objF = a.f();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            str = (String) this.L$0;
                            kotlin.c.b(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        kotlin.c.b(obj);
                    }
                    UniversalRequestWorkerData universalRequestWorkerData = new UniversalRequestWorkerData(str);
                    BackgroundWorker backgroundWorker = this.this$0.backgroundWorker;
                    Constraints constraintsBuild = new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build();
                    wh.p.f(constraintsBuild, "Builder()\n            .s…TED)\n            .build()");
                    WorkRequest workRequestBuild = ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(DiagnosticEventJob.class).setConstraints(constraintsBuild)).setInputData(universalRequestWorkerData.invoke())).addTag("UnityAdsBackgroundWorker")).build();
                    wh.p.f(workRequestBuild, "OneTimeWorkRequestBuilde…TAG)\n            .build()");
                    backgroundWorker.getWorkManager().enqueue((OneTimeWorkRequest) workRequestBuild);
                    return s.a;
                }
                kotlin.c.b(obj);
                List list = (List) this.L$0;
                UniversalRequestKt universalRequestKt = UniversalRequestKt.INSTANCE;
                DiagnosticEventObserver diagnosticEventObserver = this.this$0;
                UniversalRequestKt.PayloadKt.Dsl.Companion companion = UniversalRequestKt.PayloadKt.Dsl.Companion;
                UniversalRequestOuterClass.UniversalRequest.Payload.Builder builderNewBuilder = UniversalRequestOuterClass.UniversalRequest.Payload.newBuilder();
                wh.p.f(builderNewBuilder, "newBuilder()");
                UniversalRequestKt.PayloadKt.Dsl dsl_create = companion._create(builderNewBuilder);
                dsl_create.setDiagnosticEventRequest(diagnosticEventObserver.getDiagnosticEventBatchRequest.invoke(list));
                UniversalRequestOuterClass.UniversalRequest.Payload payload_build = dsl_create._build();
                GetUniversalRequestForPayLoad getUniversalRequestForPayLoad = this.this$0.getUniversalRequestForPayLoad;
                this.label = 1;
                obj = getUniversalRequestForPayLoad.invoke(payload_build, this);
                if (obj == objF) {
                    return objF;
                }
                String string = UUID.randomUUID().toString();
                wh.p.f(string, "randomUUID().toString()");
                UniversalRequestDataSource universalRequestDataSource = this.this$0.universalRequestDataSource;
                byte[] byteArray = ((UniversalRequestOuterClass.UniversalRequest) obj).toByteArray();
                wh.p.f(byteArray, "fullRequest.toByteArray()");
                ByteString byteString = ByteStringsKt.toByteString(byteArray);
                this.L$0 = string;
                this.label = 2;
                if (universalRequestDataSource.set(string, byteString, this) == objF) {
                    return objF;
                }
                str = string;
                UniversalRequestWorkerData universalRequestWorkerData2 = new UniversalRequestWorkerData(str);
                BackgroundWorker backgroundWorker2 = this.this$0.backgroundWorker;
                Constraints constraintsBuild2 = new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build();
                wh.p.f(constraintsBuild2, "Builder()\n            .s…TED)\n            .build()");
                WorkRequest workRequestBuild2 = ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(DiagnosticEventJob.class).setConstraints(constraintsBuild2)).setInputData(universalRequestWorkerData2.invoke())).addTag("UnityAdsBackgroundWorker")).build();
                wh.p.f(workRequestBuild2, "OneTimeWorkRequestBuilde…TAG)\n            .build()");
                backgroundWorker2.getWorkManager().enqueue((OneTimeWorkRequest) workRequestBuild2);
                return s.a;
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object value;
            Boolean bool;
            a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                h hVar = DiagnosticEventObserver.this.isRunning;
                do {
                    value = hVar.getValue();
                    bool = (Boolean) value;
                    bool.booleanValue();
                } while (!hVar.a(value, oh.a.a(true)));
                if (bool.booleanValue()) {
                    return s.a;
                }
                ki.d.w(ki.d.z(DiagnosticEventObserver.this.diagnosticEventRepository.getDiagnosticEvents(), new C00082(DiagnosticEventObserver.this, null)), j0.a(DiagnosticEventObserver.this.defaultDispatcher));
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public DiagnosticEventObserver(GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, GetDiagnosticEventBatchRequest getDiagnosticEventBatchRequest, CoroutineDispatcher coroutineDispatcher, DiagnosticEventRepository diagnosticEventRepository, UniversalRequestDataSource universalRequestDataSource, BackgroundWorker backgroundWorker) {
        wh.p.g(getUniversalRequestForPayLoad, "getUniversalRequestForPayLoad");
        wh.p.g(getDiagnosticEventBatchRequest, "getDiagnosticEventBatchRequest");
        wh.p.g(coroutineDispatcher, "defaultDispatcher");
        wh.p.g(diagnosticEventRepository, "diagnosticEventRepository");
        wh.p.g(universalRequestDataSource, "universalRequestDataSource");
        wh.p.g(backgroundWorker, "backgroundWorker");
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.getDiagnosticEventBatchRequest = getDiagnosticEventBatchRequest;
        this.defaultDispatcher = coroutineDispatcher;
        this.diagnosticEventRepository = diagnosticEventRepository;
        this.universalRequestDataSource = universalRequestDataSource;
        this.backgroundWorker = backgroundWorker;
        this.isRunning = r.a(Boolean.FALSE);
    }

    public final Object invoke(c<? super s> cVar) {
        Object objG = hi.h.g(this.defaultDispatcher, new AnonymousClass2(null), cVar);
        return objG == a.f() ? objG : s.a;
    }
}
