package com.unity3d.services.core.network.core;

import com.unity3d.ads.core.data.model.exception.NetworkTimeoutException;
import com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.network.model.RequestType;
import fi.b0;
import fi.x;
import hi.e1;
import hi.h;
import hi.i0;
import hi.n;
import hi.o;
import ih.s;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import nh.a;
import oh.d;
import oh.f;
import org.chromium.net.CronetEngine;
import org.chromium.net.CronetException;
import org.chromium.net.NetworkException;
import org.chromium.net.UploadDataProviders;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;
import vh.l;
import vh.p;
import wh.i;

/* JADX INFO: compiled from: CronetClient.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CronetClient implements HttpClient {
    public static final Companion Companion = new Companion(null);
    private static final String MSG_CONNECTION_FAILED = "Network request failed";
    private static final String MSG_CONNECTION_TIMEOUT = "Network request timed out";
    private static final String NETWORK_CLIENT_CRONET = "cronet";
    private final ISDKDispatchers dispatchers;
    private final CronetEngine engine;

    /* JADX INFO: compiled from: CronetClient.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getPriority(int i) {
        if (i == 0) {
            return 4;
        }
        if (i != 1) {
            return i != 2 ? 1 : 2;
        }
        return 3;
    }

    /* JADX INFO: renamed from: com.unity3d.services.core.network.core.CronetClient$executeBlocking$1, reason: invalid class name */
    /* JADX INFO: compiled from: CronetClient.kt */
    @d(c = "com.unity3d.services.core.network.core.CronetClient$executeBlocking$1", f = "CronetClient.kt", l = {31}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<i0, c<? super HttpResponse>, Object> {
        public final /* synthetic */ HttpRequest $request;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HttpRequest httpRequest, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$request = httpRequest;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return CronetClient.this.new AnonymousClass1(this.$request, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super HttpResponse> cVar) {
            return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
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
                CronetClient cronetClient = CronetClient.this;
                HttpRequest httpRequest = this.$request;
                this.label = 1;
                obj = cronetClient.execute(httpRequest, this);
                if (obj == objF) {
                    return objF;
                }
            }
            return obj;
        }
    }

    public CronetClient(CronetEngine cronetEngine, ISDKDispatchers iSDKDispatchers) {
        wh.p.g(cronetEngine, "engine");
        wh.p.g(iSDKDispatchers, "dispatchers");
        this.engine = cronetEngine;
        this.dispatchers = iSDKDispatchers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String buildUrl(HttpRequest httpRequest) {
        return b0.C0(b0.f1(httpRequest.getBaseURL(), new char[]{'/'}) + '/' + b0.f1(httpRequest.getPath(), new char[]{'/'}), "/");
    }

    public Object execute(HttpRequest httpRequest, c<? super HttpResponse> cVar) {
        byte[] bytes;
        final o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
        oVar.E();
        final ISDKDispatchers iSDKDispatchers = this.dispatchers;
        final long readTimeout = httpRequest.getReadTimeout();
        UnityAdsUrlRequestCallback unityAdsUrlRequestCallback = new UnityAdsUrlRequestCallback(iSDKDispatchers, readTimeout) { // from class: com.unity3d.services.core.network.core.CronetClient$execute$2$callback$1
            @Override // com.unity3d.services.core.network.core.UnityAdsUrlRequestCallback
            public void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, byte[] bArr) {
                wh.p.g(urlRequest, "request");
                wh.p.g(urlResponseInfo, "info");
                wh.p.g(bArr, "bodyBytes");
                n<HttpResponse> nVar = oVar;
                int httpStatusCode = urlResponseInfo.getHttpStatusCode();
                Map allHeaders = urlResponseInfo.getAllHeaders();
                String url = urlResponseInfo.getUrl();
                String negotiatedProtocol = urlResponseInfo.getNegotiatedProtocol();
                long contentSize = this.getContentSize(urlResponseInfo);
                wh.p.f(allHeaders, "allHeaders");
                wh.p.f(url, "url");
                wh.p.f(negotiatedProtocol, "negotiatedProtocol");
                nVar.resumeWith(Result.constructor-impl(new HttpResponse(bArr, httpStatusCode, allHeaders, url, negotiatedProtocol, "cronet", contentSize)));
            }

            @Override // com.unity3d.services.core.network.core.UnityAdsUrlRequestCallback
            public void onCanceled(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
                String url;
                String negotiatedProtocol;
                super.onCanceled(urlRequest, urlResponseInfo);
                if (urlResponseInfo != null) {
                    url = urlResponseInfo.getUrl();
                } else {
                    url = null;
                }
                if (urlResponseInfo != null) {
                    negotiatedProtocol = urlResponseInfo.getNegotiatedProtocol();
                } else {
                    negotiatedProtocol = null;
                }
                NetworkTimeoutException networkTimeoutException = new NetworkTimeoutException("Network request timed out", null, null, url, negotiatedProtocol, null, "cronet", 38, null);
                n<HttpResponse> nVar = oVar;
                Result.a aVar = Result.Companion;
                nVar.resumeWith(Result.constructor-impl(kotlin.c.a(networkTimeoutException)));
            }

            @Override // com.unity3d.services.core.network.core.UnityAdsUrlRequestCallback
            public void onFailed(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, CronetException cronetException) {
                NetworkException networkException;
                Integer numValueOf;
                Integer numValueOf2;
                String url;
                super.onFailed(urlRequest, urlResponseInfo, cronetException);
                String negotiatedProtocol = null;
                if (cronetException instanceof NetworkException) {
                    networkException = (NetworkException) cronetException;
                } else {
                    networkException = null;
                }
                if (networkException != null) {
                    numValueOf = Integer.valueOf(networkException.getCronetInternalErrorCode());
                } else {
                    numValueOf = null;
                }
                if (urlResponseInfo != null) {
                    numValueOf2 = Integer.valueOf(urlResponseInfo.getHttpStatusCode());
                } else {
                    numValueOf2 = null;
                }
                if (urlResponseInfo != null) {
                    url = urlResponseInfo.getUrl();
                } else {
                    url = null;
                }
                if (urlResponseInfo != null) {
                    negotiatedProtocol = urlResponseInfo.getNegotiatedProtocol();
                }
                UnityAdsNetworkException unityAdsNetworkException = new UnityAdsNetworkException("Network request failed", null, numValueOf2, url, negotiatedProtocol, numValueOf, "cronet", 2, null);
                n<HttpResponse> nVar = oVar;
                Result.a aVar = Result.Companion;
                nVar.resumeWith(Result.constructor-impl(kotlin.c.a(unityAdsNetworkException)));
            }
        };
        UrlRequest.Builder builderNewUrlRequestBuilder = this.engine.newUrlRequestBuilder(buildUrl(httpRequest), unityAdsUrlRequestCallback, e1.a(this.dispatchers.getIo()));
        for (Map.Entry entry : httpRequest.getHeaders().entrySet()) {
            String str = (String) entry.getKey();
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                builderNewUrlRequestBuilder.addHeader(str, (String) it.next());
            }
        }
        if (httpRequest.getMethod() == RequestType.POST) {
            Object body = httpRequest.getBody();
            if (body instanceof byte[]) {
                bytes = (byte[]) httpRequest.getBody();
            } else if (body instanceof String) {
                bytes = ((String) httpRequest.getBody()).getBytes(fi.c.b);
                wh.p.f(bytes, "this as java.lang.String).getBytes(charset)");
            } else {
                bytes = new byte[0];
            }
            builderNewUrlRequestBuilder.setUploadDataProvider(UploadDataProviders.create(bytes), e1.a(this.dispatchers.getIo()));
        }
        final UrlRequest urlRequestBuild = builderNewUrlRequestBuilder.setHttpMethod(httpRequest.getMethod().toString()).setPriority(getPriority(httpRequest.getPriority())).build();
        oVar.z(new l<Throwable, s>() { // from class: com.unity3d.services.core.network.core.CronetClient$execute$2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return s.a;
            }

            public final void invoke(Throwable th) {
                urlRequestBuild.cancel();
            }
        });
        wh.p.f(urlRequestBuild, "req");
        unityAdsUrlRequestCallback.startTimer(urlRequestBuild);
        urlRequestBuild.start();
        Object objY = oVar.y();
        if (objY == a.f()) {
            f.c(cVar);
        }
        return objY;
    }

    public HttpResponse executeBlocking(HttpRequest httpRequest) {
        wh.p.g(httpRequest, "request");
        return (HttpResponse) h.e(this.dispatchers.getIo(), new AnonymousClass1(httpRequest, null));
    }

    public final void shutdown() {
        this.engine.shutdown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getContentSize(UrlResponseInfo urlResponseInfo) {
        String str;
        Long lS;
        List list = (List) urlResponseInfo.getAllHeaders().get("Content-Length");
        if (list != null && (str = (String) list.get(0)) != null && (lS = x.s(str)) != null) {
            return lS.longValue();
        }
        return -1L;
    }
}
