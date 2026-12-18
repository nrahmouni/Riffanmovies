package com.inmobi.media;

import com.inmobi.commons.utils.json.Constructor;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class v6 extends tb {
    public final Class b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6(Constructor<List<Object>> constructor, Class<Object> cls) {
        super(constructor);
        wh.p.g(constructor, "constructor");
        wh.p.g(cls, "valueClass");
        this.b = cls;
    }

    public final Class<Object> c() {
        return this.b;
    }

    public final List<Object> b() {
        return (List) a().construct();
    }
}
