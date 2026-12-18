package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
class OOq {
    public static com.bytedance.adsdk.MY.IlO.MY.DmF IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc2) throws IOException {
        boolean z;
        if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
            z = true;
        } else {
            z = false;
        }
        return new com.bytedance.adsdk.MY.IlO.MY.DmF(bc2, AXM.IlO(jsonReader, bc2, com.bytedance.adsdk.MY.vCE.vCE.IlO(), wPn.IlO, z, false));
    }
}
