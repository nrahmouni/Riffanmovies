package com.inmobi.sdk;

import a7.b;
import a7.c;
import a7.d;
import android.content.Context;
import android.location.Location;
import android.os.SystemClock;
import androidx.annotation.Size;
import androidx.annotation.UiThread;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
import com.inmobi.media.E3;
import com.inmobi.media.Fc;
import com.inmobi.media.I2;
import com.inmobi.media.I6;
import com.inmobi.media.Jc;
import com.inmobi.media.K2;
import com.inmobi.media.Kb;
import com.inmobi.media.P9;
import com.inmobi.media.Tc;
import com.inmobi.media.Zb;
import com.inmobi.media.aa;
import com.inmobi.media.c5;
import com.inmobi.media.ca;
import com.inmobi.media.d6;
import com.inmobi.media.e6;
import com.inmobi.media.fc;
import com.inmobi.media.i7;
import com.inmobi.media.ic;
import com.inmobi.media.j6;
import com.inmobi.media.mc;
import com.inmobi.media.n5;
import com.inmobi.media.o5;
import com.inmobi.media.t4;
import com.inmobi.media.w5;
import com.inmobi.unifiedId.InMobiUnifiedIdService;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class InMobiSdk {
    public static final String IM_GDPR_CONSENT_AVAILABLE = "gdpr_consent_available";
    public static final String IM_GDPR_CONSENT_GDPR_APPLIES = "gdpr";
    public static final String IM_GDPR_CONSENT_IAB = "gdpr_consent";
    public static final InMobiSdk INSTANCE = new InMobiSdk();

    public enum AgeGroup {
        BELOW_18("below18"),
        BETWEEN_18_AND_24("between18and24"),
        BETWEEN_25_AND_29("between25and29"),
        BETWEEN_30_AND_34("between30and34"),
        BETWEEN_35_AND_44("between35and44"),
        BETWEEN_45_AND_54("between45and54"),
        BETWEEN_55_AND_65("between55and65"),
        ABOVE_65("above65");

        private static final /* synthetic */ ph.a $ENTRIES = kotlin.enums.a.a(values());
        private final String value;

        public static ph.a<AgeGroup> getEntries() {
            return $ENTRIES;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.value;
        }

        AgeGroup(String str) {
            this.value = str;
        }
    }

    public enum Education {
        HIGH_SCHOOL_OR_LESS("highschoolorless"),
        COLLEGE_OR_GRADUATE("collegeorgraduate"),
        POST_GRADUATE_OR_ABOVE("postgraduateorabove");

        private static final /* synthetic */ ph.a $ENTRIES = kotlin.enums.a.a(values());
        private final String value;

        public static ph.a<Education> getEntries() {
            return $ENTRIES;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.value;
        }

        Education(String str) {
            this.value = str;
        }
    }

    public enum Gender {
        FEMALE("f"),
        MALE("m");

        private static final /* synthetic */ ph.a $ENTRIES = kotlin.enums.a.a(values());
        private final String value;

        public static ph.a<Gender> getEntries() {
            return $ENTRIES;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.value;
        }

        Gender(String str) {
            this.value = str;
        }
    }

    public enum LogLevel {
        NONE,
        ERROR,
        DEBUG;

        private static final /* synthetic */ ph.a $ENTRIES = kotlin.enums.a.a(values());

        public static ph.a<LogLevel> getEntries() {
            return $ENTRIES;
        }
    }

    public static final class PublisherSignals {
        public static final PublisherSignals INSTANCE = new PublisherSignals();

        public final void putPublisherSignals(Map<String, ? extends Object> map) {
            if (!InMobiSdk.isSDKInitialized()) {
                String strAccess$getTAG$p = InMobiSdk.access$getTAG$p();
                p.f(strAccess$getTAG$p, "access$getTAG$p(...)");
                I6.a((byte) 1, strAccess$getTAG$p, "SDK not initialized. Cannot set publisher signals.");
                return;
            }
            if (map != null) {
                aa aaVar = aa.a;
                aaVar.getClass();
                p.g(map, "signals");
                try {
                    LinkedHashMap linkedHashMap = K2.a;
                    Config configA = I2.a("signals", Kb.b(), null);
                    p.e(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig");
                    SignalsConfig.PublisherConfig publisherConfig = ((SignalsConfig) configA).getPublisherConfig();
                    if (!(publisherConfig.getEnableMCO() || publisherConfig.getEnableAB())) {
                        I6.a((byte) 1, "PubSignalsStore", "Publisher signals are disabled from InMobi");
                        return;
                    }
                    LinkedHashMap linkedHashMapA = aaVar.a();
                    p.g(linkedHashMapA, "<this>");
                    p.g(map, "map");
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.putAll(linkedHashMapA);
                    linkedHashMap2.putAll(map);
                    JSONObject jSONObjectA = aa.a(aa.a(aa.a(linkedHashMap2, publisherConfig)), publisherConfig);
                    if (jSONObjectA != null) {
                        aa.a(jSONObjectA);
                    }
                } catch (Exception e) {
                    w5 w5Var = w5.a;
                    w5.d.a(c5.a(e, "event"));
                    I6.a((byte) 1, "PubSignalsStore", "Publisher signals could not be saved.");
                }
            }
        }

        public final Map<String, Object> getPublisherSignals() {
            boolean z;
            if (InMobiSdk.isSDKInitialized()) {
                aa aaVar = aa.a;
                aaVar.getClass();
                try {
                    LinkedHashMap linkedHashMap = K2.a;
                    Config configA = I2.a("signals", Kb.b(), null);
                    p.e(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig");
                    SignalsConfig.PublisherConfig publisherConfig = ((SignalsConfig) configA).getPublisherConfig();
                    if (!publisherConfig.getEnableMCO() && !publisherConfig.getEnableAB()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        return kotlin.collections.a.h();
                    }
                    return aaVar.a();
                } catch (Exception e) {
                    w5 w5Var = w5.a;
                    w5.d.a(c5.a(e, "event"));
                    I6.a((byte) 1, "PubSignalsStore", "Publisher signals could not be retrieved.");
                    return kotlin.collections.a.h();
                }
            }
            String strAccess$getTAG$p = InMobiSdk.access$getTAG$p();
            p.f(strAccess$getTAG$p, "access$getTAG$p(...)");
            I6.a((byte) 1, strAccess$getTAG$p, "SDK not initialized. Cannot get publisher signals.");
            return null;
        }

        public final void resetPublisherSignals() {
            if (InMobiSdk.isSDKInitialized()) {
                aa.a.getClass();
                aa.b();
            } else {
                String strAccess$getTAG$p = InMobiSdk.access$getTAG$p();
                p.f(strAccess$getTAG$p, "access$getTAG$p(...)");
                I6.a((byte) 1, strAccess$getTAG$p, "SDK not initialized. Cannot reset publisher signals.");
            }
        }
    }

    public static void a(Context context, String str, JSONObject jSONObject, SdkInitializationListener sdkInitializationListener) {
        fc.a(new a7.a(context, sdkInitializationListener, str, jSONObject));
    }

    public static final /* synthetic */ String access$getTAG$p() {
        return "InMobiSdk";
    }

    public static void b(SdkInitializationListener sdkInitializationListener, String str) {
        if (sdkInitializationListener != null) {
            fc.a(new d(sdkInitializationListener, str));
        }
        if (str != null) {
            p.f("InMobiSdk", "TAG");
            I6.a((byte) 1, "InMobiSdk", str);
        } else {
            StringBuilder sbA = j6.a("InMobiSdk", "TAG", "InMobi SDK initialized with account id: ");
            sbA.append(Kb.b());
            I6.a((byte) 2, "InMobiSdk", sbA.toString());
        }
    }

    public static final String getToken() {
        return getToken(null, null);
    }

    public static final String getVersion() {
        return "10.8.3";
    }

    public static final void a(Context context, SdkInitializationListener sdkInitializationListener, String str, JSONObject jSONObject) {
        if (context == null) {
            INSTANCE.getClass();
            b(sdkInitializationListener, "Context cannot be null. Please provide a valid context object.");
            return;
        }
        if (str == null) {
            INSTANCE.getClass();
            b(sdkInitializationListener, "Account id cannot be empty. Please provide a valid account id.");
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Zb.a.a();
        if (Tc.a.c()) {
            INSTANCE.getClass();
            b(sdkInitializationListener, "SDK could not be initialized; Required dependency could not be found. Please check out documentation and include the required dependency.");
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = p.i(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String strA = i7.a(length, 1, str, i);
        try {
            t4.b(jSONObject);
            if (strA.length() == 0) {
                INSTANCE.getClass();
                b(sdkInitializationListener, "Account id cannot be empty. Please provide a valid account id.");
                return;
            }
            if (!P9.a(context, "android.permission.ACCESS_COARSE_LOCATION") && !P9.a(context, "android.permission.ACCESS_FINE_LOCATION")) {
                p.f("InMobiSdk", "TAG");
                I6.a((byte) 1, "InMobiSdk", "Please grant the location permissions (ACCESS_COARSE_LOCATION or ACCESS_FINE_LOCATION, or both) for better ad targeting.");
            }
            if (Kb.q()) {
                p.f("InMobiSdk", "TAG");
                INSTANCE.getClass();
                b(sdkInitializationListener, null);
                return;
            }
            Kb kb = Kb.a;
            if (kb.i() == 1) {
                p.f("InMobiSdk", "TAG");
                return;
            }
            if (Kb.b(context, strA)) {
                Tc.a.e(context);
                INSTANCE.getClass();
                a();
                Kb.a(new b(context, strA, sdkInitializationListener, jElapsedRealtime));
                return;
            }
            p.f("InMobiSdk", "TAG");
            kb.s();
            INSTANCE.getClass();
            b(sdkInitializationListener, "SDK could not be initialized; Required WebView dependency could not be found.");
        } catch (Exception unused) {
            p.f("InMobiSdk", "TAG");
            Kb.a.s();
            INSTANCE.getClass();
            b(sdkInitializationListener, "SDK could not be initialized; an unexpected error was encountered.");
        }
    }

    public static final void c(SdkInitializationListener sdkInitializationListener, String str) {
        INSTANCE.a(sdkInitializationListener, str);
    }

    @UiThread
    public static final String getToken(Map<String, String> map, String str) {
        return Fc.a(map, str);
    }

    @UiThread
    public static final void init(Context context, @Size(max = 36, min = 32) String str, JSONObject jSONObject, SdkInitializationListener sdkInitializationListener) {
        InMobiSdk inMobiSdk = INSTANCE;
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        inMobiSdk.getClass();
        a(applicationContext, str, jSONObject, sdkInitializationListener);
    }

    public static final void setAgeGroup(AgeGroup ageGroup) {
        p.g(ageGroup, "group");
        String string = ageGroup.toString();
        Locale locale = Locale.ENGLISH;
        p.f(locale, "ENGLISH");
        String lowerCase = string.toLowerCase(locale);
        p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        Context contextD = Kb.d();
        if (lowerCase != null) {
            ca.c = lowerCase;
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6.a(d6.a(contextD, "user_info_store"), "user_age_group", lowerCase, false, 4, null);
            }
        }
    }

    public static final void setEducation(Education education) {
        p.g(education, "education");
        String string = education.toString();
        Locale locale = Locale.ENGLISH;
        p.f(locale, "ENGLISH");
        String lowerCase = string.toLowerCase(locale);
        p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        Context contextD = Kb.d();
        if (lowerCase != null) {
            ca.k = lowerCase;
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6.a(d6.a(contextD, "user_info_store"), "user_education", lowerCase, false, 4, null);
            }
        }
    }

    public static final void setGender(Gender gender) {
        p.g(gender, "gender");
        String string = gender.toString();
        Locale locale = Locale.ENGLISH;
        p.f(locale, "ENGLISH");
        String lowerCase = string.toLowerCase(locale);
        p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        Context contextD = Kb.d();
        if (lowerCase != null) {
            ca.j = lowerCase;
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6.a(d6.a(contextD, "user_info_store"), "user_gender", lowerCase, false, 4, null);
            }
        }
    }

    public static final void setLogLevel(LogLevel logLevel) {
        int i = logLevel == null ? -1 : a.a[logLevel.ordinal()];
        if (i == 1) {
            I6.a((byte) 0);
            return;
        }
        if (i == 2) {
            I6.a((byte) 1);
        } else if (i != 3) {
            I6.a((byte) 2);
        } else {
            I6.a((byte) 2);
        }
    }

    public static final void setPublisherProvidedUnifiedId(JSONObject jSONObject) {
        p.f("InMobiSdk", "TAG");
        Objects.toString(jSONObject);
        Kb.a(new o5(jSONObject));
    }

    public static final boolean isSDKInitialized() {
        return Kb.q();
    }

    public static final void setAge(int i) {
        Context contextD = Kb.d();
        if (i != Integer.MIN_VALUE) {
            ca.a = i;
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6.a(d6.a(contextD, "user_info_store"), "user_age", i, false, 4, null);
            }
        }
    }

    public static final void setApplicationMuted(boolean z) {
        Kb.b(z);
    }

    public static final void setAreaCode(String str) {
        Context contextD = Kb.d();
        ca.d = str;
        if (contextD != null && str != null) {
            ConcurrentHashMap concurrentHashMap = e6.b;
            e6.a(d6.a(contextD, "user_info_store"), "user_area_code", str, false, 4, null);
        }
    }

    public static final void setInterests(String str) {
        Context contextD = Kb.d();
        if (str != null) {
            ca.m = str;
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6.a(d6.a(contextD, "user_info_store"), "user_interest", str, false, 4, null);
            }
        }
    }

    public static final void setIsAgeRestricted(boolean z) {
        ca.a(z);
        Jc.a.a(z);
        if (z) {
            InMobiUnifiedIdService.reset();
            n5.a();
        }
    }

    public static final void setLanguage(String str) {
        Context contextD = Kb.d();
        if (str != null) {
            ca.l = str;
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6.a(d6.a(contextD, "user_info_store"), "user_language", str, false, 4, null);
            }
        }
    }

    public static final void setLocation(Location location) {
        Context contextD = Kb.d();
        if (location != null) {
            ca.n = location;
            if (contextD != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(location.getLatitude());
                sb.append(',');
                sb.append(location.getLongitude());
                sb.append(',');
                sb.append((int) location.getAccuracy());
                sb.append(',');
                sb.append(location.getTime());
                String string = sb.toString();
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6.a(d6.a(contextD, "user_info_store"), "user_location", string, false, 4, null);
            }
        }
    }

    public static final void setLocationWithCityStateCountry(String str, String str2, String str3) {
        Context contextD = Kb.d();
        if (str != null) {
            ca.f = str;
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6.a(d6.a(contextD, "user_info_store"), "user_city_code", str, false, 4, null);
            }
        }
        Context contextD2 = Kb.d();
        if (str2 != null) {
            ca.g = str2;
            if (contextD2 != null) {
                ConcurrentHashMap concurrentHashMap2 = e6.b;
                e6.a(d6.a(contextD2, "user_info_store"), "user_state_code", str2, false, 4, null);
            }
        }
        Context contextD3 = Kb.d();
        if (str3 != null) {
            ca.h = str3;
            if (contextD3 != null) {
                ConcurrentHashMap concurrentHashMap3 = e6.b;
                e6.a(d6.a(contextD3, "user_info_store"), "user_country_code", str3, false, 4, null);
            }
        }
    }

    public static final void setPartnerGDPRConsent(JSONObject jSONObject) {
        t4.c(jSONObject);
    }

    public static final void setPostalCode(String str) {
        Context contextD = Kb.d();
        if (str != null) {
            ca.e = str;
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6.a(d6.a(contextD, "user_info_store"), "user_post_code", str, false, 4, null);
            }
        }
    }

    public static final void setYearOfBirth(int i) {
        Context contextD = Kb.d();
        if (i != Integer.MIN_VALUE) {
            ca.i = i;
            if (contextD != null) {
                ConcurrentHashMap concurrentHashMap = e6.b;
                e6.a(d6.a(contextD, "user_info_store"), "user_yob", i, false, 4, null);
            }
        }
    }

    public static final void updateGDPRConsent(JSONObject jSONObject) {
        t4.b(jSONObject);
    }

    public static final void b() {
        String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_WIFI_STATE", "android.permission.CHANGE_WIFI_STATE"};
        StringBuilder sb = new StringBuilder("Permissions granted to SDK are :\nandroid.permission.INTERNET\nandroid.permission.ACCESS_NETWORK_STATE");
        for (int i = 0; i < 4; i++) {
            String str = strArr[i];
            if (P9.a(Kb.d(), str)) {
                sb.append("\n");
                sb.append(str);
            }
        }
        p.f("InMobiSdk", "TAG");
        I6.a((byte) 2, "InMobiSdk", sb.toString());
    }

    public static final void a(Context context, String str, SdkInitializationListener sdkInitializationListener, long j) {
        try {
            Tc tc = Tc.a;
            tc.a(context);
            Kb kb = Kb.a;
            kb.a();
            kb.b(str);
            tc.c(context);
            kb.t();
            INSTANCE.getClass();
            b(sdkInitializationListener, null);
            LinkedHashMap linkedHashMapA = a(j);
            ic icVar = ic.a;
            ic.b("SdkInitialized", linkedHashMapA, mc.a);
            InMobiUnifiedIdService.push(null);
        } catch (Exception unused) {
            p.f("InMobiSdk", "TAG");
            Kb.a.s();
            INSTANCE.getClass();
            b(sdkInitializationListener, "SDK could not be initialized; an unexpected error was encountered.");
        }
    }

    public final void a(SdkInitializationListener sdkInitializationListener, String str) {
        sdkInitializationListener.onInitializationComplete(str == null ? null : new Error(str));
    }

    public static LinkedHashMap a(long j) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        p.f("InMobiSdk", "TAG");
        Objects.toString(linkedHashMap.get("latency"));
        linkedHashMap.put("networkType", E3.q());
        linkedHashMap.put("integrationType", "InMobi");
        return linkedHashMap;
    }

    public static void a() {
        Kb.a(new c());
    }
}
