package com.unity3d.services.core.domain.task;

import com.squareup.picasso.Dispatcher;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.configuration.InitializeEventsMetricSender;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.domain.ResultExtensionsKt;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.properties.SdkProperties;
import fi.x;
import hi.h;
import hi.i0;
import ih.s;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.b;
import mh.c;
import nh.a;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: InitializeSDK.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@d(c = "com.unity3d.services.core.domain.task.InitializeSDK$doWork$2", f = "InitializeSDK.kt", l = {48, 53, 58, 60, 65, 67, 71, 74, 89, 92, 100, 103, 106}, m = "invokeSuspend")
public final class InitializeSDK$doWork$2 extends SuspendLambda implements p<i0, c<? super Result<? extends s>>, Object> {
    private /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ InitializeSDK this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeSDK$doWork$2(InitializeSDK initializeSDK, c<? super InitializeSDK$doWork$2> cVar) {
        super(2, cVar);
        this.this$0 = initializeSDK;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        InitializeSDK$doWork$2 initializeSDK$doWork$2 = new InitializeSDK$doWork$2(this.this$0, cVar);
        initializeSDK$doWork$2.L$0 = obj;
        return initializeSDK$doWork$2;
    }

    public final Object invoke(i0 i0Var, c<? super Result<s>> cVar) {
        return ((InitializeSDK$doWork$2) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0279 */
    /* JADX WARN: Code duplicated, block: B:102:0x0283 */
    /* JADX WARN: Code duplicated, block: B:107:0x02c1 */
    /* JADX WARN: Code duplicated, block: B:110:0x02c8 */
    /* JADX WARN: Code duplicated, block: B:112:0x02dc */
    /* JADX WARN: Code duplicated, block: B:114:0x02e8 */
    /* JADX WARN: Code duplicated, block: B:118:0x030f */
    /* JADX WARN: Code duplicated, block: B:119:0x0310 */
    /* JADX WARN: Code duplicated, block: B:122:0x0317 */
    /* JADX WARN: Code duplicated, block: B:124:0x0329 */
    /* JADX WARN: Code duplicated, block: B:127:0x0346 */
    /* JADX WARN: Code duplicated, block: B:129:0x0351 */
    /* JADX WARN: Code duplicated, block: B:135:0x036e */
    /* JADX WARN: Code duplicated, block: B:136:0x0373 */
    /* JADX WARN: Code duplicated, block: B:138:0x0379 */
    /* JADX WARN: Code duplicated, block: B:144:? */
    /* JADX WARN: Code duplicated, block: B:145:? */
    /* JADX WARN: Code duplicated, block: B:57:0x0170 */
    /* JADX WARN: Code duplicated, block: B:60:0x0177 */
    /* JADX WARN: Code duplicated, block: B:63:0x019a */
    /* JADX WARN: Code duplicated, block: B:66:0x01b6 */
    /* JADX WARN: Code duplicated, block: B:69:0x01bd */
    /* JADX WARN: Code duplicated, block: B:71:0x01d2 */
    /* JADX WARN: Code duplicated, block: B:72:0x01d3 */
    /* JADX WARN: Code duplicated, block: B:75:0x01da */
    /* JADX WARN: Code duplicated, block: B:77:0x01e6 */
    /* JADX WARN: Code duplicated, block: B:79:0x01fe */
    /* JADX WARN: Code duplicated, block: B:82:0x0205 */
    /* JADX WARN: Code duplicated, block: B:84:0x021a */
    /* JADX WARN: Code duplicated, block: B:87:0x023b */
    /* JADX WARN: Code duplicated, block: B:90:0x0242 */
    /* JADX WARN: Code duplicated, block: B:92:0x025a */
    /* JADX WARN: Code duplicated, block: B:93:0x025b */
    /* JADX WARN: Code duplicated, block: B:96:0x0262 */
    /* JADX WARN: Code duplicated, block: B:98:0x026e */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x0177, please report this as an issue */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2;
        Throwable th;
        i0 i0Var;
        InitializeSDK initializeSDK;
        Object obj3;
        InitializeSDK initializeSDK2;
        Throwable th2;
        Configuration configuration;
        Configuration configuration2;
        Object obj4;
        Object obj5;
        ErrorState errorState;
        Throwable th3;
        Object obj6;
        Throwable th4;
        i0 i0Var2;
        InitializeSDK initializeSDK3;
        Configuration configuration3;
        Object obj7;
        InitializationException initializationExceptionOrThrow;
        Object obj8;
        InitializeStateLoadCache.LoadCacheResult loadCacheResult;
        String webViewData;
        Object obj9;
        ErrorState errorState2;
        Throwable th5;
        Object obj10;
        Throwable th6;
        Object obj11;
        Object obj12;
        InitializationException initializationExceptionOrThrow2;
        Object obj13;
        InitializeSDK initializeSDK4;
        InitializationException initializationExceptionOrThrow3;
        Object obj14;
        Object objF = a.f();
        try {
            switch (this.label) {
                case 0:
                    kotlin.c.b(obj);
                    i0Var = (i0) this.L$0;
                    initializeSDK = this.this$0;
                    Result.a aVar = Result.Companion;
                    SdkProperties.setInitializationTime(Device.getElapsedRealtime());
                    SdkProperties.setInitializationTimeSinceEpoch(System.currentTimeMillis());
                    InitializeEventsMetricSender.getInstance().didInitStart();
                    String gameId = ClientProperties.getGameId();
                    if (gameId == null || x.q(gameId) == null) {
                        InitializationException initializationException = new InitializationException(ErrorState.InvalidGameId, new Exception("gameId \"" + gameId + "\" should be a number."), new Configuration());
                        this.L$0 = i0Var;
                        this.L$1 = initializeSDK;
                        this.label = 1;
                        if (initializeSDK.handleInitializationException(initializationException, this) == objF) {
                            return objF;
                        }
                        s sVar = s.a;
                    }
                    DeviceLog.debug("Unity Ads Init: Loading Config File From Local Storage");
                    ConfigFileFromLocalStorage configFileFromLocalStorage = initializeSDK.configFileFromLocalStorage;
                    ConfigFileFromLocalStorage.Params params = new ConfigFileFromLocalStorage.Params(null, 1, null);
                    this.L$0 = i0Var;
                    this.L$1 = initializeSDK;
                    this.label = 2;
                    obj3 = configFileFromLocalStorage.invoke-gIAlu-s(params, this);
                    if (obj3 == objF) {
                        return objF;
                    }
                    initializeSDK2 = initializeSDK;
                    th2 = Result.exceptionOrNull-impl(obj3);
                    if (th2 != null) {
                        DeviceLog.debug("Unity Ads Init: Could not load config file from local storage: " + th2.getMessage());
                    }
                    configuration = new Configuration();
                    if (Result.isFailure-impl(obj3)) {
                        obj3 = configuration;
                    }
                    configuration2 = (Configuration) obj3;
                    InitializeStateReset initializeStateReset = initializeSDK2.initializeStateReset;
                    InitializeStateReset.Params params2 = new InitializeStateReset.Params(configuration2);
                    this.L$0 = i0Var;
                    this.L$1 = initializeSDK2;
                    this.L$2 = configuration2;
                    this.label = 3;
                    obj4 = initializeStateReset.invoke-gIAlu-s(params2, this);
                    if (obj4 == objF) {
                        return objF;
                    }
                    if (Result.isFailure-impl(obj4)) {
                        InitializeStateConfig initializeStateConfig = initializeSDK2.initializeStateConfig;
                        InitializeStateConfig.Params params3 = new InitializeStateConfig.Params(configuration2);
                        this.L$0 = i0Var;
                        this.L$1 = initializeSDK2;
                        this.L$2 = configuration2;
                        this.label = 5;
                        obj5 = initializeStateConfig.invoke-gIAlu-s(params3, this);
                        if (obj5 == objF) {
                            return objF;
                        }
                        i0Var2 = i0Var;
                        initializeSDK3 = initializeSDK2;
                        configuration3 = configuration2;
                        obj7 = obj5;
                        if (Result.isFailure-impl(obj7)) {
                            initializationExceptionOrThrow = ResultExtensionsKt.getInitializationExceptionOrThrow(obj7);
                            this.L$0 = i0Var2;
                            this.L$1 = initializeSDK3;
                            this.L$2 = configuration3;
                            this.L$3 = obj7;
                            this.label = 6;
                            if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow, this) == objF) {
                                return objF;
                            }
                        }
                        InitializeStateLoadCache initializeStateLoadCache = initializeSDK3.initializeStateLoadCache;
                        kotlin.c.b(obj7);
                        InitializeStateLoadCache.Params params4 = new InitializeStateLoadCache.Params((Configuration) obj7);
                        this.L$0 = i0Var2;
                        this.L$1 = initializeSDK3;
                        this.L$2 = configuration3;
                        this.L$3 = obj7;
                        this.label = 7;
                        obj8 = initializeStateLoadCache.invoke-gIAlu-s(params4, this);
                        if (obj8 == objF) {
                            return objF;
                        }
                        if (Result.isFailure-impl(obj8)) {
                            errorState2 = ErrorState.LoadCache;
                            th5 = Result.exceptionOrNull-impl(obj8);
                            this.L$0 = obj8;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 8;
                            if (initializeSDK3.m231executeErrorStateBWLJW6A(errorState2, th5, configuration3, this) == objF) {
                                return objF;
                            }
                            obj10 = obj8;
                            th6 = Result.exceptionOrNull-impl(obj10);
                            if (th6 == null) {
                                throw new Exception(ErrorState.LoadCache.toString());
                            }
                            throw th6;
                        }
                        kotlin.c.b(obj8);
                        loadCacheResult = (InitializeStateLoadCache.LoadCacheResult) obj8;
                        if (loadCacheResult.getHasHashMismatch()) {
                            if (configuration3.getExperiments().isWebViewAsyncDownloadEnabled() || loadCacheResult.getWebViewData() == null) {
                                InitializeStateLoadWeb initializeStateLoadWeb = initializeSDK3.initializeStateLoadWeb;
                                kotlin.c.b(obj7);
                                InitializeStateLoadWeb.Params params5 = new InitializeStateLoadWeb.Params((Configuration) obj7);
                                this.L$0 = initializeSDK3;
                                this.L$1 = obj7;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.label = 9;
                                obj9 = initializeStateLoadWeb.invoke-gIAlu-s(params5, this);
                                if (obj9 == objF) {
                                    return objF;
                                }
                                obj11 = obj7;
                                obj12 = obj9;
                                if (Result.isFailure-impl(obj12)) {
                                    initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj12);
                                    this.L$0 = initializeSDK3;
                                    this.L$1 = obj11;
                                    this.L$2 = obj12;
                                    this.label = 10;
                                    if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == objF) {
                                        return objF;
                                    }
                                }
                                kotlin.c.b(obj12);
                                webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj12).getWebViewDataString();
                                obj7 = obj11;
                            } else {
                                h.d(i0Var2, new b("LaunchLoadWeb"), null, new InitializeSDK$doWork$2$1$webViewData$1(initializeSDK3, obj7, null), 2, null);
                                webViewData = loadCacheResult.getWebViewData();
                            }
                        } else {
                            webViewData = loadCacheResult.getWebViewData();
                            if (webViewData == null) {
                                throw new IllegalStateException("WebView is missing.".toString());
                            }
                        }
                        InitializeStateCreate initializeStateCreate = initializeSDK3.initializeStateCreate;
                        kotlin.c.b(obj7);
                        InitializeStateCreate.Params params6 = new InitializeStateCreate.Params((Configuration) obj7, webViewData);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj7;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 11;
                        obj13 = initializeStateCreate.invoke-gIAlu-s(params6, this);
                        if (obj13 == objF) {
                            return objF;
                        }
                        initializeSDK4 = initializeSDK3;
                        if (Result.isFailure-impl(obj13)) {
                            initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj13);
                            this.L$0 = initializeSDK4;
                            this.L$1 = obj7;
                            this.label = 12;
                            if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == objF) {
                                return objF;
                            }
                        }
                        InitializeStateComplete initializeStateComplete = initializeSDK4.initializeStateComplete;
                        kotlin.c.b(obj7);
                        InitializeStateComplete.Params params7 = new InitializeStateComplete.Params((Configuration) obj7);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 13;
                        obj14 = initializeStateComplete.invoke-gIAlu-s(params7, this);
                        if (obj14 == objF) {
                            return objF;
                        }
                        kotlin.c.b(obj14);
                        obj2 = Result.constructor-impl(s.a);
                        if (Result.isSuccess-impl(obj2)) {
                            obj2 = Result.constructor-impl(obj2);
                        } else {
                            th = Result.exceptionOrNull-impl(obj2);
                            if (th != null) {
                                obj2 = Result.constructor-impl(kotlin.c.a(th));
                            }
                        }
                        return Result.box-impl(obj2);
                    }
                    errorState = ErrorState.ResetWebApp;
                    th3 = Result.exceptionOrNull-impl(obj4);
                    this.L$0 = obj4;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 4;
                    if (initializeSDK2.m231executeErrorStateBWLJW6A(errorState, th3, configuration2, this) == objF) {
                        return objF;
                    }
                    obj6 = obj4;
                    th4 = Result.exceptionOrNull-impl(obj6);
                    if (th4 == null) {
                        throw new Exception(ErrorState.ResetWebApp.toString());
                    }
                    throw th4;
                case 1:
                    initializeSDK = (InitializeSDK) this.L$1;
                    i0Var = (i0) this.L$0;
                    kotlin.c.b(obj);
                    s sVar2 = s.a;
                    DeviceLog.debug("Unity Ads Init: Loading Config File From Local Storage");
                    ConfigFileFromLocalStorage configFileFromLocalStorage2 = initializeSDK.configFileFromLocalStorage;
                    ConfigFileFromLocalStorage.Params params8 = new ConfigFileFromLocalStorage.Params(null, 1, null);
                    this.L$0 = i0Var;
                    this.L$1 = initializeSDK;
                    this.label = 2;
                    obj3 = configFileFromLocalStorage2.invoke-gIAlu-s(params8, this);
                    if (obj3 == objF) {
                        return objF;
                    }
                    initializeSDK2 = initializeSDK;
                    th2 = Result.exceptionOrNull-impl(obj3);
                    if (th2 != null) {
                        DeviceLog.debug("Unity Ads Init: Could not load config file from local storage: " + th2.getMessage());
                    }
                    configuration = new Configuration();
                    if (Result.isFailure-impl(obj3)) {
                        obj3 = configuration;
                    }
                    configuration2 = (Configuration) obj3;
                    InitializeStateReset initializeStateReset2 = initializeSDK2.initializeStateReset;
                    InitializeStateReset.Params params9 = new InitializeStateReset.Params(configuration2);
                    this.L$0 = i0Var;
                    this.L$1 = initializeSDK2;
                    this.L$2 = configuration2;
                    this.label = 3;
                    obj4 = initializeStateReset2.invoke-gIAlu-s(params9, this);
                    if (obj4 == objF) {
                        return objF;
                    }
                    if (Result.isFailure-impl(obj4)) {
                        InitializeStateConfig initializeStateConfig2 = initializeSDK2.initializeStateConfig;
                        InitializeStateConfig.Params params10 = new InitializeStateConfig.Params(configuration2);
                        this.L$0 = i0Var;
                        this.L$1 = initializeSDK2;
                        this.L$2 = configuration2;
                        this.label = 5;
                        obj5 = initializeStateConfig2.invoke-gIAlu-s(params10, this);
                        if (obj5 == objF) {
                            return objF;
                        }
                        i0Var2 = i0Var;
                        initializeSDK3 = initializeSDK2;
                        configuration3 = configuration2;
                        obj7 = obj5;
                        if (Result.isFailure-impl(obj7)) {
                            initializationExceptionOrThrow = ResultExtensionsKt.getInitializationExceptionOrThrow(obj7);
                            this.L$0 = i0Var2;
                            this.L$1 = initializeSDK3;
                            this.L$2 = configuration3;
                            this.L$3 = obj7;
                            this.label = 6;
                            if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow, this) == objF) {
                                return objF;
                            }
                        }
                        InitializeStateLoadCache initializeStateLoadCache2 = initializeSDK3.initializeStateLoadCache;
                        kotlin.c.b(obj7);
                        InitializeStateLoadCache.Params params11 = new InitializeStateLoadCache.Params((Configuration) obj7);
                        this.L$0 = i0Var2;
                        this.L$1 = initializeSDK3;
                        this.L$2 = configuration3;
                        this.L$3 = obj7;
                        this.label = 7;
                        obj8 = initializeStateLoadCache2.invoke-gIAlu-s(params11, this);
                        if (obj8 == objF) {
                            return objF;
                        }
                        if (Result.isFailure-impl(obj8)) {
                            errorState2 = ErrorState.LoadCache;
                            th5 = Result.exceptionOrNull-impl(obj8);
                            this.L$0 = obj8;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 8;
                            if (initializeSDK3.m231executeErrorStateBWLJW6A(errorState2, th5, configuration3, this) == objF) {
                                return objF;
                            }
                            obj10 = obj8;
                            th6 = Result.exceptionOrNull-impl(obj10);
                            if (th6 == null) {
                                throw new Exception(ErrorState.LoadCache.toString());
                            }
                            throw th6;
                        }
                        kotlin.c.b(obj8);
                        loadCacheResult = (InitializeStateLoadCache.LoadCacheResult) obj8;
                        if (loadCacheResult.getHasHashMismatch()) {
                            if (configuration3.getExperiments().isWebViewAsyncDownloadEnabled()) {
                            }
                            InitializeStateLoadWeb initializeStateLoadWeb2 = initializeSDK3.initializeStateLoadWeb;
                            kotlin.c.b(obj7);
                            InitializeStateLoadWeb.Params params12 = new InitializeStateLoadWeb.Params((Configuration) obj7);
                            this.L$0 = initializeSDK3;
                            this.L$1 = obj7;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 9;
                            obj9 = initializeStateLoadWeb2.invoke-gIAlu-s(params12, this);
                            if (obj9 == objF) {
                                return objF;
                            }
                            obj11 = obj7;
                            obj12 = obj9;
                            if (Result.isFailure-impl(obj12)) {
                                initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj12);
                                this.L$0 = initializeSDK3;
                                this.L$1 = obj11;
                                this.L$2 = obj12;
                                this.label = 10;
                                if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == objF) {
                                    return objF;
                                }
                            }
                            kotlin.c.b(obj12);
                            webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj12).getWebViewDataString();
                            obj7 = obj11;
                            break;
                        } else {
                            webViewData = loadCacheResult.getWebViewData();
                            if (webViewData == null) {
                                throw new IllegalStateException("WebView is missing.".toString());
                            }
                        }
                        InitializeStateCreate initializeStateCreate2 = initializeSDK3.initializeStateCreate;
                        kotlin.c.b(obj7);
                        InitializeStateCreate.Params params13 = new InitializeStateCreate.Params((Configuration) obj7, webViewData);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj7;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 11;
                        obj13 = initializeStateCreate2.invoke-gIAlu-s(params13, this);
                        if (obj13 == objF) {
                            return objF;
                        }
                        initializeSDK4 = initializeSDK3;
                        if (Result.isFailure-impl(obj13)) {
                            initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj13);
                            this.L$0 = initializeSDK4;
                            this.L$1 = obj7;
                            this.label = 12;
                            if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == objF) {
                                return objF;
                            }
                        }
                        InitializeStateComplete initializeStateComplete2 = initializeSDK4.initializeStateComplete;
                        kotlin.c.b(obj7);
                        InitializeStateComplete.Params params14 = new InitializeStateComplete.Params((Configuration) obj7);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 13;
                        obj14 = initializeStateComplete2.invoke-gIAlu-s(params14, this);
                        if (obj14 == objF) {
                            return objF;
                        }
                        kotlin.c.b(obj14);
                        obj2 = Result.constructor-impl(s.a);
                        if (Result.isSuccess-impl(obj2)) {
                            obj2 = Result.constructor-impl(obj2);
                        } else {
                            th = Result.exceptionOrNull-impl(obj2);
                            if (th != null) {
                                obj2 = Result.constructor-impl(kotlin.c.a(th));
                            }
                        }
                        return Result.box-impl(obj2);
                    }
                    errorState = ErrorState.ResetWebApp;
                    th3 = Result.exceptionOrNull-impl(obj4);
                    this.L$0 = obj4;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 4;
                    if (initializeSDK2.m231executeErrorStateBWLJW6A(errorState, th3, configuration2, this) == objF) {
                        return objF;
                    }
                    obj6 = obj4;
                    th4 = Result.exceptionOrNull-impl(obj6);
                    if (th4 == null) {
                        throw new Exception(ErrorState.ResetWebApp.toString());
                    }
                    throw th4;
                case 2:
                    initializeSDK = (InitializeSDK) this.L$1;
                    i0 i0Var3 = (i0) this.L$0;
                    kotlin.c.b(obj);
                    obj3 = ((Result) obj).unbox-impl();
                    i0Var = i0Var3;
                    initializeSDK2 = initializeSDK;
                    th2 = Result.exceptionOrNull-impl(obj3);
                    if (th2 != null) {
                        DeviceLog.debug("Unity Ads Init: Could not load config file from local storage: " + th2.getMessage());
                    }
                    configuration = new Configuration();
                    if (Result.isFailure-impl(obj3)) {
                        obj3 = configuration;
                    }
                    configuration2 = (Configuration) obj3;
                    InitializeStateReset initializeStateReset3 = initializeSDK2.initializeStateReset;
                    InitializeStateReset.Params params15 = new InitializeStateReset.Params(configuration2);
                    this.L$0 = i0Var;
                    this.L$1 = initializeSDK2;
                    this.L$2 = configuration2;
                    this.label = 3;
                    obj4 = initializeStateReset3.invoke-gIAlu-s(params15, this);
                    if (obj4 == objF) {
                        return objF;
                    }
                    if (Result.isFailure-impl(obj4)) {
                        InitializeStateConfig initializeStateConfig3 = initializeSDK2.initializeStateConfig;
                        InitializeStateConfig.Params params16 = new InitializeStateConfig.Params(configuration2);
                        this.L$0 = i0Var;
                        this.L$1 = initializeSDK2;
                        this.L$2 = configuration2;
                        this.label = 5;
                        obj5 = initializeStateConfig3.invoke-gIAlu-s(params16, this);
                        if (obj5 == objF) {
                            return objF;
                        }
                        i0Var2 = i0Var;
                        initializeSDK3 = initializeSDK2;
                        configuration3 = configuration2;
                        obj7 = obj5;
                        if (Result.isFailure-impl(obj7)) {
                            initializationExceptionOrThrow = ResultExtensionsKt.getInitializationExceptionOrThrow(obj7);
                            this.L$0 = i0Var2;
                            this.L$1 = initializeSDK3;
                            this.L$2 = configuration3;
                            this.L$3 = obj7;
                            this.label = 6;
                            if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow, this) == objF) {
                                return objF;
                            }
                        }
                        InitializeStateLoadCache initializeStateLoadCache3 = initializeSDK3.initializeStateLoadCache;
                        kotlin.c.b(obj7);
                        InitializeStateLoadCache.Params params17 = new InitializeStateLoadCache.Params((Configuration) obj7);
                        this.L$0 = i0Var2;
                        this.L$1 = initializeSDK3;
                        this.L$2 = configuration3;
                        this.L$3 = obj7;
                        this.label = 7;
                        obj8 = initializeStateLoadCache3.invoke-gIAlu-s(params17, this);
                        if (obj8 == objF) {
                            return objF;
                        }
                        if (Result.isFailure-impl(obj8)) {
                            errorState2 = ErrorState.LoadCache;
                            th5 = Result.exceptionOrNull-impl(obj8);
                            this.L$0 = obj8;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 8;
                            if (initializeSDK3.m231executeErrorStateBWLJW6A(errorState2, th5, configuration3, this) == objF) {
                                return objF;
                            }
                            obj10 = obj8;
                            th6 = Result.exceptionOrNull-impl(obj10);
                            if (th6 == null) {
                                throw new Exception(ErrorState.LoadCache.toString());
                            }
                            throw th6;
                        }
                        kotlin.c.b(obj8);
                        loadCacheResult = (InitializeStateLoadCache.LoadCacheResult) obj8;
                        if (loadCacheResult.getHasHashMismatch()) {
                            if (configuration3.getExperiments().isWebViewAsyncDownloadEnabled()) {
                            }
                            InitializeStateLoadWeb initializeStateLoadWeb3 = initializeSDK3.initializeStateLoadWeb;
                            kotlin.c.b(obj7);
                            InitializeStateLoadWeb.Params params18 = new InitializeStateLoadWeb.Params((Configuration) obj7);
                            this.L$0 = initializeSDK3;
                            this.L$1 = obj7;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 9;
                            obj9 = initializeStateLoadWeb3.invoke-gIAlu-s(params18, this);
                            if (obj9 == objF) {
                                return objF;
                            }
                            obj11 = obj7;
                            obj12 = obj9;
                            if (Result.isFailure-impl(obj12)) {
                                initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj12);
                                this.L$0 = initializeSDK3;
                                this.L$1 = obj11;
                                this.L$2 = obj12;
                                this.label = 10;
                                if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == objF) {
                                    return objF;
                                }
                            }
                            kotlin.c.b(obj12);
                            webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj12).getWebViewDataString();
                            obj7 = obj11;
                            break;
                        } else {
                            webViewData = loadCacheResult.getWebViewData();
                            if (webViewData == null) {
                                throw new IllegalStateException("WebView is missing.".toString());
                            }
                        }
                        InitializeStateCreate initializeStateCreate3 = initializeSDK3.initializeStateCreate;
                        kotlin.c.b(obj7);
                        InitializeStateCreate.Params params19 = new InitializeStateCreate.Params((Configuration) obj7, webViewData);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj7;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 11;
                        obj13 = initializeStateCreate3.invoke-gIAlu-s(params19, this);
                        if (obj13 == objF) {
                            return objF;
                        }
                        initializeSDK4 = initializeSDK3;
                        if (Result.isFailure-impl(obj13)) {
                            initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj13);
                            this.L$0 = initializeSDK4;
                            this.L$1 = obj7;
                            this.label = 12;
                            if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == objF) {
                                return objF;
                            }
                        }
                        InitializeStateComplete initializeStateComplete3 = initializeSDK4.initializeStateComplete;
                        kotlin.c.b(obj7);
                        InitializeStateComplete.Params params110 = new InitializeStateComplete.Params((Configuration) obj7);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 13;
                        obj14 = initializeStateComplete3.invoke-gIAlu-s(params110, this);
                        if (obj14 == objF) {
                            return objF;
                        }
                        kotlin.c.b(obj14);
                        obj2 = Result.constructor-impl(s.a);
                        if (Result.isSuccess-impl(obj2)) {
                            obj2 = Result.constructor-impl(obj2);
                        } else {
                            th = Result.exceptionOrNull-impl(obj2);
                            if (th != null) {
                                obj2 = Result.constructor-impl(kotlin.c.a(th));
                            }
                        }
                        return Result.box-impl(obj2);
                    }
                    errorState = ErrorState.ResetWebApp;
                    th3 = Result.exceptionOrNull-impl(obj4);
                    this.L$0 = obj4;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 4;
                    if (initializeSDK2.m231executeErrorStateBWLJW6A(errorState, th3, configuration2, this) == objF) {
                        return objF;
                    }
                    obj6 = obj4;
                    th4 = Result.exceptionOrNull-impl(obj6);
                    if (th4 == null) {
                        throw new Exception(ErrorState.ResetWebApp.toString());
                    }
                    throw th4;
                case 3:
                    configuration2 = (Configuration) this.L$2;
                    initializeSDK2 = (InitializeSDK) this.L$1;
                    i0Var = (i0) this.L$0;
                    kotlin.c.b(obj);
                    obj4 = ((Result) obj).unbox-impl();
                    if (Result.isFailure-impl(obj4)) {
                        InitializeStateConfig initializeStateConfig4 = initializeSDK2.initializeStateConfig;
                        InitializeStateConfig.Params params111 = new InitializeStateConfig.Params(configuration2);
                        this.L$0 = i0Var;
                        this.L$1 = initializeSDK2;
                        this.L$2 = configuration2;
                        this.label = 5;
                        obj5 = initializeStateConfig4.invoke-gIAlu-s(params111, this);
                        if (obj5 == objF) {
                            return objF;
                        }
                        i0Var2 = i0Var;
                        initializeSDK3 = initializeSDK2;
                        configuration3 = configuration2;
                        obj7 = obj5;
                        if (Result.isFailure-impl(obj7)) {
                            initializationExceptionOrThrow = ResultExtensionsKt.getInitializationExceptionOrThrow(obj7);
                            this.L$0 = i0Var2;
                            this.L$1 = initializeSDK3;
                            this.L$2 = configuration3;
                            this.L$3 = obj7;
                            this.label = 6;
                            if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow, this) == objF) {
                                return objF;
                            }
                        }
                        InitializeStateLoadCache initializeStateLoadCache4 = initializeSDK3.initializeStateLoadCache;
                        kotlin.c.b(obj7);
                        InitializeStateLoadCache.Params params112 = new InitializeStateLoadCache.Params((Configuration) obj7);
                        this.L$0 = i0Var2;
                        this.L$1 = initializeSDK3;
                        this.L$2 = configuration3;
                        this.L$3 = obj7;
                        this.label = 7;
                        obj8 = initializeStateLoadCache4.invoke-gIAlu-s(params112, this);
                        if (obj8 == objF) {
                            return objF;
                        }
                        if (Result.isFailure-impl(obj8)) {
                            errorState2 = ErrorState.LoadCache;
                            th5 = Result.exceptionOrNull-impl(obj8);
                            this.L$0 = obj8;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 8;
                            if (initializeSDK3.m231executeErrorStateBWLJW6A(errorState2, th5, configuration3, this) == objF) {
                                return objF;
                            }
                            obj10 = obj8;
                            th6 = Result.exceptionOrNull-impl(obj10);
                            if (th6 == null) {
                                throw new Exception(ErrorState.LoadCache.toString());
                            }
                            throw th6;
                        }
                        kotlin.c.b(obj8);
                        loadCacheResult = (InitializeStateLoadCache.LoadCacheResult) obj8;
                        if (loadCacheResult.getHasHashMismatch()) {
                            if (configuration3.getExperiments().isWebViewAsyncDownloadEnabled()) {
                            }
                            InitializeStateLoadWeb initializeStateLoadWeb4 = initializeSDK3.initializeStateLoadWeb;
                            kotlin.c.b(obj7);
                            InitializeStateLoadWeb.Params params113 = new InitializeStateLoadWeb.Params((Configuration) obj7);
                            this.L$0 = initializeSDK3;
                            this.L$1 = obj7;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 9;
                            obj9 = initializeStateLoadWeb4.invoke-gIAlu-s(params113, this);
                            if (obj9 == objF) {
                                return objF;
                            }
                            obj11 = obj7;
                            obj12 = obj9;
                            if (Result.isFailure-impl(obj12)) {
                                initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj12);
                                this.L$0 = initializeSDK3;
                                this.L$1 = obj11;
                                this.L$2 = obj12;
                                this.label = 10;
                                if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == objF) {
                                    return objF;
                                }
                            }
                            kotlin.c.b(obj12);
                            webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj12).getWebViewDataString();
                            obj7 = obj11;
                            break;
                        } else {
                            webViewData = loadCacheResult.getWebViewData();
                            if (webViewData == null) {
                                throw new IllegalStateException("WebView is missing.".toString());
                            }
                        }
                        InitializeStateCreate initializeStateCreate4 = initializeSDK3.initializeStateCreate;
                        kotlin.c.b(obj7);
                        InitializeStateCreate.Params params114 = new InitializeStateCreate.Params((Configuration) obj7, webViewData);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj7;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 11;
                        obj13 = initializeStateCreate4.invoke-gIAlu-s(params114, this);
                        if (obj13 == objF) {
                            return objF;
                        }
                        initializeSDK4 = initializeSDK3;
                        if (Result.isFailure-impl(obj13)) {
                            initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj13);
                            this.L$0 = initializeSDK4;
                            this.L$1 = obj7;
                            this.label = 12;
                            if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == objF) {
                                return objF;
                            }
                        }
                        InitializeStateComplete initializeStateComplete4 = initializeSDK4.initializeStateComplete;
                        kotlin.c.b(obj7);
                        InitializeStateComplete.Params params115 = new InitializeStateComplete.Params((Configuration) obj7);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 13;
                        obj14 = initializeStateComplete4.invoke-gIAlu-s(params115, this);
                        if (obj14 == objF) {
                            return objF;
                        }
                        kotlin.c.b(obj14);
                        obj2 = Result.constructor-impl(s.a);
                        if (Result.isSuccess-impl(obj2)) {
                            obj2 = Result.constructor-impl(obj2);
                        } else {
                            th = Result.exceptionOrNull-impl(obj2);
                            if (th != null) {
                                obj2 = Result.constructor-impl(kotlin.c.a(th));
                            }
                        }
                        return Result.box-impl(obj2);
                    }
                    errorState = ErrorState.ResetWebApp;
                    th3 = Result.exceptionOrNull-impl(obj4);
                    this.L$0 = obj4;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 4;
                    if (initializeSDK2.m231executeErrorStateBWLJW6A(errorState, th3, configuration2, this) == objF) {
                        return objF;
                    }
                    obj6 = obj4;
                    th4 = Result.exceptionOrNull-impl(obj6);
                    if (th4 == null) {
                        throw new Exception(ErrorState.ResetWebApp.toString());
                    }
                    throw th4;
                case 4:
                    obj6 = this.L$0;
                    kotlin.c.b(obj);
                    ((Result) obj).unbox-impl();
                    th4 = Result.exceptionOrNull-impl(obj6);
                    if (th4 == null) {
                        throw new Exception(ErrorState.ResetWebApp.toString());
                    }
                    throw th4;
                case Dispatcher.HUNTER_RETRY /* 5 */:
                    configuration2 = (Configuration) this.L$2;
                    initializeSDK2 = (InitializeSDK) this.L$1;
                    i0Var = (i0) this.L$0;
                    kotlin.c.b(obj);
                    obj5 = ((Result) obj).unbox-impl();
                    i0Var2 = i0Var;
                    initializeSDK3 = initializeSDK2;
                    configuration3 = configuration2;
                    obj7 = obj5;
                    if (Result.isFailure-impl(obj7)) {
                        initializationExceptionOrThrow = ResultExtensionsKt.getInitializationExceptionOrThrow(obj7);
                        this.L$0 = i0Var2;
                        this.L$1 = initializeSDK3;
                        this.L$2 = configuration3;
                        this.L$3 = obj7;
                        this.label = 6;
                        if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow, this) == objF) {
                            return objF;
                        }
                    }
                    InitializeStateLoadCache initializeStateLoadCache5 = initializeSDK3.initializeStateLoadCache;
                    kotlin.c.b(obj7);
                    InitializeStateLoadCache.Params params116 = new InitializeStateLoadCache.Params((Configuration) obj7);
                    this.L$0 = i0Var2;
                    this.L$1 = initializeSDK3;
                    this.L$2 = configuration3;
                    this.L$3 = obj7;
                    this.label = 7;
                    obj8 = initializeStateLoadCache5.invoke-gIAlu-s(params116, this);
                    if (obj8 == objF) {
                        return objF;
                    }
                    if (Result.isFailure-impl(obj8)) {
                        errorState2 = ErrorState.LoadCache;
                        th5 = Result.exceptionOrNull-impl(obj8);
                        this.L$0 = obj8;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 8;
                        if (initializeSDK3.m231executeErrorStateBWLJW6A(errorState2, th5, configuration3, this) == objF) {
                            return objF;
                        }
                        obj10 = obj8;
                        th6 = Result.exceptionOrNull-impl(obj10);
                        if (th6 == null) {
                            throw new Exception(ErrorState.LoadCache.toString());
                        }
                        throw th6;
                    }
                    kotlin.c.b(obj8);
                    loadCacheResult = (InitializeStateLoadCache.LoadCacheResult) obj8;
                    if (loadCacheResult.getHasHashMismatch()) {
                        if (configuration3.getExperiments().isWebViewAsyncDownloadEnabled()) {
                        }
                        InitializeStateLoadWeb initializeStateLoadWeb5 = initializeSDK3.initializeStateLoadWeb;
                        kotlin.c.b(obj7);
                        InitializeStateLoadWeb.Params params117 = new InitializeStateLoadWeb.Params((Configuration) obj7);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj7;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 9;
                        obj9 = initializeStateLoadWeb5.invoke-gIAlu-s(params117, this);
                        if (obj9 == objF) {
                            return objF;
                        }
                        obj11 = obj7;
                        obj12 = obj9;
                        if (Result.isFailure-impl(obj12)) {
                            initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj12);
                            this.L$0 = initializeSDK3;
                            this.L$1 = obj11;
                            this.L$2 = obj12;
                            this.label = 10;
                            if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == objF) {
                                return objF;
                            }
                        }
                        kotlin.c.b(obj12);
                        webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj12).getWebViewDataString();
                        obj7 = obj11;
                        break;
                    } else {
                        webViewData = loadCacheResult.getWebViewData();
                        if (webViewData == null) {
                            throw new IllegalStateException("WebView is missing.".toString());
                        }
                    }
                    InitializeStateCreate initializeStateCreate5 = initializeSDK3.initializeStateCreate;
                    kotlin.c.b(obj7);
                    InitializeStateCreate.Params params118 = new InitializeStateCreate.Params((Configuration) obj7, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj7;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 11;
                    obj13 = initializeStateCreate5.invoke-gIAlu-s(params118, this);
                    if (obj13 == objF) {
                        return objF;
                    }
                    initializeSDK4 = initializeSDK3;
                    if (Result.isFailure-impl(obj13)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj13);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj7;
                        this.label = 12;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == objF) {
                            return objF;
                        }
                    }
                    InitializeStateComplete initializeStateComplete5 = initializeSDK4.initializeStateComplete;
                    kotlin.c.b(obj7);
                    InitializeStateComplete.Params params119 = new InitializeStateComplete.Params((Configuration) obj7);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 13;
                    obj14 = initializeStateComplete5.invoke-gIAlu-s(params119, this);
                    if (obj14 == objF) {
                        return objF;
                    }
                    kotlin.c.b(obj14);
                    obj2 = Result.constructor-impl(s.a);
                    if (Result.isSuccess-impl(obj2)) {
                        obj2 = Result.constructor-impl(obj2);
                    } else {
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            obj2 = Result.constructor-impl(kotlin.c.a(th));
                        }
                    }
                    return Result.box-impl(obj2);
                case Dispatcher.HUNTER_DECODE_FAILED /* 6 */:
                    obj7 = this.L$3;
                    configuration3 = (Configuration) this.L$2;
                    initializeSDK3 = (InitializeSDK) this.L$1;
                    i0Var2 = (i0) this.L$0;
                    kotlin.c.b(obj);
                    InitializeStateLoadCache initializeStateLoadCache6 = initializeSDK3.initializeStateLoadCache;
                    kotlin.c.b(obj7);
                    InitializeStateLoadCache.Params params1110 = new InitializeStateLoadCache.Params((Configuration) obj7);
                    this.L$0 = i0Var2;
                    this.L$1 = initializeSDK3;
                    this.L$2 = configuration3;
                    this.L$3 = obj7;
                    this.label = 7;
                    obj8 = initializeStateLoadCache6.invoke-gIAlu-s(params1110, this);
                    if (obj8 == objF) {
                        return objF;
                    }
                    if (Result.isFailure-impl(obj8)) {
                        errorState2 = ErrorState.LoadCache;
                        th5 = Result.exceptionOrNull-impl(obj8);
                        this.L$0 = obj8;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 8;
                        if (initializeSDK3.m231executeErrorStateBWLJW6A(errorState2, th5, configuration3, this) == objF) {
                            return objF;
                        }
                        obj10 = obj8;
                        th6 = Result.exceptionOrNull-impl(obj10);
                        if (th6 == null) {
                            throw new Exception(ErrorState.LoadCache.toString());
                        }
                        throw th6;
                    }
                    kotlin.c.b(obj8);
                    loadCacheResult = (InitializeStateLoadCache.LoadCacheResult) obj8;
                    if (loadCacheResult.getHasHashMismatch()) {
                        if (configuration3.getExperiments().isWebViewAsyncDownloadEnabled()) {
                        }
                        InitializeStateLoadWeb initializeStateLoadWeb6 = initializeSDK3.initializeStateLoadWeb;
                        kotlin.c.b(obj7);
                        InitializeStateLoadWeb.Params params1111 = new InitializeStateLoadWeb.Params((Configuration) obj7);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj7;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 9;
                        obj9 = initializeStateLoadWeb6.invoke-gIAlu-s(params1111, this);
                        if (obj9 == objF) {
                            return objF;
                        }
                        obj11 = obj7;
                        obj12 = obj9;
                        if (Result.isFailure-impl(obj12)) {
                            initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj12);
                            this.L$0 = initializeSDK3;
                            this.L$1 = obj11;
                            this.L$2 = obj12;
                            this.label = 10;
                            if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == objF) {
                                return objF;
                            }
                        }
                        kotlin.c.b(obj12);
                        webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj12).getWebViewDataString();
                        obj7 = obj11;
                        break;
                    } else {
                        webViewData = loadCacheResult.getWebViewData();
                        if (webViewData == null) {
                            throw new IllegalStateException("WebView is missing.".toString());
                        }
                    }
                    InitializeStateCreate initializeStateCreate6 = initializeSDK3.initializeStateCreate;
                    kotlin.c.b(obj7);
                    InitializeStateCreate.Params params1112 = new InitializeStateCreate.Params((Configuration) obj7, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj7;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 11;
                    obj13 = initializeStateCreate6.invoke-gIAlu-s(params1112, this);
                    if (obj13 == objF) {
                        return objF;
                    }
                    initializeSDK4 = initializeSDK3;
                    if (Result.isFailure-impl(obj13)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj13);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj7;
                        this.label = 12;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == objF) {
                            return objF;
                        }
                    }
                    InitializeStateComplete initializeStateComplete6 = initializeSDK4.initializeStateComplete;
                    kotlin.c.b(obj7);
                    InitializeStateComplete.Params params1113 = new InitializeStateComplete.Params((Configuration) obj7);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 13;
                    obj14 = initializeStateComplete6.invoke-gIAlu-s(params1113, this);
                    if (obj14 == objF) {
                        return objF;
                    }
                    kotlin.c.b(obj14);
                    obj2 = Result.constructor-impl(s.a);
                    if (Result.isSuccess-impl(obj2)) {
                        obj2 = Result.constructor-impl(obj2);
                    } else {
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            obj2 = Result.constructor-impl(kotlin.c.a(th));
                        }
                    }
                    return Result.box-impl(obj2);
                case Dispatcher.HUNTER_DELAY_NEXT_BATCH /* 7 */:
                    obj7 = this.L$3;
                    configuration3 = (Configuration) this.L$2;
                    initializeSDK3 = (InitializeSDK) this.L$1;
                    i0Var2 = (i0) this.L$0;
                    kotlin.c.b(obj);
                    obj8 = ((Result) obj).unbox-impl();
                    if (Result.isFailure-impl(obj8)) {
                        errorState2 = ErrorState.LoadCache;
                        th5 = Result.exceptionOrNull-impl(obj8);
                        this.L$0 = obj8;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 8;
                        if (initializeSDK3.m231executeErrorStateBWLJW6A(errorState2, th5, configuration3, this) == objF) {
                            return objF;
                        }
                        obj10 = obj8;
                        th6 = Result.exceptionOrNull-impl(obj10);
                        if (th6 == null) {
                            throw new Exception(ErrorState.LoadCache.toString());
                        }
                        throw th6;
                    }
                    kotlin.c.b(obj8);
                    loadCacheResult = (InitializeStateLoadCache.LoadCacheResult) obj8;
                    if (loadCacheResult.getHasHashMismatch()) {
                        if (configuration3.getExperiments().isWebViewAsyncDownloadEnabled()) {
                        }
                        InitializeStateLoadWeb initializeStateLoadWeb7 = initializeSDK3.initializeStateLoadWeb;
                        kotlin.c.b(obj7);
                        InitializeStateLoadWeb.Params params1114 = new InitializeStateLoadWeb.Params((Configuration) obj7);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj7;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 9;
                        obj9 = initializeStateLoadWeb7.invoke-gIAlu-s(params1114, this);
                        if (obj9 == objF) {
                            return objF;
                        }
                        obj11 = obj7;
                        obj12 = obj9;
                        if (Result.isFailure-impl(obj12)) {
                            initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj12);
                            this.L$0 = initializeSDK3;
                            this.L$1 = obj11;
                            this.L$2 = obj12;
                            this.label = 10;
                            if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == objF) {
                                return objF;
                            }
                        }
                        kotlin.c.b(obj12);
                        webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj12).getWebViewDataString();
                        obj7 = obj11;
                        break;
                    } else {
                        webViewData = loadCacheResult.getWebViewData();
                        if (webViewData == null) {
                            throw new IllegalStateException("WebView is missing.".toString());
                        }
                    }
                    InitializeStateCreate initializeStateCreate7 = initializeSDK3.initializeStateCreate;
                    kotlin.c.b(obj7);
                    InitializeStateCreate.Params params1115 = new InitializeStateCreate.Params((Configuration) obj7, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj7;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 11;
                    obj13 = initializeStateCreate7.invoke-gIAlu-s(params1115, this);
                    if (obj13 == objF) {
                        return objF;
                    }
                    initializeSDK4 = initializeSDK3;
                    if (Result.isFailure-impl(obj13)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj13);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj7;
                        this.label = 12;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == objF) {
                            return objF;
                        }
                    }
                    InitializeStateComplete initializeStateComplete7 = initializeSDK4.initializeStateComplete;
                    kotlin.c.b(obj7);
                    InitializeStateComplete.Params params1116 = new InitializeStateComplete.Params((Configuration) obj7);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 13;
                    obj14 = initializeStateComplete7.invoke-gIAlu-s(params1116, this);
                    if (obj14 == objF) {
                        return objF;
                    }
                    kotlin.c.b(obj14);
                    obj2 = Result.constructor-impl(s.a);
                    if (Result.isSuccess-impl(obj2)) {
                        obj2 = Result.constructor-impl(obj2);
                    } else {
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            obj2 = Result.constructor-impl(kotlin.c.a(th));
                        }
                    }
                    return Result.box-impl(obj2);
                case 8:
                    obj10 = this.L$0;
                    kotlin.c.b(obj);
                    ((Result) obj).unbox-impl();
                    th6 = Result.exceptionOrNull-impl(obj10);
                    if (th6 == null) {
                        throw new Exception(ErrorState.LoadCache.toString());
                    }
                    throw th6;
                case Dispatcher.NETWORK_STATE_CHANGE /* 9 */:
                    obj7 = this.L$1;
                    InitializeSDK initializeSDK5 = (InitializeSDK) this.L$0;
                    kotlin.c.b(obj);
                    obj9 = ((Result) obj).unbox-impl();
                    initializeSDK3 = initializeSDK5;
                    obj11 = obj7;
                    obj12 = obj9;
                    if (Result.isFailure-impl(obj12)) {
                        initializationExceptionOrThrow2 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj12);
                        this.L$0 = initializeSDK3;
                        this.L$1 = obj11;
                        this.L$2 = obj12;
                        this.label = 10;
                        if (initializeSDK3.handleInitializationException(initializationExceptionOrThrow2, this) == objF) {
                            return objF;
                        }
                    }
                    kotlin.c.b(obj12);
                    webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj12).getWebViewDataString();
                    obj7 = obj11;
                    InitializeStateCreate initializeStateCreate8 = initializeSDK3.initializeStateCreate;
                    kotlin.c.b(obj7);
                    InitializeStateCreate.Params params1117 = new InitializeStateCreate.Params((Configuration) obj7, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj7;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 11;
                    obj13 = initializeStateCreate8.invoke-gIAlu-s(params1117, this);
                    if (obj13 == objF) {
                        return objF;
                    }
                    initializeSDK4 = initializeSDK3;
                    if (Result.isFailure-impl(obj13)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj13);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj7;
                        this.label = 12;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == objF) {
                            return objF;
                        }
                    }
                    InitializeStateComplete initializeStateComplete8 = initializeSDK4.initializeStateComplete;
                    kotlin.c.b(obj7);
                    InitializeStateComplete.Params params1118 = new InitializeStateComplete.Params((Configuration) obj7);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 13;
                    obj14 = initializeStateComplete8.invoke-gIAlu-s(params1118, this);
                    if (obj14 == objF) {
                        return objF;
                    }
                    kotlin.c.b(obj14);
                    obj2 = Result.constructor-impl(s.a);
                    if (Result.isSuccess-impl(obj2)) {
                        obj2 = Result.constructor-impl(obj2);
                    } else {
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            obj2 = Result.constructor-impl(kotlin.c.a(th));
                        }
                    }
                    return Result.box-impl(obj2);
                case 10:
                    obj12 = this.L$2;
                    obj11 = this.L$1;
                    initializeSDK3 = (InitializeSDK) this.L$0;
                    kotlin.c.b(obj);
                    kotlin.c.b(obj12);
                    webViewData = ((InitializeStateLoadWeb.LoadWebResult) obj12).getWebViewDataString();
                    obj7 = obj11;
                    InitializeStateCreate initializeStateCreate9 = initializeSDK3.initializeStateCreate;
                    kotlin.c.b(obj7);
                    InitializeStateCreate.Params params1119 = new InitializeStateCreate.Params((Configuration) obj7, webViewData);
                    this.L$0 = initializeSDK3;
                    this.L$1 = obj7;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 11;
                    obj13 = initializeStateCreate9.invoke-gIAlu-s(params1119, this);
                    if (obj13 == objF) {
                        return objF;
                    }
                    initializeSDK4 = initializeSDK3;
                    if (Result.isFailure-impl(obj13)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj13);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj7;
                        this.label = 12;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == objF) {
                            return objF;
                        }
                    }
                    InitializeStateComplete initializeStateComplete9 = initializeSDK4.initializeStateComplete;
                    kotlin.c.b(obj7);
                    InitializeStateComplete.Params params11110 = new InitializeStateComplete.Params((Configuration) obj7);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 13;
                    obj14 = initializeStateComplete9.invoke-gIAlu-s(params11110, this);
                    if (obj14 == objF) {
                        return objF;
                    }
                    kotlin.c.b(obj14);
                    obj2 = Result.constructor-impl(s.a);
                    if (Result.isSuccess-impl(obj2)) {
                        obj2 = Result.constructor-impl(obj2);
                    } else {
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            obj2 = Result.constructor-impl(kotlin.c.a(th));
                        }
                    }
                    return Result.box-impl(obj2);
                case Dispatcher.TAG_PAUSE /* 11 */:
                    obj7 = this.L$1;
                    initializeSDK4 = (InitializeSDK) this.L$0;
                    kotlin.c.b(obj);
                    obj13 = ((Result) obj).unbox-impl();
                    if (Result.isFailure-impl(obj13)) {
                        initializationExceptionOrThrow3 = ResultExtensionsKt.getInitializationExceptionOrThrow(obj13);
                        this.L$0 = initializeSDK4;
                        this.L$1 = obj7;
                        this.label = 12;
                        if (initializeSDK4.handleInitializationException(initializationExceptionOrThrow3, this) == objF) {
                            return objF;
                        }
                    }
                    InitializeStateComplete initializeStateComplete10 = initializeSDK4.initializeStateComplete;
                    kotlin.c.b(obj7);
                    InitializeStateComplete.Params params11111 = new InitializeStateComplete.Params((Configuration) obj7);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 13;
                    obj14 = initializeStateComplete10.invoke-gIAlu-s(params11111, this);
                    if (obj14 == objF) {
                        return objF;
                    }
                    kotlin.c.b(obj14);
                    obj2 = Result.constructor-impl(s.a);
                    if (Result.isSuccess-impl(obj2)) {
                        obj2 = Result.constructor-impl(obj2);
                    } else {
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            obj2 = Result.constructor-impl(kotlin.c.a(th));
                        }
                    }
                    return Result.box-impl(obj2);
                case Dispatcher.TAG_RESUME /* 12 */:
                    obj7 = this.L$1;
                    initializeSDK4 = (InitializeSDK) this.L$0;
                    kotlin.c.b(obj);
                    InitializeStateComplete initializeStateComplete11 = initializeSDK4.initializeStateComplete;
                    kotlin.c.b(obj7);
                    InitializeStateComplete.Params params11112 = new InitializeStateComplete.Params((Configuration) obj7);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 13;
                    obj14 = initializeStateComplete11.invoke-gIAlu-s(params11112, this);
                    if (obj14 == objF) {
                        return objF;
                    }
                    kotlin.c.b(obj14);
                    obj2 = Result.constructor-impl(s.a);
                    if (Result.isSuccess-impl(obj2)) {
                        obj2 = Result.constructor-impl(obj2);
                    } else {
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            obj2 = Result.constructor-impl(kotlin.c.a(th));
                        }
                    }
                    return Result.box-impl(obj2);
                case Dispatcher.REQUEST_BATCH_RESUME /* 13 */:
                    kotlin.c.b(obj);
                    obj14 = ((Result) obj).unbox-impl();
                    kotlin.c.b(obj14);
                    obj2 = Result.constructor-impl(s.a);
                    if (Result.isSuccess-impl(obj2)) {
                        obj2 = Result.constructor-impl(obj2);
                    } else {
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            obj2 = Result.constructor-impl(kotlin.c.a(th));
                        }
                    }
                    return Result.box-impl(obj2);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th7) {
            Result.a aVar2 = Result.Companion;
            obj2 = Result.constructor-impl(kotlin.c.a(th7));
        }
    }
}
