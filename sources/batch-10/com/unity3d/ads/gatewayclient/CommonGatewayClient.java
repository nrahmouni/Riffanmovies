package com.unity3d.ads.gatewayclient;

import com.google.protobuf.InvalidProtocolBufferException;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.exception.NetworkTimeoutException;
import com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.HandleGatewayUniversalResponse;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.network.model.HttpResponseKt;
import com.unity3d.services.core.network.model.RequestType;
import gatewayprotocol.v1.ErrorKt;
import gatewayprotocol.v1.ErrorOuterClass;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import gatewayprotocol.v1.UniversalResponseKt;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import gi.b;
import gi.j;
import hi.i0;
import ih.s;
import java.util.List;
import java.util.Map;
import jh.k0;
import jh.r;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.random.Random;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import mh.c;
import nh.a;
import oh.d;
import vh.p;
import wh.i;

/* JADX INFO: compiled from: CommonGatewayClient.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CommonGatewayClient implements GatewayClient {
    public static final int CODE_400 = 400;
    public static final int CODE_599 = 599;
    public static final int CODE_TOO_MANY_REQUESTS = 429;
    public static final Companion Companion = new Companion(null);
    public static final String HEADER_CONTENT_TYPE = "Content-Type";
    public static final String HEADER_PROTOBUF = "application/x-protobuf";
    public static final String HEADER_RETRY_AFTER = "Retry-After";
    public static final String HEADER_RETRY_ATTEMPT = "X-RETRY-ATTEMPT";
    private final HandleGatewayUniversalResponse handleGatewayUniversalResponse;
    private final HttpClient httpClient;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;

    /* JADX INFO: compiled from: CommonGatewayClient.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.gatewayclient.CommonGatewayClient$executeRequest$1, reason: invalid class name */
    /* JADX INFO: compiled from: CommonGatewayClient.kt */
    @d(c = "com.unity3d.ads.gatewayclient.CommonGatewayClient", f = "CommonGatewayClient.kt", l = {118}, m = "executeRequest")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public long J$0;
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Cue.TYPE_UNSET;
            return CommonGatewayClient.this.executeRequest(null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.gatewayclient.CommonGatewayClient$executeWithRetry$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CommonGatewayClient.kt */
    @d(c = "com.unity3d.ads.gatewayclient.CommonGatewayClient", f = "CommonGatewayClient.kt", l = {75, 81, 105}, m = "executeWithRetry")
    public static final class C00311 extends ContinuationImpl {
        public int I$0;
        public long J$0;
        public long J$1;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public int label;
        public /* synthetic */ Object result;

        public C00311(c<? super C00311> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Cue.TYPE_UNSET;
            return CommonGatewayClient.this.executeWithRetry(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.gatewayclient.CommonGatewayClient$request$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CommonGatewayClient.kt */
    @d(c = "com.unity3d.ads.gatewayclient.CommonGatewayClient", f = "CommonGatewayClient.kt", l = {59}, m = "request")
    public static final class C00321 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C00321(c<? super C00321> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Cue.TYPE_UNSET;
            return CommonGatewayClient.this.request(null, null, null, null, this);
        }
    }

    private final long calculateJitter(int i, float f) {
        if (f == 0.0f) {
            return 0L;
        }
        long j = (long) (i * f);
        return Random.Default.nextLong(-j, j);
    }

    private final boolean shouldRetry(int i, long j, int i2) {
        return (400 <= i && i < 600) && j < ((long) i2);
    }

    /* JADX INFO: renamed from: com.unity3d.ads.gatewayclient.CommonGatewayClient$request$2, reason: invalid class name */
    /* JADX INFO: compiled from: CommonGatewayClient.kt */
    @d(c = "com.unity3d.ads.gatewayclient.CommonGatewayClient$request$2", f = "CommonGatewayClient.kt", l = {60}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<i0, c<? super UniversalResponseOuterClass.UniversalResponse>, Object> {
        public final /* synthetic */ OperationType $operationType;
        public final /* synthetic */ UniversalRequestOuterClass.UniversalRequest $request;
        public final /* synthetic */ RequestPolicy $requestPolicy;
        public final /* synthetic */ String $url;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, UniversalRequestOuterClass.UniversalRequest universalRequest, RequestPolicy requestPolicy, OperationType operationType, c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$url = str;
            this.$request = universalRequest;
            this.$requestPolicy = requestPolicy;
            this.$operationType = operationType;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return CommonGatewayClient.this.new AnonymousClass2(this.$url, this.$request, this.$requestPolicy, this.$operationType, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super UniversalResponseOuterClass.UniversalResponse> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) throws NetworkTimeoutException {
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
                CommonGatewayClient commonGatewayClient = CommonGatewayClient.this;
                String str = this.$url;
                UniversalRequestOuterClass.UniversalRequest universalRequest = this.$request;
                RequestPolicy requestPolicy = this.$requestPolicy;
                OperationType operationType = this.$operationType;
                this.label = 1;
                obj = commonGatewayClient.executeWithRetry(str, universalRequest, requestPolicy, operationType, this);
                if (obj == objF) {
                    return objF;
                }
            }
            return obj;
        }
    }

    public CommonGatewayClient(HttpClient httpClient, HandleGatewayUniversalResponse handleGatewayUniversalResponse, SendDiagnosticEvent sendDiagnosticEvent, SessionRepository sessionRepository) {
        wh.p.g(httpClient, "httpClient");
        wh.p.g(handleGatewayUniversalResponse, "handleGatewayUniversalResponse");
        wh.p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        wh.p.g(sessionRepository, "sessionRepository");
        this.httpClient = httpClient;
        this.handleGatewayUniversalResponse = handleGatewayUniversalResponse;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.sessionRepository = sessionRepository;
    }

    private final HttpRequest buildHttpRequest(String str, Map<String, ? extends List<String>> map, RequestPolicy requestPolicy, UniversalRequestOuterClass.UniversalRequest universalRequest) {
        return new HttpRequest(str, null, RequestType.POST, universalRequest.toByteArray(), map, null, null, null, null, requestPolicy.getConnectTimeout(), requestPolicy.getReadTimeout(), requestPolicy.getWriteTimeout(), requestPolicy.getOverallTimeout(), true, null, null, 0, 115170, null);
    }

    private final long calculateExponentialBackoff(long j, RequestPolicy requestPolicy, int i) {
        return i == 0 ? j : (long) (j * requestPolicy.getRetryScalingFactor());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    public final Object executeRequest(HttpRequest httpRequest, int i, OperationType operationType, c<? super HttpResponse> cVar) {
        AnonymousClass1 anonymousClass1;
        long jB;
        TimeoutCancellationException e;
        int i2;
        OperationType operationType2;
        UnityAdsNetworkException e2;
        CommonGatewayClient commonGatewayClient;
        int i3;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i4 = anonymousClass1.label;
            if ((i4 & Cue.TYPE_UNSET) != 0) {
                anonymousClass1.label = i4 - Cue.TYPE_UNSET;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object objExecute = anonymousClass1.result;
        Object objF = a.f();
        int i5 = anonymousClass1.label;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j = anonymousClass1.J$0;
            i3 = anonymousClass1.I$0;
            OperationType operationType3 = (OperationType) anonymousClass1.L$1;
            commonGatewayClient = (CommonGatewayClient) anonymousClass1.L$0;
            try {
                kotlin.c.b(objExecute);
                operationType2 = operationType3;
                jB = j;
                try {
                    HttpResponse httpResponse = (HttpResponse) objExecute;
                    commonGatewayClient.sendNetworkSuccessDiagnosticEvent(httpResponse, i3, operationType2, j.a.b(jB));
                    return httpResponse;
                } catch (UnityAdsNetworkException e3) {
                    e2 = e3;
                    i2 = i3;
                    commonGatewayClient.sendNetworkErrorDiagnosticEvent(e2, i2, operationType2, j.a.b(jB));
                    return HttpResponseKt.toHttpResponse(e2);
                } catch (TimeoutCancellationException e4) {
                    e = e4;
                    i2 = i3;
                    commonGatewayClient.sendNetworkErrorDiagnosticEvent(new NetworkTimeoutException("Gateway request was canceled due to exceeding timeout for operation", null, null, null, null, null, null, 126, null), i2, operationType2, j.a.b(jB));
                    throw e;
                }
            } catch (UnityAdsNetworkException e5) {
                e2 = e5;
                i2 = i3;
                operationType2 = operationType3;
                jB = j;
                commonGatewayClient.sendNetworkErrorDiagnosticEvent(e2, i2, operationType2, j.a.b(jB));
                return HttpResponseKt.toHttpResponse(e2);
            } catch (TimeoutCancellationException e6) {
                e = e6;
                i2 = i3;
                operationType2 = operationType3;
                jB = j;
                commonGatewayClient.sendNetworkErrorDiagnosticEvent(new NetworkTimeoutException("Gateway request was canceled due to exceeding timeout for operation", null, null, null, null, null, null, 126, null), i2, operationType2, j.a.b(jB));
                throw e;
            }
        }
        kotlin.c.b(objExecute);
        jB = j.a.b();
        try {
            HttpClient httpClient = this.httpClient;
            anonymousClass1.L$0 = this;
            operationType2 = operationType;
            try {
                anonymousClass1.L$1 = operationType2;
                i2 = i;
                try {
                    anonymousClass1.I$0 = i2;
                    anonymousClass1.J$0 = jB;
                    anonymousClass1.label = 1;
                    objExecute = httpClient.execute(httpRequest, anonymousClass1);
                    if (objExecute == objF) {
                        return objF;
                    }
                    commonGatewayClient = this;
                    i3 = i2;
                    try {
                        HttpResponse httpResponse2 = (HttpResponse) objExecute;
                        commonGatewayClient.sendNetworkSuccessDiagnosticEvent(httpResponse2, i3, operationType2, j.a.b(jB));
                        return httpResponse2;
                    } catch (UnityAdsNetworkException e7) {
                        e2 = e7;
                        i2 = i3;
                        commonGatewayClient.sendNetworkErrorDiagnosticEvent(e2, i2, operationType2, j.a.b(jB));
                        return HttpResponseKt.toHttpResponse(e2);
                    } catch (TimeoutCancellationException e8) {
                        e = e8;
                        i2 = i3;
                        commonGatewayClient.sendNetworkErrorDiagnosticEvent(new NetworkTimeoutException("Gateway request was canceled due to exceeding timeout for operation", null, null, null, null, null, null, 126, null), i2, operationType2, j.a.b(jB));
                        throw e;
                    }
                } catch (UnityAdsNetworkException e9) {
                    e2 = e9;
                    commonGatewayClient = this;
                    commonGatewayClient.sendNetworkErrorDiagnosticEvent(e2, i2, operationType2, j.a.b(jB));
                    return HttpResponseKt.toHttpResponse(e2);
                } catch (TimeoutCancellationException e10) {
                    e = e10;
                    commonGatewayClient = this;
                    commonGatewayClient.sendNetworkErrorDiagnosticEvent(new NetworkTimeoutException("Gateway request was canceled due to exceeding timeout for operation", null, null, null, null, null, null, 126, null), i2, operationType2, j.a.b(jB));
                    throw e;
                }
            } catch (UnityAdsNetworkException e11) {
                e2 = e11;
                i2 = i;
            } catch (TimeoutCancellationException e12) {
                e = e12;
                i2 = i;
            }
        } catch (UnityAdsNetworkException e13) {
            e2 = e13;
            i2 = i;
            operationType2 = operationType;
        } catch (TimeoutCancellationException e14) {
            e = e14;
            i2 = i;
            operationType2 = operationType;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x00dc */
    /* JADX WARN: Code duplicated, block: B:22:0x00dd */
    /* JADX WARN: Code duplicated, block: B:25:0x00f6 */
    /* JADX WARN: Code duplicated, block: B:27:0x010e */
    /* JADX WARN: Code duplicated, block: B:28:0x010f */
    /* JADX WARN: Code duplicated, block: B:30:0x0111 */
    /* JADX WARN: Code duplicated, block: B:32:0x0119 */
    /* JADX WARN: Code duplicated, block: B:39:0x0144 */
    /* JADX WARN: Code duplicated, block: B:41:0x0149 */
    /* JADX WARN: Code duplicated, block: B:42:0x014e */
    /* JADX WARN: Code duplicated, block: B:45:0x016d */
    /* JADX WARN: Code duplicated, block: B:47:0x0188 */
    /* JADX WARN: Code duplicated, block: B:48:0x0189 */
    /* JADX WARN: Code duplicated, block: B:50:0x019b */
    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0189 -> B:49:0x0193). Please report as a decompilation issue!!! */
    /*  JADX ERROR: kjvsq2 in pass: RegionMakerVisitor
        ny4cht.kjvsq2: Regions stack size limit reached
        	at eate3n.ngr4dr.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
        	at eate3n.ngr4dr.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
        */
    public final java.lang.Object executeWithRetry(java.lang.String r32, gatewayprotocol.v1.UniversalRequestOuterClass.UniversalRequest r33, com.unity3d.ads.gatewayclient.RequestPolicy r34, com.unity3d.ads.core.data.model.OperationType r35, mh.c<? super gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse> r36) throws com.unity3d.ads.core.data.model.exception.NetworkTimeoutException {
        /*
            Method dump skipped, instruction units count: 479
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.gatewayclient.CommonGatewayClient.executeWithRetry(java.lang.String, gatewayprotocol.v1.UniversalRequestOuterClass$UniversalRequest, com.unity3d.ads.gatewayclient.RequestPolicy, com.unity3d.ads.core.data.model.OperationType, mh.c):java.lang.Object");
    }

    private final String getGatewayUrl(String str) {
        return !wh.p.b(str, "https://gateway.unityads.unity3d.com/v1") ? str : this.sessionRepository.getGatewayUrl();
    }

    private final void sendNetworkErrorDiagnosticEvent(UnityAdsNetworkException unityAdsNetworkException, int i, OperationType operationType, gi.i iVar) {
        if (operationType == OperationType.UNIVERSAL_EVENT) {
            return;
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_network_failure_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(iVar)), kotlin.collections.a.m(new Pair[]{ih.i.a("operation", operationType.toString()), ih.i.a("retries", String.valueOf(i)), ih.i.a("protocol", String.valueOf(unityAdsNetworkException.getProtocol())), ih.i.a("network_client", String.valueOf(unityAdsNetworkException.getClient())), ih.i.a("reason_code", String.valueOf(unityAdsNetworkException.getCode())), ih.i.a("reason_debug", unityAdsNetworkException.getMessage())}), null, null, null, 56, null);
    }

    private final void sendNetworkSuccessDiagnosticEvent(HttpResponse httpResponse, int i, OperationType operationType, gi.i iVar) {
        if (operationType == OperationType.UNIVERSAL_EVENT) {
            return;
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_network_success_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(iVar)), kotlin.collections.a.m(new Pair[]{ih.i.a("operation", operationType.toString()), ih.i.a("retries", String.valueOf(i)), ih.i.a("protocol", httpResponse.getProtocol()), ih.i.a("network_client", httpResponse.getClient()), ih.i.a("reason_code", String.valueOf(httpResponse.getStatusCode()))}), null, null, null, 56, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    public Object request(String str, UniversalRequestOuterClass.UniversalRequest universalRequest, RequestPolicy requestPolicy, OperationType operationType, c<? super UniversalResponseOuterClass.UniversalResponse> cVar) throws NetworkTimeoutException {
        C00321 c00321;
        RequestPolicy requestPolicy2;
        if (cVar instanceof C00321) {
            c00321 = (C00321) cVar;
            int i = c00321.label;
            if ((i & Cue.TYPE_UNSET) != 0) {
                c00321.label = i - Cue.TYPE_UNSET;
            } else {
                c00321 = new C00321(cVar);
            }
        } else {
            c00321 = new C00321(cVar);
        }
        Object objE = c00321.result;
        Object objF = a.f();
        int i2 = c00321.label;
        if (i2 == 0) {
            kotlin.c.b(objE);
            b.a aVar = b.b;
            long jS = gi.d.s(requestPolicy.getMaxDuration(), DurationUnit.MILLISECONDS);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(str, universalRequest, requestPolicy, operationType, null);
            c00321.L$0 = requestPolicy;
            c00321.label = 1;
            objE = TimeoutKt.e(jS, anonymousClass2, c00321);
            if (objE == objF) {
                return objF;
            }
            requestPolicy2 = requestPolicy;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            requestPolicy2 = (RequestPolicy) c00321.L$0;
            kotlin.c.b(objE);
        }
        UniversalResponseOuterClass.UniversalResponse universalResponse = (UniversalResponseOuterClass.UniversalResponse) objE;
        if (universalResponse != null) {
            return universalResponse;
        }
        throw new NetworkTimeoutException("Gateway request timed out after " + requestPolicy2.getMaxDuration() + "ms", null, null, null, null, null, null, 126, null);
    }

    private final long calculateDelayTime(long j, RequestPolicy requestPolicy, int i) {
        return Math.min(calculateExponentialBackoff(j, requestPolicy, i) + calculateJitter(requestPolicy.getRetryWaitBase(), requestPolicy.getRetryJitterPct()), requestPolicy.getRetryMaxInterval());
    }

    private final Map<String, List<String>> getHeaders(int i) {
        Map mapC = k0.c();
        mapC.put(HEADER_CONTENT_TYPE, r.b(HEADER_PROTOBUF));
        if (i > 0) {
            mapC.put(HEADER_RETRY_ATTEMPT, r.b(String.valueOf(i)));
        }
        return k0.b(mapC);
    }

    private final UniversalResponseOuterClass.UniversalResponse getUniversalResponse(HttpResponse httpResponse, OperationType operationType) {
        try {
            Object body = httpResponse.getBody();
            if (body instanceof byte[]) {
                UniversalResponseOuterClass.UniversalResponse from = UniversalResponseOuterClass.UniversalResponse.parseFrom((byte[]) body);
                wh.p.f(from, "parseFrom(responseBody)");
                return from;
            }
            if (body instanceof String) {
                byte[] bytes = ((String) body).getBytes(fi.c.b);
                wh.p.f(bytes, "this as java.lang.String).getBytes(charset)");
                UniversalResponseOuterClass.UniversalResponse from2 = UniversalResponseOuterClass.UniversalResponse.parseFrom(bytes);
                wh.p.f(from2, "parseFrom(\n             ….UTF_8)\n                )");
                return from2;
            }
            throw new InvalidProtocolBufferException("Could not parse response from gateway service");
        } catch (InvalidProtocolBufferException e) {
            DeviceLog.debug("Failed to parse response from gateway service with exception: %s", new Object[]{e.getLocalizedMessage()});
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_network_parse_failure", null, kotlin.collections.a.k(new Pair[]{ih.i.a("operation", operationType.toString()), ih.i.a("reason", "protobuf_parsing"), ih.i.a("reason_debug", httpResponse.getBody().toString())}), null, null, null, 58, null);
            UniversalResponseKt.Dsl.Companion companion = UniversalResponseKt.Dsl.Companion;
            UniversalResponseOuterClass.UniversalResponse.Builder builderNewBuilder = UniversalResponseOuterClass.UniversalResponse.newBuilder();
            wh.p.f(builderNewBuilder, "newBuilder()");
            UniversalResponseKt.Dsl dsl_create = companion._create(builderNewBuilder);
            ErrorKt.Dsl.Companion companion2 = ErrorKt.Dsl.Companion;
            ErrorOuterClass.Error.Builder builderNewBuilder2 = ErrorOuterClass.Error.newBuilder();
            wh.p.f(builderNewBuilder2, "newBuilder()");
            ErrorKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
            dsl_create2.setErrorText("ERROR: Could not parse response from gateway service");
            dsl_create.setError(dsl_create2._build());
            return dsl_create._build();
        }
    }
}
