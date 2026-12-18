package com.unity3d.ads.core.domain;

import com.unity3d.ads.UnityAds;
import com.unity3d.ads.core.data.manager.SDKPropertiesManager;
import com.unity3d.ads.core.data.manager.StorageManager;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import com.unity3d.ads.core.data.model.exception.InitializationException;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.events.EventObservers;
import com.unity3d.ads.core.domain.om.InitializeOMSDK;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import com.unity3d.services.core.configuration.ConfigurationReader;
import com.unity3d.services.core.log.DeviceLog;
import fi.x;
import gatewayprotocol.v1.InitializationResponseOuterClass;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import gi.j;
import hi.h;
import hi.i0;
import ih.s;
import java.util.Map;
import jh.k0;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.TimeoutKt;
import mh.c;
import oh.d;
import vh.p;
import wh.i;

/* JADX INFO: compiled from: AndroidInitializeBoldSDK.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class AndroidInitializeBoldSDK implements InitializeBoldSDK {
    public static final Companion Companion = new Companion(null);
    public static final String MSG_GATEWAY_DENIED = "Gateway communication failure";
    public static final String MSG_NETWORK = "Network";
    public static final String MSG_TIMEOUT = "Timeout";
    public static final String MSG_UNKNOWN = "Initialization failure";
    private final CleanAssets cleanAssets;
    private final CoroutineDispatcher defaultDispatcher;
    private final DiagnosticEventRepository diagnosticEventRepository;
    private final EventObservers eventObservers;
    private final GatewayClient gatewayClient;
    private final GetGameId getGameId;
    private final GetInitializationRequest getInitializeRequest;
    private final GetRequestPolicy getRequestPolicy;
    private final AndroidHandleFocusCounters handleFocusCounters;
    private final HandleGatewayInitializationResponse handleGatewayInitializationResponse;
    private final InitializeOMSDK initializeOM;
    private final ConfigurationReader legacyConfigurationReader;
    private final SDKPropertiesManager sdkPropertiesManager;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final StorageManager storageManager;
    private final TriggerInitializeListener triggerInitializeListener;

    /* JADX INFO: compiled from: AndroidInitializeBoldSDK.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$initializationSuccess$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidInitializeBoldSDK.kt */
    @d(c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK", f = "AndroidInitializeBoldSDK.kt", l = {124, 125, 128}, m = "initializationSuccess")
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
            return AndroidInitializeBoldSDK.this.initializationSuccess(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidInitializeBoldSDK.kt */
    @d(c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2", f = "AndroidInitializeBoldSDK.kt", l = {65, 82}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ String $source;
        public int I$0;
        public long J$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$source = str;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidInitializeBoldSDK.this.new AnonymousClass2(this.$source, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidInitializeBoldSDK.kt */
        @d(c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2$1", f = "AndroidInitializeBoldSDK.kt", l = {66, 68, 70, 71}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
            public final /* synthetic */ boolean $isRetry;
            public final /* synthetic */ String $source;
            public int label;
            public final /* synthetic */ AndroidInitializeBoldSDK this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AndroidInitializeBoldSDK androidInitializeBoldSDK, String str, boolean z, c<? super AnonymousClass1> cVar) {
                super(2, cVar);
                this.this$0 = androidInitializeBoldSDK;
                this.$source = str;
                this.$isRetry = z;
            }

            public final c<s> create(Object obj, c<?> cVar) {
                return new AnonymousClass1(this.this$0, this.$source, this.$isRetry, cVar);
            }

            public final Object invoke(i0 i0Var, c<? super s> cVar) {
                return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
            }

            /* JADX WARN: Code duplicated, block: B:22:0x0073 */
            /* JADX WARN: Code duplicated, block: B:25:0x0080 */
            public final Object invokeSuspend(Object obj) throws InitializationException {
                AndroidInitializeBoldSDK androidInitializeBoldSDK;
                Object objF = nh.a.f();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i == 4) {
                                    kotlin.c.b(obj);
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                kotlin.c.b(obj);
                                androidInitializeBoldSDK = this.this$0;
                                this.label = 4;
                                if (androidInitializeBoldSDK.handleResponse((UniversalResponseOuterClass.UniversalResponse) obj, this) == objF) {
                                    return objF;
                                }
                            }
                        } else {
                            kotlin.c.b(obj);
                            RequestPolicy requestPolicyInvoke = this.this$0.getRequestPolicy.invoke();
                            GatewayClient gatewayClient = this.this$0.gatewayClient;
                            OperationType operationType = OperationType.INITIALIZATION;
                            this.label = 3;
                            obj = GatewayClient.DefaultImpls.request$default(gatewayClient, null, (UniversalRequestOuterClass.UniversalRequest) obj, requestPolicyInvoke, operationType, this, 1, null);
                            if (obj == objF) {
                                return objF;
                            }
                            androidInitializeBoldSDK = this.this$0;
                            this.label = 4;
                            if (androidInitializeBoldSDK.handleResponse((UniversalResponseOuterClass.UniversalResponse) obj, this) == objF) {
                                return objF;
                            }
                        }
                    } else {
                        kotlin.c.b(obj);
                    }
                    return s.a;
                }
                kotlin.c.b(obj);
                AndroidInitializeBoldSDK androidInitializeBoldSDK2 = this.this$0;
                String str = this.$source;
                boolean z = this.$isRetry;
                this.label = 1;
                if (androidInitializeBoldSDK2.initializationStart(str, z, this) == objF) {
                    return objF;
                }
                this.this$0.checkCanInitialize();
                GetInitializationRequest getInitializationRequest = this.this$0.getInitializeRequest;
                this.label = 2;
                obj = getInitializationRequest.invoke(this);
                if (obj == objF) {
                    return objF;
                }
                RequestPolicy requestPolicyInvoke2 = this.this$0.getRequestPolicy.invoke();
                GatewayClient gatewayClient2 = this.this$0.gatewayClient;
                OperationType operationType2 = OperationType.INITIALIZATION;
                this.label = 3;
                obj = GatewayClient.DefaultImpls.request$default(gatewayClient2, null, (UniversalRequestOuterClass.UniversalRequest) obj, requestPolicyInvoke2, operationType2, this, 1, null);
                if (obj == objF) {
                    return objF;
                }
                androidInitializeBoldSDK = this.this$0;
                this.label = 4;
                if (androidInitializeBoldSDK.handleResponse((UniversalResponseOuterClass.UniversalResponse) obj, this) == objF) {
                    return objF;
                }
                return s.a;
            }
        }

        /* JADX WARN: Type inference failed for: r5v4, types: [gi.i, gi.j$a, long] */
        public final Object invokeSuspend(Object obj) {
            long jB;
            boolean z;
            ?? B;
            Object objF = nh.a.f();
            int i = this.label;
            boolean z2 = false;
            try {
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            kotlin.c.b(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        i = this.I$0;
                        jB = this.J$0;
                        kotlin.c.b(obj);
                    }
                    return s.a;
                }
                kotlin.c.b(obj);
                jB = j.a.b();
                i = !AndroidInitializeBoldSDK.this.sessionRepository.isFirstInitAttempt() ? 1 : 0;
                AndroidInitializeBoldSDK androidInitializeBoldSDK = AndroidInitializeBoldSDK.this;
                String str = this.$source;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(androidInitializeBoldSDK, str, z, null);
                this.J$0 = jB;
                this.I$0 = i;
                this.label = 1;
                if (TimeoutKt.c(120000L, anonymousClass1, this) == objF) {
                    return objF;
                }
                AndroidInitializeBoldSDK androidInitializeBoldSDK2 = AndroidInitializeBoldSDK.this;
                B = j.a.b(jB);
                String str2 = this.$source;
                if (i != 0) {
                    z2 = true;
                }
                this.label = 2;
                if (androidInitializeBoldSDK2.initializationSuccess(B, str2, z2, this) == objF) {
                    return objF;
                }
                return s.a;
            } catch (Exception e) {
                InitializationException from = InitializationException.Companion.parseFrom(e);
                if (e instanceof GatewayException) {
                    AndroidInitializeBoldSDK.this.sessionRepository.setShouldInitialize(false);
                }
                AndroidInitializeBoldSDK androidInitializeBoldSDK3 = AndroidInitializeBoldSDK.this;
                j.a aVarB = j.a.b(B);
                String str3 = this.$source;
                if (i != 0) {
                    z2 = true;
                }
                androidInitializeBoldSDK3.initializationFailure(aVarB, from, str3, z2);
                return s.a;
            }
        }
    }

    public AndroidInitializeBoldSDK(CoroutineDispatcher coroutineDispatcher, InitializeOMSDK initializeOMSDK, GetInitializationRequest getInitializationRequest, GetRequestPolicy getRequestPolicy, CleanAssets cleanAssets, HandleGatewayInitializationResponse handleGatewayInitializationResponse, GatewayClient gatewayClient, SessionRepository sessionRepository, EventObservers eventObservers, TriggerInitializeListener triggerInitializeListener, SendDiagnosticEvent sendDiagnosticEvent, DiagnosticEventRepository diagnosticEventRepository, StorageManager storageManager, ConfigurationReader configurationReader, SDKPropertiesManager sDKPropertiesManager, GetGameId getGameId, AndroidHandleFocusCounters androidHandleFocusCounters) {
        wh.p.g(coroutineDispatcher, "defaultDispatcher");
        wh.p.g(initializeOMSDK, "initializeOM");
        wh.p.g(getInitializationRequest, "getInitializeRequest");
        wh.p.g(getRequestPolicy, "getRequestPolicy");
        wh.p.g(cleanAssets, "cleanAssets");
        wh.p.g(handleGatewayInitializationResponse, "handleGatewayInitializationResponse");
        wh.p.g(gatewayClient, "gatewayClient");
        wh.p.g(sessionRepository, "sessionRepository");
        wh.p.g(eventObservers, "eventObservers");
        wh.p.g(triggerInitializeListener, "triggerInitializeListener");
        wh.p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        wh.p.g(diagnosticEventRepository, "diagnosticEventRepository");
        wh.p.g(storageManager, "storageManager");
        wh.p.g(configurationReader, "legacyConfigurationReader");
        wh.p.g(sDKPropertiesManager, "sdkPropertiesManager");
        wh.p.g(getGameId, "getGameId");
        wh.p.g(androidHandleFocusCounters, "handleFocusCounters");
        this.defaultDispatcher = coroutineDispatcher;
        this.initializeOM = initializeOMSDK;
        this.getInitializeRequest = getInitializationRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.cleanAssets = cleanAssets;
        this.handleGatewayInitializationResponse = handleGatewayInitializationResponse;
        this.gatewayClient = gatewayClient;
        this.sessionRepository = sessionRepository;
        this.eventObservers = eventObservers;
        this.triggerInitializeListener = triggerInitializeListener;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.diagnosticEventRepository = diagnosticEventRepository;
        this.storageManager = storageManager;
        this.legacyConfigurationReader = configurationReader;
        this.sdkPropertiesManager = sDKPropertiesManager;
        this.getGameId = getGameId;
        this.handleFocusCounters = androidHandleFocusCounters;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkCanInitialize() throws InitializationException {
        if (!this.sessionRepository.getShouldInitialize()) {
            throw new InitializationException(MSG_GATEWAY_DENIED, null, "gateway", "!sessionRepository.shouldInitialize", 2, null);
        }
        String strInvoke = this.getGameId.invoke();
        if ((strInvoke != null ? x.q(strInvoke) : null) != null) {
            return;
        }
        throw new InitializationException("gameId \"" + strInvoke + "\" should be a number.", null, "invalid_game_id", strInvoke, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleResponse(UniversalResponseOuterClass.UniversalResponse universalResponse, c<? super s> cVar) throws InitializationException {
        if (universalResponse.hasError()) {
            this.sessionRepository.setShouldInitialize(false);
            throw new InitializationException(MSG_GATEWAY_DENIED, null, "gateway", universalResponse.getError().getErrorText(), 2, null);
        }
        if (!universalResponse.hasPayload()) {
            throw new InitializationException(MSG_GATEWAY_DENIED, null, "gateway", "No payload", 2, null);
        }
        if (!universalResponse.getPayload().hasInitializationResponse()) {
            throw new InitializationException(MSG_GATEWAY_DENIED, null, "gateway", "No initialization response", 2, null);
        }
        HandleGatewayInitializationResponse handleGatewayInitializationResponse = this.handleGatewayInitializationResponse;
        InitializationResponseOuterClass.InitializationResponse initializationResponse = universalResponse.getPayload().getInitializationResponse();
        wh.p.f(initializationResponse, "response.payload.initializationResponse");
        Object objInvoke = handleGatewayInitializationResponse.invoke(initializationResponse, cVar);
        return objInvoke == nh.a.f() ? objInvoke : s.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializationFailure(gi.i iVar, InitializationException initializationException, String str, boolean z) {
        DeviceLog.debug("Unity Ads Initialization Failure: " + initializationException.getMessage());
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_initialize_task_failure_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(iVar)), getTags(initializationException, str, z), null, null, null, 56, null);
        this.sessionRepository.setInitializationState(InitializationState.FAILED);
        this.sdkPropertiesManager.setInitialized(false);
        this.triggerInitializeListener.error(UnityAds.UnityAdsInitializationError.INTERNAL_ERROR, initializationException.getMessage());
        setupDiagnosticEvents();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object initializationStart(String str, boolean z, c<? super s> cVar) {
        DeviceLog.debug("Unity Ads Initialization Start");
        this.sdkPropertiesManager.setInitializationTime();
        this.sdkPropertiesManager.setInitializationTimeSinceEpoch();
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_initialization_started", null, kotlin.collections.a.k(new Pair[]{ih.i.a("source", str), ih.i.a("is_retry", String.valueOf(z))}), null, null, null, 58, null);
        this.sessionRepository.setInitializationState(InitializationState.INITIALIZING);
        Object objInvoke = this.eventObservers.invoke(cVar);
        return objInvoke == nh.a.f() ? objInvoke : s.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x00bc */
    /* JADX WARN: Code duplicated, block: B:28:0x00bd */
    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    public final Object initializationSuccess(gi.i iVar, String str, boolean z, c<? super s> cVar) {
        AnonymousClass1 anonymousClass1;
        AndroidInitializeBoldSDK androidInitializeBoldSDK;
        SessionRepository sessionRepository;
        AndroidInitializeBoldSDK androidInitializeBoldSDK2;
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
        Object obj = anonymousClass1.result;
        Object objF = nh.a.f();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                androidInitializeBoldSDK = (AndroidInitializeBoldSDK) anonymousClass1.L$0;
                kotlin.c.b(obj);
            } else if (i2 == 2) {
                androidInitializeBoldSDK = (AndroidInitializeBoldSDK) anonymousClass1.L$0;
                kotlin.c.b(obj);
                androidInitializeBoldSDK.handleFocusCounters.invoke();
                sessionRepository = androidInitializeBoldSDK.sessionRepository;
                anonymousClass1.L$0 = androidInitializeBoldSDK;
                anonymousClass1.label = 3;
                if (sessionRepository.persistNativeConfiguration(anonymousClass1) == objF) {
                    return objF;
                }
                androidInitializeBoldSDK2 = androidInitializeBoldSDK;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                androidInitializeBoldSDK2 = (AndroidInitializeBoldSDK) anonymousClass1.L$0;
                kotlin.c.b(obj);
            }
            androidInitializeBoldSDK2.legacyConfigurationReader.getCurrentConfiguration().deleteFromDisk();
            androidInitializeBoldSDK2.sessionRepository.setInitializationState(InitializationState.INITIALIZED);
            androidInitializeBoldSDK2.sdkPropertiesManager.setInitialized(true);
            androidInitializeBoldSDK2.triggerInitializeListener.success();
            androidInitializeBoldSDK2.setupDiagnosticEvents();
            return s.a;
        }
        kotlin.c.b(obj);
        DeviceLog.debug("Unity Ads Initialization Success");
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_initialize_task_success_time", oh.a.b(TimeExtensionsKt.elapsedMillis(iVar)), kotlin.collections.a.k(new Pair[]{ih.i.a("source", str), ih.i.a("is_retry", String.valueOf(z))}), null, null, null, 56, null);
        this.storageManager.hasInitialized();
        InitializeOMSDK initializeOMSDK = this.initializeOM;
        anonymousClass1.L$0 = this;
        anonymousClass1.label = 1;
        if (initializeOMSDK.invoke(anonymousClass1) == objF) {
            return objF;
        }
        androidInitializeBoldSDK = this;
        CleanAssets cleanAssets = androidInitializeBoldSDK.cleanAssets;
        anonymousClass1.L$0 = androidInitializeBoldSDK;
        anonymousClass1.label = 2;
        if (cleanAssets.invoke(anonymousClass1) == objF) {
            return objF;
        }
        androidInitializeBoldSDK.handleFocusCounters.invoke();
        sessionRepository = androidInitializeBoldSDK.sessionRepository;
        anonymousClass1.L$0 = androidInitializeBoldSDK;
        anonymousClass1.label = 3;
        if (sessionRepository.persistNativeConfiguration(anonymousClass1) == objF) {
            return objF;
        }
        androidInitializeBoldSDK2 = androidInitializeBoldSDK;
        androidInitializeBoldSDK2.legacyConfigurationReader.getCurrentConfiguration().deleteFromDisk();
        androidInitializeBoldSDK2.sessionRepository.setInitializationState(InitializationState.INITIALIZED);
        androidInitializeBoldSDK2.sdkPropertiesManager.setInitialized(true);
        androidInitializeBoldSDK2.triggerInitializeListener.success();
        androidInitializeBoldSDK2.setupDiagnosticEvents();
        return s.a;
    }

    private final void setupDiagnosticEvents() {
        NativeConfigurationOuterClass.DiagnosticEventsConfiguration diagnosticEvents = this.sessionRepository.getNativeConfiguration().getDiagnosticEvents();
        DiagnosticEventRepository diagnosticEventRepository = this.diagnosticEventRepository;
        wh.p.f(diagnosticEvents, "config");
        diagnosticEventRepository.configure(diagnosticEvents);
    }

    public Object invoke(String str, c<? super s> cVar) {
        Object objG = h.g(this.defaultDispatcher, new AnonymousClass2(str, null), cVar);
        return objG == nh.a.f() ? objG : s.a;
    }

    private final Map<String, String> getTags(InitializationException initializationException, String str, boolean z) {
        Map mapC = k0.c();
        mapC.put("operation", OperationType.INITIALIZATION.toString());
        mapC.put("reason", initializationException.getReason());
        mapC.put("source", str);
        mapC.put("is_retry", String.valueOf(z));
        if (initializationException.getReasonDebug() != null) {
            mapC.put("reason_debug", initializationException.getReasonDebug());
        }
        return k0.b(mapC);
    }
}
