package com.kc.openset.util;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.config.AdType;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class k {
    static {
        OSETSDKProtected.interface11(327);
    }

    public static native List<com.kc.openset.ad.f> a(JSONArray jSONArray, boolean z, String str, String str2, int i, int i3, String str3, AdType adType);

    public static native void a(JSONObject jSONObject);
}
