package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import hi.i0;
import ih.s;
import java.nio.charset.Charset;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import nh.a;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: InitializeStateLoadCache.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@d(c = "com.unity3d.services.core.domain.task.InitializeStateLoadCache$doWork$2", f = "InitializeStateLoadCache.kt", l = {}, m = "invokeSuspend")
public final class InitializeStateLoadCache$doWork$2 extends SuspendLambda implements p<i0, c<? super Result<? extends InitializeStateLoadCache.LoadCacheResult>>, Object> {
    public final /* synthetic */ InitializeStateLoadCache.Params $params;
    public int label;
    public final /* synthetic */ InitializeStateLoadCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeStateLoadCache$doWork$2(InitializeStateLoadCache initializeStateLoadCache, InitializeStateLoadCache.Params params, c<? super InitializeStateLoadCache$doWork$2> cVar) {
        super(2, cVar);
        this.this$0 = initializeStateLoadCache;
        this.$params = params;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        return new InitializeStateLoadCache$doWork$2(this.this$0, this.$params, cVar);
    }

    public final Object invoke(i0 i0Var, c<? super Result<InitializeStateLoadCache.LoadCacheResult>> cVar) {
        return ((InitializeStateLoadCache$doWork$2) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        boolean z;
        InitializeStateLoadCache.LoadCacheResult loadCacheResult;
        a.f();
        if (this.label == 0) {
            kotlin.c.b(obj);
            InitializeStateLoadCache initializeStateLoadCache = this.this$0;
            InitializeStateLoadCache.Params params = this.$params;
            try {
                Result.a aVar = Result.Companion;
                DeviceLog.debug("Unity Ads init: check if webapp can be loaded from local cache");
                byte[] webViewData = initializeStateLoadCache.getWebViewData();
                boolean z2 = true;
                if (webViewData == null) {
                    loadCacheResult = new InitializeStateLoadCache.LoadCacheResult(true, null, 2, null);
                } else {
                    String strSha256 = Utilities.Sha256(webViewData);
                    Charset charsetForName = Charset.forName("UTF-8");
                    wh.p.f(charsetForName, "forName(\"UTF-8\")");
                    String str = new String(webViewData, charsetForName);
                    if (strSha256 != null && wh.p.b(strSha256, params.getConfig().getWebViewHash())) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        DeviceLog.info("Unity Ads init: webapp loaded from local cache");
                    }
                    if (!z) {
                        z2 = false;
                    }
                    loadCacheResult = new InitializeStateLoadCache.LoadCacheResult(z2, str);
                }
                obj2 = Result.constructor-impl(loadCacheResult);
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
