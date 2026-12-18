package id;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.utils.IabElementStyle;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.unified.UnifiedAdCallback;
import io.bidmachine.unified.UnifiedMediationParams;
import io.bidmachine.unified.UnifiedParams;
import io.bidmachine.utils.BMError;
import io.bidmachine.utils.IabUtils;

/* JADX INFO: compiled from: MraidParams.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class m extends UnifiedParams {

    @NonNull
    public final CacheControl cacheControl;

    @Nullable
    public final IabElementStyle closeableViewStyle;

    @Nullable
    public final IabElementStyle countDownStyle;

    @Nullable
    public final String creativeAdm;
    public final int height;
    public final boolean omsdkEnabled;
    public final float placeholderTimeoutSec;
    public final int progressDuration;

    @Nullable
    public final IabElementStyle progressStyle;
    public final boolean r1;
    public final boolean r2;
    public final int skipOffset;

    @Nullable
    public final String storeUrl;
    public final boolean useNativeClose;
    public final int width;

    public boolean isValid(@NonNull UnifiedAdCallback unifiedAdCallback) {
        if (TextUtils.isEmpty(this.creativeAdm)) {
            unifiedAdCallback.onAdLoadFailed(BMError.notFound("creativeAdm"));
            return false;
        }
        if (this.width == 0) {
            unifiedAdCallback.onAdLoadFailed(BMError.notFound("width"));
            return false;
        }
        if (this.height != 0) {
            return true;
        }
        unifiedAdCallback.onAdLoadFailed(BMError.notFound("height"));
        return false;
    }

    public m(@NonNull UnifiedMediationParams unifiedMediationParams) {
        IabElementStyle iabElementStyleTransform;
        IabElementStyle iabElementStyleTransform2;
        super(unifiedMediationParams);
        this.creativeAdm = unifiedMediationParams.getStringOrNull("creativeAdm");
        this.width = unifiedMediationParams.getInteger("width");
        this.height = unifiedMediationParams.getInteger("height");
        this.cacheControl = IabUtils.toCacheControl(unifiedMediationParams.getObjectOrNull("cacheControl"));
        this.placeholderTimeoutSec = unifiedMediationParams.getFloat("placeholderTimeoutSec");
        this.skipOffset = unifiedMediationParams.getInteger("skipOffset");
        this.useNativeClose = unifiedMediationParams.getBoolean("useNativeClose");
        this.omsdkEnabled = unifiedMediationParams.getBoolean("omsdk_enabled", true);
        this.r1 = unifiedMediationParams.getBoolean("r1");
        this.r2 = unifiedMediationParams.getBoolean("r2");
        this.storeUrl = unifiedMediationParams.getStringOrNull("store_url");
        this.progressDuration = unifiedMediationParams.getInteger("progress_duration");
        Object objectOrNull = unifiedMediationParams.getObjectOrNull("close_button_control_asset");
        if (objectOrNull instanceof AdExtension.ControlAsset) {
            iabElementStyleTransform = IabUtils.transform((AdExtension.ControlAsset) objectOrNull);
        } else {
            iabElementStyleTransform = null;
        }
        this.closeableViewStyle = iabElementStyleTransform;
        Object objectOrNull2 = unifiedMediationParams.getObjectOrNull("countdown_control_asset");
        if (objectOrNull2 instanceof AdExtension.ControlAsset) {
            iabElementStyleTransform2 = IabUtils.transform((AdExtension.ControlAsset) objectOrNull2);
        } else {
            iabElementStyleTransform2 = null;
        }
        this.countDownStyle = iabElementStyleTransform2;
        Object objectOrNull3 = unifiedMediationParams.getObjectOrNull("progress_control_asset");
        this.progressStyle = objectOrNull3 instanceof AdExtension.ControlAsset ? IabUtils.transform((AdExtension.ControlAsset) objectOrNull3) : null;
    }
}
