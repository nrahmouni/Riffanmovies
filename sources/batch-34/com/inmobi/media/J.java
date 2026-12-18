package com.inmobi.media;

import com.inmobi.ads.exceptions.VastException;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.RootConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class J {
    public static final String a = C0023h.class.getSimpleName();

    public static void a(C0023h c0023h, JSONObject jSONObject, String str, long j, f5 f5Var) {
        wh.p.g(c0023h, "ad");
        wh.p.g(jSONObject, "adJson");
        c0023h.a();
        long jOptLong = jSONObject.optLong("expiry", TimeUnit.MILLISECONDS.toSeconds(j));
        c0023h.a(jSONObject, str, jOptLong <= 0 ? -1L : TimeUnit.SECONDS.toMillis(jOptLong));
        if (wh.p.b("inmobiJson", c0023h.u())) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("pubContent");
                if (f5Var != null) {
                    String str2 = a;
                    wh.p.f(str2, "TAG");
                    String string = jSONObject2.toString();
                    wh.p.f(string, "toString(...)");
                    ((g5) f5Var).a(str2, string);
                }
                if (jSONObject2.isNull("rootContainer")) {
                    if (f5Var != null) {
                        String str3 = a;
                        wh.p.f(str3, "TAG");
                        ((g5) f5Var).b(str3, "Missing key (rootContainer) in the ad markup");
                        return;
                    }
                    return;
                }
                JSONObject jSONObject3 = jSONObject2.getJSONObject("rootContainer");
                JSONArray jSONArray = new JSONArray();
                wh.p.d(jSONObject3);
                Iterator it = b(jSONObject3, f5Var).iterator();
                while (it.hasNext()) {
                    a(jSONArray, (String) it.next(), (byte) 2);
                }
                Iterator it2 = a(jSONObject3, f5Var).iterator();
                while (it2.hasNext()) {
                    a(jSONArray, (String) it2.next(), (byte) 1);
                }
                boolean zD = d(jSONObject3, f5Var);
                c0023h.a(jSONArray);
                c0023h.a(zD);
            } catch (Exception e) {
                wh.p.f(a, "TAG");
                w5 w5Var = w5.a;
                w5.d.a(c5.a(e, "event"));
            }
        }
    }

    public static ArrayList b(JSONObject jSONObject, f5 f5Var) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
            wh.p.d(jSONArray);
            if (y2.a(jSONArray)) {
                return arrayList;
            }
            String string = jSONObject.getString("assetType");
            if (fi.y.B("image", string, true)) {
                if (!jSONObject.isNull("preload") && jSONObject.getBoolean("preload")) {
                    String string2 = jSONArray.getString(0);
                    wh.p.f(string2, "getString(...)");
                    arrayList.add(string2);
                }
            } else if (fi.y.B("container", string, true)) {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    wh.p.d(jSONObject2);
                    arrayList.addAll(b(jSONObject2, f5Var));
                }
            }
            return arrayList;
        } catch (JSONException e) {
            if (f5Var != null) {
                String str = a;
                StringBuilder sbA = j6.a(str, "TAG", "Error getting getImageAssetUrls (");
                sbA.append(e.getMessage());
                sbA.append(')');
                ((g5) f5Var).b(str, sbA.toString());
            }
        }
    }

    public static String c(JSONObject jSONObject, f5 f5Var) {
        String string;
        String strC;
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
            wh.p.d(jSONArray);
            if (y2.a(jSONArray)) {
                return RootConfig.DEFAULT_URL;
            }
            String string2 = jSONObject.getString("assetType");
            if (!fi.y.B("video", string2, true)) {
                if (fi.y.B("container", string2, true)) {
                    int length = jSONArray.length();
                    strC = RootConfig.DEFAULT_URL;
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        wh.p.d(jSONObject2);
                        strC = c(jSONObject2, f5Var);
                        int length2 = strC.length() - 1;
                        int i2 = 0;
                        boolean z = false;
                        while (i2 <= length2) {
                            boolean z2 = wh.p.i(strC.charAt(!z ? i2 : length2), 32) <= 0;
                            if (z) {
                                if (!z2) {
                                    break;
                                }
                                length2--;
                            } else if (z2) {
                                i2++;
                            } else {
                                z = true;
                            }
                        }
                        if (strC.subSequence(i2, length2 + 1).toString().length() > 0) {
                            break;
                        }
                    }
                } else {
                    string = RootConfig.DEFAULT_URL;
                }
                wh.p.d(strC);
                return strC;
            }
            string = jSONArray.getString(0);
            strC = string;
            wh.p.d(strC);
            return strC;
        } catch (JSONException e) {
            if (f5Var != null) {
                String str = a;
                StringBuilder sbA = j6.a(str, "TAG", "Error getting VAST video XML (");
                sbA.append(e.getMessage());
                sbA.append(')');
                ((g5) f5Var).b(str, sbA.toString());
            }
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
            return RootConfig.DEFAULT_URL;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0083 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.inmobi.media.f5] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class c5g5rj.w888ba$agw53h
    	at c5g5rj.w888ba.v3uzmn(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:17)
    	at usa6cy.vk34n7.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
    	at rk6g8a.aq9rv5.ur5k65(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
    	at hxx7mf.aq9rv5.apply(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:32)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0083 -> B:27:0x0084). Please report as a decompilation issue!!! */
    public static boolean d(JSONObject jSONObject, f5 f5Var) {
        boolean zD = true;
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
            wh.p.d(jSONArray);
            if (y2.a(jSONArray)) {
                return false;
            }
            String string = jSONObject.getString("assetType");
            if (fi.y.B(com.ironsource.a9.h.K, string, true)) {
                f5Var = f5Var;
                if (!jSONObject.isNull("preload")) {
                    f5Var = f5Var;
                    if (!jSONObject.getBoolean("preload")) {
                        zD = false;
                        break;
                    }
                    break;
                }
                zD = false;
                break;
            }
            f5Var = f5Var;
            if (!fi.y.B("container", string, true)) {
                zD = false;
                break;
            }
            int length = jSONArray.length();
            zD = false;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                wh.p.d(jSONObject2);
                zD = d(jSONObject2, f5Var);
                if (zD) {
                    break;
                }
            }
            return zD;
        } catch (JSONException e) {
            if (f5Var != 0) {
                String str = a;
                StringBuilder sbA = j6.a(str, "TAG", "Error getting preload webview flag (");
                sbA.append(e.getMessage());
                sbA.append(')');
                ((g5) f5Var).b(str, sbA.toString());
            }
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
            f5Var = d2Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f1 */
    /* JADX WARN: Code duplicated, block: B:102:0x01fb */
    /* JADX WARN: Code duplicated, block: B:110:0x022a */
    /* JADX WARN: Code duplicated, block: B:116:0x0247 */
    /* JADX WARN: Code duplicated, block: B:118:0x0251 */
    /* JADX WARN: Code duplicated, block: B:126:0x027f */
    /* JADX WARN: Code duplicated, block: B:175:0x01db */
    /* JADX WARN: Code duplicated, block: B:177:0x01cd */
    /* JADX WARN: Code duplicated, block: B:181:0x020d */
    /* JADX WARN: Code duplicated, block: B:183:0x0232 */
    /* JADX WARN: Code duplicated, block: B:185:0x0224 */
    /* JADX WARN: Code duplicated, block: B:189:0x0263 */
    /* JADX WARN: Code duplicated, block: B:191:0x0287 */
    /* JADX WARN: Code duplicated, block: B:193:0x0279 */
    /* JADX WARN: Code duplicated, block: B:90:0x01b0 */
    /* JADX WARN: Code duplicated, block: B:94:0x01d3 */
    public static final C0023h a(C0023h c0023h, AdConfig adConfig, f5 f5Var) throws VastException, JSONException {
        JSONException e;
        jd jdVar;
        ArrayList<String> arrayList;
        ArrayList<String> arrayList2;
        String strB;
        JSONArray jSONArray;
        int length;
        int i;
        JSONArray jSONArray2;
        int length2;
        int i2;
        int i3;
        wh.p.g(c0023h, "ad");
        wh.p.g(adConfig, "adConfig");
        if (!wh.p.b("inmobiJson", c0023h.u())) {
            return c0023h;
        }
        JSONObject jSONObject = new JSONObject(c0023h.x());
        JSONObject jSONObject2 = jSONObject.getJSONObject("rootContainer");
        wh.p.d(jSONObject2);
        String strC = c(jSONObject2, f5Var);
        int length3 = strC.length() - 1;
        int i4 = 0;
        boolean z = false;
        while (i4 <= length3) {
            boolean z2 = wh.p.i(strC.charAt(!z ? i4 : length3), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length3--;
            } else if (z2) {
                i4++;
            } else {
                z = true;
            }
        }
        if (strC.subSequence(i4, length3 + 1).toString().length() == 0) {
            if (f5Var != null) {
                String str = a;
                wh.p.f(str, "TAG");
                ((g5) f5Var).b(str, "Missing VAST video XML in the ad markup");
            }
            return c0023h;
        }
        jd jdVarA = new ed(adConfig.getVastVideo(), f5Var).a(strC);
        JSONArray jSONArrayK = c0023h.k();
        if (jdVarA.l != 0) {
            if (f5Var != null) {
                String str2 = a;
                wh.p.f(str2, "TAG");
                ((g5) f5Var).b(str2, "Processing VAST XML to build a video descriptor failed");
            }
            throw new VastException(jdVarA.l);
        }
        String strB2 = jdVarA.b();
        if (strB2 != null && strB2.length() != 0) {
            if (jSONArrayK != null) {
                a(jSONArrayK, strB2, (byte) 0);
            }
            AdConfig.VastVideoConfig vastVideo = adConfig.getVastVideo();
            ArrayList<String> arrayList3 = new ArrayList();
            try {
                JSONArray jSONArray3 = jSONObject.getJSONArray("pages");
                int length4 = jSONArray3.length();
                int i5 = 0;
                while (i5 < length4) {
                    if (jSONArray3.getJSONObject(i5).isNull("rootContainer")) {
                        jdVar = jdVarA;
                        i3 = length4;
                        jSONArray3 = jSONArray3;
                    } else {
                        JSONObject jSONObject3 = jSONArray3.getJSONObject(i5).getJSONObject("rootContainer");
                        wh.p.f(jSONObject3, "getJSONObject(...)");
                        String strC2 = c(jSONObject3, f5Var);
                        i3 = length4;
                        int length5 = strC2.length() - 1;
                        int i6 = 0;
                        boolean z3 = false;
                        while (true) {
                            try {
                                if (i6 > length5) {
                                    jdVar = jdVarA;
                                    break;
                                }
                                jdVar = jdVarA;
                                boolean z4 = wh.p.i(strC2.charAt(!z3 ? i6 : length5), 32) <= 0;
                                if (z3) {
                                    if (!z4) {
                                        break;
                                    }
                                    length5--;
                                } else if (z4) {
                                    i6++;
                                } else {
                                    z3 = true;
                                }
                            } catch (JSONException e2) {
                                e = e2;
                                if (f5Var != null) {
                                    String str3 = a;
                                    wh.p.f(str3, "TAG");
                                    ((g5) f5Var).a(str3, "JSONException in getPagesVideo", e);
                                }
                                if (f5Var != null) {
                                    String str4 = a;
                                    StringBuilder sbA = j6.a(str4, "TAG", "Media size for pages ");
                                    sbA.append(arrayList3.size());
                                    ((g5) f5Var).a(str4, sbA.toString());
                                }
                                for (String str5 : arrayList3) {
                                    if (jSONArrayK != null) {
                                        a(jSONArrayK, str5, (byte) 0);
                                    }
                                }
                                arrayList = new ArrayList();
                                try {
                                    jSONArray2 = jSONObject.getJSONArray("pages");
                                    length2 = jSONArray2.length();
                                    for (i2 = 0; i2 < length2; i2++) {
                                        if (!jSONArray2.getJSONObject(i2).isNull("rootContainer")) {
                                            JSONObject jSONObject4 = jSONArray2.getJSONObject(i2).getJSONObject("rootContainer");
                                            wh.p.f(jSONObject4, "getJSONObject(...)");
                                            arrayList.addAll(b(jSONObject4, f5Var));
                                        }
                                    }
                                } catch (JSONException e3) {
                                    if (f5Var != null) {
                                        String str6 = a;
                                        wh.p.f(str6, "TAG");
                                        ((g5) f5Var).a(str6, "JSONException in getPagesImage", e3);
                                    }
                                }
                                for (String str7 : arrayList) {
                                    if (jSONArrayK != null) {
                                        a(jSONArrayK, str7, (byte) 2);
                                    }
                                }
                                arrayList2 = new ArrayList();
                                try {
                                    jSONArray = jSONObject.getJSONArray("pages");
                                    length = jSONArray.length();
                                    for (i = 0; i < length; i++) {
                                        if (!jSONArray.getJSONObject(i).isNull("rootContainer")) {
                                            JSONObject jSONObject5 = jSONArray.getJSONObject(i).getJSONObject("rootContainer");
                                            wh.p.f(jSONObject5, "getJSONObject(...)");
                                            arrayList2.addAll(a(jSONObject5, f5Var));
                                        }
                                    }
                                } catch (JSONException e4) {
                                    if (f5Var != null) {
                                        String str8 = a;
                                        wh.p.f(str8, "TAG");
                                        ((g5) f5Var).a(str8, "JSONException in getPagesGif", e4);
                                    }
                                }
                                for (String str9 : arrayList2) {
                                    if (jSONArrayK != null) {
                                        a(jSONArrayK, str9, (byte) 1);
                                    }
                                }
                                strB = jdVar.b();
                                jd jdVar2 = jdVar;
                                String str10 = jdVar2.g;
                                if (strB != null) {
                                }
                                return null;
                            }
                        }
                        if (strC2.subSequence(i6, length5 + 1).toString().length() != 0) {
                            jd jdVarA2 = new ed(vastVideo, f5Var).a(strC2);
                            if (jdVarA2.l == 0) {
                                String strB3 = jdVarA2.b();
                                if (strB3 != null && !arrayList3.isEmpty()) {
                                    arrayList3.add(strB3);
                                }
                            } else if (f5Var != null) {
                                String str11 = a;
                                wh.p.f(str11, "TAG");
                                ((g5) f5Var).b(str11, "No video present of error for video descriptor in pages array");
                            }
                        } else if (f5Var != null) {
                            String str12 = a;
                            wh.p.f(str12, "TAG");
                            ((g5) f5Var).b(str12, "Missing VAST video XML in the ad markup");
                        }
                    }
                    i5++;
                    length4 = i3;
                    jSONArray3 = jSONArray3;
                    jdVarA = jdVar;
                }
                jdVar = jdVarA;
            } catch (JSONException e5) {
                e = e5;
                jdVar = jdVarA;
            }
            if (f5Var != null) {
                String str13 = a;
                StringBuilder sbA2 = j6.a(str13, "TAG", "Media size for pages ");
                sbA2.append(arrayList3.size());
                ((g5) f5Var).a(str13, sbA2.toString());
            }
            while (r0.hasNext()) {
                if (jSONArrayK != null) {
                    a(jSONArrayK, str5, (byte) 0);
                }
            }
            arrayList = new ArrayList();
            try {
                jSONArray2 = jSONObject.getJSONArray("pages");
                length2 = jSONArray2.length();
                while (i2 < length2) {
                    if (!jSONArray2.getJSONObject(i2).isNull("rootContainer")) {
                        JSONObject jSONObject6 = jSONArray2.getJSONObject(i2).getJSONObject("rootContainer");
                        wh.p.f(jSONObject6, "getJSONObject(...)");
                        arrayList.addAll(b(jSONObject6, f5Var));
                    }
                }
            } catch (JSONException e6) {
                if (f5Var != null) {
                    String str14 = a;
                    wh.p.f(str14, "TAG");
                    ((g5) f5Var).a(str14, "JSONException in getPagesImage", e6);
                }
            }
            while (r0.hasNext()) {
                if (jSONArrayK != null) {
                    a(jSONArrayK, str7, (byte) 2);
                }
            }
            arrayList2 = new ArrayList();
            try {
                jSONArray = jSONObject.getJSONArray("pages");
                length = jSONArray.length();
                while (i < length) {
                    if (!jSONArray.getJSONObject(i).isNull("rootContainer")) {
                        JSONObject jSONObject7 = jSONArray.getJSONObject(i).getJSONObject("rootContainer");
                        wh.p.f(jSONObject7, "getJSONObject(...)");
                        arrayList2.addAll(a(jSONObject7, f5Var));
                    }
                }
            } catch (JSONException e7) {
                if (f5Var != null) {
                    String str15 = a;
                    wh.p.f(str15, "TAG");
                    ((g5) f5Var).a(str15, "JSONException in getPagesGif", e7);
                }
            }
            while (r0.hasNext()) {
                if (jSONArrayK != null) {
                    a(jSONArrayK, str9, (byte) 1);
                }
            }
            strB = jdVar.b();
            jd jdVar3 = jdVar;
            String str16 = jdVar3.g;
            if (strB != null || str16 == null) {
                return null;
            }
            return new w8(c0023h, jSONArrayK, strB, str16, jdVar3.k, jdVar3.h, jdVar3.i);
        }
        if (f5Var != null) {
            String str17 = a;
            wh.p.f(str17, "TAG");
            ((g5) f5Var).b(str17, "No Media URL to download.Returning..");
        }
        throw new VastException(401);
    }

    public static void a(JSONArray jSONArray, String str, byte b) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", (int) b);
        jSONObject.put(com.ironsource.a9.h.H, str);
        jSONArray.put(jSONObject);
    }

    public static ArrayList a(JSONObject jSONObject, f5 f5Var) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
            wh.p.d(jSONArray);
            if (y2.a(jSONArray)) {
                return arrayList;
            }
            String string = jSONObject.getString("assetType");
            if (fi.y.B("gif", string, true)) {
                String string2 = jSONArray.getString(0);
                wh.p.f(string2, "getString(...)");
                arrayList.add(string2);
            } else if (fi.y.B("container", string, true)) {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    wh.p.d(jSONObject2);
                    arrayList.addAll(a(jSONObject2, f5Var));
                }
            }
            return arrayList;
        } catch (JSONException e) {
            if (f5Var != null) {
                String str = a;
                StringBuilder sbA = j6.a(str, "TAG", "Error getting getGifAssetUrls (");
                sbA.append(e.getMessage());
                sbA.append(')');
                ((g5) f5Var).b(str, sbA.toString());
            }
        }
    }
}
