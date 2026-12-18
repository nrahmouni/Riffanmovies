package io.bidmachine;

import androidx.annotation.NonNull;
import io.bidmachine.models.DataRestrictions;
import io.bidmachine.models.TargetingInfo;

/* JADX INFO: compiled from: InitializationParamsImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class i4 implements InitializationParams {

    @NonNull
    private final DataRestrictions dataRestrictions;

    @NonNull
    private final TargetingInfo targetingInfo;

    @Override // io.bidmachine.InitializationParams
    @NonNull
    public DataRestrictions getDataRestrictions() {
        return this.dataRestrictions;
    }

    @Override // io.bidmachine.InitializationParams
    @NonNull
    public TargetingInfo getTargetingInfo() {
        return this.targetingInfo;
    }

    public i4(@NonNull TargetingParams targetingParams, @NonNull DataRestrictions dataRestrictions) {
        this.targetingInfo = new r5(dataRestrictions, targetingParams);
        this.dataRestrictions = dataRestrictions;
    }

    @Override // io.bidmachine.InitializationParams
    public boolean isTestMode() {
        return j2.get().isTestMode();
    }
}
