package com.inmobi.media;

import android.content.Context;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Z9 extends Lambda implements vh.a {
    public static final Z9 a = new Z9();

    public Z9() {
        super(0);
    }

    public final Object invoke() {
        aa.a.getClass();
        Context contextD = Kb.d();
        JSONObject jSONObject = null;
        if (contextD != null) {
            if (aa.c == null) {
                aa.c = new U9(contextD, "pub_signals_store");
            }
            U9 u9 = aa.c;
            if (u9 == null) {
                wh.p.y("prefDao");
                u9 = null;
            }
            String strA = u9.a("saved_signals");
            if (strA != null) {
                jSONObject = new JSONObject(strA);
            }
        }
        return jSONObject == null ? new JSONObject() : jSONObject;
    }
}
