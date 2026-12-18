package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.webview.WebViewApp;
import hi.i0;
import ih.s;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import nh.a;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: InitializeStateCreate.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@d(c = "com.unity3d.services.core.domain.task.InitializeStateCreate$doWork$2", f = "InitializeStateCreate.kt", l = {}, m = "invokeSuspend")
public final class InitializeStateCreate$doWork$2 extends SuspendLambda implements p<i0, c<? super Result<? extends Configuration>>, Object> {
    public final /* synthetic */ InitializeStateCreate.Params $params;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeStateCreate$doWork$2(InitializeStateCreate.Params params, c<? super InitializeStateCreate$doWork$2> cVar) {
        super(2, cVar);
        this.$params = params;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        return new InitializeStateCreate$doWork$2(this.$params, cVar);
    }

    public final Object invoke(i0 i0Var, c<? super Result<? extends Configuration>> cVar) {
        return ((InitializeStateCreate$doWork$2) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        a.f();
        if (this.label == 0) {
            kotlin.c.b(obj);
            InitializeStateCreate.Params params = this.$params;
            try {
                Result.a aVar = Result.Companion;
                DeviceLog.debug("Unity Ads init: creating webapp");
                Configuration config = params.getConfig();
                config.setWebViewData(params.getWebViewData());
                try {
                    ErrorState errorStateCreate = WebViewApp.create(config, false);
                    if (errorStateCreate == null) {
                        obj2 = Result.constructor-impl(config);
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
                    String webAppFailureMessage = "Unity Ads WebApp creation failed";
                    if (WebViewApp.getCurrentApp().getWebAppFailureMessage() != null) {
                        webAppFailureMessage = WebViewApp.getCurrentApp().getWebAppFailureMessage();
                    }
                    DeviceLog.error(webAppFailureMessage);
                    throw new InitializationException(errorStateCreate, new Exception(webAppFailureMessage), config);
                } catch (IllegalThreadStateException e2) {
                    DeviceLog.exception("Illegal Thread", e2);
                    throw new InitializationException(ErrorState.CreateWebApp, e2, config);
                }
            } catch (CancellationException e4) {
                throw e4;
            } catch (Throwable th2) {
                Result.a aVar2 = Result.Companion;
                obj2 = Result.constructor-impl(kotlin.c.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
