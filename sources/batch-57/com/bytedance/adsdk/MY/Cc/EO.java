package com.bytedance.adsdk.MY.Cc;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class EO {
    public static com.bytedance.adsdk.MY.EO.IlO.rp IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc2) throws IOException {
        boolean z = jsonReader.peek() == JsonToken.BEGIN_OBJECT;
        if (z) {
            jsonReader.beginObject();
        }
        com.bytedance.adsdk.MY.EO.IlO.MY my = null;
        com.bytedance.adsdk.MY.EO.IlO.Cc ccIlO = null;
        com.bytedance.adsdk.MY.EO.IlO.hp hpVarMY = null;
        com.bytedance.adsdk.MY.EO.IlO.Bc bcTV = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO2 = null;
        com.bytedance.adsdk.MY.EO.IlO.tV tVVarMY = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO3 = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO4 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "a":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.hashCode();
                        if (strNextName2.equals("k")) {
                            ccIlO = IlO.IlO(jsonReader, bc2);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    continue;
                    break;
                case "o":
                    tVVarMY = tV.MY(jsonReader, bc2);
                    continue;
                    break;
                case "p":
                    hpVarMY = IlO.MY(jsonReader, bc2);
                    continue;
                    break;
                case "r":
                    break;
                case "s":
                    bcTV = tV.tV(jsonReader, bc2);
                    continue;
                    break;
                case "eo":
                    myIlO4 = tV.IlO(jsonReader, bc2, false);
                    continue;
                    break;
                case "rz":
                    bc2.IlO("Lottie doesn't support 3D layers.");
                    break;
                case "sa":
                    myIlO2 = tV.IlO(jsonReader, bc2, false);
                    continue;
                    break;
                case "sk":
                    myIlO = tV.IlO(jsonReader, bc2, false);
                    continue;
                    break;
                case "so":
                    myIlO3 = tV.IlO(jsonReader, bc2, false);
                    continue;
                    break;
                default:
                    jsonReader.skipValue();
                    continue;
                    break;
            }
            com.bytedance.adsdk.MY.EO.IlO.MY myIlO5 = tV.IlO(jsonReader, bc2, false);
            if (myIlO5.EO().isEmpty()) {
                myIlO5.EO().add(new com.bytedance.adsdk.MY.Bc.IlO(bc2, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(bc2.Bc())));
            } else if (((com.bytedance.adsdk.MY.Bc.IlO) myIlO5.EO().get(0)).IlO == null) {
                myIlO5.EO().set(0, new com.bytedance.adsdk.MY.Bc.IlO(bc2, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(bc2.Bc())));
            }
            my = myIlO5;
        }
        if (z) {
            jsonReader.endObject();
        }
        if (IlO(ccIlO)) {
            ccIlO = null;
        }
        return new com.bytedance.adsdk.MY.EO.IlO.rp(ccIlO, IlO((com.bytedance.adsdk.MY.EO.IlO.hp<PointF, PointF>) hpVarMY) ? null : hpVarMY, IlO(bcTV) ? null : bcTV, IlO(my) ? null : my, tVVarMY, myIlO3, myIlO4, MY(myIlO) ? null : myIlO, EO(myIlO2) ? null : myIlO2);
    }

    private static boolean EO(com.bytedance.adsdk.MY.EO.IlO.MY my) {
        if (my != null) {
            return my.MY() && ((Float) ((com.bytedance.adsdk.MY.Bc.IlO) my.EO().get(0)).IlO).floatValue() == 0.0f;
        }
        return true;
    }

    private static boolean MY(com.bytedance.adsdk.MY.EO.IlO.MY my) {
        if (my != null) {
            return my.MY() && ((Float) ((com.bytedance.adsdk.MY.Bc.IlO) my.EO().get(0)).IlO).floatValue() == 0.0f;
        }
        return true;
    }

    private static boolean IlO(com.bytedance.adsdk.MY.EO.IlO.Cc cc2) {
        if (cc2 != null) {
            return cc2.MY() && ((PointF) ((com.bytedance.adsdk.MY.Bc.IlO) cc2.EO().get(0)).IlO).equals(0.0f, 0.0f);
        }
        return true;
    }

    private static boolean IlO(com.bytedance.adsdk.MY.EO.IlO.hp<PointF, PointF> hpVar) {
        if (hpVar != null) {
            return !(hpVar instanceof com.bytedance.adsdk.MY.EO.IlO.DmF) && hpVar.MY() && ((PointF) ((com.bytedance.adsdk.MY.Bc.IlO) hpVar.EO().get(0)).IlO).equals(0.0f, 0.0f);
        }
        return true;
    }

    private static boolean IlO(com.bytedance.adsdk.MY.EO.IlO.MY my) {
        if (my != null) {
            return my.MY() && ((Float) ((com.bytedance.adsdk.MY.Bc.IlO) my.EO().get(0)).IlO).floatValue() == 0.0f;
        }
        return true;
    }

    private static boolean IlO(com.bytedance.adsdk.MY.EO.IlO.Bc bc2) {
        if (bc2 != null) {
            return bc2.MY() && ((com.bytedance.adsdk.MY.Bc.EO) ((com.bytedance.adsdk.MY.Bc.IlO) bc2.EO().get(0)).IlO).MY(1.0f, 1.0f);
        }
        return true;
    }
}
