package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.extensions.TaskExtensionsKt;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.network.model.RequestType;
import com.unity3d.services.core.properties.SdkProperties;
import hi.h;
import hi.i0;
import ih.s;
import java.io.File;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import nh.a;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: InitializeStateLoadWeb.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@d(c = "com.unity3d.services.core.domain.task.InitializeStateLoadWeb$doWork$2", f = "InitializeStateLoadWeb.kt", l = {46, 64, 71}, m = "invokeSuspend")
public final class InitializeStateLoadWeb$doWork$2 extends SuspendLambda implements p<i0, c<? super Result<? extends InitializeStateLoadWeb.LoadWebResult>>, Object> {
    public final /* synthetic */ InitializeStateLoadWeb.Params $params;
    private /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ InitializeStateLoadWeb this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeStateLoadWeb$doWork$2(InitializeStateLoadWeb.Params params, InitializeStateLoadWeb initializeStateLoadWeb, c<? super InitializeStateLoadWeb$doWork$2> cVar) {
        super(2, cVar);
        this.$params = params;
        this.this$0 = initializeStateLoadWeb;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        InitializeStateLoadWeb$doWork$2 initializeStateLoadWeb$doWork$2 = new InitializeStateLoadWeb$doWork$2(this.$params, this.this$0, cVar);
        initializeStateLoadWeb$doWork$2.L$0 = obj;
        return initializeStateLoadWeb$doWork$2;
    }

    public final Object invoke(i0 i0Var, c<? super Result<InitializeStateLoadWeb.LoadWebResult>> cVar) {
        return ((InitializeStateLoadWeb$doWork$2) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0167 */
    /* JADX WARN: Code duplicated, block: B:50:0x0185 */
    /* JADX WARN: Code duplicated, block: B:52:0x0189 */
    /* JADX WARN: Code duplicated, block: B:63:0x01d3 */
    /* JADX WARN: Code duplicated, block: B:70:0x01fe */
    /* JADX WARN: Code duplicated, block: B:71:0x0203 */
    /* JADX WARN: Code duplicated, block: B:73:0x0209 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.unity3d.services.core.network.model.HttpRequest] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3;
        Throwable th;
        InitializeStateLoadWeb.Params params;
        InitializeStateLoadWeb initializeStateLoadWeb;
        Object obj4;
        ?? r1;
        String string;
        Object obj5;
        ?? r2;
        Object objG;
        Throwable th2;
        String webViewHash;
        HttpRequest httpRequest;
        Object objWithRetry;
        Object objF = a.f();
        int i = this.label;
        ?? r3 = 1;
        ?? r4 = 1;
        try {
            try {
                try {
                    if (i != 0) {
                        if (i == 1) {
                            HttpRequest httpRequest2 = (HttpRequest) this.L$3;
                            initializeStateLoadWeb = (InitializeStateLoadWeb) this.L$2;
                            params = (InitializeStateLoadWeb.Params) this.L$1;
                            kotlin.c.b(obj);
                            objWithRetry = obj;
                            r3 = httpRequest2;
                        } else if (i == 2) {
                            HttpRequest httpRequest3 = (HttpRequest) this.L$2;
                            initializeStateLoadWeb = (InitializeStateLoadWeb) this.L$1;
                            params = (InitializeStateLoadWeb.Params) this.L$0;
                            kotlin.c.b(obj);
                            obj5 = ((Result) obj).unbox-impl();
                            r4 = httpRequest3;
                            obj3 = Result.constructor-impl(Result.box-impl(obj5));
                            r2 = r4;
                            if (Result.isSuccess-impl(obj3)) {
                                throw new InitializationException(ErrorState.NetworkWebviewRequest, new Exception("No connected events within the timeout!"), params.getConfig());
                            }
                            CoroutineDispatcher io = initializeStateLoadWeb.dispatchers.getIo();
                            InitializeStateLoadWeb$doWork$2$1$webViewData$1 initializeStateLoadWeb$doWork$2$1$webViewData$1 = new InitializeStateLoadWeb$doWork$2$1$webViewData$1(initializeStateLoadWeb, r2, null);
                            this.L$0 = params;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 3;
                            objG = h.g(io, initializeStateLoadWeb$doWork$2$1$webViewData$1, this);
                            if (objG == objF) {
                                return objF;
                            }
                        } else {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            InitializeStateLoadWeb.Params params2 = (InitializeStateLoadWeb.Params) this.L$0;
                            kotlin.c.b(obj);
                            params = params2;
                            objG = obj;
                        }
                        string = (String) objG;
                        webViewHash = params.getConfig().getWebViewHash();
                        if (webViewHash != null && !wh.p.b(Utilities.Sha256(string), webViewHash)) {
                            throw new InitializationException(ErrorState.InvalidHash, new Exception("Invalid webViewHash"), params.getConfig());
                        }
                        if (webViewHash != null) {
                            Utilities.writeFile(new File(SdkProperties.getLocalWebViewFile()), string);
                        }
                        obj2 = Result.constructor-impl(new InitializeStateLoadWeb.LoadWebResult(params.getConfig(), string));
                        if (Result.isSuccess-impl(obj2)) {
                            obj2 = Result.constructor-impl(obj2);
                        } else {
                            th2 = Result.exceptionOrNull-impl(obj2);
                            if (th2 != null) {
                                obj2 = Result.constructor-impl(kotlin.c.a(th2));
                            }
                        }
                        return Result.box-impl(obj2);
                    }
                    kotlin.c.b(obj);
                    i0 i0Var = (i0) this.L$0;
                    InitializeStateLoadWeb.Params params3 = this.$params;
                    InitializeStateLoadWeb initializeStateLoadWeb2 = this.this$0;
                    Result.a aVar = Result.Companion;
                    DeviceLog.info("Unity Ads init: loading webapp from " + params3.getConfig().getWebViewUrl());
                    String webViewUrl = params3.getConfig().getWebViewUrl();
                    wh.p.f(webViewUrl, "params.config.webViewUrl");
                    HttpRequest httpRequest4 = new HttpRequest(webViewUrl, null, RequestType.GET, null, null, null, null, null, null, 0, 0, 0, 0, false, null, null, 0, 131066, null);
                    try {
                        int maxRetries = params3.getConfig().getMaxRetries();
                        double retryScalingFactor = params3.getConfig().getRetryScalingFactor();
                        long retryDelay = params3.getConfig().getRetryDelay();
                        InitializationException initializationException = new InitializationException(ErrorState.NetworkWebviewRequest, new Exception(), params3.getConfig());
                        InitializeStateLoadWeb$doWork$2$1$webViewDataResult$1$1 initializeStateLoadWeb$doWork$2$1$webViewDataResult$1$1 = new InitializeStateLoadWeb$doWork$2$1$webViewDataResult$1$1(initializeStateLoadWeb2, httpRequest4, null);
                        this.L$0 = i0Var;
                        this.L$1 = params3;
                        this.L$2 = initializeStateLoadWeb2;
                        this.L$3 = httpRequest4;
                        this.label = 1;
                        httpRequest = httpRequest4;
                        try {
                            objWithRetry = TaskExtensionsKt.withRetry(retryDelay, maxRetries, retryScalingFactor, initializationException, initializeStateLoadWeb$doWork$2$1$webViewDataResult$1$1, this);
                            if (objWithRetry == objF) {
                                return objF;
                            }
                            r3 = httpRequest;
                            params = params3;
                            initializeStateLoadWeb = initializeStateLoadWeb2;
                        } catch (Throwable th3) {
                            th = th3;
                            r3 = httpRequest;
                            params = params3;
                            initializeStateLoadWeb = initializeStateLoadWeb2;
                            Result.a aVar2 = Result.Companion;
                            obj4 = Result.constructor-impl(kotlin.c.a(th));
                            r1 = r3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        httpRequest = httpRequest4;
                    }
                    obj4 = Result.constructor-impl((HttpResponse) objWithRetry);
                    r1 = r3;
                } catch (Throwable th5) {
                    th = th5;
                }
                if (Result.isFailure-impl(obj4)) {
                    InitializeStateNetworkError initializeStateNetworkError = initializeStateLoadWeb.initializeStateNetworkError;
                    InitializeStateNetworkError.Params params4 = new InitializeStateNetworkError.Params(params.getConfig());
                    this.L$0 = params;
                    this.L$1 = initializeStateLoadWeb;
                    this.L$2 = r1;
                    this.L$3 = null;
                    this.label = 2;
                    obj5 = initializeStateNetworkError.invoke-gIAlu-s(params4, this);
                    r4 = r1;
                    if (obj5 == objF) {
                        return objF;
                    }
                    obj3 = Result.constructor-impl(Result.box-impl(obj5));
                    r2 = r4;
                    if (Result.isSuccess-impl(obj3)) {
                        throw new InitializationException(ErrorState.NetworkWebviewRequest, new Exception("No connected events within the timeout!"), params.getConfig());
                    }
                    CoroutineDispatcher io2 = initializeStateLoadWeb.dispatchers.getIo();
                    InitializeStateLoadWeb$doWork$2$1$webViewData$1 initializeStateLoadWeb$doWork$2$1$webViewData$2 = new InitializeStateLoadWeb$doWork$2$1$webViewData$1(initializeStateLoadWeb, r2, null);
                    this.L$0 = params;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 3;
                    objG = h.g(io2, initializeStateLoadWeb$doWork$2$1$webViewData$2, this);
                    if (objG == objF) {
                        return objF;
                    }
                    string = (String) objG;
                } else {
                    kotlin.c.b(obj4);
                    string = ((HttpResponse) obj4).getBody().toString();
                }
            } catch (Throwable th6) {
                Result.a aVar3 = Result.Companion;
                obj3 = Result.constructor-impl(kotlin.c.a(th6));
                r2 = r4;
            }
            webViewHash = params.getConfig().getWebViewHash();
            if (webViewHash != null) {
                throw new InitializationException(ErrorState.InvalidHash, new Exception("Invalid webViewHash"), params.getConfig());
            }
            if (webViewHash != null) {
                Utilities.writeFile(new File(SdkProperties.getLocalWebViewFile()), string);
            }
            obj2 = Result.constructor-impl(new InitializeStateLoadWeb.LoadWebResult(params.getConfig(), string));
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th7) {
            Result.a aVar4 = Result.Companion;
            obj2 = Result.constructor-impl(kotlin.c.a(th7));
        }
        if (Result.isSuccess-impl(obj2)) {
            obj2 = Result.constructor-impl(obj2);
        } else {
            th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                obj2 = Result.constructor-impl(kotlin.c.a(th2));
            }
        }
        return Result.box-impl(obj2);
    }
}
