package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import androidx.core.view.MotionEventCompat;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
class lEW {
    public static com.bytedance.adsdk.MY.EO.MY.EO IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        com.bytedance.adsdk.MY.EO.MY.EO eoIlO;
        String strNextString;
        jsonReader.beginObject();
        byte b = 2;
        int iNextInt = 2;
        while (true) {
            eoIlO = null;
            if (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.hashCode();
                if (!strNextName.equals("d")) {
                    if (!strNextName.equals("ty")) {
                        jsonReader.skipValue();
                    } else {
                        strNextString = jsonReader.nextString();
                        break;
                    }
                } else {
                    iNextInt = jsonReader.nextInt();
                }
            } else {
                strNextString = null;
                break;
            }
        }
        if (strNextString == null) {
            return null;
        }
        switch (strNextString.hashCode()) {
            case 3239:
                b = !strNextString.equals("el") ? (byte) -1 : (byte) 0;
                break;
            case 3270:
                b = !strNextString.equals("fl") ? (byte) -1 : (byte) 1;
                break;
            case 3295:
                if (!strNextString.equals("gf")) {
                    b = -1;
                }
                break;
            case 3307:
                b = !strNextString.equals("gr") ? (byte) -1 : (byte) 3;
                break;
            case 3308:
                b = !strNextString.equals("gs") ? (byte) -1 : (byte) 4;
                break;
            case 3488:
                b = !strNextString.equals("mm") ? (byte) -1 : (byte) 5;
                break;
            case 3633:
                b = !strNextString.equals("rc") ? (byte) -1 : (byte) 6;
                break;
            case 3634:
                b = !strNextString.equals("rd") ? (byte) -1 : (byte) 7;
                break;
            case 3646:
                b = !strNextString.equals("rp") ? (byte) -1 : (byte) 8;
                break;
            case 3669:
                b = !strNextString.equals("sh") ? (byte) -1 : (byte) 9;
                break;
            case 3679:
                b = !strNextString.equals("sr") ? (byte) -1 : (byte) 10;
                break;
            case 3681:
                b = !strNextString.equals("st") ? (byte) -1 : (byte) 11;
                break;
            case 3705:
                b = !strNextString.equals("tm") ? (byte) -1 : (byte) 12;
                break;
            case 3710:
                b = !strNextString.equals("tr") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                eoIlO = vCE.IlO(jsonReader, bc, iNextInt);
                break;
            case 1:
                eoIlO = DM.IlO(jsonReader, bc);
                break;
            case 2:
                eoIlO = zPa.IlO(jsonReader, bc);
                break;
            case 3:
                eoIlO = zLG.IlO(jsonReader, bc);
                break;
            case 4:
                eoIlO = cl.IlO(jsonReader, bc);
                break;
            case 5:
                eoIlO = tl.IlO(jsonReader);
                bc.IlO("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                eoIlO = dY.IlO(jsonReader, bc);
                break;
            case 7:
                eoIlO = nvX.IlO(jsonReader, bc);
                break;
            case 8:
                eoIlO = lMM.IlO(jsonReader, bc);
                break;
            case 9:
                eoIlO = BS.IlO(jsonReader, bc);
                break;
            case 10:
                eoIlO = vSq.IlO(jsonReader, bc, iNextInt);
                break;
            case MotionEventCompat.AXIS_Z /* 11 */:
                eoIlO = ssS.IlO(jsonReader, bc);
                break;
            case 12:
                eoIlO = gQ.IlO(jsonReader, bc);
                break;
            case MotionEventCompat.AXIS_RY /* 13 */:
                eoIlO = EO.IlO(jsonReader, bc);
                break;
        }
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return eoIlO;
    }
}
