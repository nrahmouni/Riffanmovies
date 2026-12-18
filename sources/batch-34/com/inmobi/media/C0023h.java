package com.inmobi.media;

import androidx.annotation.VisibleForTesting;
import com.inmobi.adquality.models.AdQualityControl;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.core.Trackers;
import com.inmobi.ads.core.TrackingInfo;
import com.inmobi.commons.core.configs.RootConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class C0023h {
    public static final String CLICK_BEACON = "click";
    public static final C0021f Companion = new C0021f();
    private static final boolean DEFAULT_ALLOW_AUTO_REDIRECTION = false;
    public static final String IMPRESSION_BEACON = "impression";
    private static final long INVALID_AD_EXPIRY = -1;
    public static final String LOAD_AD_TOKEN_URL = "load_ad_token_url";
    public static final String LOAD_AD_TOKEN_URL_FAILURE = "load_ad_token_url_failure";
    private static final String TAG = "h";
    public static final String WIN_BEACON = "win_beacon";
    private final String adAuctionMeta;
    private JSONObject adContent;
    private final ih.h adMetaInfo$delegate;
    private AdQualityControl adQualityControl;
    private String adType;
    private final boolean allowAutoRedirection;
    private JSONArray assetUrls;
    private final JSONObject contextData;

    @H4
    private q0 features;
    private final String impressionId;
    private boolean isPreloadWebView;
    private JSONArray landingPageParams;
    private long mExpiryDurationInMillis;
    private long mInsertionTimestampInMillis;
    private String markupType;
    private final JSONObject metaInfo;
    private String pubContent;
    private String sf;
    private final JSONArray trackers;
    private final List<TrackingInfo> trackingInfo;
    private final JSONObject transaction;
    private String webVast;

    public C0023h() {
        this.webVast = RootConfig.DEFAULT_URL;
        this.impressionId = RootConfig.DEFAULT_URL;
        this.trackingInfo = jh.s.h();
        this.transaction = new JSONObject();
        this.pubContent = RootConfig.DEFAULT_URL;
        this.markupType = IronSourceConstants.a.d;
        this.adMetaInfo$delegate = kotlin.b.b(new C0022g(this));
        this.mInsertionTimestampInMillis = System.currentTimeMillis();
    }

    @VisibleForTesting
    public static /* synthetic */ void B() {
    }

    public static /* synthetic */ void g() {
    }

    @VisibleForTesting
    public static /* synthetic */ void r() {
    }

    public static /* synthetic */ void v() {
    }

    public final void a(JSONArray jSONArray) {
        this.assetUrls = jSONArray;
    }

    public final String b() {
        return this.adAuctionMeta;
    }

    public final JSONObject c() {
        return this.adContent;
    }

    public final void d(String str) {
        this.sf = str;
    }

    public final void e(String str) {
        wh.p.g(str, "<set-?>");
        this.webVast = str;
    }

    public final String f() {
        return this.adType;
    }

    public final String A() {
        return this.sf;
    }

    public final Boolean C() {
        JSONObject jSONObject = this.contextData;
        if (jSONObject != null) {
            return Boolean.valueOf(jSONObject.optBoolean(com.ironsource.zb.s));
        }
        return null;
    }

    public final JSONArray D() {
        JSONObject jSONObject = this.adContent;
        if (jSONObject != null) {
            return jSONObject.optJSONArray("trackingEvents");
        }
        return null;
    }

    public final JSONObject E() {
        return this.transaction;
    }

    public final String F() {
        return this.webVast;
    }

    public final boolean G() {
        return this.isPreloadWebView;
    }

    public final void a(boolean z) {
        this.isPreloadWebView = z;
    }

    public final void b(String str) {
        try {
            this.transaction.put("ctxHash", str);
            JSONObject jSONObject = this.adContent;
            if (jSONObject != null) {
                jSONObject.put("transaction", this.transaction);
            }
        } catch (JSONException e) {
            wh.p.f(TAG, "TAG");
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
        }
    }

    public final List<String> c(String str) {
        JSONArray jSONArrayOptJSONArray;
        wh.p.g(str, "type");
        JSONArray jSONArray = this.trackers;
        if (jSONArray != null && jSONArray.length() != 0) {
            LinkedList linkedList = new LinkedList();
            int length = this.trackers.length();
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = this.trackers.getJSONObject(i);
                    if (wh.p.b(str, jSONObject.optString("type")) && (jSONArrayOptJSONArray = jSONObject.optJSONArray(com.ironsource.a9.h.H)) != null) {
                        int length2 = jSONArrayOptJSONArray.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            linkedList.add(jSONArrayOptJSONArray.getString(i2));
                        }
                    }
                } catch (JSONException unused) {
                    return null;
                }
            }
            if (linkedList.isEmpty()) {
                return null;
            }
            return linkedList;
        }
        if (this.trackingInfo.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (TrackingInfo trackingInfo : this.trackingInfo) {
            for (Trackers trackers : trackingInfo.getTrackers()) {
                try {
                    if (wh.p.b(str, trackers.getType())) {
                        arrayList.addAll(trackers.getUrl());
                        List imExts = trackers.getImExts();
                        ArrayList arrayList2 = new ArrayList(jh.t.r(imExts, 10));
                        Iterator it = imExts.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(trackingInfo.getImBaseUrl() + ((String) it.next()));
                        }
                        arrayList.addAll(arrayList2);
                    }
                } catch (Exception unused2) {
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public final AdMetaInfo d() {
        return (AdMetaInfo) this.adMetaInfo$delegate.getValue();
    }

    public final AdQualityControl e() {
        return this.adQualityControl;
    }

    public final void f(String str) throws JSONException {
        wh.p.g(str, "pubContent");
        if (wh.p.b("inmobiJson", this.markupType)) {
            JSONObject jSONObject = this.adContent;
            if (jSONObject != null) {
                jSONObject.put("pubContent", new JSONObject(str));
            }
        } else {
            JSONObject jSONObject2 = this.adContent;
            if (jSONObject2 != null) {
                jSONObject2.put("pubContent", str);
            }
        }
        this.pubContent = str;
    }

    public final String h() {
        JSONObject jSONObject = this.contextData;
        if (jSONObject != null) {
            return jSONObject.optString("advertisedContent", null);
        }
        return null;
    }

    public final boolean i() {
        return this.allowAutoRedirection;
    }

    public final Long j() {
        try {
            JSONObject jSONObject = this.adContent;
            if (jSONObject == null || !jSONObject.has("asPlcId")) {
                return null;
            }
            return Long.valueOf(jSONObject.getLong("asPlcId"));
        } catch (JSONException e) {
            wh.p.f(TAG, "TAG");
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
        }
        return null;
    }

    public final JSONArray k() {
        return this.assetUrls;
    }

    public final String l() {
        JSONObject jSONObject = this.adContent;
        if (jSONObject != null) {
            return jSONObject.optString("baseEventUrl", null);
        }
        return null;
    }

    public final Long m() {
        JSONObject jSONObject = this.contextData;
        if (jSONObject != null) {
            return Long.valueOf(jSONObject.optLong("bidderId"));
        }
        return null;
    }

    public final int n() {
        JSONObject jSONObject = this.contextData;
        if (jSONObject != null) {
            return jSONObject.optInt("casAdTypeId", -1);
        }
        return -1;
    }

    public final String o() {
        JSONObject jSONObject = this.adContent;
        String strOptString = jSONObject != null ? jSONObject.optString("creativeId") : null;
        return strOptString == null ? RootConfig.DEFAULT_URL : strOptString;
    }

    public final String p() {
        JSONObject jSONObject = this.metaInfo;
        if (jSONObject != null) {
            return jSONObject.optString("creativeType", null);
        }
        return null;
    }

    public final q0 q() {
        return this.features;
    }

    public final String s() {
        return this.impressionId;
    }

    public final String t() {
        JSONObject jSONObject = this.metaInfo;
        if (jSONObject == null) {
            return "DEFAULT";
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("landingPageParams");
        this.landingPageParams = jSONArrayOptJSONArray;
        if (jSONArrayOptJSONArray == null) {
            return "DEFAULT";
        }
        Object objOpt = jSONArrayOptJSONArray.opt(0);
        JSONObject jSONObject2 = objOpt instanceof JSONObject ? (JSONObject) objOpt : null;
        if (jSONObject2 == null) {
            return "DEFAULT";
        }
        String strOptString = jSONObject2.optString("openMode", "DEFAULT");
        wh.p.f(strOptString, "optString(...)");
        return strOptString;
    }

    public final String u() {
        return this.markupType;
    }

    public final String w() {
        JSONObject jSONObject = this.adContent;
        String strOptString = jSONObject != null ? jSONObject.optString("telemetryMetadataBlob") : null;
        return strOptString == null ? RootConfig.DEFAULT_URL : strOptString;
    }

    public final String x() {
        return this.pubContent;
    }

    public final Set<za> y() {
        HashSet hashSet = new HashSet();
        try {
            JSONArray jSONArray = this.assetUrls;
            if (jSONArray != null) {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = new JSONObject(jSONArray.getString(i));
                    byte b = (byte) jSONObject.getInt("type");
                    String strOptString = jSONObject.optString(com.ironsource.a9.h.H);
                    wh.p.d(strOptString);
                    if (strOptString.length() > 0) {
                        hashSet.add(new za(b, strOptString));
                    }
                }
            }
        } catch (JSONException e) {
            wh.p.f(TAG, "TAG");
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
        }
        return hashSet;
    }

    public final Map<String, String> z() {
        try {
            JSONObject jSONObject = this.adContent;
            JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("pubContent") : null;
            if (jSONObject2 != null) {
                Companion.getClass();
                wh.p.g(jSONObject2, "pubContent");
                if (!jSONObject2.has("rewards")) {
                    return null;
                }
                HashMap map = new HashMap();
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("rewards");
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String string = jSONObjectOptJSONObject.getString(next);
                        wh.p.d(next);
                        wh.p.d(string);
                        map.put(next, string);
                    }
                }
                return map;
            }
        } catch (JSONException e) {
            wh.p.f(TAG, "TAG");
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
        }
        return null;
    }

    public final void a(q0 q0Var) {
        this.features = q0Var;
    }

    public final void a() throws IllegalStateException {
        if (!wh.p.b(this.markupType, IronSourceConstants.a.d)) {
            if (this.impressionId.length() != 0) {
                return;
            }
            String str = TAG;
            wh.p.f(str, "TAG");
            I6.a((byte) 1, str, "Impression Id is Null");
            throw new IllegalArgumentException("Invalid Ad");
        }
        String str2 = TAG;
        wh.p.f(str2, "TAG");
        I6.a((byte) 1, str2, "UnKnown MarkUp Type");
        throw new IllegalArgumentException("Invalid Ad");
    }

    public C0023h(C0023h c0023h, JSONArray jSONArray) {
        wh.p.g(c0023h, "ad");
        this.webVast = RootConfig.DEFAULT_URL;
        this.impressionId = RootConfig.DEFAULT_URL;
        this.trackingInfo = jh.s.h();
        this.transaction = new JSONObject();
        this.pubContent = RootConfig.DEFAULT_URL;
        this.markupType = IronSourceConstants.a.d;
        this.adMetaInfo$delegate = kotlin.b.b(new C0022g(this));
        T5.b(c0023h, this);
        this.assetUrls = jSONArray;
    }

    public final void a(JSONObject jSONObject, String str, long j) {
        this.adContent = jSONObject;
        this.adType = str;
        this.mInsertionTimestampInMillis = System.currentTimeMillis();
        this.mExpiryDurationInMillis = j;
        String str2 = this.sf;
        if (str2 != null) {
            if (!y2.a(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                this.features = new q0(str2);
            }
        }
    }

    public final boolean a(long j) {
        long jCurrentTimeMillis;
        long j2 = this.mExpiryDurationInMillis;
        if ((j2 == -1 ? -1L : this.mInsertionTimestampInMillis + j2) == -1) {
            jCurrentTimeMillis = (TimeUnit.SECONDS.toMillis(j) + this.mInsertionTimestampInMillis) - System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = (j2 != -1 ? this.mInsertionTimestampInMillis + j2 : -1L) - System.currentTimeMillis();
        }
        return jCurrentTimeMillis < 0;
    }

    public final void a(String str) {
        wh.p.g(str, "buyerPrice");
        try {
            this.transaction.put("buyerPrice", Double.parseDouble(str));
            JSONObject jSONObject = this.adContent;
            if (jSONObject != null) {
                jSONObject.put("transaction", this.transaction);
            }
        } catch (Exception e) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    public final void a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String str = this.pubContent;
                wh.p.d(next);
                String string = jSONObject.getString(next);
                wh.p.f(string, "getString(...)");
                this.pubContent = fi.y.K(str, next, string, false, 4, null);
            }
        }
        f(this.pubContent);
    }
}
