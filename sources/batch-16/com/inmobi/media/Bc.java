package com.inmobi.media;

import java.util.Iterator;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class Bc extends Lambda implements vh.p {
    public static final Bc a = new Bc();

    public Bc() {
        super(2);
    }

    public final Object invoke(Object obj, Object obj2) {
        JSONObject jSONObject = (JSONObject) obj;
        int iIntValue = ((Number) obj2).intValue();
        wh.p.g(jSONObject, "param");
        Iterator<String> itKeys = jSONObject.keys();
        wh.p.f(itKeys, "keys(...)");
        boolean z = true;
        while (itKeys.hasNext()) {
            if (jSONObject.getInt(itKeys.next()) < iIntValue) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}
