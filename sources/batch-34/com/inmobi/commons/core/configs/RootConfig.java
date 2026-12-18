package com.inmobi.commons.core.configs;

import androidx.annotation.Keep;
import androidx.annotation.VisibleForTesting;
import com.inmobi.media.H4;
import com.inmobi.media.U5;
import com.inmobi.media.q4;
import com.inmobi.media.q9;
import com.inmobi.media.sb;
import com.inmobi.media.tb;
import com.inmobi.media.ub;
import com.inmobi.media.v6;
import fi.b0;
import fi.y;
import ih.s;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@Keep
public final class RootConfig extends Config {
    public static final long DEFAULT_EXPIRY = 86400;
    public static final String DEFAULT_FALLBACK_URL = "https://config.inmobi.com/config-server/v1/config/secure.cfg";
    public static final int DEFAULT_MAX_RETRIES = 3;
    public static final int DEFAULT_RETRY_INTERVAL = 60;
    public static final String DEFAULT_URL = "";
    public static final int DEFAULT_WAIT_TIME = 3;
    public static final String IP_ADDRESS_TP_SUPPORT_KEY = "ipAddrTPSupport";

    @H4
    private final String TAG;
    private List<ComponentConfig> components;

    @q9
    private GDPR gdpr;
    private final List<String> ipAddrTPSupport;
    private int maxRetries;
    private boolean monetizationDisabled;
    private int retryInterval;
    private int waitTime;
    public static final e Companion = new e();
    private static final Object sAcquisitionLock = new Object();

    @Keep
    public static final class ComponentConfig {
        private String type = RootConfig.DEFAULT_URL;
        private long expiry = Long.MAX_VALUE;
        private String url = RootConfig.DEFAULT_URL;
        private String fallbackUrl = RootConfig.DEFAULT_FALLBACK_URL;

        public final long getExpiry() {
            return this.expiry;
        }

        public final String getFallbackUrl() {
            return this.fallbackUrl;
        }

        public final String getType() {
            return this.type;
        }

        public final String getUrl() {
            return this.url;
        }

        public final boolean isValid() {
            if (b0.e1(getType()).toString().length() == 0 || getExpiry() < 0 || getExpiry() > 864000 || q4.a(this.url)) {
                return false;
            }
            if (p.b("root", getType()) && q4.a(this.fallbackUrl)) {
                return false;
            }
            return true;
        }
    }

    @Keep
    public static final class GDPR {

        @q9
        private Boolean transmitRequest = Boolean.TRUE;

        public final Boolean getTransmitRequest() {
            return this.transmitRequest;
        }

        public final boolean isValid() {
            return this.transmitRequest != null;
        }
    }

    public String getType() {
        return "root";
    }

    public final long getExpiryForType(String str) {
        p.g(str, "type");
        synchronized (sAcquisitionLock) {
            List<ComponentConfig> list = this.components;
            if (list != null) {
                for (ComponentConfig componentConfig : list) {
                    if (p.b(str, componentConfig.getType())) {
                        return componentConfig.getExpiry();
                    }
                }
            }
            return 86400L;
        }
    }

    public final String getFallbackUrlForRootType() {
        synchronized (sAcquisitionLock) {
            List<ComponentConfig> list = this.components;
            if (list != null) {
                for (ComponentConfig componentConfig : list) {
                    if (p.b("root", componentConfig.getType())) {
                        return componentConfig.getFallbackUrl();
                    }
                }
            }
            return DEFAULT_FALLBACK_URL;
        }
    }

    public final List<String> getIpAddrTPSupport() {
        return this.ipAddrTPSupport;
    }

    public final int getMaxRetries() {
        return this.maxRetries;
    }

    public final int getRetryInterval() {
        return this.retryInterval;
    }

    public final String getUrlForType(String str) {
        p.g(str, "type");
        synchronized (sAcquisitionLock) {
            List<ComponentConfig> list = this.components;
            if (list != null) {
                for (ComponentConfig componentConfig : list) {
                    if (p.b(str, componentConfig.getType())) {
                        return componentConfig.getUrl();
                    }
                }
            }
            return DEFAULT_URL;
        }
    }

    public final int getWaitTime() {
        return this.waitTime;
    }

    public final boolean isMonetizationDisabled() {
        return this.monetizationDisabled;
    }

    @VisibleForTesting
    public final boolean isSameAs(RootConfig rootConfig) {
        p.g(rootConfig, "config");
        return ((getAccountId$media_release() == null && rootConfig.getAccountId$media_release() == null) || (getAccountId$media_release() != null && y.C(getAccountId$media_release(), rootConfig.getAccountId$media_release(), false, 2, null))) && rootConfig.maxRetries == this.maxRetries && rootConfig.retryInterval == this.retryInterval && rootConfig.waitTime == this.waitTime && rootConfig.monetizationDisabled == this.monetizationDisabled;
    }

    public boolean isValid() {
        s sVar;
        p.f(this.TAG, "TAG");
        Objects.toString(this.gdpr);
        if (this.maxRetries < 0 || this.retryInterval < 0 || this.waitTime < 0) {
            return false;
        }
        synchronized (sAcquisitionLock) {
            List<ComponentConfig> list = this.components;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (!((ComponentConfig) it.next()).isValid()) {
                        return false;
                    }
                }
                sVar = s.a;
            } else {
                sVar = null;
            }
            if (sVar == null) {
                return false;
            }
            s sVar2 = s.a;
            GDPR gdpr = this.gdpr;
            return gdpr != null && gdpr.isValid();
        }
    }

    public final boolean shouldTransmitRequest() {
        Boolean transmitRequest;
        GDPR gdpr = this.gdpr;
        if (gdpr == null || (transmitRequest = gdpr.getTransmitRequest()) == null) {
            return true;
        }
        return transmitRequest.booleanValue();
    }

    public JSONObject toJson() {
        Companion.getClass();
        JSONObject jSONObjectA = new U5().a(new ub("components", RootConfig.class), (tb) new v6(new d(), ComponentConfig.class)).a(new ub(IP_ADDRESS_TP_SUPPORT_KEY, RootConfig.class), (tb) new v6(new sb(), String.class)).a(this);
        if (jSONObjectA != null) {
            return jSONObjectA;
        }
        p.f(this.TAG, "TAG");
        return new JSONObject();
    }

    public RootConfig(String str) {
        super(str);
        this.TAG = "RootConfig";
        this.maxRetries = 3;
        this.retryInterval = 60;
        this.waitTime = 3;
        this.gdpr = new GDPR();
        this.components = jh.s.h();
        this.ipAddrTPSupport = jh.s.h();
    }
}
