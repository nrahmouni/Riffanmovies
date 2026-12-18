package io.bidmachine.ads.networks.nast;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.LabelData;
import io.bidmachine.MediaAssetType;
import io.bidmachine.PrivacySheetData;
import io.bidmachine.nativead.NativeAdRequestParameters;
import io.bidmachine.unified.UnifiedAdCallback;
import io.bidmachine.unified.UnifiedMediationParams;
import io.bidmachine.unified.UnifiedNativeAdRequestParams;
import io.bidmachine.unified.UnifiedParams;
import io.bidmachine.utils.BMError;
import jd.b;
import jd.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class NastParams extends UnifiedParams {

    @Nullable
    public final LabelData adLabelData;

    @Nullable
    public final String callToAction;

    @Nullable
    public final String clickUrl;

    @Nullable
    public final String description;

    @Nullable
    public final String iconUrl;

    @Nullable
    public final String imageUrl;

    @Nullable
    public final PrivacySheetData privacySheetData;

    @Nullable
    public final Float rating;

    @Nullable
    public final String title;

    @Nullable
    public final String videoAdm;

    @Nullable
    public final String videoUrl;

    public boolean isValid(@NonNull UnifiedAdCallback unifiedAdCallback) {
        if (TextUtils.isEmpty(this.title)) {
            unifiedAdCallback.onAdLoadFailed(BMError.notFound("title"));
            return false;
        }
        if (!TextUtils.isEmpty(this.callToAction)) {
            return true;
        }
        unifiedAdCallback.onAdLoadFailed(BMError.notFound("cta"));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ LabelData lambda$new$0(Object obj) {
        return (LabelData) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PrivacySheetData lambda$new$1(Object obj) {
        return (PrivacySheetData) obj;
    }

    public NastParams(@NonNull UnifiedMediationParams unifiedMediationParams) {
        super(unifiedMediationParams);
        this.title = unifiedMediationParams.getStringOrNull("title");
        this.description = unifiedMediationParams.getStringOrNull("description");
        this.callToAction = unifiedMediationParams.getStringOrNull("cta");
        this.rating = unifiedMediationParams.getFloatOrNull("rating");
        this.iconUrl = unifiedMediationParams.getStringOrNull("iconUrl");
        this.imageUrl = unifiedMediationParams.getStringOrNull("imageUrl");
        this.videoUrl = unifiedMediationParams.getStringOrNull("videoUrl");
        this.videoAdm = unifiedMediationParams.getStringOrNull("videoAdm");
        this.clickUrl = unifiedMediationParams.getStringOrNull("clickUrl");
        this.adLabelData = (LabelData) unifiedMediationParams.getOrNullSafely("adLabel", new b());
        this.privacySheetData = (PrivacySheetData) unifiedMediationParams.getOrNullSafely("privacySheet", new c());
    }

    public boolean isValid(@NonNull UnifiedNativeAdRequestParams unifiedNativeAdRequestParams, @NonNull UnifiedAdCallback unifiedAdCallback) {
        if (!isValid(unifiedAdCallback)) {
            return false;
        }
        NativeAdRequestParameters adRequestParameters = unifiedNativeAdRequestParams.getAdRequestParameters();
        if (adRequestParameters.isValidateAssets() && adRequestParameters.containsAssetType(MediaAssetType.Icon) && TextUtils.isEmpty(this.iconUrl)) {
            unifiedAdCallback.onAdLoadFailed(BMError.notFound("iconUrl"));
            return false;
        }
        if (adRequestParameters.isValidateAssets() && adRequestParameters.containsAssetType(MediaAssetType.Image) && TextUtils.isEmpty(this.imageUrl)) {
            unifiedAdCallback.onAdLoadFailed(BMError.notFound("imageUrl"));
            return false;
        }
        if (!adRequestParameters.isValidateAssets() || !adRequestParameters.containsAssetType(MediaAssetType.Video) || !TextUtils.isEmpty(this.videoAdm) || !TextUtils.isEmpty(this.videoUrl)) {
            return true;
        }
        unifiedAdCallback.onAdLoadFailed(BMError.notFound("videoAdm or videoUrl"));
        return false;
    }
}
