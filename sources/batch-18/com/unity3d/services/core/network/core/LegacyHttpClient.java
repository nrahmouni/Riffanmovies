package com.unity3d.services.core.network.core;

import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.network.mapper.HttpRequestToWebRequestKt;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.request.WebRequest;
import hi.h;
import hi.i0;
import ih.s;
import java.util.Map;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import nh.a;
import oh.d;
import vh.p;
import wh.i;

/* JADX INFO: compiled from: LegacyHttpClient.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class LegacyHttpClient implements HttpClient {
    public static final Companion Companion = new Companion(null);
    private static final String NETWORK_CLIENT_LEGACY = "legacy";
    private final ISDKDispatchers dispatchers;

    /* JADX INFO: compiled from: LegacyHttpClient.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.core.network.core.LegacyHttpClient$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: LegacyHttpClient.kt */
    @d(c = "com.unity3d.services.core.network.core.LegacyHttpClient$execute$2", f = "LegacyHttpClient.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<i0, c<? super HttpResponse>, Object> {
        public final /* synthetic */ HttpRequest $request;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(HttpRequest httpRequest, c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$request = httpRequest;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new AnonymousClass2(this.$request, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super HttpResponse> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                WebRequest webRequest = HttpRequestToWebRequestKt.toWebRequest(this.$request);
                String strMakeRequest = webRequest.makeRequest();
                int responseCode = webRequest.getResponseCode();
                Map headers = webRequest.getHeaders();
                String string = webRequest.getUrl().toString();
                if (strMakeRequest == null) {
                    strMakeRequest = "";
                }
                wh.p.f(headers, "headers");
                wh.p.f(string, "toString()");
                return new HttpResponse(strMakeRequest, responseCode, headers, string, null, LegacyHttpClient.NETWORK_CLIENT_LEGACY, 0L, 80, null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.core.network.core.LegacyHttpClient$executeBlocking$1, reason: invalid class name */
    /* JADX INFO: compiled from: LegacyHttpClient.kt */
    @d(c = "com.unity3d.services.core.network.core.LegacyHttpClient$executeBlocking$1", f = "LegacyHttpClient.kt", l = {26}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<i0, c<? super HttpResponse>, Object> {
        public final /* synthetic */ HttpRequest $request;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HttpRequest httpRequest, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$request = httpRequest;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return LegacyHttpClient.this.new AnonymousClass1(this.$request, cVar);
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
                LegacyHttpClient legacyHttpClient = LegacyHttpClient.this;
                HttpRequest httpRequest = this.$request;
                this.label = 1;
                obj = legacyHttpClient.execute(httpRequest, this);
                if (obj == objF) {
                    return objF;
                }
            }
            return obj;
        }
    }

    public LegacyHttpClient(ISDKDispatchers iSDKDispatchers) {
        wh.p.g(iSDKDispatchers, "dispatchers");
        this.dispatchers = iSDKDispatchers;
    }

    public Object execute(HttpRequest httpRequest, c<? super HttpResponse> cVar) {
        return h.g(this.dispatchers.getIo(), new AnonymousClass2(httpRequest, null), cVar);
    }

    public HttpResponse executeBlocking(HttpRequest httpRequest) {
        wh.p.g(httpRequest, "request");
        return (HttpResponse) h.e(this.dispatchers.getIo(), new AnonymousClass1(httpRequest, null));
    }
}
