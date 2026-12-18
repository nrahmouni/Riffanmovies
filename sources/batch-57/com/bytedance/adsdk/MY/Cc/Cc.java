package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
class Cc {
    public static com.bytedance.adsdk.MY.EO.MY.IlO IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc2) throws IOException {
        com.bytedance.adsdk.MY.EO.MY.IlO ilO = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("ef")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    com.bytedance.adsdk.MY.EO.MY.IlO ilOMY = MY(jsonReader, bc2);
                    if (ilOMY != null) {
                        ilO = ilOMY;
                    }
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        return ilO;
    }

    private static com.bytedance.adsdk.MY.EO.MY.IlO MY(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc2) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.MY.EO.MY.IlO ilO = null;
        while (true) {
            boolean z = false;
            while (true) {
                if (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    strNextName.hashCode();
                    if (!strNextName.equals("v")) {
                        if (!strNextName.equals("ty")) {
                            jsonReader.skipValue();
                        } else if (jsonReader.nextInt() == 0) {
                            z = true;
                        }
                    } else if (z) {
                        ilO = new com.bytedance.adsdk.MY.EO.MY.IlO(tV.IlO(jsonReader, bc2));
                    } else {
                        jsonReader.skipValue();
                    }
                } else {
                    jsonReader.endObject();
                    return ilO;
                }
            }
        }
    }
}
