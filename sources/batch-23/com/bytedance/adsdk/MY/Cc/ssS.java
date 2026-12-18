package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
class ssS {
    public static com.bytedance.adsdk.MY.EO.MY.es IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        int i;
        ArrayList arrayList = new ArrayList();
        float fNextDouble = 0.0f;
        String strNextString = null;
        com.bytedance.adsdk.MY.EO.IlO.MY my = null;
        com.bytedance.adsdk.MY.EO.IlO.IlO ilOBc = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO = null;
        com.bytedance.adsdk.MY.EO.MY.es.IlO ilO = null;
        com.bytedance.adsdk.MY.EO.MY.es.MY my2 = null;
        boolean zNextBoolean = false;
        com.bytedance.adsdk.MY.EO.IlO.tV tVVar = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            int i2 = 1;
            switch (strNextName) {
                case "c":
                    ilOBc = tV.Bc(jsonReader, bc);
                    continue;
                    break;
                case "d":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        String strNextString2 = null;
                        com.bytedance.adsdk.MY.EO.IlO.MY myIlO2 = null;
                        while (jsonReader.hasNext()) {
                            String strNextName2 = jsonReader.nextName();
                            strNextName2.hashCode();
                            if (strNextName2.equals("n")) {
                                strNextString2 = jsonReader.nextString();
                            } else if (strNextName2.equals("v")) {
                                myIlO2 = tV.IlO(jsonReader, bc);
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        strNextString2.hashCode();
                        switch (strNextString2) {
                            case "d":
                            case "g":
                                i = 1;
                                bc.IlO(true);
                                arrayList.add(myIlO2);
                                i2 = i;
                                break;
                            case "o":
                                my = myIlO2;
                                i2 = 1;
                                break;
                            default:
                                i = 1;
                                i2 = i;
                                break;
                        }
                    }
                    int i3 = i2;
                    jsonReader.endArray();
                    if (arrayList.size() != i3) {
                        break;
                    } else {
                        arrayList.add(arrayList.get(0));
                    }
                    break;
                case "o":
                    tVVar = tV.MY(jsonReader, bc);
                    continue;
                    break;
                case "w":
                    myIlO = tV.IlO(jsonReader, bc);
                    continue;
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    continue;
                    break;
                case "lc":
                    ilO = com.bytedance.adsdk.MY.EO.MY.es.IlO.values()[jsonReader.nextInt() - 1];
                    continue;
                    break;
                case "lj":
                    my2 = com.bytedance.adsdk.MY.EO.MY.es.MY.values()[jsonReader.nextInt() - 1];
                    continue;
                    break;
                case "ml":
                    fNextDouble = (float) jsonReader.nextDouble();
                    continue;
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    continue;
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (tVVar == null) {
            tVVar = new com.bytedance.adsdk.MY.EO.IlO.tV(Collections.singletonList(new com.bytedance.adsdk.MY.Bc.IlO(100)));
        }
        return new com.bytedance.adsdk.MY.EO.MY.es(strNextString, my, arrayList, ilOBc, tVVar, myIlO, ilO, my2, fNextDouble, zNextBoolean);
    }
}
