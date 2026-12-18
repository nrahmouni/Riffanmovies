package com.ironsource;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c1 implements d1 {
    public static final a b = new a(null);
    private static final String c = "ext_";
    private final Map<String, String> a = new HashMap();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    @Override // com.ironsource.d1
    public void a(String str, String str2) {
        wh.p.g(str, "key");
        wh.p.g(str2, "value");
        this.a.put(str, str2);
    }

    @Override // com.ironsource.d1
    public void a(HashMap<String, String> map) {
        wh.p.g(map, "params");
        this.a.putAll(map);
    }

    @Override // com.ironsource.d1
    public void b(String str, String str2) {
        wh.p.g(str, "key");
        wh.p.g(str2, "value");
        this.a.put(c + str, str2);
    }

    @Override // com.ironsource.d1
    public Map<String, String> get() {
        return this.a;
    }
}
