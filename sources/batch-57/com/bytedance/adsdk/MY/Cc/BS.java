package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
class BS {
    public static com.bytedance.adsdk.MY.EO.MY.cl IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc2) throws IOException {
        String strNextString = null;
        com.bytedance.adsdk.MY.EO.IlO.lEW lewCc = null;
        int iNextInt = 0;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ks":
                    lewCc = tV.Cc(jsonReader, bc2);
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "ind":
                    iNextInt = jsonReader.nextInt();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.MY.EO.MY.cl(strNextString, iNextInt, lewCc, zNextBoolean);
    }
}
