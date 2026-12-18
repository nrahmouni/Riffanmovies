package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.properties.SdkProperties;
import hi.i0;
import ih.s;
import java.io.File;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import nh.a;
import oh.d;
import org.json.JSONObject;
import th.g;
import vh.p;

/* JADX INFO: compiled from: ConfigFileFromLocalStorage.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@d(c = "com.unity3d.services.core.domain.task.ConfigFileFromLocalStorage$doWork$2", f = "ConfigFileFromLocalStorage.kt", l = {}, m = "invokeSuspend")
public final class ConfigFileFromLocalStorage$doWork$2 extends SuspendLambda implements p<i0, c<? super Result<? extends Configuration>>, Object> {
    public final /* synthetic */ ConfigFileFromLocalStorage.Params $params;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigFileFromLocalStorage$doWork$2(ConfigFileFromLocalStorage.Params params, c<? super ConfigFileFromLocalStorage$doWork$2> cVar) {
        super(2, cVar);
        this.$params = params;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        return new ConfigFileFromLocalStorage$doWork$2(this.$params, cVar);
    }

    public final Object invoke(i0 i0Var, c<? super Result<? extends Configuration>> cVar) {
        return ((ConfigFileFromLocalStorage$doWork$2) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Configuration configuration;
        a.f();
        if (this.label == 0) {
            kotlin.c.b(obj);
            ConfigFileFromLocalStorage.Params params = this.$params;
            try {
                Result.a aVar = Result.Companion;
                File file = new File(SdkProperties.getLocalConfigurationFilepath());
                if (!file.exists()) {
                    configuration = params.getDefaultConfiguration();
                } else {
                    configuration = new Configuration(new JSONObject(g.k(file, null, 1, null)));
                }
                obj2 = Result.constructor-impl(configuration);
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
