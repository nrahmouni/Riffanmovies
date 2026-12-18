package com.safedk.android.analytics.events;

import android.os.Bundle;
import android.text.TextUtils;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.RedirectData;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.brandsafety.i;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.k;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OptionalDataException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class BrandSafetyEvent extends StatsEvent implements Serializable {
    public static final String a = "click_url";
    public static final String aI = "revenue_event";
    public static final String aJ = "is_redirect";
    public static final String aK = "is_expand";
    public static final String aL = "is_auto_expand";
    public static final String aM = "redirect_url";
    public static final String aN = "redirect_request_url";
    public static final String aO = "redirect_type";
    private static final String a_ = "BrandSafetyEvent";
    public static final String ac = "max_network_name";
    public static final String ad = "network_name";
    public static final String ae = "dsp_name";
    public static final String af = "custom_js_network_name";
    public static final String ag = "is_first_session";
    public static final String ah = "event_id";
    public static final String ao = "max_creative_id";
    public static final String ap = "creative_id";
    public static final String aq = "did_fail_display_received";
    public static final String ar = "will_display_received";
    public static final String as = "is_banner_view_detected";
    public static final String at = "image_slot";
    public static final String au = "interval_between_display_messages";
    public static final String av = "detected_view_proportions";
    public static final String aw = "device_orientation";
    public static final String ay = "multi_ad_uuid";
    public static final String b = "foreground_activity";
    public static final String d = "viewing_time";
    public static final String g = "app_package_name";
    public static final String h = "dsp_domains";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f32i = "ad_format";
    public static final String k = "third_party_ad_placement_id";
    public static final String m = "sdk_version";
    public static final String n = "impression";
    public static final String o = "image_file_size";
    public static final String p = "image_uniformity";
    public static final String q = "image_id";
    public static final String r = "image_orientation";
    public static final String s = "is_animated";
    private static final long serialVersionUID = 0;
    public static final String t = "is_clicked";
    public static final String u = "ad_recommendations";
    public static final String v = "is_next_session";
    private int L;
    private String M;
    private String N;
    private transient Bundle O;
    private String P;
    private String Q;
    private long R;
    private String S;
    private String T;
    private String U;
    private boolean V;
    private String W;
    private boolean X;
    private long Y;
    private float Z;
    private String aA;
    private String aB;
    private String aC;
    private String aD;
    private String aE;
    private boolean aF;
    private boolean aG;
    private boolean aH;
    String aP;
    HashSet<String> aQ;
    HashSet<String> aR;
    private String aS;
    private String aT;
    private String aU;
    private boolean aV;
    private RedirectData aW;
    private int aX;
    private BrandSafetyUtils.ScreenShotOrientation aa;
    private boolean ai;
    private boolean aj;
    private int ak;
    private long al;
    private float am;
    private String an;
    public static final String c = "impression_id";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f31e = "slot_number";
    public static final String j = "ad_format_type";
    public static final String f = "zone_id";
    public static final String l = "max_ad_unit_id";
    private static final Set<String> ab = new HashSet(Arrays.asList(c, StatsEvent.z, StatsEvent.x, f31e, j, f, l));

    public enum AdFormatType {
        INTER,
        REWARD,
        BANNER,
        LEADER,
        MREC,
        APPOPEN,
        NATIVE
    }

    public String a() {
        return this.W;
    }

    public BrandSafetyEvent(String sdk, int slotNumber, String hashValue, boolean clicked, String clickUrl, CreativeInfo creativeInfo, long timestamp, String foregroundActivityName, String impressionMd5, String multiAdUuid, long viewingTime, boolean isMature, Bundle applovinData, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, boolean isAnimated, long imageFileSize, float imageUniformity, int imageSlot, boolean isFirstSession, String eventId, String maxCreativeId, boolean didFailDisplayReceived, String revenueEventValue, String debugInfo, String impressionLog, HashSet<String> resourceUrlList, HashSet<String> dspUrlList, boolean isScarAdMobAd) {
        super(sdk, StatsCollector.EventType.h);
        this.P = null;
        this.Q = null;
        this.V = false;
        this.W = null;
        this.X = false;
        this.aE = null;
        this.aP = null;
        this.aF = false;
        this.aG = false;
        this.aV = false;
        this.ai = false;
        this.aj = false;
        this.ak = 0;
        this.al = serialVersionUID;
        this.am = 0.0f;
        this.an = null;
        this.aH = false;
        this.aW = null;
        this.aX = 0;
        synchronized (this) {
            this.L = slotNumber;
            if (timestamp > serialVersionUID) {
                this.G = k.b(timestamp);
            }
            Logger.d(a_, "BrandSafetyEvent ctor creative info: " + creativeInfo + ", isOnUiThread = " + k.c());
            this.aQ = new HashSet<>();
            this.aR = new HashSet<>();
            if (creativeInfo != null) {
                if (creativeInfo.Q().equals(sdk)) {
                    Logger.d(a_, "creative info sdk is equal to event SDK");
                    this.N = creativeInfo.G();
                    this.O = creativeInfo.d();
                    Logger.d(a_, "addedCreativeInfoValues " + this.O);
                    if (clickUrl == null) {
                        Logger.d(a_, "self click url is null, setting creative info click url");
                        clickUrl = creativeInfo.M();
                    }
                    Logger.d(a_, "webview_resource_urls removing resource urls list and dsp urls list.");
                } else {
                    Logger.d(a_, "creative info sdk != sdk. creative info sdk: " + creativeInfo.Q() + ", actual sdk: " + creativeInfo.R() + ", sdk: " + sdk);
                }
                if (resourceUrlList != null) {
                    creativeInfo.b(new ArrayList(resourceUrlList));
                }
                if (dspUrlList != null) {
                    creativeInfo.a(new ArrayList(dspUrlList));
                }
                Logger.d(a_, "webview_resource_urls setting resource urls list  = " + resourceUrlList);
                Logger.d(a_, "webview_resource_urls setting dsp urls list = " + dspUrlList);
            } else {
                boolean zA = CreativeInfoManager.a(sdk, AdNetworkConfiguration.al, false);
                Logger.d(a_, "the don't report webview resource is: " + zA);
                if (!zA) {
                    if (resourceUrlList != null) {
                        this.aQ.addAll(resourceUrlList);
                    }
                    if (dspUrlList != null) {
                        this.aR.addAll(dspUrlList);
                    }
                }
                Logger.d(a_, "webview_resource_urls setting resource urls list  = " + resourceUrlList);
                Logger.d(a_, "webview_resource_urls setting dsp urls list = " + dspUrlList);
            }
            if (clickUrl != null && !clickUrl.isEmpty()) {
                clickUrl = i.a(clickUrl);
            }
            this.M = clickUrl;
            this.V = clicked;
            this.P = foregroundActivityName;
            this.Q = impressionMd5;
            this.aS = multiAdUuid;
            this.R = viewingTime;
            this.aB = maxCreativeId;
            if (applovinData != null) {
                this.S = applovinData.getString(l);
                this.aA = applovinData.getString(ad);
                this.T = b(applovinData.getString("ad_format"));
                this.U = applovinData.getString(k);
                this.aC = applovinData.getString("dsp_name");
                this.aD = applovinData.getString(af);
                if (maxCreativeId == null) {
                    this.aB = applovinData.getString("creative_id");
                }
            }
            this.I = isMature;
            if (creativeInfo != null) {
                this.W = hashValue;
                this.aa = screenShotOrientation;
                this.X = isAnimated;
                if (hashValue != null) {
                    this.Y = imageFileSize;
                    this.Z = imageUniformity;
                    this.ak = imageSlot;
                }
            }
            this.az = isFirstSession;
            if (eventId != null) {
                Logger.d(a_, "eventId = " + eventId);
                this.aE = eventId;
            }
            this.aF = didFailDisplayReceived;
            this.aT = debugInfo;
            this.aU = impressionLog;
            this.aP = revenueEventValue;
            this.aH = isScarAdMobAd;
            Logger.d(a_, "Revenue event value = " + revenueEventValue);
            if (creativeInfo != null && isMature) {
                creativeInfo.a(null, null);
            }
        }
    }

    public BrandSafetyEvent(String sdk, int slotNumber, String hashValue, boolean clicked, String clickUrl, CreativeInfo creativeInfo, long timestamp, String foregroundActivityName, String impressionMd5, String multiAdUuid, boolean isMature, Bundle applovinData, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, long imageFileSize, float imageUniformity, int imageSlot, boolean willDisplayReceived, boolean isBannerViewDetected, long intervalBetweenDisplayMessages, float detectedViewProportions, String deviceOrientation, boolean isScarAdMobAd, boolean isFirstSession, String eventId, String maxCreativeId, boolean didFailDisplayReceived, String revenueEventValue, String debugInfo, String impressionLog, RedirectData redirectData, int redirectCount, HashSet<String> resourceUrlList, HashSet<String> dspUrlList) {
        this(sdk, slotNumber, hashValue, clicked, clickUrl, creativeInfo, timestamp, foregroundActivityName, impressionMd5, multiAdUuid, serialVersionUID, isMature, applovinData, screenShotOrientation, false, imageFileSize, imageUniformity, imageSlot, isFirstSession, eventId, maxCreativeId, didFailDisplayReceived, revenueEventValue, debugInfo, impressionLog, resourceUrlList, dspUrlList, isScarAdMobAd);
        this.aG = true;
        this.ai = willDisplayReceived;
        this.aj = isBannerViewDetected;
        this.al = intervalBetweenDisplayMessages;
        this.am = detectedViewProportions;
        this.an = deviceOrientation;
        this.aW = redirectData;
        this.aX = redirectCount;
    }

    public BrandSafetyEvent(String sdk, int slotNumber, String hashValue, boolean clicked, String clickUrl, CreativeInfo creativeInfo, long timestamp, String foregroundActivityName, String impressionMd5, String multiAdUuid, boolean isMature, Bundle applovinData, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, long imageFileSize, float imageUniformity, int imageSlot, boolean willDisplayReceived, boolean isAdViewDetected, long intervalBetweenDisplayMessages, float detectedViewProportions, String deviceOrientation, boolean isFirstSession, String eventId, String maxCreativeId, boolean didFailDisplayReceived, String revenueEventValue, String debugInfo, String impressionLog) {
        this(sdk, slotNumber, hashValue, clicked, clickUrl, creativeInfo, timestamp, foregroundActivityName, impressionMd5, multiAdUuid, serialVersionUID, isMature, applovinData, screenShotOrientation, false, imageFileSize, imageUniformity, imageSlot, isFirstSession, eventId, maxCreativeId, didFailDisplayReceived, revenueEventValue, debugInfo, impressionLog, (HashSet<String>) null, (HashSet<String>) null, false);
        this.aV = true;
        this.ai = willDisplayReceived;
        this.aj = isAdViewDetected;
        this.al = intervalBetweenDisplayMessages;
        this.am = detectedViewProportions;
        this.an = deviceOrientation;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public StatsCollector.EventType b() {
        return StatsCollector.EventType.h;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public String c() {
        return this.Q;
    }

    public void d() {
        this.W = null;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public synchronized void a(StatsEvent statsEvent) {
        boolean z = false;
        synchronized (this) {
            BrandSafetyEvent brandSafetyEvent = (BrandSafetyEvent) statsEvent;
            Logger.d(a_, "doAggregation removing resource urls list and dsp urls list. local resourceUrlList = " + this.aQ + ", isOnUiThread = " + k.c());
            this.aQ = new HashSet<>();
            this.aR = new HashSet<>();
            Bundle bundle = brandSafetyEvent.O;
            if (bundle != null) {
                Logger.d(a_, "Aggregating downstream struct. eventCreativeValues=" + bundle);
                this.O = bundle;
                this.N = brandSafetyEvent.N;
            } else {
                Logger.d(a_, "webview_resource_urls doAggregation setting resource urls list and dsp urls list.");
                if (brandSafetyEvent.aQ != null) {
                    this.aQ.addAll(brandSafetyEvent.aQ);
                }
                if (brandSafetyEvent.aR != null) {
                    this.aR.addAll(brandSafetyEvent.aR);
                }
            }
            String str = brandSafetyEvent.M;
            if (!TextUtils.isEmpty(str)) {
                this.M = str;
            }
            long j2 = statsEvent.j();
            if (j2 != serialVersionUID && j2 < this.G) {
                this.G = j2;
            }
            long j3 = brandSafetyEvent.R;
            if (j3 > serialVersionUID && j3 > this.R) {
                this.R = j3;
            }
            if (brandSafetyEvent.W != null) {
                Logger.d(a_, "doAggregation updating screenShotHashValue to '" + brandSafetyEvent.W + "' , image_file_size to " + brandSafetyEvent.Y + " and image_max_uniform_pixels to " + brandSafetyEvent.Z);
                this.W = brandSafetyEvent.W;
                this.Y = brandSafetyEvent.Y;
                this.Z = brandSafetyEvent.Z;
                this.ak = brandSafetyEvent.ak;
                BrandSafetyUtils.ScreenShotOrientation screenShotOrientation = brandSafetyEvent.aa;
                if (screenShotOrientation != null && screenShotOrientation != BrandSafetyUtils.ScreenShotOrientation.a) {
                    Logger.d(a_, "doAggregation updating screenShotOrientation to '" + screenShotOrientation + "'");
                    this.aa = screenShotOrientation;
                }
            } else {
                Logger.d(a_, "doAggregation updating image hash to null");
                this.W = null;
                this.Y = serialVersionUID;
                this.ak = 0;
                this.aa = null;
                this.Z = 0.0f;
            }
            boolean z2 = brandSafetyEvent.V;
            if (z2) {
                if (z2 && brandSafetyEvent.aS == null) {
                    z = true;
                }
                this.V = z;
                Logger.d(a_, "doAggregation updating clicked to " + this.V);
            } else if (brandSafetyEvent.aS != null) {
                this.V = false;
                Logger.d(a_, "doAggregation reset clicked due to multi ad");
            }
            this.X = brandSafetyEvent.X;
            this.aB = brandSafetyEvent.aB;
            this.aS = brandSafetyEvent.aS;
            if (this.aE == null && brandSafetyEvent.aE != null) {
                this.aE = brandSafetyEvent.aE;
                Logger.d(a_, "doAggregation updating eventId to " + this.aE);
            }
            if (this.C != null && !this.C.equals(brandSafetyEvent.C) && this.O != null) {
                Logger.d(a_, "doAggregation incompatible SDK. current: " + this.C + ", new: " + brandSafetyEvent.C);
                this.O.putString("ci_debug_info", this.O.getString("ci_debug_info", "") + "|sdk=" + this.C + ";newSdk=" + brandSafetyEvent.C);
            }
            if (this.aP == null && brandSafetyEvent.aP != null) {
                this.aP = brandSafetyEvent.aP;
                Logger.d(a_, "doAggregation updating revenueEventValue to " + this.aP);
            }
            if (this.P == null) {
                this.P = brandSafetyEvent.P;
                Logger.d(a_, "doAggregation updating foregroundActivityName to " + this.P);
            }
            this.ai = brandSafetyEvent.ai;
            this.aj = brandSafetyEvent.aj;
            this.al = brandSafetyEvent.al;
            this.aW = brandSafetyEvent.aW;
            this.aX = brandSafetyEvent.aX;
            this.am = brandSafetyEvent.am;
            this.aT = brandSafetyEvent.aT;
            this.aU = brandSafetyEvent.aU;
            this.aF = brandSafetyEvent.aF;
        }
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public synchronized Bundle e() {
        Bundle bundleE;
        bundleE = super.e();
        if (this.L > 0) {
            bundleE.putInt(f31e, this.L);
        }
        if (!TextUtils.isEmpty(this.M)) {
            bundleE.putString(a, this.M);
        }
        if (this.O != null) {
            bundleE.putAll(this.O);
        } else if (this.aH) {
            bundleE.putString("downstream_struct", "/scar-admob");
        } else {
            Logger.d(a_, "toBundle webview_resource_urls : dspUrlList = " + this.aR + " , resourceUrlList = " + this.aQ);
            if (this.aQ != null && !this.aQ.isEmpty()) {
                bundleE.putStringArrayList("webview_resource_urls", new ArrayList<>(this.aQ));
            }
            if (this.aR != null && !this.aR.isEmpty()) {
                bundleE.putStringArrayList(h, new ArrayList<>(this.aR));
            }
        }
        if (!TextUtils.isEmpty(this.P)) {
            bundleE.putString(b, this.P);
        }
        bundleE.putString(c, this.Q);
        if (this.aS != null) {
            bundleE.putString(ay, this.aS);
        }
        if (this.R > serialVersionUID) {
            bundleE.putLong(d, this.R);
        }
        if (this.S != null) {
            bundleE.putString(l, this.S);
        }
        if (this.aA != null) {
            bundleE.putString(ac, this.aA);
        }
        if (this.aB != null) {
            bundleE.putString(ao, this.aB);
        }
        if (this.aD != null) {
            bundleE.putString(af, this.aD);
        }
        if (this.aC != null && !bundleE.containsKey("buyer_id")) {
            bundleE.putString("buyer_id", this.aC);
        }
        if (this.C != null) {
            if (bundleE.getString(j) == null || "com.unity3d.ads".equals(this.C) || "com.inneractive".equals(this.C)) {
                bundleE.putString(j, this.T);
            }
            if (bundleE.getString(f) == null || "com.unity3d.ads".equals(this.C) || "com.inneractive".equals(this.C)) {
                bundleE.putString(f, this.U);
            }
        } else {
            Logger.d(a_, "Sdk field value is null.");
        }
        if (bundleE.getString(j) == null && this.aW != null && this.aW.k != null) {
            bundleE.putString(j, this.aW.k.name());
        }
        bundleE.putString(StatsEvent.z, n);
        if (this.W != null) {
            bundleE.putString(q, this.W);
            if (!this.aG && !this.aV) {
                bundleE.putBoolean(s, this.X);
            }
            if (this.aa != null) {
                bundleE.putString(r, this.aa.name().toLowerCase());
            }
            bundleE.putLong(o, this.Y);
            bundleE.putFloat(p, this.Z);
            bundleE.putInt(at, this.ak);
        }
        bundleE.putBoolean(t, this.V);
        bundleE.putBoolean(v, this.J);
        if (!TextUtils.isEmpty(this.aT)) {
            String string = bundleE.getString("ci_debug_info");
            if (string != null) {
                bundleE.putString("ci_debug_info", string + "||" + this.aT);
            } else {
                bundleE.putString("ci_debug_info", this.aT);
            }
        }
        if (!TextUtils.isEmpty(this.aU)) {
            bundleE.putString("log", this.aU);
        }
        if (this.aG || this.aV) {
            bundleE.putBoolean(ar, this.ai);
            bundleE.putBoolean(as, this.aj);
            if (this.aG) {
                bundleE.putLong(au, this.al);
            }
            if (this.am > 0.0f) {
                bundleE.putFloat(av, this.am);
            }
            bundleE.putString(aw, this.an);
            if (this.aG && this.aW != null) {
                if (this.aW.a && this.aW.c) {
                    bundleE.putBoolean(aJ, true);
                }
                if (this.aW.b && !this.aW.c) {
                    bundleE.putBoolean(aK, true);
                }
                if (this.aW.b && this.aW.c) {
                    bundleE.putBoolean(aL, true);
                }
                if (!TextUtils.isEmpty(this.aW.d)) {
                    bundleE.putString(aM, this.aW.d);
                }
                if (!TextUtils.isEmpty(this.aW.e)) {
                    bundleE.putString(aN, this.aW.e);
                }
                if (!TextUtils.isEmpty(this.aW.f)) {
                    bundleE.putString(aO, this.aW.f);
                }
                this.aW.a("RedirectCount=" + this.aX);
                if (!TextUtils.isEmpty(this.aW.h)) {
                    String string2 = bundleE.getString("ci_debug_info");
                    if (string2 != null) {
                        bundleE.putString("ci_debug_info", string2 + "||" + this.aW.h);
                    } else {
                        bundleE.putString("ci_debug_info", this.aW.h);
                    }
                }
            }
        }
        bundleE.putBoolean(ag, this.az);
        if (this.aE != null) {
            bundleE.putString(ah, this.aE);
        }
        bundleE.putBoolean(aq, this.aF);
        if (this.aP != null) {
            bundleE.putString(aI, this.aP);
        }
        return bundleE;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public Set<String> f() {
        HashSet hashSet = new HashSet(ab);
        if (this.C != null && this.C.equals("com.google.ads")) {
            hashSet.add(a);
        }
        return hashSet;
    }

    private synchronized void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        if (this.O != null) {
            objectOutputStream.writeObject(a(this.O));
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        try {
            Map map = (Map) objectInputStream.readObject();
            if (map != null) {
                this.O = a((Map<String, Object>) map);
            }
        } catch (OptionalDataException e3) {
            if (e3.eof && e3.length == 0) {
                Logger.d(a_, "OptionalDataException in readObject (due to no CI object)");
            } else {
                Logger.d(a_, "OptionalDataException in readObject: eof: " + e3.eof + ", length: " + e3.length, e3);
            }
        }
    }

    private static Map<String, Object> a(Bundle bundle) {
        HashMap map = new HashMap(bundle.size());
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    private static Bundle a(Map<String, Object> map) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj instanceof String) {
                bundle.putString(str, (String) obj);
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Integer) obj).intValue());
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof ArrayList) {
                bundle.putStringArrayList(str, (ArrayList) obj);
            }
        }
        return bundle;
    }

    private String b(String str) {
        Logger.d(a_, "getAdFormatTypeFromMaxAdFormType called, input=" + str);
        String string = null;
        if ("INTER".equals(str)) {
            string = AdFormatType.INTER.toString();
        } else if ("REWARDED".equals(str)) {
            string = AdFormatType.REWARD.toString();
        } else if ("BANNER".equals(str) || "LEADER".equals(str)) {
            string = AdFormatType.BANNER.toString();
        } else if ("APPOPEN".equals(str)) {
            string = AdFormatType.APPOPEN.toString();
        } else if ("MREC".equals(str)) {
            string = AdFormatType.MREC.toString();
        } else if ("NATIVE".equals(str)) {
            string = AdFormatType.NATIVE.toString();
        }
        Logger.d(a_, "getAdFormatTypeFromMaxAdFormType returned  " + string);
        return string;
    }

    public String g() {
        return this.aP;
    }

    public void a(String str) {
        this.aP = str;
    }
}
