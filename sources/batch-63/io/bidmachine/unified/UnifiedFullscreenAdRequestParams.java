package io.bidmachine.unified;

import androidx.annotation.NonNull;
import io.bidmachine.FullScreenAdRequestParameters;
import io.bidmachine.models.DataRestrictions;
import io.bidmachine.models.DeviceInfo;
import io.bidmachine.models.TargetingInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface UnifiedFullscreenAdRequestParams extends UnifiedAdRequestParams {
    @NonNull
    FullScreenAdRequestParameters getAdRequestParameters();

    @NonNull
    /* synthetic */ DataRestrictions getDataRestrictions();

    @NonNull
    /* synthetic */ DeviceInfo getDeviceInfo();

    @NonNull
    /* synthetic */ TargetingInfo getTargetingInfo();

    /* synthetic */ boolean isTestMode();
}
