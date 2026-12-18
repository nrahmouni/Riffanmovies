package com.applovin.impl.sdk.ad;

import android.os.Bundle;
import com.applovin.impl.s3;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c extends AppLovinAdImpl {
    private AppLovinAd d;
    private final com.applovin.impl.t e;

    public s3 getAdEventTracker() {
        return null;
    }

    public String getDirectDownloadToken() {
        return null;
    }

    public String getOpenMeasurementContentUrl() {
        return null;
    }

    public String getOpenMeasurementCustomReferenceData() {
        return null;
    }

    public List getOpenMeasurementVerificationScriptResources() {
        return null;
    }

    public boolean isDirectDownloadEnabled() {
        return false;
    }

    public boolean isOpenMeasurementEnabled() {
        return false;
    }

    public c(com.applovin.impl.t tVar, com.applovin.impl.sdk.k kVar) {
        super(new JSONObject(), new JSONObject(), kVar);
        this.e = tVar;
    }

    private AppLovinAd d() {
        return (AppLovinAd) ((AppLovinAdBase) this).sdk.i().f(this.e);
    }

    public void a(AppLovinAd appLovinAd) {
        this.d = appLovinAd;
    }

    public AppLovinAd c() {
        AppLovinAd appLovinAd = this.d;
        return appLovinAd != null ? appLovinAd : d();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        AppLovinAd appLovinAdC = c();
        return appLovinAdC != null ? appLovinAdC.equals(obj) : super.equals(obj);
    }

    public AppLovinAd f() {
        return this.d;
    }

    public Bundle getDirectDownloadParameters() {
        return new Bundle();
    }

    @Override // com.applovin.sdk.AppLovinAd
    public String getZoneId() {
        if (this.e.i()) {
            return null;
        }
        return this.e.e();
    }

    public String toString() {
        return "AppLovinAd{ #" + getAdIdNumber() + ", adType=" + getType() + ", adSize=" + getSize() + ", zoneId='" + e() + "'}";
    }

    private String e() {
        com.applovin.impl.t adZone = getAdZone();
        if (adZone != null && !adZone.i()) {
            return adZone.e();
        }
        return null;
    }

    public long getAdIdNumber() {
        AppLovinAd appLovinAdC = c();
        if (appLovinAdC instanceof AppLovinAdImpl) {
            return ((AppLovinAdImpl) appLovinAdC).getAdIdNumber();
        }
        return 0L;
    }

    public com.applovin.impl.t getAdZone() {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) c();
        if (appLovinAdImpl != null) {
            return appLovinAdImpl.getAdZone();
        }
        return this.e;
    }

    public long getCreatedAtMillis() {
        AppLovinAd appLovinAdC = c();
        if (appLovinAdC instanceof AppLovinAdImpl) {
            return ((AppLovinAdImpl) appLovinAdC).getCreatedAtMillis();
        }
        return 0L;
    }

    public JSONObject getOriginalFullResponse() {
        AppLovinAd appLovinAdC = c();
        if (appLovinAdC instanceof AppLovinAdImpl) {
            return ((AppLovinAdImpl) appLovinAdC).getOriginalFullResponse();
        }
        return null;
    }

    @Override // com.applovin.sdk.AppLovinAd
    public AppLovinAdSize getSize() {
        return getAdZone().f();
    }

    @Override // com.applovin.sdk.AppLovinAd
    public AppLovinAdType getType() {
        return getAdZone().g();
    }

    public int hashCode() {
        AppLovinAd appLovinAdC = c();
        if (appLovinAdC != null) {
            return appLovinAdC.hashCode();
        }
        return super.hashCode();
    }

    public boolean isExpired() {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) c();
        if (appLovinAdImpl != null && appLovinAdImpl.isExpired()) {
            return true;
        }
        return false;
    }

    public boolean isVideoAd() {
        AppLovinAd appLovinAdC = c();
        if ((appLovinAdC instanceof AppLovinAdImpl) && ((AppLovinAdImpl) appLovinAdC).isVideoAd()) {
            return true;
        }
        return false;
    }
}
