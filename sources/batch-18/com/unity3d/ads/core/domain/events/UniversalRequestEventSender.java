package com.unity3d.ads.core.domain.events;

import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import ih.s;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import mh.c;
import nh.a;
import oh.d;
import wh.p;

/* JADX INFO: compiled from: UniversalRequestEventSender.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class UniversalRequestEventSender {
    private final GatewayClient gatewayClient;
    private final HandleGatewayEventResponse handleGatewayEventResponse;
    private final UniversalRequestTtlValidator universalRequestTtlValidator;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.events.UniversalRequestEventSender$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: UniversalRequestEventSender.kt */
    @d(c = "com.unity3d.ads.core.domain.events.UniversalRequestEventSender", f = "UniversalRequestEventSender.kt", l = {21, 35}, m = "invoke")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UniversalRequestEventSender.this.invoke(null, null, this);
        }
    }

    public UniversalRequestEventSender(GatewayClient gatewayClient, HandleGatewayEventResponse handleGatewayEventResponse, UniversalRequestTtlValidator universalRequestTtlValidator) {
        p.g(gatewayClient, "gatewayClient");
        p.g(handleGatewayEventResponse, "handleGatewayEventResponse");
        p.g(universalRequestTtlValidator, "universalRequestTtlValidator");
        this.gatewayClient = gatewayClient;
        this.handleGatewayEventResponse = handleGatewayEventResponse;
        this.universalRequestTtlValidator = universalRequestTtlValidator;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [gatewayprotocol.v1.UniversalRequestOuterClass$UniversalRequest] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [com.unity3d.ads.core.domain.events.UniversalRequestEventSender] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final Object invoke(UniversalRequestOuterClass.UniversalRequest universalRequest, RequestPolicy requestPolicy, c<? super s> cVar) {
        AnonymousClass1 anonymousClass1;
        Throwable th;
        Object obj;
        ?? r12;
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
        Object objRequest$default = anonymousClass1.result;
        Object objF = a.f();
        int i2 = anonymousClass1.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    UniversalRequestEventSender universalRequestEventSender = (UniversalRequestEventSender) anonymousClass1.L$0;
                    kotlin.c.b(objRequest$default);
                    universalRequest = universalRequestEventSender;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.c.b(objRequest$default);
                }
                return s.a;
            }
            kotlin.c.b(objRequest$default);
            if (!this.universalRequestTtlValidator.invoke(universalRequest, requestPolicy)) {
                return s.a;
            }
            try {
                Result.a aVar = Result.Companion;
                GatewayClient gatewayClient = this.gatewayClient;
                OperationType operationType = OperationType.UNIVERSAL_EVENT;
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 1;
                objRequest$default = GatewayClient.DefaultImpls.request$default(gatewayClient, null, universalRequest, requestPolicy, operationType, anonymousClass1, 1, null);
                if (objRequest$default == objF) {
                    return objF;
                }
                universalRequest = this;
            } catch (Throwable th2) {
                th = th2;
                universalRequest = this;
                Result.a aVar2 = Result.Companion;
                obj = Result.constructor-impl(kotlin.c.a(th));
                r12 = universalRequest;
            }
            obj = Result.constructor-impl((UniversalResponseOuterClass.UniversalResponse) objRequest$default);
            r12 = universalRequest;
        } catch (Throwable th3) {
            th = th3;
        }
        if (Result.exceptionOrNull-impl(obj) instanceof GatewayException) {
            return s.a;
        }
        HandleGatewayEventResponse handleGatewayEventResponse = r12.handleGatewayEventResponse;
        kotlin.c.b(obj);
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
        if (handleGatewayEventResponse.invoke((UniversalResponseOuterClass.UniversalResponse) obj, anonymousClass1) == objF) {
            return objF;
        }
        return s.a;
    }
}
