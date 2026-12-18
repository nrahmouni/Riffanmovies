package com.fyber.inneractive.sdk.flow.storepromo.loader.network.cache;

import com.fyber.inneractive.sdk.util.o;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a implements com.fyber.inneractive.sdk.cache.a {
    public final String a;

    public final Object a(String str) {
        return str;
    }

    public final void a(Object obj) {
        String str = (String) obj;
        if (str != null) {
            o.a.getSharedPreferences("IAConfigurationPreferences", 0).edit().putString("dt_store.promo.data", str).apply();
        }
    }

    public final String b() {
        return "IALastModifiedFromHeader.dt_storepromo";
    }

    public final boolean d() {
        return true;
    }

    public final String c() {
        return String.valueOf(("dt_store.promo_" + this.a).hashCode());
    }

    public a(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }
}
