package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class EV {
    private com.bytedance.adsdk.MY.EO.IlO.MY Cc;
    private com.bytedance.adsdk.MY.EO.IlO.MY EO;
    private com.bytedance.adsdk.MY.EO.IlO.IlO IlO;
    private com.bytedance.adsdk.MY.EO.IlO.MY MY;
    private com.bytedance.adsdk.MY.EO.IlO.MY tV;

    private void MY(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc2) throws IOException {
        jsonReader.beginObject();
        String strNextString = "";
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (!strNextName.equals("v")) {
                if (!strNextName.equals("nm")) {
                    jsonReader.skipValue();
                } else {
                    strNextString = jsonReader.nextString();
                }
            } else {
                strNextString.hashCode();
                switch (strNextString) {
                    case "Distance":
                        this.tV = tV.IlO(jsonReader, bc2);
                        break;
                    case "Opacity":
                        this.MY = tV.IlO(jsonReader, bc2, false);
                        break;
                    case "Direction":
                        this.EO = tV.IlO(jsonReader, bc2, false);
                        break;
                    case "Shadow Color":
                        this.IlO = tV.Bc(jsonReader, bc2);
                        break;
                    case "Softness":
                        this.Cc = tV.IlO(jsonReader, bc2);
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
        }
        jsonReader.endObject();
    }

    public NV IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc2) throws IOException {
        com.bytedance.adsdk.MY.EO.IlO.MY my;
        com.bytedance.adsdk.MY.EO.IlO.MY my2;
        com.bytedance.adsdk.MY.EO.IlO.MY my3;
        com.bytedance.adsdk.MY.EO.IlO.MY my4;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (!strNextName.equals("ef")) {
                jsonReader.skipValue();
            } else {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    MY(jsonReader, bc2);
                }
                jsonReader.endArray();
            }
        }
        com.bytedance.adsdk.MY.EO.IlO.IlO ilO = this.IlO;
        if (ilO != null && (my = this.MY) != null && (my2 = this.EO) != null && (my3 = this.tV) != null && (my4 = this.Cc) != null) {
            return new NV(ilO, my, my2, my3, my4);
        }
        return null;
    }
}
