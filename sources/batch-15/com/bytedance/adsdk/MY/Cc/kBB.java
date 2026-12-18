package com.bytedance.adsdk.MY.Cc;

import android.graphics.Rect;
import android.util.JsonReader;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.facebook.ads.NativeAdScrollView;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class kBB {
    public static com.bytedance.adsdk.MY.Bc IlO(JsonReader jsonReader) throws IOException {
        float f;
        byte b;
        float fIlO = com.bytedance.adsdk.MY.vCE.vCE.IlO();
        LongSparseArray longSparseArray = new LongSparseArray();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        SparseArray sparseArray = new SparseArray();
        com.bytedance.adsdk.MY.Bc.EO eo = new com.bytedance.adsdk.MY.Bc.EO();
        com.bytedance.adsdk.MY.Bc.IlO ilO = new com.bytedance.adsdk.MY.Bc.IlO();
        com.bytedance.adsdk.MY.Bc.MY my = new com.bytedance.adsdk.MY.Bc.MY();
        com.bytedance.adsdk.MY.Bc bc = new com.bytedance.adsdk.MY.Bc();
        jsonReader.beginObject();
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        String strNextString = null;
        int iNextInt = 0;
        float fNextDouble3 = 0.0f;
        int iNextInt2 = 0;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            byte b2 = -1;
            switch (strNextName.hashCode()) {
                case -1408207997:
                    f = fNextDouble3;
                    if (strNextName.equals("assets")) {
                        b2 = 0;
                    }
                    break;
                case -1109732030:
                    f = fNextDouble3;
                    if (strNextName.equals("layers")) {
                        b2 = 1;
                    }
                    break;
                case -865448777:
                    f = fNextDouble3;
                    if (strNextName.equals("globalEvent")) {
                        b2 = 2;
                    }
                    break;
                case FacebookMediationAdapter.ERROR_FACEBOOK_INITIALIZATION /* 104 */:
                    f = fNextDouble3;
                    if (strNextName.equals("h")) {
                        b = 3;
                        b2 = b;
                    }
                    break;
                case 118:
                    f = fNextDouble3;
                    if (strNextName.equals("v")) {
                        b = 4;
                        b2 = b;
                    }
                    break;
                case 119:
                    f = fNextDouble3;
                    if (strNextName.equals("w")) {
                        b = 5;
                        b2 = b;
                    }
                    break;
                case 3208:
                    f = fNextDouble3;
                    if (strNextName.equals("dl")) {
                        b = 6;
                        b2 = b;
                    }
                    break;
                case 3276:
                    f = fNextDouble3;
                    if (strNextName.equals("fr")) {
                        b = 7;
                        b2 = b;
                    }
                    break;
                case 3292:
                    f = fNextDouble3;
                    if (strNextName.equals("gc")) {
                        b = 8;
                        b2 = b;
                    }
                    break;
                case 3367:
                    f = fNextDouble3;
                    if (strNextName.equals("ip")) {
                        b = 9;
                        b2 = b;
                    }
                    break;
                case 3553:
                    f = fNextDouble3;
                    if (strNextName.equals("op")) {
                        b = 10;
                        b2 = b;
                    }
                    break;
                case 94623709:
                    f = fNextDouble3;
                    if (strNextName.equals("chars")) {
                        b = 11;
                        b2 = b;
                    }
                    break;
                case 97615364:
                    f = fNextDouble3;
                    if (strNextName.equals("fonts")) {
                        b = 12;
                        b2 = b;
                    }
                    break;
                case 110364485:
                    f = fNextDouble3;
                    if (strNextName.equals("timer")) {
                        b = 13;
                        b2 = b;
                    }
                    break;
                case 839250809:
                    f = fNextDouble3;
                    if (strNextName.equals("markers")) {
                        b = 14;
                        b2 = b;
                    }
                    break;
                default:
                    f = fNextDouble3;
                    break;
            }
            switch (b2) {
                case 0:
                    IlO(jsonReader, bc, map, map2);
                    break;
                case 1:
                    IlO(jsonReader, bc, arrayList, (LongSparseArray<com.bytedance.adsdk.MY.EO.EO.Cc>) longSparseArray);
                    break;
                case 2:
                    IlO(jsonReader, my);
                    break;
                case 3:
                    iNextInt = jsonReader.nextInt();
                    break;
                case 4:
                    String[] strArrSplit = jsonReader.nextString().split("\\.");
                    if (!com.bytedance.adsdk.MY.vCE.vCE.IlO(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        bc.IlO("Lottie only supports bodymovin >= 4.4.0");
                    }
                    break;
                case 5:
                    iNextInt2 = jsonReader.nextInt();
                    break;
                case 6:
                    strNextString = jsonReader.nextString();
                    break;
                case 7:
                    fNextDouble2 = (float) jsonReader.nextDouble();
                    break;
                case 8:
                    IlO(jsonReader, ilO);
                    break;
                case 9:
                    fNextDouble3 = (float) jsonReader.nextDouble();
                    continue;
                case NativeAdScrollView.DEFAULT_MAX_ADS /* 10 */:
                    fNextDouble = ((float) jsonReader.nextDouble()) - 0.01f;
                    break;
                case 11:
                    IlO(jsonReader, bc, sparseArray);
                    break;
                case 12:
                    IlO(jsonReader, map3);
                    break;
                case 13:
                    IlO(jsonReader, eo);
                    break;
                case 14:
                    IlO(jsonReader, arrayList2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
            fNextDouble3 = f;
        }
        jsonReader.endObject();
        bc.IlO(new Rect(0, 0, (int) (iNextInt2 * fIlO), (int) (iNextInt * fIlO)), fNextDouble3, fNextDouble, fNextDouble2, arrayList, longSparseArray, map, map2, sparseArray, map3, arrayList2, eo, strNextString, ilO, my);
        return bc;
    }

    private static void MY(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc.IlO ilO) {
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                byte b = -1;
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 3239) {
                    if (iHashCode != 3276) {
                        if (iHashCode == 107027 && strNextName.equals("lel")) {
                            b = 2;
                        }
                    } else if (strNextName.equals("fr")) {
                        b = 0;
                    }
                } else if (strNextName.equals("el")) {
                    b = 1;
                }
                if (b == 0) {
                    ilO.Cc = jsonReader.nextInt();
                } else if (b == 1) {
                    ilO.vCE = jsonReader.nextString();
                } else if (b != 2) {
                    jsonReader.skipValue();
                } else {
                    ilO.Bc = EO(jsonReader);
                }
            }
            jsonReader.endObject();
        } catch (IOException unused) {
        }
    }

    private static JSONArray EO(JsonReader jsonReader) {
        JSONArray jSONArray = new JSONArray();
        try {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                JSONObject jSONObject = new JSONObject();
                jSONArray.put(jSONObject);
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    byte b = -1;
                    int iHashCode = strNextName.hashCode();
                    if (iHashCode != 3324) {
                        if (iHashCode == 116753 && strNextName.equals("vid")) {
                            b = 0;
                        }
                    } else if (strNextName.equals("hd")) {
                        b = 1;
                    }
                    try {
                        if (b == 0) {
                            jSONObject.put("vid", jsonReader.nextString());
                        } else if (b != 1) {
                            jsonReader.skipValue();
                        } else {
                            jSONObject.put("hd", jsonReader.nextInt());
                        }
                    } catch (JSONException unused) {
                    }
                }
                jsonReader.endObject();
            }
            jsonReader.endArray();
        } catch (Exception unused2) {
        }
        return jSONArray;
    }

    private static List<com.bytedance.adsdk.MY.NV.IlO> tV(JsonReader jsonReader) {
        try {
            ArrayList arrayList = new ArrayList();
            while (jsonReader.hasNext()) {
                com.bytedance.adsdk.MY.NV.IlO ilO = new com.bytedance.adsdk.MY.NV.IlO();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    switch (jsonReader.nextName()) {
                        case "l":
                            ilO.IlO = jsonReader.nextInt();
                            break;
                        case "le":
                            ilO.MY = jsonReader.nextInt();
                            break;
                        case "s":
                            ilO.Cc = jsonReader.nextInt();
                            break;
                        case "c":
                            ilO.EO = jsonReader.nextString();
                            break;
                        case "f":
                            ilO.tV = jsonReader.nextString();
                            break;
                        case "bs":
                            ilO.vCE = jsonReader.nextInt();
                            break;
                        case "ali":
                            ilO.Bc = jsonReader.nextString();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                arrayList.add(ilO);
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    private static Map<String, Object> MY(JsonReader jsonReader) throws IOException {
        HashMap map = new HashMap();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("lel")) {
                map.put("lel", EO(jsonReader));
            } else if (!strNextName.equals("lottie_back")) {
                jsonReader.skipValue();
            } else {
                JSONObject jSONObject = new JSONObject();
                map.put("lottie_back", jSONObject);
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    strNextName2.hashCode();
                    if (!strNextName2.equals("hd")) {
                        jsonReader.skipValue();
                    } else {
                        try {
                            jSONObject.putOpt("hd", Integer.valueOf(jsonReader.nextInt()));
                            jSONObject.putOpt("vid", "lottie_back");
                        } catch (JSONException unused) {
                        }
                    }
                }
                jsonReader.endObject();
            }
        }
        jsonReader.endObject();
        Object objRemove = map.remove("lottie_back");
        if (objRemove instanceof JSONObject) {
            Object obj = map.get("lel");
            if (obj instanceof JSONArray) {
                ((JSONArray) obj).put(objRemove);
            } else {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(objRemove);
                map.put("lel", jSONArray);
            }
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0042 */
    private static void IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc.MY my) {
        byte b;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 3239) {
                    if (iHashCode != 107027) {
                        if (iHashCode == 3237004 && strNextName.equals("inel")) {
                            b = 0;
                        } else {
                            b = -1;
                        }
                    } else if (strNextName.equals("lel")) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                } else if (strNextName.equals("el")) {
                    b = 1;
                } else {
                    b = -1;
                }
                if (b == 0) {
                    my.MY = new int[][]{new int[]{-1, -1}};
                    jsonReader.beginArray();
                    if (jsonReader.hasNext()) {
                        jsonReader.beginArray();
                        for (int i = 0; i < 2; i++) {
                            if (jsonReader.hasNext()) {
                                my.MY[0][i] = jsonReader.nextInt();
                            }
                        }
                        jsonReader.endArray();
                    }
                    jsonReader.endArray();
                } else if (b == 1) {
                    my.IlO = jsonReader.nextString();
                } else if (b != 2) {
                    jsonReader.skipValue();
                } else {
                    my.EO = EO(jsonReader);
                }
            }
            jsonReader.endObject();
        } catch (Exception unused) {
        }
    }

    private static void IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc.IlO ilO) {
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                byte b = -1;
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 3139) {
                    if (iHashCode != 3232) {
                        if (iHashCode != 3571) {
                            if (iHashCode != 3666) {
                                if (iHashCode == 98713 && strNextName.equals("cpf")) {
                                    b = 4;
                                }
                            } else if (strNextName.equals("se")) {
                                b = 0;
                            }
                        } else if (strNextName.equals("pc")) {
                            b = 3;
                        }
                    } else if (strNextName.equals("ee")) {
                        b = 2;
                    }
                } else if (strNextName.equals("be")) {
                    b = 1;
                }
                if (b == 0) {
                    ilO.IlO = jsonReader.nextInt();
                } else if (b == 1) {
                    ilO.MY = MY(jsonReader);
                } else if (b == 2) {
                    ilO.EO = MY(jsonReader);
                } else if (b == 3) {
                    ilO.tV = jsonReader.nextInt();
                } else if (b != 4) {
                    jsonReader.skipValue();
                } else {
                    MY(jsonReader, ilO);
                }
            }
            jsonReader.endObject();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x007a */
    private static void IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc.EO eo) {
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                switch (jsonReader.nextName()) {
                    case "ke":
                        eo.IlO = jsonReader.nextInt();
                        break;
                    case "id":
                        eo.MY = jsonReader.nextString();
                        break;
                    case "tl":
                        eo.EO = jsonReader.nextString();
                        break;
                    case "at":
                        eo.tV = jsonReader.nextString();
                        break;
                    case "inel":
                        eo.Cc = new int[]{-1, -1};
                        jsonReader.beginArray();
                        for (int i = 0; i < 2; i++) {
                            if (jsonReader.hasNext()) {
                                eo.Cc[i] = jsonReader.nextInt();
                            }
                        }
                        jsonReader.endArray();
                        break;
                    case "el":
                        eo.vCE = jsonReader.nextString();
                        break;
                    case "lel":
                        eo.Bc = EO(jsonReader);
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
        } catch (Exception unused) {
        }
    }

    private static void IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc, List<com.bytedance.adsdk.MY.EO.EO.Cc> list, LongSparseArray<com.bytedance.adsdk.MY.EO.EO.Cc> longSparseArray) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            com.bytedance.adsdk.MY.EO.EO.Cc ccIlO = vAh.IlO(jsonReader, bc);
            ccIlO.EV();
            com.bytedance.adsdk.MY.EO.EO.Cc.IlO ilO = com.bytedance.adsdk.MY.EO.EO.Cc.IlO.IlO;
            list.add(ccIlO);
            longSparseArray.put(ccIlO.Cc(), ccIlO);
        }
        jsonReader.endArray();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0037 */
    private static void IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc, Map<String, List<com.bytedance.adsdk.MY.EO.EO.Cc>> map, Map<String, com.bytedance.adsdk.MY.NV> map2) throws IOException {
        byte b;
        byte b2;
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            ArrayList arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            jsonReader.beginObject();
            String strNextString = null;
            String strNextString2 = null;
            String strNextString3 = null;
            String strNextString4 = null;
            List<com.bytedance.adsdk.MY.NV.IlO> listTV = null;
            String strNextString5 = null;
            int[][] iArr = null;
            JSONArray jSONArrayEO = null;
            int iNextInt = 0;
            int iNextInt2 = 0;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.hashCode();
                switch (strNextName.hashCode()) {
                    case -1109732030:
                        if (strNextName.equals("layers")) {
                            b = 0;
                        } else {
                            b = -1;
                        }
                        break;
                    case FacebookMediationAdapter.ERROR_FACEBOOK_INITIALIZATION /* 104 */:
                        if (strNextName.equals("h")) {
                            b = 1;
                        } else {
                            b = -1;
                        }
                        break;
                    case 112:
                        if (strNextName.equals("p")) {
                            b = 2;
                        } else {
                            b = -1;
                        }
                        break;
                    case 117:
                        if (strNextName.equals("u")) {
                            b2 = 3;
                            b = b2;
                        } else {
                            b = -1;
                        }
                        break;
                    case 119:
                        if (strNextName.equals("w")) {
                            b2 = 4;
                            b = b2;
                        } else {
                            b = -1;
                        }
                        break;
                    case 3239:
                        if (strNextName.equals("el")) {
                            b2 = 5;
                            b = b2;
                        } else {
                            b = -1;
                        }
                        break;
                    case 3355:
                        if (strNextName.equals(FacebookMediationAdapter.KEY_ID)) {
                            b2 = 6;
                            b = b2;
                        } else {
                            b = -1;
                        }
                        break;
                    case 3695:
                        if (strNextName.equals("tc")) {
                            b2 = 7;
                            b = b2;
                        } else {
                            b = -1;
                        }
                        break;
                    case 107027:
                        if (strNextName.equals("lel")) {
                            b2 = 8;
                            b = b2;
                        } else {
                            b = -1;
                        }
                        break;
                    case 112793:
                        if (strNextName.equals("rel")) {
                            b2 = 9;
                            b = b2;
                        } else {
                            b = -1;
                        }
                        break;
                    case 3237004:
                        if (strNextName.equals("inel")) {
                            b2 = 10;
                            b = b2;
                        } else {
                            b = -1;
                        }
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            com.bytedance.adsdk.MY.EO.EO.Cc ccIlO = vAh.IlO(jsonReader, bc);
                            longSparseArray.put(ccIlO.Cc(), ccIlO);
                            arrayList.add(ccIlO);
                        }
                        jsonReader.endArray();
                        break;
                    case 1:
                        iNextInt2 = jsonReader.nextInt();
                        break;
                    case 2:
                        strNextString2 = jsonReader.nextString();
                        break;
                    case 3:
                        strNextString3 = jsonReader.nextString();
                        break;
                    case 4:
                        iNextInt = jsonReader.nextInt();
                        break;
                    case 5:
                        strNextString5 = jsonReader.nextString();
                        break;
                    case 6:
                        strNextString = jsonReader.nextString();
                        break;
                    case 7:
                        jsonReader.beginArray();
                        listTV = tV(jsonReader);
                        jsonReader.endArray();
                        break;
                    case 8:
                        jSONArrayEO = EO(jsonReader);
                        break;
                    case 9:
                        strNextString4 = jsonReader.nextString();
                        break;
                    case NativeAdScrollView.DEFAULT_MAX_ADS /* 10 */:
                        iArr = new int[][]{new int[]{-1, -1}};
                        jsonReader.beginArray();
                        if (jsonReader.hasNext()) {
                            jsonReader.beginArray();
                            for (int i = 0; i < 2; i++) {
                                if (jsonReader.hasNext()) {
                                    iArr[0][i] = jsonReader.nextInt();
                                }
                            }
                            jsonReader.endArray();
                        }
                        jsonReader.endArray();
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
            if (strNextString2 != null) {
                com.bytedance.adsdk.MY.NV nv = new com.bytedance.adsdk.MY.NV(iNextInt, iNextInt2, strNextString, strNextString2, strNextString3, strNextString4, listTV, strNextString5, iArr, jSONArrayEO);
                map2.put(nv.lEW(), nv);
            } else {
                map.put(strNextString, arrayList);
            }
        }
        jsonReader.endArray();
    }

    private static void IlO(JsonReader jsonReader, Map<String, com.bytedance.adsdk.MY.EO.EO> map) throws IOException {
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (!strNextName.equals("list")) {
                jsonReader.skipValue();
            } else {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    com.bytedance.adsdk.MY.EO.EO eoIlO = bWL.IlO(jsonReader);
                    map.put(eoIlO.MY(), eoIlO);
                }
                jsonReader.endArray();
            }
        }
        jsonReader.endObject();
    }

    private static void IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc, SparseArray<com.bytedance.adsdk.MY.EO.tV> sparseArray) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            com.bytedance.adsdk.MY.EO.tV tVVarIlO = hp.IlO(jsonReader, bc);
            sparseArray.put(tVVarIlO.hashCode(), tVVarIlO);
        }
        jsonReader.endArray();
    }

    private static void IlO(JsonReader jsonReader, List<com.bytedance.adsdk.MY.EO.vCE> list) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            String strNextString = null;
            jsonReader.beginObject();
            float fNextDouble = 0.0f;
            float fNextDouble2 = 0.0f;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "cm":
                        strNextString = jsonReader.nextString();
                        break;
                    case "dr":
                        fNextDouble2 = (float) jsonReader.nextDouble();
                        break;
                    case "tm":
                        fNextDouble = (float) jsonReader.nextDouble();
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
            list.add(new com.bytedance.adsdk.MY.EO.vCE(strNextString, fNextDouble, fNextDouble2));
        }
        jsonReader.endArray();
    }
}
