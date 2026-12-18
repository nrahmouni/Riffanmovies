package com.unity3d.mediation.impression;

import java.text.DecimalFormat;
import org.json.JSONObject;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class LevelPlayImpressionData {
    public static final a Companion = new a(null);
    public static final String IMPRESSION_DATA_KEY_ABTEST = "ab";
    public static final String IMPRESSION_DATA_KEY_AD_FORMAT = "adFormat";
    public static final String IMPRESSION_DATA_KEY_AD_NETWORK = "adNetwork";
    public static final String IMPRESSION_DATA_KEY_AUCTION_ID = "auctionId";
    public static final String IMPRESSION_DATA_KEY_COUNTRY = "country";
    public static final String IMPRESSION_DATA_KEY_CREATIVE_ID = "creativeId";
    public static final String IMPRESSION_DATA_KEY_ENCRYPTED_CPM = "encryptedCPM";
    public static final String IMPRESSION_DATA_KEY_INSTANCE_ID = "instanceId";
    public static final String IMPRESSION_DATA_KEY_INSTANCE_NAME = "instanceName";
    public static final String IMPRESSION_DATA_KEY_MEDIATION_AD_UNIT_ID = "mediationAdUnitId";
    public static final String IMPRESSION_DATA_KEY_MEDIATION_AD_UNIT_NAME = "mediationAdUnitName";
    public static final String IMPRESSION_DATA_KEY_PLACEMENT = "placement";
    public static final String IMPRESSION_DATA_KEY_PRECISION = "precision";
    public static final String IMPRESSION_DATA_KEY_REVENUE = "revenue";
    public static final String IMPRESSION_DATA_KEY_SEGMENT_NAME = "segmentName";
    private final JSONObject a;
    private final DecimalFormat b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }
    }

    public LevelPlayImpressionData(JSONObject jSONObject) {
        p.g(jSONObject, "allData");
        this.a = jSONObject;
        this.b = new DecimalFormat("#.#####");
    }

    public final String getAb() {
        String strOptString = this.a.optString(IMPRESSION_DATA_KEY_ABTEST, "");
        p.f(strOptString, "it");
        if (strOptString.length() > 0) {
            return strOptString;
        }
        return null;
    }

    public final String getAdFormat() {
        String strOptString = this.a.optString(IMPRESSION_DATA_KEY_AD_FORMAT, "");
        p.f(strOptString, "it");
        if (strOptString.length() > 0) {
            return strOptString;
        }
        return null;
    }

    public final String getAdNetwork() {
        String strOptString = this.a.optString(IMPRESSION_DATA_KEY_AD_NETWORK, "");
        p.f(strOptString, "it");
        if (strOptString.length() > 0) {
            return strOptString;
        }
        return null;
    }

    public final JSONObject getAllData() {
        return this.a;
    }

    public final String getAuctionId() {
        String strOptString = this.a.optString(IMPRESSION_DATA_KEY_AUCTION_ID, "");
        p.f(strOptString, "it");
        if (strOptString.length() > 0) {
            return strOptString;
        }
        return null;
    }

    public final String getCountry() {
        String strOptString = this.a.optString(IMPRESSION_DATA_KEY_COUNTRY, "");
        p.f(strOptString, "it");
        if (strOptString.length() > 0) {
            return strOptString;
        }
        return null;
    }

    public final String getCreativeId() {
        String strOptString = this.a.optString(IMPRESSION_DATA_KEY_CREATIVE_ID, "");
        p.f(strOptString, "it");
        if (strOptString.length() > 0) {
            return strOptString;
        }
        return null;
    }

    public final String getEncryptedCPM() {
        String strOptString = this.a.optString(IMPRESSION_DATA_KEY_ENCRYPTED_CPM, "");
        p.f(strOptString, "it");
        if (strOptString.length() > 0) {
            return strOptString;
        }
        return null;
    }

    public final String getInstanceId() {
        String strOptString = this.a.optString(IMPRESSION_DATA_KEY_INSTANCE_ID, "");
        p.f(strOptString, "it");
        if (strOptString.length() > 0) {
            return strOptString;
        }
        return null;
    }

    public final String getInstanceName() {
        String strOptString = this.a.optString(IMPRESSION_DATA_KEY_INSTANCE_NAME, "");
        p.f(strOptString, "it");
        if (strOptString.length() > 0) {
            return strOptString;
        }
        return null;
    }

    public final String getMediationAdUnitId() {
        String strOptString = this.a.optString(IMPRESSION_DATA_KEY_MEDIATION_AD_UNIT_ID, "");
        p.f(strOptString, "it");
        if (strOptString.length() > 0) {
            return strOptString;
        }
        return null;
    }

    public final String getMediationAdUnitName() {
        String strOptString = this.a.optString(IMPRESSION_DATA_KEY_MEDIATION_AD_UNIT_NAME, "");
        p.f(strOptString, "it");
        if (strOptString.length() > 0) {
            return strOptString;
        }
        return null;
    }

    public final String getPlacement() {
        String strOptString = this.a.optString(IMPRESSION_DATA_KEY_PLACEMENT, "");
        p.f(strOptString, "it");
        if (strOptString.length() > 0) {
            return strOptString;
        }
        return null;
    }

    public final String getPrecision() {
        String strOptString = this.a.optString(IMPRESSION_DATA_KEY_PRECISION, "");
        p.f(strOptString, "it");
        if (strOptString.length() > 0) {
            return strOptString;
        }
        return null;
    }

    public final Double getRevenue() {
        Double dValueOf = Double.valueOf(this.a.optDouble(IMPRESSION_DATA_KEY_REVENUE));
        if (!Double.isNaN(dValueOf.doubleValue())) {
            return dValueOf;
        }
        return null;
    }

    public final String getSegmentName() {
        String strOptString = this.a.optString(IMPRESSION_DATA_KEY_SEGMENT_NAME, "");
        p.f(strOptString, "it");
        if (strOptString.length() > 0) {
            return strOptString;
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("auctionId: '");
        sb.append(getAuctionId());
        sb.append("', mediationAdUnitName: '");
        sb.append(getMediationAdUnitName());
        sb.append("', mediationAdUnitId: '");
        sb.append(getMediationAdUnitId());
        sb.append("', adFormat: '");
        sb.append(getAdFormat());
        sb.append("', country: '");
        sb.append(getCountry());
        sb.append("', ab: '");
        sb.append(getAb());
        sb.append("', segmentName: '");
        sb.append(getSegmentName());
        sb.append("', placement: '");
        sb.append(getPlacement());
        sb.append("', adNetwork: '");
        sb.append(getAdNetwork());
        sb.append("', instanceName: '");
        sb.append(getInstanceName());
        sb.append("', instanceId: '");
        sb.append(getInstanceId());
        sb.append("', revenue: ");
        sb.append(getRevenue() == null ? null : this.b.format(getRevenue()));
        sb.append(", precision: '");
        sb.append(getPrecision());
        sb.append("', encryptedCPM: '");
        sb.append(getEncryptedCPM());
        sb.append("', creativeId: '");
        sb.append(getCreativeId());
        sb.append('\'');
        return sb.toString();
    }
}
