package com.inmobi.media;

import android.graphics.Point;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.google.android.gms.ads.RequestConfiguration;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class P7 {
    public static final /* synthetic */ int u = 0;
    public final JSONObject a;
    public final byte b;
    public final boolean c;
    public final JSONObject d;
    public final H7 e;
    public final JSONArray f;
    public P7 g;
    public final HashMap h;
    public final HashMap i;
    public final HashMap j;
    public final HashMap k;
    public jd l;
    public final AdConfig m;
    public final f5 n;
    public final int o;
    public final O7 p;
    public boolean q;
    public f9 r;
    public final boolean s;
    public final Map t;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public P7(int i, JSONObject jSONObject, AdConfig adConfig, HashMap map, jd jdVar, f5 f5Var) {
        this(i, jSONObject, null, false, adConfig, map, jdVar, f5Var);
        wh.p.g(jSONObject, "pubContent");
        wh.p.g(adConfig, "adConfig");
    }

    public static int a(int i) {
        return (int) (N3.b() * i);
    }

    public final H7 b(int i) {
        H7 h7 = this.e;
        if (h7 != null) {
            int i2 = 0;
            while (true) {
                if (!(i2 < h7.B)) {
                    break;
                }
                try {
                    int i3 = i2 + 1;
                    D7 d7 = (D7) h7.A.get(i2);
                    wh.p.d(d7);
                    if (fi.y.B(d7.b, "card_scrollable", true)) {
                        H7 h8 = d7 instanceof H7 ? (H7) d7 : null;
                        if (i >= (h8 != null ? h8.B : 0)) {
                            return null;
                        }
                        D7 d8 = (h8 == null || i < 0 || i >= h8.B) ? null : (D7) h8.A.get(i);
                        if (d8 instanceof H7) {
                            return (H7) d8;
                        }
                        return null;
                    }
                    i2 = i3;
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            }
        }
        return null;
    }

    public final ArrayList c() {
        HashMap map = this.i;
        return new ArrayList(map != null ? map.keySet() : null);
    }

    public final int d() {
        H7<D7> h7 = this.e;
        if (h7 == null) {
            return 0;
        }
        for (D7 d7 : h7) {
            if (fi.y.B(d7.b, "card_scrollable", true)) {
                if (d7 instanceof H7) {
                    return ((H7) d7).B;
                }
                return 0;
            }
        }
        return 0;
    }

    public final JSONObject e() {
        try {
            JSONArray jSONArray = this.f;
            if (jSONArray != null) {
                return jSONArray.getJSONObject(0);
            }
        } catch (JSONException e) {
            f5 f5Var = this.n;
            if (f5Var != null) {
                ((g5) f5Var).b("P7", D0.a(e, j6.a("P7", "TAG", "Exception while getting Pages - ")));
            }
        }
        return null;
    }

    public final boolean f() {
        H7 h7;
        H7 h8 = this.e;
        if (h8 == null) {
            f5 f5Var = this.n;
            if (f5Var != null) {
                wh.p.f("P7", "TAG");
                ((g5) f5Var).b("P7", "Invalid Data Model: No Root Container");
            }
        } else {
            Iterator it = h8.iterator();
            while (true) {
                G7 g7 = (G7) it;
                if (g7.hasNext()) {
                    D7 d7 = (D7) g7.next();
                    if (fi.y.B(d7.b, "card_scrollable", true)) {
                        if (d7 instanceof H7) {
                            h7 = (H7) d7;
                            break;
                        }
                    }
                }
                h7 = null;
                break;
            }
            if (h7 == null) {
                f5 f5Var2 = this.n;
                if (f5Var2 != null) {
                    wh.p.f("P7", "TAG");
                    ((g5) f5Var2).b("P7", "No Card Scrollable in the data model");
                }
                return g();
            }
            if (d() > 0) {
                return g();
            }
            f5 f5Var3 = this.n;
            if (f5Var3 != null) {
                wh.p.f("P7", "TAG");
                ((g5) f5Var3).b("P7", "Invalid Data Model: No Cards in Card Scrollable");
            }
        }
        return false;
    }

    public final boolean g() {
        f5 f5Var;
        List<D7> listN = n("VIDEO");
        if (listN != null && !listN.isEmpty()) {
            for (D7 d7 : listN) {
                if (d7.a.length() == 0 && (f5Var = this.n) != null) {
                    wh.p.f("P7", "TAG");
                    ((g5) f5Var).b("P7", "Video asset has invalid ID! CTA link resolution may not work");
                }
                C8 c8 = d7 instanceof C8 ? (C8) d7 : null;
                if ((c8 != null ? c8.d() : null) == null) {
                    f5 f5Var2 = this.n;
                    if (f5Var2 != null) {
                        wh.p.f("P7", "TAG");
                        ((g5) f5Var2).b("P7", "No Vast XML. Discarding DataModel");
                    }
                    return false;
                }
                kd kdVarD = c8.d();
                ArrayList arrayList = kdVarD != null ? ((jd) kdVarD).e : null;
                if (arrayList == null || arrayList.isEmpty()) {
                    f5 f5Var3 = this.n;
                    if (f5Var3 != null) {
                        wh.p.f("P7", "TAG");
                        ((g5) f5Var3).b("P7", "No Media files. Discarding DataModel");
                    }
                    return false;
                }
                kd kdVarD2 = c8.d();
                String strB = kdVarD2 != null ? ((jd) kdVarD2).b() : null;
                if (strB == null || strB.length() == 0) {
                    f5 f5Var4 = this.n;
                    if (f5Var4 != null) {
                        wh.p.f("P7", "TAG");
                        ((g5) f5Var4).b("P7", "Invalid Media URL.Discarding the model");
                    }
                    c8.a("error", kotlin.collections.a.j(new Pair[]{ih.i.a("[ERRORCODE]", "403")}), null, this.n);
                    return false;
                }
            }
        }
        return true;
    }

    public final void h() {
        O7 o7;
        O7 o8;
        try {
            JSONObject jSONObject = this.a;
            if (jSONObject == null) {
                O7 o9 = this.p;
                if (o9 == null) {
                    return;
                }
                o9.c = new D7(null, null, null, null, 31);
                return;
            }
            if (!jSONObject.isNull("passThroughJson") && (o8 = this.p) != null) {
                o8.a = jSONObject.getJSONObject("passThroughJson");
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("adContent");
            if (jSONObjectOptJSONObject != null && (o7 = this.p) != null) {
                N7 n7 = o7.b;
                n7.a = jSONObjectOptJSONObject.optString("title", null);
                n7.b = jSONObjectOptJSONObject.optString("description", null);
                n7.d = jSONObjectOptJSONObject.optString("ctaText", null);
                n7.c = jSONObjectOptJSONObject.optString("iconUrl", null);
                n7.e = jSONObjectOptJSONObject.optLong("rating", 0L);
                n7.f = jSONObjectOptJSONObject.optString("landingPageUrl", null);
                n7.g = jSONObjectOptJSONObject.optBoolean("isApp");
            }
            D7 d7 = new D7(null, null, null, null, 31);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("onClick");
            if (jSONObjectOptJSONObject2 != null) {
                try {
                    a(d7, jSONObjectOptJSONObject2);
                } catch (JSONException unused) {
                    f5 f5Var = this.n;
                    if (f5Var != null) {
                        wh.p.f("P7", "TAG");
                        ((g5) f5Var).b("P7", "JSONException in parsing click params for publisher CTA");
                    }
                }
                if (!jSONObjectOptJSONObject2.isNull("openMode")) {
                    String string = jSONObjectOptJSONObject2.getString("openMode");
                    wh.p.d(string);
                    String strB = b(string);
                    wh.p.g(strB, "<set-?>");
                    d7.g = strB;
                    String strOptString = jSONObjectOptJSONObject2.optString("fallbackUrl");
                    wh.p.f(strOptString, "optString(...)");
                    d7.a(strOptString);
                }
                d7.i = jSONObjectOptJSONObject2.optBoolean("supportLockScreen", false);
            }
            ArrayList arrayListJ = j(jSONObject);
            if (arrayListJ != null) {
                wh.p.g(arrayListJ, "trackers");
                d7.s.addAll(arrayListJ);
            }
            O7 o10 = this.p;
            if (o10 == null) {
                return;
            }
            o10.c = d7;
        } catch (JSONException unused2) {
            f5 f5Var2 = this.n;
            if (f5Var2 != null) {
                wh.p.f("P7", "TAG");
                ((g5) f5Var2).b("P7", "Exception in getting publisher values from JSON");
            }
        }
    }

    public final JSONObject i(JSONObject jSONObject) {
        JSONObject jSONObject2;
        try {
            JSONObject jSONObject3 = jSONObject.isNull("assetStyle") ? null : jSONObject.getJSONObject("assetStyle");
            if (jSONObject3 != null) {
                return jSONObject3;
            }
            if (jSONObject.isNull("assetStyleRef")) {
                jSONObject2 = new JSONObject();
            } else {
                String string = jSONObject.getString("assetStyleRef");
                JSONObject jSONObject4 = this.d;
                JSONObject jSONObjectOptJSONObject = jSONObject4 != null ? jSONObject4.optJSONObject(string) : null;
                if (jSONObjectOptJSONObject != null) {
                    return jSONObjectOptJSONObject;
                }
                jSONObject2 = new JSONObject();
            }
            return jSONObject2;
        } catch (JSONException e) {
            f5 f5Var = this.n;
            if (f5Var != null) {
                ((g5) f5Var).b("P7", D0.a(e, j6.a("P7", "TAG", "Exception while getting assetStyle - ")));
            }
            return new JSONObject();
        }
    }

    public final ArrayList j(JSONObject jSONObject) {
        if (jSONObject.isNull("trackers")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("trackers");
            wh.p.d(jSONArray);
            if (y2.a(jSONArray)) {
                return arrayList;
            }
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                if (!jSONObject2.isNull("trackerType")) {
                    String string = jSONObject2.getString("trackerType");
                    wh.p.d(string);
                    if (wh.p.b("url_ping", k(string))) {
                        int iOptInt = jSONObject2.optInt("eventId", 0);
                        if (!jSONObject2.isNull("uiEvent")) {
                            String string2 = jSONObject2.getString("uiEvent");
                            wh.p.d(string2);
                            String strG = g(string2);
                            if (!wh.p.b("unknown", strG)) {
                                if (wh.p.b("OMID_VIEWABILITY", strG)) {
                                    wh.p.d(jSONObject2);
                                    arrayList.addAll(o(jSONObject2));
                                } else {
                                    wh.p.d(jSONObject2);
                                    u8 u8VarA = a(iOptInt, strG, jSONObject2);
                                    if (u8VarA != null) {
                                        arrayList.add(u8VarA);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (JSONException e) {
            f5 f5Var = this.n;
            if (f5Var != null) {
                ((g5) f5Var).b("P7", D0.a(e, j6.a("P7", "TAG", "Exception while getting assetTrackers - ")));
            }
        }
        return arrayList;
    }

    public final String k(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("assetType");
            wh.p.d(string);
            return string;
        } catch (JSONException e) {
            f5 f5Var = this.n;
            if (f5Var != null) {
                ((g5) f5Var).b("P7", D0.a(e, j6.a("P7", "TAG", "Exception while getting assetType - ")));
            }
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
    }

    public final String l(JSONObject jSONObject) {
        try {
            if (!fi.y.B(k(jSONObject), "ICON", true) && !fi.y.B(k(jSONObject), "IMAGE", true) && !fi.y.B(k(jSONObject), "GIF", true)) {
                return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            String string = jSONObject.getJSONArray("assetValue").getString(0);
            wh.p.f(string, "getString(...)");
            if (string.length() <= 0) {
                return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            String string2 = jSONObject.getJSONArray("assetValue").getString(0);
            wh.p.f(string2, "getString(...)");
            return string2;
        } catch (JSONException e) {
            f5 f5Var = this.n;
            if (f5Var == null) {
                return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            ((g5) f5Var).b("P7", D0.a(e, j6.a("P7", "TAG", "Exception while getting assetUrl - ")));
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
    }

    public final D7 m(String str) {
        HashMap map;
        D7 d7;
        if (str == null || str.length() == 0) {
            return null;
        }
        HashMap map2 = this.j;
        if (map2 != null && (d7 = (D7) map2.get(str)) != null) {
            return d7;
        }
        P7 p7 = this.g;
        if (p7 == null || (map = p7.j) == null) {
            return null;
        }
        return (D7) map.get(str);
    }

    public final List n(String str) {
        ArrayList arrayList;
        wh.p.g(str, "assetType");
        HashMap map = this.i;
        return (map == null || (arrayList = (ArrayList) map.get(str)) == null) ? jh.s.h() : arrayList;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public P7(int i, JSONObject jSONObject, P7 p7, boolean z, AdConfig adConfig, f5 f5Var) {
        this(i, jSONObject, p7, z, adConfig, p7.t, null, f5Var);
        wh.p.g(jSONObject, "pubContent");
        wh.p.g(adConfig, "adConfig");
    }

    public final D7 a(P7 p7, D7 d7) {
        Object obj = d7.e;
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || str.length() == 0) {
            return null;
        }
        String[] strArr = (String[]) new Regex("\\|").split(str, 0).toArray(new String[0]);
        D7 d7M = p7.m(strArr[0]);
        if (d7M == null) {
            P7 p8 = p7.g;
            if (p8 == null) {
                return null;
            }
            return a(p8, d7);
        }
        if (wh.p.b(d7M, d7)) {
            return null;
        }
        if (strArr.length == 1) {
            d7M.l = (byte) 1;
            return d7M;
        }
        d7M.l = M7.a(strArr[1]);
        f5 f5Var = this.n;
        if (f5Var != null) {
            StringBuilder sbA = j6.a("P7", "TAG", "Referenced asset ( ");
            sbA.append(d7M.b);
            sbA.append(" )");
            ((g5) f5Var).a("P7", sbA.toString());
        }
        return d7M;
    }

    public final JSONObject c(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.isNull("display") ? new JSONObject() : jSONObject.getJSONObject("display");
            wh.p.d(jSONObject2);
            return jSONObject2;
        } catch (JSONException e) {
            f5 f5Var = this.n;
            if (f5Var != null) {
                ((g5) f5Var).b("P7", D0.a(e, j6.a("P7", "TAG", "Exception while getting assetDisplayOnProperties - ")));
            }
            return new JSONObject();
        }
    }

    public final String n(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("valueType");
            wh.p.d(string);
            return string;
        } catch (JSONException e) {
            f5 f5Var = this.n;
            if (f5Var != null) {
                ((g5) f5Var).b("P7", D0.a(e, j6.a("P7", "TAG", "Exception while getting assetValueType - ")));
            }
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
    }

    public final ArrayList o(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        try {
            HashMap map = new HashMap();
            if (!jSONObject.isNull("macros")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("macros");
                Iterator<String> itKeys = jSONObject2.keys();
                wh.p.d(itKeys);
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string = jSONObject2.getString(next);
                    wh.p.d(next);
                    wh.p.d(string);
                    map.put(next, string);
                }
            }
            JSONArray jSONArray = jSONObject.getJSONArray("adVerifications");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                if (!jSONObject3.isNull("url")) {
                    String strOptString = jSONObject3.optString("vendor");
                    String strOptString2 = jSONObject3.optString("verificationParams");
                    String string2 = jSONObject3.getString("url");
                    wh.p.d(strOptString);
                    wh.p.d(string2);
                    arrayList.add(new A9(strOptString, strOptString2, string2, map));
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.add(new u8(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, 0, "OMID_VIEWABILITY", map));
            }
        } catch (Exception e) {
            f5 f5Var = this.n;
            if (f5Var != null) {
                ((g5) f5Var).b("P7", Ed.a(e, j6.a("P7", "TAG", "Failed to parse OMID tracker : ")));
            }
        }
        return arrayList;
    }

    public final String p(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("dataType");
            wh.p.d(string);
            return string;
        } catch (JSONException e) {
            f5 f5Var = this.n;
            if (f5Var != null) {
                ((g5) f5Var).b("P7", D0.a(e, j6.a("P7", "TAG", "Exception while getting webViewAssetValue - ")));
            }
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
    }

    public final o8 q(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        long jOptLong = jSONObject.optLong("absolute");
        long jOptLong2 = jSONObject.optLong("percentage");
        String strOptString = jSONObject.optString("reference");
        wh.p.d(strOptString);
        return new o8(jOptLong, jOptLong2, strOptString, this);
    }

    public final JSONArray m(JSONObject jSONObject) {
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
            wh.p.f(jSONArray, "getJSONArray(...)");
            return jSONArray;
        } catch (JSONException e) {
            f5 f5Var = this.n;
            if (f5Var != null) {
                ((g5) f5Var).b("P7", D0.a(e, j6.a("P7", "TAG", "Exception while getting assetValue - ")));
            }
            return new JSONArray();
        }
    }

    public P7(int i, JSONObject jSONObject, P7 p7, boolean z, AdConfig adConfig, Map map, jd jdVar, f5 f5Var) {
        byte bH;
        HashMap map2;
        D7 d7;
        D7 d8;
        kd kdVarD;
        int iA;
        HashMap map3;
        this.o = i;
        this.g = p7;
        this.m = adConfig;
        this.a = jSONObject;
        this.b = (byte) 0;
        this.c = false;
        this.l = jdVar;
        this.j = new HashMap();
        HashMap map4 = new HashMap();
        this.k = map4;
        this.i = new HashMap();
        this.p = new O7();
        this.s = z;
        this.t = map;
        this.n = f5Var;
        try {
            this.d = jSONObject.optJSONObject("styleRefs");
            if (jSONObject.isNull("orientation")) {
                bH = 0;
            } else {
                String string = jSONObject.getString("orientation");
                wh.p.f(string, "getString(...)");
                bH = h(string);
            }
            this.b = bH;
            this.q = jSONObject.optBoolean("shouldAutoOpenLandingPage", true);
            this.c = jSONObject.optBoolean("disableBackButton");
            JSONObject jSONObject2 = jSONObject.getJSONObject("rootContainer");
            wh.p.d(jSONObject2);
            D7 d7A = a(jSONObject2, "CONTAINER", "/rootContainer");
            this.e = d7A instanceof H7 ? (H7) d7A : null;
            h();
            if (jSONObject.has("rewards")) {
                this.h = new HashMap();
            }
            h.Companion.getClass();
            wh.p.g(jSONObject, "pubContent");
            if (jSONObject.has("rewards")) {
                map2 = new HashMap();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rewards");
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String string2 = jSONObjectOptJSONObject.getString(next);
                        wh.p.d(next);
                        wh.p.d(string2);
                        map2.put(next, string2);
                    }
                }
            } else {
                map2 = null;
            }
            if (map2 != null && (map3 = this.h) != null) {
                map3.putAll(map2);
            }
            a();
            b();
            for (Map.Entry entry : map4.entrySet()) {
                HashMap map5 = this.j;
                if (map5 != null && (d7 = (D7) map5.get(entry.getKey())) != null && 4 == d7.m && (d7.n != -1 || d7.o != -1)) {
                    HashMap map6 = this.j;
                    if (map6 != null && (d8 = (D7) map6.get(entry.getValue())) != null && wh.p.b("VIDEO", d8.c)) {
                        C8 c8 = d8 instanceof C8 ? (C8) d8 : null;
                        if (c8 != null && (kdVarD = c8.d()) != null) {
                            jd jdVar2 = kdVarD instanceof jd ? (jd) kdVarD : null;
                            if (jdVar2 != null) {
                                try {
                                    iA = jdVar2.a();
                                } catch (ArrayIndexOutOfBoundsException unused) {
                                    f5 f5Var2 = this.n;
                                    if (f5Var2 != null) {
                                        wh.p.f("P7", "TAG");
                                        ((g5) f5Var2).b("P7", "ArrayIndexOutOfBoundsException in getting media duration");
                                    }
                                    iA = 0;
                                }
                                if (iA == 0) {
                                    d7.n = 0;
                                } else {
                                    d7.n = a(d7.n, iA);
                                    d7.o = a(d7.o, iA);
                                }
                                wh.p.g(d7, "asset");
                                ((C8) d8).y.add(d7);
                            }
                        }
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pages");
            this.f = jSONArrayOptJSONArray == null ? new JSONArray() : jSONArrayOptJSONArray;
        } catch (JSONException e) {
            f5 f5Var3 = this.n;
            if (f5Var3 != null) {
                ((g5) f5Var3).b("P7", D0.a(e, j6.a("P7", "TAG", "Exception while getting pagesArray - ")));
            }
        }
    }

    public final byte e(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectC = c(jSONObject);
            if (!jSONObjectC.isNull("type")) {
                String string = jSONObjectC.getString("type");
                wh.p.f(string, "getString(...)");
                return f(string);
            }
        } catch (JSONException e) {
            f5 f5Var = this.n;
            if (f5Var != null) {
                ((g5) f5Var).b("P7", D0.a(e, j6.a("P7", "TAG", "Exception while getting assetDisplay - ")));
            }
        }
        return (byte) 2;
    }

    public static String k(String str) {
        Locale locale = Locale.US;
        wh.p.f(locale, "US");
        String upperCase = str.toUpperCase(locale);
        wh.p.f(upperCase, "this as java.lang.String).toUpperCase(locale)");
        int length = upperCase.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = wh.p.i(upperCase.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String strA = i7.a(length, 1, upperCase, i);
        int iHashCode = strA.hashCode();
        if (iHashCode != -1430070305) {
            if (iHashCode != -158113182) {
                if (iHashCode == 1110926088 && strA.equals("URL_WEBVIEW_PING")) {
                    return "webview_ping";
                }
            } else if (strA.equals("URL_PING")) {
                return "url_ping";
            }
        } else if (strA.equals("HTML_SCRIPT")) {
            return "html_script";
        }
        return "unknown";
    }

    public final String d(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectC = c(jSONObject);
            String string = jSONObjectC.isNull("reference") ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : jSONObjectC.getString("reference");
            wh.p.d(string);
            return string;
        } catch (JSONException e) {
            f5 f5Var = this.n;
            if (f5Var == null) {
                return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            ((g5) f5Var).b("P7", D0.a(e, j6.a("P7", "TAG", "Exception while getting assetDisplayOnReference - ")));
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
    }

    public static byte l(String str) {
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = wh.p.i(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String strA = i7.a(length, 1, str, i);
        return (!wh.p.b(strA, "absolute") && wh.p.b(strA, "reference")) ? (byte) 1 : (byte) 0;
    }

    public static String c(String str) {
        Locale locale = Locale.US;
        wh.p.f(locale, "US");
        String lowerCase = str.toLowerCase(locale);
        wh.p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int length = lowerCase.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = wh.p.i(lowerCase.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String strA = i7.a(length, 1, lowerCase, i);
        switch (strA.hashCode()) {
            case -938102371:
                return !strA.equals("rating") ? "CONTAINER" : "RATING";
            case -410956671:
                strA.equals("container");
                return "CONTAINER";
            case 98832:
                return !strA.equals("cta") ? "CONTAINER" : "CTA";
            case 102340:
                return !strA.equals("gif") ? "CONTAINER" : "GIF";
            case 3226745:
                return !strA.equals("icon") ? "CONTAINER" : "ICON";
            case 3556653:
                return !strA.equals("text") ? "CONTAINER" : "TEXT";
            case 100313435:
                return !strA.equals("image") ? "CONTAINER" : "IMAGE";
            case 110364485:
                return !strA.equals("timer") ? "CONTAINER" : "TIMER";
            case 112202875:
                return !strA.equals("video") ? "CONTAINER" : "VIDEO";
            case 1224424441:
                return !strA.equals("webview") ? "CONTAINER" : "WEBVIEW";
            default:
                return "CONTAINER";
        }
    }

    public static byte i(String str) {
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = wh.p.i(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String strA = i7.a(length, 1, str, i);
        return (!wh.p.b(strA, "paged") && wh.p.b(strA, "free")) ? (byte) 1 : (byte) 0;
    }

    public final String f(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("assetId");
            wh.p.d(string);
            return string;
        } catch (JSONException e) {
            f5 f5Var = this.n;
            if (f5Var != null) {
                ((g5) f5Var).b("P7", D0.a(e, j6.a("P7", "TAG", "Exception while getting assetId - ")));
            }
            return String.valueOf(jSONObject.hashCode());
        }
    }

    public static String e(String str) {
        Locale locale = Locale.US;
        wh.p.f(locale, "US");
        String lowerCase = str.toLowerCase(locale);
        wh.p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int length = lowerCase.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = wh.p.i(lowerCase.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String strA = i7.a(length, 1, lowerCase, i);
        return (!wh.p.b(strA, "none") && wh.p.b(strA, "line")) ? "line" : "none";
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0105 */
    public final void b() {
        String str;
        ArrayList arrayList;
        for (D7 d7 : n("WEBVIEW")) {
            f9 f9Var = d7 instanceof f9 ? (f9) d7 : null;
            if (f9Var != null && !wh.p.b("URL", f9Var.y) && !wh.p.b("HTML", f9Var.y)) {
                D7 d7A = a(this, d7);
                if (d7A == null) {
                    f5 f5Var = this.n;
                    if (f5Var != null) {
                        StringBuilder sbA = j6.a("P7", "TAG", "Could not find referenced asset for asset (");
                        sbA.append(d7.b);
                        sbA.append(')');
                        ((g5) f5Var).b("P7", sbA.toString());
                    }
                } else if (wh.p.b(d7A.c, d7.c)) {
                    d7.e = d7A.e;
                } else if (wh.p.b(d7A.c, "VIDEO")) {
                    if (2 == d7A.l) {
                        C8 c8 = d7A instanceof C8 ? (C8) d7A : null;
                        if (c8 != null) {
                            kd kdVarD = c8.d();
                            ad adVarA = Yc.a(c8, d7);
                            if (adVarA == null) {
                                str = null;
                            } else if (wh.p.b("REF_HTML", f9Var.y)) {
                                ArrayList arrayListA = adVarA.a(2);
                                if (!arrayListA.isEmpty()) {
                                    str = ((Zc) arrayListA.get(0)).b;
                                } else {
                                    ArrayList arrayListA2 = adVarA.a(3);
                                    if (arrayListA2.isEmpty()) {
                                        str = null;
                                    } else {
                                        str = ((Zc) arrayListA2.get(0)).b;
                                        if (URLUtil.isValidUrl(str)) {
                                            f9Var.y = "REF_IFRAME";
                                        } else {
                                            str = null;
                                        }
                                    }
                                }
                            } else if (wh.p.b("REF_IFRAME", f9Var.y)) {
                                ArrayList arrayListA3 = adVarA.a(3);
                                if (!arrayListA3.isEmpty()) {
                                    str = ((Zc) arrayListA3.get(0)).b;
                                    if (!URLUtil.isValidUrl(str)) {
                                        str = null;
                                    }
                                } else {
                                    ArrayList arrayListA4 = adVarA.a(2);
                                    if (arrayListA4.isEmpty()) {
                                        str = null;
                                    } else {
                                        f9Var.y = "REF_HTML";
                                        str = ((Zc) arrayListA4.get(0)).b;
                                    }
                                }
                            } else {
                                str = null;
                            }
                            boolean zB = wh.p.b("REF_IFRAME", f9Var.y);
                            boolean zB2 = wh.p.b("REF_HTML", f9Var.y);
                            if ((!zB || URLUtil.isValidUrl(str)) && adVarA != null && (!zB2 || str != null)) {
                                if (kdVarD != null) {
                                    wh.p.g(adVarA, "companionAd");
                                    ((jd) kdVarD).j = adVarA;
                                }
                                f5 f5Var2 = this.n;
                                if (f5Var2 != null) {
                                    ((g5) f5Var2).a("P7", k6.a("P7", "TAG", "Setting asset value: ", str));
                                }
                                d7.e = str;
                                ArrayList arrayListA5 = adVarA.a("creativeView");
                                wh.p.g(arrayListA5, "trackers");
                                d7.s.addAll(arrayListA5);
                            } else {
                                if (((kdVarD == null || (arrayList = ((jd) kdVarD).i) == null) ? -1 : arrayList.size()) > 0) {
                                    ((D7) c8).v = 8;
                                    c8.a("error", kotlin.collections.a.j(new Pair[]{ih.i.a("[ERRORCODE]", "601")}), null, this.n);
                                    f5 f5Var3 = this.n;
                                    if (f5Var3 != null) {
                                        wh.p.f("P7", "TAG");
                                        ((g5) f5Var3).b("P7", "Unable to find the best-fit companion ad! Returning ...");
                                    }
                                }
                                f9Var.y = "UNKNOWN";
                            }
                        }
                    } else {
                        f5 f5Var4 = this.n;
                        if (f5Var4 != null) {
                            wh.p.f("P7", "TAG");
                            ((g5) f5Var4).b("P7", "Unknown creative type reference for webView asset! Returning ...");
                        }
                    }
                }
            }
        }
    }

    public static String d(String str) {
        Locale locale = Locale.US;
        wh.p.f(locale, "US");
        String lowerCase = str.toLowerCase(locale);
        wh.p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int length = lowerCase.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = wh.p.i(lowerCase.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String strA = i7.a(length, 1, lowerCase, i);
        return (!wh.p.b(strA, "straight") && wh.p.b(strA, "curved")) ? "curved" : "straight";
    }

    public static byte f(String str) {
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = wh.p.i(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String strA = i7.a(length, 1, str, i);
        Locale locale = Locale.US;
        wh.p.f(locale, "US");
        String lowerCase = strA.toLowerCase(locale);
        wh.p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int iHashCode = lowerCase.hashCode();
        if (iHashCode == -921832806) {
            return !lowerCase.equals("percentage") ? (byte) 1 : (byte) 4;
        }
        if (iHashCode != -284840886) {
            return (iHashCode == 1728122231 && lowerCase.equals("absolute")) ? (byte) 3 : (byte) 1;
        }
        lowerCase.equals("unknown");
        return (byte) 1;
    }

    public final void a() {
        Zc zc;
        ArrayList arrayList;
        for (D7 d7 : n("IMAGE")) {
            Object obj = d7.e;
            if (!URLUtil.isValidUrl(obj instanceof String ? (String) obj : null)) {
                D7 d7A = a(this, d7);
                if (d7A == null) {
                    f5 f5Var = this.n;
                    if (f5Var != null) {
                        StringBuilder sbA = j6.a("P7", "TAG", "Could not find referenced asset for asset (");
                        sbA.append(d7.b);
                        sbA.append(')');
                        ((g5) f5Var).b("P7", sbA.toString());
                    }
                } else if (wh.p.b(d7A.c, d7.c)) {
                    d7.e = d7A.e;
                } else if (wh.p.b(d7A.c, "VIDEO") && d7A.l == 1) {
                    f5 f5Var2 = this.n;
                    if (f5Var2 != null) {
                        wh.p.f("P7", "TAG");
                        ((g5) f5Var2).b("P7", "Image asset cannot reference a linear creative in a video element!");
                    }
                } else if (wh.p.b(d7A.c, "VIDEO") && d7A.l == 2) {
                    C8 c8 = d7A instanceof C8 ? (C8) d7A : null;
                    if (c8 != null) {
                        kd kdVarD = c8.d();
                        ad adVarA = Yc.a(c8, d7);
                        ArrayList arrayListA = adVarA != null ? adVarA.a(1) : null;
                        if (arrayListA == null) {
                            zc = null;
                            break;
                        }
                        Iterator it = arrayListA.iterator();
                        do {
                            if (!it.hasNext()) {
                                zc = null;
                                break;
                            }
                            zc = (Zc) it.next();
                        } while (!URLUtil.isValidUrl(zc.b));
                        if (adVarA != null && zc != null) {
                            if (kdVarD != null) {
                                wh.p.g(adVarA, "companionAd");
                                ((jd) kdVarD).j = adVarA;
                            }
                            f5 f5Var3 = this.n;
                            if (f5Var3 != null) {
                                StringBuilder sbA2 = j6.a("P7", "TAG", "Setting image asset value: ");
                                sbA2.append(zc.b);
                                ((g5) f5Var3).a("P7", sbA2.toString());
                            }
                            d7.e = zc.b;
                            ArrayList arrayListA2 = adVarA.a("creativeView");
                            wh.p.g(arrayListA2, "trackers");
                            d7.s.addAll(arrayListA2);
                            ArrayList<u8> arrayList2 = ((D7) c8).s;
                            wh.p.g(arrayList2, "trackers");
                            wh.p.g("error", "eventType");
                            for (u8 u8Var : arrayList2) {
                                if (wh.p.b("error", u8Var.b)) {
                                    d7.s.add(u8Var);
                                }
                            }
                        } else if (((kdVarD == null || (arrayList = ((jd) kdVarD).i) == null) ? -1 : arrayList.size()) > 0) {
                            ((D7) c8).v = 8;
                            c8.a("error", kotlin.collections.a.j(new Pair[]{ih.i.a("[ERRORCODE]", "601")}), null, this.n);
                            f5 f5Var4 = this.n;
                            if (f5Var4 != null) {
                                wh.p.f("P7", "TAG");
                                ((g5) f5Var4).b("P7", "Unable to find the best-fit companion ad! Returning ...");
                            }
                        }
                    }
                }
            }
        }
    }

    public final String g(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("assetName");
            wh.p.d(string);
            return string;
        } catch (JSONException e) {
            f5 f5Var = this.n;
            if (f5Var != null) {
                ((g5) f5Var).b("P7", D0.a(e, j6.a("P7", "TAG", "Exception while getting assetName - ")));
            }
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
    }

    public static String j(String str) {
        Locale locale = Locale.US;
        wh.p.f(locale, "US");
        String lowerCase = str.toLowerCase(locale);
        wh.p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int length = lowerCase.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = wh.p.i(lowerCase.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String strA = i7.a(length, 1, lowerCase, i);
        switch (strA.hashCode()) {
            case -1178781136:
                if (strA.equals("italic")) {
                    return "italic";
                }
                break;
            case -1026963764:
                if (strA.equals("underline")) {
                    return "underline";
                }
                break;
            case -891985998:
                if (strA.equals("strike")) {
                    return "strike";
                }
                break;
            case 3029637:
                if (strA.equals("bold")) {
                    return "bold";
                }
                break;
            case 3387192:
                strA.equals("none");
                break;
        }
        return "none";
    }

    /* JADX WARN: Code duplicated, block: B:129:0x021c */
    public final m8 c(Point point, Point point2, Point point3, Point point4, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        String str;
        String strA;
        String str2;
        String str3;
        String str4;
        String strA2;
        String strA3;
        int length;
        byte b;
        String strD = "straight";
        String str5 = "#ff000000";
        if (jSONObject.isNull("border") || (jSONObjectOptJSONObject = jSONObject.optJSONObject("border")) == null || jSONObjectOptJSONObject.isNull("style")) {
            str4 = "straight";
            str2 = "#ff000000";
            str3 = "none";
        } else {
            String string = jSONObjectOptJSONObject.getString("style");
            wh.p.f(string, "getString(...)");
            String strE = e(string);
            if (!jSONObjectOptJSONObject.isNull("corner")) {
                String string2 = jSONObjectOptJSONObject.getString("corner");
                wh.p.f(string2, "getString(...)");
                strD = d(string2);
            }
            if (jSONObjectOptJSONObject.isNull("color")) {
                str = strE;
                strD = strD;
                strA = "#ff000000";
            } else {
                String string3 = jSONObjectOptJSONObject.getString("color");
                wh.p.f(string3, "getString(...)");
                int length2 = string3.length() - 1;
                int i = 0;
                boolean z = false;
                while (true) {
                    str = strE;
                    if (i > length2) {
                        break;
                    }
                    boolean z2 = wh.p.i(string3.charAt(!z ? i : length2), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        }
                        length2--;
                    } else if (z2) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                strA = i7.a(length2, 1, string3, i);
            }
            str2 = strA;
            str3 = str;
            str4 = strD;
        }
        if (jSONObject.isNull("backgroundColor")) {
            strA2 = "#00000000";
            str5 = "#ff000000";
        } else {
            String string4 = jSONObject.getString("backgroundColor");
            wh.p.f(string4, "getString(...)");
            int length3 = string4.length() - 1;
            boolean z3 = false;
            int i2 = 0;
            while (i2 <= length3) {
                boolean z4 = wh.p.i(string4.charAt(!z3 ? i2 : length3), 32) <= 0;
                if (z3) {
                    if (!z4) {
                        break;
                    }
                    length3--;
                } else if (z4) {
                    i2++;
                } else {
                    z3 = true;
                }
            }
            strA2 = i7.a(length3, 1, string4, i2);
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("text");
        try {
            String string5 = jSONObject2.getString("size");
            wh.p.f(string5, "getString(...)");
            int i3 = (int) Double.parseDouble(string5);
            if (!jSONObject2.isNull("length")) {
                String string6 = jSONObject2.getString("length");
                wh.p.f(string6, "getString(...)");
                Integer.parseInt(string6);
            }
            if (jSONObject2.isNull("color")) {
                strA3 = str5;
                i3 = i3;
            } else {
                String string7 = jSONObject2.getString("color");
                wh.p.f(string7, "getString(...)");
                int length4 = string7.length() - 1;
                boolean z5 = false;
                int i4 = 0;
                while (i4 <= length4) {
                    boolean z6 = wh.p.i(string7.charAt(!z5 ? i4 : length4), 32) <= 0;
                    if (z5) {
                        if (!z6) {
                            break;
                        }
                        length4--;
                    } else if (z6) {
                        i4++;
                    } else {
                        z5 = true;
                    }
                }
                strA3 = i7.a(length4, 1, string7, i4);
            }
            ArrayList arrayList = new ArrayList();
            if (jSONObject2.isNull("style") || (length = jSONObject2.getJSONArray("style").length()) == 0) {
                arrayList.add("none");
            } else {
                for (int i5 = 0; i5 < length; i5++) {
                    String string8 = jSONObject2.getJSONArray("style").getString(i5);
                    wh.p.f(string8, "getString(...)");
                    arrayList.add(j(string8));
                }
            }
            if (jSONObject2.isNull("align")) {
                b = 0;
            } else {
                String string9 = jSONObject2.getString("align");
                wh.p.f(string9, "getString(...)");
                int length5 = string9.length() - 1;
                boolean z7 = false;
                int i6 = 0;
                while (i6 <= length5) {
                    boolean z8 = wh.p.i(string9.charAt(!z7 ? i6 : length5), 32) <= 0;
                    if (z7) {
                        if (!z8) {
                            break;
                        }
                        length5--;
                    } else if (z8) {
                        i6++;
                    } else {
                        z7 = true;
                    }
                }
                String strA4 = i7.a(length5, 1, string9, i6);
                int iHashCode = strA4.hashCode();
                if (iHashCode != -1364013605) {
                    if (iHashCode == 3317767) {
                        strA4.equals("left");
                        b = 0;
                    } else if (iHashCode == 108511772 && strA4.equals("right")) {
                        b = 1;
                    } else {
                        b = 0;
                    }
                } else if (strA4.equals("centre")) {
                    b = 2;
                } else {
                    b = 0;
                }
            }
            return new m8(point.x, point.y, point2.x, point2.y, point3.x, point3.y, point4.x, point4.y, str3, str4, str2, strA2, i3, b, strA3, arrayList, new p8(q(jSONObject.optJSONObject("startOffset")), q(jSONObject.optJSONObject("timerDuration"))));
        } catch (NumberFormatException e) {
            f5 f5Var = this.n;
            if (f5Var != null) {
                wh.p.f("P7", "TAG");
                ((g5) f5Var).b("P7", "Failure in building text asset! Text size should be an integer");
            }
            JSONException jSONException = new JSONException(e.getMessage());
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
            throw jSONException;
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x00f3 */
    /* JADX WARN: Code duplicated, block: B:73:0x00f8 */
    /* JADX WARN: Code duplicated, block: B:75:0x00fd */
    /* JADX WARN: Code duplicated, block: B:81:0x010c */
    /* JADX WARN: Code duplicated, block: B:84:0x0115 */
    /* JADX WARN: Code duplicated, block: B:85:0x0118 */
    /* JADX WARN: Code duplicated, block: B:88:0x0121 */
    /* JADX WARN: Code duplicated, block: B:89:0x0124 */
    /* JADX WARN: Code duplicated, block: B:92:0x012f */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String g(String str) {
        String strA;
        int iHashCode;
        Locale locale = Locale.US;
        wh.p.f(locale, "US");
        String upperCase = str.toUpperCase(locale);
        wh.p.f(upperCase, "this as java.lang.String).toUpperCase(locale)");
        int length = upperCase.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = wh.p.i(upperCase.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String strA2 = i7.a(length, 1, upperCase, i);
        switch (strA2.hashCode()) {
            case -1881262698:
                if (strA2.equals("RENDER")) {
                    return "Impression";
                }
                break;
            case -825499301:
                if (strA2.equals("FALLBACK_URL_CLICK")) {
                    return "TRACKER_EVENT_TYPE_FALLBACK_URL";
                }
                break;
            case 2342118:
                if (strA2.equals("LOAD")) {
                    return "load";
                }
                break;
            case 2634405:
                if (strA2.equals("VIEW")) {
                    return "page_view";
                }
                break;
            case 64212328:
                if (strA2.equals("CLICK")) {
                    return "click";
                }
                break;
            case 368426751:
                if (strA2.equals("OMID_VIEWABILITY")) {
                    return "OMID_VIEWABILITY";
                }
                break;
            case 1963885793:
                if (strA2.equals("VIDEO_VIEWABILITY")) {
                    return "VideoImpression";
                }
                break;
            case 2008409463:
                if (strA2.equals("CLIENT_FILL")) {
                    return "client_fill";
                }
                break;
        }
        Locale locale2 = Locale.US;
        wh.p.f(locale2, "US");
        String upperCase2 = str.toUpperCase(locale2);
        wh.p.f(upperCase2, "this as java.lang.String).toUpperCase(locale)");
        int length2 = upperCase2.length() - 1;
        int i2 = 0;
        boolean z3 = false;
        while (i2 <= length2) {
            boolean z4 = wh.p.i(upperCase2.charAt(!z3 ? i2 : length2), 32) <= 0;
            if (z3) {
                if (!z4) {
                    strA = i7.a(length2, 1, upperCase2, i2);
                    iHashCode = strA.hashCode();
                    if (iHashCode != -1836567951) {
                        if (iHashCode != -1099027408) {
                            if (iHashCode != 1331888222) {
                                if (iHashCode == 1346121898 && strA.equals("DOWNLOADER_INITIALIZED")) {
                                    return "TRACKER_EVENT_TYPE_FALLBACK_URL";
                                }
                            } else if (!strA.equals("DOWNLOADER_ERROR")) {
                                return "TRACKER_EVENT_TYPE_DOWNLOADER_ERROR";
                            }
                        } else if (!strA.equals("DOWNLOADER_DOWNLOADING")) {
                            return "TRACKER_EVENT_TYPE_DOWNLOADER_DOWNLOADING";
                        }
                    } else if (!strA.equals("DOWNLOADER_DOWNLOADED")) {
                        return "TRACKER_EVENT_TYPE_DOWNLOADER_DOWNLOADED";
                    }
                    return "unknown";
                }
                length2--;
            } else if (z4) {
                i2++;
            } else {
                z3 = true;
            }
        }
        strA = i7.a(length2, 1, upperCase2, i2);
        iHashCode = strA.hashCode();
        if (iHashCode != -1836567951) {
            if (iHashCode != -1099027408) {
                if (iHashCode != 1331888222) {
                    if (iHashCode == 1346121898) {
                        return "TRACKER_EVENT_TYPE_FALLBACK_URL";
                    }
                } else if (!strA.equals("DOWNLOADER_ERROR")) {
                    return "TRACKER_EVENT_TYPE_DOWNLOADER_ERROR";
                }
            } else if (!strA.equals("DOWNLOADER_DOWNLOADING")) {
                return "TRACKER_EVENT_TYPE_DOWNLOADER_DOWNLOADING";
            }
        } else if (!strA.equals("DOWNLOADER_DOWNLOADED")) {
            return "TRACKER_EVENT_TYPE_DOWNLOADER_DOWNLOADED";
        }
        return "unknown";
    }

    public final Point h(JSONObject jSONObject) {
        Point point = new Point();
        try {
            JSONObject jSONObjectI = i(jSONObject);
            if (jSONObjectI.isNull("geometry")) {
                return point;
            }
            JSONArray jSONArray = jSONObjectI.getJSONArray("geometry");
            point.x = a(jSONArray.getInt(0));
            point.y = a(jSONArray.getInt(1));
        } catch (JSONException e) {
            f5 f5Var = this.n;
            if (f5Var != null) {
                ((g5) f5Var).b("P7", D0.a(e, j6.a("P7", "TAG", "Exception while getting assetPosition - ")));
            }
        }
        return point;
    }

    public static byte h(String str) {
        Locale locale = Locale.US;
        wh.p.f(locale, "US");
        String lowerCase = str.toLowerCase(locale);
        wh.p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int length = lowerCase.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = wh.p.i(lowerCase.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String strA = i7.a(length, 1, lowerCase, i);
        int iHashCode = strA.hashCode();
        if (iHashCode == -1626174665) {
            strA.equals("unspecified");
        } else if (iHashCode != 729267099) {
            if (iHashCode == 1430647483 && strA.equals("landscape")) {
                return (byte) 2;
            }
        } else if (strA.equals("portrait")) {
            return (byte) 1;
        }
        return (byte) 0;
    }

    public static int a(int i, int i2) {
        if (i == -1 || i == 0) {
            return i;
        }
        if (i == 25) {
            return i2 / 4;
        }
        if (i == 50) {
            return i2 / 2;
        }
        if (i != 75) {
            return i != 100 ? i2 / 4 : i2;
        }
        return (i2 * 3) / 4;
    }

    /* JADX WARN: Not initialized variable reg: 31, insn: 0x03f9: MOVE (r44 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r31 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:158:0x03f4 */
    /*  JADX ERROR: Type inference failed
        ny4cht.kjvsq2: Type inference error: updates count limit reached with updateSeq = 23401. Try increasing type updates limit count.
        	at eate3n.ngr4dr.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
        	at eate3n.ngr4dr.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:26)
        */
    public final com.inmobi.media.D7 a(org.json.JSONObject r49, java.lang.String r50, java.lang.String r51) {
        /*
            Method dump skipped, instruction units count: 2340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P7.a(org.json.JSONObject, java.lang.String, java.lang.String):com.inmobi.media.D7");
    }

    public final void b(D7 d7, JSONObject jSONObject) throws JSONException {
        String string;
        boolean zIsNull = jSONObject.isNull("assetOnclick");
        String string2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        boolean z = true;
        boolean z2 = false;
        if (!zIsNull) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("assetOnclick");
            if (jSONObjectOptJSONObject != null && !jSONObjectOptJSONObject.isNull("itemUrl")) {
                string = jSONObject.getJSONObject("assetOnclick").getString("itemUrl");
                wh.p.f(string, "getString(...)");
                z2 = true;
            } else {
                f5 f5Var = this.n;
                if (f5Var != null) {
                    wh.p.f("P7", "TAG");
                    ((g5) f5Var).b("P7", "Missing itemUrl on asset " + jSONObject);
                }
                string = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("assetOnclick");
            if (jSONObjectOptJSONObject2 == null || !jSONObjectOptJSONObject2.isNull("action")) {
                string2 = jSONObject.getJSONObject("assetOnclick").getString("action");
                wh.p.f(string2, "getString(...)");
            }
            d7.b(string);
            wh.p.g(string2, "<set-?>");
            d7.h = string2;
            d7.f = z;
        }
        string = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        z = z2;
        d7.b(string);
        wh.p.g(string2, "<set-?>");
        d7.h = string2;
        d7.f = z;
    }

    public final Point b(JSONObject jSONObject, Point point) {
        try {
            JSONObject jSONObjectI = i(jSONObject);
            if (jSONObjectI.isNull("finalGeometry")) {
                return point;
            }
            JSONArray jSONArray = jSONObjectI.getJSONArray("finalGeometry");
            Point point2 = new Point();
            point2.x = a(jSONArray.getInt(0));
            point2.y = a(jSONArray.getInt(1));
            return point2;
        } catch (JSONException unused) {
            return point;
        }
    }

    public final Point b(JSONObject jSONObject) {
        Point point = new Point();
        try {
            JSONObject jSONObjectI = i(jSONObject);
            if (jSONObjectI.isNull("geometry")) {
                return point;
            }
            JSONArray jSONArray = jSONObjectI.getJSONArray("geometry");
            point.x = a(jSONArray.getInt(2));
            point.y = a(jSONArray.getInt(3));
        } catch (JSONException e) {
            f5 f5Var = this.n;
            if (f5Var != null) {
                ((g5) f5Var).b("P7", D0.a(e, j6.a("P7", "TAG", "Exception while getting assetDimensions - ")));
            }
        }
        return point;
    }

    public static String b(String str) {
        Locale locale = Locale.US;
        wh.p.f(locale, "US");
        String upperCase = str.toUpperCase(locale);
        wh.p.f(upperCase, "this as java.lang.String).toUpperCase(locale)");
        int length = upperCase.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = wh.p.i(upperCase.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String strA = i7.a(length, 1, upperCase, i);
        switch (strA.hashCode()) {
            case -2084521848:
                return strA.equals("DOWNLOAD") ? strA : "EXTERNAL";
            case -1038134325:
                return !strA.equals("EXTERNAL") ? "EXTERNAL" : strA;
            case 69805756:
                return !strA.equals("INAPP") ? "EXTERNAL" : strA;
            case 1411860198:
                return !strA.equals("DEEPLINK") ? "EXTERNAL" : strA;
            case 1568475786:
                return !strA.equals("EMBEDDED") ? "EXTERNAL" : strA;
            default:
                return "EXTERNAL";
        }
    }

    public final K7 b(Point point, Point point2, Point point3, Point point4, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        String str;
        String strA;
        String str2;
        String str3;
        String str4;
        String strA2;
        String strA3;
        int length;
        String strD = "straight";
        String str5 = "#ff000000";
        if (jSONObject.isNull("border") || (jSONObjectOptJSONObject = jSONObject.optJSONObject("border")) == null || jSONObjectOptJSONObject.isNull("style")) {
            str4 = "straight";
            str2 = "#ff000000";
            str3 = "none";
        } else {
            String string = jSONObjectOptJSONObject.getString("style");
            wh.p.f(string, "getString(...)");
            String strE = e(string);
            if (!jSONObjectOptJSONObject.isNull("corner")) {
                String string2 = jSONObjectOptJSONObject.getString("corner");
                wh.p.f(string2, "getString(...)");
                strD = d(string2);
            }
            if (jSONObjectOptJSONObject.isNull("color")) {
                str = strE;
                strD = strD;
                strA = "#ff000000";
            } else {
                String string3 = jSONObjectOptJSONObject.getString("color");
                wh.p.f(string3, "getString(...)");
                int length2 = string3.length() - 1;
                int i = 0;
                boolean z = false;
                while (true) {
                    str = strE;
                    if (i > length2) {
                        break;
                    }
                    boolean z2 = wh.p.i(string3.charAt(!z ? i : length2), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        }
                        length2--;
                    } else if (z2) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                strA = i7.a(length2, 1, string3, i);
            }
            str2 = strA;
            str3 = str;
            str4 = strD;
        }
        if (jSONObject.isNull("backgroundColor")) {
            strA2 = "#00000000";
            str5 = "#ff000000";
        } else {
            String string4 = jSONObject.getString("backgroundColor");
            wh.p.f(string4, "getString(...)");
            int length3 = string4.length() - 1;
            boolean z3 = false;
            int i2 = 0;
            while (i2 <= length3) {
                boolean z4 = wh.p.i(string4.charAt(!z3 ? i2 : length3), 32) <= 0;
                if (z3) {
                    if (!z4) {
                        break;
                    }
                    length3--;
                } else if (z4) {
                    i2++;
                } else {
                    z3 = true;
                }
            }
            strA2 = i7.a(length3, 1, string4, i2);
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("text");
        try {
            String string5 = jSONObject2.getString("size");
            wh.p.f(string5, "getString(...)");
            int i3 = (int) Double.parseDouble(string5);
            if (jSONObject2.isNull("color")) {
                strA3 = str5;
                i3 = i3;
            } else {
                String string6 = jSONObject2.getString("color");
                wh.p.f(string6, "getString(...)");
                int length4 = string6.length() - 1;
                boolean z5 = false;
                int i4 = 0;
                while (i4 <= length4) {
                    boolean z6 = wh.p.i(string6.charAt(!z5 ? i4 : length4), 32) <= 0;
                    if (z5) {
                        if (!z6) {
                            break;
                        }
                        length4--;
                    } else if (z6) {
                        i4++;
                    } else {
                        z5 = true;
                    }
                }
                strA3 = i7.a(length4, 1, string6, i4);
            }
            ArrayList arrayList = new ArrayList();
            if (jSONObject2.isNull("style") || (length = jSONObject2.getJSONArray("style").length()) == 0) {
                arrayList.add("none");
            } else {
                for (int i5 = 0; i5 < length; i5++) {
                    String string7 = jSONObject2.getJSONArray("style").getString(i5);
                    wh.p.f(string7, "getString(...)");
                    arrayList.add(j(string7));
                }
            }
            return new K7(point.x, point.y, point2.x, point2.y, point3.x, point3.y, point4.x, point4.y, str3, str4, str2, strA2, i3, strA3, arrayList, new p8(q(jSONObject.optJSONObject("startOffset")), q(jSONObject.optJSONObject("timerDuration"))));
        } catch (NumberFormatException e) {
            f5 f5Var = this.n;
            if (f5Var != null) {
                wh.p.f("P7", "TAG");
                ((g5) f5Var).b("P7", "Failure in building text asset! Text size should be an integer");
            }
            JSONException jSONException = new JSONException(e.getMessage());
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
            throw jSONException;
        }
    }

    public final void a(D7 d7, JSONObject jSONObject) throws JSONException {
        String string;
        boolean z;
        boolean zIsNull = jSONObject.isNull("itemUrl");
        boolean z2 = true;
        String string2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        if (zIsNull) {
            f5 f5Var = this.n;
            if (f5Var != null) {
                wh.p.f("P7", "TAG");
                ((g5) f5Var).b("P7", "Missing itemUrl on publisher onClick");
            }
            z = false;
            string = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        } else {
            string = jSONObject.getString("itemUrl");
            wh.p.f(string, "getString(...)");
            z = true;
        }
        if (jSONObject.isNull("action")) {
            z2 = z;
        } else {
            string2 = jSONObject.getString("action");
            wh.p.f(string2, "getString(...)");
        }
        d7.b(string);
        String strOptString = jSONObject.optString("fallbackUrl");
        wh.p.f(strOptString, "optString(...)");
        d7.a(strOptString);
        wh.p.g(string2, "<set-?>");
        d7.h = string2;
        d7.f = z2;
        d7.u = jSONObject.optString("appBundleId");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0085 */
    /* JADX WARN: Code duplicated, block: B:40:0x0086 */
    /* JADX WARN: Code duplicated, block: B:79:? */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean a(String str, JSONObject jSONObject) {
        String string;
        if (jSONObject.isNull("geometry")) {
            return false;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("geometry");
            wh.p.d(jSONArray);
            try {
                int i = jSONArray.getInt(2);
                int i2 = jSONArray.getInt(3);
                if (i > 0 && i2 > 0) {
                    switch (str.hashCode()) {
                        case -1919329183:
                            if (!str.equals("CONTAINER")) {
                                return false;
                            }
                            return true;
                        case 67056:
                            if (!str.equals("CTA")) {
                                return false;
                            }
                            if (jSONObject.isNull("text")) {
                                return false;
                            }
                            try {
                                string = jSONObject.getJSONObject("text").getString("size");
                                wh.p.f(string, "getString(...)");
                                if (((int) Double.parseDouble(string)) <= 0) {
                                    return false;
                                }
                                return true;
                            } catch (NumberFormatException e) {
                                f5 f5Var = this.n;
                                if (f5Var != null) {
                                    wh.p.f("P7", "TAG");
                                    ((g5) f5Var).b("P7", "Failure in validating text asset! Text size should be an integer");
                                }
                                w5 w5Var = w5.a;
                                d2 d2Var = new d2(e);
                                wh.p.g(d2Var, "event");
                                w5.d.a(d2Var);
                                return false;
                            }
                        case 70564:
                            if (!str.equals("GIF")) {
                                return false;
                            }
                            return true;
                        case 2241657:
                            if (!str.equals("ICON")) {
                                return false;
                            }
                            return true;
                        case 2571565:
                            if (!str.equals("TEXT")) {
                                return false;
                            }
                            if (jSONObject.isNull("text")) {
                                return false;
                            }
                            try {
                                string = jSONObject.getJSONObject("text").getString("size");
                                wh.p.f(string, "getString(...)");
                                if (((int) Double.parseDouble(string)) <= 0) {
                                    return false;
                                }
                                return true;
                            } catch (NumberFormatException e2) {
                                f5 f5Var2 = this.n;
                                if (f5Var2 != null) {
                                    wh.p.f("P7", "TAG");
                                    ((g5) f5Var2).b("P7", "Failure in validating text asset! Text size should be an integer");
                                }
                                w5 w5Var2 = w5.a;
                                d2 d2Var2 = new d2(e2);
                                wh.p.g(d2Var2, "event");
                                w5.d.a(d2Var2);
                                return false;
                            }
                        case 69775675:
                            if (!str.equals("IMAGE")) {
                                return false;
                            }
                            return true;
                        case 79826725:
                            if (!str.equals("TIMER")) {
                                return false;
                            }
                            return true;
                        case 81665115:
                            if (!str.equals("VIDEO")) {
                                return false;
                            }
                            return true;
                        case 1942407129:
                            if (str.equals("WEBVIEW")) {
                                return true;
                            }
                            return false;
                        default:
                            return false;
                    }
                }
            } catch (JSONException e3) {
                f5 f5Var3 = this.n;
                if (f5Var3 != null) {
                    wh.p.f("P7", "TAG");
                    ((g5) f5Var3).b("P7", "Exception while getting geometry - " + e3.getMessage());
                }
            }
            return false;
        } catch (JSONException e4) {
            f5 f5Var4 = this.n;
            if (f5Var4 == null) {
                return false;
            }
            ((g5) f5Var4).b("P7", D0.a(e4, j6.a("P7", "TAG", "Exception while getting assetStyle - ")));
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:41:0x00bc */
    public final u8 a(int i, String str, JSONObject jSONObject) throws JSONException {
        String strA;
        String str2;
        String str3;
        HashMap map;
        String str4;
        String str5 = "params";
        String str6 = "getString(...)";
        int i2 = 0;
        if (jSONObject.isNull("url")) {
            strA = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        } else {
            String string = jSONObject.getString("url");
            wh.p.f(string, "getString(...)");
            int length = string.length() - 1;
            int i3 = 0;
            boolean z = false;
            while (i3 <= length) {
                boolean z2 = wh.p.i(string.charAt(!z ? i3 : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i3++;
                } else {
                    z = true;
                }
            }
            strA = i7.a(length, 1, string, i3);
        }
        HashMap map2 = new HashMap();
        if (wh.p.b("VideoImpression", str)) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("events");
            if ((strA.length() == 0 || ((fi.y.O(strA, "http", false, 2, null) && !URLUtil.isValidUrl(strA)) || !fi.y.O(strA, "http", false, 2, null))) && jSONArrayOptJSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                int length2 = jSONArrayOptJSONArray.length();
                while (i2 < length2) {
                    String string2 = jSONArrayOptJSONArray.getString(i2);
                    String str7 = "mute";
                    JSONArray jSONArray = jSONArrayOptJSONArray;
                    int i4 = length2;
                    String str8 = str6;
                    String str9 = str5;
                    String str10 = strA;
                    HashMap map3 = map2;
                    int i5 = i2;
                    if (!TextUtils.isEmpty(string2) && string2 != null) {
                        switch (string2.hashCode()) {
                            case -1638835128:
                                if (!string2.equals("midpoint")) {
                                    str7 = "unknown";
                                } else {
                                    str7 = "midpoint";
                                }
                                break;
                            case -1337830390:
                                if (!string2.equals("thirdQuartile")) {
                                    str7 = "unknown";
                                } else {
                                    str7 = "thirdQuartile";
                                }
                                break;
                            case -934426579:
                                if (!string2.equals("resume")) {
                                    str7 = "unknown";
                                } else {
                                    str7 = "resume";
                                }
                                break;
                            case -840405966:
                                if (!string2.equals("unmute")) {
                                    str7 = "unknown";
                                } else {
                                    str7 = "unmute";
                                }
                                break;
                            case -599445191:
                                if (!string2.equals("complete")) {
                                    str7 = "unknown";
                                } else {
                                    str7 = "complete";
                                }
                                break;
                            case -284840886:
                                string2.equals("unknown");
                                str7 = "unknown";
                                break;
                            case -174104201:
                                if (!string2.equals("client_fill")) {
                                    str7 = "unknown";
                                } else {
                                    str7 = "client_fill";
                                }
                                break;
                            case 3327206:
                                if (!string2.equals("load")) {
                                    str7 = "unknown";
                                } else {
                                    str7 = "load";
                                }
                                break;
                            case 3363353:
                                if (!string2.equals("mute")) {
                                    str7 = "unknown";
                                }
                                break;
                            case 94750088:
                                if (!string2.equals("click")) {
                                    str7 = "unknown";
                                } else {
                                    str7 = "click";
                                }
                                break;
                            case 96784904:
                                if (!string2.equals("error")) {
                                    str7 = "unknown";
                                } else {
                                    str7 = "error";
                                }
                                break;
                            case 106440182:
                                if (!string2.equals("pause")) {
                                    str7 = "unknown";
                                } else {
                                    str7 = "pause";
                                }
                                break;
                            case 109757538:
                                if (!string2.equals("start")) {
                                    str7 = "unknown";
                                } else {
                                    str7 = "start";
                                }
                                break;
                            case 110066619:
                                if (!string2.equals("fullscreen")) {
                                    str7 = "unknown";
                                } else {
                                    str7 = "fullscreen";
                                }
                                break;
                            case 113951609:
                                if (!string2.equals("exitFullscreen")) {
                                    str7 = "unknown";
                                } else {
                                    str7 = "exitFullscreen";
                                }
                                break;
                            case 354294980:
                                if (!string2.equals("VideoImpression")) {
                                    str7 = "unknown";
                                } else {
                                    str7 = "VideoImpression";
                                }
                                break;
                            case 368426751:
                                if (!string2.equals("OMID_VIEWABILITY")) {
                                    str7 = "unknown";
                                } else {
                                    str7 = "OMID_VIEWABILITY";
                                }
                                break;
                            case 560220243:
                                if (!string2.equals("firstQuartile")) {
                                    str7 = "unknown";
                                } else {
                                    str7 = "firstQuartile";
                                }
                                break;
                            case 883937877:
                                if (!string2.equals("page_view")) {
                                    str7 = "unknown";
                                } else {
                                    str7 = "page_view";
                                }
                                break;
                            case 1342121331:
                                if (!string2.equals("closeEndCard")) {
                                    str7 = "unknown";
                                } else {
                                    str7 = "closeEndCard";
                                }
                                break;
                            case 1778167540:
                                if (!string2.equals("creativeView")) {
                                    str7 = "unknown";
                                } else {
                                    str7 = "creativeView";
                                }
                                break;
                            case 2114088489:
                                if (!string2.equals("Impression")) {
                                    str7 = "unknown";
                                } else {
                                    str7 = "Impression";
                                }
                                break;
                            default:
                                str7 = "unknown";
                                break;
                        }
                    } else {
                        str7 = "unknown";
                    }
                    if (wh.p.b("creativeView", str7) || wh.p.b("start", str7) || wh.p.b("Impression", str7)) {
                        arrayList.add(str7);
                    }
                    i2 = i5 + 1;
                    jSONArrayOptJSONArray = jSONArray;
                    length2 = i4;
                    str6 = str8;
                    str5 = str9;
                    strA = str10;
                    map2 = map3;
                }
            }
            str2 = str5;
            str3 = strA;
            str4 = str6;
            map = map2;
            map.put("referencedEvents", arrayList);
        } else {
            str2 = "params";
            str3 = strA;
            map = map2;
            str4 = "getString(...)";
            if (!URLUtil.isValidUrl(str3)) {
                return null;
            }
        }
        HashMap map4 = new HashMap();
        String str11 = str2;
        try {
            if (!jSONObject.isNull(str11)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(str11);
                Iterator<String> itKeys = jSONObject2.keys();
                wh.p.d(itKeys);
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    wh.p.d(next);
                    String string3 = jSONObject2.getString(next);
                    String str12 = str4;
                    wh.p.f(string3, str12);
                    map4.put(next, string3);
                    str4 = str12;
                }
            }
        } catch (JSONException e) {
            f5 f5Var = this.n;
            if (f5Var != null) {
                wh.p.f("P7", "TAG");
                ((g5) f5Var).a("P7", "Failed to parser tracker.params", e);
            }
        }
        u8 u8Var = new u8(str3, i, str, map4);
        u8Var.e = new HashMap(map);
        return u8Var;
    }

    public final kd a(JSONObject jSONObject, String str, D7 d7) {
        AdConfig.VastVideoConfig vastVideo;
        if (fi.y.B(k(jSONObject), "VIDEO", true)) {
            try {
                if (jSONObject.isNull("assetValue")) {
                    return null;
                }
                if (d7 instanceof C8) {
                    Object obj = ((D7) ((C8) d7)).e;
                    if (obj instanceof kd) {
                        return (kd) obj;
                    }
                    return null;
                }
                AdConfig adConfig = this.m;
                if (adConfig == null || (vastVideo = adConfig.getVastVideo()) == null) {
                    return null;
                }
                return new ed(vastVideo, this.n).a(str);
            } catch (JSONException e) {
                f5 f5Var = this.n;
                if (f5Var != null) {
                    ((g5) f5Var).b("P7", D0.a(e, j6.a("P7", "TAG", "Exception while getting videoDescriptor - ")));
                }
            }
        }
        return null;
    }

    public final Point a(JSONObject jSONObject, Point point) {
        try {
            JSONObject jSONObjectI = i(jSONObject);
            if (jSONObjectI.isNull("finalGeometry")) {
                return point;
            }
            JSONArray jSONArray = jSONObjectI.getJSONArray("finalGeometry");
            Point point2 = new Point();
            point2.x = a(jSONArray.getInt(2));
            point2.y = a(jSONArray.getInt(3));
            return point2;
        } catch (JSONException unused) {
            return point;
        }
    }

    public final int a(JSONObject jSONObject, boolean z) {
        try {
            JSONObject jSONObjectC = c(jSONObject);
            String str = z ? "delay" : "hideAfterDelay";
            if (jSONObjectC.isNull(str)) {
                return -1;
            }
            int i = jSONObjectC.getInt(str);
            if (3 != e(jSONObject)) {
                if (4 != e(jSONObject)) {
                    return -1;
                }
                if (i != 0) {
                    if (1 > i || i >= 101) {
                        return -1;
                    }
                    int[] iArr = {25, 50, 75, 100};
                    double d = Double.MAX_VALUE;
                    int i2 = -1;
                    for (int i3 = 0; i3 < 4; i3++) {
                        int i4 = i - iArr[i3];
                        double d2 = i4 * i4;
                        if (d2 < d) {
                            i2 = i3;
                            d = d2;
                        }
                    }
                    return iArr[i2];
                }
            }
            return i;
        } catch (JSONException e) {
            f5 f5Var = this.n;
            if (f5Var == null) {
                return -1;
            }
            ((g5) f5Var).b("P7", D0.a(e, j6.a("P7", "TAG", "Exception while getting assetDisplayOnDelay - ")));
            return -1;
        }
    }

    public static byte a(String str) {
        Locale locale = Locale.US;
        wh.p.f(locale, "US");
        String upperCase = str.toUpperCase(locale);
        wh.p.f(upperCase, "this as java.lang.String).toUpperCase(locale)");
        int length = upperCase.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = wh.p.i(upperCase.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String strA = i7.a(length, 1, upperCase, i);
        return (!wh.p.b(strA, "NONE") && wh.p.b(strA, "EXIT")) ? (byte) 1 : (byte) 0;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00e8 */
    public final E7 a(Point point, Point point2, Point point3, Point point4, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        String strA;
        int i;
        String str;
        String strE = "none";
        String strA2 = "#ff000000";
        String strD = "straight";
        int i2 = 1;
        if (!jSONObject.isNull("border") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("border")) != null && !jSONObjectOptJSONObject.isNull("style")) {
            String string = jSONObjectOptJSONObject.getString("style");
            wh.p.f(string, "getString(...)");
            strE = e(string);
            if (!jSONObjectOptJSONObject.isNull("corner")) {
                String string2 = jSONObjectOptJSONObject.getString("corner");
                wh.p.f(string2, "getString(...)");
                strD = d(string2);
            }
            if (!jSONObjectOptJSONObject.isNull("color")) {
                String string3 = jSONObjectOptJSONObject.getString("color");
                wh.p.f(string3, "getString(...)");
                int length = string3.length() - 1;
                int i3 = 0;
                boolean z = false;
                while (i3 <= length) {
                    boolean z2 = wh.p.i(string3.charAt(!z ? i3 : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        }
                        length--;
                    } else if (z2) {
                        i3++;
                    } else {
                        z = true;
                    }
                }
                strA2 = i7.a(length, 1, string3, i3);
            }
        }
        String str2 = strE;
        String str3 = strA2;
        String str4 = strD;
        if (jSONObject.isNull("backgroundColor")) {
            strA = "#00000000";
        } else {
            String string4 = jSONObject.getString("backgroundColor");
            wh.p.f(string4, "getString(...)");
            int length2 = string4.length() - 1;
            int i4 = 0;
            boolean z3 = false;
            while (i4 <= length2) {
                boolean z4 = wh.p.i(string4.charAt(!z3 ? i4 : length2), 32) <= 0;
                if (z3) {
                    if (!z4) {
                        break;
                    }
                    length2--;
                } else if (z4) {
                    i4++;
                } else {
                    z3 = true;
                }
            }
            strA = i7.a(length2, 1, string4, i4);
        }
        String str5 = strA;
        if (jSONObject.isNull("contentMode")) {
            str = "fill";
        } else {
            String string5 = jSONObject.getString("contentMode");
            wh.p.d(string5);
            int length3 = string5.length() - 1;
            int i5 = 0;
            boolean z5 = false;
            while (true) {
                if (i5 > length3) {
                    i = i2;
                    break;
                }
                boolean z6 = wh.p.i(string5.charAt(!z5 ? i5 : length3), 32) <= 0;
                if (z5) {
                    if (!z6) {
                        i = 1;
                        break;
                    }
                    length3--;
                } else if (z6) {
                    i5++;
                } else {
                    i2 = 1;
                    z5 = true;
                }
                i2 = 1;
            }
            String strA3 = i7.a(length3, i, string5, i5);
            int iHashCode = strA3.hashCode();
            if (iHashCode == -1626174665) {
                strA3.equals("unspecified");
            } else if (iHashCode != -1362001767) {
                if (iHashCode != 3143043) {
                    if (iHashCode == 727618043 && strA3.equals("aspectFill")) {
                        str = "aspectFill";
                    }
                } else if (strA3.equals("fill")) {
                    str = "fill";
                }
            } else if (strA3.equals("aspectFit")) {
                str = "aspectFit";
            }
            str = "unspecified";
        }
        return new E7(point.x, point.y, point2.x, point2.y, point3.x, point3.y, point4.x, point4.y, str, str2, str4, str3, str5, new p8(q(jSONObject.optJSONObject("startOffset")), q(jSONObject.optJSONObject("timerDuration"))));
    }

    public final p8 a(JSONObject jSONObject) {
        return new p8(q(jSONObject.optJSONObject("startOffset")), q(jSONObject.optJSONObject("timerDuration")));
    }
}
