package com.unity3d.ads.core.domain;

import android.content.Context;
import android.util.Base64;
import com.google.protobuf.ByteString;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.AdPlayerScope;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.Invocation;
import com.unity3d.ads.adplayer.WebViewBridge;
import com.unity3d.ads.adplayer.model.LoadEvent;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.model.WebViewConfiguration;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.services.core.properties.SdkProperties;
import fi.b0;
import fi.y;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.AllowedPiiOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.OperativeEventErrorDataKt;
import gatewayprotocol.v1.OperativeEventRequestOuterClass;
import gi.b;
import gi.j;
import hi.h;
import hi.i0;
import hi.z1;
import ih.s;
import io.bidmachine.media3.extractor.ts.TsExtractor;
import java.net.URI;
import java.util.List;
import java.util.concurrent.CancellationException;
import ki.l;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref;
import kotlin.time.DurationUnit;
import mh.c;
import oh.d;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class AndroidHandleGatewayAdResponse implements HandleGatewayAdResponse {
    private final AdPlayerScope adPlayerScope;
    private final AdRepository adRepository;
    private final CacheWebViewAssets cacheWebViewAssets;
    private final CampaignRepository campaignRepository;
    private final DeviceInfoRepository deviceInfoRepository;
    private final GetAdPlayer getAdPlayer;
    private final HandleInvocationsFromAdViewer getHandleInvocationsFromAdViewer;
    private final GetLatestWebViewConfiguration getLatestWebViewConfiguration;
    private final GetOperativeEventApi getOperativeEventApi;
    private final GetWebViewBridgeUseCase getWebViewBridge;
    private final AndroidGetWebViewContainerUseCase getWebViewContainerUseCase;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$cleanup$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
    @d(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse", f = "AndroidHandleGatewayAdResponse.kt", l = {236, 242}, m = "cleanup")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidHandleGatewayAdResponse.this.cleanup(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
    @d(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse", f = "AndroidHandleGatewayAdResponse.kt", l = {97, 114, 145, TsExtractor.TS_PACKET_SIZE, 192, 218}, m = "invoke")
    public static final class C00101 extends ContinuationImpl {
        public long J$0;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public Object L$5;
        public Object L$6;
        public Object L$7;
        public Object L$8;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public C00101(c<? super C00101> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidHandleGatewayAdResponse.this.invoke(null, null, null, null, null, null, false, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016 */
    public final Object cleanup(Throwable th, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, AdPlayer adPlayer, c<? super s> cVar) {
        AnonymousClass1 anonymousClass1;
        String message;
        AdPlayer adPlayer2;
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
        Object obj = anonymousClass1.result;
        Object objF = nh.a.f();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                AdPlayer adPlayer3 = (AdPlayer) anonymousClass1.L$0;
                kotlin.c.b(obj);
                adPlayer2 = adPlayer3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
            }
            return s.a;
        }
        kotlin.c.b(obj);
        OperativeEventErrorDataKt.Dsl.Companion companion = OperativeEventErrorDataKt.Dsl.Companion;
        OperativeEventRequestOuterClass.OperativeEventErrorData.Builder builderNewBuilder = OperativeEventRequestOuterClass.OperativeEventErrorData.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        OperativeEventErrorDataKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setErrorType(OperativeEventRequestOuterClass.OperativeEventErrorType.OPERATIVE_EVENT_ERROR_TYPE_UNSPECIFIED);
        Throwable cause = th.getCause();
        if ((cause == null || (message = cause.getMessage()) == null) && (message = th.getMessage()) == null) {
            message = "";
        }
        dsl_create.setMessage(message);
        OperativeEventRequestOuterClass.OperativeEventErrorData operativeEventErrorData_build = dsl_create._build();
        GetOperativeEventApi getOperativeEventApi = this.getOperativeEventApi;
        OperativeEventRequestOuterClass.OperativeEventType operativeEventType = OperativeEventRequestOuterClass.OperativeEventType.OPERATIVE_EVENT_TYPE_LOAD_ERROR;
        ByteString trackingToken = adResponse.getTrackingToken();
        p.f(trackingToken, "response.trackingToken");
        ByteString byteString2 = operativeEventErrorData_build.toByteString();
        p.f(byteString2, "operativeEventErrorData.toByteString()");
        adPlayer2 = adPlayer;
        anonymousClass1.L$0 = adPlayer2;
        anonymousClass1.label = 1;
        if (GetOperativeEventApi.invoke$default(getOperativeEventApi, operativeEventType, byteString, trackingToken, byteString2, null, null, anonymousClass1, 48, null) == objF) {
            return objF;
        }
        if (adPlayer2 == null) {
            return s.a;
        }
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
        if (adPlayer2.destroy(anonymousClass1) == objF) {
            return objF;
        }
        return s.a;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0464 */
    /* JADX WARN: Code duplicated, block: B:104:0x0465 */
    /* JADX WARN: Code duplicated, block: B:107:0x046d */
    /* JADX WARN: Code duplicated, block: B:109:0x04bc */
    /* JADX WARN: Code duplicated, block: B:110:0x04bd */
    /* JADX WARN: Code duplicated, block: B:115:0x04e5 */
    /* JADX WARN: Code duplicated, block: B:117:0x0516 */
    /* JADX WARN: Code duplicated, block: B:121:0x051f */
    /* JADX WARN: Code duplicated, block: B:123:0x0522 */
    /* JADX WARN: Code duplicated, block: B:125:0x0528 */
    /* JADX WARN: Code duplicated, block: B:128:0x0532 */
    /* JADX WARN: Code duplicated, block: B:130:0x0535 */
    /* JADX WARN: Code duplicated, block: B:154:0x05a6 */
    /* JADX WARN: Code duplicated, block: B:155:0x05a7 */
    /* JADX WARN: Code duplicated, block: B:159:0x05af */
    /* JADX WARN: Code duplicated, block: B:187:? */
    /* JADX WARN: Code duplicated, block: B:60:0x01ea */
    /* JADX WARN: Code duplicated, block: B:61:0x01ed */
    /* JADX WARN: Code duplicated, block: B:64:0x0220 */
    /* JADX WARN: Code duplicated, block: B:65:0x0221 */
    /* JADX WARN: Code duplicated, block: B:68:0x022c */
    /* JADX WARN: Code duplicated, block: B:69:0x022e */
    /* JADX WARN: Code duplicated, block: B:71:0x0231 */
    /* JADX WARN: Code duplicated, block: B:73:0x0249 */
    /* JADX WARN: Code duplicated, block: B:75:0x025d */
    /* JADX WARN: Code duplicated, block: B:76:0x025e */
    /* JADX WARN: Code duplicated, block: B:78:0x0261 */
    /* JADX WARN: Code duplicated, block: B:82:0x0286 */
    /* JADX WARN: Code duplicated, block: B:86:0x02dc */
    /* JADX WARN: Code duplicated, block: B:87:0x02dd */
    /* JADX WARN: Code duplicated, block: B:96:0x0338 */
    /* JADX WARN: Code duplicated, block: B:97:0x033b */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v83 */
    /* JADX WARN: Type inference failed for: r11v11, types: [com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer] */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v3, types: [long] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r53v0 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v32, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r60v1, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r60v2, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v34 */
    public Object invoke(UnityAdsLoadOptions unityAdsLoadOptions, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, Context context, String str, DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType, boolean z, c<? super LoadResult> cVar) throws Throwable {
        C00101 c00101;
        ?? r5;
        Throwable th;
        ?? r0;
        AdObject adObject;
        ?? r6;
        AdResponseOuterClass.AdResponse adResponse2;
        ByteString byteString2;
        CancellationException e2;
        AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse;
        AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse2;
        UnityAdsLoadOptions unityAdsLoadOptions2;
        String str2;
        String str3;
        ?? r3;
        ?? r14;
        String str4;
        Object obj;
        UnityAdsLoadOptions unityAdsLoadOptions3;
        AdObject adObject2;
        String str5;
        ?? r4;
        Object obj2;
        String str6;
        AndroidWebViewContainer androidWebViewContainer;
        AdObject adObjectCopy$default;
        long jB;
        ?? r11;
        l<Invocation> onInvocation;
        ByteString adData;
        UnityAdsLoadOptions unityAdsLoadOptions4;
        boolean z2;
        boolean z3;
        String str7;
        long j;
        Object objD;
        UnityAdsLoadOptions unityAdsLoadOptions5;
        LoadEvent loadEvent;
        String objectId;
        boolean z4;
        JSONObject data;
        boolean z5;
        z1 z1Var;
        AnonymousClass4 anonymousClass4;
        LoadEvent loadEvent2;
        AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse3;
        AdResponseOuterClass.AdResponse adResponse3;
        ByteString byteString3;
        z1 z1Var2;
        AnonymousClass5 anonymousClass5;
        CancellationException cancellationException;
        Throwable cause;
        ByteString byteString4;
        AdResponseOuterClass.AdResponse adResponse4;
        String str8;
        boolean z6;
        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType2;
        Ref.ObjectRef objectRef;
        WebViewConfiguration webViewConfiguration;
        AdObject adObject3;
        boolean z7;
        CacheWebViewAssets cacheWebViewAssets;
        boolean z8;
        String configUrl;
        String query;
        String strEncodeToString;
        long jB2;
        AdObject adObject4;
        AdResponseOuterClass.AdResponse adResponse5;
        ByteString byteString5;
        ?? r8;
        int i;
        if (!(cVar instanceof C00101) || (r5 = (i = (c00101 = (C00101) cVar).label) & Integer.MIN_VALUE) == 0) {
            c00101 = new C00101(cVar);
        } else {
            c00101.label = i - Integer.MIN_VALUE;
        }
        Object objInvoke = c00101.result;
        Object objF = nh.a.f();
        ?? r7 = c00101.label;
        try {
            try {
                switch (r7) {
                    case 0:
                        kotlin.c.b(objInvoke);
                        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        try {
                            try {
                                if (adResponse.hasError()) {
                                    return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "[UnityAds] Internal communication failure", null, "gateway", adResponse.getError().getErrorText(), false, 36, null);
                                }
                                if (adResponse.getAdData().isEmpty()) {
                                    return new LoadResult.Failure(UnityAds.UnityAdsLoadError.NO_FILL, "[UnityAds] No fill", null, "no_fill", null, false, 52, null);
                                }
                                GetLatestWebViewConfiguration getLatestWebViewConfiguration = this.getLatestWebViewConfiguration;
                                String entryPoint = adResponse.getWebviewConfiguration().getEntryPoint();
                                Integer numC = oh.a.c(adResponse.getWebviewConfiguration().getVersion());
                                List additionalFilesList = adResponse.getWebviewConfiguration().getAdditionalFilesList();
                                String type = adResponse.getWebviewConfiguration().getType();
                                c00101.L$0 = this;
                                c00101.L$1 = unityAdsLoadOptions;
                                byteString4 = byteString;
                                try {
                                    c00101.L$2 = byteString4;
                                    adResponse4 = adResponse;
                                    try {
                                        c00101.L$3 = adResponse4;
                                        str8 = str;
                                        c00101.L$4 = str8;
                                        c00101.L$5 = diagnosticAdType;
                                        c00101.L$6 = objectRef2;
                                        z6 = z;
                                        c00101.Z$0 = z6;
                                        c00101.label = 1;
                                        Object objInvoke2 = getLatestWebViewConfiguration.invoke(entryPoint, numC, additionalFilesList, type, c00101);
                                        if (objInvoke2 == objF) {
                                            return objF;
                                        }
                                        diagnosticAdType2 = diagnosticAdType;
                                        objectRef = objectRef2;
                                        byteString2 = byteString4;
                                        adResponse2 = adResponse4;
                                        unityAdsLoadOptions2 = unityAdsLoadOptions;
                                        androidHandleGatewayAdResponse2 = this;
                                        objInvoke = objInvoke2;
                                        webViewConfiguration = (WebViewConfiguration) objInvoke;
                                        ByteString trackingToken = adResponse2.getTrackingToken();
                                        p.f(trackingToken, "trackingToken");
                                        if (z6) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        adObject3 = new AdObject(byteString2, str8, trackingToken, false, null, null, null, false, null, null, null, unityAdsLoadOptions2, z7, diagnosticAdType2, null, null, 51192, null);
                                        cacheWebViewAssets = androidHandleGatewayAdResponse2.cacheWebViewAssets;
                                        c00101.L$0 = androidHandleGatewayAdResponse2;
                                        c00101.L$1 = unityAdsLoadOptions2;
                                        c00101.L$2 = byteString2;
                                        c00101.L$3 = adResponse2;
                                        c00101.L$4 = str8;
                                        c00101.L$5 = objectRef;
                                        c00101.L$6 = webViewConfiguration;
                                        c00101.L$7 = adObject3;
                                        c00101.label = 2;
                                        if (cacheWebViewAssets.invoke(webViewConfiguration, c00101) == objF) {
                                            return objF;
                                        }
                                        str2 = str8;
                                        r5 = objectRef;
                                        if (webViewConfiguration.getEntryPoint().length() == 0) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (z8) {
                                            return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "[UnityAds] Internal communication failure", null, "no_webview_entry_point", null, false, 52, null);
                                        }
                                        configUrl = SdkProperties.getConfigUrl();
                                        p.f(configUrl, "it");
                                        if (!y.A(configUrl, ".html", false, 2, null)) {
                                            configUrl = null;
                                        }
                                        if (configUrl == null) {
                                            configUrl = webViewConfiguration.getEntryPoint();
                                        }
                                        try {
                                            URI uri = new URI(configUrl);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("?platform=android&mode=ad-viewer&webviewType=");
                                            sb.append(webViewConfiguration.getType());
                                            sb.append('&');
                                            query = uri.getQuery();
                                            if (query == null) {
                                                query = "";
                                            }
                                            sb.append(query);
                                            str3 = b0.d1(configUrl, "?", null, 2, null) + sb.toString();
                                            strEncodeToString = Base64.encodeToString(adResponse2.getImpressionConfiguration().toByteArray(), 2);
                                            jB2 = j.a.b();
                                            try {
                                                Result.a aVar = Result.Companion;
                                                AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase = androidHandleGatewayAdResponse2.getWebViewContainerUseCase;
                                                AdPlayerScope adPlayerScope = androidHandleGatewayAdResponse2.adPlayerScope;
                                                c00101.L$0 = androidHandleGatewayAdResponse2;
                                                c00101.L$1 = unityAdsLoadOptions2;
                                                c00101.L$2 = byteString2;
                                                c00101.L$3 = adResponse2;
                                                c00101.L$4 = str2;
                                                c00101.L$5 = r5;
                                                c00101.L$6 = adObject3;
                                                c00101.L$7 = str3;
                                                c00101.L$8 = strEncodeToString;
                                                c00101.J$0 = jB2;
                                                c00101.label = 3;
                                                objInvoke = androidGetWebViewContainerUseCase.invoke(adPlayerScope, c00101);
                                                if (objInvoke == objF) {
                                                    return objF;
                                                }
                                                AdResponseOuterClass.AdResponse adResponse6 = adResponse2;
                                                adObject4 = adObject3;
                                                ?? r53 = r5;
                                                r5 = strEncodeToString;
                                                r7 = jB2;
                                                adResponse5 = adResponse6;
                                                byteString5 = byteString2;
                                                r8 = r53;
                                                obj = Result.constructor-impl((AndroidWebViewContainer) objInvoke);
                                                str4 = str3;
                                                str5 = str2;
                                                androidHandleGatewayAdResponse = androidHandleGatewayAdResponse2;
                                                adObject2 = adObject4;
                                                adResponse2 = adResponse5;
                                                r14 = r5;
                                                r5 = r8;
                                                byteString2 = byteString5;
                                                unityAdsLoadOptions3 = unityAdsLoadOptions2;
                                                r4 = r7;
                                                try {
                                                    gi.l lVar = new gi.l(Result.box-impl(obj), j.a.e(r4), null);
                                                    obj2 = ((Result) lVar.a()).unbox-impl();
                                                    long jB3 = lVar.b();
                                                    SendDiagnosticEvent sendDiagnosticEvent = androidHandleGatewayAdResponse.sendDiagnosticEvent;
                                                    if (Result.isSuccess-impl(obj2)) {
                                                        str6 = "native_webview_success_time";
                                                    } else {
                                                        str6 = "native_webview_failure_time";
                                                    }
                                                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, str6, oh.a.b(b.F(jB3, DurationUnit.MILLISECONDS)), null, null, adObject2, null, 44, null);
                                                    Object obj3 = ((Result) lVar.c()).unbox-impl();
                                                    kotlin.c.b(obj3);
                                                    androidWebViewContainer = (AndroidWebViewContainer) obj3;
                                                    WebViewBridge webViewBridgeInvoke = androidHandleGatewayAdResponse.getWebViewBridge.invoke(androidWebViewContainer, androidHandleGatewayAdResponse.adPlayerScope);
                                                    AdPlayer adPlayerInvoke = androidHandleGatewayAdResponse.getAdPlayer.invoke(webViewBridgeInvoke, androidWebViewContainer, byteString2);
                                                    ((Ref.ObjectRef) r5).element = adPlayerInvoke;
                                                    adObjectCopy$default = AdObject.copy$default(adObject2, null, null, null, false, null, null, null, false, null, adPlayerInvoke, null, null, false, null, null, null, 65023, null);
                                                    ki.d.w(ki.d.z(androidHandleGatewayAdResponse.deviceInfoRepository.getAllowedPii(), new AnonymousClass2(r5, null)), ((AdPlayer) ((Ref.ObjectRef) r5).element).getScope());
                                                    jB = j.a.b();
                                                    SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, "native_load_started_ad_viewer", null, null, null, adObjectCopy$default, null, 46, null);
                                                    r11 = androidHandleGatewayAdResponse.getHandleInvocationsFromAdViewer;
                                                    onInvocation = webViewBridgeInvoke.getOnInvocation();
                                                    adData = adResponse2.getAdData();
                                                    p.f(adData, "response.adData");
                                                    unityAdsLoadOptions4 = unityAdsLoadOptions3;
                                                    try {
                                                        String base64$default = ProtobufExtensionsKt.toBase64$default(adData, false, 1, null);
                                                        ByteString adDataRefreshToken = adResponse2.getAdDataRefreshToken();
                                                        p.f(adDataRefreshToken, "response.adDataRefreshToken");
                                                        String str9 = str5;
                                                        String base64$default2 = ProtobufExtensionsKt.toBase64$default(adDataRefreshToken, false, 1, null);
                                                        p.f(r14, "base64ImpressionConfiguration");
                                                        z2 = false;
                                                        z3 = true;
                                                        ki.d.w(r11.invoke(onInvocation, base64$default, base64$default2, r14, adObjectCopy$default, androidHandleGatewayAdResponse.new AnonymousClass3(androidWebViewContainer, str4, adObject2, null)), ((AdPlayer) ((Ref.ObjectRef) r5).element).getScope());
                                                        ki.b onLoadEvent = ((AdPlayer) ((Ref.ObjectRef) r5).element).getOnLoadEvent();
                                                        c00101.L$0 = androidHandleGatewayAdResponse;
                                                        c00101.L$1 = unityAdsLoadOptions4;
                                                        c00101.L$2 = byteString2;
                                                        c00101.L$3 = adResponse2;
                                                        str7 = str9;
                                                        c00101.L$4 = str7;
                                                        c00101.L$5 = r5;
                                                        c00101.L$6 = adObjectCopy$default;
                                                        c00101.L$7 = null;
                                                        c00101.L$8 = null;
                                                        j = jB;
                                                        c00101.J$0 = j;
                                                        c00101.label = 4;
                                                        objD = ki.d.D(onLoadEvent, c00101);
                                                        objF = objF;
                                                        if (objD == objF) {
                                                            return objF;
                                                        }
                                                        unityAdsLoadOptions5 = unityAdsLoadOptions4;
                                                        objInvoke = objD;
                                                        r5 = r5;
                                                        try {
                                                            loadEvent = (LoadEvent) objInvoke;
                                                            if (!(loadEvent instanceof LoadEvent.Error)) {
                                                                SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, "native_create_ad_object_success_time", oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j))), null, null, adObjectCopy$default, null, 44, null);
                                                                androidHandleGatewayAdResponse.campaignRepository.setLoadTimestamp(byteString2);
                                                                androidHandleGatewayAdResponse.adRepository.addAd(byteString2, adObjectCopy$default);
                                                                objectId = unityAdsLoadOptions5.getObjectId();
                                                                if (objectId != null || b0.k0(objectId)) {
                                                                    z4 = z3;
                                                                } else {
                                                                    z4 = z2;
                                                                }
                                                                if (z4) {
                                                                    data = unityAdsLoadOptions5.getData();
                                                                    if (data != null || data.has("adMarkup")) {
                                                                        z5 = z2;
                                                                    } else {
                                                                        z5 = z3;
                                                                    }
                                                                    if (z5) {
                                                                        androidHandleGatewayAdResponse.adRepository.enqueueOpportunityForPlacement(str7, byteString2);
                                                                    }
                                                                }
                                                                return new LoadResult.Success(adObjectCopy$default);
                                                            }
                                                            SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, "native_create_ad_object_failure_time", oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j))), null, null, adObjectCopy$default, null, 44, null);
                                                            z1Var = z1.a;
                                                            anonymousClass4 = androidHandleGatewayAdResponse.new AnonymousClass4(loadEvent, byteString2, adResponse2, r5, null);
                                                            c00101.L$0 = androidHandleGatewayAdResponse;
                                                            c00101.L$1 = byteString2;
                                                            c00101.L$2 = adResponse2;
                                                            c00101.L$3 = r5;
                                                            c00101.L$4 = adObjectCopy$default;
                                                            c00101.L$5 = loadEvent;
                                                            c00101.L$6 = null;
                                                            c00101.label = 5;
                                                            if (h.g(z1Var, anonymousClass4, c00101) == objF) {
                                                                return objF;
                                                            }
                                                            loadEvent2 = loadEvent;
                                                            ByteString byteString6 = byteString2;
                                                            androidHandleGatewayAdResponse3 = androidHandleGatewayAdResponse;
                                                            adResponse3 = adResponse2;
                                                            byteString3 = byteString6;
                                                            r5 = r5;
                                                            try {
                                                                return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "Internal error", null, "adviewer", ((LoadEvent.Error) loadEvent2).getMessage(), adObjectCopy$default.isScarAd(), 4, null);
                                                            } catch (CancellationException e4) {
                                                                e2 = e4;
                                                                ByteString byteString7 = byteString3;
                                                                adResponse2 = adResponse3;
                                                                androidHandleGatewayAdResponse = androidHandleGatewayAdResponse3;
                                                                byteString2 = byteString7;
                                                                z1Var2 = z1.a;
                                                                anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e2, byteString2, adResponse2, r5, null);
                                                                c00101.L$0 = e2;
                                                                c00101.L$1 = null;
                                                                c00101.L$2 = null;
                                                                c00101.L$3 = null;
                                                                c00101.L$4 = null;
                                                                c00101.L$5 = null;
                                                                c00101.L$6 = null;
                                                                c00101.L$7 = null;
                                                                c00101.L$8 = null;
                                                                c00101.label = 6;
                                                                if (h.g(z1Var2, anonymousClass5, c00101) == objF) {
                                                                    return objF;
                                                                }
                                                                cancellationException = e2;
                                                                cause = cancellationException.getCause();
                                                                if (cause == null) {
                                                                    throw cancellationException;
                                                                }
                                                                throw cause;
                                                            }
                                                        } catch (CancellationException e6) {
                                                            e2 = e6;
                                                        }
                                                    } catch (CancellationException e7) {
                                                        e2 = e7;
                                                        objF = objF;
                                                    }
                                                } catch (CancellationException e9) {
                                                    e2 = e9;
                                                    objF = objF;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                adObject = adObject3;
                                                r0 = strEncodeToString;
                                                r3 = jB2;
                                                r6 = r5;
                                                Result.a aVar2 = Result.Companion;
                                                r14 = r0;
                                                str4 = str3;
                                                obj = Result.constructor-impl(kotlin.c.a(th));
                                                unityAdsLoadOptions3 = unityAdsLoadOptions2;
                                                androidHandleGatewayAdResponse = androidHandleGatewayAdResponse2;
                                                String str10 = str2;
                                                adObject2 = adObject;
                                                str5 = str10;
                                                r4 = r3;
                                                r5 = r6;
                                            }
                                        } catch (Throwable unused) {
                                            try {
                                                return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "[UnityAds] Internal communication failure", null, "invalid_url", configUrl, false, 36, null);
                                            } catch (CancellationException e10) {
                                                e2 = e10;
                                                androidHandleGatewayAdResponse = androidHandleGatewayAdResponse2;
                                                z1Var2 = z1.a;
                                                anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e2, byteString2, adResponse2, r5, null);
                                                c00101.L$0 = e2;
                                                c00101.L$1 = null;
                                                c00101.L$2 = null;
                                                c00101.L$3 = null;
                                                c00101.L$4 = null;
                                                c00101.L$5 = null;
                                                c00101.L$6 = null;
                                                c00101.L$7 = null;
                                                c00101.L$8 = null;
                                                c00101.label = 6;
                                                if (h.g(z1Var2, anonymousClass5, c00101) == objF) {
                                                    return objF;
                                                }
                                                cancellationException = e2;
                                                cause = cancellationException.getCause();
                                                if (cause == null) {
                                                    throw cancellationException;
                                                }
                                                throw cause;
                                            }
                                        }
                                    } catch (CancellationException e11) {
                                        e2 = e11;
                                        objF = objF;
                                        androidHandleGatewayAdResponse = this;
                                        r5 = objectRef2;
                                        byteString2 = byteString4;
                                        adResponse2 = adResponse4;
                                    }
                                } catch (CancellationException e12) {
                                    e2 = e12;
                                    adResponse4 = adResponse;
                                }
                            } catch (CancellationException e13) {
                                e2 = e13;
                                byteString2 = byteString;
                                adResponse2 = adResponse;
                                androidHandleGatewayAdResponse = this;
                                objF = objF;
                                r5 = objectRef2;
                            }
                        } catch (CancellationException e14) {
                            e2 = e14;
                            byteString4 = byteString;
                        }
                        adResponse4 = adResponse;
                        objF = objF;
                        androidHandleGatewayAdResponse = this;
                        r5 = objectRef2;
                        byteString2 = byteString4;
                        adResponse2 = adResponse4;
                        z1Var2 = z1.a;
                        anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e2, byteString2, adResponse2, r5, null);
                        c00101.L$0 = e2;
                        c00101.L$1 = null;
                        c00101.L$2 = null;
                        c00101.L$3 = null;
                        c00101.L$4 = null;
                        c00101.L$5 = null;
                        c00101.L$6 = null;
                        c00101.L$7 = null;
                        c00101.L$8 = null;
                        c00101.label = 6;
                        if (h.g(z1Var2, anonymousClass5, c00101) == objF) {
                            return objF;
                        }
                        cancellationException = e2;
                        cause = cancellationException.getCause();
                        if (cause == null) {
                            throw cancellationException;
                        }
                        throw cause;
                    case 1:
                        boolean z9 = c00101.Z$0;
                        Ref.ObjectRef objectRef3 = (Ref.ObjectRef) c00101.L$6;
                        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType3 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) c00101.L$5;
                        String str11 = (String) c00101.L$4;
                        adResponse2 = (AdResponseOuterClass.AdResponse) c00101.L$3;
                        byteString2 = (ByteString) c00101.L$2;
                        unityAdsLoadOptions2 = (UnityAdsLoadOptions) c00101.L$1;
                        androidHandleGatewayAdResponse2 = (AndroidHandleGatewayAdResponse) c00101.L$0;
                        kotlin.c.b(objInvoke);
                        z6 = z9;
                        diagnosticAdType2 = diagnosticAdType3;
                        str8 = str11;
                        objectRef = objectRef3;
                        webViewConfiguration = (WebViewConfiguration) objInvoke;
                        ByteString trackingToken2 = adResponse2.getTrackingToken();
                        p.f(trackingToken2, "trackingToken");
                        if (z6) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        adObject3 = new AdObject(byteString2, str8, trackingToken2, false, null, null, null, false, null, null, null, unityAdsLoadOptions2, z7, diagnosticAdType2, null, null, 51192, null);
                        cacheWebViewAssets = androidHandleGatewayAdResponse2.cacheWebViewAssets;
                        c00101.L$0 = androidHandleGatewayAdResponse2;
                        c00101.L$1 = unityAdsLoadOptions2;
                        c00101.L$2 = byteString2;
                        c00101.L$3 = adResponse2;
                        c00101.L$4 = str8;
                        c00101.L$5 = objectRef;
                        c00101.L$6 = webViewConfiguration;
                        c00101.L$7 = adObject3;
                        c00101.label = 2;
                        if (cacheWebViewAssets.invoke(webViewConfiguration, c00101) == objF) {
                            return objF;
                        }
                        str2 = str8;
                        r5 = objectRef;
                        if (webViewConfiguration.getEntryPoint().length() == 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "[UnityAds] Internal communication failure", null, "no_webview_entry_point", null, false, 52, null);
                        }
                        configUrl = SdkProperties.getConfigUrl();
                        p.f(configUrl, "it");
                        if (!y.A(configUrl, ".html", false, 2, null)) {
                            configUrl = null;
                        }
                        if (configUrl == null) {
                            configUrl = webViewConfiguration.getEntryPoint();
                        }
                        try {
                            URI uri2 = new URI(configUrl);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("?platform=android&mode=ad-viewer&webviewType=");
                            sb2.append(webViewConfiguration.getType());
                            sb2.append('&');
                            query = uri2.getQuery();
                            if (query == null) {
                                query = "";
                            }
                            sb2.append(query);
                            str3 = b0.d1(configUrl, "?", null, 2, null) + sb2.toString();
                            strEncodeToString = Base64.encodeToString(adResponse2.getImpressionConfiguration().toByteArray(), 2);
                            jB2 = j.a.b();
                            try {
                                Result.a aVar3 = Result.Companion;
                                AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase2 = androidHandleGatewayAdResponse2.getWebViewContainerUseCase;
                                AdPlayerScope adPlayerScope2 = androidHandleGatewayAdResponse2.adPlayerScope;
                                c00101.L$0 = androidHandleGatewayAdResponse2;
                                c00101.L$1 = unityAdsLoadOptions2;
                                c00101.L$2 = byteString2;
                                c00101.L$3 = adResponse2;
                                c00101.L$4 = str2;
                                c00101.L$5 = r5;
                                c00101.L$6 = adObject3;
                                c00101.L$7 = str3;
                                c00101.L$8 = strEncodeToString;
                                c00101.J$0 = jB2;
                                c00101.label = 3;
                                objInvoke = androidGetWebViewContainerUseCase2.invoke(adPlayerScope2, c00101);
                                if (objInvoke == objF) {
                                    return objF;
                                }
                                AdResponseOuterClass.AdResponse adResponse7 = adResponse2;
                                adObject4 = adObject3;
                                ?? r54 = r5;
                                r5 = strEncodeToString;
                                r7 = jB2;
                                adResponse5 = adResponse7;
                                byteString5 = byteString2;
                                r8 = r54;
                                obj = Result.constructor-impl((AndroidWebViewContainer) objInvoke);
                                str4 = str3;
                                str5 = str2;
                                androidHandleGatewayAdResponse = androidHandleGatewayAdResponse2;
                                adObject2 = adObject4;
                                adResponse2 = adResponse5;
                                r14 = r5;
                                r5 = r8;
                                byteString2 = byteString5;
                                unityAdsLoadOptions3 = unityAdsLoadOptions2;
                                r4 = r7;
                                try {
                                    gi.l lVar2 = new gi.l(Result.box-impl(obj), j.a.e(r4), null);
                                    obj2 = ((Result) lVar2.a()).unbox-impl();
                                    long jB4 = lVar2.b();
                                    SendDiagnosticEvent sendDiagnosticEvent2 = androidHandleGatewayAdResponse.sendDiagnosticEvent;
                                    if (Result.isSuccess-impl(obj2)) {
                                        str6 = "native_webview_success_time";
                                    } else {
                                        str6 = "native_webview_failure_time";
                                    }
                                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent2, str6, oh.a.b(b.F(jB4, DurationUnit.MILLISECONDS)), null, null, adObject2, null, 44, null);
                                    Object obj4 = ((Result) lVar2.c()).unbox-impl();
                                    kotlin.c.b(obj4);
                                    androidWebViewContainer = (AndroidWebViewContainer) obj4;
                                    WebViewBridge webViewBridgeInvoke2 = androidHandleGatewayAdResponse.getWebViewBridge.invoke(androidWebViewContainer, androidHandleGatewayAdResponse.adPlayerScope);
                                    AdPlayer adPlayerInvoke2 = androidHandleGatewayAdResponse.getAdPlayer.invoke(webViewBridgeInvoke2, androidWebViewContainer, byteString2);
                                    ((Ref.ObjectRef) r5).element = adPlayerInvoke2;
                                    adObjectCopy$default = AdObject.copy$default(adObject2, null, null, null, false, null, null, null, false, null, adPlayerInvoke2, null, null, false, null, null, null, 65023, null);
                                    ki.d.w(ki.d.z(androidHandleGatewayAdResponse.deviceInfoRepository.getAllowedPii(), new AnonymousClass2(r5, null)), ((AdPlayer) ((Ref.ObjectRef) r5).element).getScope());
                                    jB = j.a.b();
                                    SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, "native_load_started_ad_viewer", null, null, null, adObjectCopy$default, null, 46, null);
                                    r11 = androidHandleGatewayAdResponse.getHandleInvocationsFromAdViewer;
                                    onInvocation = webViewBridgeInvoke2.getOnInvocation();
                                    adData = adResponse2.getAdData();
                                    p.f(adData, "response.adData");
                                    unityAdsLoadOptions4 = unityAdsLoadOptions3;
                                    try {
                                        String base64$default3 = ProtobufExtensionsKt.toBase64$default(adData, false, 1, null);
                                        ByteString adDataRefreshToken2 = adResponse2.getAdDataRefreshToken();
                                        p.f(adDataRefreshToken2, "response.adDataRefreshToken");
                                        String str12 = str5;
                                        String base64$default4 = ProtobufExtensionsKt.toBase64$default(adDataRefreshToken2, false, 1, null);
                                        p.f(r14, "base64ImpressionConfiguration");
                                        z2 = false;
                                        z3 = true;
                                        ki.d.w(r11.invoke(onInvocation, base64$default3, base64$default4, r14, adObjectCopy$default, androidHandleGatewayAdResponse.new AnonymousClass3(androidWebViewContainer, str4, adObject2, null)), ((AdPlayer) ((Ref.ObjectRef) r5).element).getScope());
                                        ki.b onLoadEvent2 = ((AdPlayer) ((Ref.ObjectRef) r5).element).getOnLoadEvent();
                                        c00101.L$0 = androidHandleGatewayAdResponse;
                                        c00101.L$1 = unityAdsLoadOptions4;
                                        c00101.L$2 = byteString2;
                                        c00101.L$3 = adResponse2;
                                        str7 = str12;
                                        c00101.L$4 = str7;
                                        c00101.L$5 = r5;
                                        c00101.L$6 = adObjectCopy$default;
                                        c00101.L$7 = null;
                                        c00101.L$8 = null;
                                        j = jB;
                                        c00101.J$0 = j;
                                        c00101.label = 4;
                                        objD = ki.d.D(onLoadEvent2, c00101);
                                        objF = objF;
                                        if (objD == objF) {
                                            return objF;
                                        }
                                        unityAdsLoadOptions5 = unityAdsLoadOptions4;
                                        objInvoke = objD;
                                        r5 = r5;
                                        try {
                                            loadEvent = (LoadEvent) objInvoke;
                                            if (!(loadEvent instanceof LoadEvent.Error)) {
                                                SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, "native_create_ad_object_success_time", oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j))), null, null, adObjectCopy$default, null, 44, null);
                                                androidHandleGatewayAdResponse.campaignRepository.setLoadTimestamp(byteString2);
                                                androidHandleGatewayAdResponse.adRepository.addAd(byteString2, adObjectCopy$default);
                                                objectId = unityAdsLoadOptions5.getObjectId();
                                                if (objectId != null) {
                                                    z4 = z3;
                                                } else {
                                                    z4 = z3;
                                                }
                                                if (z4) {
                                                    data = unityAdsLoadOptions5.getData();
                                                    if (data != null) {
                                                        z5 = z2;
                                                    } else {
                                                        z5 = z2;
                                                    }
                                                    if (z5) {
                                                        androidHandleGatewayAdResponse.adRepository.enqueueOpportunityForPlacement(str7, byteString2);
                                                    }
                                                }
                                                return new LoadResult.Success(adObjectCopy$default);
                                            }
                                            SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, "native_create_ad_object_failure_time", oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j))), null, null, adObjectCopy$default, null, 44, null);
                                            z1Var = z1.a;
                                            anonymousClass4 = androidHandleGatewayAdResponse.new AnonymousClass4(loadEvent, byteString2, adResponse2, r5, null);
                                            c00101.L$0 = androidHandleGatewayAdResponse;
                                            c00101.L$1 = byteString2;
                                            c00101.L$2 = adResponse2;
                                            c00101.L$3 = r5;
                                            c00101.L$4 = adObjectCopy$default;
                                            c00101.L$5 = loadEvent;
                                            c00101.L$6 = null;
                                            c00101.label = 5;
                                            if (h.g(z1Var, anonymousClass4, c00101) == objF) {
                                                return objF;
                                            }
                                            loadEvent2 = loadEvent;
                                            ByteString byteString8 = byteString2;
                                            androidHandleGatewayAdResponse3 = androidHandleGatewayAdResponse;
                                            adResponse3 = adResponse2;
                                            byteString3 = byteString8;
                                            r5 = r5;
                                            try {
                                                return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "Internal error", null, "adviewer", ((LoadEvent.Error) loadEvent2).getMessage(), adObjectCopy$default.isScarAd(), 4, null);
                                            } catch (CancellationException e15) {
                                                e2 = e15;
                                                ByteString byteString9 = byteString3;
                                                adResponse2 = adResponse3;
                                                androidHandleGatewayAdResponse = androidHandleGatewayAdResponse3;
                                                byteString2 = byteString9;
                                                z1Var2 = z1.a;
                                                anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e2, byteString2, adResponse2, r5, null);
                                                c00101.L$0 = e2;
                                                c00101.L$1 = null;
                                                c00101.L$2 = null;
                                                c00101.L$3 = null;
                                                c00101.L$4 = null;
                                                c00101.L$5 = null;
                                                c00101.L$6 = null;
                                                c00101.L$7 = null;
                                                c00101.L$8 = null;
                                                c00101.label = 6;
                                                if (h.g(z1Var2, anonymousClass5, c00101) == objF) {
                                                    return objF;
                                                }
                                                cancellationException = e2;
                                                cause = cancellationException.getCause();
                                                if (cause == null) {
                                                    throw cancellationException;
                                                }
                                                throw cause;
                                            }
                                        } catch (CancellationException e16) {
                                            e2 = e16;
                                        }
                                    } catch (CancellationException e17) {
                                        e2 = e17;
                                        objF = objF;
                                    }
                                } catch (CancellationException e18) {
                                    e2 = e18;
                                    objF = objF;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                adObject = adObject3;
                                r0 = strEncodeToString;
                                r3 = jB2;
                                r6 = r5;
                                Result.a aVar4 = Result.Companion;
                                r14 = r0;
                                str4 = str3;
                                obj = Result.constructor-impl(kotlin.c.a(th));
                                unityAdsLoadOptions3 = unityAdsLoadOptions2;
                                androidHandleGatewayAdResponse = androidHandleGatewayAdResponse2;
                                String str13 = str2;
                                adObject2 = adObject;
                                str5 = str13;
                                r4 = r3;
                                r5 = r6;
                            }
                        } catch (Throwable unused2) {
                            try {
                                return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "[UnityAds] Internal communication failure", null, "invalid_url", configUrl, false, 36, null);
                            } catch (CancellationException e19) {
                                e2 = e19;
                                androidHandleGatewayAdResponse = androidHandleGatewayAdResponse2;
                                z1Var2 = z1.a;
                                anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e2, byteString2, adResponse2, r5, null);
                                c00101.L$0 = e2;
                                c00101.L$1 = null;
                                c00101.L$2 = null;
                                c00101.L$3 = null;
                                c00101.L$4 = null;
                                c00101.L$5 = null;
                                c00101.L$6 = null;
                                c00101.L$7 = null;
                                c00101.L$8 = null;
                                c00101.label = 6;
                                if (h.g(z1Var2, anonymousClass5, c00101) == objF) {
                                    return objF;
                                }
                                cancellationException = e2;
                                cause = cancellationException.getCause();
                                if (cause == null) {
                                    throw cancellationException;
                                }
                                throw cause;
                            }
                        }
                        break;
                    case 2:
                        adObject3 = (AdObject) c00101.L$7;
                        webViewConfiguration = (WebViewConfiguration) c00101.L$6;
                        Ref.ObjectRef objectRef4 = (Ref.ObjectRef) c00101.L$5;
                        String str14 = (String) c00101.L$4;
                        adResponse2 = (AdResponseOuterClass.AdResponse) c00101.L$3;
                        byteString2 = (ByteString) c00101.L$2;
                        unityAdsLoadOptions2 = (UnityAdsLoadOptions) c00101.L$1;
                        androidHandleGatewayAdResponse2 = (AndroidHandleGatewayAdResponse) c00101.L$0;
                        kotlin.c.b(objInvoke);
                        str2 = str14;
                        r5 = objectRef4;
                        if (webViewConfiguration.getEntryPoint().length() == 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "[UnityAds] Internal communication failure", null, "no_webview_entry_point", null, false, 52, null);
                        }
                        configUrl = SdkProperties.getConfigUrl();
                        p.f(configUrl, "it");
                        if (!y.A(configUrl, ".html", false, 2, null)) {
                            configUrl = null;
                        }
                        if (configUrl == null) {
                            configUrl = webViewConfiguration.getEntryPoint();
                        }
                        try {
                            URI uri3 = new URI(configUrl);
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("?platform=android&mode=ad-viewer&webviewType=");
                            sb3.append(webViewConfiguration.getType());
                            sb3.append('&');
                            query = uri3.getQuery();
                            if (query == null) {
                                query = "";
                            }
                            sb3.append(query);
                            str3 = b0.d1(configUrl, "?", null, 2, null) + sb3.toString();
                            strEncodeToString = Base64.encodeToString(adResponse2.getImpressionConfiguration().toByteArray(), 2);
                            jB2 = j.a.b();
                            try {
                                Result.a aVar5 = Result.Companion;
                                AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase3 = androidHandleGatewayAdResponse2.getWebViewContainerUseCase;
                                AdPlayerScope adPlayerScope3 = androidHandleGatewayAdResponse2.adPlayerScope;
                                c00101.L$0 = androidHandleGatewayAdResponse2;
                                c00101.L$1 = unityAdsLoadOptions2;
                                c00101.L$2 = byteString2;
                                c00101.L$3 = adResponse2;
                                c00101.L$4 = str2;
                                c00101.L$5 = r5;
                                c00101.L$6 = adObject3;
                                c00101.L$7 = str3;
                                c00101.L$8 = strEncodeToString;
                                c00101.J$0 = jB2;
                                c00101.label = 3;
                                objInvoke = androidGetWebViewContainerUseCase3.invoke(adPlayerScope3, c00101);
                                if (objInvoke == objF) {
                                    return objF;
                                }
                                AdResponseOuterClass.AdResponse adResponse8 = adResponse2;
                                adObject4 = adObject3;
                                ?? r55 = r5;
                                r5 = strEncodeToString;
                                r7 = jB2;
                                adResponse5 = adResponse8;
                                byteString5 = byteString2;
                                r8 = r55;
                                obj = Result.constructor-impl((AndroidWebViewContainer) objInvoke);
                                str4 = str3;
                                str5 = str2;
                                androidHandleGatewayAdResponse = androidHandleGatewayAdResponse2;
                                adObject2 = adObject4;
                                adResponse2 = adResponse5;
                                r14 = r5;
                                r5 = r8;
                                byteString2 = byteString5;
                                unityAdsLoadOptions3 = unityAdsLoadOptions2;
                                r4 = r7;
                                try {
                                    gi.l lVar3 = new gi.l(Result.box-impl(obj), j.a.e(r4), null);
                                    obj2 = ((Result) lVar3.a()).unbox-impl();
                                    long jB5 = lVar3.b();
                                    SendDiagnosticEvent sendDiagnosticEvent3 = androidHandleGatewayAdResponse.sendDiagnosticEvent;
                                    if (Result.isSuccess-impl(obj2)) {
                                        str6 = "native_webview_success_time";
                                    } else {
                                        str6 = "native_webview_failure_time";
                                    }
                                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent3, str6, oh.a.b(b.F(jB5, DurationUnit.MILLISECONDS)), null, null, adObject2, null, 44, null);
                                    Object obj5 = ((Result) lVar3.c()).unbox-impl();
                                    kotlin.c.b(obj5);
                                    androidWebViewContainer = (AndroidWebViewContainer) obj5;
                                    WebViewBridge webViewBridgeInvoke3 = androidHandleGatewayAdResponse.getWebViewBridge.invoke(androidWebViewContainer, androidHandleGatewayAdResponse.adPlayerScope);
                                    AdPlayer adPlayerInvoke3 = androidHandleGatewayAdResponse.getAdPlayer.invoke(webViewBridgeInvoke3, androidWebViewContainer, byteString2);
                                    ((Ref.ObjectRef) r5).element = adPlayerInvoke3;
                                    adObjectCopy$default = AdObject.copy$default(adObject2, null, null, null, false, null, null, null, false, null, adPlayerInvoke3, null, null, false, null, null, null, 65023, null);
                                    ki.d.w(ki.d.z(androidHandleGatewayAdResponse.deviceInfoRepository.getAllowedPii(), new AnonymousClass2(r5, null)), ((AdPlayer) ((Ref.ObjectRef) r5).element).getScope());
                                    jB = j.a.b();
                                    SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, "native_load_started_ad_viewer", null, null, null, adObjectCopy$default, null, 46, null);
                                    r11 = androidHandleGatewayAdResponse.getHandleInvocationsFromAdViewer;
                                    onInvocation = webViewBridgeInvoke3.getOnInvocation();
                                    adData = adResponse2.getAdData();
                                    p.f(adData, "response.adData");
                                    unityAdsLoadOptions4 = unityAdsLoadOptions3;
                                    try {
                                        String base64$default5 = ProtobufExtensionsKt.toBase64$default(adData, false, 1, null);
                                        ByteString adDataRefreshToken3 = adResponse2.getAdDataRefreshToken();
                                        p.f(adDataRefreshToken3, "response.adDataRefreshToken");
                                        String str15 = str5;
                                        String base64$default6 = ProtobufExtensionsKt.toBase64$default(adDataRefreshToken3, false, 1, null);
                                        p.f(r14, "base64ImpressionConfiguration");
                                        z2 = false;
                                        z3 = true;
                                        ki.d.w(r11.invoke(onInvocation, base64$default5, base64$default6, r14, adObjectCopy$default, androidHandleGatewayAdResponse.new AnonymousClass3(androidWebViewContainer, str4, adObject2, null)), ((AdPlayer) ((Ref.ObjectRef) r5).element).getScope());
                                        ki.b onLoadEvent3 = ((AdPlayer) ((Ref.ObjectRef) r5).element).getOnLoadEvent();
                                        c00101.L$0 = androidHandleGatewayAdResponse;
                                        c00101.L$1 = unityAdsLoadOptions4;
                                        c00101.L$2 = byteString2;
                                        c00101.L$3 = adResponse2;
                                        str7 = str15;
                                        c00101.L$4 = str7;
                                        c00101.L$5 = r5;
                                        c00101.L$6 = adObjectCopy$default;
                                        c00101.L$7 = null;
                                        c00101.L$8 = null;
                                        j = jB;
                                        c00101.J$0 = j;
                                        c00101.label = 4;
                                        objD = ki.d.D(onLoadEvent3, c00101);
                                        objF = objF;
                                        if (objD == objF) {
                                            return objF;
                                        }
                                        unityAdsLoadOptions5 = unityAdsLoadOptions4;
                                        objInvoke = objD;
                                        r5 = r5;
                                        try {
                                            loadEvent = (LoadEvent) objInvoke;
                                            if (!(loadEvent instanceof LoadEvent.Error)) {
                                                SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, "native_create_ad_object_success_time", oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j))), null, null, adObjectCopy$default, null, 44, null);
                                                androidHandleGatewayAdResponse.campaignRepository.setLoadTimestamp(byteString2);
                                                androidHandleGatewayAdResponse.adRepository.addAd(byteString2, adObjectCopy$default);
                                                objectId = unityAdsLoadOptions5.getObjectId();
                                                if (objectId != null) {
                                                    z4 = z3;
                                                } else {
                                                    z4 = z3;
                                                }
                                                if (z4) {
                                                    data = unityAdsLoadOptions5.getData();
                                                    if (data != null) {
                                                        z5 = z2;
                                                    } else {
                                                        z5 = z2;
                                                    }
                                                    if (z5) {
                                                        androidHandleGatewayAdResponse.adRepository.enqueueOpportunityForPlacement(str7, byteString2);
                                                    }
                                                }
                                                return new LoadResult.Success(adObjectCopy$default);
                                            }
                                            SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, "native_create_ad_object_failure_time", oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j))), null, null, adObjectCopy$default, null, 44, null);
                                            z1Var = z1.a;
                                            anonymousClass4 = androidHandleGatewayAdResponse.new AnonymousClass4(loadEvent, byteString2, adResponse2, r5, null);
                                            c00101.L$0 = androidHandleGatewayAdResponse;
                                            c00101.L$1 = byteString2;
                                            c00101.L$2 = adResponse2;
                                            c00101.L$3 = r5;
                                            c00101.L$4 = adObjectCopy$default;
                                            c00101.L$5 = loadEvent;
                                            c00101.L$6 = null;
                                            c00101.label = 5;
                                            if (h.g(z1Var, anonymousClass4, c00101) == objF) {
                                                return objF;
                                            }
                                            loadEvent2 = loadEvent;
                                            ByteString byteString10 = byteString2;
                                            androidHandleGatewayAdResponse3 = androidHandleGatewayAdResponse;
                                            adResponse3 = adResponse2;
                                            byteString3 = byteString10;
                                            r5 = r5;
                                            try {
                                                return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "Internal error", null, "adviewer", ((LoadEvent.Error) loadEvent2).getMessage(), adObjectCopy$default.isScarAd(), 4, null);
                                            } catch (CancellationException e110) {
                                                e2 = e110;
                                                ByteString byteString11 = byteString3;
                                                adResponse2 = adResponse3;
                                                androidHandleGatewayAdResponse = androidHandleGatewayAdResponse3;
                                                byteString2 = byteString11;
                                                z1Var2 = z1.a;
                                                anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e2, byteString2, adResponse2, r5, null);
                                                c00101.L$0 = e2;
                                                c00101.L$1 = null;
                                                c00101.L$2 = null;
                                                c00101.L$3 = null;
                                                c00101.L$4 = null;
                                                c00101.L$5 = null;
                                                c00101.L$6 = null;
                                                c00101.L$7 = null;
                                                c00101.L$8 = null;
                                                c00101.label = 6;
                                                if (h.g(z1Var2, anonymousClass5, c00101) == objF) {
                                                    return objF;
                                                }
                                                cancellationException = e2;
                                                cause = cancellationException.getCause();
                                                if (cause == null) {
                                                    throw cancellationException;
                                                }
                                                throw cause;
                                            }
                                        } catch (CancellationException e111) {
                                            e2 = e111;
                                        }
                                    } catch (CancellationException e112) {
                                        e2 = e112;
                                        objF = objF;
                                    }
                                } catch (CancellationException e113) {
                                    e2 = e113;
                                    objF = objF;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                adObject = adObject3;
                                r0 = strEncodeToString;
                                r3 = jB2;
                                r6 = r5;
                                Result.a aVar6 = Result.Companion;
                                r14 = r0;
                                str4 = str3;
                                obj = Result.constructor-impl(kotlin.c.a(th));
                                unityAdsLoadOptions3 = unityAdsLoadOptions2;
                                androidHandleGatewayAdResponse = androidHandleGatewayAdResponse2;
                                String str16 = str2;
                                adObject2 = adObject;
                                str5 = str16;
                                r4 = r3;
                                r5 = r6;
                            }
                        } catch (Throwable unused3) {
                            try {
                                return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "[UnityAds] Internal communication failure", null, "invalid_url", configUrl, false, 36, null);
                            } catch (CancellationException e114) {
                                e2 = e114;
                                androidHandleGatewayAdResponse = androidHandleGatewayAdResponse2;
                                z1Var2 = z1.a;
                                anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e2, byteString2, adResponse2, r5, null);
                                c00101.L$0 = e2;
                                c00101.L$1 = null;
                                c00101.L$2 = null;
                                c00101.L$3 = null;
                                c00101.L$4 = null;
                                c00101.L$5 = null;
                                c00101.L$6 = null;
                                c00101.L$7 = null;
                                c00101.L$8 = null;
                                c00101.label = 6;
                                if (h.g(z1Var2, anonymousClass5, c00101) == objF) {
                                    return objF;
                                }
                                cancellationException = e2;
                                cause = cancellationException.getCause();
                                if (cause == null) {
                                    throw cancellationException;
                                }
                                throw cause;
                            }
                        }
                        break;
                    case 3:
                        long j2 = c00101.J$0;
                        String str17 = (String) c00101.L$8;
                        str3 = (String) c00101.L$7;
                        adObject4 = (AdObject) c00101.L$6;
                        Ref.ObjectRef objectRef5 = (Ref.ObjectRef) c00101.L$5;
                        str2 = (String) c00101.L$4;
                        adResponse5 = (AdResponseOuterClass.AdResponse) c00101.L$3;
                        byteString5 = (ByteString) c00101.L$2;
                        unityAdsLoadOptions2 = (UnityAdsLoadOptions) c00101.L$1;
                        androidHandleGatewayAdResponse2 = (AndroidHandleGatewayAdResponse) c00101.L$0;
                        kotlin.c.b(objInvoke);
                        r7 = j2;
                        r5 = str17;
                        r8 = objectRef5;
                        obj = Result.constructor-impl((AndroidWebViewContainer) objInvoke);
                        str4 = str3;
                        str5 = str2;
                        androidHandleGatewayAdResponse = androidHandleGatewayAdResponse2;
                        adObject2 = adObject4;
                        adResponse2 = adResponse5;
                        r14 = r5;
                        r5 = r8;
                        byteString2 = byteString5;
                        unityAdsLoadOptions3 = unityAdsLoadOptions2;
                        r4 = r7;
                        try {
                            gi.l lVar4 = new gi.l(Result.box-impl(obj), j.a.e(r4), null);
                            obj2 = ((Result) lVar4.a()).unbox-impl();
                            long jB6 = lVar4.b();
                            SendDiagnosticEvent sendDiagnosticEvent4 = androidHandleGatewayAdResponse.sendDiagnosticEvent;
                            if (Result.isSuccess-impl(obj2)) {
                                str6 = "native_webview_success_time";
                            } else {
                                str6 = "native_webview_failure_time";
                            }
                            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent4, str6, oh.a.b(b.F(jB6, DurationUnit.MILLISECONDS)), null, null, adObject2, null, 44, null);
                            Object obj6 = ((Result) lVar4.c()).unbox-impl();
                            kotlin.c.b(obj6);
                            androidWebViewContainer = (AndroidWebViewContainer) obj6;
                            WebViewBridge webViewBridgeInvoke4 = androidHandleGatewayAdResponse.getWebViewBridge.invoke(androidWebViewContainer, androidHandleGatewayAdResponse.adPlayerScope);
                            AdPlayer adPlayerInvoke4 = androidHandleGatewayAdResponse.getAdPlayer.invoke(webViewBridgeInvoke4, androidWebViewContainer, byteString2);
                            ((Ref.ObjectRef) r5).element = adPlayerInvoke4;
                            adObjectCopy$default = AdObject.copy$default(adObject2, null, null, null, false, null, null, null, false, null, adPlayerInvoke4, null, null, false, null, null, null, 65023, null);
                            ki.d.w(ki.d.z(androidHandleGatewayAdResponse.deviceInfoRepository.getAllowedPii(), new AnonymousClass2(r5, null)), ((AdPlayer) ((Ref.ObjectRef) r5).element).getScope());
                            jB = j.a.b();
                            SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, "native_load_started_ad_viewer", null, null, null, adObjectCopy$default, null, 46, null);
                            r11 = androidHandleGatewayAdResponse.getHandleInvocationsFromAdViewer;
                            onInvocation = webViewBridgeInvoke4.getOnInvocation();
                            adData = adResponse2.getAdData();
                            p.f(adData, "response.adData");
                            unityAdsLoadOptions4 = unityAdsLoadOptions3;
                            try {
                                String base64$default7 = ProtobufExtensionsKt.toBase64$default(adData, false, 1, null);
                                ByteString adDataRefreshToken4 = adResponse2.getAdDataRefreshToken();
                                p.f(adDataRefreshToken4, "response.adDataRefreshToken");
                                String str18 = str5;
                                String base64$default8 = ProtobufExtensionsKt.toBase64$default(adDataRefreshToken4, false, 1, null);
                                p.f(r14, "base64ImpressionConfiguration");
                                z2 = false;
                                z3 = true;
                                ki.d.w(r11.invoke(onInvocation, base64$default7, base64$default8, r14, adObjectCopy$default, androidHandleGatewayAdResponse.new AnonymousClass3(androidWebViewContainer, str4, adObject2, null)), ((AdPlayer) ((Ref.ObjectRef) r5).element).getScope());
                                ki.b onLoadEvent4 = ((AdPlayer) ((Ref.ObjectRef) r5).element).getOnLoadEvent();
                                c00101.L$0 = androidHandleGatewayAdResponse;
                                c00101.L$1 = unityAdsLoadOptions4;
                                c00101.L$2 = byteString2;
                                c00101.L$3 = adResponse2;
                                str7 = str18;
                                c00101.L$4 = str7;
                                c00101.L$5 = r5;
                                c00101.L$6 = adObjectCopy$default;
                                c00101.L$7 = null;
                                c00101.L$8 = null;
                                j = jB;
                                c00101.J$0 = j;
                                c00101.label = 4;
                                objD = ki.d.D(onLoadEvent4, c00101);
                                objF = objF;
                                if (objD == objF) {
                                    return objF;
                                }
                                unityAdsLoadOptions5 = unityAdsLoadOptions4;
                                objInvoke = objD;
                                r5 = r5;
                                try {
                                    loadEvent = (LoadEvent) objInvoke;
                                    if (!(loadEvent instanceof LoadEvent.Error)) {
                                        SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, "native_create_ad_object_success_time", oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j))), null, null, adObjectCopy$default, null, 44, null);
                                        androidHandleGatewayAdResponse.campaignRepository.setLoadTimestamp(byteString2);
                                        androidHandleGatewayAdResponse.adRepository.addAd(byteString2, adObjectCopy$default);
                                        objectId = unityAdsLoadOptions5.getObjectId();
                                        if (objectId != null) {
                                            z4 = z3;
                                        } else {
                                            z4 = z3;
                                        }
                                        if (z4) {
                                            data = unityAdsLoadOptions5.getData();
                                            if (data != null) {
                                                z5 = z2;
                                            } else {
                                                z5 = z2;
                                            }
                                            if (z5) {
                                                androidHandleGatewayAdResponse.adRepository.enqueueOpportunityForPlacement(str7, byteString2);
                                            }
                                        }
                                        return new LoadResult.Success(adObjectCopy$default);
                                    }
                                    SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, "native_create_ad_object_failure_time", oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j))), null, null, adObjectCopy$default, null, 44, null);
                                    z1Var = z1.a;
                                    anonymousClass4 = androidHandleGatewayAdResponse.new AnonymousClass4(loadEvent, byteString2, adResponse2, r5, null);
                                    c00101.L$0 = androidHandleGatewayAdResponse;
                                    c00101.L$1 = byteString2;
                                    c00101.L$2 = adResponse2;
                                    c00101.L$3 = r5;
                                    c00101.L$4 = adObjectCopy$default;
                                    c00101.L$5 = loadEvent;
                                    c00101.L$6 = null;
                                    c00101.label = 5;
                                    if (h.g(z1Var, anonymousClass4, c00101) == objF) {
                                        return objF;
                                    }
                                    loadEvent2 = loadEvent;
                                    ByteString byteString12 = byteString2;
                                    androidHandleGatewayAdResponse3 = androidHandleGatewayAdResponse;
                                    adResponse3 = adResponse2;
                                    byteString3 = byteString12;
                                    r5 = r5;
                                    try {
                                        return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "Internal error", null, "adviewer", ((LoadEvent.Error) loadEvent2).getMessage(), adObjectCopy$default.isScarAd(), 4, null);
                                    } catch (CancellationException e115) {
                                        e2 = e115;
                                        ByteString byteString13 = byteString3;
                                        adResponse2 = adResponse3;
                                        androidHandleGatewayAdResponse = androidHandleGatewayAdResponse3;
                                        byteString2 = byteString13;
                                        z1Var2 = z1.a;
                                        anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e2, byteString2, adResponse2, r5, null);
                                        c00101.L$0 = e2;
                                        c00101.L$1 = null;
                                        c00101.L$2 = null;
                                        c00101.L$3 = null;
                                        c00101.L$4 = null;
                                        c00101.L$5 = null;
                                        c00101.L$6 = null;
                                        c00101.L$7 = null;
                                        c00101.L$8 = null;
                                        c00101.label = 6;
                                        if (h.g(z1Var2, anonymousClass5, c00101) == objF) {
                                            return objF;
                                        }
                                        cancellationException = e2;
                                        cause = cancellationException.getCause();
                                        if (cause == null) {
                                            throw cancellationException;
                                        }
                                        throw cause;
                                    }
                                } catch (CancellationException e116) {
                                    e2 = e116;
                                }
                            } catch (CancellationException e117) {
                                e2 = e117;
                                objF = objF;
                            }
                        } catch (CancellationException e118) {
                            e2 = e118;
                            objF = objF;
                        }
                        break;
                    case 4:
                        long j3 = c00101.J$0;
                        AdObject adObject5 = (AdObject) c00101.L$6;
                        Ref.ObjectRef objectRef6 = (Ref.ObjectRef) c00101.L$5;
                        String str19 = (String) c00101.L$4;
                        AdResponseOuterClass.AdResponse adResponse9 = (AdResponseOuterClass.AdResponse) c00101.L$3;
                        ByteString byteString14 = (ByteString) c00101.L$2;
                        unityAdsLoadOptions5 = (UnityAdsLoadOptions) c00101.L$1;
                        AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse4 = (AndroidHandleGatewayAdResponse) c00101.L$0;
                        try {
                            kotlin.c.b(objInvoke);
                            z3 = true;
                            j = j3;
                            adObjectCopy$default = adObject5;
                            r5 = objectRef6;
                            androidHandleGatewayAdResponse = androidHandleGatewayAdResponse4;
                            z2 = false;
                            objF = objF;
                            str7 = str19;
                            adResponse2 = adResponse9;
                            byteString2 = byteString14;
                            try {
                                loadEvent = (LoadEvent) objInvoke;
                                if (!(loadEvent instanceof LoadEvent.Error)) {
                                    SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, "native_create_ad_object_success_time", oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j))), null, null, adObjectCopy$default, null, 44, null);
                                    androidHandleGatewayAdResponse.campaignRepository.setLoadTimestamp(byteString2);
                                    androidHandleGatewayAdResponse.adRepository.addAd(byteString2, adObjectCopy$default);
                                    objectId = unityAdsLoadOptions5.getObjectId();
                                    if (objectId != null) {
                                        z4 = z3;
                                    } else {
                                        z4 = z3;
                                    }
                                    if (z4) {
                                        data = unityAdsLoadOptions5.getData();
                                        if (data != null) {
                                            z5 = z2;
                                        } else {
                                            z5 = z2;
                                        }
                                        if (z5) {
                                            androidHandleGatewayAdResponse.adRepository.enqueueOpportunityForPlacement(str7, byteString2);
                                        }
                                    }
                                    return new LoadResult.Success(adObjectCopy$default);
                                }
                                SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, "native_create_ad_object_failure_time", oh.a.b(TimeExtensionsKt.elapsedMillis(j.a.b(j))), null, null, adObjectCopy$default, null, 44, null);
                                z1Var = z1.a;
                                anonymousClass4 = androidHandleGatewayAdResponse.new AnonymousClass4(loadEvent, byteString2, adResponse2, r5, null);
                                c00101.L$0 = androidHandleGatewayAdResponse;
                                c00101.L$1 = byteString2;
                                c00101.L$2 = adResponse2;
                                c00101.L$3 = r5;
                                c00101.L$4 = adObjectCopy$default;
                                c00101.L$5 = loadEvent;
                                c00101.L$6 = null;
                                c00101.label = 5;
                                if (h.g(z1Var, anonymousClass4, c00101) == objF) {
                                    return objF;
                                }
                                loadEvent2 = loadEvent;
                                ByteString byteString15 = byteString2;
                                androidHandleGatewayAdResponse3 = androidHandleGatewayAdResponse;
                                adResponse3 = adResponse2;
                                byteString3 = byteString15;
                                r5 = r5;
                                try {
                                    return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "Internal error", null, "adviewer", ((LoadEvent.Error) loadEvent2).getMessage(), adObjectCopy$default.isScarAd(), 4, null);
                                } catch (CancellationException e119) {
                                    e2 = e119;
                                    ByteString byteString16 = byteString3;
                                    adResponse2 = adResponse3;
                                    androidHandleGatewayAdResponse = androidHandleGatewayAdResponse3;
                                    byteString2 = byteString16;
                                    z1Var2 = z1.a;
                                    anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e2, byteString2, adResponse2, r5, null);
                                    c00101.L$0 = e2;
                                    c00101.L$1 = null;
                                    c00101.L$2 = null;
                                    c00101.L$3 = null;
                                    c00101.L$4 = null;
                                    c00101.L$5 = null;
                                    c00101.L$6 = null;
                                    c00101.L$7 = null;
                                    c00101.L$8 = null;
                                    c00101.label = 6;
                                    if (h.g(z1Var2, anonymousClass5, c00101) == objF) {
                                        return objF;
                                    }
                                    cancellationException = e2;
                                    cause = cancellationException.getCause();
                                    if (cause == null) {
                                        throw cancellationException;
                                    }
                                    throw cause;
                                }
                            } catch (CancellationException e1110) {
                                e2 = e1110;
                            }
                        } catch (CancellationException e20) {
                            e2 = e20;
                            r5 = objectRef6;
                            adResponse2 = adResponse9;
                            byteString2 = byteString14;
                            androidHandleGatewayAdResponse = androidHandleGatewayAdResponse4;
                            objF = objF;
                        }
                        break;
                    case 5:
                        loadEvent2 = (LoadEvent) c00101.L$5;
                        adObjectCopy$default = (AdObject) c00101.L$4;
                        r5 = (Ref.ObjectRef) c00101.L$3;
                        adResponse3 = (AdResponseOuterClass.AdResponse) c00101.L$2;
                        byteString3 = (ByteString) c00101.L$1;
                        androidHandleGatewayAdResponse3 = (AndroidHandleGatewayAdResponse) c00101.L$0;
                        try {
                            kotlin.c.b(objInvoke);
                            objF = objF;
                            r5 = r5;
                            try {
                                return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "Internal error", null, "adviewer", ((LoadEvent.Error) loadEvent2).getMessage(), adObjectCopy$default.isScarAd(), 4, null);
                            } catch (CancellationException e1111) {
                                e2 = e1111;
                                ByteString byteString17 = byteString3;
                                adResponse2 = adResponse3;
                                androidHandleGatewayAdResponse = androidHandleGatewayAdResponse3;
                                byteString2 = byteString17;
                                z1Var2 = z1.a;
                                anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e2, byteString2, adResponse2, r5, null);
                                c00101.L$0 = e2;
                                c00101.L$1 = null;
                                c00101.L$2 = null;
                                c00101.L$3 = null;
                                c00101.L$4 = null;
                                c00101.L$5 = null;
                                c00101.L$6 = null;
                                c00101.L$7 = null;
                                c00101.L$8 = null;
                                c00101.label = 6;
                                if (h.g(z1Var2, anonymousClass5, c00101) == objF) {
                                    return objF;
                                }
                                cancellationException = e2;
                                cause = cancellationException.getCause();
                                if (cause == null) {
                                    throw cancellationException;
                                }
                                throw cause;
                            }
                        } catch (CancellationException e21) {
                            e2 = e21;
                            objF = objF;
                            ByteString byteString18 = byteString3;
                            adResponse2 = adResponse3;
                            androidHandleGatewayAdResponse = androidHandleGatewayAdResponse3;
                            byteString2 = byteString18;
                            z1Var2 = z1.a;
                            anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e2, byteString2, adResponse2, r5, null);
                            c00101.L$0 = e2;
                            c00101.L$1 = null;
                            c00101.L$2 = null;
                            c00101.L$3 = null;
                            c00101.L$4 = null;
                            c00101.L$5 = null;
                            c00101.L$6 = null;
                            c00101.L$7 = null;
                            c00101.L$8 = null;
                            c00101.label = 6;
                            if (h.g(z1Var2, anonymousClass5, c00101) == objF) {
                                return objF;
                            }
                            cancellationException = e2;
                            cause = cancellationException.getCause();
                            if (cause == null) {
                                throw cancellationException;
                            }
                            throw cause;
                        }
                    case 6:
                        cancellationException = (CancellationException) c00101.L$0;
                        kotlin.c.b(objInvoke);
                        cause = cancellationException.getCause();
                        if (cause == null) {
                            throw cancellationException;
                        }
                        throw cause;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (CancellationException e22) {
                e2 = e22;
            }
        } catch (Throwable th5) {
            th = th5;
            r0 = r5;
            adObject = adObject4;
            r6 = r8;
            adResponse2 = adResponse5;
            byteString2 = byteString5;
            r3 = r7;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
    @d(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$2", f = "AndroidHandleGatewayAdResponse.kt", l = {162}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements vh.p<AllowedPiiOuterClass.AllowedPii, c<? super s>, Object> {
        public final /* synthetic */ Ref.ObjectRef<AdPlayer> $adPlayer;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref.ObjectRef<AdPlayer> objectRef, c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$adPlayer = objectRef;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$adPlayer, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(AllowedPiiOuterClass.AllowedPii allowedPii, c<? super s> cVar) {
            return ((AnonymousClass2) create(allowedPii, cVar)).invokeSuspend(s.a);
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
                AllowedPiiOuterClass.AllowedPii allowedPii = (AllowedPiiOuterClass.AllowedPii) this.L$0;
                AdPlayer adPlayer = (AdPlayer) this.$adPlayer.element;
                byte[] byteArray = allowedPii.toByteArray();
                p.f(byteArray, "it.toByteArray()");
                this.label = 1;
                if (adPlayer.onAllowedPiiChange(byteArray, this) == objF) {
                    return objF;
                }
            }
            return s.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$3, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
    @d(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$3", f = "AndroidHandleGatewayAdResponse.kt", l = {176}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends SuspendLambda implements vh.l<c<? super s>, Object> {
        public final /* synthetic */ AdObject $tmpAdObject;
        public final /* synthetic */ String $webViewUrl;
        public final /* synthetic */ AndroidWebViewContainer $webviewContainer;
        public long J$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(AndroidWebViewContainer androidWebViewContainer, String str, AdObject adObject, c<? super AnonymousClass3> cVar) {
            super(1, cVar);
            this.$webviewContainer = androidWebViewContainer;
            this.$webViewUrl = str;
            this.$tmpAdObject = adObject;
        }

        public final c<s> create(c<?> cVar) {
            return AndroidHandleGatewayAdResponse.this.new AnonymousClass3(this.$webviewContainer, this.$webViewUrl, this.$tmpAdObject, cVar);
        }

        public final Object invoke(c<? super s> cVar) {
            return ((AnonymousClass3) create(cVar)).invokeSuspend(s.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v13 */
        /* JADX WARN: Type inference failed for: r0v14 */
        /* JADX WARN: Type inference failed for: r0v15 */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3, types: [long] */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r0v9 */
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            Object obj2;
            ?? r0;
            String str;
            ?? F = nh.a.f();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        long j = this.J$0;
                        kotlin.c.b(obj);
                        F = j;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    kotlin.c.b(obj);
                    AndroidWebViewContainer androidWebViewContainer = this.$webviewContainer;
                    String str2 = this.$webViewUrl;
                    long jB = j.a.b();
                    try {
                        Result.a aVar = Result.Companion;
                        this.J$0 = jB;
                        this.label = 1;
                        if (androidWebViewContainer.loadUrl(str2, this) == F) {
                            return F;
                        }
                        F = jB;
                    } catch (Throwable th2) {
                        th = th2;
                        F = jB;
                        Result.a aVar2 = Result.Companion;
                        obj2 = Result.constructor-impl(kotlin.c.a(th));
                        r0 = F;
                    }
                }
                obj2 = Result.constructor-impl(s.a);
                r0 = F;
            } catch (Throwable th3) {
                th = th3;
            }
            gi.l lVar = new gi.l(Result.box-impl(obj2), j.a.e(r0), null);
            AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse = AndroidHandleGatewayAdResponse.this;
            AdObject adObject = this.$tmpAdObject;
            Object obj3 = ((Result) lVar.a()).unbox-impl();
            long jB2 = lVar.b();
            SendDiagnosticEvent sendDiagnosticEvent = androidHandleGatewayAdResponse.sendDiagnosticEvent;
            if (Result.isSuccess-impl(obj3)) {
                str = "native_load_file_task_success_time";
            } else {
                str = "native_load_file_task_failure_time";
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, str, oh.a.b(b.F(jB2, DurationUnit.MILLISECONDS)), null, null, adObject, null, 44, null);
            kotlin.c.b(obj3);
            return s.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$4, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
    @d(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$4", f = "AndroidHandleGatewayAdResponse.kt", l = {193}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends SuspendLambda implements vh.p<i0, c<? super s>, Object> {
        public final /* synthetic */ Ref.ObjectRef<AdPlayer> $adPlayer;
        public final /* synthetic */ LoadEvent $loadEvent;
        public final /* synthetic */ ByteString $opportunityId;
        public final /* synthetic */ AdResponseOuterClass.AdResponse $response;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(LoadEvent loadEvent, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, Ref.ObjectRef<AdPlayer> objectRef, c<? super AnonymousClass4> cVar) {
            super(2, cVar);
            this.$loadEvent = loadEvent;
            this.$opportunityId = byteString;
            this.$response = adResponse;
            this.$adPlayer = objectRef;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidHandleGatewayAdResponse.this.new AnonymousClass4(this.$loadEvent, this.$opportunityId, this.$response, this.$adPlayer, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass4) create(i0Var, cVar)).invokeSuspend(s.a);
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
                AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse = AndroidHandleGatewayAdResponse.this;
                Error error = new Error(((LoadEvent.Error) this.$loadEvent).getMessage());
                ByteString byteString = this.$opportunityId;
                AdResponseOuterClass.AdResponse adResponse = this.$response;
                AdPlayer adPlayer = (AdPlayer) this.$adPlayer.element;
                this.label = 1;
                if (androidHandleGatewayAdResponse.cleanup(error, byteString, adResponse, adPlayer, this) == objF) {
                    return objF;
                }
            }
            return s.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$5, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
    @d(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$5", f = "AndroidHandleGatewayAdResponse.kt", l = {219}, m = "invokeSuspend")
    public static final class AnonymousClass5 extends SuspendLambda implements vh.p<i0, c<? super s>, Object> {
        public final /* synthetic */ Ref.ObjectRef<AdPlayer> $adPlayer;
        public final /* synthetic */ ByteString $opportunityId;
        public final /* synthetic */ AdResponseOuterClass.AdResponse $response;
        public final /* synthetic */ CancellationException $t;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(CancellationException cancellationException, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, Ref.ObjectRef<AdPlayer> objectRef, c<? super AnonymousClass5> cVar) {
            super(2, cVar);
            this.$t = cancellationException;
            this.$opportunityId = byteString;
            this.$response = adResponse;
            this.$adPlayer = objectRef;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return AndroidHandleGatewayAdResponse.this.new AnonymousClass5(this.$t, this.$opportunityId, this.$response, this.$adPlayer, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass5) create(i0Var, cVar)).invokeSuspend(s.a);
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
                AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse = AndroidHandleGatewayAdResponse.this;
                CancellationException cancellationException = this.$t;
                ByteString byteString = this.$opportunityId;
                AdResponseOuterClass.AdResponse adResponse = this.$response;
                AdPlayer adPlayer = (AdPlayer) this.$adPlayer.element;
                this.label = 1;
                if (androidHandleGatewayAdResponse.cleanup(cancellationException, byteString, adResponse, adPlayer, this) == objF) {
                    return objF;
                }
            }
            return s.a;
        }
    }

    public AndroidHandleGatewayAdResponse(AdRepository adRepository, AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase, GetWebViewBridgeUseCase getWebViewBridgeUseCase, DeviceInfoRepository deviceInfoRepository, HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, CampaignRepository campaignRepository, SendDiagnosticEvent sendDiagnosticEvent, GetOperativeEventApi getOperativeEventApi, GetLatestWebViewConfiguration getLatestWebViewConfiguration, AdPlayerScope adPlayerScope, GetAdPlayer getAdPlayer, CacheWebViewAssets cacheWebViewAssets) {
        p.g(adRepository, "adRepository");
        p.g(androidGetWebViewContainerUseCase, "getWebViewContainerUseCase");
        p.g(getWebViewBridgeUseCase, "getWebViewBridge");
        p.g(deviceInfoRepository, "deviceInfoRepository");
        p.g(handleInvocationsFromAdViewer, "getHandleInvocationsFromAdViewer");
        p.g(campaignRepository, "campaignRepository");
        p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        p.g(getOperativeEventApi, "getOperativeEventApi");
        p.g(getLatestWebViewConfiguration, "getLatestWebViewConfiguration");
        p.g(adPlayerScope, "adPlayerScope");
        p.g(getAdPlayer, "getAdPlayer");
        p.g(cacheWebViewAssets, "cacheWebViewAssets");
        this.adRepository = adRepository;
        this.getWebViewContainerUseCase = androidGetWebViewContainerUseCase;
        this.getWebViewBridge = getWebViewBridgeUseCase;
        this.deviceInfoRepository = deviceInfoRepository;
        this.getHandleInvocationsFromAdViewer = handleInvocationsFromAdViewer;
        this.campaignRepository = campaignRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getOperativeEventApi = getOperativeEventApi;
        this.getLatestWebViewConfiguration = getLatestWebViewConfiguration;
        this.adPlayerScope = adPlayerScope;
        this.getAdPlayer = getAdPlayer;
        this.cacheWebViewAssets = cacheWebViewAssets;
    }
}
