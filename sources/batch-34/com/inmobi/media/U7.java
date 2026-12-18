package com.inmobi.media;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class U7 extends D7 {
    public /* synthetic */ U7(String str, String str2, E7 e7, String str3, String str4, JSONObject jSONObject) {
        this(str, str2, e7, str3, new ArrayList(), str4, jSONObject);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U7(String str, String str2, E7 e7, String str3, List list, String str4, JSONObject jSONObject) {
        super(str, str2, "IMAGE", e7, list);
        wh.p.g(str, "assetId");
        wh.p.g(str2, "assetName");
        wh.p.g(e7, "assetStyle");
        wh.p.g(str3, com.ironsource.a9.h.H);
        wh.p.g(list, "trackers");
        wh.p.g(str4, "interactionMode");
        ((D7) this).e = str3;
        if (jSONObject != null) {
            wh.p.g(str4, "<set-?>");
            ((D7) this).g = str4;
        }
    }
}
