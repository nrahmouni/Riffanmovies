package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
class pP {
    public static com.bytedance.adsdk.MY.EO.MY.lEW IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.MY.EO.MY.lEW.IlO ilO = null;
        boolean zNextBoolean = false;
        com.bytedance.adsdk.MY.EO.IlO.lEW lewCc = null;
        com.bytedance.adsdk.MY.EO.IlO.tV tVVarMY = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "o":
                    tVVarMY = tV.MY(jsonReader, bc);
                    break;
                case "pt":
                    lewCc = tV.Cc(jsonReader, bc);
                    break;
                case "inv":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "mode":
                    String strNextString = jsonReader.nextString();
                    strNextString.hashCode();
                    switch (strNextString) {
                        case "a":
                            ilO = com.bytedance.adsdk.MY.EO.MY.lEW.IlO.MASK_MODE_ADD;
                            break;
                        case "i":
                            bc.IlO("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            ilO = com.bytedance.adsdk.MY.EO.MY.lEW.IlO.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            ilO = com.bytedance.adsdk.MY.EO.MY.lEW.IlO.MASK_MODE_NONE;
                            break;
                        case "s":
                            ilO = com.bytedance.adsdk.MY.EO.MY.lEW.IlO.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            ilO = com.bytedance.adsdk.MY.EO.MY.lEW.IlO.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.bytedance.adsdk.MY.EO.MY.lEW(ilO, lewCc, tVVarMY, zNextBoolean);
    }
}
