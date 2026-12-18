package com.unity3d.mediation;

import com.ironsource.em;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class LevelPlayAdInfo {
    private final String a;
    private final String b;
    private final String c;
    private final ImpressionData d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final em f20e;
    private final LevelPlayAdSize f;
    private final String g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LevelPlayAdInfo(LevelPlayAdInfo levelPlayAdInfo, String str) {
        this(levelPlayAdInfo.a, levelPlayAdInfo.b, levelPlayAdInfo.c, levelPlayAdInfo.d, levelPlayAdInfo.f20e, levelPlayAdInfo.f, str);
        p.g(levelPlayAdInfo, "adInfo");
    }

    public LevelPlayAdInfo(String str, String str2, String str3, ImpressionData impressionData, em emVar, LevelPlayAdSize levelPlayAdSize, String str4) {
        p.g(str, "adId");
        p.g(str2, HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID);
        p.g(str3, "adFormat");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = impressionData;
        this.f20e = emVar;
        this.f = levelPlayAdSize;
        this.g = str4;
    }

    public /* synthetic */ LevelPlayAdInfo(String str, String str2, String str3, ImpressionData impressionData, em emVar, LevelPlayAdSize levelPlayAdSize, String str4, int i, i iVar) {
        this(str, str2, str3, (i & 8) != 0 ? null : impressionData, (i & 16) != 0 ? null : emVar, (i & 32) != 0 ? null : levelPlayAdSize, (i & 64) != 0 ? null : str4);
    }

    private final String a() {
        return this.a;
    }

    private final String b() {
        return this.b;
    }

    private final String c() {
        return this.c;
    }

    public static /* synthetic */ LevelPlayAdInfo copy$default(LevelPlayAdInfo levelPlayAdInfo, String str, String str2, String str3, ImpressionData impressionData, em emVar, LevelPlayAdSize levelPlayAdSize, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = levelPlayAdInfo.a;
        }
        if ((i & 2) != 0) {
            str2 = levelPlayAdInfo.b;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = levelPlayAdInfo.c;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            impressionData = levelPlayAdInfo.d;
        }
        ImpressionData impressionData2 = impressionData;
        if ((i & 16) != 0) {
            emVar = levelPlayAdInfo.f20e;
        }
        em emVar2 = emVar;
        if ((i & 32) != 0) {
            levelPlayAdSize = levelPlayAdInfo.f;
        }
        LevelPlayAdSize levelPlayAdSize2 = levelPlayAdSize;
        if ((i & 64) != 0) {
            str4 = levelPlayAdInfo.g;
        }
        return levelPlayAdInfo.copy(str, str5, str6, impressionData2, emVar2, levelPlayAdSize2, str4);
    }

    private final ImpressionData d() {
        return this.d;
    }

    private final em e() {
        return this.f20e;
    }

    private final LevelPlayAdSize f() {
        return this.f;
    }

    private final String g() {
        return this.g;
    }

    public final LevelPlayAdInfo copy(String str, String str2, String str3, ImpressionData impressionData, em emVar, LevelPlayAdSize levelPlayAdSize, String str4) {
        p.g(str, "adId");
        p.g(str2, HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID);
        p.g(str3, "adFormat");
        return new LevelPlayAdInfo(str, str2, str3, impressionData, emVar, levelPlayAdSize, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LevelPlayAdInfo)) {
            return false;
        }
        LevelPlayAdInfo levelPlayAdInfo = (LevelPlayAdInfo) obj;
        return p.b(this.a, levelPlayAdInfo.a) && p.b(this.b, levelPlayAdInfo.b) && p.b(this.c, levelPlayAdInfo.c) && p.b(this.d, levelPlayAdInfo.d) && p.b(this.f20e, levelPlayAdInfo.f20e) && p.b(this.f, levelPlayAdInfo.f) && p.b(this.g, levelPlayAdInfo.g);
    }

    public final String getAb() {
        ImpressionData impressionData = this.d;
        String ab = impressionData != null ? impressionData.getAb() : null;
        return ab == null ? "" : ab;
    }

    public final String getAdFormat() {
        ImpressionData impressionData = this.d;
        String adFormat = impressionData != null ? impressionData.getAdFormat() : null;
        return adFormat == null ? this.c : adFormat;
    }

    public final String getAdId() {
        return this.a;
    }

    public final String getAdNetwork() {
        ImpressionData impressionData = this.d;
        String adNetwork = impressionData != null ? impressionData.getAdNetwork() : null;
        return adNetwork == null ? "" : adNetwork;
    }

    public final LevelPlayAdSize getAdSize() {
        return this.f;
    }

    public final String getAdUnitId() {
        ImpressionData impressionData = this.d;
        String mediationAdUnitId = impressionData != null ? impressionData.getMediationAdUnitId() : null;
        return mediationAdUnitId == null ? this.b : mediationAdUnitId;
    }

    public final String getAdUnitName() {
        ImpressionData impressionData = this.d;
        String mediationAdUnitName = impressionData != null ? impressionData.getMediationAdUnitName() : null;
        return mediationAdUnitName == null ? "" : mediationAdUnitName;
    }

    public final String getAuctionId() {
        ImpressionData impressionData = this.d;
        String auctionId = impressionData != null ? impressionData.getAuctionId() : null;
        return auctionId == null ? "" : auctionId;
    }

    public final String getCountry() {
        ImpressionData impressionData = this.d;
        String country = impressionData != null ? impressionData.getCountry() : null;
        return country == null ? "" : country;
    }

    public final String getCreativeId() {
        ImpressionData impressionData = this.d;
        String creativeId = impressionData != null ? impressionData.getCreativeId() : null;
        return creativeId == null ? "" : creativeId;
    }

    public final String getEncryptedCPM() {
        ImpressionData impressionData = this.d;
        String encryptedCPM = impressionData != null ? impressionData.getEncryptedCPM() : null;
        return encryptedCPM == null ? "" : encryptedCPM;
    }

    public final String getInstanceId() {
        ImpressionData impressionData = this.d;
        String instanceId = impressionData != null ? impressionData.getInstanceId() : null;
        return instanceId == null ? "" : instanceId;
    }

    public final String getInstanceName() {
        ImpressionData impressionData = this.d;
        String instanceName = impressionData != null ? impressionData.getInstanceName() : null;
        return instanceName == null ? "" : instanceName;
    }

    public final String getPlacementName() {
        String str = this.g;
        return str == null ? "" : str;
    }

    public final String getPrecision() {
        String strC;
        em emVar = this.f20e;
        if (emVar != null && (strC = emVar.c()) != null) {
            return strC;
        }
        ImpressionData impressionData = this.d;
        String precision = impressionData != null ? impressionData.getPrecision() : null;
        return precision == null ? "" : precision;
    }

    public final double getRevenue() {
        em emVar = this.f20e;
        if (emVar != null) {
            return emVar.d();
        }
        ImpressionData impressionData = this.d;
        Double revenue = impressionData != null ? impressionData.getRevenue() : null;
        if (revenue != null) {
            return revenue.doubleValue();
        }
        return 0.0d;
    }

    public final String getSegmentName() {
        ImpressionData impressionData = this.d;
        String segmentName = impressionData != null ? impressionData.getSegmentName() : null;
        return segmentName == null ? "" : segmentName;
    }

    public int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        ImpressionData impressionData = this.d;
        int iHashCode2 = (iHashCode + (impressionData == null ? 0 : impressionData.hashCode())) * 31;
        em emVar = this.f20e;
        int iHashCode3 = (iHashCode2 + (emVar == null ? 0 : emVar.hashCode())) * 31;
        LevelPlayAdSize levelPlayAdSize = this.f;
        int iHashCode4 = (iHashCode3 + (levelPlayAdSize == null ? 0 : levelPlayAdSize.hashCode())) * 31;
        String str = this.g;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "adId: " + getAdId() + ", adUnitId: " + getAdUnitId() + ", adUnitName: " + getAdUnitName() + ", adSize: " + this.f + ", adFormat: " + getAdFormat() + ", placementName: " + getPlacementName() + ", auctionId: " + getAuctionId() + ", country: " + getCountry() + ", ab: " + getAb() + ", segmentName: " + getSegmentName() + ", adNetwork: " + getAdNetwork() + ", instanceName: " + getInstanceName() + ", instanceId: " + getInstanceId() + ", revenue: " + getRevenue() + ", precision: " + getPrecision() + ", encryptedCPM: " + getEncryptedCPM() + ", creativeId: " + getCreativeId();
    }
}
