package io.bidmachine.unified;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class UnifiedParams {

    @NonNull
    private final UnifiedMediationParams mediationParams;

    public abstract boolean isValid(@NonNull UnifiedAdCallback unifiedAdCallback);

    @NonNull
    public UnifiedMediationParams getMediationParams() {
        return this.mediationParams;
    }

    public UnifiedParams(@NonNull UnifiedMediationParams unifiedMediationParams) {
        this.mediationParams = unifiedMediationParams;
    }
}
