package com.unity3d.ads.core.domain;

import android.content.Context;
import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import com.unity3d.ads.core.data.model.exception.NetworkTimeoutException;
import com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import gatewayprotocol.v1.AdPlayerConfigResponseOuterClass;
import gatewayprotocol.v1.AdRequestOuterClass;
import gatewayprotocol.v1.AdResponseKt;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.ErrorOuterClass;
import gatewayprotocol.v1.HeaderBiddingAdMarkupOuterClass;
import gatewayprotocol.v1.InitializationResponseOuterClass;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import gatewayprotocol.v1.WebviewConfiguration;
import gi.b;
import gi.j;
import gi.l;
import hi.h;
import hi.i0;
import ih.s;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import oh.d;
import vh.p;
import wh.i;

/* JADX INFO: compiled from: AndroidLoad.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class AndroidLoad implements Load {
    private final AdRepository adRepository;
    private final CoroutineDispatcher defaultDispatcher;
    private final GatewayClient gatewayClient;
    private final GetAdPlayerConfigRequest getAdPlayerConfigRequest;
    private final GetAdRequest getAdRequest;
    private final GetRequestPolicy getRequestPolicy;
    private final HandleGatewayAdResponse handleGatewayAdResponse;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidLoad$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidLoad.kt */
    @d(c = "com.unity3d.ads.core.domain.AndroidLoad$invoke$2", f = "AndroidLoad.kt", l = {72, 76, 93, 97, 136}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<i0, c<? super LoadResult>, Object> {
        public final /* synthetic */ AdRequestOuterClass.BannerSize $bannerSize;
        public final /* synthetic */ Context $context;
        public final /* synthetic */ HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup $headerBiddingAdMarkup;
        public final /* synthetic */ UnityAdsLoadOptions $loadOptions;
        public final /* synthetic */ ByteString $opportunityId;
        public final /* synthetic */ String $placement;
        public int I$0;
        public long J$0;
        private /* synthetic */ Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AdRequestOuterClass.BannerSize bannerSize, HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup, ByteString byteString, String str, UnityAdsLoadOptions unityAdsLoadOptions, Context context, c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$bannerSize = bannerSize;
            this.$headerBiddingAdMarkup = headerBiddingAdMarkup;
            this.$opportunityId = byteString;
            this.$placement = str;
            this.$loadOptions = unityAdsLoadOptions;
            this.$context = context;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            AnonymousClass2 anonymousClass2 = AndroidLoad.this.new AnonymousClass2(this.$bannerSize, this.$headerBiddingAdMarkup, this.$opportunityId, this.$placement, this.$loadOptions, this.$context, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(i0 i0Var, c<? super LoadResult> cVar) {
            return ((AnonymousClass2) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        /* JADX WARN: Code duplicated, block: B:106:0x0292 */
        /* JADX WARN: Code duplicated, block: B:107:0x0293 */
        /* JADX WARN: Code duplicated, block: B:120:0x02e0 */
        /* JADX WARN: Code duplicated, block: B:121:0x02e3 */
        /* JADX WARN: Code duplicated, block: B:124:0x0311 */
        /* JADX WARN: Code duplicated, block: B:126:0x032f */
        /* JADX WARN: Code duplicated, block: B:128:0x0398 */
        /* JADX WARN: Code duplicated, block: B:131:0x03b1 */
        /* JADX WARN: Code duplicated, block: B:135:0x03dd */
        /* JADX WARN: Code duplicated, block: B:136:0x03e0 */
        /* JADX WARN: Code duplicated, block: B:139:0x03f4 */
        /* JADX WARN: Code duplicated, block: B:142:0x03fb */
        /* JADX WARN: Code duplicated, block: B:144:0x0409 */
        /* JADX WARN: Code duplicated, block: B:145:0x041c */
        /* JADX WARN: Code duplicated, block: B:146:0x0423 */
        /* JADX WARN: Code duplicated, block: B:148:0x0427 */
        /* JADX WARN: Code duplicated, block: B:149:0x0428 */
        /* JADX WARN: Code duplicated, block: B:68:0x017f */
        /* JADX WARN: Code duplicated, block: B:69:0x0180 */
        /* JADX WARN: Code duplicated, block: B:85:0x01d8 */
        /* JADX WARN: Code duplicated, block: B:86:0x01db */
        public final Object invokeSuspend(Object obj) {
            boolean z;
            Object obj2;
            int i;
            Object objInvoke;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType;
            AdObject adObject;
            Object objInvoke2;
            int i2;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType2;
            AdObject adObject2;
            UniversalRequestOuterClass.UniversalRequest universalRequest;
            RequestPolicy requestPolicyInvoke;
            AndroidLoad androidLoad;
            long jB;
            Throwable th;
            i iVar;
            int i3;
            AdObject adObject3;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType3;
            long j;
            GatewayClient gatewayClient;
            OperationType operationType;
            Object objRequest$default;
            Object obj3;
            Object obj4;
            String str;
            AdResponseOuterClass.AdResponse adResponse;
            UniversalRequestOuterClass.UniversalRequest universalRequest2;
            RequestPolicy requestPolicyInvoke2;
            AndroidLoad androidLoad2;
            long jB2;
            Throwable th2;
            long j2;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType4;
            AdObject adObject4;
            long j3;
            GatewayClient gatewayClient2;
            OperationType operationType2;
            Object objRequest$default2;
            Object obj5;
            boolean z2;
            Object objInvoke3;
            Object obj6;
            String str2;
            UniversalResponseOuterClass.UniversalResponse universalResponse;
            AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse adPlayerConfigResponse;
            AdResponseKt.Dsl dsl_create;
            ByteString adData;
            LoadResult loadResult;
            Object objF = nh.a.f();
            int i4 = this.label;
            String str3 = "native_load_config_success_time";
            try {
                if (i4 == 0) {
                    kotlin.c.b(obj);
                    i0 i0Var = (i0) this.L$0;
                    if (!AndroidLoad.this.sessionRepository.isSdkInitialized()) {
                        return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INITIALIZE_FAILED, null, null, "not_initialized", null, false, 54, null);
                    }
                    boolean z3 = this.$bannerSize != null;
                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType5 = z3 ? DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_BANNER : DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_FULLSCREEN;
                    int i5 = !this.$headerBiddingAdMarkup.getAdData().isEmpty() ? 1 : 0;
                    AdObject tmpAdObject = AndroidLoad.this.getTmpAdObject(this.$opportunityId, this.$placement, i5 != 0, diagnosticAdType5, this.$loadOptions);
                    if (i5 == 0) {
                        AndroidLoad.this.incrementLoadRequestCount(z3);
                        GetAdRequest getAdRequest = AndroidLoad.this.getAdRequest;
                        String str4 = this.$placement;
                        ByteString byteString = this.$opportunityId;
                        AdRequestOuterClass.BannerSize bannerSize = this.$bannerSize;
                        this.L$0 = i0Var;
                        this.L$1 = diagnosticAdType5;
                        this.L$2 = tmpAdObject;
                        this.I$0 = i5;
                        this.label = 1;
                        objInvoke2 = getAdRequest.invoke(str4, byteString, bannerSize, this);
                        if (objInvoke2 == objF) {
                            return objF;
                        }
                        i2 = i5;
                        diagnosticAdType2 = diagnosticAdType5;
                        adObject2 = tmpAdObject;
                        universalRequest = (UniversalRequestOuterClass.UniversalRequest) objInvoke2;
                        requestPolicyInvoke = AndroidLoad.this.getRequestPolicy.invoke();
                        androidLoad = AndroidLoad.this;
                        jB = j.a.b();
                        try {
                            Result.a aVar = Result.Companion;
                            gatewayClient = androidLoad.gatewayClient;
                            operationType = OperationType.LOAD;
                            this.L$0 = diagnosticAdType2;
                            this.L$1 = adObject2;
                            this.L$2 = null;
                            this.I$0 = i2;
                            this.J$0 = jB;
                            try {
                                this.label = 2;
                                jB = jB;
                                z = true;
                                str3 = "native_load_config_success_time";
                                iVar = null;
                                try {
                                    objRequest$default = GatewayClient.DefaultImpls.request$default(gatewayClient, null, universalRequest, requestPolicyInvoke, operationType, this, 1, null);
                                    if (objRequest$default == objF) {
                                        return objF;
                                    }
                                    i3 = i2;
                                    adObject3 = adObject2;
                                    diagnosticAdType3 = diagnosticAdType2;
                                    j = jB;
                                    try {
                                        obj3 = Result.constructor-impl((UniversalResponseOuterClass.UniversalResponse) objRequest$default);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        Result.a aVar2 = Result.Companion;
                                        obj3 = Result.constructor-impl(kotlin.c.a(th));
                                    }
                                    AdObject adObject5 = adObject3;
                                    l lVar = new l(Result.box-impl(obj3), j.a.e(j), iVar);
                                    AndroidLoad androidLoad3 = AndroidLoad.this;
                                    obj4 = ((Result) lVar.a()).unbox-impl();
                                    long jB3 = lVar.b();
                                    SendDiagnosticEvent sendDiagnosticEvent = androidLoad3.sendDiagnosticEvent;
                                    if (Result.isSuccess-impl(obj4)) {
                                        str = str3;
                                    } else {
                                        str = "native_load_config_failure_time";
                                    }
                                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, str, oh.a.b(b.F(jB3, DurationUnit.MILLISECONDS)), null, null, adObject5, null, 44, null);
                                    Object obj7 = ((Result) lVar.c()).unbox-impl();
                                    kotlin.c.b(obj7);
                                    adResponse = ((UniversalResponseOuterClass.UniversalResponse) obj7).getPayload().getAdResponse();
                                    AdResponseOuterClass.AdResponse adResponse2 = adResponse;
                                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType6 = diagnosticAdType3;
                                    HandleGatewayAdResponse handleGatewayAdResponse = AndroidLoad.this.handleGatewayAdResponse;
                                    UnityAdsLoadOptions unityAdsLoadOptions = this.$loadOptions;
                                    ByteString byteString2 = this.$opportunityId;
                                    wh.p.f(adResponse2, "response");
                                    Context context = this.$context;
                                    String str5 = this.$placement;
                                    if (i3 != 0) {
                                        z2 = z;
                                    } else {
                                        z2 = false;
                                    }
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 5;
                                    objInvoke3 = handleGatewayAdResponse.invoke(unityAdsLoadOptions, byteString2, adResponse2, context, str5, diagnosticAdType6, z2, this);
                                    if (objInvoke3 == objF) {
                                        return objF;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    i3 = i2;
                                    adObject3 = adObject2;
                                    diagnosticAdType3 = diagnosticAdType2;
                                    j = jB;
                                    Result.a aVar3 = Result.Companion;
                                    obj3 = Result.constructor-impl(kotlin.c.a(th));
                                    AdObject adObject6 = adObject3;
                                    l lVar2 = new l(Result.box-impl(obj3), j.a.e(j), iVar);
                                    AndroidLoad androidLoad4 = AndroidLoad.this;
                                    obj4 = ((Result) lVar2.a()).unbox-impl();
                                    long jB4 = lVar2.b();
                                    SendDiagnosticEvent sendDiagnosticEvent2 = androidLoad4.sendDiagnosticEvent;
                                    if (Result.isSuccess-impl(obj4)) {
                                        str = str3;
                                    } else {
                                        str = "native_load_config_failure_time";
                                    }
                                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent2, str, oh.a.b(b.F(jB4, DurationUnit.MILLISECONDS)), null, null, adObject6, null, 44, null);
                                    Object obj8 = ((Result) lVar2.c()).unbox-impl();
                                    kotlin.c.b(obj8);
                                    adResponse = ((UniversalResponseOuterClass.UniversalResponse) obj8).getPayload().getAdResponse();
                                    AdResponseOuterClass.AdResponse adResponse3 = adResponse;
                                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType7 = diagnosticAdType3;
                                    HandleGatewayAdResponse handleGatewayAdResponse2 = AndroidLoad.this.handleGatewayAdResponse;
                                    UnityAdsLoadOptions unityAdsLoadOptions2 = this.$loadOptions;
                                    ByteString byteString3 = this.$opportunityId;
                                    wh.p.f(adResponse3, "response");
                                    Context context2 = this.$context;
                                    String str6 = this.$placement;
                                    if (i3 != 0) {
                                        z2 = z;
                                    } else {
                                        z2 = false;
                                    }
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 5;
                                    objInvoke3 = handleGatewayAdResponse2.invoke(unityAdsLoadOptions2, byteString3, adResponse3, context2, str6, diagnosticAdType7, z2, this);
                                    if (objInvoke3 == objF) {
                                        return objF;
                                    }
                                    loadResult = (LoadResult) objInvoke3;
                                    if (loadResult instanceof LoadResult.Success) {
                                        AdObject ad = AndroidLoad.this.adRepository.getAd(this.$opportunityId);
                                        if (ad == null) {
                                        }
                                    }
                                    if (loadResult instanceof LoadResult.Failure) {
                                        return loadResult;
                                    }
                                    throw new NoWhenBranchMatchedException();
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                z = true;
                                iVar = null;
                                i3 = i2;
                                adObject3 = adObject2;
                                diagnosticAdType3 = diagnosticAdType2;
                                j = jB;
                                Result.a aVar4 = Result.Companion;
                                obj3 = Result.constructor-impl(kotlin.c.a(th));
                                AdObject adObject7 = adObject3;
                                l lVar3 = new l(Result.box-impl(obj3), j.a.e(j), iVar);
                                AndroidLoad androidLoad5 = AndroidLoad.this;
                                obj4 = ((Result) lVar3.a()).unbox-impl();
                                long jB5 = lVar3.b();
                                SendDiagnosticEvent sendDiagnosticEvent3 = androidLoad5.sendDiagnosticEvent;
                                if (Result.isSuccess-impl(obj4)) {
                                    str = str3;
                                } else {
                                    str = "native_load_config_failure_time";
                                }
                                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent3, str, oh.a.b(b.F(jB5, DurationUnit.MILLISECONDS)), null, null, adObject7, null, 44, null);
                                Object obj9 = ((Result) lVar3.c()).unbox-impl();
                                kotlin.c.b(obj9);
                                adResponse = ((UniversalResponseOuterClass.UniversalResponse) obj9).getPayload().getAdResponse();
                                AdResponseOuterClass.AdResponse adResponse4 = adResponse;
                                DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType8 = diagnosticAdType3;
                                HandleGatewayAdResponse handleGatewayAdResponse3 = AndroidLoad.this.handleGatewayAdResponse;
                                UnityAdsLoadOptions unityAdsLoadOptions3 = this.$loadOptions;
                                ByteString byteString4 = this.$opportunityId;
                                wh.p.f(adResponse4, "response");
                                Context context3 = this.$context;
                                String str7 = this.$placement;
                                if (i3 != 0) {
                                    z2 = z;
                                } else {
                                    z2 = false;
                                }
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 5;
                                objInvoke3 = handleGatewayAdResponse3.invoke(unityAdsLoadOptions3, byteString4, adResponse4, context3, str7, diagnosticAdType8, z2, this);
                                if (objInvoke3 == objF) {
                                    return objF;
                                }
                                loadResult = (LoadResult) objInvoke3;
                                if (loadResult instanceof LoadResult.Success) {
                                    AdObject ad2 = AndroidLoad.this.adRepository.getAd(this.$opportunityId);
                                    if (ad2 == null) {
                                    }
                                }
                                if (loadResult instanceof LoadResult.Failure) {
                                    return loadResult;
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            z = true;
                        }
                    } else {
                        z = true;
                        obj2 = null;
                        AndroidLoad.this.incrementLoadRequestAdmCount(z3);
                        GetAdPlayerConfigRequest getAdPlayerConfigRequest = AndroidLoad.this.getAdPlayerConfigRequest;
                        String str8 = this.$placement;
                        ByteString byteString5 = this.$opportunityId;
                        ByteString configurationToken = this.$headerBiddingAdMarkup.getConfigurationToken();
                        wh.p.f(configurationToken, "headerBiddingAdMarkup.configurationToken");
                        InitializationResponseOuterClass.AdFormat adFormat = this.$bannerSize != null ? InitializationResponseOuterClass.AdFormat.AD_FORMAT_BANNER : null;
                        this.L$0 = i0Var;
                        this.L$1 = diagnosticAdType5;
                        this.L$2 = tmpAdObject;
                        this.I$0 = i5;
                        this.label = 3;
                        i = i5;
                        objInvoke = getAdPlayerConfigRequest.invoke(str8, byteString5, configurationToken, adFormat, this);
                        if (objInvoke == objF) {
                            return objF;
                        }
                        diagnosticAdType = diagnosticAdType5;
                        adObject = tmpAdObject;
                        universalRequest2 = (UniversalRequestOuterClass.UniversalRequest) objInvoke;
                        requestPolicyInvoke2 = AndroidLoad.this.getRequestPolicy.invoke();
                        androidLoad2 = AndroidLoad.this;
                        jB2 = j.a.b();
                        try {
                            Result.a aVar5 = Result.Companion;
                            gatewayClient2 = androidLoad2.gatewayClient;
                            operationType2 = OperationType.LOAD_HEADER_BIDDING;
                            this.L$0 = diagnosticAdType;
                            this.L$1 = adObject;
                            this.L$2 = obj2;
                            this.I$0 = i;
                            this.J$0 = jB2;
                            this.label = 4;
                            j2 = jB2;
                            diagnosticAdType4 = diagnosticAdType;
                            try {
                                objRequest$default2 = GatewayClient.DefaultImpls.request$default(gatewayClient2, null, universalRequest2, requestPolicyInvoke2, operationType2, this, 1, null);
                                if (objRequest$default2 == objF) {
                                    return objF;
                                }
                                diagnosticAdType3 = diagnosticAdType4;
                                adObject4 = adObject;
                                i3 = i;
                                j3 = j2;
                                try {
                                    obj5 = Result.constructor-impl((UniversalResponseOuterClass.UniversalResponse) objRequest$default2);
                                } catch (Throwable th7) {
                                    th2 = th7;
                                    Result.a aVar6 = Result.Companion;
                                    obj5 = Result.constructor-impl(kotlin.c.a(th2));
                                }
                                AdObject adObject8 = adObject4;
                                l lVar4 = new l(Result.box-impl(obj5), j.a.e(j3), null);
                                AndroidLoad androidLoad6 = AndroidLoad.this;
                                obj6 = ((Result) lVar4.a()).unbox-impl();
                                long jB6 = lVar4.b();
                                SendDiagnosticEvent sendDiagnosticEvent4 = androidLoad6.sendDiagnosticEvent;
                                if (Result.isSuccess-impl(obj6)) {
                                    str2 = str3;
                                } else {
                                    str2 = "native_load_config_failure_time";
                                }
                                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent4, str2, oh.a.b(b.F(jB6, DurationUnit.MILLISECONDS)), null, null, adObject8, null, 44, null);
                                Object obj10 = ((Result) lVar4.c()).unbox-impl();
                                kotlin.c.b(obj10);
                                universalResponse = (UniversalResponseOuterClass.UniversalResponse) obj10;
                                if (universalResponse.hasError()) {
                                    return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "Internal error", null, "gateway", universalResponse.getError().getErrorText(), false, 36, null);
                                }
                                adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                                HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup = this.$headerBiddingAdMarkup;
                                AdResponseKt.Dsl.Companion companion = AdResponseKt.Dsl.Companion;
                                AdResponseOuterClass.AdResponse.Builder builderNewBuilder = AdResponseOuterClass.AdResponse.newBuilder();
                                wh.p.f(builderNewBuilder, "newBuilder()");
                                dsl_create = companion._create(builderNewBuilder);
                                ByteString adData2 = headerBiddingAdMarkup.getAdData();
                                wh.p.f(adData2, "headerBiddingAdMarkup.adData");
                                dsl_create.setAdData(adData2);
                                dsl_create.setAdDataVersion(headerBiddingAdMarkup.getAdDataVersion());
                                ByteString trackingToken = adPlayerConfigResponse.getTrackingToken();
                                wh.p.f(trackingToken, "response.trackingToken");
                                dsl_create.setTrackingToken(trackingToken);
                                ByteString impressionConfiguration = adPlayerConfigResponse.getImpressionConfiguration();
                                wh.p.f(impressionConfiguration, "response.impressionConfiguration");
                                dsl_create.setImpressionConfiguration(impressionConfiguration);
                                dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                                WebviewConfiguration.WebViewConfiguration webviewConfiguration = adPlayerConfigResponse.getWebviewConfiguration();
                                wh.p.f(webviewConfiguration, "response.webviewConfiguration");
                                dsl_create.setWebviewConfiguration(webviewConfiguration);
                                ByteString adDataRefreshToken = adPlayerConfigResponse.getAdDataRefreshToken();
                                wh.p.f(adDataRefreshToken, "response.adDataRefreshToken");
                                dsl_create.setAdDataRefreshToken(adDataRefreshToken);
                                if (adPlayerConfigResponse.hasError()) {
                                    ErrorOuterClass.Error error = adPlayerConfigResponse.getError();
                                    wh.p.f(error, "response.error");
                                    dsl_create.setError(error);
                                }
                                adData = adPlayerConfigResponse.getAdData();
                                wh.p.f(adData, "response.adData");
                                if (ByteStringsKt.isNotEmpty(adData)) {
                                    ByteString adData3 = adPlayerConfigResponse.getAdData();
                                    wh.p.f(adData3, "response.adData");
                                    dsl_create.setAdData(adData3);
                                    dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                                }
                                adResponse = dsl_create._build();
                                AdResponseOuterClass.AdResponse adResponse5 = adResponse;
                                DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType9 = diagnosticAdType3;
                                HandleGatewayAdResponse handleGatewayAdResponse4 = AndroidLoad.this.handleGatewayAdResponse;
                                UnityAdsLoadOptions unityAdsLoadOptions4 = this.$loadOptions;
                                ByteString byteString6 = this.$opportunityId;
                                wh.p.f(adResponse5, "response");
                                Context context4 = this.$context;
                                String str9 = this.$placement;
                                if (i3 != 0) {
                                    z2 = z;
                                } else {
                                    z2 = false;
                                }
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 5;
                                objInvoke3 = handleGatewayAdResponse4.invoke(unityAdsLoadOptions4, byteString6, adResponse5, context4, str9, diagnosticAdType9, z2, this);
                                if (objInvoke3 == objF) {
                                    return objF;
                                }
                            } catch (Throwable th8) {
                                th2 = th8;
                                diagnosticAdType3 = diagnosticAdType4;
                                adObject4 = adObject;
                                i3 = i;
                                j3 = j2;
                                Result.a aVar7 = Result.Companion;
                                obj5 = Result.constructor-impl(kotlin.c.a(th2));
                                AdObject adObject9 = adObject4;
                                l lVar5 = new l(Result.box-impl(obj5), j.a.e(j3), null);
                                AndroidLoad androidLoad7 = AndroidLoad.this;
                                obj6 = ((Result) lVar5.a()).unbox-impl();
                                long jB7 = lVar5.b();
                                SendDiagnosticEvent sendDiagnosticEvent5 = androidLoad7.sendDiagnosticEvent;
                                if (Result.isSuccess-impl(obj6)) {
                                    str2 = str3;
                                } else {
                                    str2 = "native_load_config_failure_time";
                                }
                                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent5, str2, oh.a.b(b.F(jB7, DurationUnit.MILLISECONDS)), null, null, adObject9, null, 44, null);
                                Object obj11 = ((Result) lVar5.c()).unbox-impl();
                                kotlin.c.b(obj11);
                                universalResponse = (UniversalResponseOuterClass.UniversalResponse) obj11;
                                if (universalResponse.hasError()) {
                                    return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "Internal error", null, "gateway", universalResponse.getError().getErrorText(), false, 36, null);
                                }
                                adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                                HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup2 = this.$headerBiddingAdMarkup;
                                AdResponseKt.Dsl.Companion companion2 = AdResponseKt.Dsl.Companion;
                                AdResponseOuterClass.AdResponse.Builder builderNewBuilder2 = AdResponseOuterClass.AdResponse.newBuilder();
                                wh.p.f(builderNewBuilder2, "newBuilder()");
                                dsl_create = companion2._create(builderNewBuilder2);
                                ByteString adData4 = headerBiddingAdMarkup2.getAdData();
                                wh.p.f(adData4, "headerBiddingAdMarkup.adData");
                                dsl_create.setAdData(adData4);
                                dsl_create.setAdDataVersion(headerBiddingAdMarkup2.getAdDataVersion());
                                ByteString trackingToken2 = adPlayerConfigResponse.getTrackingToken();
                                wh.p.f(trackingToken2, "response.trackingToken");
                                dsl_create.setTrackingToken(trackingToken2);
                                ByteString impressionConfiguration2 = adPlayerConfigResponse.getImpressionConfiguration();
                                wh.p.f(impressionConfiguration2, "response.impressionConfiguration");
                                dsl_create.setImpressionConfiguration(impressionConfiguration2);
                                dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                                WebviewConfiguration.WebViewConfiguration webviewConfiguration2 = adPlayerConfigResponse.getWebviewConfiguration();
                                wh.p.f(webviewConfiguration2, "response.webviewConfiguration");
                                dsl_create.setWebviewConfiguration(webviewConfiguration2);
                                ByteString adDataRefreshToken2 = adPlayerConfigResponse.getAdDataRefreshToken();
                                wh.p.f(adDataRefreshToken2, "response.adDataRefreshToken");
                                dsl_create.setAdDataRefreshToken(adDataRefreshToken2);
                                if (adPlayerConfigResponse.hasError()) {
                                    ErrorOuterClass.Error error2 = adPlayerConfigResponse.getError();
                                    wh.p.f(error2, "response.error");
                                    dsl_create.setError(error2);
                                }
                                adData = adPlayerConfigResponse.getAdData();
                                wh.p.f(adData, "response.adData");
                                if (ByteStringsKt.isNotEmpty(adData)) {
                                    ByteString adData5 = adPlayerConfigResponse.getAdData();
                                    wh.p.f(adData5, "response.adData");
                                    dsl_create.setAdData(adData5);
                                    dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                                }
                                adResponse = dsl_create._build();
                                AdResponseOuterClass.AdResponse adResponse6 = adResponse;
                                DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType10 = diagnosticAdType3;
                                HandleGatewayAdResponse handleGatewayAdResponse5 = AndroidLoad.this.handleGatewayAdResponse;
                                UnityAdsLoadOptions unityAdsLoadOptions5 = this.$loadOptions;
                                ByteString byteString7 = this.$opportunityId;
                                wh.p.f(adResponse6, "response");
                                Context context5 = this.$context;
                                String str10 = this.$placement;
                                if (i3 != 0) {
                                    z2 = z;
                                } else {
                                    z2 = false;
                                }
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 5;
                                objInvoke3 = handleGatewayAdResponse5.invoke(unityAdsLoadOptions5, byteString7, adResponse6, context5, str10, diagnosticAdType10, z2, this);
                                if (objInvoke3 == objF) {
                                    return objF;
                                }
                                loadResult = (LoadResult) objInvoke3;
                                if (loadResult instanceof LoadResult.Success) {
                                    AdObject ad3 = AndroidLoad.this.adRepository.getAd(this.$opportunityId);
                                    if (ad3 == null) {
                                    }
                                }
                                if (loadResult instanceof LoadResult.Failure) {
                                    return loadResult;
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                        } catch (Throwable th9) {
                            th2 = th9;
                            j2 = jB2;
                            diagnosticAdType4 = diagnosticAdType;
                        }
                    }
                } else if (i4 == 1) {
                    int i6 = this.I$0;
                    AdObject adObject10 = (AdObject) this.L$2;
                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType11 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) this.L$1;
                    kotlin.c.b(obj);
                    i2 = i6;
                    adObject2 = adObject10;
                    diagnosticAdType2 = diagnosticAdType11;
                    objInvoke2 = obj;
                    universalRequest = (UniversalRequestOuterClass.UniversalRequest) objInvoke2;
                    requestPolicyInvoke = AndroidLoad.this.getRequestPolicy.invoke();
                    androidLoad = AndroidLoad.this;
                    jB = j.a.b();
                    try {
                        Result.a aVar8 = Result.Companion;
                        gatewayClient = androidLoad.gatewayClient;
                        operationType = OperationType.LOAD;
                        this.L$0 = diagnosticAdType2;
                        this.L$1 = adObject2;
                        this.L$2 = null;
                        this.I$0 = i2;
                        this.J$0 = jB;
                        try {
                            this.label = 2;
                            jB = jB;
                            z = true;
                            str3 = "native_load_config_success_time";
                            iVar = null;
                            try {
                                objRequest$default = GatewayClient.DefaultImpls.request$default(gatewayClient, null, universalRequest, requestPolicyInvoke, operationType, this, 1, null);
                                if (objRequest$default == objF) {
                                    return objF;
                                }
                                i3 = i2;
                                adObject3 = adObject2;
                                diagnosticAdType3 = diagnosticAdType2;
                                j = jB;
                                try {
                                    obj3 = Result.constructor-impl((UniversalResponseOuterClass.UniversalResponse) objRequest$default);
                                } catch (Throwable th10) {
                                    th = th10;
                                    Result.a aVar9 = Result.Companion;
                                    obj3 = Result.constructor-impl(kotlin.c.a(th));
                                }
                                AdObject adObject11 = adObject3;
                                l lVar6 = new l(Result.box-impl(obj3), j.a.e(j), iVar);
                                AndroidLoad androidLoad8 = AndroidLoad.this;
                                obj4 = ((Result) lVar6.a()).unbox-impl();
                                long jB8 = lVar6.b();
                                SendDiagnosticEvent sendDiagnosticEvent6 = androidLoad8.sendDiagnosticEvent;
                                if (Result.isSuccess-impl(obj4)) {
                                    str = str3;
                                } else {
                                    str = "native_load_config_failure_time";
                                }
                                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent6, str, oh.a.b(b.F(jB8, DurationUnit.MILLISECONDS)), null, null, adObject11, null, 44, null);
                                Object obj12 = ((Result) lVar6.c()).unbox-impl();
                                kotlin.c.b(obj12);
                                adResponse = ((UniversalResponseOuterClass.UniversalResponse) obj12).getPayload().getAdResponse();
                                AdResponseOuterClass.AdResponse adResponse7 = adResponse;
                                DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType12 = diagnosticAdType3;
                                HandleGatewayAdResponse handleGatewayAdResponse6 = AndroidLoad.this.handleGatewayAdResponse;
                                UnityAdsLoadOptions unityAdsLoadOptions6 = this.$loadOptions;
                                ByteString byteString8 = this.$opportunityId;
                                wh.p.f(adResponse7, "response");
                                Context context6 = this.$context;
                                String str11 = this.$placement;
                                if (i3 != 0) {
                                    z2 = z;
                                } else {
                                    z2 = false;
                                }
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 5;
                                objInvoke3 = handleGatewayAdResponse6.invoke(unityAdsLoadOptions6, byteString8, adResponse7, context6, str11, diagnosticAdType12, z2, this);
                                if (objInvoke3 == objF) {
                                    return objF;
                                }
                            } catch (Throwable th11) {
                                th = th11;
                                i3 = i2;
                                adObject3 = adObject2;
                                diagnosticAdType3 = diagnosticAdType2;
                                j = jB;
                                Result.a aVar10 = Result.Companion;
                                obj3 = Result.constructor-impl(kotlin.c.a(th));
                                AdObject adObject12 = adObject3;
                                l lVar7 = new l(Result.box-impl(obj3), j.a.e(j), iVar);
                                AndroidLoad androidLoad9 = AndroidLoad.this;
                                obj4 = ((Result) lVar7.a()).unbox-impl();
                                long jB9 = lVar7.b();
                                SendDiagnosticEvent sendDiagnosticEvent7 = androidLoad9.sendDiagnosticEvent;
                                if (Result.isSuccess-impl(obj4)) {
                                    str = str3;
                                } else {
                                    str = "native_load_config_failure_time";
                                }
                                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent7, str, oh.a.b(b.F(jB9, DurationUnit.MILLISECONDS)), null, null, adObject12, null, 44, null);
                                Object obj13 = ((Result) lVar7.c()).unbox-impl();
                                kotlin.c.b(obj13);
                                adResponse = ((UniversalResponseOuterClass.UniversalResponse) obj13).getPayload().getAdResponse();
                                AdResponseOuterClass.AdResponse adResponse8 = adResponse;
                                DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType13 = diagnosticAdType3;
                                HandleGatewayAdResponse handleGatewayAdResponse7 = AndroidLoad.this.handleGatewayAdResponse;
                                UnityAdsLoadOptions unityAdsLoadOptions7 = this.$loadOptions;
                                ByteString byteString9 = this.$opportunityId;
                                wh.p.f(adResponse8, "response");
                                Context context7 = this.$context;
                                String str12 = this.$placement;
                                if (i3 != 0) {
                                    z2 = z;
                                } else {
                                    z2 = false;
                                }
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 5;
                                objInvoke3 = handleGatewayAdResponse7.invoke(unityAdsLoadOptions7, byteString9, adResponse8, context7, str12, diagnosticAdType13, z2, this);
                                if (objInvoke3 == objF) {
                                    return objF;
                                }
                                loadResult = (LoadResult) objInvoke3;
                                if (loadResult instanceof LoadResult.Success) {
                                    AdObject ad4 = AndroidLoad.this.adRepository.getAd(this.$opportunityId);
                                    if (ad4 == null) {
                                    }
                                }
                                if (loadResult instanceof LoadResult.Failure) {
                                    return loadResult;
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                        } catch (Throwable th12) {
                            th = th12;
                            z = true;
                            iVar = null;
                            i3 = i2;
                            adObject3 = adObject2;
                            diagnosticAdType3 = diagnosticAdType2;
                            j = jB;
                            Result.a aVar11 = Result.Companion;
                            obj3 = Result.constructor-impl(kotlin.c.a(th));
                            AdObject adObject13 = adObject3;
                            l lVar8 = new l(Result.box-impl(obj3), j.a.e(j), iVar);
                            AndroidLoad androidLoad10 = AndroidLoad.this;
                            obj4 = ((Result) lVar8.a()).unbox-impl();
                            long jB10 = lVar8.b();
                            SendDiagnosticEvent sendDiagnosticEvent8 = androidLoad10.sendDiagnosticEvent;
                            if (Result.isSuccess-impl(obj4)) {
                                str = str3;
                            } else {
                                str = "native_load_config_failure_time";
                            }
                            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent8, str, oh.a.b(b.F(jB10, DurationUnit.MILLISECONDS)), null, null, adObject13, null, 44, null);
                            Object obj14 = ((Result) lVar8.c()).unbox-impl();
                            kotlin.c.b(obj14);
                            adResponse = ((UniversalResponseOuterClass.UniversalResponse) obj14).getPayload().getAdResponse();
                            AdResponseOuterClass.AdResponse adResponse9 = adResponse;
                            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType14 = diagnosticAdType3;
                            HandleGatewayAdResponse handleGatewayAdResponse8 = AndroidLoad.this.handleGatewayAdResponse;
                            UnityAdsLoadOptions unityAdsLoadOptions8 = this.$loadOptions;
                            ByteString byteString10 = this.$opportunityId;
                            wh.p.f(adResponse9, "response");
                            Context context8 = this.$context;
                            String str13 = this.$placement;
                            if (i3 != 0) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 5;
                            objInvoke3 = handleGatewayAdResponse8.invoke(unityAdsLoadOptions8, byteString10, adResponse9, context8, str13, diagnosticAdType14, z2, this);
                            if (objInvoke3 == objF) {
                                return objF;
                            }
                            loadResult = (LoadResult) objInvoke3;
                            if (loadResult instanceof LoadResult.Success) {
                                AdObject ad5 = AndroidLoad.this.adRepository.getAd(this.$opportunityId);
                                if (ad5 == null) {
                                }
                            }
                            if (loadResult instanceof LoadResult.Failure) {
                                return loadResult;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        z = true;
                    }
                } else if (i4 == 2) {
                    j = this.J$0;
                    i3 = this.I$0;
                    adObject3 = (AdObject) this.L$1;
                    diagnosticAdType3 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) this.L$0;
                    try {
                        kotlin.c.b(obj);
                        objRequest$default = obj;
                        z = true;
                        str3 = "native_load_config_success_time";
                        iVar = null;
                        try {
                            obj3 = Result.constructor-impl((UniversalResponseOuterClass.UniversalResponse) objRequest$default);
                        } catch (Throwable th14) {
                            th = th14;
                            Result.a aVar12 = Result.Companion;
                            obj3 = Result.constructor-impl(kotlin.c.a(th));
                        }
                    } catch (Throwable th15) {
                        th = th15;
                        z = true;
                        str3 = "native_load_config_success_time";
                        iVar = null;
                        Result.a aVar13 = Result.Companion;
                        obj3 = Result.constructor-impl(kotlin.c.a(th));
                        AdObject adObject14 = adObject3;
                        l lVar9 = new l(Result.box-impl(obj3), j.a.e(j), iVar);
                        AndroidLoad androidLoad11 = AndroidLoad.this;
                        obj4 = ((Result) lVar9.a()).unbox-impl();
                        long jB11 = lVar9.b();
                        SendDiagnosticEvent sendDiagnosticEvent9 = androidLoad11.sendDiagnosticEvent;
                        if (Result.isSuccess-impl(obj4)) {
                            str = str3;
                        } else {
                            str = "native_load_config_failure_time";
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent9, str, oh.a.b(b.F(jB11, DurationUnit.MILLISECONDS)), null, null, adObject14, null, 44, null);
                        Object obj15 = ((Result) lVar9.c()).unbox-impl();
                        kotlin.c.b(obj15);
                        adResponse = ((UniversalResponseOuterClass.UniversalResponse) obj15).getPayload().getAdResponse();
                        AdResponseOuterClass.AdResponse adResponse10 = adResponse;
                        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType15 = diagnosticAdType3;
                        HandleGatewayAdResponse handleGatewayAdResponse9 = AndroidLoad.this.handleGatewayAdResponse;
                        UnityAdsLoadOptions unityAdsLoadOptions9 = this.$loadOptions;
                        ByteString byteString11 = this.$opportunityId;
                        wh.p.f(adResponse10, "response");
                        Context context9 = this.$context;
                        String str14 = this.$placement;
                        if (i3 != 0) {
                            z2 = z;
                        } else {
                            z2 = false;
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 5;
                        objInvoke3 = handleGatewayAdResponse9.invoke(unityAdsLoadOptions9, byteString11, adResponse10, context9, str14, diagnosticAdType15, z2, this);
                        if (objInvoke3 == objF) {
                            return objF;
                        }
                        loadResult = (LoadResult) objInvoke3;
                        if (loadResult instanceof LoadResult.Success) {
                            AdObject ad6 = AndroidLoad.this.adRepository.getAd(this.$opportunityId);
                            if (ad6 == null) {
                            }
                        }
                        if (loadResult instanceof LoadResult.Failure) {
                            return loadResult;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    AdObject adObject15 = adObject3;
                    l lVar10 = new l(Result.box-impl(obj3), j.a.e(j), iVar);
                    AndroidLoad androidLoad12 = AndroidLoad.this;
                    obj4 = ((Result) lVar10.a()).unbox-impl();
                    long jB12 = lVar10.b();
                    SendDiagnosticEvent sendDiagnosticEvent10 = androidLoad12.sendDiagnosticEvent;
                    if (Result.isSuccess-impl(obj4)) {
                        str = str3;
                    } else {
                        str = "native_load_config_failure_time";
                    }
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent10, str, oh.a.b(b.F(jB12, DurationUnit.MILLISECONDS)), null, null, adObject15, null, 44, null);
                    Object obj16 = ((Result) lVar10.c()).unbox-impl();
                    kotlin.c.b(obj16);
                    adResponse = ((UniversalResponseOuterClass.UniversalResponse) obj16).getPayload().getAdResponse();
                    AdResponseOuterClass.AdResponse adResponse11 = adResponse;
                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType16 = diagnosticAdType3;
                    HandleGatewayAdResponse handleGatewayAdResponse10 = AndroidLoad.this.handleGatewayAdResponse;
                    UnityAdsLoadOptions unityAdsLoadOptions10 = this.$loadOptions;
                    ByteString byteString12 = this.$opportunityId;
                    wh.p.f(adResponse11, "response");
                    Context context10 = this.$context;
                    String str15 = this.$placement;
                    if (i3 != 0) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 5;
                    objInvoke3 = handleGatewayAdResponse10.invoke(unityAdsLoadOptions10, byteString12, adResponse11, context10, str15, diagnosticAdType16, z2, this);
                    if (objInvoke3 == objF) {
                        return objF;
                    }
                } else if (i4 == 3) {
                    int i7 = this.I$0;
                    AdObject adObject16 = (AdObject) this.L$2;
                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType17 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) this.L$1;
                    kotlin.c.b(obj);
                    i = i7;
                    adObject = adObject16;
                    z = true;
                    objInvoke = obj;
                    obj2 = null;
                    diagnosticAdType = diagnosticAdType17;
                    universalRequest2 = (UniversalRequestOuterClass.UniversalRequest) objInvoke;
                    requestPolicyInvoke2 = AndroidLoad.this.getRequestPolicy.invoke();
                    androidLoad2 = AndroidLoad.this;
                    jB2 = j.a.b();
                    try {
                        Result.a aVar14 = Result.Companion;
                        gatewayClient2 = androidLoad2.gatewayClient;
                        operationType2 = OperationType.LOAD_HEADER_BIDDING;
                        this.L$0 = diagnosticAdType;
                        this.L$1 = adObject;
                        this.L$2 = obj2;
                        this.I$0 = i;
                        this.J$0 = jB2;
                        this.label = 4;
                        j2 = jB2;
                        diagnosticAdType4 = diagnosticAdType;
                        try {
                            objRequest$default2 = GatewayClient.DefaultImpls.request$default(gatewayClient2, null, universalRequest2, requestPolicyInvoke2, operationType2, this, 1, null);
                            if (objRequest$default2 == objF) {
                                return objF;
                            }
                            diagnosticAdType3 = diagnosticAdType4;
                            adObject4 = adObject;
                            i3 = i;
                            j3 = j2;
                            try {
                                obj5 = Result.constructor-impl((UniversalResponseOuterClass.UniversalResponse) objRequest$default2);
                            } catch (Throwable th16) {
                                th2 = th16;
                                Result.a aVar15 = Result.Companion;
                                obj5 = Result.constructor-impl(kotlin.c.a(th2));
                            }
                            AdObject adObject17 = adObject4;
                            l lVar11 = new l(Result.box-impl(obj5), j.a.e(j3), null);
                            AndroidLoad androidLoad13 = AndroidLoad.this;
                            obj6 = ((Result) lVar11.a()).unbox-impl();
                            long jB13 = lVar11.b();
                            SendDiagnosticEvent sendDiagnosticEvent11 = androidLoad13.sendDiagnosticEvent;
                            if (Result.isSuccess-impl(obj6)) {
                                str2 = str3;
                            } else {
                                str2 = "native_load_config_failure_time";
                            }
                            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent11, str2, oh.a.b(b.F(jB13, DurationUnit.MILLISECONDS)), null, null, adObject17, null, 44, null);
                            Object obj17 = ((Result) lVar11.c()).unbox-impl();
                            kotlin.c.b(obj17);
                            universalResponse = (UniversalResponseOuterClass.UniversalResponse) obj17;
                            if (universalResponse.hasError()) {
                                return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "Internal error", null, "gateway", universalResponse.getError().getErrorText(), false, 36, null);
                            }
                            adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                            HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup3 = this.$headerBiddingAdMarkup;
                            AdResponseKt.Dsl.Companion companion3 = AdResponseKt.Dsl.Companion;
                            AdResponseOuterClass.AdResponse.Builder builderNewBuilder3 = AdResponseOuterClass.AdResponse.newBuilder();
                            wh.p.f(builderNewBuilder3, "newBuilder()");
                            dsl_create = companion3._create(builderNewBuilder3);
                            ByteString adData6 = headerBiddingAdMarkup3.getAdData();
                            wh.p.f(adData6, "headerBiddingAdMarkup.adData");
                            dsl_create.setAdData(adData6);
                            dsl_create.setAdDataVersion(headerBiddingAdMarkup3.getAdDataVersion());
                            ByteString trackingToken3 = adPlayerConfigResponse.getTrackingToken();
                            wh.p.f(trackingToken3, "response.trackingToken");
                            dsl_create.setTrackingToken(trackingToken3);
                            ByteString impressionConfiguration3 = adPlayerConfigResponse.getImpressionConfiguration();
                            wh.p.f(impressionConfiguration3, "response.impressionConfiguration");
                            dsl_create.setImpressionConfiguration(impressionConfiguration3);
                            dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                            WebviewConfiguration.WebViewConfiguration webviewConfiguration3 = adPlayerConfigResponse.getWebviewConfiguration();
                            wh.p.f(webviewConfiguration3, "response.webviewConfiguration");
                            dsl_create.setWebviewConfiguration(webviewConfiguration3);
                            ByteString adDataRefreshToken3 = adPlayerConfigResponse.getAdDataRefreshToken();
                            wh.p.f(adDataRefreshToken3, "response.adDataRefreshToken");
                            dsl_create.setAdDataRefreshToken(adDataRefreshToken3);
                            if (adPlayerConfigResponse.hasError()) {
                                ErrorOuterClass.Error error3 = adPlayerConfigResponse.getError();
                                wh.p.f(error3, "response.error");
                                dsl_create.setError(error3);
                            }
                            adData = adPlayerConfigResponse.getAdData();
                            wh.p.f(adData, "response.adData");
                            if (ByteStringsKt.isNotEmpty(adData)) {
                                ByteString adData7 = adPlayerConfigResponse.getAdData();
                                wh.p.f(adData7, "response.adData");
                                dsl_create.setAdData(adData7);
                                dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                            }
                            adResponse = dsl_create._build();
                            AdResponseOuterClass.AdResponse adResponse12 = adResponse;
                            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType18 = diagnosticAdType3;
                            HandleGatewayAdResponse handleGatewayAdResponse11 = AndroidLoad.this.handleGatewayAdResponse;
                            UnityAdsLoadOptions unityAdsLoadOptions11 = this.$loadOptions;
                            ByteString byteString13 = this.$opportunityId;
                            wh.p.f(adResponse12, "response");
                            Context context11 = this.$context;
                            String str16 = this.$placement;
                            if (i3 != 0) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 5;
                            objInvoke3 = handleGatewayAdResponse11.invoke(unityAdsLoadOptions11, byteString13, adResponse12, context11, str16, diagnosticAdType18, z2, this);
                            if (objInvoke3 == objF) {
                                return objF;
                            }
                        } catch (Throwable th17) {
                            th2 = th17;
                            diagnosticAdType3 = diagnosticAdType4;
                            adObject4 = adObject;
                            i3 = i;
                            j3 = j2;
                            Result.a aVar16 = Result.Companion;
                            obj5 = Result.constructor-impl(kotlin.c.a(th2));
                            AdObject adObject18 = adObject4;
                            l lVar12 = new l(Result.box-impl(obj5), j.a.e(j3), null);
                            AndroidLoad androidLoad14 = AndroidLoad.this;
                            obj6 = ((Result) lVar12.a()).unbox-impl();
                            long jB14 = lVar12.b();
                            SendDiagnosticEvent sendDiagnosticEvent12 = androidLoad14.sendDiagnosticEvent;
                            if (Result.isSuccess-impl(obj6)) {
                                str2 = str3;
                            } else {
                                str2 = "native_load_config_failure_time";
                            }
                            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent12, str2, oh.a.b(b.F(jB14, DurationUnit.MILLISECONDS)), null, null, adObject18, null, 44, null);
                            Object obj18 = ((Result) lVar12.c()).unbox-impl();
                            kotlin.c.b(obj18);
                            universalResponse = (UniversalResponseOuterClass.UniversalResponse) obj18;
                            if (universalResponse.hasError()) {
                                return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "Internal error", null, "gateway", universalResponse.getError().getErrorText(), false, 36, null);
                            }
                            adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                            HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup4 = this.$headerBiddingAdMarkup;
                            AdResponseKt.Dsl.Companion companion4 = AdResponseKt.Dsl.Companion;
                            AdResponseOuterClass.AdResponse.Builder builderNewBuilder4 = AdResponseOuterClass.AdResponse.newBuilder();
                            wh.p.f(builderNewBuilder4, "newBuilder()");
                            dsl_create = companion4._create(builderNewBuilder4);
                            ByteString adData8 = headerBiddingAdMarkup4.getAdData();
                            wh.p.f(adData8, "headerBiddingAdMarkup.adData");
                            dsl_create.setAdData(adData8);
                            dsl_create.setAdDataVersion(headerBiddingAdMarkup4.getAdDataVersion());
                            ByteString trackingToken4 = adPlayerConfigResponse.getTrackingToken();
                            wh.p.f(trackingToken4, "response.trackingToken");
                            dsl_create.setTrackingToken(trackingToken4);
                            ByteString impressionConfiguration4 = adPlayerConfigResponse.getImpressionConfiguration();
                            wh.p.f(impressionConfiguration4, "response.impressionConfiguration");
                            dsl_create.setImpressionConfiguration(impressionConfiguration4);
                            dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                            WebviewConfiguration.WebViewConfiguration webviewConfiguration4 = adPlayerConfigResponse.getWebviewConfiguration();
                            wh.p.f(webviewConfiguration4, "response.webviewConfiguration");
                            dsl_create.setWebviewConfiguration(webviewConfiguration4);
                            ByteString adDataRefreshToken4 = adPlayerConfigResponse.getAdDataRefreshToken();
                            wh.p.f(adDataRefreshToken4, "response.adDataRefreshToken");
                            dsl_create.setAdDataRefreshToken(adDataRefreshToken4);
                            if (adPlayerConfigResponse.hasError()) {
                                ErrorOuterClass.Error error4 = adPlayerConfigResponse.getError();
                                wh.p.f(error4, "response.error");
                                dsl_create.setError(error4);
                            }
                            adData = adPlayerConfigResponse.getAdData();
                            wh.p.f(adData, "response.adData");
                            if (ByteStringsKt.isNotEmpty(adData)) {
                                ByteString adData9 = adPlayerConfigResponse.getAdData();
                                wh.p.f(adData9, "response.adData");
                                dsl_create.setAdData(adData9);
                                dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                            }
                            adResponse = dsl_create._build();
                            AdResponseOuterClass.AdResponse adResponse13 = adResponse;
                            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType19 = diagnosticAdType3;
                            HandleGatewayAdResponse handleGatewayAdResponse12 = AndroidLoad.this.handleGatewayAdResponse;
                            UnityAdsLoadOptions unityAdsLoadOptions12 = this.$loadOptions;
                            ByteString byteString14 = this.$opportunityId;
                            wh.p.f(adResponse13, "response");
                            Context context12 = this.$context;
                            String str17 = this.$placement;
                            if (i3 != 0) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 5;
                            objInvoke3 = handleGatewayAdResponse12.invoke(unityAdsLoadOptions12, byteString14, adResponse13, context12, str17, diagnosticAdType19, z2, this);
                            if (objInvoke3 == objF) {
                                return objF;
                            }
                            loadResult = (LoadResult) objInvoke3;
                            if (loadResult instanceof LoadResult.Success) {
                                AdObject ad7 = AndroidLoad.this.adRepository.getAd(this.$opportunityId);
                                if (ad7 == null) {
                                }
                            }
                            if (loadResult instanceof LoadResult.Failure) {
                                return loadResult;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                    } catch (Throwable th18) {
                        th2 = th18;
                        j2 = jB2;
                        diagnosticAdType4 = diagnosticAdType;
                    }
                } else if (i4 == 4) {
                    j3 = this.J$0;
                    i3 = this.I$0;
                    adObject4 = (AdObject) this.L$1;
                    diagnosticAdType3 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) this.L$0;
                    try {
                        kotlin.c.b(obj);
                        objRequest$default2 = obj;
                        z = true;
                        str3 = "native_load_config_success_time";
                        try {
                            obj5 = Result.constructor-impl((UniversalResponseOuterClass.UniversalResponse) objRequest$default2);
                        } catch (Throwable th19) {
                            th2 = th19;
                            Result.a aVar17 = Result.Companion;
                            obj5 = Result.constructor-impl(kotlin.c.a(th2));
                        }
                    } catch (Throwable th20) {
                        th2 = th20;
                        z = true;
                        str3 = "native_load_config_success_time";
                        Result.a aVar18 = Result.Companion;
                        obj5 = Result.constructor-impl(kotlin.c.a(th2));
                        AdObject adObject19 = adObject4;
                        l lVar13 = new l(Result.box-impl(obj5), j.a.e(j3), null);
                        AndroidLoad androidLoad15 = AndroidLoad.this;
                        obj6 = ((Result) lVar13.a()).unbox-impl();
                        long jB15 = lVar13.b();
                        SendDiagnosticEvent sendDiagnosticEvent13 = androidLoad15.sendDiagnosticEvent;
                        if (Result.isSuccess-impl(obj6)) {
                            str2 = str3;
                        } else {
                            str2 = "native_load_config_failure_time";
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent13, str2, oh.a.b(b.F(jB15, DurationUnit.MILLISECONDS)), null, null, adObject19, null, 44, null);
                        Object obj19 = ((Result) lVar13.c()).unbox-impl();
                        kotlin.c.b(obj19);
                        universalResponse = (UniversalResponseOuterClass.UniversalResponse) obj19;
                        if (universalResponse.hasError()) {
                            return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "Internal error", null, "gateway", universalResponse.getError().getErrorText(), false, 36, null);
                        }
                        adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                        HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup5 = this.$headerBiddingAdMarkup;
                        AdResponseKt.Dsl.Companion companion5 = AdResponseKt.Dsl.Companion;
                        AdResponseOuterClass.AdResponse.Builder builderNewBuilder5 = AdResponseOuterClass.AdResponse.newBuilder();
                        wh.p.f(builderNewBuilder5, "newBuilder()");
                        dsl_create = companion5._create(builderNewBuilder5);
                        ByteString adData10 = headerBiddingAdMarkup5.getAdData();
                        wh.p.f(adData10, "headerBiddingAdMarkup.adData");
                        dsl_create.setAdData(adData10);
                        dsl_create.setAdDataVersion(headerBiddingAdMarkup5.getAdDataVersion());
                        ByteString trackingToken5 = adPlayerConfigResponse.getTrackingToken();
                        wh.p.f(trackingToken5, "response.trackingToken");
                        dsl_create.setTrackingToken(trackingToken5);
                        ByteString impressionConfiguration5 = adPlayerConfigResponse.getImpressionConfiguration();
                        wh.p.f(impressionConfiguration5, "response.impressionConfiguration");
                        dsl_create.setImpressionConfiguration(impressionConfiguration5);
                        dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                        WebviewConfiguration.WebViewConfiguration webviewConfiguration5 = adPlayerConfigResponse.getWebviewConfiguration();
                        wh.p.f(webviewConfiguration5, "response.webviewConfiguration");
                        dsl_create.setWebviewConfiguration(webviewConfiguration5);
                        ByteString adDataRefreshToken5 = adPlayerConfigResponse.getAdDataRefreshToken();
                        wh.p.f(adDataRefreshToken5, "response.adDataRefreshToken");
                        dsl_create.setAdDataRefreshToken(adDataRefreshToken5);
                        if (adPlayerConfigResponse.hasError()) {
                            ErrorOuterClass.Error error5 = adPlayerConfigResponse.getError();
                            wh.p.f(error5, "response.error");
                            dsl_create.setError(error5);
                        }
                        adData = adPlayerConfigResponse.getAdData();
                        wh.p.f(adData, "response.adData");
                        if (ByteStringsKt.isNotEmpty(adData)) {
                            ByteString adData11 = adPlayerConfigResponse.getAdData();
                            wh.p.f(adData11, "response.adData");
                            dsl_create.setAdData(adData11);
                            dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                        }
                        adResponse = dsl_create._build();
                        AdResponseOuterClass.AdResponse adResponse14 = adResponse;
                        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType110 = diagnosticAdType3;
                        HandleGatewayAdResponse handleGatewayAdResponse13 = AndroidLoad.this.handleGatewayAdResponse;
                        UnityAdsLoadOptions unityAdsLoadOptions13 = this.$loadOptions;
                        ByteString byteString15 = this.$opportunityId;
                        wh.p.f(adResponse14, "response");
                        Context context13 = this.$context;
                        String str18 = this.$placement;
                        if (i3 != 0) {
                            z2 = z;
                        } else {
                            z2 = false;
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 5;
                        objInvoke3 = handleGatewayAdResponse13.invoke(unityAdsLoadOptions13, byteString15, adResponse14, context13, str18, diagnosticAdType110, z2, this);
                        if (objInvoke3 == objF) {
                            return objF;
                        }
                        loadResult = (LoadResult) objInvoke3;
                        if (loadResult instanceof LoadResult.Success) {
                            AdObject ad8 = AndroidLoad.this.adRepository.getAd(this.$opportunityId);
                            return ad8 == null ? new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, false, 52, null) : new LoadResult.Success(ad8);
                        }
                        if (loadResult instanceof LoadResult.Failure) {
                            return loadResult;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    AdObject adObject110 = adObject4;
                    l lVar14 = new l(Result.box-impl(obj5), j.a.e(j3), null);
                    AndroidLoad androidLoad16 = AndroidLoad.this;
                    obj6 = ((Result) lVar14.a()).unbox-impl();
                    long jB16 = lVar14.b();
                    SendDiagnosticEvent sendDiagnosticEvent14 = androidLoad16.sendDiagnosticEvent;
                    if (Result.isSuccess-impl(obj6)) {
                        str2 = str3;
                    } else {
                        str2 = "native_load_config_failure_time";
                    }
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent14, str2, oh.a.b(b.F(jB16, DurationUnit.MILLISECONDS)), null, null, adObject110, null, 44, null);
                    Object obj110 = ((Result) lVar14.c()).unbox-impl();
                    kotlin.c.b(obj110);
                    universalResponse = (UniversalResponseOuterClass.UniversalResponse) obj110;
                    if (universalResponse.hasError()) {
                        return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "Internal error", null, "gateway", universalResponse.getError().getErrorText(), false, 36, null);
                    }
                    adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                    HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup6 = this.$headerBiddingAdMarkup;
                    AdResponseKt.Dsl.Companion companion6 = AdResponseKt.Dsl.Companion;
                    AdResponseOuterClass.AdResponse.Builder builderNewBuilder6 = AdResponseOuterClass.AdResponse.newBuilder();
                    wh.p.f(builderNewBuilder6, "newBuilder()");
                    dsl_create = companion6._create(builderNewBuilder6);
                    ByteString adData12 = headerBiddingAdMarkup6.getAdData();
                    wh.p.f(adData12, "headerBiddingAdMarkup.adData");
                    dsl_create.setAdData(adData12);
                    dsl_create.setAdDataVersion(headerBiddingAdMarkup6.getAdDataVersion());
                    ByteString trackingToken6 = adPlayerConfigResponse.getTrackingToken();
                    wh.p.f(trackingToken6, "response.trackingToken");
                    dsl_create.setTrackingToken(trackingToken6);
                    ByteString impressionConfiguration6 = adPlayerConfigResponse.getImpressionConfiguration();
                    wh.p.f(impressionConfiguration6, "response.impressionConfiguration");
                    dsl_create.setImpressionConfiguration(impressionConfiguration6);
                    dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                    WebviewConfiguration.WebViewConfiguration webviewConfiguration6 = adPlayerConfigResponse.getWebviewConfiguration();
                    wh.p.f(webviewConfiguration6, "response.webviewConfiguration");
                    dsl_create.setWebviewConfiguration(webviewConfiguration6);
                    ByteString adDataRefreshToken6 = adPlayerConfigResponse.getAdDataRefreshToken();
                    wh.p.f(adDataRefreshToken6, "response.adDataRefreshToken");
                    dsl_create.setAdDataRefreshToken(adDataRefreshToken6);
                    if (adPlayerConfigResponse.hasError()) {
                        ErrorOuterClass.Error error6 = adPlayerConfigResponse.getError();
                        wh.p.f(error6, "response.error");
                        dsl_create.setError(error6);
                    }
                    adData = adPlayerConfigResponse.getAdData();
                    wh.p.f(adData, "response.adData");
                    if (ByteStringsKt.isNotEmpty(adData)) {
                        ByteString adData13 = adPlayerConfigResponse.getAdData();
                        wh.p.f(adData13, "response.adData");
                        dsl_create.setAdData(adData13);
                        dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                    }
                    adResponse = dsl_create._build();
                    AdResponseOuterClass.AdResponse adResponse15 = adResponse;
                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType111 = diagnosticAdType3;
                    HandleGatewayAdResponse handleGatewayAdResponse14 = AndroidLoad.this.handleGatewayAdResponse;
                    UnityAdsLoadOptions unityAdsLoadOptions14 = this.$loadOptions;
                    ByteString byteString16 = this.$opportunityId;
                    wh.p.f(adResponse15, "response");
                    Context context14 = this.$context;
                    String str19 = this.$placement;
                    if (i3 != 0) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 5;
                    objInvoke3 = handleGatewayAdResponse14.invoke(unityAdsLoadOptions14, byteString16, adResponse15, context14, str19, diagnosticAdType111, z2, this);
                    if (objInvoke3 == objF) {
                        return objF;
                    }
                } else {
                    if (i4 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.c.b(obj);
                    objInvoke3 = obj;
                }
                loadResult = (LoadResult) objInvoke3;
                if (loadResult instanceof LoadResult.Success) {
                    AdObject ad9 = AndroidLoad.this.adRepository.getAd(this.$opportunityId);
                    if (ad9 == null) {
                    }
                }
                if (loadResult instanceof LoadResult.Failure) {
                    return loadResult;
                }
                throw new NoWhenBranchMatchedException();
            } catch (UnityAdsNetworkException e) {
                return AndroidLoad.this.handleGatewayException(e);
            }
        }
    }

    @Override // com.unity3d.ads.core.domain.Load
    public Object invoke(Context context, String str, ByteString byteString, HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup, AdRequestOuterClass.BannerSize bannerSize, UnityAdsLoadOptions unityAdsLoadOptions, c<? super LoadResult> cVar) {
        return h.g(this.defaultDispatcher, new AnonymousClass2(bannerSize, headerBiddingAdMarkup, byteString, str, unityAdsLoadOptions, context, null), cVar);
    }

    public AndroidLoad(CoroutineDispatcher coroutineDispatcher, GetAdRequest getAdRequest, GetAdPlayerConfigRequest getAdPlayerConfigRequest, GetRequestPolicy getRequestPolicy, HandleGatewayAdResponse handleGatewayAdResponse, SessionRepository sessionRepository, GatewayClient gatewayClient, AdRepository adRepository, SendDiagnosticEvent sendDiagnosticEvent) {
        wh.p.g(coroutineDispatcher, "defaultDispatcher");
        wh.p.g(getAdRequest, "getAdRequest");
        wh.p.g(getAdPlayerConfigRequest, "getAdPlayerConfigRequest");
        wh.p.g(getRequestPolicy, "getRequestPolicy");
        wh.p.g(handleGatewayAdResponse, "handleGatewayAdResponse");
        wh.p.g(sessionRepository, "sessionRepository");
        wh.p.g(gatewayClient, "gatewayClient");
        wh.p.g(adRepository, "adRepository");
        wh.p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.defaultDispatcher = coroutineDispatcher;
        this.getAdRequest = getAdRequest;
        this.getAdPlayerConfigRequest = getAdPlayerConfigRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.handleGatewayAdResponse = handleGatewayAdResponse;
        this.sessionRepository = sessionRepository;
        this.gatewayClient = gatewayClient;
        this.adRepository = adRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdObject getTmpAdObject(ByteString byteString, String str, boolean z, DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType, UnityAdsLoadOptions unityAdsLoadOptions) {
        ByteString byteString2 = ByteString.EMPTY;
        wh.p.f(byteString2, "EMPTY");
        return new AdObject(byteString, str, byteString2, false, null, null, null, false, null, null, null, unityAdsLoadOptions, z, diagnosticAdType, null, null, 50680, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LoadResult.Failure handleGatewayException(UnityAdsNetworkException unityAdsNetworkException) {
        String message;
        boolean z = unityAdsNetworkException instanceof NetworkTimeoutException;
        UnityAds.UnityAdsLoadError unityAdsLoadError = z ? UnityAds.UnityAdsLoadError.TIMEOUT : UnityAds.UnityAdsLoadError.INTERNAL_ERROR;
        if (z) {
            message = LoadResult.MSG_TIMEOUT;
        } else {
            message = unityAdsNetworkException instanceof GatewayException ? unityAdsNetworkException.getMessage() : "[UnityAds] Internal communication failure";
        }
        return new LoadResult.Failure(unityAdsLoadError, message, unityAdsNetworkException, z ? "timeout" : "gateway", unityAdsNetworkException.getMessage(), false, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void incrementLoadRequestAdmCount(boolean z) {
        if (z) {
            this.sessionRepository.incrementBannerLoadRequestAdmCount();
        } else {
            this.sessionRepository.incrementLoadRequestAdmCount();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void incrementLoadRequestCount(boolean z) {
        if (z) {
            this.sessionRepository.incrementBannerLoadRequestCount();
        } else {
            this.sessionRepository.incrementLoadRequestCount();
        }
    }
}
