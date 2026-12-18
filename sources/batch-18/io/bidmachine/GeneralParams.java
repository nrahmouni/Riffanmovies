package io.bidmachine;

import androidx.annotation.NonNull;
import io.bidmachine.models.DataRestrictions;
import io.bidmachine.models.TargetingInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface GeneralParams {
    @NonNull
    DataRestrictions getDataRestrictions();

    @NonNull
    TargetingInfo getTargetingInfo();

    boolean isTestMode();
}
