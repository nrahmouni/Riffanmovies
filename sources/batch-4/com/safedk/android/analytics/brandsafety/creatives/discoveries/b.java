package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.AdMobCreativeInfo;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.brandsafety.i;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.safedk.android.utils.k;
import io.bidmachine.ads.networks.gam_dynamic.BuildConfig;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b extends d {
    private static final String A = "pubid";
    private static final String B = "http";
    private static final String C = "intent";
    private static final String D = "market";
    private static final String E = "AdGroup+Creative+ID+0";
    private static final String H = "afma-sdk-a-v";
    private static final String I = "java.util.LinkedHashMap";
    private static final String J = "ignore_this_destination";
    private static final String K = "question";
    private static final String L = "longform_questions";
    private static final String M = "com.google.android.gms.ads.admanager.AdManagerAdView";
    private static final String N = "com.google.android.gms.ads.internal.overlay.g";
    private static final String O = "com.google.android.gms.ads.nativead.NativeAdView";
    private static final String P = "\\{background-image:url\\(([^)]+?)\\)";
    private static final String Q = "ad_json";
    private static final String R = "ads";
    private static final String S = "app_id";
    private static final String T = "headline";
    private static final String U = "image";
    private static final String V = "images";
    private static final String W = "thumbnails";
    private static final String X = "secondary_image";
    private static final String Y = "app_icon";
    private static final String Z = "tracking_urls_and_actions";
    private static final String aa = "click_actions";
    private static final String ab = "impression_tracking_urls";
    private static final String ac = "url";
    private static final String ad = "u2_final_url";
    private static final String ae = "body";
    private static final String af = "call_to_action";
    private static final String ag = "rating";
    private static final String ah = "type";
    private static final String ai = "advertiser";
    private static final String aj = "video";
    private static final String ak = "vast_xml";
    private static final String al = "title:";
    private static final String am = "mainImg:";
    private static final String an = "icon:";
    private static final String ao = "body:";
    private static final String ap = "cta:";
    private static final String aq = "star:";
    private static final String ar = "advertiser:";
    private static final String as = "tpc.googlesyndication.com/gpa_images/simgad/";
    private static final int at = 3;
    public static final String b = "appIcon:";
    public static final String c = "shortAppName:";
    public static final String d = "headline:";
    public static final String e = "description:";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f5f = "image:";
    public static final String g = "ytId:";
    public static final String h = "/store";
    public static final String i = "/store/type2";
    public static final String j = "/brand";
    public static final String k = "destinationUrl";
    private static final String l = "AdMobDiscovery";
    private static final String w = "com.google.android.gms";
    private static final String x = "org.json.JSONObject";
    private static final String y = "ad_html";
    private static final String z = "clickUrl";
    private static final String F = "Backend+Query+ID";
    private static final String G = F.replace("+", "%2B");
    private static final String[] au = {"var url = 'https://googleads.g.doubleclick.net/dbm/ad?dbm_c=", "<div class=\"GoogleActiveViewInnerContainer\"", "src=\"https://googleads.g.doubleclick.net/xbbe/pixel?d", "googleInitIc(document.body"};

    private class a {
        public String a;
        public String b;
        public boolean c;
        public boolean d = true;

        a(String str, String str2, boolean z) {
            this.a = str;
            this.b = str2;
            this.c = z;
        }

        public String toString() {
            return "resource: " + this.b + ", element prefix: " + this.a + ", should report as element= " + this.d;
        }
    }

    public b() {
        super("com.google.ads", l, false);
        this.p.b(AdNetworkConfiguration.N, true);
        this.p.b(AdNetworkConfiguration.m, true);
        this.p.b(AdNetworkConfiguration.Q, true);
        this.p.b(AdNetworkConfiguration.K, true);
        this.p.b(AdNetworkConfiguration.n, true);
        this.p.b(AdNetworkConfiguration.aj, false);
        this.p.b(AdNetworkConfiguration.am, true);
        this.p.b(AdNetworkConfiguration.o, true);
    }

    private long a(View view, List<Object> list, List<String> list2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        a(view, new ArrayList(), list, new HashSet(), list2);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        k.b(l, "generate info, travel time " + (jCurrentTimeMillis2 - jCurrentTimeMillis));
        return jCurrentTimeMillis2;
    }

    private int a(List<Object> list) {
        Iterator<Object> it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Iterator<String> itKeys = ((JSONObject) it.next()).keys();
            while (itKeys.hasNext()) {
                if (itKeys.next().equals(z)) {
                    i2++;
                }
            }
        }
        Logger.d(l, "generate info - clickUrlsCounter=" + i2);
        return i2;
    }

    public View h(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0) {
                View childAt = viewGroup.getChildAt(0);
                Logger.d(l, "handle native ad reflection - found admob native view: " + childAt);
                return childAt;
            }
        }
        return null;
    }

    private void a(List<List<a>> list, List<List<String>> list2, List<String> list3, List<String> list4, List<com.safedk.android.analytics.brandsafety.creatives.f.a> list5, List<List<String>> list6, String str) {
        ArrayList arrayList;
        com.safedk.android.analytics.brandsafety.creatives.f.a aVarA;
        try {
            Logger.d(l, "handle ad json object - started");
            JSONArray jSONArray = new JSONObject(str).getJSONArray(R);
            list3.clear();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                ArrayList arrayList2 = new ArrayList();
                list.add(arrayList2);
                ArrayList arrayList3 = new ArrayList();
                list2.add(arrayList3);
                String strOptString = jSONObject.optString(S);
                if (!TextUtils.isEmpty(strOptString)) {
                    list4.add(strOptString);
                }
                String strOptString2 = jSONObject.optString(T);
                if (!TextUtils.isEmpty(strOptString2)) {
                    arrayList2.add(new a(al, strOptString2, true));
                }
                Logger.d(l, "handle ad json object - title: " + strOptString2);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(U);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString3 = jSONObjectOptJSONObject.optString("url");
                    if (!TextUtils.isEmpty(strOptString3)) {
                        arrayList2.add(new a(am, strOptString3, false));
                    }
                    Logger.d(l, "handle ad json object - mainImg: " + strOptString3);
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(V);
                if (jSONArrayOptJSONArray != null) {
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                        String strOptString4 = jSONArrayOptJSONArray.getJSONObject(i3).optString("url");
                        if (!TextUtils.isEmpty(strOptString4)) {
                            a aVar = new a(am, strOptString4, false);
                            aVar.d = false;
                            arrayList2.add(aVar);
                        }
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(W);
                if (jSONArrayOptJSONArray2 != null) {
                    for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                        String strOptString5 = jSONArrayOptJSONArray2.getJSONObject(i4).optString("url");
                        if (!TextUtils.isEmpty(strOptString5)) {
                            a aVar2 = new a(am, strOptString5, false);
                            aVar2.d = false;
                            arrayList2.add(aVar2);
                        }
                    }
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(X);
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = jSONObject.optJSONObject(Y);
                }
                if (jSONObjectOptJSONObject2 != null) {
                    String strOptString6 = jSONObjectOptJSONObject2.optString("url");
                    if (!TextUtils.isEmpty(strOptString6)) {
                        arrayList2.add(new a(an, strOptString6, false));
                    }
                    Logger.d(l, "handle ad json object - icon: " + strOptString6);
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(Z);
                if (jSONObjectOptJSONObject3 != null) {
                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject3.optJSONArray(aa);
                    if (jSONArrayOptJSONArray3 != null) {
                        for (int i5 = 0; i5 < jSONArrayOptJSONArray3.length(); i5++) {
                            JSONObject jSONObject2 = jSONArrayOptJSONArray3.getJSONObject(i5);
                            if (jSONObject2 != null) {
                                String strOptString7 = jSONObject2.optString(ad);
                                if (TextUtils.isEmpty(strOptString7)) {
                                    strOptString7 = jSONObject2.optString("url");
                                }
                                if (jSONObject2.optInt(ah) == 1) {
                                    list3.add(0, strOptString7);
                                } else {
                                    list3.add(strOptString7);
                                }
                            }
                        }
                        Logger.d(l, "handle ad json object - clickUrlList: " + list3);
                    }
                    JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject3.optJSONArray(ab);
                    if (jSONArrayOptJSONArray4 != null) {
                        for (int i6 = 0; i6 < jSONArrayOptJSONArray4.length(); i6++) {
                            arrayList3.add(jSONArrayOptJSONArray4.getString(i6));
                        }
                    }
                }
                String strOptString8 = jSONObject.optString(ae);
                if (!TextUtils.isEmpty(strOptString8)) {
                    arrayList2.add(new a(ao, strOptString8, true));
                }
                Logger.d(l, "handle ad json object - body: " + strOptString8);
                String strOptString9 = jSONObject.optString(af);
                if (!TextUtils.isEmpty(strOptString9)) {
                    arrayList2.add(new a(ap, strOptString9, true));
                }
                Logger.d(l, "handle ad json object - cta: " + strOptString9);
                String strOptString10 = jSONObject.optString(ag);
                if (!TextUtils.isEmpty(strOptString10)) {
                    arrayList2.add(new a(aq, strOptString10, true));
                }
                Logger.d(l, "handle ad json object - star: " + strOptString10);
                String strOptString11 = jSONObject.optString(ai);
                if (!TextUtils.isEmpty(strOptString11)) {
                    arrayList2.add(new a(ar, strOptString11, true));
                }
                Logger.d(l, "handle ad json object - advertiser: " + strOptString11);
                JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("video");
                if (jSONObjectOptJSONObject4 != null) {
                    String strOptString12 = jSONObjectOptJSONObject4.optString(ak);
                    if (!TextUtils.isEmpty(strOptString12) && (aVarA = a(strOptString12, (List<String>) (arrayList = new ArrayList()))) != null) {
                        list5.add(aVarA);
                        list6.add(arrayList);
                    }
                }
            }
            Logger.d(l, "handle ad json object - appPackageNameList: " + list4);
            Logger.d(l, "handle ad json object - clickUrlList: " + list3);
            Logger.d(l, "handle ad json object - nativeAdElementsLists: " + list);
            Logger.d(l, "handle ad json object - nativeBannerDspResourcesLists: " + list2);
            Logger.d(l, "handle ad json object - vastAdInfoList: " + list5);
            Logger.d(l, "handle ad json object - vastAdUrisList: " + list6);
        } catch (Exception e2) {
            Logger.d(l, "handle ad json object - encountered exception: " + e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:139:0x07ac */
    /* JADX WARN: Code duplicated, block: B:141:0x07b4 */
    /* JADX WARN: Code duplicated, block: B:143:0x07bc */
    /* JADX WARN: Code duplicated, block: B:145:0x07c6 */
    /* JADX WARN: Code duplicated, block: B:156:0x08c1 */
    /* JADX WARN: Code duplicated, block: B:159:0x08f7 */
    /* JADX WARN: Code duplicated, block: B:161:0x092c */
    /* JADX WARN: Code duplicated, block: B:163:0x0932 */
    /* JADX WARN: Code duplicated, block: B:328:0x0ef0 */
    /* JADX WARN: Code duplicated, block: B:339:0x0811 */
    /* JADX WARN: Code duplicated, block: B:347:0x08cb */
    public List<CreativeInfo> a(WeakReference<View> weakReference, String str, boolean z2) {
        List<String> list;
        String str2;
        List<String> list2;
        String strT;
        String strB;
        List<String> list3;
        boolean z3;
        String str3;
        String str4;
        int iMax;
        String strT2;
        Map mapA;
        String str5;
        List<String> list4;
        List<String> list5;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            Logger.d(l, "generate info started, view: " + weakReference.get());
            long measuredHeight = weakReference.get().getMeasuredHeight();
            long measuredWidth = weakReference.get().getMeasuredWidth();
            Logger.d(l, "generate info View check. adInstance is a View, visibility = " + weakReference.get().getVisibility() + ", dimensions (height= " + measuredHeight + ", width=" + measuredWidth + ")");
            BrandSafetyUtils.AdType adTypeA = BrandSafetyUtils.a(measuredWidth, measuredHeight);
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList2 = new ArrayList();
            ArrayList<JSONObject> arrayList3 = new ArrayList();
            long jA = a(weakReference.get(), arrayList3, arrayList2);
            ArrayList arrayList4 = new ArrayList();
            List<String> arrayList5 = new ArrayList<>();
            List<String> arrayList6 = new ArrayList<>();
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            ArrayList arrayList9 = new ArrayList();
            ArrayList arrayList10 = new ArrayList();
            ArrayList arrayList11 = new ArrayList();
            ArrayList arrayList12 = new ArrayList();
            String strSubstring = null;
            ArrayList arrayList13 = new ArrayList();
            String str6 = null;
            ArrayList arrayList14 = new ArrayList();
            ArrayList arrayList15 = new ArrayList();
            ArrayList arrayList16 = new ArrayList();
            ArrayList arrayList17 = new ArrayList();
            ArrayList arrayList18 = new ArrayList();
            String str7 = null;
            ArrayList arrayList19 = new ArrayList();
            ArrayList arrayList20 = new ArrayList();
            StringBuilder sb = new StringBuilder("b|");
            sb.append(jCurrentTimeMillis).append("|");
            sb.append(jA).append("|");
            sb.append(arrayList2.size()).append("|");
            sb.append(arrayList3.size()).append("|");
            HashSet hashSet = new HashSet();
            sb.append("|").append("click_url_count=").append(a(arrayList3)).append("|");
            boolean z4 = false;
            String str8 = null;
            int i2 = 0;
            String str9 = null;
            boolean z5 = false;
            ArrayList arrayListF = null;
            List<String> listL = arrayList4;
            boolean z6 = true;
            int i3 = -1;
            for (JSONObject jSONObject : arrayList3) {
                Iterator<String> itKeys = jSONObject.keys();
                boolean z7 = z4;
                String str10 = str8;
                int i4 = i2;
                String str11 = str9;
                boolean z8 = z5;
                String str12 = str7;
                String str13 = str6;
                List<String> arrayList21 = arrayList6;
                List<String> list6 = arrayList5;
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string = jSONObject.getString(next);
                    int iMax2 = Math.max(i3, x(string));
                    if (z8) {
                        z8 = z8;
                    } else {
                        z8 = iMax2 > 1;
                    }
                    k.b(l, "generate info, found ad part - key: " + next + ", is multi ad? " + z8 + ", ad count: " + iMax2 + ", value: " + string);
                    sb.append("|");
                    sb.append(next);
                    sb.append("->");
                    listL = l(string);
                    boolean z9 = !hashSet.contains(next);
                    hashSet.add(next);
                    if (next.equals(Q)) {
                        a(arrayList19, arrayList20, arrayList21, arrayList13, arrayList17, arrayList16, string);
                        if (arrayList17.isEmpty()) {
                            str2 = str13;
                        } else {
                            str2 = str13 == null ? "vast" : str13 + "vast";
                        }
                        z7 = true;
                        list2 = arrayList21;
                    } else if (next.equals(y)) {
                        Logger.d(l, "generate info, processing ad html");
                        z6 = false;
                        ArrayList<String> arrayList22 = new ArrayList();
                        a(string, arrayList22, arrayList18);
                        Logger.d(l, "generate info, vastAdBlocks contains " + arrayList22.size() + " items");
                        if (!arrayList22.isEmpty()) {
                            iMax = Math.max(iMax2, arrayList22.size());
                            Logger.d(l, "generate info, processing vast blocks");
                            sb.append("vast");
                            sb.append("&");
                            String strReplace = string;
                            for (String str14 : arrayList22) {
                                strReplace = strReplace.replace(str14, "");
                                ArrayList arrayList23 = new ArrayList();
                                com.safedk.android.analytics.brandsafety.creatives.f.a aVarA = a(str14, (List<String>) arrayList23);
                                if (aVarA != null) {
                                    Logger.d(l, "generate info, vast info found, ad id: " + aVarA.c());
                                    arrayList17.add(aVarA);
                                    arrayList16.add(arrayList23);
                                    if (!z9) {
                                        sb.append("sk&");
                                        if (aVarA != null) {
                                            sb.append("vast");
                                            sb.append("&");
                                            sb.append("c=" + aVarA.a());
                                            sb.append("&i=" + aVarA.c());
                                        }
                                    }
                                }
                            }
                            str3 = strReplace;
                            strT = str11;
                            strB = str12;
                            str4 = "vast";
                            list3 = arrayList21;
                        } else {
                            String strK = k.k(string);
                            strT = t(strK);
                            String strG = g(g(strK, "app-open-publisher-tab-holder"), "advertisement-top");
                            strB = b(string, arrayList14, a(strG, arrayList14, str12, sb), sb);
                            String strN = n(strG);
                            if (strN != null) {
                                ArrayList arrayList24 = new ArrayList();
                                arrayList24.add(strN);
                                sb.append("dd_c&");
                                list3 = arrayList24;
                            } else {
                                String strZ = z(strG);
                                if (strZ != null) {
                                    Logger.d(l, "generate info - found click url inside html, url: " + strZ);
                                    Iterator<String> it = arrayList21.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            z3 = true;
                                            break;
                                        }
                                        String next2 = it.next();
                                        if (next2 != null && !next2.contains(J)) {
                                            z3 = false;
                                            break;
                                        }
                                    }
                                    if (z3) {
                                        arrayList21 = new ArrayList<>();
                                        arrayList21.add(strZ);
                                        sb.append("dd_c&");
                                    }
                                    list3 = arrayList21;
                                } else {
                                    Logger.d(l, "generate info - did not find click url");
                                    list3 = arrayList21;
                                }
                            }
                            arrayList13.add(o(strG));
                            String strR = r(string);
                            if (!TextUtils.isEmpty(strR)) {
                                arrayList2.add("element:ytId:" + strR);
                            }
                            str3 = string;
                            str4 = str13;
                            iMax = iMax2;
                        }
                        if (com.safedk.android.utils.f.ab().matcher(string).find()) {
                            sb.append(c.c);
                            sb.append("&");
                            strB = c.c;
                        }
                        if (z8) {
                            String strA = a(iMax, string, arrayList8, arrayList9, arrayList10, arrayList11, arrayList12);
                            if (z8) {
                                if (str4 == null) {
                                    str4 = strA + "/ad_count_" + iMax;
                                } else {
                                    str4 = str4 + strA + "/ad_count_" + iMax;
                                }
                                sb.append(str4);
                                sb.append("&");
                            }
                        }
                        String str15 = str4;
                        arrayListF = k.f(str3);
                        if (strT != null && arrayListF.contains(strT)) {
                            arrayListF.remove(strT);
                            k.b(l, "generate info, removed app icon url: " + strT);
                        }
                        if (s(string)) {
                            Logger.d(l, "generate info, all mraid string found, marking this ad as mraid");
                            sb.append("mraidStringFound&");
                        }
                        for (int i5 = 0; i5 < arrayListF.size(); i5++) {
                            String strK2 = k.k((String) arrayListF.get(i5));
                            arrayListF.set(i5, strK2);
                            Logger.d(l, "htmlUrls url = " + strK2);
                        }
                        k.b(l, "generate info, html: " + string);
                        if (k.s(string)) {
                            Logger.d(l, "generate info, content is Html content");
                            strT2 = t(string);
                            String strG2 = g(g(string, "app-open-publisher-tab-holder"), "advertisement-top");
                            ArrayList arrayListF2 = k.f(strG2);
                            k.b(l, "generate info, urls extracted from source: " + arrayListF2);
                            if (strT2 != null && arrayListF2.contains(strT2)) {
                                arrayListF2.remove(strT2);
                                k.b(l, "generate info, removed app icon url: " + strT2);
                            }
                            if (arrayListF2 != null && arrayListF2.size() > 0) {
                                ArrayList arrayList25 = new ArrayList();
                                Iterator it2 = arrayListF2.iterator();
                                while (it2.hasNext()) {
                                    String strReplaceAll = k.k((String) it2.next()).replaceAll("&quot;", "&");
                                    if (strReplaceAll != null && k.a(strReplaceAll)) {
                                        arrayList25.add(strReplaceAll);
                                    } else {
                                        Logger.d(l, "generate info, sanitizedUrl is not a url: " + strReplaceAll);
                                    }
                                }
                                k.b(l, "generate info, Html content sanitized urls: " + arrayList25);
                                arrayListF.addAll(arrayList25);
                            }
                            b(strG2, arrayList15);
                            if (k.a(list3) && strG2.contains(k)) {
                                List<String> listW = w(strG2);
                                sb.append("dc2&");
                                sb.append(listW).append("&");
                                Logger.d(l, "generate info, click urls (Destination Url): " + listW);
                                list2 = listW;
                            } else {
                                list2 = list3;
                            }
                        } else {
                            strT2 = strT;
                            list2 = list3;
                        }
                        str11 = strT2;
                        str12 = strB;
                        str2 = str15;
                        iMax2 = iMax;
                    } else if (next.equals(A)) {
                        if (!z9) {
                            sb.append("sk&");
                            sb.append(string.substring(0, string.lastIndexOf(47)));
                            i3 = iMax2;
                        } else {
                            strSubstring = string.substring(0, string.lastIndexOf(47));
                            Logger.d(l, "generate info, placement ID: " + strSubstring);
                            z6 = false;
                            sb.append(strSubstring);
                            sb.append("&");
                            str2 = str13;
                            list2 = arrayList21;
                        }
                    } else if (next.equals(z)) {
                        i4++;
                        if (i4 == 1) {
                            Logger.d(l, "generate info, first click url: " + string);
                            str10 = string;
                            mapA = k.a(string, false);
                            if (!mapA.containsKey(F) || mapA.containsKey(G)) {
                                if (mapA.containsKey(F)) {
                                    str5 = (String) mapA.get(F);
                                } else {
                                    str5 = (String) mapA.get(G);
                                }
                                if (str != null && !str.equals(str5)) {
                                    Logger.d(l, "generate info, for click index: " + i4 + " max creative id is: " + str + " vs backend query id: " + str5);
                                }
                            }
                            sb.append(string).append("&");
                            if (!z9) {
                                Logger.d("generate info, should process key is false, skipping click url for now");
                                sb.append("sk&");
                                sb.append("c=").append(v(string));
                                sb.append("&i=").append(a(string, false));
                                i3 = iMax2;
                            } else {
                                Logger.d(l, "generate info, click url value: " + string + ", clickUrlList = " + arrayList21);
                                if (k.a(arrayList21)) {
                                    List<String> listV = v(string);
                                    sb.append("dc2&");
                                    sb.append(listV).append("&");
                                    Logger.d(l, "generate info, click urls: " + listV);
                                    list4 = listV;
                                } else {
                                    list4 = arrayList21;
                                }
                                if (list6 != null || list6.isEmpty()) {
                                    List<String> listA = a(string, false);
                                    Logger.d(l, "generate info, creative ID: " + listA);
                                    list5 = listA;
                                } else {
                                    list5 = list6;
                                }
                                z6 = false;
                                str2 = str13;
                                list2 = list4;
                                list6 = list5;
                            }
                        } else if (str10 != null) {
                            Logger.d(l, "generate info, new click url: " + string);
                            if (str10.equals(string)) {
                                Logger.d(l, "generate info, the click url with index: " + i4 + " has the same value as the first, so skipping!");
                                i3 = iMax2;
                            } else {
                                sb.append("||different_clickUrl_found||");
                                Logger.d(l, "generate info, click url index: " + i4 + " is NOT equal to the first one which is: " + str10);
                                mapA = k.a(string, false);
                                if (!mapA.containsKey(F)) {
                                    if (mapA.containsKey(F)) {
                                        str5 = (String) mapA.get(F);
                                    } else {
                                        str5 = (String) mapA.get(G);
                                    }
                                    if (str != null) {
                                        Logger.d(l, "generate info, for click index: " + i4 + " max creative id is: " + str + " vs backend query id: " + str5);
                                    }
                                } else {
                                    if (mapA.containsKey(F)) {
                                        str5 = (String) mapA.get(F);
                                    } else {
                                        str5 = (String) mapA.get(G);
                                    }
                                    if (str != null) {
                                        Logger.d(l, "generate info, for click index: " + i4 + " max creative id is: " + str + " vs backend query id: " + str5);
                                    }
                                }
                                sb.append(string).append("&");
                                if (!z9) {
                                    Logger.d("generate info, should process key is false, skipping click url for now");
                                    sb.append("sk&");
                                    sb.append("c=").append(v(string));
                                    sb.append("&i=").append(a(string, false));
                                    i3 = iMax2;
                                } else {
                                    Logger.d(l, "generate info, click url value: " + string + ", clickUrlList = " + arrayList21);
                                    if (k.a(arrayList21)) {
                                        List<String> listV2 = v(string);
                                        sb.append("dc2&");
                                        sb.append(listV2).append("&");
                                        Logger.d(l, "generate info, click urls: " + listV2);
                                        list4 = listV2;
                                    } else {
                                        list4 = arrayList21;
                                    }
                                    if (list6 != null) {
                                        List<String> listA2 = a(string, false);
                                        Logger.d(l, "generate info, creative ID: " + listA2);
                                        list5 = listA2;
                                    } else {
                                        List<String> listA3 = a(string, false);
                                        Logger.d(l, "generate info, creative ID: " + listA3);
                                        list5 = listA3;
                                    }
                                    z6 = false;
                                    str2 = str13;
                                    list2 = list4;
                                    list6 = list5;
                                }
                            }
                        } else {
                            mapA = k.a(string, false);
                            if (!mapA.containsKey(F)) {
                                if (mapA.containsKey(F)) {
                                    str5 = (String) mapA.get(F);
                                } else {
                                    str5 = (String) mapA.get(G);
                                }
                                if (str != null) {
                                    Logger.d(l, "generate info, for click index: " + i4 + " max creative id is: " + str + " vs backend query id: " + str5);
                                }
                            } else {
                                if (mapA.containsKey(F)) {
                                    str5 = (String) mapA.get(F);
                                } else {
                                    str5 = (String) mapA.get(G);
                                }
                                if (str != null) {
                                    Logger.d(l, "generate info, for click index: " + i4 + " max creative id is: " + str + " vs backend query id: " + str5);
                                }
                            }
                            sb.append(string).append("&");
                            if (!z9) {
                                Logger.d("generate info, should process key is false, skipping click url for now");
                                sb.append("sk&");
                                sb.append("c=").append(v(string));
                                sb.append("&i=").append(a(string, false));
                                i3 = iMax2;
                            } else {
                                Logger.d(l, "generate info, click url value: " + string + ", clickUrlList = " + arrayList21);
                                if (k.a(arrayList21)) {
                                    List<String> listV3 = v(string);
                                    sb.append("dc2&");
                                    sb.append(listV3).append("&");
                                    Logger.d(l, "generate info, click urls: " + listV3);
                                    list4 = listV3;
                                } else {
                                    list4 = arrayList21;
                                }
                                if (list6 != null) {
                                    List<String> listA4 = a(string, false);
                                    Logger.d(l, "generate info, creative ID: " + listA4);
                                    list5 = listA4;
                                } else {
                                    List<String> listA5 = a(string, false);
                                    Logger.d(l, "generate info, creative ID: " + listA5);
                                    list5 = listA5;
                                }
                                z6 = false;
                                str2 = str13;
                                list2 = list4;
                                list6 = list5;
                            }
                        }
                    } else {
                        str2 = str13;
                        list2 = arrayList21;
                    }
                    if (z8 && str2 != null && !str2.contains("/multi_ad")) {
                        str2 = str2 + "/multi_ad";
                        sb.append("&multiple_ads");
                    }
                    str13 = str2;
                    arrayList21 = list2;
                    i3 = iMax2;
                }
                z4 = z7;
                str8 = str10;
                i2 = i4;
                str9 = str11;
                z5 = z8;
                str7 = str12;
                str6 = str13;
                arrayList6 = arrayList21;
                arrayList5 = list6;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Logger.d(l, "generate info, json build time: " + (jCurrentTimeMillis2 - jA));
            if (z6) {
                Logger.d(l, "generate info, prefetch is NULL");
                return null;
            }
            if (!arrayList17.isEmpty()) {
                a(arrayList17, arrayList5, arrayList6, arrayList7, sb);
            }
            for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                if (arrayList6.get(i6) != null && arrayList6.get(i6).contains(J)) {
                    arrayList6.set(i6, null);
                }
            }
            if (str6 == null) {
                str6 = str7;
            } else if (str7 != null) {
                str6 = str6 + "|" + str7;
            }
            Logger.d(l, "generate info, downstream struct: " + str6 + ", adCount = " + i3);
            Logger.d(l, "generate info, click url list size is: " + arrayList6.size());
            if (i3 > 0 && arrayList6.size() != i3) {
                Logger.d(l, "generate info, mismatched between click url list size and ad count");
            }
            Logger.d(l, "generate info, app package name is: " + arrayList13 + " placement id is: " + strSubstring + " first creative id is: " + (arrayList5.size() > 0 ? arrayList5.get(0) : BuildConfig.ADAPTER_SDK_VERSION_NAME));
            int i7 = 0;
            while (i7 < i3) {
                CreativeInfo adMobCreativeInfo = new AdMobCreativeInfo(null, adTypeA, arrayList5.size() > i7 ? arrayList5.get(i7) : null, arrayList6.size() > i7 ? arrayList6.get(i7) : null, strSubstring, arrayList7.size() > i7 ? arrayList7.get(i7) : null, this.t, str6, arrayList13.size() > i7 ? arrayList13.get(i7) : null);
                Logger.d(l, "generate info - set click url of CI to - " + adMobCreativeInfo.M());
                if (str9 != null) {
                    adMobCreativeInfo.G(str9);
                    Logger.d(l, "generate info, application icon url added to ci WebView urls exclusion list : " + str9);
                }
                k.b(l, "created ci : " + adMobCreativeInfo);
                sb.append("|");
                sb.append(jCurrentTimeMillis2).append("|");
                sb.append(arrayList2.size()).append("|");
                sb.append(arrayListF == null ? "e" : Integer.valueOf(arrayListF.size())).append("|");
                if (i7 < arrayList17.size()) {
                    com.safedk.android.analytics.brandsafety.creatives.f.a aVar = arrayList17.get(i7);
                    if (aVar != null) {
                        sb.append(aVar.j() == null ? "v" : Integer.valueOf(aVar.j().size()));
                    }
                    adMobCreativeInfo.b(arrayList2);
                    if (!z5) {
                        adMobCreativeInfo.b(arrayListF);
                    }
                    a(adMobCreativeInfo, aVar, (String) null);
                } else {
                    k.b(l, "generate info, adCount is 1");
                    if (i3 == 1) {
                        adMobCreativeInfo.b(arrayList2);
                        adMobCreativeInfo.b(arrayListF);
                    } else {
                        Logger.d(l, "ad count is > 1 , not adding prefetch urls");
                    }
                }
                k.b(l, "generate info, creative info urls = " + adMobCreativeInfo.s());
                if (i7 < arrayList16.size() && (list = arrayList16.get(i7)) != null) {
                    Iterator<String> it3 = list.iterator();
                    while (it3.hasNext()) {
                        adMobCreativeInfo.C(it3.next());
                    }
                }
                Logger.d(l, "generate info, downstreamSubtype: " + str7 + ", inter text collection: " + arrayList14);
                if (str7 != null && !str7.equals("vast") && arrayList14.size() > 3) {
                    for (String str16 : arrayList14) {
                        Logger.d(l, "generate info, inter ad text: " + str16);
                        adMobCreativeInfo.A(str16);
                    }
                }
                if ((adTypeA.equals(BrandSafetyUtils.AdType.c) || adTypeA.equals(BrandSafetyUtils.AdType.b)) && arrayList15.size() > 0) {
                    for (String str17 : arrayList15) {
                        Logger.d(l, "generate info, banner/mrec ad text: " + str17);
                        adMobCreativeInfo.A(str17);
                    }
                }
                if (z5) {
                    adMobCreativeInfo.ai();
                    if (i7 < arrayList8.size() && arrayList8.get(i7) != null) {
                        adMobCreativeInfo.B(b + ((String) arrayList8.get(i7)));
                    }
                    if (i7 < arrayList9.size() && arrayList9.get(i7) != null) {
                        adMobCreativeInfo.B(c + ((String) arrayList9.get(i7)));
                    }
                    if (i7 < arrayList10.size() && arrayList10.get(i7) != null) {
                        adMobCreativeInfo.B(d + ((String) arrayList10.get(i7)));
                    }
                    if (i7 < arrayList11.size() && arrayList11.get(i7) != null) {
                        adMobCreativeInfo.B(e + ((String) arrayList11.get(i7)));
                    }
                    if (i7 < arrayList12.size() && arrayList12.get(i7) != null) {
                        adMobCreativeInfo.B(f5f + ((String) arrayList12.get(i7)));
                    }
                }
                if (i7 < arrayList18.size() && arrayList18.get(i7) != null) {
                    adMobCreativeInfo.B(g + ((String) arrayList18.get(i7)));
                }
                if (i7 < arrayList19.size()) {
                    for (a aVar2 : arrayList19.get(i7)) {
                        Logger.d(l, "generate info - add prefetch element= " + aVar2);
                        if (z2) {
                            if (!aVar2.d) {
                                adMobCreativeInfo.z(aVar2.b);
                            } else {
                                adMobCreativeInfo.B(aVar2.a + aVar2.b);
                            }
                        } else if (aVar2.c) {
                            adMobCreativeInfo.A(aVar2.b);
                        } else {
                            adMobCreativeInfo.z(aVar2.b);
                        }
                    }
                }
                if (i7 < arrayList20.size()) {
                    Iterator<String> it4 = arrayList20.get(i7).iterator();
                    while (it4.hasNext()) {
                        adMobCreativeInfo.w(it4.next());
                    }
                }
                if (z4 && i7 < arrayList13.size()) {
                    adMobCreativeInfo.q(arrayList13.get(i7));
                }
                adMobCreativeInfo.u(sb.toString());
                if (i7 < listL.size()) {
                    adMobCreativeInfo = b(listL.get(i7), adMobCreativeInfo);
                } else {
                    Logger.d(l, "generate info, click string is empty, cannot check if scar CI exists");
                }
                c(adMobCreativeInfo);
                Logger.d(l, "generate info, generated info is: " + adMobCreativeInfo);
                arrayList.add(adMobCreativeInfo);
                i7++;
            }
            return arrayList;
        } catch (Throwable th) {
            Logger.e(l, "Exception in generate info: " + th.getMessage(), th);
        }
    }

    private static void c(CreativeInfo creativeInfo) {
        int i2 = 0;
        Iterator it = creativeInfo.s().iterator();
        while (true) {
            int i3 = i2;
            if (it.hasNext()) {
                String str = (String) it.next();
                if (k.d(com.safedk.android.utils.f.aP(), str) || str.contains(as)) {
                    i2 = i3 + 1;
                    if (i2 >= 3) {
                        Logger.d(l, "generate info, shopping collage creative detected");
                        creativeInfo.C();
                        return;
                    }
                } else {
                    i2 = i3;
                }
            } else {
                return;
            }
        }
    }

    public static void a(String str, List<String> list, List<String> list2) {
        Matcher matcher = com.safedk.android.utils.f.X().matcher(str);
        boolean z2 = false;
        while (matcher.find()) {
            a(matcher.group(1), list, list2, Integer.parseInt(matcher.group(2)));
            z2 = true;
        }
        if (!z2) {
            a(str, list, list2, 0);
        }
    }

    private static void a(String str, List<String> list, List<String> list2, int i2) {
        String strE = k.e(com.safedk.android.utils.f.c(), str);
        if (strE != null) {
            k.b(l, "extractVastBlock adding vastBlock : " + strE);
            list.add(i2, strE);
        }
        String strE2 = k.e(com.safedk.android.utils.f.W(), str);
        if (strE2 == null) {
            strE2 = k.e(com.safedk.android.utils.f.V(), str);
        }
        if (strE2 != null) {
            k.b(l, "extractVastBlock adding youtubeVideoId : " + strE2);
            list2.add(i2, strE2);
        }
    }

    public static String a(int i2, String str, List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5) {
        String str2;
        String strA;
        List listB = k.b(com.safedk.android.utils.f.U(), str);
        if (!listB.isEmpty()) {
            str2 = h;
            strA = k.a(str.substring(((Integer) listB.get(0)).intValue()), 0);
        } else {
            str2 = i;
            strA = str;
        }
        if (strA != null) {
            List listB2 = k.b(com.safedk.android.utils.f.T(), strA);
            if (listB2.size() >= i2) {
                for (int i3 = 0; i3 < i2; i3++) {
                    String strA2 = k.a(strA, ((Integer) listB2.get(i3)).intValue());
                    list2.add(k.a(com.safedk.android.utils.f.R(), strA2, 1));
                    list3.add(k.a(com.safedk.android.utils.f.Q(), strA2, 1));
                    list4.add(k.a(com.safedk.android.utils.f.P(), strA2, 1));
                    list.add(k.a(Pattern.compile(k.a(com.safedk.android.utils.f.S(), strA2, 1) + P), str, 1));
                    list5.add(k.a(Pattern.compile(k.a(com.safedk.android.utils.f.O(), strA2, 1) + P), str, 1));
                }
                return str2;
            }
        }
        List listB3 = k.b(com.safedk.android.utils.f.O(), str, 1);
        if (listB3.size() >= i2) {
            for (int i4 = 0; i4 < i2; i4++) {
                list5.add(k.a(Pattern.compile(((String) listB3.get(i4)) + P), str, 1));
            }
            return j;
        }
        return "";
    }

    private void a(List<com.safedk.android.analytics.brandsafety.creatives.f.a> list, List<String> list2, List<String> list3, List<String> list4, StringBuilder sb) {
        int i2 = 0;
        while (true) {
            int i3 = i2;
            if (i3 < list.size()) {
                com.safedk.android.analytics.brandsafety.creatives.f.a aVar = list.get(i3);
                list4.add(i3, aVar.b());
                if (aVar.b() != null) {
                    sb.append("dv&");
                }
                if (aVar.a() != null) {
                    if (i3 >= list3.size()) {
                        list3.add(i3, aVar.a());
                    } else {
                        list3.set(i3, aVar.a());
                    }
                    sb.append("dc&");
                }
                sb.append("&c=" + aVar.a() + "&");
                if (aVar.c() != null) {
                    if (i3 >= list2.size()) {
                        list2.add(i3, aVar.c());
                    } else {
                        list2.set(i3, aVar.c());
                    }
                    Logger.d(l, "generate info, Using ad id from vast: " + aVar.c());
                    sb.append("debugi&");
                }
                sb.append("&i=" + aVar.c() + "&");
                i2 = i3 + 1;
            } else {
                return;
            }
        }
    }

    private String r(String str) {
        String strGroup;
        Matcher matcher = com.safedk.android.utils.f.Y().matcher(str);
        if (!matcher.find() || (strGroup = matcher.group(2)) == null || strGroup.length() > 20) {
            return null;
        }
        return strGroup;
    }

    private String a(String str, List<String> list, String str2, StringBuilder sb) {
        String strReplaceAll;
        String strReplaceAll2 = str.replaceAll("<script\\b[^>]*>[\\s\\S]*?<\\/script\\b[^>]*>", "");
        k.b(l, "generate info, sanitized html is: " + strReplaceAll2);
        Matcher matcher = com.safedk.android.utils.f.ad().matcher(strReplaceAll2);
        while (matcher.find()) {
            if (matcher.groupCount() > 1 && (strReplaceAll = matcher.group(2).replace("<br>", " ").replaceAll("<[^>]*>", "")) != null && strReplaceAll.length() > 0) {
                Logger.d(l, "generate info, found ad text: " + strReplaceAll + ", decoded: " + k.k(strReplaceAll));
                list.add(k.k(strReplaceAll));
            }
            str2 = "text";
            sb.append("text");
            sb.append("&");
            if (k.d(com.safedk.android.utils.f.aa(), str)) {
                str2 = U;
                sb.append(U);
                sb.append("&");
            }
        }
        return str2;
    }

    private String b(String str, List<String> list, String str2, StringBuilder sb) {
        Matcher matcher = com.safedk.android.utils.f.ac().matcher(str);
        if (matcher.find()) {
            try {
                JSONArray jSONArray = new JSONObject(k.k(matcher.group(1))).getJSONArray(L);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    String string = jSONArray.getJSONObject(i2).getString(K);
                    Logger.d(l, "generate info, found ad survey text: " + string);
                    list.add(string);
                }
                return "survey";
            } catch (Throwable th) {
                Logger.d(l, "generate info, error parsing ad survey text: " + th.getMessage());
                return "survey";
            } finally {
                sb.append("survey");
                sb.append("&");
            }
        }
        return str2;
    }

    private void b(String str, List<String> list) {
        String strReplaceAll;
        String strReplaceAll2 = str.replaceAll("<script\\b[^>]*>[\\s\\S]*?<\\/script\\b[^>]*>", "");
        k.b(l, "generate info, sanitized  html is: " + strReplaceAll2);
        Matcher matcher = com.safedk.android.utils.f.ad().matcher(strReplaceAll2);
        while (matcher.find()) {
            if (matcher.groupCount() > 1 && (strReplaceAll = matcher.group(2).replace("<br>", " ").replaceAll("<[^>]*>", "")) != null && strReplaceAll.length() > 0) {
                Logger.d(l, "generate info, found ad text: " + strReplaceAll + ", decoded: " + k.k(strReplaceAll));
                list.add(k.k(strReplaceAll));
            }
        }
    }

    private boolean s(String str) {
        Logger.d(l, "isMraidAd started ");
        for (String str2 : au) {
            if (!str.contains(str2)) {
                return false;
            }
            Logger.d(l, "isMraidAd ad html contains the string " + str2);
        }
        Logger.d(l, "isMraidAd ad is an mraid ad");
        return true;
    }

    public void e() {
        Logger.d(l, "get SDK version - checking version for Admob " + this.t);
        if (this.t == null) {
            this.t = SdksMapping.getSdkVersionByPackage("com.google.ads");
            Logger.d(l, "get SDK version - version is " + this.t);
        }
    }

    private CreativeInfo b(String str, CreativeInfo creativeInfo) {
        if (BrandSafetyUtils.AdType.a == creativeInfo.K()) {
            Logger.d(l, "handle scar-admob-video ad started, click string: " + str + ", CI: " + creativeInfo);
            if (SafeDK.getInstance().y().i("com.unity3d.ads")) {
                AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h("com.unity3d.ads");
                if (adNetworkDiscoveryH != null) {
                    CreativeInfo creativeInfoA = adNetworkDiscoveryH.a(str);
                    if (creativeInfoA != null) {
                        k.b(l, "handle scar-admob-video ad, found origin SDK: " + creativeInfoA.Q() + ", actual SDK: " + creativeInfo.Q());
                        creativeInfoA.a(creativeInfo);
                        return creativeInfoA;
                    }
                    Logger.d(l, "handle scar-admob-video ad - no CI matched, actual SDK: " + creativeInfo.Q());
                    return creativeInfo;
                }
                Logger.d(l, "handle scar-admob-video ad - no UnityAdsDiscovery found");
                return creativeInfo;
            }
            if (!SafeDK.getInstance().y().i("com.google.ads")) {
                Logger.d(l, "handle scar-admob-video ad - no interstitial info found for package name: com.google.ads");
                return creativeInfo;
            }
            return creativeInfo;
        }
        return creativeInfo;
    }

    private String t(String str) {
        List listB = k.b(com.safedk.android.utils.f.N(), str, 3);
        if (listB != null) {
            Iterator it = listB.iterator();
            if (it.hasNext()) {
                String str2 = (String) it.next();
                Logger.d(l, "findPublisherAppIconUrl match  : " + str2);
                return str2;
            }
        }
        return null;
    }

    public String g(String str, String str2) {
        MatchResult matchResult;
        if (str.contains(str2)) {
            Iterator it = k.c(Pattern.compile("<div|class=(?:\\\"|')" + str2 + "(?:\\\"|')|</div>"), str).iterator();
            int i2 = 0;
            boolean z2 = false;
            MatchResult matchResult2 = null;
            while (true) {
                if (!it.hasNext()) {
                    matchResult = null;
                    break;
                }
                matchResult = (MatchResult) it.next();
                if (z2) {
                    if (matchResult.group().equals("<div")) {
                        i2++;
                    } else if (matchResult.group().equals("</div>")) {
                        i2--;
                    }
                    if (i2 == 0) {
                        break;
                    }
                }
                if (matchResult.group().contains(str2)) {
                    z2 = true;
                    i2++;
                } else {
                    matchResult = matchResult2;
                }
                matchResult2 = matchResult;
            }
            if (matchResult2 != null && matchResult != null) {
                String strSubstring = str.substring((matchResult2.start() - "<div".length()) - 1, matchResult.end());
                Logger.d(l, "find app icon url  remove element by className removing this matched string : " + strSubstring);
                return str.replace(strSubstring, "");
            }
            return str;
        }
        return str;
    }

    protected List<CreativeInfo> b(String str, String str2, Map<String, List<String>> map, c.a aVar) throws JSONException {
        return null;
    }

    protected String a(String str, CreativeInfo creativeInfo) {
        return null;
    }

    protected boolean k(String str) {
        return false;
    }

    protected boolean b(String str, Bundle bundle) {
        return false;
    }

    public com.safedk.android.analytics.brandsafety.creatives.f.a a(String str, List<String> list) {
        Logger.d(l, "getVastInfoRecursive started");
        com.safedk.android.analytics.brandsafety.creatives.f.a aVarB = com.safedk.android.analytics.brandsafety.creatives.f.b(str, true, "com.google.ads");
        if (aVarB == null) {
            return null;
        }
        String strC = aVarB.c();
        String strD = aVarB.d();
        List listI = aVarB.i();
        List listO = aVarB.o();
        List listN = aVarB.n();
        List listP = aVarB.p();
        List listQ = aVarB.q();
        Logger.d(l, "get vast info - saved ad ID: " + strC + ", ad system: " + strD + " and impression urls: " + listI);
        k.b(l, "get vast info - " + aVarB);
        while (aVarB != null && aVarB.e() != null) {
            Logger.d(l, "get vast info - fetching vast ad uri: " + aVarB.e());
            list.add(aVarB.e());
            String strU = u(aVarB.e());
            k.b(l, "get vast info -  ad tag uri content=" + strU);
            if (!TextUtils.isEmpty(strU)) {
                aVarB = com.safedk.android.analytics.brandsafety.creatives.f.b(strU, true, "com.google.ads");
                k.b(l, "get vast info recursive: " + aVarB);
            } else {
                Logger.d(l, "get vast info -  ad tag uri content is empty");
                break;
            }
        }
        if (aVarB != null) {
            if (aVarB.c().equals(strC)) {
                aVarB.a(strC);
                Logger.d(l, "get vast info - saved adId from outer vast: " + strC);
            }
            if (aVarB.d().equals(strD)) {
                aVarB.b(strD);
                Logger.d(l, "get vast info - saved adSystem from outer vast: " + strD);
            }
            if (listI != null) {
                aVarB.a(listI);
                Logger.d(l, "get vast info - saved impressionUrls from outer vast: " + listI);
            }
            if (listO != null) {
                aVarB.c(listO);
                Logger.d(l, "get vast info - saved videoTrackingEventUrls from outer vast: " + listO);
            }
            if (listN != null) {
                aVarB.b(listN);
                Logger.d(l, "get vast info - saved videoCompletedUrls from outer vast: " + listN);
            }
            if (listP != null) {
                aVarB.d(listP);
                Logger.d(l, "get vast info - saved clickTrackingUrls from outer vast: " + listP);
            }
            if (listQ != null) {
                aVarB.e(listQ);
                Logger.d(l, "get vast info - saved companionClickTrackingUrls from outer vast: " + listQ);
                return aVarB;
            }
            return aVarB;
        }
        return aVarB;
    }

    private String u(String str) {
        InputStream inputStreamOpenStream = null;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            Logger.d(l, "downloadUrl fetching " + str);
            inputStreamOpenStream = new URL(str).openStream();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenStream));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                stringBuffer.append(line);
            }
            inputStreamOpenStream.close();
        } catch (Throwable th) {
            try {
                Logger.d(l, "Exception in downloadUrl : " + th.getMessage(), th);
                if (inputStreamOpenStream != null) {
                    inputStreamOpenStream.close();
                }
            } catch (Throwable th2) {
                Logger.d(l, "Exception in downloadUrl inner : " + th.getMessage(), th);
            }
        }
        return stringBuffer.toString();
    }

    private void a(String str, int i2, List<String> list) {
        int iIndexOf = str.indexOf(61);
        if (iIndexOf != -1) {
            int iIndexOf2 = str.indexOf(38, iIndexOf);
            if (iIndexOf2 == -1) {
                iIndexOf2 = str.length();
            }
            String strSubstring = str.substring(iIndexOf + 1, iIndexOf2);
            Logger.d(l, "extract click url index: " + i2 + ", landing page package id: " + strSubstring);
            list.add(i2, i.c(strSubstring));
        }
    }

    private List<String> v(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            List listA = com.safedk.android.analytics.brandsafety.creatives.d.a(com.safedk.android.utils.f.ag(), str, 1, 2, false);
            Logger.d(l, "extractClickUrls values : " + listA + ", rawValue = " + str);
            for (int i2 = 0; i2 < listA.size(); i2 += 2) {
                int i3 = Integer.parseInt((String) listA.get(i2));
                String lowerCase = URLDecoder.decode((String) listA.get(i2 + 1), "UTF-8").toLowerCase();
                Logger.d(l, "extract click url index: " + i3 + ", landing page: " + lowerCase);
                if (lowerCase.startsWith(B) || lowerCase.startsWith(D)) {
                    arrayList.add(i3, lowerCase);
                } else if (lowerCase.startsWith(C)) {
                    arrayList.add(i3, lowerCase);
                    a(lowerCase, i3, arrayList);
                    Logger.d(l, "extractClickUrls: adding intent link with landing page: " + lowerCase);
                }
            }
        } catch (UnsupportedEncodingException e2) {
            Logger.e(l, e2.getMessage());
        }
        return arrayList;
    }

    private List<String> w(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            k.b(l, "extract destination click url started rawValue = " + str);
            List listA = com.safedk.android.analytics.brandsafety.creatives.d.a(com.safedk.android.utils.f.ah(), str, 1, false);
            Logger.d(l, "extract destination click url values : " + listA + ", rawValue = " + str);
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                String strM = k.m((String) it.next());
                Logger.d(l, "extract destination click url destination url : " + strM);
                if (strM.startsWith(B) || strM.startsWith(D) || strM.startsWith(C)) {
                    arrayList.add(strM);
                    Logger.d(l, "extract destination click url : adding destination url : " + strM);
                }
            }
        } catch (Throwable th) {
            Logger.e(l, "Exception in extract destination click url : " + th.getMessage(), th);
        }
        return arrayList;
    }

    public static List<String> a(String str, boolean z2) {
        List listA;
        ArrayList arrayList = new ArrayList();
        if (z2) {
            listA = com.safedk.android.analytics.brandsafety.creatives.d.a(com.safedk.android.utils.f.af(), str, 1, 2, false);
        } else {
            listA = com.safedk.android.analytics.brandsafety.creatives.d.a(com.safedk.android.utils.f.ae(), str, 1, 2, false);
        }
        Logger.d(l, "extract creative ids - the values are: " + Arrays.toString(listA.toArray()));
        for (int i2 = 0; i2 < listA.size(); i2 += 2) {
            int i3 = Integer.parseInt((String) listA.get(i2));
            String str2 = (String) listA.get(i2 + 1);
            if (!arrayList.contains(str2)) {
                arrayList.add(i3, str2);
            }
        }
        Logger.d(l, "extract creative ids - creativeIds are: " + Arrays.toString(arrayList.toArray()));
        return arrayList;
    }

    public static List<String> l(String str) {
        int i2 = 0;
        ArrayList arrayList = new ArrayList();
        List listA = com.safedk.android.analytics.brandsafety.creatives.d.a(com.safedk.android.utils.f.Z(), str, 1, 2, false);
        while (true) {
            int i3 = i2;
            if (i3 < listA.size()) {
                int i4 = Integer.parseInt((String) listA.get(i3));
                String str2 = (String) listA.get(i3 + 1);
                if (!arrayList.contains(str2)) {
                    arrayList.add(i4, str2);
                }
                i2 = i3 + 2;
            } else {
                return arrayList;
            }
        }
    }

    private int x(String str) {
        int iMax = -1;
        Matcher matcher = com.safedk.android.utils.f.ai().matcher(str);
        while (matcher.find()) {
            iMax = Math.max(Integer.parseInt(matcher.group(1)), iMax);
        }
        return iMax + 1;
    }

    private void a(Object obj, List<String> list, List<Object> list2, Set<Object> set, final List<String> list3) {
        if (obj != null && !set.contains(obj)) {
            set.add(obj);
            Class<?> superclass = obj.getClass();
            ArrayList<Field> arrayList = new ArrayList();
            do {
                arrayList.addAll(Arrays.asList(superclass.getDeclaredFields()));
                superclass = superclass.getSuperclass();
            } while (superclass.getName().startsWith(w));
            for (Field field : arrayList) {
                field.setAccessible(true);
                try {
                    try {
                        final Object obj2 = field.get(obj);
                        if (obj2 != null) {
                            if (field.getType().getName().equals("interface") || obj2.getClass().getName().startsWith(w)) {
                                list.add(field.getName());
                                a(obj2, list, list2, set, list3);
                                list.remove(list.size() - 1);
                            } else if (field.getType().getName().equals(x)) {
                                list.add(field.getName());
                                Logger.d(l, "found prefetch info in path: " + list + ", object: " + obj2);
                                list2.add(obj2);
                                list.remove(list.size() - 1);
                            } else if (obj2.getClass().getName().startsWith("java.lang.String")) {
                                String str = (String) obj2;
                                if (!TextUtils.isEmpty(str)) {
                                    k.b(l, "iterating over field " + field.getName() + " (non empty value) , string info = " + str);
                                }
                                if (str != null && str.startsWith(E)) {
                                    list.add(field.getName());
                                    Logger.d(l, "found prefetch click url in path: " + list + ", object: " + obj2);
                                    try {
                                        list2.add(new JSONObject("{ \"clickUrl\" : \"" + str + "\" }"));
                                    } catch (JSONException e2) {
                                    }
                                    list.remove(list.size() - 1);
                                } else if (str != null && str.startsWith(H)) {
                                    list.add(field.getName());
                                    Logger.d(l, "found sdk version in path: " + list + ", object: " + obj2);
                                    String[] strArrSplit = str.split("\\.");
                                    if (strArrSplit.length > 1) {
                                        this.t = strArrSplit[1];
                                        if (this.t != null) {
                                            h("com.google.ads", this.t);
                                        }
                                    }
                                    list.remove(list.size() - 1);
                                }
                            } else if (field.getType().getName().equals(I)) {
                                list.add(field.getName());
                                Logger.d(l, "found resource url in path: " + list);
                                try {
                                    a(obj2, list3);
                                } catch (ConcurrentModificationException e3) {
                                    Logger.d(l, "Couldn't access LinkedHashMap field : " + e3.getMessage());
                                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.discoveries.b.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            try {
                                                b.this.a(obj2, (List<String>) list3);
                                            } catch (Throwable th) {
                                                Logger.d(b.l, "Couldn't access LinkedHashMap field (again!) : " + th.getMessage());
                                            }
                                        }
                                    }, 5L);
                                }
                                list.remove(list.size() - 1);
                            }
                        }
                    } catch (ConcurrentModificationException e4) {
                        Logger.e(l, "Error in extract ad info : " + e4.getMessage(), e4);
                    }
                } catch (IllegalAccessException e5) {
                    Logger.e(l, e5.getMessage());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Object obj, List<String> list) {
        String strY;
        Logger.d(l, "extractHashMapFieldResourceURLs started");
        for (Map.Entry entry : ((LinkedHashMap) obj).entrySet()) {
            if (entry != null && entry.getValue() != null && (strY = y(entry.getValue().toString())) != null) {
                Logger.d(l, "extractHashMapFieldResourceURLs resource url: " + strY);
                list.add(strY);
            }
        }
    }

    private String y(String str) {
        int iIndexOf;
        int iIndexOf2 = str.indexOf(34);
        if (iIndexOf2 <= -1 || (iIndexOf = str.indexOf(34, iIndexOf2 + 1)) <= -1) {
            return null;
        }
        return str.substring(iIndexOf2 + 1, iIndexOf);
    }

    public Set<String> c() {
        return new HashSet();
    }

    public String f() {
        return null;
    }

    public AdNetworkDiscovery.WebViewResourceMatchingMethod b() {
        return AdNetworkDiscovery.WebViewResourceMatchingMethod.c;
    }

    public boolean f(View view) {
        if (!view.getClass().getName().equals(N) && !view.getClass().getName().equals(O)) {
            return false;
        }
        Logger.d(l, "is ad view: " + view.getClass().getName() + " is an instance of " + view.getClass().getName());
        return true;
    }

    public long a(CreativeInfo creativeInfo) {
        return ((long) SafeDK.getInstance().E()) * 2;
    }

    private String z(String str) {
        Matcher matcher = com.safedk.android.utils.f.aO().matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }
}
