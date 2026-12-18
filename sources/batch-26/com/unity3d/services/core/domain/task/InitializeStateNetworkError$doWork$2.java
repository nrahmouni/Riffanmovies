package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.connectivity.ConnectivityMonitor;
import com.unity3d.services.core.log.DeviceLog;
import hi.i0;
import ih.s;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.TimeoutKt;
import mh.c;
import nh.a;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: InitializeStateNetworkError.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@d(c = "com.unity3d.services.core.domain.task.InitializeStateNetworkError$doWork$2", f = "InitializeStateNetworkError.kt", l = {39}, m = "invokeSuspend")
public final class InitializeStateNetworkError$doWork$2 extends SuspendLambda implements p<i0, c<? super Result<? extends s>>, Object> {
    public final /* synthetic */ InitializeStateNetworkError.Params $params;
    public Object L$0;
    public int label;
    public final /* synthetic */ InitializeStateNetworkError this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeStateNetworkError$doWork$2(InitializeStateNetworkError initializeStateNetworkError, InitializeStateNetworkError.Params params, c<? super InitializeStateNetworkError$doWork$2> cVar) {
        super(2, cVar);
        this.this$0 = initializeStateNetworkError;
        this.$params = params;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        return new InitializeStateNetworkError$doWork$2(this.this$0, this.$params, cVar);
    }

    public final Object invoke(i0 i0Var, c<? super Result<s>> cVar) {
        return ((InitializeStateNetworkError$doWork$2) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        InitializeStateNetworkError initializeStateNetworkError;
        Object objF = a.f();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    initializeStateNetworkError = (InitializeStateNetworkError) this.L$0;
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                InitializeStateNetworkError initializeStateNetworkError2 = this.this$0;
                InitializeStateNetworkError.Params params = this.$params;
                Result.a aVar = Result.Companion;
                DeviceLog.error("Unity Ads init: network error, waiting for connection events");
                initializeStateNetworkError2.maximumConnectedEvents = params.getConfig().getMaximumConnectedEvents();
                initializeStateNetworkError2.connectedEventThreshold = params.getConfig().getConnectedEventThreshold();
                long networkErrorTimeout = params.getConfig().getNetworkErrorTimeout();
                InitializeStateNetworkError$doWork$2$1$success$1 initializeStateNetworkError$doWork$2$1$success$1 = new InitializeStateNetworkError$doWork$2$1$success$1(initializeStateNetworkError2, null);
                this.L$0 = initializeStateNetworkError2;
                this.label = 1;
                Object objD = TimeoutKt.d(networkErrorTimeout, initializeStateNetworkError$doWork$2$1$success$1, this);
                if (objD == objF) {
                    return objF;
                }
                initializeStateNetworkError = initializeStateNetworkError2;
                obj = objD;
            }
            if (((s) obj) != null) {
                obj2 = Result.constructor-impl(s.a);
                if (Result.isSuccess-impl(obj2)) {
                    obj2 = Result.constructor-impl(obj2);
                } else {
                    Throwable th = Result.exceptionOrNull-impl(obj2);
                    if (th != null) {
                        obj2 = Result.constructor-impl(kotlin.c.a(th));
                    }
                }
                return Result.box-impl(obj2);
            }
            ConnectivityMonitor.removeListener(initializeStateNetworkError);
            throw new Exception("No connected events within the timeout!");
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th2) {
            Result.a aVar2 = Result.Companion;
            obj2 = Result.constructor-impl(kotlin.c.a(th2));
        }
    }
}
