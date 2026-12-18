package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class gQ {
    public static com.bytedance.adsdk.MY.EO.MY.xF IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        boolean zNextBoolean = false;
        String strNextString = null;
        com.bytedance.adsdk.MY.EO.MY.xF.IlO IlO = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO2 = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "e":
                    myIlO2 = tV.IlO(jsonReader, bc, false);
                    break;
                case "m":
                    IlO = com.bytedance.adsdk.MY.EO.MY.xF.IlO.IlO(jsonReader.nextInt());
                    break;
                case "o":
                    myIlO3 = tV.IlO(jsonReader, bc, false);
                    break;
                case "s":
                    myIlO = tV.IlO(jsonReader, bc, false);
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
        return new com.bytedance.adsdk.MY.EO.MY.xF(strNextString, IlO, myIlO, myIlO2, myIlO3, zNextBoolean);
    }
}
