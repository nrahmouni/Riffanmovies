package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ConfigurationLoader;
import com.unity3d.services.core.configuration.ConfigurationRequestFactory;
import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.configuration.InitRequestType;
import com.unity3d.services.core.configuration.InitializeEventsMetricSender;
import com.unity3d.services.core.configuration.PrivacyConfigStorage;
import com.unity3d.services.core.configuration.PrivacyConfigurationLoader;
import com.unity3d.services.core.device.reader.DeviceInfoDataFactory;
import com.unity3d.services.core.extensions.AbortRetryException;
import com.unity3d.services.core.extensions.TaskExtensionsKt;
import com.unity3d.services.core.network.core.HttpClient;
import hi.h;
import hi.i0;
import ih.s;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import nh.a;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: InitializeStateConfigWithLoader.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@d(c = "com.unity3d.services.core.domain.task.InitializeStateConfigWithLoader$doWork$2", f = "InitializeStateConfigWithLoader.kt", l = {58, 101, 109}, m = "invokeSuspend")
public final class InitializeStateConfigWithLoader$doWork$2 extends SuspendLambda implements p<i0, c<? super Result<? extends Configuration>>, Object> {
    public final /* synthetic */ InitializeStateConfigWithLoader.Params $params;
    private /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public final /* synthetic */ InitializeStateConfigWithLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeStateConfigWithLoader$doWork$2(InitializeStateConfigWithLoader initializeStateConfigWithLoader, InitializeStateConfigWithLoader.Params params, c<? super InitializeStateConfigWithLoader$doWork$2> cVar) {
        super(2, cVar);
        this.this$0 = initializeStateConfigWithLoader;
        this.$params = params;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        InitializeStateConfigWithLoader$doWork$2 initializeStateConfigWithLoader$doWork$2 = new InitializeStateConfigWithLoader$doWork$2(this.this$0, this.$params, cVar);
        initializeStateConfigWithLoader$doWork$2.L$0 = obj;
        return initializeStateConfigWithLoader$doWork$2;
    }

    public final Object invoke(i0 i0Var, c<? super Result<? extends Configuration>> cVar) {
        return ((InitializeStateConfigWithLoader$doWork$2) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x01a9 */
    /* JADX WARN: Code duplicated, block: B:55:0x01d4 */
    /* JADX WARN: Code duplicated, block: B:56:0x01d5 */
    /* JADX WARN: Code duplicated, block: B:58:0x01e1 */
    /* JADX WARN: Code duplicated, block: B:69:0x0224 */
    /* JADX WARN: Code duplicated, block: B:70:0x0229 */
    /* JADX WARN: Code duplicated, block: B:72:0x022f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v38, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v75 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v14, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r1v15, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.unity3d.services.core.domain.task.InitializeStateConfigWithLoader$Params, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.unity3d.services.core.domain.task.InitializeStateConfigWithLoader$Params] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Throwable th;
        Throwable th2;
        InitializeStateConfigWithLoader initializeStateConfigWithLoader;
        Object obj3;
        InitializeStateConfigWithLoader initializeStateConfigWithLoader2;
        ?? r4;
        Object obj4;
        ?? r3;
        ?? r2;
        Configuration configuration;
        ?? r0;
        Object obj5;
        ?? r5;
        ?? r6;
        ?? r7;
        ?? r1;
        ?? r8;
        ?? r9;
        CoroutineDispatcher io2;
        InitializeStateConfigWithLoader$doWork$2$1$1 initializeStateConfigWithLoader$doWork$2$1$1;
        ?? r10;
        ?? r11;
        Throwable th3;
        ?? r12;
        Ref.ObjectRef objectRef;
        ?? r13 = "";
        Object objF = a.f();
        ?? r14 = this.label;
        ?? r15 = 1;
        ?? r16 = 1;
        try {
            try {
                try {
                    if (r14 != 0) {
                        if (r14 == 1) {
                            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) this.L$4;
                            Ref.ObjectRef objectRef3 = (Ref.ObjectRef) this.L$3;
                            InitializeStateConfigWithLoader.Params params = (InitializeStateConfigWithLoader.Params) this.L$2;
                            initializeStateConfigWithLoader = (InitializeStateConfigWithLoader) this.L$1;
                            kotlin.c.b(obj);
                            r13 = objectRef2;
                            r14 = objectRef3;
                            r15 = params;
                        } else if (r14 == 2) {
                            Ref.ObjectRef objectRef4 = (Ref.ObjectRef) this.L$4;
                            Ref.ObjectRef objectRef5 = (Ref.ObjectRef) this.L$3;
                            Ref.ObjectRef objectRef6 = (Ref.ObjectRef) this.L$2;
                            InitializeStateConfigWithLoader.Params params2 = (InitializeStateConfigWithLoader.Params) this.L$1;
                            initializeStateConfigWithLoader2 = (InitializeStateConfigWithLoader) this.L$0;
                            kotlin.c.b(obj);
                            obj5 = ((Result) obj).unbox-impl();
                            r13 = objectRef4;
                            r14 = objectRef5;
                            r16 = objectRef6;
                            r4 = params2;
                            obj4 = Result.constructor-impl(Result.box-impl(obj5));
                            r1 = r13;
                            r7 = r14;
                            r6 = r16;
                            r5 = r4;
                            r8 = r7;
                            r9 = r5;
                            if (!Result.isSuccess-impl(obj4)) {
                                throw new InitializationException(ErrorState.NetworkConfigRequest, new Exception("No connected events within the timeout!"), r9.getConfig());
                            }
                            InitializeEventsMetricSender.getInstance().onRetryConfig();
                            io2 = initializeStateConfigWithLoader2.dispatchers.getIo();
                            initializeStateConfigWithLoader$doWork$2$1$1 = new InitializeStateConfigWithLoader$doWork$2$1$1(r6, r8, initializeStateConfigWithLoader2, r9, null);
                            this.L$0 = r8;
                            this.L$1 = r1;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.label = 3;
                            if (h.g(io2, initializeStateConfigWithLoader$doWork$2$1$1, this) == objF) {
                                return objF;
                            }
                            r10 = r1;
                            r11 = r8;
                        } else {
                            if (r14 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Ref.ObjectRef objectRef7 = (Ref.ObjectRef) this.L$1;
                            Ref.ObjectRef objectRef8 = (Ref.ObjectRef) this.L$0;
                            kotlin.c.b(obj);
                            r10 = objectRef7;
                            r11 = objectRef8;
                        }
                        configuration = (Configuration) ((Ref.ObjectRef) r11).element;
                        ?? r17 = r11;
                        r12 = r10;
                        r0 = r17;
                        ((Ref.ObjectRef) r12).element = configuration;
                        obj2 = Result.constructor-impl((Configuration) ((Ref.ObjectRef) r0).element);
                        if (Result.isSuccess-impl(obj2)) {
                            obj2 = Result.constructor-impl(obj2);
                        } else {
                            th3 = Result.exceptionOrNull-impl(obj2);
                            if (th3 != null) {
                                obj2 = Result.constructor-impl(kotlin.c.a(th3));
                            }
                        }
                        return Result.box-impl(obj2);
                    }
                    kotlin.c.b(obj);
                    i0 i0Var = (i0) this.L$0;
                    InitializeStateConfigWithLoader initializeStateConfigWithLoader3 = this.this$0;
                    InitializeStateConfigWithLoader.Params params3 = this.$params;
                    Result.a aVar = Result.Companion;
                    PrivacyConfigStorage privacyConfigStorage = PrivacyConfigStorage.getInstance();
                    DeviceInfoDataFactory deviceInfoDataFactory = new DeviceInfoDataFactory(initializeStateConfigWithLoader3.sdkMetricsSender);
                    Ref.ObjectRef objectRef9 = new Ref.ObjectRef();
                    ConfigurationLoader configurationLoader = new ConfigurationLoader(new ConfigurationRequestFactory(params3.getConfig(), deviceInfoDataFactory.getDeviceInfoData(InitRequestType.TOKEN)), initializeStateConfigWithLoader3.sdkMetricsSender, (HttpClient) initializeStateConfigWithLoader3.getServiceProvider().getRegistry().getService("", wh.s.b(HttpClient.class)));
                    objectRef9.element = configurationLoader;
                    objectRef9.element = new PrivacyConfigurationLoader(configurationLoader, new ConfigurationRequestFactory(params3.getConfig(), deviceInfoDataFactory.getDeviceInfoData(InitRequestType.PRIVACY)), privacyConfigStorage, (HttpClient) initializeStateConfigWithLoader3.getServiceProvider().getRegistry().getService("", wh.s.b(HttpClient.class)));
                    Ref.ObjectRef objectRef10 = new Ref.ObjectRef();
                    objectRef10.element = new Configuration();
                    try {
                        int maxRetries = params3.getConfig().getMaxRetries();
                        double retryScalingFactor = params3.getConfig().getRetryScalingFactor();
                        long retryDelay = params3.getConfig().getRetryDelay();
                        InitializationException initializationException = new InitializationException(ErrorState.NetworkConfigRequest, new Exception(), params3.getConfig());
                        InitializeStateConfigWithLoader$doWork$2$1$configResult$1$1 initializeStateConfigWithLoader$doWork$2$1$configResult$1$1 = new InitializeStateConfigWithLoader$doWork$2$1$configResult$1$1(initializeStateConfigWithLoader3, objectRef9, objectRef10, null);
                        this.L$0 = i0Var;
                        this.L$1 = initializeStateConfigWithLoader3;
                        this.L$2 = params3;
                        this.L$3 = objectRef9;
                        this.L$4 = objectRef10;
                        this.label = 1;
                        objectRef = objectRef9;
                        try {
                            if (TaskExtensionsKt.withRetry(retryDelay, maxRetries, retryScalingFactor, initializationException, initializeStateConfigWithLoader$doWork$2$1$configResult$1$1, this) == objF) {
                                return objF;
                            }
                            r13 = objectRef10;
                            r14 = objectRef;
                            initializeStateConfigWithLoader = initializeStateConfigWithLoader3;
                            r15 = params3;
                        } catch (Throwable th4) {
                            th2 = th4;
                            r13 = objectRef10;
                            r14 = objectRef;
                            initializeStateConfigWithLoader = initializeStateConfigWithLoader3;
                            r15 = params3;
                            Result.a aVar2 = Result.Companion;
                            obj3 = Result.constructor-impl(kotlin.c.a(th2));
                            r13 = r13;
                            r2 = r14;
                            r3 = r15;
                        }
                    } catch (Throwable th5) {
                        th2 = th5;
                        objectRef = objectRef9;
                    }
                    obj3 = Result.constructor-impl(s.a);
                    r13 = r13;
                    r2 = r14;
                    r3 = r15;
                } catch (Throwable th6) {
                    th2 = th6;
                }
                initializeStateConfigWithLoader2 = initializeStateConfigWithLoader;
                r4 = r3;
                r16 = r2;
                if (Result.isFailure-impl(obj3)) {
                    Throwable th7 = Result.exceptionOrNull-impl(obj3);
                    if (th7 instanceof AbortRetryException) {
                        throw new InitializationException(ErrorState.NetworkConfigRequest, (Exception) th7, r4.getConfig());
                    }
                    try {
                        InitializeStateNetworkError initializeStateNetworkError = initializeStateConfigWithLoader2.initializeStateNetworkError;
                        InitializeStateNetworkError.Params params4 = new InitializeStateNetworkError.Params(r4.getConfig());
                        this.L$0 = initializeStateConfigWithLoader2;
                        this.L$1 = r4;
                        this.L$2 = r16;
                        this.L$3 = r13;
                        this.L$4 = r13;
                        this.label = 2;
                        obj5 = initializeStateNetworkError.invoke-gIAlu-s(params4, this);
                        if (obj5 == objF) {
                            return objF;
                        }
                        r14 = r13;
                        r13 = r13;
                        r16 = r16;
                        r4 = r4;
                        obj4 = Result.constructor-impl(Result.box-impl(obj5));
                        r1 = r13;
                        r7 = r14;
                        r6 = r16;
                        r5 = r4;
                        r8 = r7;
                        r9 = r5;
                        if (!Result.isSuccess-impl(obj4)) {
                            throw new InitializationException(ErrorState.NetworkConfigRequest, new Exception("No connected events within the timeout!"), r9.getConfig());
                        }
                        InitializeEventsMetricSender.getInstance().onRetryConfig();
                        io2 = initializeStateConfigWithLoader2.dispatchers.getIo();
                        initializeStateConfigWithLoader$doWork$2$1$1 = new InitializeStateConfigWithLoader$doWork$2$1$1(r6, r8, initializeStateConfigWithLoader2, r9, null);
                        this.L$0 = r8;
                        this.L$1 = r1;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 3;
                        if (h.g(io2, initializeStateConfigWithLoader$doWork$2$1$1, this) == objF) {
                            return objF;
                        }
                        r10 = r1;
                        r11 = r8;
                        configuration = (Configuration) ((Ref.ObjectRef) r11).element;
                        ?? r18 = r11;
                        r12 = r10;
                        r0 = r18;
                    } catch (Throwable th8) {
                        th = th8;
                        r14 = r13;
                        Result.a aVar3 = Result.Companion;
                        obj4 = Result.constructor-impl(kotlin.c.a(th));
                        r1 = r13;
                        r7 = r14;
                        r6 = r16;
                        r5 = r4;
                    }
                } else {
                    configuration = (Configuration) ((Ref.ObjectRef) r13).element;
                    r0 = r13;
                    r12 = r13;
                }
            } catch (Throwable th9) {
                th = th9;
                Result.a aVar4 = Result.Companion;
                obj4 = Result.constructor-impl(kotlin.c.a(th));
                r1 = r13;
                r7 = r14;
                r6 = r16;
                r5 = r4;
                r8 = r7;
                r9 = r5;
                if (!Result.isSuccess-impl(obj4)) {
                    throw new InitializationException(ErrorState.NetworkConfigRequest, new Exception("No connected events within the timeout!"), r9.getConfig());
                }
                InitializeEventsMetricSender.getInstance().onRetryConfig();
                io2 = initializeStateConfigWithLoader2.dispatchers.getIo();
                initializeStateConfigWithLoader$doWork$2$1$1 = new InitializeStateConfigWithLoader$doWork$2$1$1(r6, r8, initializeStateConfigWithLoader2, r9, null);
                this.L$0 = r8;
                this.L$1 = r1;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 3;
                if (h.g(io2, initializeStateConfigWithLoader$doWork$2$1$1, this) == objF) {
                    return objF;
                }
                r10 = r1;
                r11 = r8;
                configuration = (Configuration) ((Ref.ObjectRef) r11).element;
                ?? r19 = r11;
                r12 = r10;
                r0 = r19;
                ((Ref.ObjectRef) r12).element = configuration;
                obj2 = Result.constructor-impl((Configuration) ((Ref.ObjectRef) r0).element);
                if (Result.isSuccess-impl(obj2)) {
                    obj2 = Result.constructor-impl(obj2);
                } else {
                    th3 = Result.exceptionOrNull-impl(obj2);
                    if (th3 != null) {
                        obj2 = Result.constructor-impl(kotlin.c.a(th3));
                    }
                }
                return Result.box-impl(obj2);
            }
            ((Ref.ObjectRef) r12).element = configuration;
            obj2 = Result.constructor-impl((Configuration) ((Ref.ObjectRef) r0).element);
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th10) {
            Result.a aVar5 = Result.Companion;
            obj2 = Result.constructor-impl(kotlin.c.a(th10));
        }
        if (Result.isSuccess-impl(obj2)) {
            obj2 = Result.constructor-impl(obj2);
        } else {
            th3 = Result.exceptionOrNull-impl(obj2);
            if (th3 != null) {
                obj2 = Result.constructor-impl(kotlin.c.a(th3));
            }
        }
        return Result.box-impl(obj2);
    }
}
