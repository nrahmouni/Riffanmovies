package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.IModuleConfiguration;
import hi.i0;
import ih.s;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import nh.a;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: InitializeStateComplete.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@d(c = "com.unity3d.services.core.domain.task.InitializeStateComplete$doWork$2", f = "InitializeStateComplete.kt", l = {}, m = "invokeSuspend")
public final class InitializeStateComplete$doWork$2 extends SuspendLambda implements p<i0, c<? super Result<? extends s>>, Object> {
    public final /* synthetic */ InitializeStateComplete.Params $params;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeStateComplete$doWork$2(InitializeStateComplete.Params params, c<? super InitializeStateComplete$doWork$2> cVar) {
        super(2, cVar);
        this.$params = params;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        return new InitializeStateComplete$doWork$2(this.$params, cVar);
    }

    public final Object invoke(i0 i0Var, c<? super Result<s>> cVar) {
        return ((InitializeStateComplete$doWork$2) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        a.f();
        if (this.label == 0) {
            kotlin.c.b(obj);
            InitializeStateComplete.Params params = this.$params;
            try {
                Result.a aVar = Result.Companion;
                Class[] moduleConfigurationList = params.getConfig().getModuleConfigurationList();
                wh.p.f(moduleConfigurationList, "params.config.moduleConfigurationList");
                for (Class cls : moduleConfigurationList) {
                    IModuleConfiguration moduleConfiguration = params.getConfig().getModuleConfiguration(cls);
                    if (moduleConfiguration != null) {
                        oh.a.a(moduleConfiguration.initCompleteState(params.getConfig()));
                    }
                }
                obj2 = Result.constructor-impl(s.a);
            } catch (CancellationException e) {
                throw e;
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
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
