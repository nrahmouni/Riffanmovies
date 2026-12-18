package com.unity3d.services.core.network.core;

import android.content.Context;
import com.safedk.android.internal.partials.UnityCoreNetworkBridge;
import com.unity3d.ads.core.configuration.AlternativeFlowReader;
import com.unity3d.ads.core.data.model.exception.NetworkTimeoutException;
import com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.extensions.StringExtensionsKt;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.network.domain.CleanupDirectory;
import com.unity3d.services.core.network.mapper.HttpRequestToOkHttpRequestKt;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.vungle.ads.internal.protos.Sdk;
import fi.b0;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import hi.h;
import hi.i0;
import hi.j0;
import hi.m1;
import hi.n;
import hi.o;
import ih.s;
import java.io.File;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import ki.b;
import ki.r;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.sequences.SequencesKt___SequencesKt;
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
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import th.g;
import vh.l;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: OkHttp3Client.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class OkHttp3Client implements HttpClient {
    public static final Companion Companion = new Companion(null);
    public static final String MSG_CONNECTION_FAILED = "Network request failed";
    public static final String MSG_CONNECTION_TIMEOUT = "Network request timeout";
    public static final String NETWORK_CLIENT_OKHTTP = "okhttp";
    private final CleanupDirectory cleanupDirectory;
    private final OkHttpClient client;
    private final Context context;
    private final ISDKDispatchers dispatchers;
    private final AlternativeFlowReader isAlternativeFlowReader;
    private final File okHttpCache;
    private final SessionRepository sessionRepository;

    /* JADX INFO: compiled from: OkHttp3Client.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: OkHttp3Client.kt */
    public static final class RequestComplete {
        private final Object body;
        private final Response response;

        public RequestComplete(Response response, Object obj) {
            p.g(response, "response");
            this.response = response;
            this.body = obj;
        }

        public static /* synthetic */ RequestComplete copy$default(RequestComplete requestComplete, Response response, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                response = requestComplete.response;
            }
            if ((i & 2) != 0) {
                obj = requestComplete.body;
            }
            return requestComplete.copy(response, obj);
        }

        public final Response component1() {
            return this.response;
        }

        public final Object component2() {
            return this.body;
        }

        public final RequestComplete copy(Response response, Object obj) {
            p.g(response, "response");
            return new RequestComplete(response, obj);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RequestComplete)) {
                return false;
            }
            RequestComplete requestComplete = (RequestComplete) obj;
            return p.b(this.response, requestComplete.response) && p.b(this.body, requestComplete.body);
        }

        public int hashCode() {
            int iHashCode = this.response.hashCode() * 31;
            Object obj = this.body;
            return iHashCode + (obj == null ? 0 : obj.hashCode());
        }

        public String toString() {
            return "RequestComplete(response=" + this.response + ", body=" + this.body + ')';
        }

        public /* synthetic */ RequestComplete(Response response, Object obj, int i, i iVar) {
            this(response, (i & 2) != 0 ? null : obj);
        }

        public final Object getBody() {
            return this.body;
        }

        public final Response getResponse() {
            return this.response;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.core.network.core.OkHttp3Client$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: OkHttp3Client.kt */
    @d(c = "com.unity3d.services.core.network.core.OkHttp3Client$execute$2", f = "OkHttp3Client.kt", l = {74}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements vh.p<i0, c<? super HttpResponse>, Object> {
        public final /* synthetic */ HttpRequest $request;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(HttpRequest httpRequest, c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$request = httpRequest;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return OkHttp3Client.this.new AnonymousClass2(this.$request, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super HttpResponse> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) throws UnityAdsNetworkException {
            Object objMakeRequest;
            Object objF = a.f();
            int i = this.label;
            try {
                if (i == 0) {
                    kotlin.c.b(obj);
                    OkHttp3Client okHttp3Client = OkHttp3Client.this;
                    HttpRequest httpRequest = this.$request;
                    long connectTimeout = httpRequest.getConnectTimeout();
                    long readTimeout = this.$request.getReadTimeout();
                    long writeTimeout = this.$request.getWriteTimeout();
                    this.label = 1;
                    objMakeRequest = okHttp3Client.makeRequest(httpRequest, connectTimeout, readTimeout, writeTimeout, this);
                    if (objMakeRequest == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.c.b(obj);
                    objMakeRequest = obj;
                }
                RequestComplete requestComplete = (RequestComplete) objMakeRequest;
                Response responseComponent1 = requestComplete.component1();
                Object objComponent2 = requestComplete.component2();
                if (!OkHttp3Client.this.isAlternativeFlowReader.invoke()) {
                    if (objComponent2 instanceof File) {
                        objComponent2 = g.k((File) objComponent2, null, 1, null);
                    } else {
                        objComponent2 = objComponent2 instanceof byte[] ? new String((byte[]) objComponent2, fi.c.b) : "";
                    }
                }
                int iCode = responseComponent1.code();
                Map multimap = responseComponent1.headers().toMultimap();
                String string = responseComponent1.request().url().toString();
                Object obj2 = objComponent2 == null ? "" : objComponent2;
                String string2 = responseComponent1.protocol().toString();
                p.f(multimap, "toMultimap()");
                p.f(string, "toString()");
                p.f(string2, "toString()");
                return new HttpResponse(obj2, iCode, multimap, string, string2, OkHttp3Client.NETWORK_CLIENT_OKHTTP, 0L, 64, null);
            } catch (SocketTimeoutException unused) {
                throw new NetworkTimeoutException(OkHttp3Client.MSG_CONNECTION_TIMEOUT, null, null, this.$request.getBaseURL(), null, null, OkHttp3Client.NETWORK_CLIENT_OKHTTP, 54, null);
            } catch (IOException unused2) {
                throw new UnityAdsNetworkException(OkHttp3Client.MSG_CONNECTION_FAILED, null, null, this.$request.getBaseURL(), null, null, OkHttp3Client.NETWORK_CLIENT_OKHTTP, 54, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.core.network.core.OkHttp3Client$executeBlocking$1, reason: invalid class name */
    /* JADX INFO: compiled from: OkHttp3Client.kt */
    @d(c = "com.unity3d.services.core.network.core.OkHttp3Client$executeBlocking$1", f = "OkHttp3Client.kt", l = {63}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements vh.p<i0, c<? super HttpResponse>, Object> {
        public final /* synthetic */ HttpRequest $request;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HttpRequest httpRequest, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$request = httpRequest;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return OkHttp3Client.this.new AnonymousClass1(this.$request, cVar);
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
                OkHttp3Client okHttp3Client = OkHttp3Client.this;
                HttpRequest httpRequest = this.$request;
                this.label = 1;
                obj = okHttp3Client.execute(httpRequest, this);
                if (obj == objF) {
                    return objF;
                }
            }
            return obj;
        }
    }

    public OkHttp3Client(ISDKDispatchers iSDKDispatchers, OkHttpClient okHttpClient, Context context, SessionRepository sessionRepository, CleanupDirectory cleanupDirectory, AlternativeFlowReader alternativeFlowReader) {
        p.g(iSDKDispatchers, "dispatchers");
        p.g(okHttpClient, "client");
        p.g(context, "context");
        p.g(sessionRepository, "sessionRepository");
        p.g(cleanupDirectory, "cleanupDirectory");
        p.g(alternativeFlowReader, "isAlternativeFlowReader");
        this.dispatchers = iSDKDispatchers;
        this.client = okHttpClient;
        this.context = context;
        this.sessionRepository = sessionRepository;
        this.cleanupDirectory = cleanupDirectory;
        this.isAlternativeFlowReader = alternativeFlowReader;
        this.okHttpCache = getOkHttpCache();
    }

    private final File getOkHttpCache() {
        File filesDir = this.context.getFilesDir();
        p.f(filesDir, "context.filesDir");
        File fileU = th.i.u(filesDir, "UnityAdsHttpCache");
        fileU.mkdirs();
        if (this.sessionRepository.getNativeConfiguration().hasCachedAssetsConfiguration()) {
            NativeConfigurationOuterClass.CachedAssetsConfiguration cachedAssetsConfiguration = this.sessionRepository.getNativeConfiguration().getCachedAssetsConfiguration();
            this.cleanupDirectory.invoke(fileU, cachedAssetsConfiguration.getMaxCachedAssetSizeMb(), cachedAssetsConfiguration.getMaxCachedAssetAgeMs());
        }
        return fileU;
    }

    public Object execute(HttpRequest httpRequest, c<? super HttpResponse> cVar) {
        return h.g(this.dispatchers.getIo(), new AnonymousClass2(httpRequest, null), cVar);
    }

    public HttpResponse executeBlocking(HttpRequest httpRequest) {
        p.g(httpRequest, "request");
        return (HttpResponse) h.e(this.dispatchers.getIo(), new AnonymousClass1(httpRequest, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object makeRequest(final HttpRequest httpRequest, long j, long j2, long j3, c<? super RequestComplete> cVar) {
        Request okHttpRequest;
        long length;
        boolean z;
        if (httpRequest.isProtobuf()) {
            okHttpRequest = HttpRequestToOkHttpRequestKt.toOkHttpProtoRequest(httpRequest);
        } else {
            okHttpRequest = HttpRequestToOkHttpRequestKt.toOkHttpRequest(httpRequest);
        }
        OkHttpClient.Builder builderNewBuilder = this.client.newBuilder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        OkHttpClient okHttpClientBuild = builderNewBuilder.connectTimeout(j, timeUnit).readTimeout(j2, timeUnit).writeTimeout(j3, timeUnit).build();
        final File file = new File(this.okHttpCache, StringExtensionsKt.getSHA256Hash(httpRequest.getBaseURL()));
        if (file.exists() && file.isFile()) {
            length = file.length();
        } else {
            length = 0;
        }
        Long lD = oh.a.d(length);
        if (lD.longValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        Request requestBuild = null;
        if (!z) {
            lD = null;
        }
        if (lD != null) {
            long jLongValue = lD.longValue();
            DeviceLog.debug("Resuming download for " + httpRequest.getBaseURL());
            requestBuild = okHttpRequest.newBuilder().addHeader("Range", "bytes=" + jLongValue + '-').build();
        }
        final o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
        oVar.E();
        if (requestBuild != null) {
            okHttpRequest = requestBuild;
        }
        UnityCoreNetworkBridge.okhttp3CallEnqueue(okHttpClientBuild.newCall(okHttpRequest), new Callback() { // from class: com.unity3d.services.core.network.core.OkHttp3Client$makeRequest$2$1
            public void onFailure(Call call, IOException iOException) {
                p.g(call, "call");
                p.g(iOException, "e");
                n<OkHttp3Client.RequestComplete> nVar = oVar;
                Result.a aVar = Result.Companion;
                nVar.resumeWith(Result.constructor-impl(kotlin.c.a(iOException)));
            }

            /* JADX WARN: Code duplicated, block: B:34:0x00cd */
            public void onResponse(Call call, Response response) {
                BufferedSink bufferedSinkBuffer;
                m1 m1VarW;
                final Buffer buffer;
                final b bVarK;
                p.g(call, "call");
                p.g(response, "response");
                if (!response.isSuccessful()) {
                    n<OkHttp3Client.RequestComplete> nVar = oVar;
                    Result.a aVar = Result.Companion;
                    nVar.resumeWith(Result.constructor-impl(kotlin.c.a(new IOException("Network request failed with code " + response.code()))));
                    return;
                }
                try {
                    ResponseBody responseBodyOkhttp3Response_body = UnityCoreNetworkBridge.okhttp3Response_body(response);
                    int i = 2;
                    i iVar = null;
                    if (responseBodyOkhttp3Response_body == null) {
                        n<OkHttp3Client.RequestComplete> nVar2 = oVar;
                        Result.a aVar2 = Result.Companion;
                        nVar2.resumeWith(Result.constructor-impl(new OkHttp3Client.RequestComplete(response, iVar, i, iVar)));
                        return;
                    }
                    final long jContentLength = responseBodyOkhttp3Response_body.contentLength();
                    Buffer buffer2 = new Buffer();
                    String strHeader = response.header("Cache-Control");
                    boolean z2 = false;
                    if (strHeader != null && !b0.U(strHeader, "no-cache", false, 2, null)) {
                        z2 = true;
                    }
                    if ((z2 ? this : null) != null) {
                        File file2 = file;
                        if (!file2.exists()) {
                            file2.createNewFile();
                        }
                        bufferedSinkBuffer = Okio.buffer(Okio.appendingSink(file2));
                    } else {
                        bufferedSinkBuffer = null;
                    }
                    long jLongValue2 = 0;
                    ki.h hVarA = bufferedSinkBuffer != null ? r.a(0L) : null;
                    if (hVarA == null || (bVarK = ki.d.k(hVarA, 1000L)) == null) {
                        m1VarW = null;
                    } else {
                        final b<Long> bVar = new b<Long>() { // from class: com.unity3d.services.core.network.core.OkHttp3Client$makeRequest$2$1$onResponse$$inlined$filter$1

                            /* JADX INFO: renamed from: com.unity3d.services.core.network.core.OkHttp3Client$makeRequest$2$1$onResponse$$inlined$filter$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: Emitters.kt */
                            public static final class AnonymousClass2<T> implements ki.c {
                                public final /* synthetic */ ki.c $this_unsafeFlow;

                                /* JADX INFO: renamed from: com.unity3d.services.core.network.core.OkHttp3Client$makeRequest$2$1$onResponse$$inlined$filter$1$2$1, reason: invalid class name */
                                /* JADX INFO: compiled from: Emitters.kt */
                                @d(c = "com.unity3d.services.core.network.core.OkHttp3Client$makeRequest$2$1$onResponse$$inlined$filter$1$2", f = "OkHttp3Client.kt", l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit")
                                public static final class AnonymousClass1 extends ContinuationImpl {
                                    public Object L$0;
                                    public Object L$1;
                                    public int label;
                                    public /* synthetic */ Object result;

                                    public AnonymousClass1(c cVar) {
                                        super(cVar);
                                    }

                                    public final Object invokeSuspend(Object obj) {
                                        this.result = obj;
                                        this.label |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(ki.c cVar) {
                                    this.$this_unsafeFlow = cVar;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                                public final Object emit(Object obj, c cVar) {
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
                                    Object obj2 = anonymousClass1.result;
                                    Object objF = a.f();
                                    int i2 = anonymousClass1.label;
                                    if (i2 == 0) {
                                        kotlin.c.b(obj2);
                                        ki.c cVar2 = this.$this_unsafeFlow;
                                        if (((Number) obj).longValue() != 0) {
                                            anonymousClass1.label = 1;
                                            if (cVar2.emit(obj, anonymousClass1) == objF) {
                                                return objF;
                                            }
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        kotlin.c.b(obj2);
                                    }
                                    return s.a;
                                }
                            }

                            public Object collect(ki.c cVar2, c cVar3) {
                                Object objCollect = bVarK.collect(new AnonymousClass2(cVar2), cVar3);
                                return objCollect == a.f() ? objCollect : s.a;
                            }
                        };
                        b bVarZ = ki.d.z(new b<Integer>() { // from class: com.unity3d.services.core.network.core.OkHttp3Client$makeRequest$2$1$onResponse$$inlined$map$1

                            /* JADX INFO: renamed from: com.unity3d.services.core.network.core.OkHttp3Client$makeRequest$2$1$onResponse$$inlined$map$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: Emitters.kt */
                            public static final class AnonymousClass2<T> implements ki.c {
                                public final /* synthetic */ long $contentLength$inlined;
                                public final /* synthetic */ ki.c $this_unsafeFlow;

                                /* JADX INFO: renamed from: com.unity3d.services.core.network.core.OkHttp3Client$makeRequest$2$1$onResponse$$inlined$map$1$2$1, reason: invalid class name */
                                /* JADX INFO: compiled from: Emitters.kt */
                                @d(c = "com.unity3d.services.core.network.core.OkHttp3Client$makeRequest$2$1$onResponse$$inlined$map$1$2", f = "OkHttp3Client.kt", l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit")
                                public static final class AnonymousClass1 extends ContinuationImpl {
                                    public Object L$0;
                                    public int label;
                                    public /* synthetic */ Object result;

                                    public AnonymousClass1(c cVar) {
                                        super(cVar);
                                    }

                                    public final Object invokeSuspend(Object obj) {
                                        this.result = obj;
                                        this.label |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(ki.c cVar, long j) {
                                    this.$this_unsafeFlow = cVar;
                                    this.$contentLength$inlined = j;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013 */
                                public final Object emit(Object obj, c cVar) {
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
                                    Object obj2 = anonymousClass1.result;
                                    Object objF = a.f();
                                    int i2 = anonymousClass1.label;
                                    if (i2 == 0) {
                                        kotlin.c.b(obj2);
                                        ki.c cVar2 = this.$this_unsafeFlow;
                                        Integer numC = oh.a.c(yh.b.b((((Number) obj).longValue() / this.$contentLength$inlined) * 100));
                                        anonymousClass1.label = 1;
                                        if (cVar2.emit(numC, anonymousClass1) == objF) {
                                            return objF;
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        kotlin.c.b(obj2);
                                    }
                                    return s.a;
                                }
                            }

                            public Object collect(ki.c cVar2, c cVar3) {
                                Object objCollect = bVar.collect(new AnonymousClass2(cVar2, jContentLength), cVar3);
                                return objCollect == a.f() ? objCollect : s.a;
                            }
                        }, new OkHttp3Client$makeRequest$2$1$onResponse$downloadProgressLoggingJob$3(httpRequest, null));
                        if (bVarZ != null) {
                            m1VarW = ki.d.w(bVarZ, j0.a(this.dispatchers.getIo()));
                        } else {
                            m1VarW = null;
                        }
                    }
                    final BufferedSource bufferedSourceRetrofitExceptionCatchingRequestBody_source = UnityCoreNetworkBridge.retrofitExceptionCatchingRequestBody_source(responseBodyOkhttp3Response_body);
                    if (bufferedSinkBuffer == null || (buffer = bufferedSinkBuffer.buffer()) == null) {
                        buffer = buffer2.buffer();
                    }
                    Iterator it = SequencesKt___SequencesKt.D(ei.n.i(new vh.a<Long>() { // from class: com.unity3d.services.core.network.core.OkHttp3Client$makeRequest$2$1$onResponse$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
                        public final Long m29invoke() {
                            return Long.valueOf(bufferedSourceRetrofitExceptionCatchingRequestBody_source.read(buffer, 8192L));
                        }
                    }), new l<Long, Boolean>() { // from class: com.unity3d.services.core.network.core.OkHttp3Client$makeRequest$2$1$onResponse$2
                        public final Boolean invoke(long j4) {
                            return Boolean.valueOf(j4 != -1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return invoke(((Number) obj).longValue());
                        }
                    }).iterator();
                    while (it.hasNext()) {
                        jLongValue2 += ((Number) it.next()).longValue();
                        if (bufferedSinkBuffer != null) {
                            bufferedSinkBuffer.emitCompleteSegments();
                        }
                        if (hVarA != null) {
                            hVarA.c(Long.valueOf(jLongValue2));
                        }
                    }
                    buffer2.close();
                    if (bufferedSinkBuffer != null) {
                        bufferedSinkBuffer.close();
                    }
                    if (m1VarW != null) {
                        m1.a.a(m1VarW, null, 1, null);
                    }
                    bufferedSourceRetrofitExceptionCatchingRequestBody_source.close();
                    responseBodyOkhttp3Response_body.close();
                    buffer.close();
                    Object byteArray = bufferedSinkBuffer != null ? file : buffer2.readByteArray();
                    n<OkHttp3Client.RequestComplete> nVar3 = oVar;
                    Result.a aVar3 = Result.Companion;
                    nVar3.resumeWith(Result.constructor-impl(new OkHttp3Client.RequestComplete(response, byteArray)));
                } catch (IOException e) {
                    n<OkHttp3Client.RequestComplete> nVar4 = oVar;
                    Result.a aVar4 = Result.Companion;
                    nVar4.resumeWith(Result.constructor-impl(kotlin.c.a(e)));
                }
            }
        });
        Object objY = oVar.y();
        if (objY == a.f()) {
            f.c(cVar);
        }
        return objY;
    }
}
