package com.ironsource.adqualitysdk.sdk;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.i.an;
import com.ironsource.adqualitysdk.sdk.i.kd;
import com.ironsource.adqualitysdk.sdk.i.n;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ISAdQualityConfig {

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private final Map<String, String> f0;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private final ISAdQualityLogLevel f1;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private final boolean f2;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private final ISAdQualityDeviceIdType f3;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private final boolean f4;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private final String f5;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final String f6;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private final Set<ISAdQualityInitListener> f7;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private final boolean f8;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private final boolean f9;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private final boolean f10;

    public static class Builder {

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private String f20 = null;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private boolean f19 = false;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private boolean f21 = false;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private boolean f17 = false;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private ISAdQualityLogLevel f18 = ISAdQualityLogLevel.INFO;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private final Set<ISAdQualityInitListener> f14 = new HashSet();

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private String f13 = null;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private boolean f15 = false;

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private boolean f12 = false;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private ISAdQualityDeviceIdType f16 = ISAdQualityDeviceIdType.NONE;

        /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
        private final Map<String, String> f11 = new HashMap();

        public Builder setMetaData(JSONObject jSONObject) {
            if (jSONObject != null) {
                for (int i = 0; i < jSONObject.names().length(); i++) {
                    try {
                        String string = jSONObject.names().getString(i);
                        Object objOpt = jSONObject.opt(string);
                        if (objOpt instanceof String) {
                            setMetaData(string, (String) objOpt);
                        } else {
                            StringBuilder sb = new StringBuilder("setMetaData( ");
                            sb.append(string);
                            sb.append(" , ");
                            sb.append(objOpt);
                            sb.append(" ) value must be a string");
                            n.ﻐ("ISAdQualityConfig", sb.toString());
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            return this;
        }

        public Builder addAdQualityInitListener(ISAdQualityInitListener iSAdQualityInitListener) {
            this.f14.add(iSAdQualityInitListener);
            return this;
        }

        public ISAdQualityConfig build() {
            return new ISAdQualityConfig(this.f20, this.f19, this.f21, this.f17, this.f18, this.f14, this.f13, this.f15, this.f12, this.f16, this.f11, (byte) 0);
        }

        public Builder removeAdQualityInitListener(ISAdQualityInitListener iSAdQualityInitListener) {
            this.f14.remove(iSAdQualityInitListener);
            return this;
        }

        public Builder setCoppa(boolean z) {
            this.f15 = z;
            this.f12 = true;
            return this;
        }

        public Builder setDeviceIdType(ISAdQualityDeviceIdType iSAdQualityDeviceIdType) {
            this.f16 = iSAdQualityDeviceIdType;
            return this;
        }

        public Builder setInitializationSource(String str) {
            if (kd.ﻛ(str, 20)) {
                this.f13 = str;
            } else {
                StringBuilder sb = new StringBuilder("setInitializationSource( ");
                sb.append(str);
                sb.append(" ) init source must have length of 1-20");
                n.ﻐ("ISAdQualityConfig", sb.toString());
            }
            return this;
        }

        public Builder setLogLevel(ISAdQualityLogLevel iSAdQualityLogLevel) {
            this.f18 = iSAdQualityLogLevel;
            return this;
        }

        public Builder setTestMode(boolean z) {
            this.f21 = z;
            this.f17 = true;
            return this;
        }

        public Builder setUserId(String str) {
            this.f20 = str;
            this.f19 = true;
            return this;
        }

        @Deprecated
        public Builder setAdQualityInitListener(ISAdQualityInitListener iSAdQualityInitListener) {
            return addAdQualityInitListener(iSAdQualityInitListener);
        }

        public Builder setMetaData(String str, String str2) {
            try {
                if (TextUtils.isEmpty(str2)) {
                    return this;
                }
                if (!an.ｋ(str)) {
                    if (an.ｋ(this.f11, str)) {
                        StringBuilder sb = new StringBuilder("setMetaData( ");
                        sb.append(str);
                        sb.append(" , ");
                        sb.append(str2);
                        sb.append(" ) limited to 5 meta data values. Ignoring meta data value.");
                        n.ﻐ("ISAdQualityConfig", sb.toString());
                        return this;
                    }
                    if (!an.ｋ(str, str2)) {
                        StringBuilder sb2 = new StringBuilder("setMetaData( ");
                        sb2.append(str);
                        sb2.append(" , ");
                        sb2.append(str2);
                        sb2.append(" ) the length of both the key and the value should be between 1 and 64");
                        sb2.append(" characters.");
                        n.ﻐ("ISAdQualityConfig", sb2.toString());
                        return this;
                    }
                }
                this.f11.put(str, str2);
                return this;
            } catch (Exception unused) {
            }
        }
    }

    public /* synthetic */ ISAdQualityConfig(String str, boolean z, boolean z2, boolean z3, ISAdQualityLogLevel iSAdQualityLogLevel, Set set, String str2, boolean z4, boolean z5, ISAdQualityDeviceIdType iSAdQualityDeviceIdType, Map map, byte b) {
        this(str, z, z2, z3, iSAdQualityLogLevel, set, str2, z4, z5, iSAdQualityDeviceIdType, map);
    }

    private ISAdQualityConfig(String str, boolean z, boolean z2, boolean z3, ISAdQualityLogLevel iSAdQualityLogLevel, Set<ISAdQualityInitListener> set, String str2, boolean z4, boolean z5, ISAdQualityDeviceIdType iSAdQualityDeviceIdType, Map<String, String> map) {
        this.f6 = str;
        this.f9 = z;
        this.f10 = z2;
        this.f8 = z3;
        this.f1 = iSAdQualityLogLevel;
        this.f7 = set;
        this.f5 = str2;
        this.f4 = z4;
        this.f2 = z5;
        this.f3 = iSAdQualityDeviceIdType;
        this.f0 = map;
    }

    public static ISAdQualityConfig merge(ISAdQualityConfig iSAdQualityConfig, ISAdQualityConfig iSAdQualityConfig2) {
        Builder builder = new Builder();
        if (iSAdQualityConfig.f9) {
            builder.setUserId(iSAdQualityConfig.f6);
        } else if (iSAdQualityConfig2.f9) {
            builder.setUserId(iSAdQualityConfig2.f6);
        }
        if (iSAdQualityConfig.f8) {
            builder.setTestMode(iSAdQualityConfig.f10);
        } else if (iSAdQualityConfig2.f8) {
            builder.setTestMode(iSAdQualityConfig2.f10);
        }
        if (iSAdQualityConfig.f2) {
            builder.setCoppa(iSAdQualityConfig.f4);
        } else if (iSAdQualityConfig2.f2) {
            builder.setCoppa(iSAdQualityConfig2.f4);
        }
        ISAdQualityLogLevel iSAdQualityLogLevel = iSAdQualityConfig.f1;
        if (iSAdQualityLogLevel == null) {
            iSAdQualityLogLevel = iSAdQualityConfig2.f1;
        }
        builder.setLogLevel(iSAdQualityLogLevel);
        Iterator<ISAdQualityInitListener> it = iSAdQualityConfig.f7.iterator();
        while (it.hasNext()) {
            builder.addAdQualityInitListener(it.next());
        }
        Iterator<ISAdQualityInitListener> it2 = iSAdQualityConfig2.f7.iterator();
        while (it2.hasNext()) {
            builder.addAdQualityInitListener(it2.next());
        }
        String str = iSAdQualityConfig.f5;
        if (str != null) {
            builder.setInitializationSource(str);
        } else {
            String str2 = iSAdQualityConfig2.f5;
            if (str2 != null) {
                builder.setInitializationSource(str2);
            }
        }
        ISAdQualityDeviceIdType iSAdQualityDeviceIdType = iSAdQualityConfig.f3;
        if (iSAdQualityDeviceIdType == null) {
            iSAdQualityDeviceIdType = iSAdQualityConfig2.f3;
        }
        builder.setDeviceIdType(iSAdQualityDeviceIdType);
        HashMap map = new HashMap(iSAdQualityConfig2.f0);
        map.putAll(iSAdQualityConfig.f0);
        for (Map.Entry entry : map.entrySet()) {
            builder.setMetaData((String) entry.getKey(), (String) entry.getValue());
        }
        return builder.build();
    }

    public Set<ISAdQualityInitListener> getAdQualityInitListeners() {
        return this.f7;
    }

    public boolean getCoppa() {
        return this.f4;
    }

    public ISAdQualityDeviceIdType getDeviceIdType() {
        return this.f3;
    }

    public String getInitializationSource() {
        return this.f5;
    }

    public ISAdQualityLogLevel getLogLevel() {
        return this.f1;
    }

    public Map<String, String> getMetaData() {
        return this.f0;
    }

    public String getUserId() {
        return this.f6;
    }

    public boolean isTestMode() {
        return this.f10;
    }

    public boolean isUserIdSet() {
        return this.f9;
    }
}
