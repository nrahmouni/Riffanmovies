package com.unity3d.services.core.network.core;

import com.safedk.android.internal.partials.UnityCoreNetworkBridge;
import com.unity3d.ads.core.data.model.exception.NetworkTimeoutException;
import com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.network.mapper.HttpRequestToOkHttpRequestKt;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import hi.h;
import hi.i0;
import hi.n;
import hi.o;
import ih.s;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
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
import vh.l;
import vh.p;
import wh.i;

/* JADX INFO: compiled from: RefactoredOkHttp3Client.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class RefactoredOkHttp3Client implements HttpClient {
    public static final Companion Companion = new Companion(null);
    public static final String MSG_CONNECTION_FAILED = "Network request failed";
    public static final String MSG_CONNECTION_TIMEOUT = "Network request timeout";
    public static final String NETWORK_CLIENT_OKHTTP = "refactored-okhttp";
    private final OkHttpClient client;
    private final ISDKDispatchers dispatchers;

    /* JADX INFO: compiled from: RefactoredOkHttp3Client.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.core.network.core.RefactoredOkHttp3Client$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: RefactoredOkHttp3Client.kt */
    @d(c = "com.unity3d.services.core.network.core.RefactoredOkHttp3Client", f = "RefactoredOkHttp3Client.kt", l = {119}, m = "execute")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RefactoredOkHttp3Client.this.execute(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.core.network.core.RefactoredOkHttp3Client$executeBlocking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RefactoredOkHttp3Client.kt */
    @d(c = "com.unity3d.services.core.network.core.RefactoredOkHttp3Client$executeBlocking$1", f = "RefactoredOkHttp3Client.kt", l = {37}, m = "invokeSuspend")
    public static final class C00231 extends SuspendLambda implements p<i0, c<? super HttpResponse>, Object> {
        public final /* synthetic */ HttpRequest $request;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00231(HttpRequest httpRequest, c<? super C00231> cVar) {
            super(2, cVar);
            this.$request = httpRequest;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return RefactoredOkHttp3Client.this.new C00231(this.$request, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super HttpResponse> cVar) {
            return ((C00231) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) throws UnityAdsNetworkException {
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
                RefactoredOkHttp3Client refactoredOkHttp3Client = RefactoredOkHttp3Client.this;
                HttpRequest httpRequest = this.$request;
                this.label = 1;
                obj = refactoredOkHttp3Client.execute(httpRequest, this);
                if (obj == objF) {
                    return objF;
                }
            }
            return obj;
        }
    }

    public RefactoredOkHttp3Client(ISDKDispatchers iSDKDispatchers, OkHttpClient okHttpClient) {
        wh.p.g(iSDKDispatchers, "dispatchers");
        wh.p.g(okHttpClient, "client");
        this.dispatchers = iSDKDispatchers;
        this.client = okHttpClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object execute(HttpRequest httpRequest, c<? super HttpResponse> cVar) throws UnityAdsNetworkException {
        AnonymousClass1 anonymousClass1;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object objY = anonymousClass1.result;
        Object objF = a.f();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                kotlin.c.b(objY);
                Request okHttpProtoRequest = HttpRequestToOkHttpRequestKt.toOkHttpProtoRequest(httpRequest);
                OkHttpClient.Builder builderNewBuilder = this.client.newBuilder();
                long connectTimeout = httpRequest.getConnectTimeout();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                OkHttpClient okHttpClientBuild = builderNewBuilder.connectTimeout(connectTimeout, timeUnit).readTimeout(httpRequest.getReadTimeout(), timeUnit).writeTimeout(httpRequest.getWriteTimeout(), timeUnit).build();
                anonymousClass1.L$0 = httpRequest;
                anonymousClass1.L$1 = okHttpProtoRequest;
                anonymousClass1.L$2 = okHttpClientBuild;
                anonymousClass1.label = 1;
                final o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(anonymousClass1), 1);
                oVar.E();
                final Call callNewCall = okHttpClientBuild.newCall(okHttpProtoRequest);
                oVar.z(new l<Throwable, s>() { // from class: com.unity3d.services.core.network.core.RefactoredOkHttp3Client$execute$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Throwable) obj);
                        return s.a;
                    }

                    public final void invoke(Throwable th) {
                        callNewCall.cancel();
                    }
                });
                UnityCoreNetworkBridge.okhttp3CallEnqueue(callNewCall, new Callback() { // from class: com.unity3d.services.core.network.core.RefactoredOkHttp3Client$execute$2$2
                    public void onFailure(Call call, IOException iOException) {
                        wh.p.g(call, "call");
                        wh.p.g(iOException, "e");
                        n<HttpResponse> nVar = oVar;
                        Result.a aVar = Result.Companion;
                        nVar.resumeWith(Result.constructor-impl(kotlin.c.a(iOException)));
                    }

                    public void onResponse(Call call, Response response) {
                        wh.p.g(call, "call");
                        wh.p.g(response, "response");
                        if (!response.isSuccessful()) {
                            n<HttpResponse> nVar = oVar;
                            Result.a aVar = Result.Companion;
                            nVar.resumeWith(Result.constructor-impl(kotlin.c.a(new UnityAdsNetworkException("Network request failed with code " + response.code(), null, Integer.valueOf(response.code()), null, null, null, RefactoredOkHttp3Client.NETWORK_CLIENT_OKHTTP, 58, null))));
                            return;
                        }
                        try {
                            ResponseBody responseBodyOkhttp3Response_body = UnityCoreNetworkBridge.okhttp3Response_body(response);
                            if (responseBodyOkhttp3Response_body == null) {
                                n<HttpResponse> nVar2 = oVar;
                                Result.a aVar2 = Result.Companion;
                                nVar2.resumeWith(Result.constructor-impl(kotlin.c.a(new UnityAdsNetworkException("Empty response", null, Integer.valueOf(response.code()), null, null, null, RefactoredOkHttp3Client.NETWORK_CLIENT_OKHTTP, 58, null))));
                                return;
                            }
                            n<HttpResponse> nVar3 = oVar;
                            int iCode = response.code();
                            Map multimap = response.headers().toMultimap();
                            String string = response.request().url().toString();
                            byte[] byteArray = UnityCoreNetworkBridge.retrofitExceptionCatchingRequestBody_source(responseBodyOkhttp3Response_body).readByteArray();
                            String string2 = response.protocol().toString();
                            wh.p.f(byteArray, "readByteArray()");
                            wh.p.f(multimap, "toMultimap()");
                            wh.p.f(string, "toString()");
                            wh.p.f(string2, "toString()");
                            nVar3.resumeWith(Result.constructor-impl(new HttpResponse(byteArray, iCode, multimap, string, string2, RefactoredOkHttp3Client.NETWORK_CLIENT_OKHTTP, 0L, 64, null)));
                        } catch (Exception e) {
                            n<HttpResponse> nVar4 = oVar;
                            Result.a aVar3 = Result.Companion;
                            nVar4.resumeWith(Result.constructor-impl(kotlin.c.a(e)));
                        }
                    }
                });
                objY = oVar.y();
                if (objY == a.f()) {
                    f.c(anonymousClass1);
                }
                if (objY == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(objY);
            }
            return objY;
        } catch (SocketTimeoutException unused) {
            throw new NetworkTimeoutException(MSG_CONNECTION_TIMEOUT, null, null, httpRequest.getBaseURL(), null, null, NETWORK_CLIENT_OKHTTP, 54, null);
        } catch (IOException unused2) {
            throw new UnityAdsNetworkException(MSG_CONNECTION_FAILED, null, null, httpRequest.getBaseURL(), null, null, NETWORK_CLIENT_OKHTTP, 54, null);
        }
    }

    public HttpResponse executeBlocking(HttpRequest httpRequest) {
        wh.p.g(httpRequest, "request");
        return (HttpResponse) h.e(this.dispatchers.getIo(), new C00231(httpRequest, null));
    }
}
