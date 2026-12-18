package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.environment.StringUtils;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class qs {
    public static final boolean A = false;
    public static final String A0 = "waitUntilAllProvidersFinishInit";
    public static final String A1 = "providerNetworkKey";
    public static final int B = 60;
    public static final String B0 = "sharedManagersThread";
    public static final String B1 = "spId";
    public static final int C = 10000;
    public static final String C0 = "parallelLoad";
    public static final String C1 = "mpis";
    public static final int D = 10000;
    public static final String D0 = "bidderExclusive";
    public static final String D1 = "auction";
    public static final int E = -1;
    public static final String E0 = "adapterTimeOutInSeconds";
    public static final String E1 = "auctionData";
    public static final int F = 5000;
    public static final String F0 = "atim";
    public static final String F1 = "auctioneerURL";
    public static final int G = 3;
    public static final String G0 = "bannerInterval";
    public static final String G1 = "extAuctioneerURL";
    public static final int H = 3;
    public static final String H0 = "isOneFlow";
    public static final String H1 = "objectPerWaterfall";
    public static final int I = 3;
    public static final String I0 = "expiredDurationInMinutes";
    public static final String I1 = "minTimeBeforeFirstAuction";
    public static final int J = 0;
    public static final String J0 = "server";
    public static final String J1 = "timeToWaitBeforeAuction";
    public static final int K = 2;
    public static final String K0 = "publisher";
    public static final String K1 = "timeToWaitBeforeLoad";
    public static final int L = 15;
    public static final String L0 = "console";
    public static final String L1 = "auctionRetryInterval";
    public static final long M = 10000;
    public static final String M0 = "sendUltraEvents";
    public static final String M1 = "isLoadWhileShow";
    public static final long N = 3000;
    public static final String N0 = "sendEventsToggle";
    public static final String N1 = "auctionTrials";
    public static final boolean O = false;
    public static final String O0 = "eventsCompression";
    public static final String O1 = "auctionTimeout";
    public static final boolean P = false;
    public static final String P0 = "eventsCompressionLevel";
    public static final String P1 = "auctionSavedHistory";
    public static final int Q = 30000;
    public static final String Q0 = "serverEventsURL";
    public static final String Q1 = "disableLoadWhileShowSupportFor";
    public static final int R = -1;
    public static final String R0 = "serverEventsType";
    public static final String R1 = "tokenPerAdapter";
    public static final int S = 5000;
    public static final String S0 = "backupThreshold";
    public static final String S1 = "enableAuctionFallback";
    public static final int T = 1;
    public static final String T0 = "maxNumberOfEvents";
    public static final String T1 = "timeToDeleteOldWaterfallAfterAuction";
    public static final boolean U = false;
    public static final String U0 = "maxEventsPerBatch";
    public static final String U1 = "compressAuctionRequest";
    public static final int V = 15000;
    public static final String V0 = "optOut";
    public static final String V1 = "compressAuctionResponse";
    public static final int W = 15000;
    public static final String W0 = "optIn";
    public static final String W1 = "encryptionVersion";
    public static final String X = "providerOrder";
    public static final String X0 = "triggerEvents";
    public static final String X1 = "shouldSendBannerBURLFromImpression";
    public static final String Y = "providerSettings";
    public static final String Y0 = "nonConnectivityEvents";
    public static final String Y1 = "impressionTimeout";
    public static final String Z = "configurations";
    public static final String Z0 = "shouldSendPublisherLogsOnUIThread";
    public static final String Z1 = "optInKeys";
    public static final String a0 = "genericParams";
    public static final String a1 = "pixel";
    public static final String a2 = "tokenGenericParams";
    public static final String b0 = "adUnits";
    public static final String b1 = "pixelEventsUrl";
    public static final String b2 = "compressToken";
    public static final String c0 = "providerLoadName";
    public static final String c1 = "pixelEventsEnabled";
    public static final String c2 = "compressExternalToken";
    public static final String d0 = "application";
    public static final String d1 = "placements";
    public static final String d2 = "instanceType";
    public static final String e0 = "rewardedVideo";
    public static final String e1 = "placementId";
    public static final String e2 = "maxAdsPerSession";
    public static final String f0 = "interstitial";
    public static final String f1 = "placementName";
    public static final String f2 = "reward";
    public static final String g0 = "banner";
    public static final String g1 = "delivery";
    public static final String g2 = "name";
    public static final String h0 = "nativeAd";
    public static final String h1 = "isDefault";
    public static final String h2 = "amount";
    public static final String i0 = "integration";
    public static final String i1 = "capping";
    public static final String i2 = "bannerRefreshRate";
    public static final String j0 = "loggers";
    public static final String j1 = "pacing";
    public static final String j2 = "protocolVersion";
    public static final String k0 = "segment";
    public static final String k1 = "enabled";
    public static final String k2 = "adFormats";
    public static final String l = "appKey";
    public static final String l0 = "events";
    public static final String l1 = "maxImpressions";
    public static final String l2 = "adUnits";
    public static final String m = "userId";
    public static final String m0 = "crashReporter";
    public static final String m1 = "numOfSeconds";
    public static final String m2 = "rewarded";
    public static final String n = "response";
    public static final String n0 = "token";
    public static final String n1 = "unit";
    public static final String o = "error";
    public static final String o0 = "external";
    public static final String o1 = "virtualItemName";
    public static final int p = 3;
    public static final String p0 = "mediationTypes";
    public static final String p1 = "virtualItemCount";
    public static final boolean q = false;
    public static final String q0 = "providerDefaultInstance";
    public static final String q1 = "uuidEnabled";
    public static final boolean r = true;
    public static final String r0 = "testSuite";
    public static final String r1 = "abt";
    public static final boolean s = true;
    public static final String s0 = "controllerUrl";
    public static final String s1 = "delayLoadFailure";
    public static final int t = 2;
    public static final String t0 = "AdQuality";
    public static final String t1 = "keysToInclude";
    public static final int u = 2;
    public static final String u0 = "initMode";
    public static final String u1 = "reporterURL";
    public static final int v = 1;
    public static final String v0 = "adq_init_blob";
    public static final String v1 = "reporterKeyword";
    public static final int w = 1;
    public static final String w0 = "settings";
    public static final String w1 = "includeANR";
    public static final boolean x = true;
    public static final String x0 = "collectBiddingDataTimeout";
    public static final String x1 = "timeout";
    public static final boolean y = false;
    public static final String y0 = "providers";
    public static final String y1 = "setIgnoreDebugger";
    public static final boolean z = false;
    public static final String z0 = "parallelInit";
    public static final String z1 = "adSourceName";
    private eq a;
    private gq b;
    private r8 c;
    private String d;
    private String e;
    private JSONObject f;
    private Context g;
    private a h;
    private fg.a i;
    private boolean j;
    private jc k;

    public enum a {
        NOT_SET("0"),
        CACHE("1"),
        SERVER("2");

        private final String a;

        a(String str) {
            this.a = str;
        }

        public String a() {
            return this.a;
        }
    }

    public qs(Context context, String str, String str2, String str3) {
        this.h = a.NOT_SET;
        this.j = false;
        this.g = context;
        this.i = qm.M().m();
        try {
            this.f = TextUtils.isEmpty(str3) ? IronSourceVideoBridge.jsonObjectInit() : IronSourceVideoBridge.jsonObjectInit(str3);
            this.j = n();
            s();
            q();
            r();
            this.d = TextUtils.isEmpty(str) ? "" : str;
            this.e = TextUtils.isEmpty(str2) ? "" : str2;
            b(this.f);
        } catch (JSONException e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
            a();
        }
    }

    public qs(qs qsVar) {
        this.h = a.NOT_SET;
        this.j = false;
        try {
            this.g = qsVar.d();
            this.f = IronSourceVideoBridge.jsonObjectInit(qsVar.f.toString());
            this.d = qsVar.d;
            this.e = qsVar.e;
            this.j = qsVar.j;
            this.a = qsVar.j();
            this.b = qsVar.k();
            this.c = qsVar.c();
            this.h = qsVar.h();
            this.i = qm.M().m();
            b(this.f);
        } catch (Exception e) {
            n9.d().a(e);
            a();
        }
    }

    private int a(JSONObject jSONObject, JSONObject jSONObject2, String str, int i) {
        int iOptInt = 0;
        if (jSONObject.has(str)) {
            iOptInt = jSONObject.optInt(str, 0);
        } else if (jSONObject2.has(str)) {
            iOptInt = jSONObject2.optInt(str, 0);
        }
        return iOptInt == 0 ? i : iOptInt;
    }

    private long a(JSONObject jSONObject, JSONObject jSONObject2, String str, long j) {
        long jOptLong;
        if (jSONObject.has(str)) {
            jOptLong = jSONObject.optLong(str, 0L);
        } else {
            jOptLong = jSONObject2.has(str) ? jSONObject2.optLong(str, 0L) : 0L;
        }
        return jOptLong == 0 ? j : jOptLong;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036 */
    private pp a(JSONObject jSONObject) {
        tp tpVar = null;
        if (jSONObject == null) {
            return null;
        }
        pp.b bVar = new pp.b();
        bVar.a(jSONObject.optBoolean(g1, true));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(i1);
        if (jSONObjectOptJSONObject != null) {
            String strOptString = jSONObjectOptJSONObject.optString(n1);
            if (!TextUtils.isEmpty(strOptString)) {
                tp tpVar2 = tp.b;
                if (tpVar2.toString().equals(strOptString)) {
                    tpVar = tpVar2;
                } else {
                    tpVar2 = tp.c;
                    if (tpVar2.toString().equals(strOptString)) {
                        tpVar = tpVar2;
                    }
                }
            }
            int iOptInt = jSONObjectOptJSONObject.optInt(l1, 0);
            bVar.a(jSONObjectOptJSONObject.optBoolean(k1, false) && iOptInt > 0, tpVar, iOptInt);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(j1);
        if (jSONObjectOptJSONObject2 != null) {
            int iOptInt2 = jSONObjectOptJSONObject2.optInt(m1, 0);
            bVar.a(jSONObjectOptJSONObject2.optBoolean(k1, false) && iOptInt2 > 0, iOptInt2);
        }
        return bVar.a();
    }

    public static a a(qs qsVar) {
        return qsVar != null ? qsVar.h() : a.NOT_SET;
    }

    private String a(String str) {
        try {
            JSONObject jSONObjectC = c(c(c(c(this.f, Z), k2), str), "adUnits");
            if (jSONObjectC == null) {
                return null;
            }
            Iterator<String> itKeys = jSONObjectC.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectC2 = c(jSONObjectC, next);
                if (jSONObjectC2 != null && jSONObjectC2.optBoolean(h1)) {
                    return next;
                }
            }
            return null;
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
            return null;
        }
    }

    private void a() {
        this.f = IronSourceVideoBridge.jsonObjectInit();
        this.d = "";
        this.e = "";
        this.a = new eq();
        this.b = gq.c();
        this.c = new r8.a().a();
        this.i = qm.M().m();
        b(this.f);
    }

    private boolean a(JSONObject jSONObject, JSONObject jSONObject2, String str, boolean z2) {
        if (jSONObject.has(str)) {
            return jSONObject.optBoolean(str, z2);
        }
        return jSONObject2.has(str) ? jSONObject2.optBoolean(str, z2) : z2;
    }

    private int[] a(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        int[] iArr = new int[jSONArrayOptJSONArray.length()];
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            iArr[i] = jSONArrayOptJSONArray.optInt(i);
        }
        return iArr;
    }

    public static iv b(qs qsVar) {
        return (qsVar == null || !qsVar.p()) ? iv.a() : qsVar.c().b().j();
    }

    private String b() {
        return this.j ? k2 : "adUnits";
    }

    private JSONArray b(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        if (!this.j) {
            return jSONObject.optJSONArray(str);
        }
        JSONObject jSONObjectC = c(jSONObject, str);
        String strA = a(str);
        if (jSONObjectC == null || strA == null) {
            return null;
        }
        return jSONObjectC.optJSONArray(strA);
    }

    private void b(JSONObject jSONObject) {
        this.k = new jc(jSONObject.optJSONObject("experiments"));
    }

    private boolean b(String str) {
        return this.b.a("Mediation") && StringUtils.toLowerCase("IronSource").equals(StringUtils.toLowerCase(str));
    }

    private com.ironsource.mediationsdk.adquality.a c(JSONObject jSONObject) {
        com.ironsource.mediationsdk.adquality.a aVar = new com.ironsource.mediationsdk.adquality.a();
        JSONObject jSONObjectC = c(jSONObject, t0);
        if (jSONObjectC != null) {
            aVar.a(jSONObjectC.optInt(u0, 0));
            new dk().b(jSONObjectC.optString(v0));
        }
        return aVar;
    }

    private JSONObject c(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(str);
        }
        return null;
    }

    private Context d() {
        return this.g;
    }

    private g7 d(JSONObject jSONObject) {
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt(e1, -1);
            String strOptString = jSONObject.optString(f1, "");
            boolean zOptBoolean = jSONObject.optBoolean(h1, false);
            pp ppVarA = a(jSONObject);
            if (iOptInt >= 0 && !TextUtils.isEmpty(strOptString)) {
                g7 g7Var = new g7(iOptInt, strOptString, zOptBoolean, ppVarA);
                if (ppVarA == null) {
                    return g7Var;
                }
                this.i.c(this.g, g7Var, IronSource.AD_UNIT.BANNER);
                return g7Var;
            }
        }
        return null;
    }

    private JSONObject d(JSONObject jSONObject, String str) {
        JSONObject jSONObjectC = c(jSONObject, str);
        return jSONObjectC != null ? jSONObjectC : IronSourceVideoBridge.jsonObjectInit();
    }

    private InterstitialPlacement e(JSONObject jSONObject) {
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt(e1, -1);
            String strOptString = jSONObject.optString(f1, "");
            boolean zOptBoolean = jSONObject.optBoolean(h1, false);
            pp ppVarA = a(jSONObject);
            if (iOptInt >= 0 && !TextUtils.isEmpty(strOptString)) {
                InterstitialPlacement interstitialPlacement = new InterstitialPlacement(iOptInt, strOptString, zOptBoolean, ppVarA);
                if (ppVarA == null) {
                    return interstitialPlacement;
                }
                this.i.c(this.g, interstitialPlacement, IronSource.AD_UNIT.INTERSTITIAL);
                return interstitialPlacement;
            }
        }
        return null;
    }

    private gn f(JSONObject jSONObject) {
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt(e1, -1);
            String strOptString = jSONObject.optString(f1, "");
            boolean zOptBoolean = jSONObject.optBoolean(h1, false);
            pp ppVarA = a(jSONObject);
            if (iOptInt >= 0 && !TextUtils.isEmpty(strOptString)) {
                gn gnVar = new gn(iOptInt, strOptString, zOptBoolean, ppVarA);
                if (ppVarA == null) {
                    return gnVar;
                }
                this.i.c(this.g, gnVar, IronSource.AD_UNIT.NATIVE_AD);
                return gnVar;
            }
        }
        return null;
    }

    private Placement g(JSONObject jSONObject) {
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt(e1, -1);
            String strOptString = jSONObject.optString(f1, "");
            boolean zOptBoolean = jSONObject.optBoolean(h1, false);
            String strOptString2 = jSONObject.optString(o1, "");
            int iOptInt2 = jSONObject.optInt(p1, -1);
            pp ppVarA = a(jSONObject);
            if (iOptInt >= 0 && !TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && iOptInt2 > 0) {
                Placement placement = new Placement(iOptInt, strOptString, zOptBoolean, strOptString2, iOptInt2, ppVarA);
                if (ppVarA == null) {
                    return placement;
                }
                this.i.c(this.g, placement, IronSource.AD_UNIT.REWARDED_VIDEO);
                return placement;
            }
        }
        return null;
    }

    private uu h(JSONObject jSONObject) {
        uu uuVar = new uu();
        JSONObject jSONObjectC = c(jSONObject, r0);
        if (jSONObjectC != null) {
            uuVar.b(jSONObjectC.optString("controllerUrl"));
        }
        return uuVar;
    }

    private String l() {
        return this.j ? m2 : e0;
    }

    private boolean m() {
        JSONObject jSONObjectC;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectC2 = c(this.f, X);
        JSONArray jSONArrayNames = jSONObjectC2.names();
        if (jSONArrayNames == null) {
            return true;
        }
        JSONObject jSONObjectC3 = c(c(this.f, Z), b());
        for (int i = 0; i < jSONArrayNames.length(); i++) {
            String strOptString = jSONArrayNames.optString(i);
            JSONArray jSONArrayOptJSONArray2 = jSONObjectC2.optJSONArray(strOptString);
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() != 0 && (jSONObjectC = c(jSONObjectC3, strOptString)) != null && ((jSONArrayOptJSONArray = jSONObjectC.optJSONArray(d1)) == null || jSONArrayOptJSONArray.length() == 0)) {
                return false;
            }
        }
        return true;
    }

    private boolean n() {
        int iOptInt;
        try {
            iOptInt = this.f.optInt(j2, 0);
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
            iOptInt = 0;
        }
        return iOptInt == 1;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x00a6 */
    private void q() {
        String str;
        String str2;
        String str3;
        String str4;
        JSONObject jSONObject;
        String str5;
        cr crVar;
        String str6;
        String str7;
        String str8;
        JSONObject jSONObject2;
        String str9;
        qj qjVar;
        String str10;
        String str11;
        String str12;
        String str13;
        t6 t6Var;
        t6 t6Var2;
        String str14;
        String str15;
        JSONObject jSONObject3;
        String str16;
        String str17;
        JSONObject jSONObject4;
        String str18;
        String str19;
        vm vmVar;
        boolean zOptBoolean;
        String str20;
        JSONObject jSONObjectC;
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        n5 n5Var;
        JSONObject jSONObjectC2;
        int[] iArr5;
        int[] iArr6;
        int[] iArr7;
        int[] iArr8;
        n5 n5Var2;
        n5 n5Var3;
        int[] iArr9;
        int[] iArr10;
        int[] iArr11;
        int[] iArr12;
        n5 n5Var4;
        int[] iArr13;
        int[] iArr14;
        int[] iArr15;
        int[] iArr16;
        n5 n5Var5;
        try {
            JSONObject jSONObjectC3 = c(this.f, Z);
            JSONObject jSONObjectC4 = c(jSONObjectC3, b());
            JSONObject jSONObjectC5 = c(jSONObjectC3, d0);
            JSONObject jSONObjectC6 = c(jSONObjectC4, l());
            JSONObject jSONObjectC7 = c(jSONObjectC4, f0);
            JSONObject jSONObjectC8 = c(jSONObjectC4, g0);
            JSONObject jSONObjectC9 = c(jSONObjectC4, h0);
            JSONObject jSONObjectC10 = c(jSONObjectC5, l0);
            JSONObject jSONObjectC11 = c(jSONObjectC5, j0);
            JSONObject jSONObjectC12 = c(jSONObjectC5, n0);
            JSONObject jSONObjectC13 = c(jSONObjectC5, k0);
            JSONObject jSONObjectC14 = c(jSONObjectC5, D1);
            JSONObject jSONObjectC15 = c(jSONObjectC5, m0);
            JSONObject jSONObjectC16 = c(jSONObjectC5, w0);
            JSONObject jSONObjectC17 = c(jSONObjectC5, o0);
            JSONObject jSONObjectC18 = c(jSONObjectC10, a1);
            if (jSONObjectC5 != null) {
                IronSourceUtils.saveBooleanToSharedPrefs(this.g, q1, jSONObjectC5.optBoolean(q1, true));
            }
            if (jSONObjectC10 != null) {
                String strOptString = jSONObjectC10.optString(r1);
                if (TextUtils.isEmpty(strOptString)) {
                    str = null;
                } else {
                    sj.i().a(strOptString);
                    er.i().a(strOptString);
                    str = strOptString;
                }
            } else {
                str = null;
            }
            String str21 = P0;
            String str22 = E1;
            String str23 = O0;
            JSONObject jSONObject5 = jSONObjectC14;
            String str24 = W0;
            str24 = W0;
            String str25 = V0;
            str25 = V0;
            if (jSONObjectC6 != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectC6.optJSONArray(d1);
                JSONObject jSONObjectC19 = c(jSONObjectC6, l0);
                JSONObject jSONObjectD = d(jSONObjectC6, y0);
                long jOptLong = jSONObjectC6.optLong(x0, N);
                boolean zOptBoolean2 = jSONObjectD.optBoolean(z0, false);
                boolean zOptBoolean3 = jSONObjectD.optBoolean(A0, false);
                boolean zOptBoolean4 = jSONObjectC6.optBoolean(B0, true);
                int iA = a(jSONObjectC6, jSONObjectC5, C0, 2);
                boolean zA = a(jSONObjectC6, jSONObjectC5, D0, true);
                int iA2 = a(jSONObjectC6, jSONObjectC5, E0, 60);
                int iA3 = a(jSONObjectC6, jSONObjectC5, I0, -1);
                int iA4 = a(jSONObjectC6, jSONObjectC5, s1, 3);
                boolean zA2 = a(jSONObjectC6, jSONObjectC5, H0, false);
                JSONObject jSONObjectMergeJsons = IronSourceUtils.mergeJsons(jSONObjectC19, jSONObjectC10);
                boolean zOptBoolean5 = jSONObjectMergeJsons.optBoolean(M0, false);
                boolean zOptBoolean6 = jSONObjectMergeJsons.optBoolean(N0, false);
                boolean zOptBoolean7 = jSONObjectMergeJsons.optBoolean(O0, false);
                int iOptInt = jSONObjectMergeJsons.optInt(P0, -1);
                String strOptString2 = jSONObjectMergeJsons.optString(Q0, "");
                String strOptString3 = jSONObjectMergeJsons.optString(R0, "");
                int iOptInt2 = jSONObjectMergeJsons.optInt(S0, -1);
                int iOptInt3 = jSONObjectMergeJsons.optInt(T0, -1);
                int iOptInt4 = jSONObjectMergeJsons.optInt(U0, 5000);
                JSONArray jSONArrayOptJSONArray2 = jSONObjectMergeJsons.optJSONArray(str25);
                if (jSONArrayOptJSONArray2 != null) {
                    int[] iArr17 = new int[jSONArrayOptJSONArray2.length()];
                    for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                        iArr17[i] = jSONArrayOptJSONArray2.optInt(i);
                    }
                    iArr13 = iArr17;
                } else {
                    iArr13 = null;
                }
                JSONArray jSONArrayOptJSONArray3 = jSONObjectMergeJsons.optJSONArray(str24);
                if (jSONArrayOptJSONArray3 != null) {
                    int[] iArr18 = new int[jSONArrayOptJSONArray3.length()];
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                        iArr18[i3] = jSONArrayOptJSONArray3.optInt(i3);
                    }
                    iArr14 = iArr18;
                } else {
                    iArr14 = null;
                }
                JSONArray jSONArrayOptJSONArray4 = jSONObjectMergeJsons.optJSONArray(X0);
                if (jSONArrayOptJSONArray4 != null) {
                    int[] iArr19 = new int[jSONArrayOptJSONArray4.length()];
                    for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                        iArr19[i4] = jSONArrayOptJSONArray4.optInt(i4);
                    }
                    iArr15 = iArr19;
                } else {
                    iArr15 = null;
                }
                JSONArray jSONArrayOptJSONArray5 = jSONObjectMergeJsons.optJSONArray(Y0);
                if (jSONArrayOptJSONArray5 != null) {
                    int[] iArr20 = new int[jSONArrayOptJSONArray5.length()];
                    for (int i5 = 0; i5 < jSONArrayOptJSONArray5.length(); i5++) {
                        iArr20[i5] = jSONArrayOptJSONArray5.optInt(i5);
                    }
                    iArr16 = iArr20;
                } else {
                    iArr16 = null;
                }
                f4 f4Var = new f4(zOptBoolean5, zOptBoolean6, zOptBoolean7, iOptInt, strOptString2, strOptString3, iOptInt2, iOptInt3, iOptInt4, iArr13, iArr14, iArr15, iArr16);
                if (jSONObject5 != null) {
                    JSONObject jSONObjectC20 = c(jSONObject5, l());
                    String strOptString4 = jSONObject5.optString(str22, "");
                    String strOptString5 = jSONObject5.optString(F1, "");
                    String strOptString6 = jSONObject5.optString(G1, "");
                    int iOptInt5 = jSONObject5.optInt(N1, 2);
                    str22 = str22;
                    long jOptLong2 = jSONObject5.optLong(O1, M);
                    int iOptInt6 = jSONObject5.optInt(P1, 15);
                    boolean zOptBoolean8 = jSONObject5.optBoolean(U1, false);
                    boolean zOptBoolean9 = jSONObject5.optBoolean(V1, false);
                    int iOptInt7 = jSONObject5.optInt(W1, 1);
                    boolean zOptBoolean10 = jSONObject5.optBoolean(R1, false);
                    boolean zOptBoolean11 = jSONObjectC20.optBoolean(S1, true);
                    int iOptInt8 = jSONObjectC20.optInt(I1, 2000);
                    int iOptInt9 = jSONObjectC20.optInt(L1, Q);
                    jSONObject5 = jSONObject5;
                    int iOptInt10 = jSONObjectC20.optInt(J1, 5000);
                    str5 = "";
                    int iOptInt11 = jSONObjectC20.optInt(K1, 50);
                    str2 = s1;
                    boolean zOptBoolean12 = jSONObjectC20.optBoolean(H1, false);
                    boolean zOptBoolean13 = jSONObjectC20.optBoolean(M1, true);
                    int iOptInt12 = jSONObjectC20.optInt(T1, Q);
                    jSONObject = jSONObjectC5;
                    str3 = A0;
                    str4 = z0;
                    n5Var5 = new n5(strOptString4, strOptString5, strOptString6, iOptInt5, iOptInt6, jOptLong2, iOptInt8, iOptInt9, iOptInt10, iOptInt11, zOptBoolean13, iOptInt12, zOptBoolean8, zOptBoolean9, zOptBoolean12, iOptInt7, false, zOptBoolean10, zOptBoolean11);
                    JSONArray jSONArrayOptJSONArray6 = jSONObjectC20.optJSONArray(Q1);
                    if (jSONArrayOptJSONArray6 != null) {
                        for (int i6 = 0; i6 < jSONArrayOptJSONArray6.length(); i6++) {
                            n5Var5.a(jSONArrayOptJSONArray6.optString(i6));
                        }
                    }
                } else {
                    str2 = s1;
                    str3 = A0;
                    str4 = z0;
                    jSONObject = jSONObjectC5;
                    str5 = "";
                    n5Var5 = new n5();
                }
                cr crVar2 = new cr(iA, zA, iA2, iA3, f4Var, n5Var5, iA4, zA2, jOptLong, zOptBoolean2, zOptBoolean3, zOptBoolean4);
                if (jSONArrayOptJSONArray != null) {
                    for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                        Placement placementG = g(jSONArrayOptJSONArray.optJSONObject(i7));
                        if (placementG != null) {
                            crVar2.a(placementG);
                        }
                    }
                }
                crVar = crVar2;
            } else {
                str2 = s1;
                str3 = A0;
                str4 = z0;
                jSONObject = jSONObjectC5;
                str23 = O0;
                jSONObjectC10 = jSONObjectC10;
                str5 = "";
                crVar = null;
            }
            if (jSONObjectC7 != null) {
                str7 = d1;
                JSONArray jSONArrayOptJSONArray7 = jSONObjectC7.optJSONArray(str7);
                str8 = l0;
                JSONObject jSONObjectC21 = c(jSONObjectC7, str8);
                JSONObject jSONObjectD2 = d(jSONObjectC7, y0);
                long jOptLong3 = jSONObjectC7.optLong(x0, N);
                str9 = str4;
                boolean zOptBoolean14 = jSONObjectD2.optBoolean(str9, false);
                boolean zOptBoolean15 = jSONObjectD2.optBoolean(str3, false);
                boolean zOptBoolean16 = jSONObjectC7.optBoolean(B0, true);
                jSONObject2 = jSONObject;
                int iA5 = a(jSONObjectC7, jSONObject2, C0, 2);
                boolean zA3 = a(jSONObjectC7, jSONObject2, D0, false);
                int iA6 = a(jSONObjectC7, jSONObject2, E0, 60);
                String str26 = str2;
                int iA7 = a(jSONObjectC7, jSONObject2, str26, 3);
                str2 = str26;
                boolean zA4 = a(jSONObjectC7, jSONObject2, H0, false);
                JSONObject jSONObject6 = jSONObjectC10;
                JSONObject jSONObjectMergeJsons2 = IronSourceUtils.mergeJsons(jSONObjectC21, jSONObject6);
                boolean zOptBoolean17 = jSONObjectMergeJsons2.optBoolean(N0, false);
                String str27 = str23;
                boolean zOptBoolean18 = jSONObjectMergeJsons2.optBoolean(str27, false);
                str23 = str27;
                int iOptInt13 = jSONObjectMergeJsons2.optInt(P0, -1);
                String str28 = str5;
                String strOptString7 = jSONObjectMergeJsons2.optString(Q0, str28);
                String strOptString8 = jSONObjectMergeJsons2.optString(R0, str28);
                jSONObjectC10 = jSONObject6;
                int iOptInt14 = jSONObjectMergeJsons2.optInt(S0, -1);
                int iOptInt15 = jSONObjectMergeJsons2.optInt(T0, -1);
                int iOptInt16 = jSONObjectMergeJsons2.optInt(U0, 5000);
                JSONArray jSONArrayOptJSONArray8 = jSONObjectMergeJsons2.optJSONArray(str25);
                if (jSONArrayOptJSONArray8 != null) {
                    int[] iArr21 = new int[jSONArrayOptJSONArray8.length()];
                    for (int i8 = 0; i8 < jSONArrayOptJSONArray8.length(); i8++) {
                        iArr21[i8] = jSONArrayOptJSONArray8.optInt(i8);
                    }
                    iArr9 = iArr21;
                } else {
                    iArr9 = null;
                }
                JSONArray jSONArrayOptJSONArray9 = jSONObjectMergeJsons2.optJSONArray(str24);
                if (jSONArrayOptJSONArray9 != null) {
                    int[] iArr22 = new int[jSONArrayOptJSONArray9.length()];
                    for (int i9 = 0; i9 < jSONArrayOptJSONArray9.length(); i9++) {
                        iArr22[i9] = jSONArrayOptJSONArray9.optInt(i9);
                    }
                    iArr10 = iArr22;
                } else {
                    iArr10 = null;
                }
                JSONArray jSONArrayOptJSONArray10 = jSONObjectMergeJsons2.optJSONArray(X0);
                if (jSONArrayOptJSONArray10 != null) {
                    int[] iArr23 = new int[jSONArrayOptJSONArray10.length()];
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray10.length(); i10++) {
                        iArr23[i10] = jSONArrayOptJSONArray10.optInt(i10);
                    }
                    iArr11 = iArr23;
                } else {
                    iArr11 = null;
                }
                JSONArray jSONArrayOptJSONArray11 = jSONObjectMergeJsons2.optJSONArray(Y0);
                if (jSONArrayOptJSONArray11 != null) {
                    int[] iArr24 = new int[jSONArrayOptJSONArray11.length()];
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray11.length(); i11++) {
                        iArr24[i11] = jSONArrayOptJSONArray11.optInt(i11);
                    }
                    iArr12 = iArr24;
                } else {
                    iArr12 = null;
                }
                f4 f4Var2 = new f4(false, zOptBoolean17, zOptBoolean18, iOptInt13, strOptString7, strOptString8, iOptInt14, iOptInt15, iOptInt16, iArr9, iArr10, iArr11, iArr12);
                if (jSONObject5 != null) {
                    JSONObject jSONObject7 = jSONObject5;
                    JSONObject jSONObjectC22 = c(jSONObject7, f0);
                    str6 = str22;
                    jSONObject5 = jSONObject7;
                    n5Var4 = new n5(jSONObject7.optString(str6, str28), jSONObject7.optString(F1, str28), jSONObject7.optString(G1, str28), jSONObject7.optInt(N1, 2), jSONObject7.optInt(P1, 15), jSONObject7.optLong(O1, M), jSONObjectC22.optInt(I1, 2000), 0L, 0L, 0L, true, 0, jSONObject7.optBoolean(U1, false), jSONObject7.optBoolean(V1, false), true, jSONObject7.optInt(W1, 1), false, jSONObject7.optBoolean(R1, false), jSONObjectC22.optBoolean(S1, true));
                } else {
                    str6 = str22;
                    n5Var4 = new n5();
                }
                qj qjVar2 = new qj(iA5, zA3, iA6, f4Var2, n5Var4, iA7, zA4, jOptLong3, zOptBoolean14, zOptBoolean15, zOptBoolean16);
                if (jSONArrayOptJSONArray7 != null) {
                    for (int i12 = 0; i12 < jSONArrayOptJSONArray7.length(); i12++) {
                        InterstitialPlacement interstitialPlacementE = e(jSONArrayOptJSONArray7.optJSONObject(i12));
                        if (interstitialPlacementE != null) {
                            qjVar2.a(interstitialPlacementE);
                        }
                    }
                }
                qjVar = qjVar2;
            } else {
                str6 = str22;
                str7 = d1;
                str8 = l0;
                jSONObject2 = jSONObject;
                str9 = str4;
                qjVar = null;
            }
            if (jSONObjectC8 != null) {
                JSONArray jSONArrayOptJSONArray12 = jSONObjectC8.optJSONArray(str7);
                JSONObject jSONObjectC23 = c(jSONObjectC8, str8);
                JSONObject jSONObjectD3 = d(jSONObjectC8, y0);
                str13 = str3;
                str10 = str6;
                str11 = B0;
                String str29 = str5;
                JSONArray jSONArray = jSONArrayOptJSONArray12;
                JSONObject jSONObject8 = jSONObjectC10;
                long jA = a(jSONObjectC8, jSONObject2, F0, M);
                int iA8 = a(jSONObjectC8, jSONObject2, str2, 3);
                int iOptInt17 = jSONObjectC8.optInt(G0, 60);
                long jOptLong4 = jSONObjectC8.optLong(Y1, 15000L);
                boolean zA5 = a(jSONObjectC8, jSONObject2, H0, false);
                long jOptLong5 = jSONObjectC8.optLong(x0, N);
                boolean zOptBoolean19 = jSONObjectD3.optBoolean(str9, false);
                boolean zOptBoolean20 = jSONObjectD3.optBoolean(str13, false);
                boolean zOptBoolean21 = jSONObjectC8.optBoolean(str11, true);
                JSONObject jSONObjectMergeJsons3 = IronSourceUtils.mergeJsons(jSONObjectC23, jSONObject8);
                boolean zOptBoolean22 = jSONObjectMergeJsons3.optBoolean(N0, false);
                str12 = str23;
                boolean zOptBoolean23 = jSONObjectMergeJsons3.optBoolean(str12, false);
                int iOptInt18 = jSONObjectMergeJsons3.optInt(P0, -1);
                String strOptString9 = jSONObjectMergeJsons3.optString(Q0, str29);
                String strOptString10 = jSONObjectMergeJsons3.optString(R0, str29);
                int iOptInt19 = jSONObjectMergeJsons3.optInt(S0, -1);
                int iOptInt20 = jSONObjectMergeJsons3.optInt(T0, -1);
                int iOptInt21 = jSONObjectMergeJsons3.optInt(U0, 5000);
                JSONArray jSONArrayOptJSONArray13 = jSONObjectMergeJsons3.optJSONArray(str25);
                if (jSONArrayOptJSONArray13 != null) {
                    int[] iArr25 = new int[jSONArrayOptJSONArray13.length()];
                    for (int i13 = 0; i13 < jSONArrayOptJSONArray13.length(); i13++) {
                        iArr25[i13] = jSONArrayOptJSONArray13.optInt(i13);
                    }
                    iArr5 = iArr25;
                } else {
                    iArr5 = null;
                }
                String str30 = str24;
                JSONArray jSONArrayOptJSONArray14 = jSONObjectMergeJsons3.optJSONArray(str30);
                if (jSONArrayOptJSONArray14 != null) {
                    int[] iArr26 = new int[jSONArrayOptJSONArray14.length()];
                    for (int i14 = 0; i14 < jSONArrayOptJSONArray14.length(); i14++) {
                        iArr26[i14] = jSONArrayOptJSONArray14.optInt(i14);
                    }
                    iArr6 = iArr26;
                } else {
                    iArr6 = null;
                }
                JSONArray jSONArrayOptJSONArray15 = jSONObjectMergeJsons3.optJSONArray(X0);
                if (jSONArrayOptJSONArray15 != null) {
                    int[] iArr27 = new int[jSONArrayOptJSONArray15.length()];
                    for (int i15 = 0; i15 < jSONArrayOptJSONArray15.length(); i15++) {
                        iArr27[i15] = jSONArrayOptJSONArray15.optInt(i15);
                    }
                    iArr7 = iArr27;
                } else {
                    iArr7 = null;
                }
                JSONArray jSONArrayOptJSONArray16 = jSONObjectMergeJsons3.optJSONArray(Y0);
                if (jSONArrayOptJSONArray16 != null) {
                    int[] iArr28 = new int[jSONArrayOptJSONArray16.length()];
                    for (int i16 = 0; i16 < jSONArrayOptJSONArray16.length(); i16++) {
                        iArr28[i16] = jSONArrayOptJSONArray16.optInt(i16);
                    }
                    iArr8 = iArr28;
                } else {
                    iArr8 = null;
                }
                f4 f4Var3 = new f4(false, zOptBoolean22, zOptBoolean23, iOptInt18, strOptString9, strOptString10, iOptInt19, iOptInt20, iOptInt21, iArr5, iArr6, iArr7, iArr8);
                if (jSONObject5 != null) {
                    JSONObject jSONObject9 = jSONObject5;
                    JSONObject jSONObjectC24 = c(jSONObject9, g0);
                    if (jSONObjectC24 != null) {
                        str5 = str29;
                        jSONObject5 = jSONObject9;
                        str10 = str10;
                        str24 = str30;
                        jSONObjectC10 = jSONObject8;
                        n5Var3 = new n5(jSONObject9.optString(str10, str29), jSONObject9.optString(F1, str29), jSONObject9.optString(G1, str29), jSONObject9.optInt(N1, 2), jSONObject9.optInt(P1, 15), jSONObject9.optLong(O1, M), jSONObjectC24.optInt(I1, 2000), jSONObjectC24.optInt(L1, 15000), jSONObjectC24.optInt(J1, 50), 0L, jSONObjectC24.optBoolean(M1, false), 0, jSONObject9.optBoolean(U1, false), jSONObject9.optBoolean(V1, false), jSONObjectC24.optBoolean(H1, true), jSONObject9.optInt(W1, 1), jSONObjectC24.optBoolean(X1, true), jSONObject9.optBoolean(R1, false), jSONObjectC24.optBoolean(S1, true));
                    } else {
                        jSONObject5 = jSONObject9;
                        n5Var2 = new n5();
                        n5Var3 = n5Var2;
                    }
                } else {
                    n5Var2 = new n5();
                    n5Var3 = n5Var2;
                }
                t6 t6Var3 = new t6(1, jA, false, f4Var3, iOptInt17, n5Var3, iA8, zA5, jOptLong5, zOptBoolean19, zOptBoolean20, zOptBoolean21, jOptLong4);
                if (jSONArray != null) {
                    int i17 = 0;
                    while (i17 < jSONArray.length()) {
                        JSONArray jSONArray2 = jSONArray;
                        g7 g7VarD = d(jSONArray2.optJSONObject(i17));
                        if (g7VarD != null) {
                            t6Var3.a(g7VarD);
                        }
                        i17++;
                        jSONArray = jSONArray2;
                    }
                }
                t6Var = t6Var3;
            } else {
                str10 = str6;
                str11 = B0;
                str25 = str25;
                str21 = P0;
                str12 = str23;
                jSONObjectC10 = jSONObjectC10;
                str5 = str5;
                str2 = str2;
                str13 = str3;
                t6Var = null;
            }
            if (jSONObjectC9 != null) {
                JSONArray jSONArrayOptJSONArray17 = jSONObjectC9.optJSONArray(str7);
                String str31 = str8;
                JSONObject jSONObjectC25 = c(jSONObjectC9, str31);
                JSONObject jSONObjectD4 = d(jSONObjectC9, y0);
                t6Var2 = t6Var;
                str17 = str31;
                String str32 = str10;
                JSONObject jSONObject10 = jSONObject5;
                long jA2 = a(jSONObjectC9, jSONObject2, F0, M);
                int iA9 = a(jSONObjectC9, jSONObject2, str2, 0);
                long jOptLong6 = jSONObjectC9.optLong(x0, N);
                boolean zOptBoolean24 = jSONObjectD4.optBoolean(str9, false);
                boolean zOptBoolean25 = jSONObjectD4.optBoolean(str13, false);
                boolean zOptBoolean26 = jSONObjectC9.optBoolean(str11, true);
                jSONObject4 = jSONObjectC10;
                JSONObject jSONObjectMergeJsons4 = IronSourceUtils.mergeJsons(jSONObjectC25, jSONObject4);
                boolean zOptBoolean27 = jSONObjectMergeJsons4.optBoolean(N0, false);
                str14 = str12;
                boolean zOptBoolean28 = jSONObjectMergeJsons4.optBoolean(str14, false);
                str18 = str21;
                int iOptInt22 = jSONObjectMergeJsons4.optInt(str18, -1);
                str19 = str5;
                String strOptString11 = jSONObjectMergeJsons4.optString(Q0, str19);
                String strOptString12 = jSONObjectMergeJsons4.optString(R0, str19);
                int iOptInt23 = jSONObjectMergeJsons4.optInt(S0, -1);
                int iOptInt24 = jSONObjectMergeJsons4.optInt(T0, -1);
                int iOptInt25 = jSONObjectMergeJsons4.optInt(U0, 5000);
                str15 = str25;
                JSONArray jSONArrayOptJSONArray18 = jSONObjectMergeJsons4.optJSONArray(str15);
                if (jSONArrayOptJSONArray18 != null) {
                    int[] iArr29 = new int[jSONArrayOptJSONArray18.length()];
                    for (int i18 = 0; i18 < jSONArrayOptJSONArray18.length(); i18++) {
                        iArr29[i18] = jSONArrayOptJSONArray18.optInt(i18);
                    }
                    iArr = iArr29;
                } else {
                    iArr = null;
                }
                str16 = str24;
                JSONArray jSONArrayOptJSONArray19 = jSONObjectMergeJsons4.optJSONArray(str16);
                if (jSONArrayOptJSONArray19 != null) {
                    int[] iArr30 = new int[jSONArrayOptJSONArray19.length()];
                    for (int i19 = 0; i19 < jSONArrayOptJSONArray19.length(); i19++) {
                        iArr30[i19] = jSONArrayOptJSONArray19.optInt(i19);
                    }
                    iArr2 = iArr30;
                } else {
                    iArr2 = null;
                }
                JSONArray jSONArrayOptJSONArray20 = jSONObjectMergeJsons4.optJSONArray(X0);
                if (jSONArrayOptJSONArray20 != null) {
                    int[] iArr31 = new int[jSONArrayOptJSONArray20.length()];
                    for (int i20 = 0; i20 < jSONArrayOptJSONArray20.length(); i20++) {
                        iArr31[i20] = jSONArrayOptJSONArray20.optInt(i20);
                    }
                    iArr3 = iArr31;
                } else {
                    iArr3 = null;
                }
                JSONArray jSONArrayOptJSONArray21 = jSONObjectMergeJsons4.optJSONArray(Y0);
                if (jSONArrayOptJSONArray21 != null) {
                    int[] iArr32 = new int[jSONArrayOptJSONArray21.length()];
                    for (int i21 = 0; i21 < jSONArrayOptJSONArray21.length(); i21++) {
                        iArr32[i21] = jSONArrayOptJSONArray21.optInt(i21);
                    }
                    iArr4 = iArr32;
                } else {
                    iArr4 = null;
                }
                f4 f4Var4 = new f4(false, zOptBoolean27, zOptBoolean28, iOptInt22, strOptString11, strOptString12, iOptInt23, iOptInt24, iOptInt25, iArr, iArr2, iArr3, iArr4);
                jSONObject3 = jSONObject10;
                if (jSONObject3 == null || (jSONObjectC2 = c(jSONObject3, h0)) == null) {
                    n5 n5Var6 = new n5();
                    n5Var = n5Var6;
                } else {
                    str10 = str32;
                    n5Var = new n5(jSONObject3.optString(str10, str19), jSONObject3.optString(F1, str19), jSONObject3.optString(G1, str19), jSONObject3.optInt(N1, 2), jSONObject3.optInt(P1, 15), jSONObject3.optLong(O1, M), jSONObjectC2.optInt(I1, 2000), 0L, 0L, 0L, true, 0, jSONObject3.optBoolean(U1, false), jSONObject3.optBoolean(V1, false), true, jSONObject3.optInt(W1, 1), false, jSONObject3.optBoolean(R1, false), jSONObjectC2.optBoolean(S1, true));
                }
                vmVar = new vm(1, jA2, false, f4Var4, n5Var, iA9, jOptLong6, zOptBoolean24, zOptBoolean25, zOptBoolean26);
                if (jSONArrayOptJSONArray17 != null) {
                    for (int i22 = 0; i22 < jSONArrayOptJSONArray17.length(); i22++) {
                        gn gnVarF = f(jSONArrayOptJSONArray17.optJSONObject(i22));
                        if (gnVarF != null) {
                            vmVar.a(gnVarF);
                        }
                    }
                }
            } else {
                t6Var2 = t6Var;
                str14 = str12;
                str15 = str25;
                str10 = str10;
                jSONObject3 = jSONObject5;
                str16 = str24;
                str17 = str8;
                jSONObject4 = jSONObjectC10;
                str18 = str21;
                str19 = str5;
                vmVar = null;
            }
            iv ivVar = new iv();
            if (jSONObjectC12 != null) {
                JSONArray jSONArrayOptJSONArray22 = jSONObjectC12.optJSONArray(Z1);
                if (jSONArrayOptJSONArray22 != null) {
                    for (int i23 = 0; i23 < jSONArrayOptJSONArray22.length(); i23++) {
                        ivVar.a(jSONArrayOptJSONArray22.optString(i23));
                    }
                }
                JSONObject jSONObjectOptJSONObject = jSONObjectC12.optJSONObject(a2);
                if (jSONObjectOptJSONObject != null) {
                    ivVar.a(jSONObjectOptJSONObject);
                }
                ivVar.a(jSONObjectC12.optBoolean(b2, true));
            }
            np npVar = new np();
            if (jSONObjectC18 != null) {
                String strOptString13 = jSONObjectC18.optString(b1, "https://o-sdk.mediation.unity3d.com/mediation?adUnit=3");
                zOptBoolean = jSONObjectC18.optBoolean(c1, true);
                npVar.a(strOptString13);
            } else {
                zOptBoolean = true;
            }
            npVar.b(zOptBoolean);
            if (zOptBoolean) {
                npVar.b(a(jSONObject4, str15));
                npVar.a(a(jSONObject4, str16));
                npVar.a(jSONObject4.optBoolean(str14, false));
                npVar.a(jSONObject4.optInt(str18, -1));
            }
            m4 m4Var = new m4(jSONObjectC11.optInt(J0, 3), jSONObjectC11.optInt(K0, 3), jSONObjectC11.optInt(L0, 3), jSONObjectC11.optBoolean(Z0, false));
            c4 c4Var = new c4();
            if (jSONObjectC15 != null) {
                c4Var.a(jSONObjectC15.optBoolean(k1, false));
                c4Var.c(jSONObjectC15.optString(u1, str19));
                c4Var.b(jSONObjectC15.optString(v1, str19));
                c4Var.c(jSONObjectC15.optBoolean(w1, false));
                c4Var.a(jSONObjectC15.optInt(x1, 5000));
                c4Var.b(jSONObjectC15.optBoolean(y1, false));
                JSONArray jSONArrayOptJSONArray23 = jSONObjectC15.optJSONArray(t1);
                if (jSONArrayOptJSONArray23 != null) {
                    for (int i24 = 0; i24 < jSONArrayOptJSONArray23.length(); i24++) {
                        c4Var.a(jSONArrayOptJSONArray23.optString(i24));
                    }
                }
            }
            rs rsVar = jSONObjectC13 != null ? new rs(jSONObjectC13.optString(g2, str19), jSONObjectC13.optString("id", "-1"), jSONObjectC13.optJSONObject("custom")) : null;
            if (jSONObjectC16 == null) {
                jSONObjectC16 = IronSourceVideoBridge.jsonObjectInit();
            }
            i4 i4Var = new i4(jSONObjectC16);
            h4 h4Var = new h4();
            if (jSONObjectC17 != null) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectC17.optJSONObject(p0);
                Map map = new HashMap();
                if (jSONObjectOptJSONObject2 != null) {
                    map = IronSourceUtils.parseJsonToStringMap(jSONObjectOptJSONObject2);
                }
                h4Var = new h4(map);
            }
            h4 h4Var2 = h4Var;
            w3 w3Var = new w3();
            if (jSONObject3 != null) {
                w3Var = new w3(jSONObject3.optString(str10));
            }
            y3 y3Var = new y3(m4Var, rsVar, ivVar, jSONObject2.optBoolean(i0, false), c4Var, i4Var, h4Var2, npVar, w3Var, str);
            uu uuVarH = h(jSONObjectC3);
            com.ironsource.mediationsdk.adquality.a aVarC = c(jSONObjectC3);
            r8.a aVar = new r8.a();
            aVar.a(crVar);
            aVar.a(qjVar);
            aVar.a(t6Var2);
            aVar.a(vmVar);
            aVar.a(y3Var);
            aVar.b(uuVarH);
            aVar.a(aVarC);
            r8 r8VarA = aVar.a();
            this.c = r8VarA;
            IronLog.INTERNAL.verbose(r8VarA.toString());
            JSONObject jSONObjectC26 = c(jSONObject4, a0);
            if (jSONObjectC26 != null && (jSONObjectC = c(jSONObjectC26, (str20 = str17))) != null) {
                jSONObjectC26.remove(str20);
                Map jsonToStringMap = IronSourceUtils.parseJsonToStringMap(jSONObjectC);
                er.i().b(jsonToStringMap);
                sj.i().b(jsonToStringMap);
            }
            if (jSONObjectC26 != null) {
                Map jsonToStringMap2 = IronSourceUtils.parseJsonToStringMap(jSONObjectC26);
                er.i().a(jsonToStringMap2);
                sj.i().a(jsonToStringMap2);
            }
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private void r() {
        try {
            JSONObject jSONObjectC = c(this.f, X);
            JSONArray jSONArrayB = b(jSONObjectC, l());
            JSONArray jSONArrayB2 = b(jSONObjectC, f0);
            JSONArray jSONArrayB3 = b(jSONObjectC, g0);
            JSONArray jSONArrayB4 = b(jSONObjectC, h0);
            this.a = new eq();
            if (jSONArrayB != null && c() != null && c().f() != null) {
                for (int i = 0; i < jSONArrayB.length(); i++) {
                    String strOptString = jSONArrayB.optString(i);
                    this.a.d(strOptString);
                    NetworkSettings networkSettingsB = gq.c().b(strOptString);
                    if (networkSettingsB != null) {
                        networkSettingsB.setRewardedVideoPriority(i);
                    }
                }
            }
            if (jSONArrayB2 != null && c() != null && c().d() != null) {
                for (int i3 = 0; i3 < jSONArrayB2.length(); i3++) {
                    String strOptString2 = jSONArrayB2.optString(i3);
                    this.a.b(strOptString2);
                    NetworkSettings networkSettingsB2 = gq.c().b(strOptString2);
                    if (networkSettingsB2 != null) {
                        networkSettingsB2.setInterstitialPriority(i3);
                    }
                }
            }
            if (jSONArrayB3 != null) {
                for (int i4 = 0; i4 < jSONArrayB3.length(); i4++) {
                    String strOptString3 = jSONArrayB3.optString(i4);
                    this.a.a(strOptString3);
                    NetworkSettings networkSettingsB3 = gq.c().b(strOptString3);
                    if (networkSettingsB3 != null) {
                        networkSettingsB3.setBannerPriority(i4);
                    }
                }
            }
            if (jSONArrayB4 != null) {
                for (int i5 = 0; i5 < jSONArrayB4.length(); i5++) {
                    String strOptString4 = jSONArrayB4.optString(i5);
                    this.a.c(strOptString4);
                    NetworkSettings networkSettingsB4 = gq.c().b(strOptString4);
                    if (networkSettingsB4 != null) {
                        networkSettingsB4.setNativeAdPriority(i5);
                    }
                }
            }
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private void s() {
        Exception e;
        qs qsVar;
        NetworkSettings networkSettings;
        qs qsVar2 = this;
        try {
            qsVar2.b = gq.c();
            JSONObject jSONObjectC = qsVar2.c(qsVar2.f, Y);
            Iterator<String> itKeys = jSONObjectC.keys();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    JSONObject jSONObjectOptJSONObject = jSONObjectC.optJSONObject(next);
                    if (jSONObjectOptJSONObject != null) {
                        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean(C1, false);
                        String strOptString = jSONObjectOptJSONObject.optString(B1, "0");
                        String strOptString2 = jSONObjectOptJSONObject.optString(z1, null);
                        String strOptString3 = jSONObjectOptJSONObject.optString(A1, null);
                        String strOptString4 = jSONObjectOptJSONObject.optString(c0, next);
                        String strOptString5 = jSONObjectOptJSONObject.optString(q0, strOptString4);
                        JSONObject jSONObjectC2 = qsVar2.c(jSONObjectOptJSONObject, b());
                        JSONObject jSONObjectC3 = qsVar2.c(jSONObjectOptJSONObject, d0);
                        JSONObject jSONObjectC4 = qsVar2.c(jSONObjectC2, l());
                        JSONObject jSONObjectC5 = qsVar2.c(jSONObjectC2, f0);
                        JSONObject jSONObjectC6 = qsVar2.c(jSONObjectC2, g0);
                        JSONObject jSONObjectC7 = qsVar2.c(jSONObjectC2, h0);
                        JSONObject jSONObjectMergeJsons = IronSourceUtils.mergeJsons(jSONObjectC4, jSONObjectC3);
                        JSONObject jSONObjectMergeJsons2 = IronSourceUtils.mergeJsons(jSONObjectC5, jSONObjectC3);
                        JSONObject jSONObjectMergeJsons3 = IronSourceUtils.mergeJsons(jSONObjectC6, jSONObjectC3);
                        JSONObject jSONObjectMergeJsons4 = IronSourceUtils.mergeJsons(jSONObjectC7, jSONObjectC3);
                        if (qsVar2.b.a(next)) {
                            er.i().a(new wb(80074, null));
                            NetworkSettings networkSettingsB = qsVar2.b.b(next);
                            JSONObject rewardedVideoSettings = networkSettingsB.getRewardedVideoSettings();
                            JSONObject interstitialSettings = networkSettingsB.getInterstitialSettings();
                            JSONObject bannerSettings = networkSettingsB.getBannerSettings();
                            JSONObject nativeAdSettings = networkSettingsB.getNativeAdSettings();
                            networkSettingsB.setRewardedVideoSettings(IronSourceUtils.mergeJsons(rewardedVideoSettings, jSONObjectMergeJsons));
                            networkSettingsB.setInterstitialSettings(IronSourceUtils.mergeJsons(interstitialSettings, jSONObjectMergeJsons2));
                            networkSettingsB.setBannerSettings(IronSourceUtils.mergeJsons(bannerSettings, jSONObjectMergeJsons3));
                            networkSettingsB.setNativeAdSettings(IronSourceUtils.mergeJsons(nativeAdSettings, jSONObjectMergeJsons4));
                            networkSettingsB.setIsMultipleInstances(zOptBoolean);
                            networkSettingsB.setSubProviderId(strOptString);
                            networkSettingsB.setAdSourceNameForEvents(strOptString2);
                            networkSettingsB.setProviderNetworkKey(strOptString3);
                        } else {
                            if (qsVar2.b(strOptString4)) {
                                NetworkSettings networkSettingsB2 = qsVar2.b.b("Mediation");
                                JSONObject rewardedVideoSettings2 = networkSettingsB2.getRewardedVideoSettings();
                                JSONObject interstitialSettings2 = networkSettingsB2.getInterstitialSettings();
                                JSONObject bannerSettings2 = networkSettingsB2.getBannerSettings();
                                JSONObject nativeAdSettings2 = networkSettingsB2.getNativeAdSettings();
                                JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(rewardedVideoSettings2.toString());
                                JSONObject jSONObjectJsonObjectInit2 = IronSourceVideoBridge.jsonObjectInit(interstitialSettings2.toString());
                                try {
                                    networkSettings = new NetworkSettings(next, strOptString4, strOptString5, strOptString3, jSONObjectC3, IronSourceUtils.mergeJsons(jSONObjectJsonObjectInit, jSONObjectMergeJsons), IronSourceUtils.mergeJsons(jSONObjectJsonObjectInit2, jSONObjectMergeJsons2), IronSourceUtils.mergeJsons(IronSourceVideoBridge.jsonObjectInit(bannerSettings2.toString()), jSONObjectMergeJsons3), IronSourceUtils.mergeJsons(IronSourceVideoBridge.jsonObjectInit(nativeAdSettings2.toString()), jSONObjectMergeJsons4));
                                    networkSettings.setIsMultipleInstances(zOptBoolean);
                                    networkSettings.setSubProviderId(strOptString);
                                    networkSettings.setAdSourceNameForEvents(strOptString2);
                                    qsVar = this;
                                } catch (Exception e3) {
                                    e = e3;
                                    n9.d().a(e);
                                    IronLog.INTERNAL.error(e.toString());
                                    return;
                                }
                            } else {
                                qsVar = qsVar2;
                                networkSettings = new NetworkSettings(next, strOptString4, strOptString5, strOptString3, jSONObjectC3, jSONObjectMergeJsons, jSONObjectMergeJsons2, jSONObjectMergeJsons3, jSONObjectMergeJsons4);
                                networkSettings.setIsMultipleInstances(zOptBoolean);
                                networkSettings.setSubProviderId(strOptString);
                                networkSettings.setAdSourceNameForEvents(strOptString2);
                            }
                            qsVar.b.a(networkSettings);
                            qsVar2 = qsVar;
                            jSONObjectC = jSONObjectC;
                            itKeys = itKeys;
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            }
            qsVar2.b.b();
        } catch (Exception e5) {
            e = e5;
        }
    }

    public void a(a aVar) {
        this.h = aVar;
    }

    public r8 c() {
        return this.c;
    }

    public jc e() {
        return this.k;
    }

    public pi f() {
        return new pi(this.d, this.e);
    }

    public List<IronSource.AD_UNIT> g() {
        eq eqVar;
        eq eqVar2;
        eq eqVar3;
        eq eqVar4;
        if (this.f == null || this.c == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.c.f() != null && (eqVar4 = this.a) != null && !eqVar4.d().isEmpty()) {
            arrayList.add(IronSource.AD_UNIT.REWARDED_VIDEO);
        }
        if (this.c.d() != null && (eqVar3 = this.a) != null && !eqVar3.b().isEmpty()) {
            arrayList.add(IronSource.AD_UNIT.INTERSTITIAL);
        }
        if (this.c.c() != null && (eqVar2 = this.a) != null && !eqVar2.a().isEmpty()) {
            arrayList.add(IronSource.AD_UNIT.BANNER);
        }
        if (this.c.e() != null && (eqVar = this.a) != null && !eqVar.c().isEmpty()) {
            arrayList.add(IronSource.AD_UNIT.NATIVE_AD);
        }
        return arrayList;
    }

    public a h() {
        return this.h;
    }

    public JSONObject i() {
        return this.f;
    }

    public eq j() {
        return this.a;
    }

    public gq k() {
        return this.b;
    }

    public boolean o() {
        return !TextUtils.isEmpty(c().g().b());
    }

    public boolean p() {
        JSONObject jSONObject = this.f;
        return (((((jSONObject != null) && !jSONObject.has(o)) && this.a != null) && this.b != null) && this.c != null) && m();
    }

    public String toString() {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        try {
            jSONObjectJsonObjectInit.put(l, this.d);
            jSONObjectJsonObjectInit.put(m, this.e);
            jSONObjectJsonObjectInit.put(n, this.f);
        } catch (JSONException e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        return jSONObjectJsonObjectInit.toString();
    }
}
