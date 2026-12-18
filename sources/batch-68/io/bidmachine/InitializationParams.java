package io.bidmachine;

import androidx.annotation.NonNull;
import io.bidmachine.models.DataRestrictions;
import io.bidmachine.models.TargetingInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public interface InitializationParams extends GeneralParams {
    @NonNull
    /* synthetic */ DataRestrictions getDataRestrictions();

    @NonNull
    /* synthetic */ TargetingInfo getTargetingInfo();

    /* synthetic */ boolean isTestMode();
}
