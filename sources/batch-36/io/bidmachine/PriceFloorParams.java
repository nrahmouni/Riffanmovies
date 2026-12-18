package io.bidmachine;

import androidx.annotation.NonNull;
import io.bidmachine.models.IPriceFloorParams;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class PriceFloorParams implements IPriceFloorParams<PriceFloorParams> {
    private final Map<String, Double> priceFloorsMap = new HashMap();

    @NonNull
    public Map<String, Double> getPriceFloors() {
        return this.priceFloorsMap;
    }

    /* JADX INFO: renamed from: addPriceFloor, reason: from bridge method before code generation */
    public PriceFloorParams m6addPriceFloor(double d) {
        m7addPriceFloor(UUID.randomUUID().toString(), d);
        return this;
    }

    /* JADX INFO: renamed from: addPriceFloor, reason: from bridge method before code generation */
    public PriceFloorParams m7addPriceFloor(@NonNull String str, double d) {
        this.priceFloorsMap.put(str, Double.valueOf(d));
        return this;
    }
}
