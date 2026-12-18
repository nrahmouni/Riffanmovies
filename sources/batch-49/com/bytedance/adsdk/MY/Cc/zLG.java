package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
class zLG {
    public static com.bytedance.adsdk.MY.EO.MY.zPa IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strNextString = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "it":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        com.bytedance.adsdk.MY.EO.MY.EO eoIlO = lEW.IlO(jsonReader, bc);
                        if (eoIlO != null) {
                            arrayList.add(eoIlO);
                        }
                    }
                    jsonReader.endArray();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.MY.EO.MY.zPa(strNextString, arrayList, zNextBoolean);
    }
}
