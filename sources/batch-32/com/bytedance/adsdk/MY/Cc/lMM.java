package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
class lMM {
    public static com.bytedance.adsdk.MY.EO.MY.rp IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        boolean zNextBoolean = false;
        String strNextString = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO2 = null;
        com.bytedance.adsdk.MY.EO.IlO.rp rpVarIlO = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "c":
                    myIlO = tV.IlO(jsonReader, bc, false);
                    break;
                case "o":
                    myIlO2 = tV.IlO(jsonReader, bc, false);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "tr":
                    rpVarIlO = EO.IlO(jsonReader, bc);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.MY.EO.MY.rp(strNextString, myIlO, myIlO2, rpVarIlO, zNextBoolean);
    }
}
