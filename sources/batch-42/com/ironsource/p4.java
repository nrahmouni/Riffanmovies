package com.ironsource;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class p4 {
    private final c2 a;

    public p4(c2 c2Var) {
        this.a = c2Var;
    }

    public String a(int i, int i2, int i3, int i4) {
        return je.D0 + "=" + i + ";rewarded=" + i2 + ";" + je.F0 + "=" + i3 + ";native=" + i4;
    }

    public void a(int i, String str) {
        HashMap map = new HashMap();
        map.put("errorCode", Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            map.put(com.ironsource.sdk.controller.f.b.f, str);
        }
        this.a.a(z1.O, map);
    }

    public void a(long j, int i, String str) {
        HashMap map = new HashMap();
        map.put("duration", Long.valueOf(j));
        map.put("errorCode", Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            map.put(com.ironsource.sdk.controller.f.b.f, str);
        }
        this.a.a(z1.N, map);
    }

    public void a(long j, String str) {
        HashMap map = new HashMap();
        map.put("duration", Long.valueOf(j));
        map.put("ext1", str);
        this.a.a(z1.P, map);
    }

    public void a(@Nullable Double d) {
        HashMap map;
        if (d != null) {
            map = new HashMap();
            map.put("ext1", "flooring=" + d);
        } else {
            map = null;
        }
        this.a.a(z1.M, map);
    }

    public void a(String str) {
        HashMap map = new HashMap();
        map.put(com.ironsource.mediationsdk.d.c, str);
        this.a.a(z1.V, map);
    }

    public void b(String str) {
        HashMap map = new HashMap();
        map.put("ext1", str);
        this.a.a(z1.Q, map);
    }

    public void c(String str) {
        HashMap map = new HashMap();
        map.put("ext1", str);
        this.a.a(z1.R, map);
    }
}
