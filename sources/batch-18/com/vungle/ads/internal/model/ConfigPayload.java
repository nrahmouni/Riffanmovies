package com.vungle.ads.internal.model;

import io.bidmachine.media3.common.Format;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jh.k0;
import ri.b;
import ri.f;
import ui.d;
import vi.k1;
import vi.p0;
import vi.u1;
import vi.z0;
import vi.z1;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: ConfigPayload.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@f
public final class ConfigPayload {
    public static final Companion Companion = new Companion(null);
    private AutoRedirect autoRedirect;
    private final CleverCache cleverCache;
    private final String configExtension;
    private Long configLastValidatedTimestamp;
    private final ConfigSettings configSettings;
    private final Boolean disableAdId;
    private Boolean enableOT;
    private final Endpoints endpoints;
    private final Boolean fpdEnabled;
    private final Boolean isReportIncentivizedEnabled;
    private final LogMetricsSettings logMetricsSettings;
    private final List<Placement> placements;
    private Boolean retryPriorityTPATs;
    private final Boolean rtaDebugging;
    private final Integer sessionTimeout;
    private final Integer signalSessionTimeout;
    private final Boolean signalsDisabled;
    private final UserPrivacy userPrivacy;
    private final Boolean waitForConnectivityForTPAT;

    /* JADX INFO: compiled from: ConfigPayload.kt */
    @f
    public static final class AutoRedirect {
        public static final Companion Companion = new Companion(null);
        private final Long afterClickDuration;
        private final Boolean allowAutoRedirect;

        /* JADX INFO: compiled from: ConfigPayload.kt */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(i iVar) {
                this();
            }

            public final b<AutoRedirect> serializer() {
                return ConfigPayload$AutoRedirect$$serializer.INSTANCE;
            }
        }

        public AutoRedirect() {
            this((Boolean) null, (Long) null, 3, (i) null);
        }

        public /* synthetic */ AutoRedirect(int i, Boolean bool, Long l, u1 u1Var) {
            if ((i & 0) != 0) {
                k1.a(i, 0, ConfigPayload$AutoRedirect$$serializer.INSTANCE.getDescriptor());
            }
            this.allowAutoRedirect = (i & 1) == 0 ? Boolean.FALSE : bool;
            if ((i & 2) == 0) {
                this.afterClickDuration = Long.valueOf(Format.OFFSET_SAMPLE_RELATIVE);
            } else {
                this.afterClickDuration = l;
            }
        }

        public static /* synthetic */ AutoRedirect copy$default(AutoRedirect autoRedirect, Boolean bool, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = autoRedirect.allowAutoRedirect;
            }
            if ((i & 2) != 0) {
                l = autoRedirect.afterClickDuration;
            }
            return autoRedirect.copy(bool, l);
        }

        public static /* synthetic */ void getAfterClickDuration$annotations() {
        }

        public static /* synthetic */ void getAllowAutoRedirect$annotations() {
        }

        public final Boolean component1() {
            return this.allowAutoRedirect;
        }

        public final Long component2() {
            return this.afterClickDuration;
        }

        public final AutoRedirect copy(Boolean bool, Long l) {
            return new AutoRedirect(bool, l);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AutoRedirect)) {
                return false;
            }
            AutoRedirect autoRedirect = (AutoRedirect) obj;
            return p.b(this.allowAutoRedirect, autoRedirect.allowAutoRedirect) && p.b(this.afterClickDuration, autoRedirect.afterClickDuration);
        }

        public int hashCode() {
            Boolean bool = this.allowAutoRedirect;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Long l = this.afterClickDuration;
            return iHashCode + (l != null ? l.hashCode() : 0);
        }

        public String toString() {
            return "AutoRedirect(allowAutoRedirect=" + this.allowAutoRedirect + ", afterClickDuration=" + this.afterClickDuration + ')';
        }

        public static final void write$Self(AutoRedirect autoRedirect, d dVar, ti.f fVar) {
            Long l;
            p.g(autoRedirect, "self");
            p.g(dVar, "output");
            p.g(fVar, "serialDesc");
            if (dVar.h(fVar, 0) || !p.b(autoRedirect.allowAutoRedirect, Boolean.FALSE)) {
                dVar.G(fVar, 0, vi.i.a, autoRedirect.allowAutoRedirect);
            }
            if (dVar.h(fVar, 1) || (l = autoRedirect.afterClickDuration) == null || l.longValue() != Format.OFFSET_SAMPLE_RELATIVE) {
                dVar.G(fVar, 1, z0.a, autoRedirect.afterClickDuration);
            }
        }

        public final Long getAfterClickDuration() {
            return this.afterClickDuration;
        }

        public final Boolean getAllowAutoRedirect() {
            return this.allowAutoRedirect;
        }

        public AutoRedirect(Boolean bool, Long l) {
            this.allowAutoRedirect = bool;
            this.afterClickDuration = l;
        }

        public /* synthetic */ AutoRedirect(Boolean bool, Long l, int i, i iVar) {
            this((i & 1) != 0 ? Boolean.FALSE : bool, (i & 2) != 0 ? Long.valueOf(Format.OFFSET_SAMPLE_RELATIVE) : l);
        }
    }

    /* JADX INFO: compiled from: ConfigPayload.kt */
    @f
    public static final class CleverCache {
        public static final Companion Companion = new Companion(null);
        private final Integer diskPercentage;
        private final Long diskSize;
        private final Boolean enabled;

        /* JADX INFO: compiled from: ConfigPayload.kt */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(i iVar) {
                this();
            }

            public final b<CleverCache> serializer() {
                return ConfigPayload$CleverCache$$serializer.INSTANCE;
            }
        }

        public CleverCache() {
            this((Boolean) null, (Long) null, (Integer) null, 7, (i) null);
        }

        public /* synthetic */ CleverCache(int i, Boolean bool, Long l, Integer num, u1 u1Var) {
            if ((i & 0) != 0) {
                k1.a(i, 0, ConfigPayload$CleverCache$$serializer.INSTANCE.getDescriptor());
            }
            this.enabled = (i & 1) == 0 ? Boolean.FALSE : bool;
            if ((i & 2) == 0) {
                this.diskSize = 1000L;
            } else {
                this.diskSize = l;
            }
            if ((i & 4) == 0) {
                this.diskPercentage = 3;
            } else {
                this.diskPercentage = num;
            }
        }

        public static /* synthetic */ CleverCache copy$default(CleverCache cleverCache, Boolean bool, Long l, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = cleverCache.enabled;
            }
            if ((i & 2) != 0) {
                l = cleverCache.diskSize;
            }
            if ((i & 4) != 0) {
                num = cleverCache.diskPercentage;
            }
            return cleverCache.copy(bool, l, num);
        }

        public static /* synthetic */ void getDiskPercentage$annotations() {
        }

        public static /* synthetic */ void getDiskSize$annotations() {
        }

        public static /* synthetic */ void getEnabled$annotations() {
        }

        public final Boolean component1() {
            return this.enabled;
        }

        public final Long component2() {
            return this.diskSize;
        }

        public final Integer component3() {
            return this.diskPercentage;
        }

        public final CleverCache copy(Boolean bool, Long l, Integer num) {
            return new CleverCache(bool, l, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CleverCache)) {
                return false;
            }
            CleverCache cleverCache = (CleverCache) obj;
            return p.b(this.enabled, cleverCache.enabled) && p.b(this.diskSize, cleverCache.diskSize) && p.b(this.diskPercentage, cleverCache.diskPercentage);
        }

        public int hashCode() {
            Boolean bool = this.enabled;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Long l = this.diskSize;
            int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
            Integer num = this.diskPercentage;
            return iHashCode2 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "CleverCache(enabled=" + this.enabled + ", diskSize=" + this.diskSize + ", diskPercentage=" + this.diskPercentage + ')';
        }

        public static final void write$Self(CleverCache cleverCache, d dVar, ti.f fVar) {
            Long l;
            Integer num;
            p.g(cleverCache, "self");
            p.g(dVar, "output");
            p.g(fVar, "serialDesc");
            if (dVar.h(fVar, 0) || !p.b(cleverCache.enabled, Boolean.FALSE)) {
                dVar.G(fVar, 0, vi.i.a, cleverCache.enabled);
            }
            if (dVar.h(fVar, 1) || (l = cleverCache.diskSize) == null || l.longValue() != 1000) {
                dVar.G(fVar, 1, z0.a, cleverCache.diskSize);
            }
            if (dVar.h(fVar, 2) || (num = cleverCache.diskPercentage) == null || num.intValue() != 3) {
                dVar.G(fVar, 2, p0.a, cleverCache.diskPercentage);
            }
        }

        public final Integer getDiskPercentage() {
            return this.diskPercentage;
        }

        public final Long getDiskSize() {
            return this.diskSize;
        }

        public final Boolean getEnabled() {
            return this.enabled;
        }

        public CleverCache(Boolean bool, Long l, Integer num) {
            this.enabled = bool;
            this.diskSize = l;
            this.diskPercentage = num;
        }

        public /* synthetic */ CleverCache(Boolean bool, Long l, Integer num, int i, i iVar) {
            this((i & 1) != 0 ? Boolean.FALSE : bool, (i & 2) != 0 ? 1000L : l, (i & 4) != 0 ? 3 : num);
        }
    }

    /* JADX INFO: compiled from: ConfigPayload.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final b<ConfigPayload> serializer() {
            return ConfigPayload$$serializer.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: ConfigPayload.kt */
    @f
    public static final class ConfigSettings {
        public static final Companion Companion = new Companion(null);
        private final Long refreshTime;

        /* JADX INFO: compiled from: ConfigPayload.kt */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(i iVar) {
                this();
            }

            public final b<ConfigSettings> serializer() {
                return ConfigPayload$ConfigSettings$$serializer.INSTANCE;
            }
        }

        public ConfigSettings() {
            this((Long) null, 1, (i) null);
        }

        public /* synthetic */ ConfigSettings(int i, Long l, u1 u1Var) {
            if ((i & 0) != 0) {
                k1.a(i, 0, ConfigPayload$ConfigSettings$$serializer.INSTANCE.getDescriptor());
            }
            if ((i & 1) == 0) {
                this.refreshTime = null;
            } else {
                this.refreshTime = l;
            }
        }

        public static /* synthetic */ ConfigSettings copy$default(ConfigSettings configSettings, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                l = configSettings.refreshTime;
            }
            return configSettings.copy(l);
        }

        public static /* synthetic */ void getRefreshTime$annotations() {
        }

        public final Long component1() {
            return this.refreshTime;
        }

        public final ConfigSettings copy(Long l) {
            return new ConfigSettings(l);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ConfigSettings) && p.b(this.refreshTime, ((ConfigSettings) obj).refreshTime);
        }

        public int hashCode() {
            Long l = this.refreshTime;
            if (l == null) {
                return 0;
            }
            return l.hashCode();
        }

        public String toString() {
            return "ConfigSettings(refreshTime=" + this.refreshTime + ')';
        }

        public ConfigSettings(Long l) {
            this.refreshTime = l;
        }

        public static final void write$Self(ConfigSettings configSettings, d dVar, ti.f fVar) {
            p.g(configSettings, "self");
            p.g(dVar, "output");
            p.g(fVar, "serialDesc");
            boolean z = true;
            if (!dVar.h(fVar, 0) && configSettings.refreshTime == null) {
                z = false;
            }
            if (z) {
                dVar.G(fVar, 0, z0.a, configSettings.refreshTime);
            }
        }

        public final Long getRefreshTime() {
            return this.refreshTime;
        }

        public /* synthetic */ ConfigSettings(Long l, int i, i iVar) {
            this((i & 1) != 0 ? null : l);
        }
    }

    /* JADX INFO: compiled from: ConfigPayload.kt */
    @f
    public static final class Endpoints {
        public static final Companion Companion = new Companion(null);
        private final String adsEndpoint;
        private final String errorLogsEndpoint;
        private final String metricsEndpoint;
        private final String mraidEndpoint;
        private final String riEndpoint;

        /* JADX INFO: compiled from: ConfigPayload.kt */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(i iVar) {
                this();
            }

            public final b<Endpoints> serializer() {
                return ConfigPayload$Endpoints$$serializer.INSTANCE;
            }
        }

        public Endpoints() {
            this((String) null, (String) null, (String) null, (String) null, (String) null, 31, (i) null);
        }

        public /* synthetic */ Endpoints(int i, String str, String str2, String str3, String str4, String str5, u1 u1Var) {
            if ((i & 0) != 0) {
                k1.a(i, 0, ConfigPayload$Endpoints$$serializer.INSTANCE.getDescriptor());
            }
            if ((i & 1) == 0) {
                this.adsEndpoint = null;
            } else {
                this.adsEndpoint = str;
            }
            if ((i & 2) == 0) {
                this.riEndpoint = null;
            } else {
                this.riEndpoint = str2;
            }
            if ((i & 4) == 0) {
                this.errorLogsEndpoint = null;
            } else {
                this.errorLogsEndpoint = str3;
            }
            if ((i & 8) == 0) {
                this.metricsEndpoint = null;
            } else {
                this.metricsEndpoint = str4;
            }
            if ((i & 16) == 0) {
                this.mraidEndpoint = null;
            } else {
                this.mraidEndpoint = str5;
            }
        }

        public static /* synthetic */ Endpoints copy$default(Endpoints endpoints, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = endpoints.adsEndpoint;
            }
            if ((i & 2) != 0) {
                str2 = endpoints.riEndpoint;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = endpoints.errorLogsEndpoint;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = endpoints.metricsEndpoint;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = endpoints.mraidEndpoint;
            }
            return endpoints.copy(str, str6, str7, str8, str5);
        }

        public static /* synthetic */ void getAdsEndpoint$annotations() {
        }

        public static /* synthetic */ void getErrorLogsEndpoint$annotations() {
        }

        public static /* synthetic */ void getMetricsEndpoint$annotations() {
        }

        public static /* synthetic */ void getMraidEndpoint$annotations() {
        }

        public static /* synthetic */ void getRiEndpoint$annotations() {
        }

        public final String component1() {
            return this.adsEndpoint;
        }

        public final String component2() {
            return this.riEndpoint;
        }

        public final String component3() {
            return this.errorLogsEndpoint;
        }

        public final String component4() {
            return this.metricsEndpoint;
        }

        public final String component5() {
            return this.mraidEndpoint;
        }

        public final Endpoints copy(String str, String str2, String str3, String str4, String str5) {
            return new Endpoints(str, str2, str3, str4, str5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Endpoints)) {
                return false;
            }
            Endpoints endpoints = (Endpoints) obj;
            return p.b(this.adsEndpoint, endpoints.adsEndpoint) && p.b(this.riEndpoint, endpoints.riEndpoint) && p.b(this.errorLogsEndpoint, endpoints.errorLogsEndpoint) && p.b(this.metricsEndpoint, endpoints.metricsEndpoint) && p.b(this.mraidEndpoint, endpoints.mraidEndpoint);
        }

        public int hashCode() {
            String str = this.adsEndpoint;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.riEndpoint;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.errorLogsEndpoint;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.metricsEndpoint;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.mraidEndpoint;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            return "Endpoints(adsEndpoint=" + this.adsEndpoint + ", riEndpoint=" + this.riEndpoint + ", errorLogsEndpoint=" + this.errorLogsEndpoint + ", metricsEndpoint=" + this.metricsEndpoint + ", mraidEndpoint=" + this.mraidEndpoint + ')';
        }

        public Endpoints(String str, String str2, String str3, String str4, String str5) {
            this.adsEndpoint = str;
            this.riEndpoint = str2;
            this.errorLogsEndpoint = str3;
            this.metricsEndpoint = str4;
            this.mraidEndpoint = str5;
        }

        public static final void write$Self(Endpoints endpoints, d dVar, ti.f fVar) {
            p.g(endpoints, "self");
            p.g(dVar, "output");
            p.g(fVar, "serialDesc");
            if (dVar.h(fVar, 0) || endpoints.adsEndpoint != null) {
                dVar.G(fVar, 0, z1.a, endpoints.adsEndpoint);
            }
            if (dVar.h(fVar, 1) || endpoints.riEndpoint != null) {
                dVar.G(fVar, 1, z1.a, endpoints.riEndpoint);
            }
            if (dVar.h(fVar, 2) || endpoints.errorLogsEndpoint != null) {
                dVar.G(fVar, 2, z1.a, endpoints.errorLogsEndpoint);
            }
            if (dVar.h(fVar, 3) || endpoints.metricsEndpoint != null) {
                dVar.G(fVar, 3, z1.a, endpoints.metricsEndpoint);
            }
            if (dVar.h(fVar, 4) || endpoints.mraidEndpoint != null) {
                dVar.G(fVar, 4, z1.a, endpoints.mraidEndpoint);
            }
        }

        public final String getAdsEndpoint() {
            return this.adsEndpoint;
        }

        public final String getErrorLogsEndpoint() {
            return this.errorLogsEndpoint;
        }

        public final String getMetricsEndpoint() {
            return this.metricsEndpoint;
        }

        public final String getMraidEndpoint() {
            return this.mraidEndpoint;
        }

        public final String getRiEndpoint() {
            return this.riEndpoint;
        }

        public /* synthetic */ Endpoints(String str, String str2, String str3, String str4, String str5, int i, i iVar) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
        }
    }

    /* JADX INFO: compiled from: ConfigPayload.kt */
    @f
    public static final class GDPRSettings {
        public static final Companion Companion = new Companion(null);
        private final String buttonAccept;
        private final String buttonDeny;
        private final String consentMessage;
        private final String consentMessageVersion;
        private final String consentTitle;
        private final Boolean isCountryDataProtected;

        /* JADX INFO: compiled from: ConfigPayload.kt */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(i iVar) {
                this();
            }

            public final b<GDPRSettings> serializer() {
                return ConfigPayload$GDPRSettings$$serializer.INSTANCE;
            }
        }

        public GDPRSettings() {
            this((Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, 63, (i) null);
        }

        public /* synthetic */ GDPRSettings(int i, Boolean bool, String str, String str2, String str3, String str4, String str5, u1 u1Var) {
            if ((i & 0) != 0) {
                k1.a(i, 0, ConfigPayload$GDPRSettings$$serializer.INSTANCE.getDescriptor());
            }
            if ((i & 1) == 0) {
                this.isCountryDataProtected = null;
            } else {
                this.isCountryDataProtected = bool;
            }
            if ((i & 2) == 0) {
                this.consentTitle = null;
            } else {
                this.consentTitle = str;
            }
            if ((i & 4) == 0) {
                this.consentMessage = null;
            } else {
                this.consentMessage = str2;
            }
            if ((i & 8) == 0) {
                this.consentMessageVersion = null;
            } else {
                this.consentMessageVersion = str3;
            }
            if ((i & 16) == 0) {
                this.buttonAccept = null;
            } else {
                this.buttonAccept = str4;
            }
            if ((i & 32) == 0) {
                this.buttonDeny = null;
            } else {
                this.buttonDeny = str5;
            }
        }

        public static /* synthetic */ GDPRSettings copy$default(GDPRSettings gDPRSettings, Boolean bool, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = gDPRSettings.isCountryDataProtected;
            }
            if ((i & 2) != 0) {
                str = gDPRSettings.consentTitle;
            }
            String str6 = str;
            if ((i & 4) != 0) {
                str2 = gDPRSettings.consentMessage;
            }
            String str7 = str2;
            if ((i & 8) != 0) {
                str3 = gDPRSettings.consentMessageVersion;
            }
            String str8 = str3;
            if ((i & 16) != 0) {
                str4 = gDPRSettings.buttonAccept;
            }
            String str9 = str4;
            if ((i & 32) != 0) {
                str5 = gDPRSettings.buttonDeny;
            }
            return gDPRSettings.copy(bool, str6, str7, str8, str9, str5);
        }

        public static /* synthetic */ void getButtonAccept$annotations() {
        }

        public static /* synthetic */ void getButtonDeny$annotations() {
        }

        public static /* synthetic */ void getConsentMessage$annotations() {
        }

        public static /* synthetic */ void getConsentMessageVersion$annotations() {
        }

        public static /* synthetic */ void getConsentTitle$annotations() {
        }

        public static /* synthetic */ void isCountryDataProtected$annotations() {
        }

        public final Boolean component1() {
            return this.isCountryDataProtected;
        }

        public final String component2() {
            return this.consentTitle;
        }

        public final String component3() {
            return this.consentMessage;
        }

        public final String component4() {
            return this.consentMessageVersion;
        }

        public final String component5() {
            return this.buttonAccept;
        }

        public final String component6() {
            return this.buttonDeny;
        }

        public final GDPRSettings copy(Boolean bool, String str, String str2, String str3, String str4, String str5) {
            return new GDPRSettings(bool, str, str2, str3, str4, str5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GDPRSettings)) {
                return false;
            }
            GDPRSettings gDPRSettings = (GDPRSettings) obj;
            return p.b(this.isCountryDataProtected, gDPRSettings.isCountryDataProtected) && p.b(this.consentTitle, gDPRSettings.consentTitle) && p.b(this.consentMessage, gDPRSettings.consentMessage) && p.b(this.consentMessageVersion, gDPRSettings.consentMessageVersion) && p.b(this.buttonAccept, gDPRSettings.buttonAccept) && p.b(this.buttonDeny, gDPRSettings.buttonDeny);
        }

        public int hashCode() {
            Boolean bool = this.isCountryDataProtected;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            String str = this.consentTitle;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.consentMessage;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.consentMessageVersion;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.buttonAccept;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.buttonDeny;
            return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            return "GDPRSettings(isCountryDataProtected=" + this.isCountryDataProtected + ", consentTitle=" + this.consentTitle + ", consentMessage=" + this.consentMessage + ", consentMessageVersion=" + this.consentMessageVersion + ", buttonAccept=" + this.buttonAccept + ", buttonDeny=" + this.buttonDeny + ')';
        }

        public GDPRSettings(Boolean bool, String str, String str2, String str3, String str4, String str5) {
            this.isCountryDataProtected = bool;
            this.consentTitle = str;
            this.consentMessage = str2;
            this.consentMessageVersion = str3;
            this.buttonAccept = str4;
            this.buttonDeny = str5;
        }

        public static final void write$Self(GDPRSettings gDPRSettings, d dVar, ti.f fVar) {
            p.g(gDPRSettings, "self");
            p.g(dVar, "output");
            p.g(fVar, "serialDesc");
            if (dVar.h(fVar, 0) || gDPRSettings.isCountryDataProtected != null) {
                dVar.G(fVar, 0, vi.i.a, gDPRSettings.isCountryDataProtected);
            }
            if (dVar.h(fVar, 1) || gDPRSettings.consentTitle != null) {
                dVar.G(fVar, 1, z1.a, gDPRSettings.consentTitle);
            }
            if (dVar.h(fVar, 2) || gDPRSettings.consentMessage != null) {
                dVar.G(fVar, 2, z1.a, gDPRSettings.consentMessage);
            }
            if (dVar.h(fVar, 3) || gDPRSettings.consentMessageVersion != null) {
                dVar.G(fVar, 3, z1.a, gDPRSettings.consentMessageVersion);
            }
            if (dVar.h(fVar, 4) || gDPRSettings.buttonAccept != null) {
                dVar.G(fVar, 4, z1.a, gDPRSettings.buttonAccept);
            }
            if (dVar.h(fVar, 5) || gDPRSettings.buttonDeny != null) {
                dVar.G(fVar, 5, z1.a, gDPRSettings.buttonDeny);
            }
        }

        public final String getButtonAccept() {
            return this.buttonAccept;
        }

        public final String getButtonDeny() {
            return this.buttonDeny;
        }

        public final String getConsentMessage() {
            return this.consentMessage;
        }

        public final String getConsentMessageVersion() {
            return this.consentMessageVersion;
        }

        public final String getConsentTitle() {
            return this.consentTitle;
        }

        public final Boolean isCountryDataProtected() {
            return this.isCountryDataProtected;
        }

        public /* synthetic */ GDPRSettings(Boolean bool, String str, String str2, String str3, String str4, String str5, int i, i iVar) {
            this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5);
        }
    }

    /* JADX INFO: compiled from: ConfigPayload.kt */
    @f
    public static final class IABSettings {
        public static final Companion Companion = new Companion(null);
        private final Integer tcfStatus;

        /* JADX INFO: compiled from: ConfigPayload.kt */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(i iVar) {
                this();
            }

            public final b<IABSettings> serializer() {
                return ConfigPayload$IABSettings$$serializer.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: ConfigPayload.kt */
        public enum TcfStatus {
            ALLOW_ID(0),
            DISABLE_ID(1),
            LEGACY(2);

            public static final Companion Companion = new Companion(null);
            private static final Map<Integer, TcfStatus> rawValueMap;
            private final int rawValue;

            /* JADX INFO: compiled from: ConfigPayload.kt */
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(i iVar) {
                    this();
                }

                public final TcfStatus fromRawValue(Integer num) {
                    return (TcfStatus) TcfStatus.rawValueMap.get(num);
                }
            }

            static {
                TcfStatus[] tcfStatusArrValues = values();
                LinkedHashMap linkedHashMap = new LinkedHashMap(ci.i.b(k0.e(tcfStatusArrValues.length), 16));
                for (TcfStatus tcfStatus : tcfStatusArrValues) {
                    linkedHashMap.put(Integer.valueOf(tcfStatus.rawValue), tcfStatus);
                }
                rawValueMap = linkedHashMap;
            }

            public final int getRawValue() {
                return this.rawValue;
            }

            TcfStatus(int i) {
                this.rawValue = i;
            }
        }

        public IABSettings() {
            this((Integer) null, 1, (i) null);
        }

        public /* synthetic */ IABSettings(int i, Integer num, u1 u1Var) {
            if ((i & 0) != 0) {
                k1.a(i, 0, ConfigPayload$IABSettings$$serializer.INSTANCE.getDescriptor());
            }
            if ((i & 1) == 0) {
                this.tcfStatus = null;
            } else {
                this.tcfStatus = num;
            }
        }

        public static /* synthetic */ IABSettings copy$default(IABSettings iABSettings, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                num = iABSettings.tcfStatus;
            }
            return iABSettings.copy(num);
        }

        public static /* synthetic */ void getTcfStatus$annotations() {
        }

        public final Integer component1() {
            return this.tcfStatus;
        }

        public final IABSettings copy(Integer num) {
            return new IABSettings(num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof IABSettings) && p.b(this.tcfStatus, ((IABSettings) obj).tcfStatus);
        }

        public int hashCode() {
            Integer num = this.tcfStatus;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        public String toString() {
            return "IABSettings(tcfStatus=" + this.tcfStatus + ')';
        }

        public IABSettings(Integer num) {
            this.tcfStatus = num;
        }

        public static final void write$Self(IABSettings iABSettings, d dVar, ti.f fVar) {
            p.g(iABSettings, "self");
            p.g(dVar, "output");
            p.g(fVar, "serialDesc");
            boolean z = true;
            if (!dVar.h(fVar, 0) && iABSettings.tcfStatus == null) {
                z = false;
            }
            if (z) {
                dVar.G(fVar, 0, p0.a, iABSettings.tcfStatus);
            }
        }

        public final Integer getTcfStatus() {
            return this.tcfStatus;
        }

        public /* synthetic */ IABSettings(Integer num, int i, i iVar) {
            this((i & 1) != 0 ? null : num);
        }
    }

    /* JADX INFO: compiled from: ConfigPayload.kt */
    @f
    public static final class LogMetricsSettings {
        public static final Companion Companion = new Companion(null);
        private final Integer errorLogLevel;
        private final Boolean metricsEnabled;

        /* JADX INFO: compiled from: ConfigPayload.kt */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(i iVar) {
                this();
            }

            public final b<LogMetricsSettings> serializer() {
                return ConfigPayload$LogMetricsSettings$$serializer.INSTANCE;
            }
        }

        public LogMetricsSettings() {
            this((Integer) null, (Boolean) null, 3, (i) null);
        }

        public /* synthetic */ LogMetricsSettings(int i, Integer num, Boolean bool, u1 u1Var) {
            if ((i & 0) != 0) {
                k1.a(i, 0, ConfigPayload$LogMetricsSettings$$serializer.INSTANCE.getDescriptor());
            }
            if ((i & 1) == 0) {
                this.errorLogLevel = null;
            } else {
                this.errorLogLevel = num;
            }
            if ((i & 2) == 0) {
                this.metricsEnabled = null;
            } else {
                this.metricsEnabled = bool;
            }
        }

        public static /* synthetic */ LogMetricsSettings copy$default(LogMetricsSettings logMetricsSettings, Integer num, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                num = logMetricsSettings.errorLogLevel;
            }
            if ((i & 2) != 0) {
                bool = logMetricsSettings.metricsEnabled;
            }
            return logMetricsSettings.copy(num, bool);
        }

        public static /* synthetic */ void getErrorLogLevel$annotations() {
        }

        public static /* synthetic */ void getMetricsEnabled$annotations() {
        }

        public final Integer component1() {
            return this.errorLogLevel;
        }

        public final Boolean component2() {
            return this.metricsEnabled;
        }

        public final LogMetricsSettings copy(Integer num, Boolean bool) {
            return new LogMetricsSettings(num, bool);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LogMetricsSettings)) {
                return false;
            }
            LogMetricsSettings logMetricsSettings = (LogMetricsSettings) obj;
            return p.b(this.errorLogLevel, logMetricsSettings.errorLogLevel) && p.b(this.metricsEnabled, logMetricsSettings.metricsEnabled);
        }

        public int hashCode() {
            Integer num = this.errorLogLevel;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Boolean bool = this.metricsEnabled;
            return iHashCode + (bool != null ? bool.hashCode() : 0);
        }

        public String toString() {
            return "LogMetricsSettings(errorLogLevel=" + this.errorLogLevel + ", metricsEnabled=" + this.metricsEnabled + ')';
        }

        public LogMetricsSettings(Integer num, Boolean bool) {
            this.errorLogLevel = num;
            this.metricsEnabled = bool;
        }

        public static final void write$Self(LogMetricsSettings logMetricsSettings, d dVar, ti.f fVar) {
            p.g(logMetricsSettings, "self");
            p.g(dVar, "output");
            p.g(fVar, "serialDesc");
            if (dVar.h(fVar, 0) || logMetricsSettings.errorLogLevel != null) {
                dVar.G(fVar, 0, p0.a, logMetricsSettings.errorLogLevel);
            }
            if (dVar.h(fVar, 1) || logMetricsSettings.metricsEnabled != null) {
                dVar.G(fVar, 1, vi.i.a, logMetricsSettings.metricsEnabled);
            }
        }

        public final Integer getErrorLogLevel() {
            return this.errorLogLevel;
        }

        public final Boolean getMetricsEnabled() {
            return this.metricsEnabled;
        }

        public /* synthetic */ LogMetricsSettings(Integer num, Boolean bool, int i, i iVar) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : bool);
        }
    }

    /* JADX INFO: compiled from: ConfigPayload.kt */
    @f
    public static final class UserPrivacy {
        public static final Companion Companion = new Companion(null);
        private final GDPRSettings gdpr;
        private final IABSettings iab;

        /* JADX INFO: compiled from: ConfigPayload.kt */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(i iVar) {
                this();
            }

            public final b<UserPrivacy> serializer() {
                return ConfigPayload$UserPrivacy$$serializer.INSTANCE;
            }
        }

        public UserPrivacy() {
            this((GDPRSettings) null, (IABSettings) null, 3, (i) null);
        }

        public /* synthetic */ UserPrivacy(int i, GDPRSettings gDPRSettings, IABSettings iABSettings, u1 u1Var) {
            if ((i & 0) != 0) {
                k1.a(i, 0, ConfigPayload$UserPrivacy$$serializer.INSTANCE.getDescriptor());
            }
            if ((i & 1) == 0) {
                this.gdpr = null;
            } else {
                this.gdpr = gDPRSettings;
            }
            if ((i & 2) == 0) {
                this.iab = null;
            } else {
                this.iab = iABSettings;
            }
        }

        public static /* synthetic */ UserPrivacy copy$default(UserPrivacy userPrivacy, GDPRSettings gDPRSettings, IABSettings iABSettings, int i, Object obj) {
            if ((i & 1) != 0) {
                gDPRSettings = userPrivacy.gdpr;
            }
            if ((i & 2) != 0) {
                iABSettings = userPrivacy.iab;
            }
            return userPrivacy.copy(gDPRSettings, iABSettings);
        }

        public static /* synthetic */ void getGdpr$annotations() {
        }

        public static /* synthetic */ void getIab$annotations() {
        }

        public final GDPRSettings component1() {
            return this.gdpr;
        }

        public final IABSettings component2() {
            return this.iab;
        }

        public final UserPrivacy copy(GDPRSettings gDPRSettings, IABSettings iABSettings) {
            return new UserPrivacy(gDPRSettings, iABSettings);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UserPrivacy)) {
                return false;
            }
            UserPrivacy userPrivacy = (UserPrivacy) obj;
            return p.b(this.gdpr, userPrivacy.gdpr) && p.b(this.iab, userPrivacy.iab);
        }

        public int hashCode() {
            GDPRSettings gDPRSettings = this.gdpr;
            int iHashCode = (gDPRSettings == null ? 0 : gDPRSettings.hashCode()) * 31;
            IABSettings iABSettings = this.iab;
            return iHashCode + (iABSettings != null ? iABSettings.hashCode() : 0);
        }

        public String toString() {
            return "UserPrivacy(gdpr=" + this.gdpr + ", iab=" + this.iab + ')';
        }

        public UserPrivacy(GDPRSettings gDPRSettings, IABSettings iABSettings) {
            this.gdpr = gDPRSettings;
            this.iab = iABSettings;
        }

        public static final void write$Self(UserPrivacy userPrivacy, d dVar, ti.f fVar) {
            p.g(userPrivacy, "self");
            p.g(dVar, "output");
            p.g(fVar, "serialDesc");
            if (dVar.h(fVar, 0) || userPrivacy.gdpr != null) {
                dVar.G(fVar, 0, ConfigPayload$GDPRSettings$$serializer.INSTANCE, userPrivacy.gdpr);
            }
            if (dVar.h(fVar, 1) || userPrivacy.iab != null) {
                dVar.G(fVar, 1, ConfigPayload$IABSettings$$serializer.INSTANCE, userPrivacy.iab);
            }
        }

        public final GDPRSettings getGdpr() {
            return this.gdpr;
        }

        public final IABSettings getIab() {
            return this.iab;
        }

        public /* synthetic */ UserPrivacy(GDPRSettings gDPRSettings, IABSettings iABSettings, int i, i iVar) {
            this((i & 1) != 0 ? null : gDPRSettings, (i & 2) != 0 ? null : iABSettings);
        }
    }

    public ConfigPayload() {
        this((CleverCache) null, (ConfigSettings) null, (Endpoints) null, (LogMetricsSettings) null, (List) null, (UserPrivacy) null, (String) null, (Boolean) null, (Boolean) null, (Integer) null, (Boolean) null, (Integer) null, (Boolean) null, (Boolean) null, (Boolean) null, (Long) null, (AutoRedirect) null, (Boolean) null, (Boolean) null, 524287, (i) null);
    }

    public /* synthetic */ ConfigPayload(int i, CleverCache cleverCache, ConfigSettings configSettings, Endpoints endpoints, LogMetricsSettings logMetricsSettings, List list, UserPrivacy userPrivacy, String str, Boolean bool, Boolean bool2, Integer num, Boolean bool3, Integer num2, Boolean bool4, Boolean bool5, Boolean bool6, Long l, AutoRedirect autoRedirect, Boolean bool7, Boolean bool8, u1 u1Var) {
        if ((i & 0) != 0) {
            k1.a(i, 0, ConfigPayload$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.cleverCache = null;
        } else {
            this.cleverCache = cleverCache;
        }
        if ((i & 2) == 0) {
            this.configSettings = null;
        } else {
            this.configSettings = configSettings;
        }
        if ((i & 4) == 0) {
            this.endpoints = null;
        } else {
            this.endpoints = endpoints;
        }
        if ((i & 8) == 0) {
            this.logMetricsSettings = null;
        } else {
            this.logMetricsSettings = logMetricsSettings;
        }
        if ((i & 16) == 0) {
            this.placements = null;
        } else {
            this.placements = list;
        }
        if ((i & 32) == 0) {
            this.userPrivacy = null;
        } else {
            this.userPrivacy = userPrivacy;
        }
        if ((i & 64) == 0) {
            this.configExtension = null;
        } else {
            this.configExtension = str;
        }
        this.disableAdId = (i & 128) == 0 ? Boolean.TRUE : bool;
        if ((i & 256) == 0) {
            this.isReportIncentivizedEnabled = null;
        } else {
            this.isReportIncentivizedEnabled = bool2;
        }
        if ((i & 512) == 0) {
            this.sessionTimeout = null;
        } else {
            this.sessionTimeout = num;
        }
        if ((i & 1024) == 0) {
            this.waitForConnectivityForTPAT = null;
        } else {
            this.waitForConnectivityForTPAT = bool3;
        }
        if ((i & 2048) == 0) {
            this.signalSessionTimeout = null;
        } else {
            this.signalSessionTimeout = num2;
        }
        if ((i & 4096) == 0) {
            this.signalsDisabled = null;
        } else {
            this.signalsDisabled = bool4;
        }
        if ((i & 8192) == 0) {
            this.fpdEnabled = null;
        } else {
            this.fpdEnabled = bool5;
        }
        if ((i & 16384) == 0) {
            this.rtaDebugging = null;
        } else {
            this.rtaDebugging = bool6;
        }
        if ((32768 & i) == 0) {
            this.configLastValidatedTimestamp = null;
        } else {
            this.configLastValidatedTimestamp = l;
        }
        if ((65536 & i) == 0) {
            this.autoRedirect = null;
        } else {
            this.autoRedirect = autoRedirect;
        }
        if ((131072 & i) == 0) {
            this.retryPriorityTPATs = null;
        } else {
            this.retryPriorityTPATs = bool7;
        }
        if ((i & 262144) == 0) {
            this.enableOT = null;
        } else {
            this.enableOT = bool8;
        }
    }

    public static /* synthetic */ void getAutoRedirect$annotations() {
    }

    public static /* synthetic */ void getCleverCache$annotations() {
    }

    public static /* synthetic */ void getConfigExtension$annotations() {
    }

    public static /* synthetic */ void getConfigLastValidatedTimestamp$annotations() {
    }

    public static /* synthetic */ void getConfigSettings$annotations() {
    }

    public static /* synthetic */ void getDisableAdId$annotations() {
    }

    public static /* synthetic */ void getEnableOT$annotations() {
    }

    public static /* synthetic */ void getEndpoints$annotations() {
    }

    public static /* synthetic */ void getFpdEnabled$annotations() {
    }

    public static /* synthetic */ void getLogMetricsSettings$annotations() {
    }

    public static /* synthetic */ void getPlacements$annotations() {
    }

    public static /* synthetic */ void getRetryPriorityTPATs$annotations() {
    }

    public static /* synthetic */ void getRtaDebugging$annotations() {
    }

    public static /* synthetic */ void getSessionTimeout$annotations() {
    }

    public static /* synthetic */ void getSignalSessionTimeout$annotations() {
    }

    public static /* synthetic */ void getSignalsDisabled$annotations() {
    }

    public static /* synthetic */ void getUserPrivacy$annotations() {
    }

    public static /* synthetic */ void getWaitForConnectivityForTPAT$annotations() {
    }

    public static /* synthetic */ void isReportIncentivizedEnabled$annotations() {
    }

    public final CleverCache component1() {
        return this.cleverCache;
    }

    public final Integer component10() {
        return this.sessionTimeout;
    }

    public final Boolean component11() {
        return this.waitForConnectivityForTPAT;
    }

    public final Integer component12() {
        return this.signalSessionTimeout;
    }

    public final Boolean component13() {
        return this.signalsDisabled;
    }

    public final Boolean component14() {
        return this.fpdEnabled;
    }

    public final Boolean component15() {
        return this.rtaDebugging;
    }

    public final Long component16() {
        return this.configLastValidatedTimestamp;
    }

    public final AutoRedirect component17() {
        return this.autoRedirect;
    }

    public final Boolean component18() {
        return this.retryPriorityTPATs;
    }

    public final Boolean component19() {
        return this.enableOT;
    }

    public final ConfigSettings component2() {
        return this.configSettings;
    }

    public final Endpoints component3() {
        return this.endpoints;
    }

    public final LogMetricsSettings component4() {
        return this.logMetricsSettings;
    }

    public final List<Placement> component5() {
        return this.placements;
    }

    public final UserPrivacy component6() {
        return this.userPrivacy;
    }

    public final String component7() {
        return this.configExtension;
    }

    public final Boolean component8() {
        return this.disableAdId;
    }

    public final Boolean component9() {
        return this.isReportIncentivizedEnabled;
    }

    public final ConfigPayload copy(CleverCache cleverCache, ConfigSettings configSettings, Endpoints endpoints, LogMetricsSettings logMetricsSettings, List<Placement> list, UserPrivacy userPrivacy, String str, Boolean bool, Boolean bool2, Integer num, Boolean bool3, Integer num2, Boolean bool4, Boolean bool5, Boolean bool6, Long l, AutoRedirect autoRedirect, Boolean bool7, Boolean bool8) {
        return new ConfigPayload(cleverCache, configSettings, endpoints, logMetricsSettings, list, userPrivacy, str, bool, bool2, num, bool3, num2, bool4, bool5, bool6, l, autoRedirect, bool7, bool8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigPayload)) {
            return false;
        }
        ConfigPayload configPayload = (ConfigPayload) obj;
        return p.b(this.cleverCache, configPayload.cleverCache) && p.b(this.configSettings, configPayload.configSettings) && p.b(this.endpoints, configPayload.endpoints) && p.b(this.logMetricsSettings, configPayload.logMetricsSettings) && p.b(this.placements, configPayload.placements) && p.b(this.userPrivacy, configPayload.userPrivacy) && p.b(this.configExtension, configPayload.configExtension) && p.b(this.disableAdId, configPayload.disableAdId) && p.b(this.isReportIncentivizedEnabled, configPayload.isReportIncentivizedEnabled) && p.b(this.sessionTimeout, configPayload.sessionTimeout) && p.b(this.waitForConnectivityForTPAT, configPayload.waitForConnectivityForTPAT) && p.b(this.signalSessionTimeout, configPayload.signalSessionTimeout) && p.b(this.signalsDisabled, configPayload.signalsDisabled) && p.b(this.fpdEnabled, configPayload.fpdEnabled) && p.b(this.rtaDebugging, configPayload.rtaDebugging) && p.b(this.configLastValidatedTimestamp, configPayload.configLastValidatedTimestamp) && p.b(this.autoRedirect, configPayload.autoRedirect) && p.b(this.retryPriorityTPATs, configPayload.retryPriorityTPATs) && p.b(this.enableOT, configPayload.enableOT);
    }

    public int hashCode() {
        CleverCache cleverCache = this.cleverCache;
        int iHashCode = (cleverCache == null ? 0 : cleverCache.hashCode()) * 31;
        ConfigSettings configSettings = this.configSettings;
        int iHashCode2 = (iHashCode + (configSettings == null ? 0 : configSettings.hashCode())) * 31;
        Endpoints endpoints = this.endpoints;
        int iHashCode3 = (iHashCode2 + (endpoints == null ? 0 : endpoints.hashCode())) * 31;
        LogMetricsSettings logMetricsSettings = this.logMetricsSettings;
        int iHashCode4 = (iHashCode3 + (logMetricsSettings == null ? 0 : logMetricsSettings.hashCode())) * 31;
        List<Placement> list = this.placements;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        UserPrivacy userPrivacy = this.userPrivacy;
        int iHashCode6 = (iHashCode5 + (userPrivacy == null ? 0 : userPrivacy.hashCode())) * 31;
        String str = this.configExtension;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.disableAdId;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isReportIncentivizedEnabled;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.sessionTimeout;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool3 = this.waitForConnectivityForTPAT;
        int iHashCode11 = (iHashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num2 = this.signalSessionTimeout;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool4 = this.signalsDisabled;
        int iHashCode13 = (iHashCode12 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.fpdEnabled;
        int iHashCode14 = (iHashCode13 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.rtaDebugging;
        int iHashCode15 = (iHashCode14 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Long l = this.configLastValidatedTimestamp;
        int iHashCode16 = (iHashCode15 + (l == null ? 0 : l.hashCode())) * 31;
        AutoRedirect autoRedirect = this.autoRedirect;
        int iHashCode17 = (iHashCode16 + (autoRedirect == null ? 0 : autoRedirect.hashCode())) * 31;
        Boolean bool7 = this.retryPriorityTPATs;
        int iHashCode18 = (iHashCode17 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.enableOT;
        return iHashCode18 + (bool8 != null ? bool8.hashCode() : 0);
    }

    public String toString() {
        return "ConfigPayload(cleverCache=" + this.cleverCache + ", configSettings=" + this.configSettings + ", endpoints=" + this.endpoints + ", logMetricsSettings=" + this.logMetricsSettings + ", placements=" + this.placements + ", userPrivacy=" + this.userPrivacy + ", configExtension=" + this.configExtension + ", disableAdId=" + this.disableAdId + ", isReportIncentivizedEnabled=" + this.isReportIncentivizedEnabled + ", sessionTimeout=" + this.sessionTimeout + ", waitForConnectivityForTPAT=" + this.waitForConnectivityForTPAT + ", signalSessionTimeout=" + this.signalSessionTimeout + ", signalsDisabled=" + this.signalsDisabled + ", fpdEnabled=" + this.fpdEnabled + ", rtaDebugging=" + this.rtaDebugging + ", configLastValidatedTimestamp=" + this.configLastValidatedTimestamp + ", autoRedirect=" + this.autoRedirect + ", retryPriorityTPATs=" + this.retryPriorityTPATs + ", enableOT=" + this.enableOT + ')';
    }

    public static final void write$Self(ConfigPayload configPayload, d dVar, ti.f fVar) {
        p.g(configPayload, "self");
        p.g(dVar, "output");
        p.g(fVar, "serialDesc");
        if (dVar.h(fVar, 0) || configPayload.cleverCache != null) {
            dVar.G(fVar, 0, ConfigPayload$CleverCache$$serializer.INSTANCE, configPayload.cleverCache);
        }
        if (dVar.h(fVar, 1) || configPayload.configSettings != null) {
            dVar.G(fVar, 1, ConfigPayload$ConfigSettings$$serializer.INSTANCE, configPayload.configSettings);
        }
        if (dVar.h(fVar, 2) || configPayload.endpoints != null) {
            dVar.G(fVar, 2, ConfigPayload$Endpoints$$serializer.INSTANCE, configPayload.endpoints);
        }
        if (dVar.h(fVar, 3) || configPayload.logMetricsSettings != null) {
            dVar.G(fVar, 3, ConfigPayload$LogMetricsSettings$$serializer.INSTANCE, configPayload.logMetricsSettings);
        }
        if (dVar.h(fVar, 4) || configPayload.placements != null) {
            dVar.G(fVar, 4, new vi.f(Placement$$serializer.INSTANCE), configPayload.placements);
        }
        if (dVar.h(fVar, 5) || configPayload.userPrivacy != null) {
            dVar.G(fVar, 5, ConfigPayload$UserPrivacy$$serializer.INSTANCE, configPayload.userPrivacy);
        }
        if (dVar.h(fVar, 6) || configPayload.configExtension != null) {
            dVar.G(fVar, 6, z1.a, configPayload.configExtension);
        }
        if (dVar.h(fVar, 7) || !p.b(configPayload.disableAdId, Boolean.TRUE)) {
            dVar.G(fVar, 7, vi.i.a, configPayload.disableAdId);
        }
        if (dVar.h(fVar, 8) || configPayload.isReportIncentivizedEnabled != null) {
            dVar.G(fVar, 8, vi.i.a, configPayload.isReportIncentivizedEnabled);
        }
        if (dVar.h(fVar, 9) || configPayload.sessionTimeout != null) {
            dVar.G(fVar, 9, p0.a, configPayload.sessionTimeout);
        }
        if (dVar.h(fVar, 10) || configPayload.waitForConnectivityForTPAT != null) {
            dVar.G(fVar, 10, vi.i.a, configPayload.waitForConnectivityForTPAT);
        }
        if (dVar.h(fVar, 11) || configPayload.signalSessionTimeout != null) {
            dVar.G(fVar, 11, p0.a, configPayload.signalSessionTimeout);
        }
        if (dVar.h(fVar, 12) || configPayload.signalsDisabled != null) {
            dVar.G(fVar, 12, vi.i.a, configPayload.signalsDisabled);
        }
        if (dVar.h(fVar, 13) || configPayload.fpdEnabled != null) {
            dVar.G(fVar, 13, vi.i.a, configPayload.fpdEnabled);
        }
        if (dVar.h(fVar, 14) || configPayload.rtaDebugging != null) {
            dVar.G(fVar, 14, vi.i.a, configPayload.rtaDebugging);
        }
        if (dVar.h(fVar, 15) || configPayload.configLastValidatedTimestamp != null) {
            dVar.G(fVar, 15, z0.a, configPayload.configLastValidatedTimestamp);
        }
        if (dVar.h(fVar, 16) || configPayload.autoRedirect != null) {
            dVar.G(fVar, 16, ConfigPayload$AutoRedirect$$serializer.INSTANCE, configPayload.autoRedirect);
        }
        if (dVar.h(fVar, 17) || configPayload.retryPriorityTPATs != null) {
            dVar.G(fVar, 17, vi.i.a, configPayload.retryPriorityTPATs);
        }
        if (dVar.h(fVar, 18) || configPayload.enableOT != null) {
            dVar.G(fVar, 18, vi.i.a, configPayload.enableOT);
        }
    }

    public final AutoRedirect getAutoRedirect() {
        return this.autoRedirect;
    }

    public final CleverCache getCleverCache() {
        return this.cleverCache;
    }

    public final String getConfigExtension() {
        return this.configExtension;
    }

    public final Long getConfigLastValidatedTimestamp() {
        return this.configLastValidatedTimestamp;
    }

    public final ConfigSettings getConfigSettings() {
        return this.configSettings;
    }

    public final Boolean getDisableAdId() {
        return this.disableAdId;
    }

    public final Boolean getEnableOT() {
        return this.enableOT;
    }

    public final Endpoints getEndpoints() {
        return this.endpoints;
    }

    public final Boolean getFpdEnabled() {
        return this.fpdEnabled;
    }

    public final LogMetricsSettings getLogMetricsSettings() {
        return this.logMetricsSettings;
    }

    public final List<Placement> getPlacements() {
        return this.placements;
    }

    public final Boolean getRetryPriorityTPATs() {
        return this.retryPriorityTPATs;
    }

    public final Boolean getRtaDebugging() {
        return this.rtaDebugging;
    }

    public final Integer getSessionTimeout() {
        return this.sessionTimeout;
    }

    public final Integer getSignalSessionTimeout() {
        return this.signalSessionTimeout;
    }

    public final Boolean getSignalsDisabled() {
        return this.signalsDisabled;
    }

    public final UserPrivacy getUserPrivacy() {
        return this.userPrivacy;
    }

    public final Boolean getWaitForConnectivityForTPAT() {
        return this.waitForConnectivityForTPAT;
    }

    public final Boolean isReportIncentivizedEnabled() {
        return this.isReportIncentivizedEnabled;
    }

    public final void setAutoRedirect(AutoRedirect autoRedirect) {
        this.autoRedirect = autoRedirect;
    }

    public final void setConfigLastValidatedTimestamp(Long l) {
        this.configLastValidatedTimestamp = l;
    }

    public final void setEnableOT(Boolean bool) {
        this.enableOT = bool;
    }

    public final void setRetryPriorityTPATs(Boolean bool) {
        this.retryPriorityTPATs = bool;
    }

    public ConfigPayload(CleverCache cleverCache, ConfigSettings configSettings, Endpoints endpoints, LogMetricsSettings logMetricsSettings, List<Placement> list, UserPrivacy userPrivacy, String str, Boolean bool, Boolean bool2, Integer num, Boolean bool3, Integer num2, Boolean bool4, Boolean bool5, Boolean bool6, Long l, AutoRedirect autoRedirect, Boolean bool7, Boolean bool8) {
        this.cleverCache = cleverCache;
        this.configSettings = configSettings;
        this.endpoints = endpoints;
        this.logMetricsSettings = logMetricsSettings;
        this.placements = list;
        this.userPrivacy = userPrivacy;
        this.configExtension = str;
        this.disableAdId = bool;
        this.isReportIncentivizedEnabled = bool2;
        this.sessionTimeout = num;
        this.waitForConnectivityForTPAT = bool3;
        this.signalSessionTimeout = num2;
        this.signalsDisabled = bool4;
        this.fpdEnabled = bool5;
        this.rtaDebugging = bool6;
        this.configLastValidatedTimestamp = l;
        this.autoRedirect = autoRedirect;
        this.retryPriorityTPATs = bool7;
        this.enableOT = bool8;
    }

    public /* synthetic */ ConfigPayload(CleverCache cleverCache, ConfigSettings configSettings, Endpoints endpoints, LogMetricsSettings logMetricsSettings, List list, UserPrivacy userPrivacy, String str, Boolean bool, Boolean bool2, Integer num, Boolean bool3, Integer num2, Boolean bool4, Boolean bool5, Boolean bool6, Long l, AutoRedirect autoRedirect, Boolean bool7, Boolean bool8, int i, i iVar) {
        this((i & 1) != 0 ? null : cleverCache, (i & 2) != 0 ? null : configSettings, (i & 4) != 0 ? null : endpoints, (i & 8) != 0 ? null : logMetricsSettings, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : userPrivacy, (i & 64) != 0 ? null : str, (i & 128) != 0 ? Boolean.TRUE : bool, (i & 256) != 0 ? null : bool2, (i & 512) != 0 ? null : num, (i & 1024) != 0 ? null : bool3, (i & 2048) != 0 ? null : num2, (i & 4096) != 0 ? null : bool4, (i & 8192) != 0 ? null : bool5, (i & 16384) != 0 ? null : bool6, (i & 32768) != 0 ? null : l, (i & 65536) != 0 ? null : autoRedirect, (i & 131072) != 0 ? null : bool7, (i & 262144) != 0 ? null : bool8);
    }
}
