package io.bidmachine;

/* JADX INFO: compiled from: AdPlacementConfig.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class AdPlacementConfig {
    private final AdsFormat adsFormat;
    private final CustomParams customParams;
    private final String placementId;

    /* JADX INFO: compiled from: AdPlacementConfig.kt */
    public static final class Builder {
        private final AdsFormat adsFormat;
        private CustomParams customParams;
        private String placementId;

        public Builder(AdsFormat adsFormat) {
            wh.p.g(adsFormat, "adsFormat");
            this.adsFormat = adsFormat;
        }

        public final AdPlacementConfig build() {
            return new AdPlacementConfig(this.adsFormat, this.placementId, this.customParams);
        }

        public final Builder withCustomParams(CustomParams customParams) {
            this.customParams = customParams;
            return this;
        }

        public final Builder withPlacementId(String str) {
            this.placementId = str;
            return this;
        }
    }

    public static /* synthetic */ AdPlacementConfig copy$default(AdPlacementConfig adPlacementConfig, AdsFormat adsFormat, String str, CustomParams customParams, int i, Object obj) {
        if ((i & 1) != 0) {
            adsFormat = adPlacementConfig.adsFormat;
        }
        if ((i & 2) != 0) {
            str = adPlacementConfig.placementId;
        }
        if ((i & 4) != 0) {
            customParams = adPlacementConfig.customParams;
        }
        return adPlacementConfig.copy(adsFormat, str, customParams);
    }

    public final AdsFormat component1() {
        return this.adsFormat;
    }

    public final String component2() {
        return this.placementId;
    }

    public final CustomParams component3() {
        return this.customParams;
    }

    public final AdPlacementConfig copy(AdsFormat adsFormat, String str, CustomParams customParams) {
        wh.p.g(adsFormat, "adsFormat");
        return new AdPlacementConfig(adsFormat, str, customParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdPlacementConfig)) {
            return false;
        }
        AdPlacementConfig adPlacementConfig = (AdPlacementConfig) obj;
        return this.adsFormat == adPlacementConfig.adsFormat && wh.p.b(this.placementId, adPlacementConfig.placementId) && wh.p.b(this.customParams, adPlacementConfig.customParams);
    }

    public int hashCode() {
        int iHashCode = this.adsFormat.hashCode() * 31;
        String str = this.placementId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CustomParams customParams = this.customParams;
        return iHashCode2 + (customParams != null ? customParams.hashCode() : 0);
    }

    public String toString() {
        return "AdPlacementConfig(adsFormat=" + this.adsFormat + ", placementId=" + this.placementId + ", customParams=" + this.customParams + ')';
    }

    public AdPlacementConfig(AdsFormat adsFormat, String str, CustomParams customParams) {
        wh.p.g(adsFormat, "adsFormat");
        this.adsFormat = adsFormat;
        this.placementId = str;
        this.customParams = customParams;
    }

    public final AdsFormat getAdsFormat() {
        return this.adsFormat;
    }

    public final CustomParams getCustomParams() {
        return this.customParams;
    }

    public final String getPlacementId() {
        return this.placementId;
    }
}
