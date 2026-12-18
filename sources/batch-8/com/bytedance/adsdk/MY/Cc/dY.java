package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class dY {
    public static com.bytedance.adsdk.MY.EO.MY.EV IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        boolean zNextBoolean = false;
        String strNextString = null;
        com.bytedance.adsdk.MY.EO.IlO.hp hpVarMY = null;
        com.bytedance.adsdk.MY.EO.IlO.vCE vceEO = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "p":
                    hpVarMY = IlO.MY(jsonReader, bc);
                    break;
                case "r":
                    myIlO = tV.IlO(jsonReader, bc);
                    break;
                case "s":
                    vceEO = tV.EO(jsonReader, bc);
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
        return new com.bytedance.adsdk.MY.EO.MY.EV(strNextString, hpVarMY, vceEO, myIlO, zNextBoolean);
    }
}
