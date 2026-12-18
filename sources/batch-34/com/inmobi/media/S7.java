package com.inmobi.media;

import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class S7 extends D7 {
    public final String x;
    public final ih.h y;

    public /* synthetic */ S7(String str, String str2, E7 e7, String str3, String str4, JSONObject jSONObject) {
        this(str, str2, e7, str3, new ArrayList(), str4, jSONObject);
    }

    public static final v4 a(S7 s7, String str) {
        s7.getClass();
        return Build.VERSION.SDK_INT < 28 ? new w4(str) : new V0(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S7(String str, String str2, E7 e7, String str3, List list, String str4, JSONObject jSONObject) {
        super(str, str2, "GIF", e7, list);
        wh.p.g(str, "assetId");
        wh.p.g(str2, "assetName");
        wh.p.g(e7, "assetStyle");
        wh.p.g(str3, com.ironsource.a9.h.H);
        wh.p.g(list, "trackers");
        wh.p.g(str4, "interactionMode");
        this.x = S7.class.getSimpleName();
        this.y = kotlin.b.b(new R7(this, str3));
        Kb.a(new z6.x2(str3, this, jSONObject, str4));
    }

    public static final void a(String str, S7 s7, JSONObject jSONObject, String str2) {
        wh.p.g(str, "$url");
        wh.p.g(s7, "this$0");
        wh.p.g(str2, "$interactionMode");
        C0025j c0025jB = Db.a().b(str);
        ((D7) s7).e = c0025jB != null ? c0025jB.c : null;
        if (jSONObject != null) {
            wh.p.g(str2, "<set-?>");
            ((D7) s7).g = str2;
        }
    }
}
