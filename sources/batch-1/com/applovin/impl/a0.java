package com.applovin.impl;

import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a0 implements i5.b, g5.b {
    private final com.applovin.impl.sdk.k a;
    private final a b;
    private y c;
    private String d;

    public interface a {
        void a(b bVar, String str);

        void a(y yVar, String str);
    }

    public enum b {
        APP_DETAILS_NOT_FOUND,
        INVALID_DEVELOPER_URI,
        APPADSTXT_NOT_FOUND,
        MISSING_APPLOVIN_ENTRIES,
        MISSING_NON_APPLOVIN_ENTRIES
    }

    public void a() {
        y yVar = this.c;
        if (yVar != null) {
            this.b.a(yVar, this.d);
        } else {
            this.a.q0().a(new i5(this.a, this));
        }
    }

    public a0(com.applovin.impl.sdk.k kVar, a aVar) {
        this.a = kVar;
        this.b = aVar;
    }

    public void a(String str) {
        this.a.q0().a(new g5(this.a, str, this));
    }

    public void a(b bVar) {
        this.b.a(bVar, (String) null);
    }

    public void a(String str, String str2) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        int i = 1;
        for (String str3 : str.split("\n")) {
            String strTrim = str3.split("#", 2)[0].trim();
            if (StringUtils.isValidString(strTrim)) {
                z zVar = new z(strTrim, i);
                if (zVar.h()) {
                    String strB = zVar.b();
                    List arrayList2 = map.containsKey(strB) ? (List) map.get(strB) : new ArrayList();
                    if (arrayList2 != null) {
                        arrayList2.add(zVar);
                        map.put(strB, arrayList2);
                    }
                } else {
                    arrayList.add(zVar);
                }
            }
            i++;
        }
        this.c = new y(map, arrayList);
        this.d = str2;
        this.a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.a.O().a("AppAdsTxtService", "app-ads.txt fetched: " + this.c);
        }
        this.b.a(this.c, str2);
    }

    public void a(b bVar, String str) {
        this.b.a(bVar, str);
    }
}
