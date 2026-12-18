package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class rp implements HSR<Float> {
    public static final rp IlO = new rp();

    private rp() {
    }

    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public Float MY(JsonReader jsonReader, float f) throws IOException {
        return Float.valueOf(xF.MY(jsonReader) * f);
    }
}
