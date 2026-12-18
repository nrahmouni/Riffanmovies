package com.unity3d.ads.core.domain.events;

import com.google.protobuf.ByteString;
import com.unity3d.ads.core.data.datasource.ByteStringDataSource;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.repository.TransactionEventRepository;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import gatewayprotocol.v1.TransactionEventRequestOuterClass;
import gatewayprotocol.v1.UniversalRequestKt;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import hi.i0;
import hi.j0;
import ih.s;
import ki.h;
import ki.r;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import nh.a;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: TransactionEventObserver.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class TransactionEventObserver {
    private final CoroutineDispatcher defaultDispatcher;
    private final GatewayClient gatewayClient;
    private final GetRequestPolicy getRequestPolicy;
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;
    private final ByteStringDataSource iapTransactionStore;
    private final h<Boolean> isRunning;
    private final TransactionEventRepository transactionEventRepository;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.events.TransactionEventObserver$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: TransactionEventObserver.kt */
    @d(c = "com.unity3d.ads.core.domain.events.TransactionEventObserver$invoke$2", f = "TransactionEventObserver.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public int label;

        public AnonymousClass2(c<? super AnonymousClass2> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return TransactionEventObserver.this.new AnonymousClass2(cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        /* JADX INFO: renamed from: com.unity3d.ads.core.domain.events.TransactionEventObserver$invoke$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: TransactionEventObserver.kt */
        @d(c = "com.unity3d.ads.core.domain.events.TransactionEventObserver$invoke$2$2", f = "TransactionEventObserver.kt", l = {44, 46, 55}, m = "invokeSuspend")
        public static final class C00092 extends SuspendLambda implements p<TransactionEventRequestOuterClass.TransactionEventRequest, c<? super s>, Object> {
            public /* synthetic */ Object L$0;
            public int label;
            public final /* synthetic */ TransactionEventObserver this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00092(TransactionEventObserver transactionEventObserver, c<? super C00092> cVar) {
                super(2, cVar);
                this.this$0 = transactionEventObserver;
            }

            public final c<s> create(Object obj, c<?> cVar) {
                C00092 c00092 = new C00092(this.this$0, cVar);
                c00092.L$0 = obj;
                return c00092;
            }

            public final Object invoke(TransactionEventRequestOuterClass.TransactionEventRequest transactionEventRequest, c<? super s> cVar) {
                return ((C00092) create(transactionEventRequest, cVar)).invokeSuspend(s.a);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0085 */
            /* JADX WARN: Code duplicated, block: B:22:0x00ab */
            public final Object invokeSuspend(Object obj) {
                UniversalRequestOuterClass.UniversalRequest universalRequest;
                ByteStringDataSource byteStringDataSource;
                ByteString byteString;
                Object objF = a.f();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                kotlin.c.b(obj);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            universalRequest = (UniversalRequestOuterClass.UniversalRequest) this.L$0;
                            kotlin.c.b(obj);
                            if (((UniversalResponseOuterClass.UniversalResponse) obj).getError() != null) {
                                byteStringDataSource = this.this$0.iapTransactionStore;
                                byteString = universalRequest.getSharedData().getTimestamps().getTimestamp().toByteString();
                                wh.p.f(byteString, "fullRequest.sharedData.t….timestamp.toByteString()");
                                this.L$0 = null;
                                this.label = 3;
                                if (byteStringDataSource.set(byteString, this) == objF) {
                                    return objF;
                                }
                            }
                        }
                    } else {
                        kotlin.c.b(obj);
                    }
                    return s.a;
                }
                kotlin.c.b(obj);
                TransactionEventRequestOuterClass.TransactionEventRequest transactionEventRequest = (TransactionEventRequestOuterClass.TransactionEventRequest) this.L$0;
                UniversalRequestKt universalRequestKt = UniversalRequestKt.INSTANCE;
                UniversalRequestKt.PayloadKt.Dsl.Companion companion = UniversalRequestKt.PayloadKt.Dsl.Companion;
                UniversalRequestOuterClass.UniversalRequest.Payload.Builder builderNewBuilder = UniversalRequestOuterClass.UniversalRequest.Payload.newBuilder();
                wh.p.f(builderNewBuilder, "newBuilder()");
                UniversalRequestKt.PayloadKt.Dsl dsl_create = companion._create(builderNewBuilder);
                dsl_create.setTransactionEventRequest(transactionEventRequest);
                UniversalRequestOuterClass.UniversalRequest.Payload payload_build = dsl_create._build();
                GetUniversalRequestForPayLoad getUniversalRequestForPayLoad = this.this$0.getUniversalRequestForPayLoad;
                this.label = 1;
                obj = getUniversalRequestForPayLoad.invoke(payload_build, this);
                if (obj == objF) {
                    return objF;
                }
                universalRequest = (UniversalRequestOuterClass.UniversalRequest) obj;
                GatewayClient gatewayClient = this.this$0.gatewayClient;
                RequestPolicy requestPolicyInvoke = this.this$0.getRequestPolicy.invoke();
                OperationType operationType = OperationType.TRANSACTION_EVENT;
                this.L$0 = universalRequest;
                this.label = 2;
                obj = GatewayClient.DefaultImpls.request$default(gatewayClient, null, universalRequest, requestPolicyInvoke, operationType, this, 1, null);
                if (obj == objF) {
                    return objF;
                }
                if (((UniversalResponseOuterClass.UniversalResponse) obj).getError() != null) {
                    byteStringDataSource = this.this$0.iapTransactionStore;
                    byteString = universalRequest.getSharedData().getTimestamps().getTimestamp().toByteString();
                    wh.p.f(byteString, "fullRequest.sharedData.t….timestamp.toByteString()");
                    this.L$0 = null;
                    this.label = 3;
                    if (byteStringDataSource.set(byteString, this) == objF) {
                        return objF;
                    }
                }
                return s.a;
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object value;
            Boolean bool;
            a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                h hVar = TransactionEventObserver.this.isRunning;
                do {
                    value = hVar.getValue();
                    bool = (Boolean) value;
                    bool.booleanValue();
                } while (!hVar.a(value, oh.a.a(true)));
                if (bool.booleanValue()) {
                    return s.a;
                }
                ki.d.w(ki.d.z(TransactionEventObserver.this.transactionEventRepository.getTransactionEvents(), new C00092(TransactionEventObserver.this, null)), j0.a(TransactionEventObserver.this.defaultDispatcher));
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public TransactionEventObserver(GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, CoroutineDispatcher coroutineDispatcher, TransactionEventRepository transactionEventRepository, GatewayClient gatewayClient, GetRequestPolicy getRequestPolicy, ByteStringDataSource byteStringDataSource) {
        wh.p.g(getUniversalRequestForPayLoad, "getUniversalRequestForPayLoad");
        wh.p.g(coroutineDispatcher, "defaultDispatcher");
        wh.p.g(transactionEventRepository, "transactionEventRepository");
        wh.p.g(gatewayClient, "gatewayClient");
        wh.p.g(getRequestPolicy, "getRequestPolicy");
        wh.p.g(byteStringDataSource, "iapTransactionStore");
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.defaultDispatcher = coroutineDispatcher;
        this.transactionEventRepository = transactionEventRepository;
        this.gatewayClient = gatewayClient;
        this.getRequestPolicy = getRequestPolicy;
        this.iapTransactionStore = byteStringDataSource;
        this.isRunning = r.a(Boolean.FALSE);
    }

    public final Object invoke(c<? super s> cVar) {
        Object objG = hi.h.g(this.defaultDispatcher, new AnonymousClass2(null), cVar);
        return objG == a.f() ? objG : s.a;
    }
}
