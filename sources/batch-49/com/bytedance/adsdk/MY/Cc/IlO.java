package com.bytedance.adsdk.MY.Cc;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO {
    public static com.bytedance.adsdk.MY.EO.IlO.Cc IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                arrayList.add(OOq.IlO(jsonReader, bc));
            }
            jsonReader.endArray();
            oeT.IlO(arrayList);
        } else {
            arrayList.add(new com.bytedance.adsdk.MY.Bc.IlO(xF.MY(jsonReader, com.bytedance.adsdk.MY.vCE.vCE.IlO())));
        }
        return new com.bytedance.adsdk.MY.EO.IlO.Cc(arrayList);
    }

    public static com.bytedance.adsdk.MY.EO.IlO.hp<PointF, PointF> MY(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.MY.EO.IlO.Cc ccIlO = null;
        boolean z = false;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO2 = null;
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "k":
                    ccIlO = IlO(jsonReader, bc);
                    break;
                case "x":
                    if (jsonReader.peek() == JsonToken.STRING) {
                        z = true;
                        jsonReader.skipValue();
                        break;
                    } else {
                        myIlO = tV.IlO(jsonReader, bc);
                        break;
                    }
                    break;
                case "y":
                    if (jsonReader.peek() != JsonToken.STRING) {
                        myIlO2 = tV.IlO(jsonReader, bc);
                        break;
                    } else {
                        z = true;
                        jsonReader.skipValue();
                        break;
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (z) {
            bc.IlO("Lottie doesn't support expressions.");
        }
        if (ccIlO != null) {
            return ccIlO;
        }
        return new com.bytedance.adsdk.MY.EO.IlO.DmF(myIlO, myIlO2);
    }
}
