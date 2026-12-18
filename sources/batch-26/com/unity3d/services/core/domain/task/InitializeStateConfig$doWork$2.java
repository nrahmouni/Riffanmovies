package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.properties.SdkProperties;
import com.unity3d.services.core.request.NetworkIOException;
import hi.i0;
import ih.s;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import nh.a;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: InitializeStateConfig.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@d(c = "com.unity3d.services.core.domain.task.InitializeStateConfig$doWork$2", f = "InitializeStateConfig.kt", l = {32}, m = "invokeSuspend")
public final class InitializeStateConfig$doWork$2 extends SuspendLambda implements p<i0, c<? super Result<? extends Configuration>>, Object> {
    public final /* synthetic */ InitializeStateConfig.Params $params;
    public Object L$0;
    public int label;
    public final /* synthetic */ InitializeStateConfig this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeStateConfig$doWork$2(InitializeStateConfig.Params params, InitializeStateConfig initializeStateConfig, c<? super InitializeStateConfig$doWork$2> cVar) {
        super(2, cVar);
        this.$params = params;
        this.this$0 = initializeStateConfig;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        return new InitializeStateConfig$doWork$2(this.$params, this.this$0, cVar);
    }

    public final Object invoke(i0 i0Var, c<? super Result<? extends Configuration>> cVar) {
        return ((InitializeStateConfig$doWork$2) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.services.core.configuration.Configuration] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        NetworkIOException e;
        Object obj3;
        ?? F = a.f();
        int i = this.label;
        try {
            try {
                if (i != 0) {
                    if (i == 1) {
                        Configuration configuration = (Configuration) this.L$0;
                        kotlin.c.b(obj);
                        obj3 = ((Result) obj).unbox-impl();
                        F = configuration;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    kotlin.c.b(obj);
                    InitializeStateConfig.Params params = this.$params;
                    InitializeStateConfig initializeStateConfig = this.this$0;
                    Result.a aVar = Result.Companion;
                    DeviceLog.info("Unity Ads init: load configuration from " + SdkProperties.getConfigUrl());
                    Configuration configuration2 = new Configuration(SdkProperties.getConfigUrl(), params.getConfig().getExperimentsReader());
                    try {
                        InitializeStateConfigWithLoader initializeStateConfigWithLoader = initializeStateConfig.initializeStateConfigWithLoader;
                        InitializeStateConfigWithLoader.Params params2 = new InitializeStateConfigWithLoader.Params(configuration2);
                        this.L$0 = configuration2;
                        this.label = 1;
                        obj3 = initializeStateConfigWithLoader.invoke-gIAlu-s(params2, this);
                        if (obj3 == F) {
                            return F;
                        }
                        F = configuration2;
                    } catch (NetworkIOException e2) {
                        e = e2;
                        F = configuration2;
                        throw new InitializationException(ErrorState.NetworkConfigRequest, e, F);
                    }
                }
                kotlin.c.b(obj3);
                obj2 = Result.constructor-impl((Configuration) obj3);
            } catch (NetworkIOException e3) {
                e = e3;
            }
        } catch (CancellationException e4) {
            throw e4;
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            obj2 = Result.constructor-impl(kotlin.c.a(th));
        }
        if (Result.isSuccess-impl(obj2)) {
            obj2 = Result.constructor-impl(obj2);
        } else {
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                obj2 = Result.constructor-impl(kotlin.c.a(th2));
            }
        }
        return Result.box-impl(obj2);
    }
}
