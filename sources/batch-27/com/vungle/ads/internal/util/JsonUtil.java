package com.vungle.ads.internal.util;

import kotlinx.serialization.json.JsonObject;
import wh.p;
import wi.h;

/* JADX INFO: compiled from: JsonUtil.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class JsonUtil {
    public static final JsonUtil INSTANCE = new JsonUtil();

    private JsonUtil() {
    }

    public final String getContentStringValue(JsonObject jsonObject, String str) {
        p.g(jsonObject, "json");
        p.g(str, "key");
        try {
            return h.l((kotlinx.serialization.json.b) kotlin.collections.a.i(jsonObject, str)).e();
        } catch (Exception unused) {
            return null;
        }
    }
}
