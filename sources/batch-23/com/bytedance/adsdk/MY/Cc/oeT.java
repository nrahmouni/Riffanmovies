package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
class oeT {
    public static <T> List<com.bytedance.adsdk.MY.Bc.IlO<T>> IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc, float f, HSR<T> hsr, boolean z) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            bc.IlO("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (!strNextName.equals("k")) {
                jsonReader.skipValue();
            } else if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                if (jsonReader.peek() == JsonToken.NUMBER) {
                    arrayList.add(AXM.IlO(jsonReader, bc, f, hsr, false, z));
                } else {
                    while (jsonReader.hasNext()) {
                        arrayList.add(AXM.IlO(jsonReader, bc, f, hsr, true, z));
                    }
                }
                jsonReader.endArray();
            } else {
                arrayList.add(AXM.IlO(jsonReader, bc, f, hsr, false, z));
            }
        }
        jsonReader.endObject();
        IlO(arrayList);
        return arrayList;
    }

    public static <T> void IlO(List<? extends com.bytedance.adsdk.MY.Bc.IlO<T>> list) {
        int i;
        Object obj;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            com.bytedance.adsdk.MY.Bc.IlO<T> ilO = list.get(i2);
            i2++;
            com.bytedance.adsdk.MY.Bc.IlO<T> ilO2 = list.get(i2);
            ilO.Bc = Float.valueOf(ilO2.vCE);
            if (ilO.MY == null && (obj = ilO2.IlO) != null) {
                ilO.MY = obj;
                if (ilO instanceof com.bytedance.adsdk.MY.IlO.MY.DmF) {
                    ((com.bytedance.adsdk.MY.IlO.MY.DmF) ilO).IlO();
                }
            }
        }
        com.bytedance.adsdk.MY.Bc.IlO<T> ilO3 = list.get(i);
        if ((ilO3.IlO == null || ilO3.MY == null) && list.size() > 1) {
            list.remove(ilO3);
        }
    }
}
