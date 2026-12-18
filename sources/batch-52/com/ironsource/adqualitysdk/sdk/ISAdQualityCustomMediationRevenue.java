package com.ironsource.adqualitysdk.sdk;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class ISAdQualityCustomMediationRevenue {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private final ISAdQualityMediationNetwork f2;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private final ISAdQualityAdType f3;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private final double f4;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private final String f5;

    public static class Builder {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private ISAdQualityMediationNetwork f6 = ISAdQualityMediationNetwork.UNKNOWN;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private ISAdQualityAdType f7 = ISAdQualityAdType.UNKNOWN;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private String f8;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private double f9;

        public ISAdQualityCustomMediationRevenue build() {
            return new ISAdQualityCustomMediationRevenue(this.f6, this.f7, this.f9, this.f8, (byte) 0);
        }

        public Builder setAdType(ISAdQualityAdType iSAdQualityAdType) {
            this.f7 = iSAdQualityAdType;
            return this;
        }

        public Builder setMediationNetwork(ISAdQualityMediationNetwork iSAdQualityMediationNetwork) {
            this.f6 = iSAdQualityMediationNetwork;
            return this;
        }

        public Builder setPlacement(String str) {
            this.f8 = str;
            return this;
        }

        public Builder setRevenue(double d) {
            this.f9 = d;
            return this;
        }
    }

    public /* synthetic */ ISAdQualityCustomMediationRevenue(ISAdQualityMediationNetwork iSAdQualityMediationNetwork, ISAdQualityAdType iSAdQualityAdType, double d, String str, byte b) {
        this(iSAdQualityMediationNetwork, iSAdQualityAdType, d, str);
    }

    private ISAdQualityCustomMediationRevenue(ISAdQualityMediationNetwork iSAdQualityMediationNetwork, ISAdQualityAdType iSAdQualityAdType, double d, String str) {
        this.f2 = iSAdQualityMediationNetwork;
        this.f3 = iSAdQualityAdType;
        this.f4 = d;
        this.f5 = str;
    }

    public ISAdQualityAdType getAdType() {
        return this.f3;
    }

    public ISAdQualityMediationNetwork getMediationNetwork() {
        return this.f2;
    }

    public String getPlacement() {
        return this.f5;
    }

    public double getRevenue() {
        return this.f4;
    }
}
