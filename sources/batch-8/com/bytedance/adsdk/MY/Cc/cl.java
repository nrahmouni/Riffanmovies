package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class cl {
    public static com.bytedance.adsdk.MY.EO.MY.vCE IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        com.bytedance.adsdk.MY.EO.MY.es.IlO ilO;
        com.bytedance.adsdk.MY.EO.MY.es.MY my;
        ArrayList arrayList = new ArrayList();
        float fNextDouble = 0.0f;
        String strNextString = null;
        com.bytedance.adsdk.MY.EO.MY.Bc bc2 = null;
        com.bytedance.adsdk.MY.EO.IlO.EO eoIlO = null;
        com.bytedance.adsdk.MY.EO.IlO.vCE vceEO = null;
        com.bytedance.adsdk.MY.EO.IlO.vCE vceEO2 = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO = null;
        com.bytedance.adsdk.MY.EO.MY.es.IlO ilO2 = null;
        com.bytedance.adsdk.MY.EO.MY.es.MY my2 = null;
        com.bytedance.adsdk.MY.EO.IlO.MY my3 = null;
        boolean zNextBoolean = false;
        com.bytedance.adsdk.MY.EO.IlO.tV tVVar = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            boolean z = zNextBoolean;
            com.bytedance.adsdk.MY.EO.IlO.MY my4 = my3;
            float f = fNextDouble;
            switch (strNextName) {
                case "d":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        com.bytedance.adsdk.MY.EO.IlO.MY myIlO2 = null;
                        String strNextString2 = null;
                        while (jsonReader.hasNext()) {
                            com.bytedance.adsdk.MY.EO.MY.es.MY my5 = my2;
                            String strNextName2 = jsonReader.nextName();
                            strNextName2.hashCode();
                            com.bytedance.adsdk.MY.EO.MY.es.IlO ilO3 = ilO2;
                            if (strNextName2.equals("n")) {
                                strNextString2 = jsonReader.nextString();
                            } else if (strNextName2.equals("v")) {
                                myIlO2 = tV.IlO(jsonReader, bc);
                            } else {
                                jsonReader.skipValue();
                            }
                            my2 = my5;
                            ilO2 = ilO3;
                        }
                        jsonReader.endObject();
                        if (strNextString2.equals("o")) {
                            my4 = myIlO2;
                        } else if (strNextString2.equals("d") || strNextString2.equals("g")) {
                            bc.IlO(true);
                            arrayList.add(myIlO2);
                        }
                    }
                    ilO = ilO2;
                    my = my2;
                    jsonReader.endArray();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                        my3 = my4;
                    } else {
                        my3 = my4;
                    }
                    my2 = my;
                    fNextDouble = f;
                    ilO2 = ilO;
                    break;
                case "e":
                    vceEO2 = tV.EO(jsonReader, bc);
                    zNextBoolean = z;
                    my3 = my4;
                    fNextDouble = f;
                    break;
                case "g":
                    jsonReader.beginObject();
                    int iNextInt = -1;
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.hashCode();
                        if (strNextName3.equals("k")) {
                            eoIlO = tV.IlO(jsonReader, bc, iNextInt);
                        } else if (strNextName3.equals("p")) {
                            iNextInt = jsonReader.nextInt();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    zNextBoolean = z;
                    my3 = my4;
                    fNextDouble = f;
                    break;
                case "o":
                    tVVar = tV.MY(jsonReader, bc);
                    zNextBoolean = z;
                    my3 = my4;
                    fNextDouble = f;
                    break;
                case "s":
                    vceEO = tV.EO(jsonReader, bc);
                    zNextBoolean = z;
                    my3 = my4;
                    fNextDouble = f;
                    break;
                case "t":
                    bc2 = jsonReader.nextInt() == 1 ? com.bytedance.adsdk.MY.EO.MY.Bc.IlO : com.bytedance.adsdk.MY.EO.MY.Bc.MY;
                    zNextBoolean = z;
                    my3 = my4;
                    fNextDouble = f;
                    break;
                case "w":
                    myIlO = tV.IlO(jsonReader, bc);
                    zNextBoolean = z;
                    my3 = my4;
                    fNextDouble = f;
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    my3 = my4;
                    fNextDouble = f;
                    break;
                case "lc":
                    ilO2 = com.bytedance.adsdk.MY.EO.MY.es.IlO.values()[jsonReader.nextInt() - 1];
                    zNextBoolean = z;
                    my3 = my4;
                    fNextDouble = f;
                    break;
                case "lj":
                    my2 = com.bytedance.adsdk.MY.EO.MY.es.MY.values()[jsonReader.nextInt() - 1];
                    zNextBoolean = z;
                    my3 = my4;
                    fNextDouble = f;
                    break;
                case "ml":
                    fNextDouble = (float) jsonReader.nextDouble();
                    zNextBoolean = z;
                    my3 = my4;
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    zNextBoolean = z;
                    my3 = my4;
                    fNextDouble = f;
                    break;
                default:
                    jsonReader.skipValue();
                    ilO = ilO2;
                    my = my2;
                    my3 = my4;
                    my2 = my;
                    fNextDouble = f;
                    ilO2 = ilO;
                    break;
            }
        }
        com.bytedance.adsdk.MY.EO.MY.es.IlO ilO4 = ilO2;
        com.bytedance.adsdk.MY.EO.MY.es.MY my6 = my2;
        float f2 = fNextDouble;
        com.bytedance.adsdk.MY.EO.IlO.MY my7 = my3;
        boolean z2 = zNextBoolean;
        if (tVVar == null) {
            tVVar = new com.bytedance.adsdk.MY.EO.IlO.tV(Collections.singletonList(new com.bytedance.adsdk.MY.Bc.IlO(100)));
        }
        return new com.bytedance.adsdk.MY.EO.MY.vCE(strNextString, bc2, eoIlO, tVVar, vceEO, vceEO2, myIlO, ilO4, my6, f2, arrayList, my7, z2);
    }
}
