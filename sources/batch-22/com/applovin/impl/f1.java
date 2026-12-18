package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class f1 {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f58b;
    private final boolean c;

    public String a() {
        return this.f58b;
    }

    public static boolean a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (str2 == null || a7.a(str2, str) != 1) {
            return str3 == null || a7.a(str3, str) != -1;
        }
        return false;
    }

    public String b() {
        return this.a;
    }

    public boolean c() {
        return this.c;
    }

    public f1(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        this.a = JsonUtils.getString(jSONObject, "name", "");
        this.f58b = JsonUtils.getString(jSONObject, "description", "");
        List list = JsonUtils.getList(jSONObject, "existence_classes", null);
        if (list != null) {
            this.c = a7.a(list);
        } else {
            this.c = a7.a(JsonUtils.getString(jSONObject, "existence_class", ""));
        }
    }
}
