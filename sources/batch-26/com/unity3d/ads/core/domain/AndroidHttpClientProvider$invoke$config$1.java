package com.unity3d.ads.core.domain;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.domain.task.ConfigFileFromLocalStorage;
import hi.i0;
import ih.s;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: AndroidHttpClientProvider.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@d(c = "com.unity3d.ads.core.domain.AndroidHttpClientProvider$invoke$config$1", f = "AndroidHttpClientProvider.kt", l = {69}, m = "invokeSuspend")
public final class AndroidHttpClientProvider$invoke$config$1 extends SuspendLambda implements p<i0, c<? super Configuration>, Object> {
    private /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AndroidHttpClientProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidHttpClientProvider$invoke$config$1(AndroidHttpClientProvider androidHttpClientProvider, c<? super AndroidHttpClientProvider$invoke$config$1> cVar) {
        super(2, cVar);
        this.this$0 = androidHttpClientProvider;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        AndroidHttpClientProvider$invoke$config$1 androidHttpClientProvider$invoke$config$1 = new AndroidHttpClientProvider$invoke$config$1(this.this$0, cVar);
        androidHttpClientProvider$invoke$config$1.L$0 = obj;
        return androidHttpClientProvider$invoke$config$1;
    }

    public final Object invoke(i0 i0Var, c<? super Configuration> cVar) {
        return ((AndroidHttpClientProvider$invoke$config$1) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3;
        Object objF = nh.a.f();
        int i = this.label;
        Object obj4 = null;
        try {
            if (i != 0) {
                if (i == 1) {
                    kotlin.c.b(obj);
                    obj3 = ((Result) obj).unbox-impl();
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                AndroidHttpClientProvider androidHttpClientProvider = this.this$0;
                Result.a aVar = Result.Companion;
                ConfigFileFromLocalStorage configFileFromLocalStorage = androidHttpClientProvider.configFileFromLocalStorage;
                ConfigFileFromLocalStorage.Params params = new ConfigFileFromLocalStorage.Params(null, 1, null);
                this.label = 1;
                obj3 = configFileFromLocalStorage.invoke-gIAlu-s(params, this);
                if (obj3 == objF) {
                    return objF;
                }
            }
            obj2 = Result.constructor-impl(Result.box-impl(obj3));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            obj2 = Result.constructor-impl(kotlin.c.a(th));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        Result result = (Result) obj2;
        if (result == null) {
            return null;
        }
        Object obj5 = result.unbox-impl();
        if (!Result.isFailure-impl(obj5)) {
            obj4 = obj5;
        }
        return (Configuration) obj4;
    }
}
