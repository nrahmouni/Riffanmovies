package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class s6 {
    private final com.applovin.impl.sdk.k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f178c;

    public void a(String str) {
        if (StringUtils.isValidString(str)) {
            a(Collections.singletonList(str));
        } else {
            a((List) null);
        }
    }

    private void e() {
        com.applovin.impl.sdk.j jVarU = this.a.u();
        if (this.f177b) {
            jVarU.b(this.f178c);
        } else {
            jVarU.a(this.f178c);
        }
    }

    public List b() {
        return this.f178c;
    }

    public boolean c() {
        return this.f177b;
    }

    public boolean d() {
        List list = this.f178c;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public s6(com.applovin.impl.sdk.k kVar) {
        boolean z;
        this.a = kVar;
        n4 n4Var = n4.G;
        if (!((Boolean) kVar.a(n4Var, Boolean.FALSE)).booleanValue() && !x.a(com.applovin.impl.sdk.k.o()).a("applovin.sdk.is_test_environment") && !AppLovinSdkUtils.isEmulator() && !kVar.B().R()) {
            z = false;
        } else {
            z = true;
        }
        this.f177b = z;
        kVar.c(n4Var);
    }

    public void a(List list) {
        if (list == null && this.f178c == null) {
            return;
        }
        if (list == null || !list.equals(this.f178c)) {
            this.f178c = list;
            e();
        }
    }

    public void a() {
        this.a.b(n4.G, Boolean.TRUE);
    }

    public void a(JSONObject jSONObject) {
        if (this.f177b) {
            return;
        }
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "test_mode_idfas", new JSONArray());
        com.applovin.impl.sdk.l lVarB = this.a.B();
        boolean zR = lVarB.R();
        String strA = lVarB.f().a();
        com.applovin.impl.sdk.l.b bVarE = lVarB.E();
        this.f177b = zR || JsonUtils.containsCaseInsensitiveString(strA, jSONArray) || JsonUtils.containsCaseInsensitiveString(bVarE != null ? bVarE.a : null, jSONArray);
    }
}
