package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class es implements HSR<Integer> {
    public static final es IlO = new es();

    private es() {
    }

    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public Integer MY(JsonReader jsonReader, float f) throws IOException {
        return Integer.valueOf(Math.round(xF.MY(jsonReader) * f));
    }
}
