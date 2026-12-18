package com.fyber.inneractive.sdk.network;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class h0 extends U {
    public final String p;

    public final int e() {
        return 0;
    }

    public final boolean s() {
        return false;
    }

    public h0(E e, String str) {
        super(e, G.c.a(), null);
        this.p = str;
    }

    public final O a(l lVar, Map map, int i) {
        O o = new O();
        com.fyber.inneractive.sdk.click.c cVar = new com.fyber.inneractive.sdk.click.c();
        if (lVar != null) {
            ArrayList arrayList = lVar.f;
            cVar.a.clear();
            cVar.a.addAll(arrayList);
            InputStream inputStream = lVar.c;
            if (inputStream != null) {
                String string = com.fyber.inneractive.sdk.util.t.a(inputStream).toString();
                cVar.b = string;
                o.b = string;
            }
        }
        o.a = cVar;
        return o;
    }

    public final M k() {
        return M.GET;
    }

    public final g0 m() {
        return g0.LOW;
    }

    public final String p() {
        return this.p;
    }
}
