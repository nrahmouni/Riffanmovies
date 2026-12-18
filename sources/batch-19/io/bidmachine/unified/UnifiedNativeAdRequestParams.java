package io.bidmachine.unified;

import androidx.annotation.NonNull;
import io.bidmachine.models.DataRestrictions;
import io.bidmachine.models.DeviceInfo;
import io.bidmachine.models.TargetingInfo;
import io.bidmachine.nativead.NativeAdRequestParameters;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface UnifiedNativeAdRequestParams extends UnifiedAdRequestParams {
    @NonNull
    NativeAdRequestParameters getAdRequestParameters();

    @NonNull
    /* synthetic */ DataRestrictions getDataRestrictions();

    @NonNull
    /* synthetic */ DeviceInfo getDeviceInfo();

    @NonNull
    /* synthetic */ TargetingInfo getTargetingInfo();

    /* synthetic */ boolean isTestMode();
}
