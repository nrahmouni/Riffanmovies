package com.unity3d.ads.core.domain;

import android.content.Context;
import com.google.protobuf.ByteString;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import gatewayprotocol.v1.AdRequestOuterClass;
import gatewayprotocol.v1.HeaderBiddingAdMarkupOuterClass;
import hi.i0;
import ih.s;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: LegacyLoadUseCase.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@d(c = "com.unity3d.ads.core.domain.LegacyLoadUseCase$invoke$loadResult$1", f = "LegacyLoadUseCase.kt", l = {127, 134, 135}, m = "invokeSuspend")
public final class LegacyLoadUseCase$invoke$loadResult$1 extends SuspendLambda implements p<i0, c<? super LoadResult>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ AdRequestOuterClass.BannerSize $gatewayBannerSize;
    public final /* synthetic */ UnityAdsLoadOptions $loadOptions;
    public final /* synthetic */ String $placement;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ LegacyLoadUseCase this$0;

    /* JADX INFO: compiled from: LegacyLoadUseCase.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InitializationState.values().length];
            try {
                iArr[InitializationState.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InitializationState.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InitializationState.NOT_INITIALIZED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InitializationState.INITIALIZING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyLoadUseCase$invoke$loadResult$1(String str, LegacyLoadUseCase legacyLoadUseCase, UnityAdsLoadOptions unityAdsLoadOptions, Context context, AdRequestOuterClass.BannerSize bannerSize, c<? super LegacyLoadUseCase$invoke$loadResult$1> cVar) {
        super(2, cVar);
        this.$placement = str;
        this.this$0 = legacyLoadUseCase;
        this.$loadOptions = unityAdsLoadOptions;
        this.$context = context;
        this.$gatewayBannerSize = bannerSize;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        return new LegacyLoadUseCase$invoke$loadResult$1(this.$placement, this.this$0, this.$loadOptions, this.$context, this.$gatewayBannerSize, cVar);
    }

    public final Object invoke(i0 i0Var, c<? super LoadResult> cVar) {
        return ((LegacyLoadUseCase$invoke$loadResult$1) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0100 */
    /* JADX WARN: Code duplicated, block: B:39:0x0102 */
    /* JADX WARN: Code duplicated, block: B:41:0x010c */
    /* JADX WARN: Code duplicated, block: B:42:0x010e */
    /* JADX WARN: Code duplicated, block: B:43:0x0136 */
    /* JADX WARN: Code duplicated, block: B:44:0x014e */
    /* JADX WARN: Code duplicated, block: B:46:0x016b */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x010e, please report this as an issue */
    public final Object invokeSuspend(Object obj) {
        Object objInvoke;
        Object objInvoke$default;
        ByteString byteString;
        HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup;
        InitializationState initializationState;
        int i;
        Object objInvoke2;
        Object objF = nh.a.f();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.c.b(obj);
            if (this.$placement == null) {
                return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INVALID_ARGUMENT, "[UnityAds] Placement ID cannot be null", null, "placement_null", null, false, 52, null);
            }
            String opportunityId = this.this$0.getOpportunityId(this.$loadOptions);
            if (opportunityId == null) {
                opportunityId = UUID.randomUUID().toString();
                wh.p.f(opportunityId, "randomUUID().toString()");
            }
            UUID uuidFromString = UUID.fromString(opportunityId);
            wh.p.f(uuidFromString, "fromString(opportunityId)");
            ByteString byteString2 = ProtobufExtensionsKt.toByteString(uuidFromString);
            this.this$0.opportunity = byteString2;
            if (this.this$0.adRepository.hasOpportunityId(byteString2)) {
                new LoadResult.Failure(UnityAds.UnityAdsLoadError.INVALID_ARGUMENT, "[UnityAds] Object ID already used", null, "opportunity_id_used", null, false, 52, null);
            }
            LegacyLoadUseCase legacyLoadUseCase = this.this$0;
            HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup2 = legacyLoadUseCase.getHeaderBiddingAdMarkup(legacyLoadUseCase.adMarkup);
            if (headerBiddingAdMarkup2 == null) {
                return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INTERNAL_ERROR, "[UnityAds] Could not parse Ad Markup", null, "invalid_admarkup", null, false, 52, null);
            }
            int i3 = WhenMappings.$EnumSwitchMapping$0[GetInitializationState.DefaultImpls.invoke$default(this.this$0.getInitializationState, false, 1, null).ordinal()];
            if (i3 == 1) {
                Load load = this.this$0.load;
                Context context = this.$context;
                String str = this.$placement;
                AdRequestOuterClass.BannerSize bannerSize = this.$gatewayBannerSize;
                UnityAdsLoadOptions unityAdsLoadOptions = this.$loadOptions;
                this.label = 1;
                objInvoke = load.invoke(context, str, byteString2, headerBiddingAdMarkup2, bannerSize, unityAdsLoadOptions, this);
                if (objInvoke == objF) {
                    return objF;
                }
                return (LoadResult) objInvoke;
            }
            if (i3 == 2 || i3 == 3) {
                return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INITIALIZE_FAILED, "[UnityAds] SDK not initialized", null, "not_initialized", null, false, 52, null);
            }
            if (i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            AwaitInitialization awaitInitialization = this.this$0.awaitInitialization;
            this.L$0 = byteString2;
            this.L$1 = headerBiddingAdMarkup2;
            this.label = 2;
            objInvoke$default = AwaitInitialization.DefaultImpls.invoke$default(awaitInitialization, 0L, this, 1, null);
            if (objInvoke$default == objF) {
                return objF;
            }
            byteString = byteString2;
            headerBiddingAdMarkup = headerBiddingAdMarkup2;
            initializationState = (InitializationState) objInvoke$default;
            if (initializationState == null) {
                i = -1;
            } else {
                i = WhenMappings.$EnumSwitchMapping$0[initializationState.ordinal()];
            }
            if (i != 1) {
                if (i != 2) {
                    return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INITIALIZE_FAILED, "[UnityAds] SDK not initialized", null, "not_initialized", null, false, 52, null);
                }
                return new LoadResult.Failure(UnityAds.UnityAdsLoadError.TIMEOUT, "[UnityAds] Timeout while loading " + this.$placement, null, "timeout_initialization", null, false, 52, null);
            }
            Load load2 = this.this$0.load;
            Context context2 = this.$context;
            String str2 = this.$placement;
            AdRequestOuterClass.BannerSize bannerSize2 = this.$gatewayBannerSize;
            UnityAdsLoadOptions unityAdsLoadOptions2 = this.$loadOptions;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 3;
            objInvoke2 = load2.invoke(context2, str2, byteString, headerBiddingAdMarkup, bannerSize2, unityAdsLoadOptions2, this);
            if (objInvoke2 == objF) {
                return objF;
            }
        } else {
            if (i2 == 1) {
                kotlin.c.b(obj);
                objInvoke = obj;
                return (LoadResult) objInvoke;
            }
            if (i2 == 2) {
                HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup3 = (HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup) this.L$1;
                ByteString byteString3 = (ByteString) this.L$0;
                kotlin.c.b(obj);
                headerBiddingAdMarkup = headerBiddingAdMarkup3;
                byteString = byteString3;
                objInvoke$default = obj;
                initializationState = (InitializationState) objInvoke$default;
                if (initializationState == null) {
                    i = -1;
                } else {
                    i = WhenMappings.$EnumSwitchMapping$0[initializationState.ordinal()];
                }
                if (i != 1) {
                    if (i != 2) {
                        return new LoadResult.Failure(UnityAds.UnityAdsLoadError.INITIALIZE_FAILED, "[UnityAds] SDK not initialized", null, "not_initialized", null, false, 52, null);
                    }
                    return new LoadResult.Failure(UnityAds.UnityAdsLoadError.TIMEOUT, "[UnityAds] Timeout while loading " + this.$placement, null, "timeout_initialization", null, false, 52, null);
                }
                Load load3 = this.this$0.load;
                Context context3 = this.$context;
                String str3 = this.$placement;
                AdRequestOuterClass.BannerSize bannerSize3 = this.$gatewayBannerSize;
                UnityAdsLoadOptions unityAdsLoadOptions3 = this.$loadOptions;
                this.L$0 = null;
                this.L$1 = null;
                this.label = 3;
                objInvoke2 = load3.invoke(context3, str3, byteString, headerBiddingAdMarkup, bannerSize3, unityAdsLoadOptions3, this);
                if (objInvoke2 == objF) {
                    return objF;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
                objInvoke2 = obj;
            }
        }
        return (LoadResult) objInvoke2;
    }
}
