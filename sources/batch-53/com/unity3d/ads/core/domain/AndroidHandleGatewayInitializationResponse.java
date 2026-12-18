package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.manager.TransactionEventManager;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import com.unity3d.ads.core.data.repository.SessionRepository;
import gatewayprotocol.v1.InitializationResponseOuterClass;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import hi.h;
import hi.i0;
import ih.s;
import io.bidmachine.media3.extractor.ts.TsExtractor;
import java.util.List;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: AndroidHandleGatewayInitializationResponse.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class AndroidHandleGatewayInitializationResponse implements HandleGatewayInitializationResponse {
    private final i0 sdkScope;
    private final SessionRepository sessionRepository;
    private final TransactionEventManager transactionEventManager;
    private final TriggerInitializationCompletedRequest triggerInitializationCompletedRequest;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayInitializationResponse$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidHandleGatewayInitializationResponse.kt */
    @d(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayInitializationResponse$invoke$2", f = "AndroidHandleGatewayInitializationResponse.kt", l = {TsExtractor.TS_STREAM_TYPE_H265}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public int label;

        public AnonymousClass2(c<? super AnonymousClass2> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidHandleGatewayInitializationResponse.this.new AnonymousClass2(cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                TriggerInitializationCompletedRequest triggerInitializationCompletedRequest = AndroidHandleGatewayInitializationResponse.this.triggerInitializationCompletedRequest;
                this.label = 1;
                if (triggerInitializationCompletedRequest.invoke(this) == objF) {
                    return objF;
                }
            }
            return s.a;
        }
    }

    public AndroidHandleGatewayInitializationResponse(TransactionEventManager transactionEventManager, TriggerInitializationCompletedRequest triggerInitializationCompletedRequest, SessionRepository sessionRepository, i0 i0Var) {
        wh.p.g(transactionEventManager, "transactionEventManager");
        wh.p.g(triggerInitializationCompletedRequest, "triggerInitializationCompletedRequest");
        wh.p.g(sessionRepository, "sessionRepository");
        wh.p.g(i0Var, "sdkScope");
        this.transactionEventManager = transactionEventManager;
        this.triggerInitializationCompletedRequest = triggerInitializationCompletedRequest;
        this.sessionRepository = sessionRepository;
        this.sdkScope = i0Var;
    }

    @Override // com.unity3d.ads.core.domain.HandleGatewayInitializationResponse
    public Object invoke(InitializationResponseOuterClass.InitializationResponse initializationResponse, c<? super s> cVar) throws GatewayException {
        boolean z;
        if (!initializationResponse.hasError()) {
            SessionRepository sessionRepository = this.sessionRepository;
            NativeConfigurationOuterClass.NativeConfiguration nativeConfiguration = initializationResponse.getNativeConfiguration();
            wh.p.f(nativeConfiguration, "response.nativeConfiguration");
            sessionRepository.setNativeConfiguration(nativeConfiguration);
            if (initializationResponse.hasUniversalRequestUrl()) {
                String universalRequestUrl = initializationResponse.getUniversalRequestUrl();
                if (universalRequestUrl != null && universalRequestUrl.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    SessionRepository sessionRepository2 = this.sessionRepository;
                    String universalRequestUrl2 = initializationResponse.getUniversalRequestUrl();
                    wh.p.f(universalRequestUrl2, "response.universalRequestUrl");
                    sessionRepository2.setGatewayUrl(universalRequestUrl2);
                }
            }
            List scarEligibleFormats = this.sessionRepository.getScarEligibleFormats();
            List scarEligibleFormatsList = initializationResponse.getScarEligibleFormatsList();
            wh.p.f(scarEligibleFormatsList, "response.scarEligibleFormatsList");
            scarEligibleFormats.addAll(scarEligibleFormatsList);
            if (initializationResponse.getTriggerInitializationCompletedRequest()) {
                h.d(this.sdkScope, null, null, new AnonymousClass2(null), 3, null);
            }
            if (initializationResponse.getNativeConfiguration().getEnableIapEvent()) {
                this.transactionEventManager.invoke();
            }
            return s.a;
        }
        String errorText = initializationResponse.getError().getErrorText();
        wh.p.f(errorText, "response.error.errorText");
        throw new GatewayException(errorText, new IllegalStateException(initializationResponse.getError().getErrorText()), "gateway_initialization", initializationResponse.getError().getErrorText());
    }
}
