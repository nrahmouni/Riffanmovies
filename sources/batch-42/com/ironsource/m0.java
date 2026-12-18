package com.ironsource;

import android.app.Activity;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class m0 {
    private final c2 a;

    public m0(c2 c2Var) {
        this.a = c2Var;
    }

    public void a() {
        this.a.a(z1.U, null);
    }

    public void a(Activity activity, String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("placement", str);
        }
        if (activity != null) {
            map.put("ext1", "init_context_flow");
        }
        this.a.a(z1.n, map);
    }

    public void a(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("placement", str);
        }
        this.a.a(z1.w, map);
    }

    public void a(String str, int i, String str2, String str3) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("placement", str);
        }
        map.put("errorCode", Integer.valueOf(i));
        map.put(com.ironsource.sdk.controller.f.b.f, str2);
        if (!TextUtils.isEmpty(str3)) {
            map.put("ext1", str3);
        }
        this.a.a(z1.q, map);
    }

    public void a(String str, String str2) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("placement", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("ext1", str2);
        }
        this.a.a(z1.x, map);
    }

    public void a(String str, String str2, int i, long j, String str3, long j2, Map<String, Object> map, String str4) {
        HashMap map2 = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map2.put("placement", str);
        }
        map2.put("rewardName", str2);
        map2.put("rewardAmount", Integer.valueOf(i));
        map2.put("transId", str3);
        if (j2 != 0) {
            map2.put("duration", Long.valueOf(j2));
        }
        if (map != null) {
            map2.putAll(map);
        }
        if (!TextUtils.isEmpty(str4)) {
            map2.put("dynamicUserId", str4);
        }
        this.a.a(z1.C, map2, j);
    }

    public void a(String str, String str2, boolean z) {
        HashMap map = new HashMap();
        map.put(il.j, 1);
        map.put("placement", str);
        if (!TextUtils.isEmpty(str2)) {
            map.put(com.ironsource.sdk.controller.f.b.f, str2);
        }
        map.put("ext1", z ? com.ironsource.mediationsdk.metadata.a.g : com.ironsource.mediationsdk.metadata.a.h);
        map.put("provider", "Mediation");
        this.a.a(z1.T, map);
    }

    public void a(boolean z) {
        HashMap map = new HashMap();
        map.put("status", z ? com.ironsource.mediationsdk.metadata.a.g : com.ironsource.mediationsdk.metadata.a.h);
        this.a.a(z1.o, map);
    }

    public void b(String str) {
        a(str, (String) null);
    }

    public void b(String str, String str2) {
        HashMap map = new HashMap();
        map.put("placement", str);
        if (!TextUtils.isEmpty(str2)) {
            map.put(com.ironsource.sdk.controller.f.b.f, str2);
        }
        this.a.a(z1.S, map);
    }

    public void c(String str) {
        HashMap map = new HashMap();
        map.put("placement", str);
        this.a.a(z1.B, map);
    }

    public void d(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("placement", str);
        }
        this.a.a(z1.s, map);
    }

    public void e(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("placement", str);
        }
        this.a.a(z1.y, map);
    }

    public void f(String str) {
        HashMap map = new HashMap();
        map.put("placement", str);
        this.a.a(z1.z, map);
    }

    public void g(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("placement", str);
        }
        this.a.a(z1.v, map);
    }

    public void h(String str) {
        HashMap map = new HashMap();
        map.put("placement", str);
        this.a.a(z1.A, map);
    }

    public void i(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("placement", str);
        }
        this.a.a(z1.r, map);
    }

    public void j(String str) {
        HashMap map = new HashMap();
        map.put("placement", str);
        this.a.a(z1.t, map);
    }

    public void k(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("placement", str);
        }
        this.a.a(z1.u, map);
    }

    public void l(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("placement", str);
        }
        this.a.a(z1.p, map);
    }
}
