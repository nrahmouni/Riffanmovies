package com.ironsource;

import com.ironsource.mediationsdk.config.VersionInfo;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class vj {
    private final boolean a;
    private String b;
    private String c;
    private boolean d;
    private xg e;
    private Map<String, String> f;
    private mo g;
    private String h;
    private boolean i;
    private boolean j;

    public vj(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, String str3, Map<String, String> map, mo moVar, xg xgVar) {
        this.b = str;
        this.c = str2;
        this.a = z;
        this.d = z2;
        this.f = map;
        this.g = moVar;
        this.e = xgVar;
        this.i = z3;
        this.j = z4;
        this.h = str3;
    }

    public Map<String, String> a() {
        HashMap map = new HashMap();
        map.put("instanceId", this.b);
        map.put("instanceName", this.c);
        map.put("rewarded", Boolean.toString(this.a));
        map.put("inAppBidding", Boolean.toString(this.d));
        map.put("isOneFlow", Boolean.toString(this.i));
        map.put("apiVersion", String.valueOf(2));
        xg xgVar = this.e;
        map.put("width", xgVar != null ? Integer.toString(xgVar.c()) : "0");
        xg xgVar2 = this.e;
        map.put("height", xgVar2 != null ? Integer.toString(xgVar2.a()) : "0");
        xg xgVar3 = this.e;
        map.put("label", xgVar3 != null ? xgVar3.b() : VersionInfo.MAVEN_GROUP);
        map.put("isBanner", Boolean.toString(i()));
        if (this.j) {
            map.put("isMultipleAdObjects", com.ironsource.mediationsdk.metadata.a.g);
        }
        String str = this.h;
        if (str != null) {
            map.put("adUnitId", str);
        }
        Map<String, String> map2 = this.f;
        if (map2 != null) {
            map.putAll(map2);
        }
        return map;
    }

    public void a(mo moVar) {
        this.g = moVar;
    }

    public void a(String str) {
        this.h = str;
    }

    public final mo b() {
        return this.g;
    }

    public String c() {
        return this.h;
    }

    public Map<String, String> d() {
        return this.f;
    }

    public String e() {
        return this.b;
    }

    public String f() {
        return this.c.replaceAll("IronSource_", VersionInfo.MAVEN_GROUP);
    }

    public String g() {
        return this.c;
    }

    public xg h() {
        return this.e;
    }

    public boolean i() {
        return h() != null && h().d();
    }

    public boolean j() {
        return this.d;
    }

    public boolean k() {
        return j() || m();
    }

    public boolean l() {
        return this.j;
    }

    public boolean m() {
        return this.i;
    }

    public boolean n() {
        return this.a;
    }
}
