package io.bidmachine.unified;

import androidx.annotation.NonNull;
import io.bidmachine.AdRequestParameters;
import io.bidmachine.GeneralParams;
import io.bidmachine.models.DataRestrictions;
import io.bidmachine.models.DeviceInfo;
import io.bidmachine.models.TargetingInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public interface UnifiedAdRequestParams extends GeneralParams {
    @NonNull
    AdRequestParameters getAdRequestParameters();

    @NonNull
    /* synthetic */ DataRestrictions getDataRestrictions();

    @NonNull
    DeviceInfo getDeviceInfo();

    @NonNull
    /* synthetic */ TargetingInfo getTargetingInfo();

    /* synthetic */ boolean isTestMode();
}
