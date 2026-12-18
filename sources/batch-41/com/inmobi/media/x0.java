package com.inmobi.media;

import com.inmobi.ads.exceptions.VastException;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class x0 {
    public static final String BUYER_PRICE = "buyerPrice";
    public static final String CTX_HASH_KEY = "ctxHash";
    public static final w0 Companion = new w0();
    private static final long INVALID_AD_EXPIRY = -1;
    private static final String KEY_ADS = "ads";
    private static final String KEY_AD_SET_EXPIRY = "expiry";
    private static final String KEY_IMPRESSION_ID = "impressionId";
    private static final String KEY_IM_EXT = "imExts";
    private static final String KEY_MACROS = "macros";
    public static final String KEY_REQUEST_ID = "requestId";
    private static final String KEY_TRACKERS = "trackers";
    private static final String KEY_TRACKING_INFO = "trackingInfo";
    private static final String KEY_URL = "url";
    private static final String MACRO_ADV_PRICE = "${advPrice}";
    public static final String MACRO_CTX_HASH = "${ctxhash}";
    private static final String TAG = "x0";
    private final String adSetAuctionMeta;
    private String adType;
    private final boolean isPod;
    private Boolean isRewarded;
    private boolean logEnabled;
    private JSONObject macros;
    private long placementId;
    private final String adSetId = "";
    private String requestId = "";
    private boolean isAuctionClosed = true;
    private String transactionID = "";
    private final LinkedList<h> ads = new LinkedList<>();

    public static /* synthetic */ void e() {
    }

    public final String b() {
        return this.adSetAuctionMeta;
    }

    public final String c() {
        return this.adSetId;
    }

    public final String d() {
        return this.adType;
    }

    public final LinkedList<h> f() {
        return this.ads;
    }

    public final boolean g() {
        return this.logEnabled;
    }

    public final JSONObject h() {
        return this.macros;
    }

    public final h i() {
        try {
            if (!this.ads.isEmpty()) {
                jh.x.B(this.ads);
            }
        } catch (Exception unused) {
        }
        return p();
    }

    public final long j() {
        return this.placementId;
    }

    public final String k() {
        return this.requestId;
    }

    public final String l() {
        return this.transactionID;
    }

    public final boolean m() {
        return this.isAuctionClosed;
    }

    public final boolean n() {
        return this.isPod;
    }

    public final Boolean o() {
        return this.isRewarded;
    }

    public final h p() {
        try {
            if (!this.ads.isEmpty()) {
                return this.ads.getFirst();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final void a(Boolean bool) {
        this.isRewarded = bool;
    }

    public final void a(JSONObject jSONObject, AdConfig adConfig, f5 f5Var) throws JSONException {
        h hVarA;
        wh.p.g(jSONObject, "responseJson");
        wh.p.g(adConfig, "adConfig");
        if (!this.isAuctionClosed) {
            String string = jSONObject.getString(KEY_REQUEST_ID);
            JSONArray jSONArray = jSONObject.getJSONArray(KEY_ADS);
            if (wh.p.b(this.requestId, string)) {
                int length = jSONArray.length();
                if (length != 0) {
                    LinkedList linkedList = new LinkedList();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        String string2 = jSONObject2.getString(KEY_IMPRESSION_ID);
                        this.macros = jSONObject2.optJSONObject(KEY_MACROS);
                        wh.p.d(string2);
                        Iterator<T> it = this.ads.iterator();
                        do {
                            if (!it.hasNext()) {
                                hVarA = null;
                                break;
                            }
                            hVarA = (h) it.next();
                        } while (!wh.p.b(string2, hVarA.s()));
                        if (hVarA != null) {
                            hVarA.a(this.macros);
                            try {
                                hVarA = J.a(hVarA, adConfig, f5Var);
                            } catch (VastException unused) {
                            }
                            if (hVarA != null) {
                                JSONObject jSONObject3 = this.macros;
                                if (jSONObject3 != null) {
                                    if (jSONObject3.has(MACRO_ADV_PRICE)) {
                                        String string3 = jSONObject3.getString(MACRO_ADV_PRICE);
                                        wh.p.f(string3, "getString(...)");
                                        hVarA.a(string3);
                                    }
                                    if (jSONObject3.has(MACRO_CTX_HASH)) {
                                        hVarA.b(jSONObject3.getString(MACRO_CTX_HASH));
                                    }
                                }
                                linkedList.add(hVarA);
                            }
                        }
                    }
                    this.ads.clear();
                    this.ads.addAll(linkedList);
                    if (!this.ads.isEmpty()) {
                        this.isAuctionClosed = true;
                        return;
                    }
                    throw new IllegalArgumentException("No matching ads to render");
                }
                throw new IllegalArgumentException("UAS response supplied doesn't have any ads");
            }
            throw new IllegalArgumentException("UAS response supplied was of a different requestId");
        }
        throw new IllegalStateException("Auction was already closed. Can't process UAS response");
    }

    public final void a(AdConfig adConfig, id idVar, f5 f5Var) {
        wh.p.g(adConfig, "adConfig");
        h hVarP = p();
        if (hVarP != null) {
            hd.a(hVarP, adConfig, idVar, f5Var);
        }
    }

    public final void a(h hVar) {
        wh.p.g(hVar, "ad");
        try {
            if (p() != null) {
                jh.x.B(this.ads);
            }
        } catch (Exception unused) {
        }
        this.ads.add(0, hVar);
    }
}
