package com.applovin.impl;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class h3 {
    private static final Set b = new HashSet();
    public static final h3 c = a("ar");
    public static final h3 d = a("ttdasi_ms");
    private String a;

    public interface a {
        Object a(Object obj);
    }

    public boolean a(Object obj) {
        return obj instanceof h3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h3)) {
            return false;
        }
        h3 h3Var = (h3) obj;
        if (!h3Var.a(this)) {
            return false;
        }
        String strA = a();
        String strA2 = h3Var.a();
        return strA != null ? strA.equals(strA2) : strA2 == null;
    }

    public String a() {
        return this.a;
    }

    public String toString() {
        return this.a;
    }

    private h3(String str) {
        this.a = str;
    }

    private static h3 a(String str) {
        Set set = b;
        if (!set.contains(str)) {
            set.add(str);
            return new h3(str);
        }
        throw new IllegalArgumentException("Key has already been used: " + str);
    }

    public int hashCode() {
        int iHashCode;
        String strA = a();
        if (strA == null) {
            iHashCode = 43;
        } else {
            iHashCode = strA.hashCode();
        }
        return iHashCode + 59;
    }
}
