package com.applovin.impl.sdk.ad;

import androidx.annotation.NonNull;
import com.applovin.impl.l4;
import com.applovin.impl.o1;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.v4;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class AppLovinAdImpl extends AppLovinAdBase implements AppLovinAd, o1 {
    private com.applovin.impl.t a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f192c;

    public abstract JSONObject getOriginalFullResponse();

    public void setExpired() {
        this.f191b = true;
    }

    private long b() {
        return getLongFromAdObject("ad_expiration_ms", ((Long) ((AppLovinAdBase) this).sdk.a(l4.Y0)).longValue());
    }

    public boolean equals(Object obj) {
        AppLovinAd appLovinAdC;
        if ((obj instanceof c) && (appLovinAdC = ((c) obj).c()) != null) {
            obj = appLovinAdC;
        }
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && getAdIdNumber() == ((AppLovinAdImpl) obj).getAdIdNumber();
    }

    public long getAdIdNumber() {
        return getLongFromAdObject("ad_id", -1L);
    }

    public com.applovin.impl.t getAdZone() {
        com.applovin.impl.t tVar = this.a;
        if (tVar != null) {
            if (tVar.f() != null && this.a.g() != null) {
                return this.a;
            }
            if (getSize() == null && getType() == null) {
                return this.a;
            }
        }
        com.applovin.impl.t tVarA = com.applovin.impl.t.a(getSize(), getType(), getStringFromFullResponse("zone_id", null), getBooleanFromFullResponse("is_bidding", false), getBooleanFromFullResponse("is_direct_sold", false));
        this.a = tVarA;
        return tVarA;
    }

    public c getDummyAd() {
        return this.f192c;
    }

    public String getRawFullResponse() {
        String string;
        v4 v4Var = ((AppLovinAdBase) this).synchronizedFullResponse;
        if (v4Var != null) {
            return v4Var.toString();
        }
        synchronized (((AppLovinAdBase) this).fullResponseLock) {
            string = ((AppLovinAdBase) this).fullResponse.toString();
        }
        return string;
    }

    public AppLovinAdSize getSize() {
        return AppLovinAdSize.fromString(getStringFromFullResponse("ad_size", null));
    }

    public AppLovinAdType getType() {
        return AppLovinAdType.fromString(getStringFromFullResponse("ad_type", null));
    }

    public boolean hasShown() {
        return getBooleanFromAdObject("shown", Boolean.FALSE);
    }

    public boolean hasVideoUrl() {
        ((AppLovinAdBase) this).sdk.O();
        if (!com.applovin.impl.sdk.o.a()) {
            return false;
        }
        ((AppLovinAdBase) this).sdk.O().b("AppLovinAd", "Attempting to invoke hasVideoUrl() from base ad class");
        return false;
    }

    public boolean isExpired() {
        return this.f191b;
    }

    public boolean isVideoAd() {
        return ((AppLovinAdBase) this).adObject.has("is_video_ad") ? getBooleanFromAdObject("is_video_ad", Boolean.FALSE) : hasVideoUrl();
    }

    public void setDummyAd(c cVar) {
        this.f192c = cVar;
    }

    public void setHasShown(boolean z) {
        try {
            v4 v4Var = ((AppLovinAdBase) this).synchronizedAdObject;
            if (v4Var != null) {
                v4Var.a("shown", Boolean.valueOf(z));
                return;
            }
            synchronized (((AppLovinAdBase) this).adObjectLock) {
                ((AppLovinAdBase) this).adObject.put("shown", z);
            }
        } catch (Throwable unused) {
        }
    }

    @NonNull
    public String toString() {
        return "AppLovinAd{adIdNumber=" + getAdIdNumber() + ", zoneId=\"" + getZoneId() + "\"}";
    }

    public AppLovinAdImpl(JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.k kVar) {
        super(jSONObject, jSONObject2, kVar);
    }

    public boolean canExpire() {
        if (getSize() == AppLovinAdSize.INTERSTITIAL && b() > 0) {
            return true;
        }
        return false;
    }

    public long getTimeToLiveMillis() {
        if (!canExpire()) {
            return Long.MAX_VALUE;
        }
        return b() - (System.currentTimeMillis() - getCreatedAtMillis());
    }

    public String getZoneId() {
        if (getAdZone().i()) {
            return null;
        }
        return getStringFromFullResponse("zone_id", null);
    }

    public int hashCode() {
        return (int) getAdIdNumber();
    }
}
