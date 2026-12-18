package com.inmobi.media;

import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Hc {
    public final byte a;
    public HashMap b = new LinkedHashMap();

    public final Object a(String str, Class cls) {
        wh.p.g(str, "key");
        wh.p.g(cls, "classType");
        Object obj = this.b.get(str);
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        return null;
    }

    public Hc(byte b) {
        this.a = b;
    }
}
