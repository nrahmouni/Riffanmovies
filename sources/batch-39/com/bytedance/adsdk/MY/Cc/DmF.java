package com.bytedance.adsdk.MY.Cc;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class DmF implements HSR<com.bytedance.adsdk.MY.EO.MY> {
    public static final DmF IlO = new DmF();

    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.MY.EO.MY MY(JsonReader jsonReader, float f) throws IOException {
        com.bytedance.adsdk.MY.EO.MY.IlO ilO = com.bytedance.adsdk.MY.EO.MY.IlO.EO;
        jsonReader.beginObject();
        com.bytedance.adsdk.MY.EO.MY.IlO ilO2 = ilO;
        boolean zNextBoolean = true;
        int iNextInt = 0;
        int iIlO = 0;
        int iIlO2 = 0;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float fNextDouble4 = 0.0f;
        String strNextString = null;
        String strNextString2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "f":
                    strNextString2 = jsonReader.nextString();
                    break;
                case "j":
                    int iNextInt2 = jsonReader.nextInt();
                    ilO2 = com.bytedance.adsdk.MY.EO.MY.IlO.EO;
                    if (iNextInt2 <= ilO2.ordinal() && iNextInt2 >= 0) {
                        ilO2 = com.bytedance.adsdk.MY.EO.MY.IlO.values()[iNextInt2];
                        break;
                    } else {
                        break;
                    }
                    break;
                case "s":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case "t":
                    strNextString = jsonReader.nextString();
                    break;
                case "fc":
                    iIlO = xF.IlO(jsonReader);
                    break;
                case "lh":
                    fNextDouble2 = (float) jsonReader.nextDouble();
                    break;
                case "ls":
                    fNextDouble3 = (float) jsonReader.nextDouble();
                    break;
                case "of":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ps":
                    jsonReader.beginArray();
                    PointF pointF3 = new PointF(((float) jsonReader.nextDouble()) * f, ((float) jsonReader.nextDouble()) * f);
                    jsonReader.endArray();
                    pointF = pointF3;
                    break;
                case "sc":
                    iIlO2 = xF.IlO(jsonReader);
                    break;
                case "sw":
                    fNextDouble4 = (float) jsonReader.nextDouble();
                    break;
                case "sz":
                    jsonReader.beginArray();
                    PointF pointF4 = new PointF(((float) jsonReader.nextDouble()) * f, ((float) jsonReader.nextDouble()) * f);
                    jsonReader.endArray();
                    pointF2 = pointF4;
                    break;
                case "tr":
                    iNextInt = jsonReader.nextInt();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.bytedance.adsdk.MY.EO.MY(strNextString, strNextString2, fNextDouble, ilO2, iNextInt, fNextDouble2, fNextDouble3, iIlO, iIlO2, fNextDouble4, zNextBoolean, pointF, pointF2);
    }

    private DmF() {
    }
}
