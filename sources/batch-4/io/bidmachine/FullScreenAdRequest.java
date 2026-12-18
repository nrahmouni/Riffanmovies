package io.bidmachine;

import androidx.annotation.NonNull;
import io.bidmachine.FullScreenAdRequest;
import io.bidmachine.displays.PlacementBuilder;
import io.bidmachine.models.DataRestrictions;
import io.bidmachine.unified.UnifiedFullscreenAdRequestParams;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class FullScreenAdRequest<SelfType extends FullScreenAdRequest<SelfType>> extends AdRequest<SelfType, FullScreenAdRequestParameters, UnifiedFullscreenAdRequestParams> {

    public static abstract class FullScreenRequestBuilder<SelfType extends FullScreenRequestBuilder<SelfType, ReturnType>, ReturnType extends FullScreenAdRequest<ReturnType>> extends AdRequest.AdRequestBuilderImpl<SelfType, ReturnType, FullScreenAdRequestParameters> {
        public AdContentType adContentType = AdContentType.All;

        public SelfType setAdContentType(@NonNull AdContentType adContentType) {
            this.adContentType = adContentType;
            return this;
        }
    }

    public static class b extends UnifiedAdRequestParamsImpl<FullScreenAdRequestParameters> implements UnifiedFullscreenAdRequestParams {
        private b(@NonNull FullScreenAdRequestParameters fullScreenAdRequestParameters, @NonNull TargetingParams targetingParams, @NonNull DataRestrictions dataRestrictions) {
            super(fullScreenAdRequestParameters, targetingParams, dataRestrictions);
        }

        @NonNull
        public /* bridge */ /* synthetic */ FullScreenAdRequestParameters getAdRequestParameters() {
            return (FullScreenAdRequestParameters) super.getAdRequestParameters();
        }
    }

    @NonNull
    public UnifiedFullscreenAdRequestParams createUnifiedAdRequestParams(@NonNull FullScreenAdRequestParameters fullScreenAdRequestParameters, @NonNull TargetingParams targetingParams, @NonNull DataRestrictions dataRestrictions) {
        return new b(fullScreenAdRequestParameters, targetingParams, dataRestrictions);
    }

    public FullScreenAdRequest(@NonNull FullScreenAdRequestParameters fullScreenAdRequestParameters) {
        super(fullScreenAdRequestParameters);
    }

    @NonNull
    public AdContentType getAdContentType() {
        return ((FullScreenAdRequestParameters) getAdRequestParameters()).getAdContentType();
    }

    public boolean isPlacementBuilderMatch(@NonNull PlacementBuilder placementBuilder) {
        if (super.isPlacementBuilderMatch(placementBuilder) && ((FullScreenAdRequestParameters) getAdRequestParameters()).isContentTypeMatch(placementBuilder.getAdContentType())) {
            return true;
        }
        return false;
    }
}
