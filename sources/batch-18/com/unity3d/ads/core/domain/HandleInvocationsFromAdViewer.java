package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.ExposedFunction;
import com.unity3d.ads.adplayer.ExposedFunctionLocation;
import com.unity3d.ads.adplayer.Invocation;
import com.unity3d.ads.core.data.model.AdData;
import com.unity3d.ads.core.data.model.AdDataRefreshToken;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.ImpressionConfig;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.attribution.AndroidAttribution;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt;
import com.unity3d.ads.core.domain.offerwall.GetIsOfferwallAdReady;
import com.unity3d.ads.core.domain.offerwall.LoadOfferwallAd;
import com.unity3d.ads.core.domain.om.AndroidOmStartSession;
import com.unity3d.ads.core.domain.om.GetOmData;
import com.unity3d.ads.core.domain.om.IsOMActivated;
import com.unity3d.ads.core.domain.om.OmFinishSession;
import com.unity3d.ads.core.domain.om.OmImpressionOccurred;
import com.unity3d.ads.core.domain.scar.LoadScarAd;
import com.unity3d.services.core.di.IServiceComponent;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.network.model.RequestType;
import ih.s;
import java.util.Map;
import ki.b;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import oh.d;
import vh.l;
import vh.p;
import wh.i;

/* JADX INFO: compiled from: HandleInvocationsFromAdViewer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class HandleInvocationsFromAdViewer implements IServiceComponent {
    public static final Companion Companion = new Companion(null);
    public static final String KEY_AD_DATA = "adData";
    public static final String KEY_AD_DATA_REFRESH_TOKEN = "adDataRefreshToken";
    public static final String KEY_AD_STRING = "adString";
    public static final String KEY_AD_TYPE = "type";
    public static final String KEY_AD_UNIT_ID = "adUnitId";
    public static final String KEY_DOWNLOAD_PRIORITY = "priority";
    public static final String KEY_DOWNLOAD_URL = "url";
    public static final String KEY_IMPRESSION_CONFIG = "impressionConfig";
    public static final String KEY_IS_HEADER_BIDDING = "isHeaderBidding";
    public static final String KEY_LOAD_OPTIONS = "loadOptions";
    public static final String KEY_NATIVE_CONTEXT = "nativeContext";
    public static final String KEY_OMID = "openMeasurement";
    public static final String KEY_OMJS_SERVICE = "serviceFilePath";
    public static final String KEY_OMJS_SESSION = "sessionFilePath";
    public static final String KEY_OM_PARTNER = "partnerName";
    public static final String KEY_OM_PARTNER_VERSION = "partnerVersion";
    public static final String KEY_OM_VERSION = "version";
    public static final String KEY_PACKAGE_NAME = "packageName";
    public static final String KEY_PLACEMENT_ID = "placementId";
    public static final String KEY_PLACEMENT_NAME = "placementName";
    public static final String KEY_PRIVACY_UPDATE_CONTENT = "content";
    public static final String KEY_PRIVACY_UPDATE_VERSION = "version";
    public static final String KEY_QUERY_ID = "queryId";
    public static final String KEY_TRACKING_TOKEN = "trackingToken";
    public static final String KEY_VIDEO_LENGTH = "videoLength";

    /* JADX INFO: compiled from: HandleInvocationsFromAdViewer.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: HandleInvocationsFromAdViewer.kt */
    @d(c = "com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$2", f = "HandleInvocationsFromAdViewer.kt", l = {188}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<Invocation, c<? super s>, Object> {
        public final /* synthetic */ Map<String, vh.a<ExposedFunction>> $definition;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Map<String, ? extends vh.a<? extends ExposedFunction>> map, c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$definition = map;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$definition, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(Invocation invocation, c<? super s> cVar) {
            return ((AnonymousClass2) create(invocation, cVar)).invokeSuspend(s.a);
        }

        /* JADX INFO: renamed from: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: HandleInvocationsFromAdViewer.kt */
        @d(c = "com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$2$1", f = "HandleInvocationsFromAdViewer.kt", l = {188}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends SuspendLambda implements l<c<? super Object>, Object> {
            public final /* synthetic */ ExposedFunction $exposedFunction;
            public final /* synthetic */ Invocation $it;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ExposedFunction exposedFunction, Invocation invocation, c<? super AnonymousClass1> cVar) {
                super(1, cVar);
                this.$exposedFunction = exposedFunction;
                this.$it = invocation;
            }

            public final c<s> create(c<?> cVar) {
                return new AnonymousClass1(this.$exposedFunction, this.$it, cVar);
            }

            public final Object invoke(c<Object> cVar) {
                return ((AnonymousClass1) create(cVar)).invokeSuspend(s.a);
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
                    ExposedFunction exposedFunction = this.$exposedFunction;
                    Object[] parameters = this.$it.getParameters();
                    this.label = 1;
                    obj = exposedFunction.invoke(parameters, this);
                    if (obj == objF) {
                        return objF;
                    }
                }
                return obj;
            }
        }

        public final Object invokeSuspend(Object obj) {
            ExposedFunction exposedFunction;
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
                Invocation invocation = (Invocation) this.L$0;
                vh.a<ExposedFunction> aVar = this.$definition.get(invocation.getLocation());
                if (aVar != null && (exposedFunction = (ExposedFunction) aVar.invoke()) != null) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(exposedFunction, invocation, null);
                    this.label = 1;
                    if (invocation.handle(anonymousClass1, this) == objF) {
                        return objF;
                    }
                } else {
                    return s.a;
                }
            }
            return s.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: HandleInvocationsFromAdViewer.kt */
    @d(c = "com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$1", f = "HandleInvocationsFromAdViewer.kt", l = {184}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<ki.c<? super Invocation>, c<? super s>, Object> {
        public final /* synthetic */ l<c<? super s>, Object> $onSubscription;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(l<? super c<? super s>, ? extends Object> lVar, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$onSubscription = lVar;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new AnonymousClass1(this.$onSubscription, cVar);
        }

        public final Object invoke(ki.c<? super Invocation> cVar, c<? super s> cVar2) {
            return ((AnonymousClass1) create(cVar, cVar2)).invokeSuspend(s.a);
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
                l<c<? super s>, Object> lVar = this.$onSubscription;
                this.label = 1;
                if (lVar.invoke(this) == objF) {
                    return objF;
                }
            }
            return s.a;
        }
    }

    public final b<Invocation> invoke(ki.l<Invocation> lVar, String str, String str2, String str3, final AdObject adObject, l<? super c<? super s>, ? extends Object> lVar2) {
        wh.p.g(lVar, "onInvocations");
        wh.p.g(str, KEY_AD_DATA);
        wh.p.g(str2, KEY_AD_DATA_REFRESH_TOKEN);
        wh.p.g(str3, KEY_IMPRESSION_CONFIG);
        wh.p.g(adObject, "adObject");
        wh.p.g(lVar2, "onSubscription");
        final String str4 = AdData.constructor-impl(str);
        final String str5 = ImpressionConfig.constructor-impl(str3);
        final String str6 = AdDataRefreshToken.constructor-impl(str2);
        return ki.d.z(ki.d.B(lVar, new AnonymousClass1(lVar2, null)), new AnonymousClass2(kotlin.collections.a.k(new Pair[]{ih.i.a(ExposedFunctionLocation.GET_AD_CONTEXT, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m3invoke() {
                return CommonAdViewerExposedFunctionsKt.getAdContext-yLuu4LI((AndroidGetAdPlayerContext) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(AndroidGetAdPlayerContext.class)), str4, str5, str6, (IsOMActivated) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(IsOMActivated.class)), adObject);
            }
        }), ih.i.a(ExposedFunctionLocation.GET_CONNECTION_TYPE, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m14invoke() {
                return CommonAdViewerExposedFunctionsKt.getConnectionType((DeviceInfoRepository) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(DeviceInfoRepository.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.GET_DEVICE_VOLUME, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$3
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m25invoke() {
                return CommonAdViewerExposedFunctionsKt.getDeviceVolume((DeviceInfoRepository) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(DeviceInfoRepository.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.GET_DEVICE_MAX_VOLUME, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$4
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m36invoke() {
                return CommonAdViewerExposedFunctionsKt.getDeviceMaxVolume((DeviceInfoRepository) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(DeviceInfoRepository.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.GET_SCREEN_HEIGHT, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$5
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m47invoke() {
                return CommonAdViewerExposedFunctionsKt.getScreenHeight((DeviceInfoRepository) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(DeviceInfoRepository.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.GET_SCREEN_WIDTH, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$6
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m50invoke() {
                return CommonAdViewerExposedFunctionsKt.getScreenWidth((DeviceInfoRepository) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(DeviceInfoRepository.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.OPEN_URL, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$7
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m51invoke() {
                return CommonAdViewerExposedFunctionsKt.openUrl((HandleOpenUrl) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(HandleOpenUrl.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.SET_ORIENTATION, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m52invoke() {
                return CommonAdViewerExposedFunctionsKt.setOrientation(adObject);
            }
        }), ih.i.a(ExposedFunctionLocation.SEND_OPERATIVE_EVENT, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m53invoke() {
                return CommonAdViewerExposedFunctionsKt.sendOperativeEvent((GetOperativeEventApi) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(GetOperativeEventApi.class)), adObject);
            }
        }), ih.i.a(ExposedFunctionLocation.STORAGE_WRITE, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$10
            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m4invoke() {
                return CommonAdViewerExposedFunctionsKt.writeStorage();
            }
        }), ih.i.a(ExposedFunctionLocation.STORAGE_READ, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$11
            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m5invoke() {
                return CommonAdViewerExposedFunctionsKt.readStorage();
            }
        }), ih.i.a(ExposedFunctionLocation.STORAGE_DELETE, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$12
            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m6invoke() {
                return CommonAdViewerExposedFunctionsKt.deleteStorage();
            }
        }), ih.i.a(ExposedFunctionLocation.STORAGE_CLEAR, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$13
            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m7invoke() {
                return CommonAdViewerExposedFunctionsKt.clearStorage();
            }
        }), ih.i.a(ExposedFunctionLocation.STORAGE_GET_KEYS, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$14
            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m8invoke() {
                return CommonAdViewerExposedFunctionsKt.getKeysStorage();
            }
        }), ih.i.a(ExposedFunctionLocation.STORAGE_GET, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$15
            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m9invoke() {
                return CommonAdViewerExposedFunctionsKt.getStorage();
            }
        }), ih.i.a(ExposedFunctionLocation.STORAGE_SET, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$16
            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m10invoke() {
                return CommonAdViewerExposedFunctionsKt.setStorage();
            }
        }), ih.i.a(ExposedFunctionLocation.GET_PRIVACY_FSM, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$17
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m11invoke() {
                return CommonAdViewerExposedFunctionsKt.getPrivacyFsm((SessionRepository) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(SessionRepository.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.SET_PRIVACY_FSM, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$18
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m12invoke() {
                return CommonAdViewerExposedFunctionsKt.setPrivacyFsm((SessionRepository) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(SessionRepository.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.GET_PRIVACY, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$19
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m13invoke() {
                return CommonAdViewerExposedFunctionsKt.getPrivacy((SessionRepository) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(SessionRepository.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.SET_PRIVACY, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$20
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m15invoke() {
                return CommonAdViewerExposedFunctionsKt.setPrivacy((SessionRepository) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(SessionRepository.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.GET_ALLOWED_PII, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$21
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m16invoke() {
                return CommonAdViewerExposedFunctionsKt.getAllowedPii((DeviceInfoRepository) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(DeviceInfoRepository.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.SET_ALLOWED_PII, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$22
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m17invoke() {
                return CommonAdViewerExposedFunctionsKt.setAllowedPii((DeviceInfoRepository) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(DeviceInfoRepository.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.GET_SESSION_TOKEN, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$23
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m18invoke() {
                return CommonAdViewerExposedFunctionsKt.getSessionToken((SessionRepository) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(SessionRepository.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.MARK_CAMPAIGN_STATE_SHOWN, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$24
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m19invoke() {
                return CommonAdViewerExposedFunctionsKt.markCampaignStateShown((CampaignRepository) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(CampaignRepository.class)), adObject);
            }
        }), ih.i.a(ExposedFunctionLocation.REFRESH_AD_DATA, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$25
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m20invoke() {
                return CommonAdViewerExposedFunctionsKt.refreshAdData((Refresh) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(Refresh.class)), adObject);
            }
        }), ih.i.a(ExposedFunctionLocation.UPDATE_CAMPAIGN_STATE, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$26
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m21invoke() {
                return CommonAdViewerExposedFunctionsKt.updateCampaignState((CampaignRepository) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(CampaignRepository.class)), adObject);
            }
        }), ih.i.a(ExposedFunctionLocation.UPDATE_TRACKING_TOKEN, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$27
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m22invoke() {
                return CommonAdViewerExposedFunctionsKt.updateTrackingToken(adObject);
            }
        }), ih.i.a(ExposedFunctionLocation.SEND_PRIVACY_UPDATE_REQUEST, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$28
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m23invoke() {
                return CommonAdViewerExposedFunctionsKt.sendPrivacyUpdateRequest((SendPrivacyUpdateRequest) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(SendPrivacyUpdateRequest.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.SEND_DIAGNOSTIC_EVENT, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$29
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m24invoke() {
                return CommonAdViewerExposedFunctionsKt.sendDiagnosticEvent((SendDiagnosticEvent) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(SendDiagnosticEvent.class)), adObject);
            }
        }), ih.i.a(ExposedFunctionLocation.INCREMENT_BANNER_IMPRESSION_COUNT, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$30
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m26invoke() {
                return CommonAdViewerExposedFunctionsKt.incrementBannerImpressionCount((SessionRepository) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(SessionRepository.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.DOWNLOAD, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$31
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m27invoke() {
                return CommonAdViewerExposedFunctionsKt.download((CacheFile) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(CacheFile.class)), adObject);
            }
        }), ih.i.a(ExposedFunctionLocation.IS_FILE_CACHED, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$32
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m28invoke() {
                return CommonAdViewerExposedFunctionsKt.isFileCached((GetIsFileCache) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(GetIsFileCache.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.OM_START_SESSION, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$33
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m29invoke() {
                return CommonAdViewerExposedFunctionsKt.omStartSession((AndroidOmStartSession) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(AndroidOmStartSession.class)), adObject);
            }
        }), ih.i.a(ExposedFunctionLocation.OM_FINISH_SESSION, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$34
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m30invoke() {
                return CommonAdViewerExposedFunctionsKt.omFinishSession((OmFinishSession) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(OmFinishSession.class)), adObject);
            }
        }), ih.i.a(ExposedFunctionLocation.OM_IMPRESSION, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$35
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m31invoke() {
                return CommonAdViewerExposedFunctionsKt.omImpression((OmImpressionOccurred) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(OmImpressionOccurred.class)), adObject);
            }
        }), ih.i.a(ExposedFunctionLocation.OM_GET_DATA, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$36
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m32invoke() {
                return CommonAdViewerExposedFunctionsKt.omGetData((GetOmData) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(GetOmData.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.IS_ATTRIBUTION_AVAILABLE, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$37
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m33invoke() {
                return CommonAdViewerExposedFunctionsKt.isAttributionAvailable((AndroidAttribution) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(AndroidAttribution.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.ATTRIBUTION_REGISTER_VIEW, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$38
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m34invoke() {
                return CommonAdViewerExposedFunctionsKt.attributionRegisterView((AndroidAttribution) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(AndroidAttribution.class)), adObject);
            }
        }), ih.i.a(ExposedFunctionLocation.ATTRIBUTION_REGISTER_CLICK, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$39
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m35invoke() {
                return CommonAdViewerExposedFunctionsKt.attributionRegisterClick((AndroidAttribution) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(AndroidAttribution.class)), adObject);
            }
        }), ih.i.a(ExposedFunctionLocation.LOAD_SCAR_AD, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$40
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m37invoke() {
                return CommonAdViewerExposedFunctionsKt.loadScarAd((LoadScarAd) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(LoadScarAd.class)), adObject);
            }
        }), ih.i.a(ExposedFunctionLocation.SHOW_SCAR_AD, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$41
            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m38invoke() {
                return CommonAdViewerExposedFunctionsKt.showScarAd();
            }
        }), ih.i.a(ExposedFunctionLocation.HEADER_BIDDING_TOKEN_INCREMENT_WINS, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$42
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m39invoke() {
                return CommonAdViewerExposedFunctionsKt.hbTokenIncrementWins((SessionRepository) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(SessionRepository.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.HEADER_BIDDING_TOKEN_INCREMENT_STARTS, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$43
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m40invoke() {
                return CommonAdViewerExposedFunctionsKt.hbTokenIncrementStarts((SessionRepository) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(SessionRepository.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.HEADER_BIDDING_TOKEN_RESET, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$44
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m41invoke() {
                return CommonAdViewerExposedFunctionsKt.hbTokenReset((SessionRepository) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(SessionRepository.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.LOAD_OFFERWALL_AD, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$45
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m42invoke() {
                return CommonAdViewerExposedFunctionsKt.loadOfferwallAd((LoadOfferwallAd) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(LoadOfferwallAd.class)), adObject);
            }
        }), ih.i.a(ExposedFunctionLocation.SHOW_OFFERWALL_AD, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$46
            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m43invoke() {
                return CommonAdViewerExposedFunctionsKt.showOfferwallAd();
            }
        }), ih.i.a(ExposedFunctionLocation.IS_OFFERWALL_AD_READY, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$47
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m44invoke() {
                return CommonAdViewerExposedFunctionsKt.isOfferwallAdReady((GetIsOfferwallAdReady) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(GetIsOfferwallAdReady.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.REQUEST_GET, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$48
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m45invoke() {
                return CommonAdViewerExposedFunctionsKt.request(RequestType.GET, (ExecuteAdViewerRequest) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(ExecuteAdViewerRequest.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.REQUEST_POST, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$49
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m46invoke() {
                return CommonAdViewerExposedFunctionsKt.request(RequestType.POST, (ExecuteAdViewerRequest) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(ExecuteAdViewerRequest.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.REQUEST_HEAD, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$50
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m48invoke() {
                return CommonAdViewerExposedFunctionsKt.request(RequestType.HEAD, (ExecuteAdViewerRequest) this.this$0.getServiceProvider().getRegistry().getService("", wh.s.b(ExecuteAdViewerRequest.class)));
            }
        }), ih.i.a(ExposedFunctionLocation.SET_OPPORTUNITY_TTL, new vh.a<ExposedFunction>() { // from class: com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer$invoke$definition$51
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final ExposedFunction m49invoke() {
                return CommonAdViewerExposedFunctionsKt.setOpportunityTTL(adObject);
            }
        })}), null));
    }

    public IServiceProvider getServiceProvider() {
        return IServiceComponent.DefaultImpls.getServiceProvider(this);
    }
}
