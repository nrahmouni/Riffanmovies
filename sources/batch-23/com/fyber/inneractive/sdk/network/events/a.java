package com.fyber.inneractive.sdk.network.events;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.network.C0031w;
import com.fyber.inneractive.sdk.network.C0032x;
import com.fyber.inneractive.sdk.network.EnumC0028t;
import com.fyber.inneractive.sdk.response.e;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class a {
    public static void a(EnumC0028t enumC0028t, String str, String str2, InneractiveAdRequest inneractiveAdRequest, e eVar, HashMap map, Boolean bool) {
        C0031w c0031w = new C0031w(enumC0028t, inneractiveAdRequest, eVar);
        C0032x c0032x = new C0032x();
        if (bool != null) {
            c0032x.a(bool, "loaded_from_cache");
        }
        c0032x.a(str, "errorCode").a(str2, "templateURL");
        if (map != null && !map.isEmpty()) {
            for (String str3 : map.keySet()) {
                String str4 = (String) map.get(str3);
                if (!TextUtils.isEmpty(str4)) {
                    c0032x.a(str4, str3);
                }
            }
        }
        c0031w.f.put(c0032x.a);
        c0031w.a((String) null);
    }

    public static void a(EnumC0028t enumC0028t, b bVar, InneractiveAdRequest inneractiveAdRequest, e eVar, String str, String str2, Boolean bool) {
        C0031w c0031w = new C0031w(enumC0028t, inneractiveAdRequest, eVar);
        C0032x c0032x = new C0032x();
        c0032x.a(bVar.name(), "errorCode");
        if (!TextUtils.isEmpty(str2)) {
            c0032x.a(str2, "templateURL");
        }
        if (!TextUtils.isEmpty(str)) {
            c0032x.a(str, "error");
        }
        if (bool != null) {
            c0032x.a(bool, "loaded_from_cache");
        }
        c0031w.f.put(c0032x.a);
        c0031w.a((String) null);
    }
}
