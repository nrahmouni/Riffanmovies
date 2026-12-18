package kd;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.unified.UnifiedAdCallback;
import io.bidmachine.unified.UnifiedMediationParams;
import io.bidmachine.unified.UnifiedParams;
import io.bidmachine.utils.BMError;
import io.bidmachine.utils.IabUtils;

/* JADX INFO: compiled from: VastParams.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e extends UnifiedParams {

    @NonNull
    public final CacheControl cacheControl;
    public final int companionSkipOffset;

    @Nullable
    public final String creativeAdm;
    public final boolean omsdkEnabled;
    public final float placeholderTimeoutSec;
    public final int skipOffset;
    public final boolean useNativeClose;

    public boolean isValid(@NonNull UnifiedAdCallback unifiedAdCallback) {
        if (!TextUtils.isEmpty(this.creativeAdm)) {
            return true;
        }
        unifiedAdCallback.onAdLoadFailed(BMError.notFound("creativeAdm"));
        return false;
    }

    public e(@NonNull UnifiedMediationParams unifiedMediationParams) {
        super(unifiedMediationParams);
        this.creativeAdm = unifiedMediationParams.getStringOrNull("creativeAdm");
        this.cacheControl = IabUtils.toCacheControl(unifiedMediationParams.getObjectOrNull("cacheControl"));
        this.placeholderTimeoutSec = unifiedMediationParams.getFloat("placeholderTimeoutSec");
        this.skipOffset = unifiedMediationParams.getInteger("skipOffset");
        this.companionSkipOffset = unifiedMediationParams.getInteger("companionSkipOffset");
        this.useNativeClose = unifiedMediationParams.getBoolean("useNativeClose");
        this.omsdkEnabled = unifiedMediationParams.getBoolean("omsdk_enabled", true);
    }
}
