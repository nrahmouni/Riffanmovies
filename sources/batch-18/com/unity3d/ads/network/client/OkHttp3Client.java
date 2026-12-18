package com.unity3d.ads.network.client;

import com.safedk.android.internal.partials.UnityAdsNetworkBridge;
import com.unity3d.ads.network.HttpClient;
import com.unity3d.ads.network.mapper.HttpRequestToOkHttpRequestKt;
import com.unity3d.ads.network.model.HttpRequest;
import com.unity3d.ads.network.model.HttpResponse;
import com.unity3d.services.core.domain.ISDKDispatchers;
import hi.h;
import hi.i0;
import hi.n;
import hi.o;
import ih.s;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import nh.a;
import oh.d;
import oh.f;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import vh.p;

/* JADX INFO: compiled from: OkHttp3Client.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class OkHttp3Client implements HttpClient {
    private final OkHttpClient client;
    private final ISDKDispatchers dispatchers;

    /* JADX INFO: renamed from: com.unity3d.ads.network.client.OkHttp3Client$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: OkHttp3Client.kt */
    @d(c = "com.unity3d.ads.network.client.OkHttp3Client$execute$2", f = "OkHttp3Client.kt", l = {35}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<i0, c<? super HttpResponse>, Object> {
        public final /* synthetic */ HttpRequest $request;
        public int label;
        public final /* synthetic */ OkHttp3Client this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(HttpRequest httpRequest, OkHttp3Client okHttp3Client, c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$request = httpRequest;
            this.this$0 = okHttp3Client;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new AnonymousClass2(this.$request, this.this$0, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super HttpResponse> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            String strString;
            Object objF = a.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                Request okHttpRequest = HttpRequestToOkHttpRequestKt.toOkHttpRequest(this.$request);
                OkHttp3Client okHttp3Client = this.this$0;
                long connectTimeout = this.$request.getConnectTimeout();
                long readTimeout = this.$request.getReadTimeout();
                this.label = 1;
                obj = okHttp3Client.makeRequest(okHttpRequest, connectTimeout, readTimeout, this);
                if (obj == objF) {
                    return objF;
                }
            }
            Response response = (Response) obj;
            int iCode = response.code();
            Map multimap = response.headers().toMultimap();
            String string = response.request().url().toString();
            ResponseBody responseBodyOkhttp3Response_body = UnityAdsNetworkBridge.okhttp3Response_body(response);
            if (responseBodyOkhttp3Response_body != null) {
                strString = responseBodyOkhttp3Response_body.string();
            } else {
                strString = null;
            }
            if (strString == null) {
                strString = "";
            }
            wh.p.f(multimap, "toMultimap()");
            wh.p.f(string, "toString()");
            return new HttpResponse(strString, iCode, multimap, string);
        }
    }

    public OkHttp3Client(ISDKDispatchers iSDKDispatchers, OkHttpClient okHttpClient) {
        wh.p.g(iSDKDispatchers, "dispatchers");
        wh.p.g(okHttpClient, "client");
        this.dispatchers = iSDKDispatchers;
        this.client = okHttpClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object makeRequest(Request request, long j, long j2, c<? super Response> cVar) {
        final o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
        oVar.E();
        OkHttpClient.Builder builderNewBuilder = this.client.newBuilder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        UnityAdsNetworkBridge.okhttp3CallEnqueue(builderNewBuilder.connectTimeout(j, timeUnit).readTimeout(j2, timeUnit).build().newCall(request), new Callback() { // from class: com.unity3d.ads.network.client.OkHttp3Client$makeRequest$2$1
            public void onFailure(Call call, IOException iOException) {
                wh.p.g(call, "call");
                wh.p.g(iOException, "e");
                n<Response> nVar = oVar;
                Result.a aVar = Result.Companion;
                nVar.resumeWith(Result.constructor-impl(kotlin.c.a(iOException)));
            }

            public void onResponse(Call call, Response response) {
                wh.p.g(call, "call");
                wh.p.g(response, "response");
                oVar.resumeWith(Result.constructor-impl(response));
            }
        });
        Object objY = oVar.y();
        if (objY == a.f()) {
            f.c(cVar);
        }
        return objY;
    }

    public Object execute(HttpRequest httpRequest, c<? super HttpResponse> cVar) {
        return h.g(this.dispatchers.getIo(), new AnonymousClass2(httpRequest, this, null), cVar);
    }
}
