package com.applovin.impl;

import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class f7 {
    private static final List f = Arrays.asList("video/mp4", "video/webm", "video/3gpp", "video/x-matroska");
    private final com.applovin.impl.sdk.k a;
    private final JSONObject c;
    private final JSONObject d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f60b = new ArrayList();
    private final long e = System.currentTimeMillis();

    public List a() {
        return this.f60b;
    }

    public JSONObject b() {
        return this.c;
    }

    public long c() {
        return this.e;
    }

    public int d() {
        return this.f60b.size();
    }

    public JSONObject e() {
        return this.d;
    }

    public List f() {
        List listExplode = CollectionUtils.explode(JsonUtils.getString(this.c, "vast_preferred_video_types", null));
        return !listExplode.isEmpty() ? listExplode : f;
    }

    public int g() {
        return a7.a(JsonUtils.getInt(this.c, "video_completion_percent", -1));
    }

    public f7(JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        this.c = jSONObject;
        this.d = jSONObject2;
    }
}
