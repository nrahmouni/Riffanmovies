package com.ironsource;

import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class h4 {
    private final Map<String, String> a;

    public h4() {
        this(null, 1, null);
    }

    public h4(Map<String, String> map) {
        wh.p.g(map, "mediationTypes");
        this.a = map;
    }

    public /* synthetic */ h4(Map map, int i, wh.i iVar) {
        this((i & 1) != 0 ? kotlin.collections.a.h() : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ h4 a(h4 h4Var, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = h4Var.a;
        }
        return h4Var.a(map);
    }

    public final h4 a(Map<String, String> map) {
        wh.p.g(map, "mediationTypes");
        return new h4(map);
    }

    public final Map<String, String> a() {
        return this.a;
    }

    public final Map<String, String> b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h4) && wh.p.b(this.a, ((h4) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "ApplicationExternalSettings(mediationTypes=" + this.a + ')';
    }
}
