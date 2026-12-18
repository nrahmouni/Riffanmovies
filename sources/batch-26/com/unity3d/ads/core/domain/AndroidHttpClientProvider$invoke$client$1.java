package com.unity3d.ads.core.domain;

import android.content.Context;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.core.RefactoredOkHttp3Client;
import hi.i0;
import ih.s;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import oh.d;
import okhttp3.OkHttpClient;
import vh.p;

/* JADX INFO: compiled from: AndroidHttpClientProvider.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@d(c = "com.unity3d.ads.core.domain.AndroidHttpClientProvider$invoke$client$1", f = "AndroidHttpClientProvider.kt", l = {59}, m = "invokeSuspend")
public final class AndroidHttpClientProvider$invoke$client$1 extends SuspendLambda implements p<i0, c<? super HttpClient>, Object> {
    public final /* synthetic */ boolean $usingRefactoredGatewayClient;
    public int label;
    public final /* synthetic */ AndroidHttpClientProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidHttpClientProvider$invoke$client$1(boolean z, AndroidHttpClientProvider androidHttpClientProvider, c<? super AndroidHttpClientProvider$invoke$client$1> cVar) {
        super(2, cVar);
        this.$usingRefactoredGatewayClient = z;
        this.this$0 = androidHttpClientProvider;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        return new AndroidHttpClientProvider$invoke$client$1(this.$usingRefactoredGatewayClient, this.this$0, cVar);
    }

    public final Object invoke(i0 i0Var, c<? super HttpClient> cVar) {
        return ((AndroidHttpClientProvider$invoke$client$1) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = nh.a.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                kotlin.c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            kotlin.c.b(obj);
            if (this.$usingRefactoredGatewayClient) {
                return new RefactoredOkHttp3Client(this.this$0.dispatchers, new OkHttpClient());
            }
            AndroidHttpClientProvider androidHttpClientProvider = this.this$0;
            Context context = androidHttpClientProvider.context;
            ISDKDispatchers iSDKDispatchers = this.this$0.dispatchers;
            this.label = 1;
            obj = androidHttpClientProvider.buildNetworkClient(context, iSDKDispatchers, this);
            if (obj == objF) {
                return objF;
            }
        }
        return (HttpClient) obj;
    }
}
