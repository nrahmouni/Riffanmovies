package io.bidmachine.ads.networks.gam;

import androidx.annotation.NonNull;
import io.bidmachine.AdsFormat;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class GAMTypeConfig {

    @NonNull
    private final AdsFormat adsFormat;
    private final int cacheSize;

    @NonNull
    private final List<GAMUnitData> gamUnitDataList;

    @NonNull
    public AdsFormat getAdsFormat() {
        return this.adsFormat;
    }

    public int getCacheSize() {
        return this.cacheSize;
    }

    @NonNull
    public List<GAMUnitData> getGAMUnitDataList() {
        return this.gamUnitDataList;
    }

    public GAMTypeConfig(@NonNull AdsFormat adsFormat, @NonNull List<GAMUnitData> list, int i) {
        this.adsFormat = adsFormat;
        this.cacheSize = i;
        this.gamUnitDataList = list;
    }
}
