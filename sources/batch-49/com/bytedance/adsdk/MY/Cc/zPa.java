package com.bytedance.adsdk.MY.Cc;

import android.graphics.Path;
import android.util.JsonReader;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
class zPa {
    public static com.bytedance.adsdk.MY.EO.MY.Cc IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        com.bytedance.adsdk.MY.EO.IlO.tV tVVarMY = null;
        Path.FillType fillType = Path.FillType.WINDING;
        boolean zNextBoolean = false;
        String strNextString = null;
        com.bytedance.adsdk.MY.EO.MY.Bc bc2 = null;
        com.bytedance.adsdk.MY.EO.IlO.EO eoIlO = null;
        com.bytedance.adsdk.MY.EO.IlO.vCE vceEO = null;
        com.bytedance.adsdk.MY.EO.IlO.vCE vceEO2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            int iNextInt = -1;
            switch (strNextName) {
                case "e":
                    vceEO2 = tV.EO(jsonReader, bc);
                    break;
                case "g":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.hashCode();
                        if (strNextName2.equals("k")) {
                            eoIlO = tV.IlO(jsonReader, bc, iNextInt);
                        } else if (strNextName2.equals("p")) {
                            iNextInt = jsonReader.nextInt();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    break;
                case "o":
                    tVVarMY = tV.MY(jsonReader, bc);
                    break;
                case "r":
                    fillType = jsonReader.nextInt() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case "s":
                    vceEO = tV.EO(jsonReader, bc);
                    break;
                case "t":
                    bc2 = jsonReader.nextInt() == 1 ? com.bytedance.adsdk.MY.EO.MY.Bc.IlO : com.bytedance.adsdk.MY.EO.MY.Bc.MY;
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.MY.EO.MY.Cc(strNextString, bc2, fillType, eoIlO, tVVarMY == null ? new com.bytedance.adsdk.MY.EO.IlO.tV(Collections.singletonList(new com.bytedance.adsdk.MY.Bc.IlO(100))) : tVVarMY, vceEO, vceEO2, null, null, zNextBoolean);
    }
}
