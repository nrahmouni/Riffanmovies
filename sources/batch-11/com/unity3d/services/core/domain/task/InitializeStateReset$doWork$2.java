package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.IModuleConfiguration;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.properties.SdkProperties;
import com.unity3d.services.core.webview.WebView;
import com.unity3d.services.core.webview.WebViewApp;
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

/* JADX INFO: compiled from: InitializeStateReset.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@d(c = "com.unity3d.services.core.domain.task.InitializeStateReset$doWork$2", f = "InitializeStateReset.kt", l = {41}, m = "invokeSuspend")
public final class InitializeStateReset$doWork$2 extends SuspendLambda implements p<i0, c<? super Result<? extends Configuration>>, Object> {
    public final /* synthetic */ InitializeStateReset.Params $params;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ InitializeStateReset this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeStateReset$doWork$2(InitializeStateReset.Params params, InitializeStateReset initializeStateReset, c<? super InitializeStateReset$doWork$2> cVar) {
        super(2, cVar);
        this.$params = params;
        this.this$0 = initializeStateReset;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        return new InitializeStateReset$doWork$2(this.$params, this.this$0, cVar);
    }

    public final Object invoke(i0 i0Var, c<? super Result<? extends Configuration>> cVar) {
        return ((InitializeStateReset$doWork$2) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007a */
    /* JADX WARN: Code duplicated, block: B:31:0x0080 */
    /* JADX WARN: Code duplicated, block: B:33:0x008e */
    /* JADX WARN: Code duplicated, block: B:36:0x0093 */
    /* JADX WARN: Code duplicated, block: B:38:0x009f */
    /* JADX WARN: Code duplicated, block: B:41:0x00b6 */
    /* JADX WARN: Code duplicated, block: B:43:0x00be */
    /* JADX WARN: Code duplicated, block: B:49:0x00d7 */
    /* JADX WARN: Code duplicated, block: B:50:0x00dc */
    /* JADX WARN: Code duplicated, block: B:52:0x00e2 */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Throwable th;
        InitializeStateReset.Params params;
        InitializeStateReset initializeStateReset;
        WebView webView;
        InitializeStateReset initializeStateReset2;
        int i;
        Class[] moduleConfigurationList;
        IModuleConfiguration moduleConfiguration;
        Object objF = a.f();
        int i2 = this.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    initializeStateReset2 = (InitializeStateReset) this.L$1;
                    params = (InitializeStateReset.Params) this.L$0;
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                params = this.$params;
                initializeStateReset = this.this$0;
                Result.a aVar = Result.Companion;
                DeviceLog.debug("Unity Ads init: starting init");
                WebViewApp currentApp = WebViewApp.getCurrentApp();
                if (currentApp != null) {
                    currentApp.resetWebViewAppInitialization();
                }
                if (currentApp != null) {
                    webView = currentApp.getWebView();
                } else {
                    webView = null;
                }
                if (webView != null) {
                    long webViewAppCreateTimeout = params.getConfig().getWebViewAppCreateTimeout();
                    InitializeStateReset$doWork$2$1$success$1 initializeStateReset$doWork$2$1$success$1 = new InitializeStateReset$doWork$2$1$success$1(initializeStateReset, currentApp, null);
                    this.L$0 = params;
                    this.L$1 = initializeStateReset;
                    this.label = 1;
                    Object objD = TimeoutKt.d(webViewAppCreateTimeout, initializeStateReset$doWork$2$1$success$1, this);
                    if (objD == objF) {
                        return objF;
                    }
                    initializeStateReset2 = initializeStateReset;
                    obj = objD;
                }
                initializeStateReset.unregisterLifecycleCallbacks();
                SdkProperties.setCacheDirectory(null);
                SdkProperties.setWebViewCacheDirectory(null);
                if (SdkProperties.getCacheDirectory() != null) {
                    if (SdkProperties.getWebViewCacheDirectory() != null) {
                        SdkProperties.setInitialized(false);
                        moduleConfigurationList = params.getConfig().getModuleConfigurationList();
                        if (moduleConfigurationList == null) {
                            moduleConfigurationList = new Class[0];
                        }
                        for (Class cls : moduleConfigurationList) {
                            moduleConfiguration = params.getConfig().getModuleConfiguration(cls);
                            if (moduleConfiguration != null) {
                                oh.a.a(moduleConfiguration.resetState(params.getConfig()));
                            }
                        }
                        obj2 = Result.constructor-impl(params.getConfig());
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
                    throw new Exception("WebView cache directory is NULL");
                }
                throw new Exception("Cache directory is NULL");
            }
            if (((s) obj) != null) {
                initializeStateReset = initializeStateReset2;
                initializeStateReset.unregisterLifecycleCallbacks();
                SdkProperties.setCacheDirectory(null);
                SdkProperties.setWebViewCacheDirectory(null);
                if (SdkProperties.getCacheDirectory() != null) {
                    if (SdkProperties.getWebViewCacheDirectory() != null) {
                        SdkProperties.setInitialized(false);
                        moduleConfigurationList = params.getConfig().getModuleConfigurationList();
                        if (moduleConfigurationList == null) {
                            moduleConfigurationList = new Class[0];
                        }
                        while (i < r2) {
                            moduleConfiguration = params.getConfig().getModuleConfiguration(cls);
                            if (moduleConfiguration != null) {
                                oh.a.a(moduleConfiguration.resetState(params.getConfig()));
                            }
                        }
                        obj2 = Result.constructor-impl(params.getConfig());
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
                    throw new Exception("WebView cache directory is NULL");
                }
                throw new Exception("Cache directory is NULL");
            }
            throw new Exception("Reset failed on opening ConditionVariable");
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable th2) {
            Result.a aVar2 = Result.Companion;
            obj2 = Result.constructor-impl(kotlin.c.a(th2));
        }
    }
}
