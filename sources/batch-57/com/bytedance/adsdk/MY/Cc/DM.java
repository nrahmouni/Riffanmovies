package com.bytedance.adsdk.MY.Cc;

import android.graphics.Path;
import android.util.JsonReader;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
class DM {
    public static com.bytedance.adsdk.MY.EO.MY.ea IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc2) throws IOException {
        com.bytedance.adsdk.MY.EO.IlO.tV tVVar = null;
        int iNextInt = 1;
        boolean zNextBoolean = false;
        boolean zNextBoolean2 = false;
        String strNextString = null;
        com.bytedance.adsdk.MY.EO.IlO.IlO ilOBc = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "fillEnabled":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "c":
                    ilOBc = tV.Bc(jsonReader, bc2);
                    break;
                case "o":
                    tVVar = tV.MY(jsonReader, bc2);
                    break;
                case "r":
                    iNextInt = jsonReader.nextInt();
                    break;
                case "hd":
                    zNextBoolean2 = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (tVVar == null) {
            tVVar = new com.bytedance.adsdk.MY.EO.IlO.tV(Collections.singletonList(new com.bytedance.adsdk.MY.Bc.IlO(100)));
        }
        return new com.bytedance.adsdk.MY.EO.MY.ea(strNextString, zNextBoolean, iNextInt == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, ilOBc, tVVar, zNextBoolean2);
    }
}
