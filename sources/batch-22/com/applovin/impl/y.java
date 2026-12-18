package com.applovin.impl;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class y {
    private final Map a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f104b;

    public boolean a(Object obj) {
        return obj instanceof y;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        if (!yVar.a(this)) {
            return false;
        }
        Map mapA = a();
        Map mapA2 = yVar.a();
        if (mapA != null ? !mapA.equals(mapA2) : mapA2 != null) {
            return false;
        }
        List listB = b();
        List listB2 = yVar.b();
        return listB != null ? listB.equals(listB2) : listB2 == null;
    }

    public Map a() {
        return this.a;
    }

    public List b() {
        return this.f104b;
    }

    public String toString() {
        return "AppAdsTxt(domainEntries=" + a() + ", invalidEntries=" + b() + ")";
    }

    public y(Map map, List list) {
        this.a = map;
        this.f104b = list;
    }

    public int hashCode() {
        int iHashCode;
        Map mapA = a();
        int iHashCode2 = 43;
        if (mapA == null) {
            iHashCode = 43;
        } else {
            iHashCode = mapA.hashCode();
        }
        List listB = b();
        int i = (iHashCode + 59) * 59;
        if (listB != null) {
            iHashCode2 = listB.hashCode();
        }
        return i + iHashCode2;
    }
}
