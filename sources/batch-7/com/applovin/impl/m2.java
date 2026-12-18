package com.applovin.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class m2 implements Comparable {
    private final String a;
    private final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f64c;
    private final v2 d;

    public String a() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        m2 m2Var = (m2) obj;
        String str = this.a;
        if (str == null ? m2Var.a != null : !str.equals(m2Var.a)) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null ? m2Var.b == null : str2.equals(m2Var.b)) {
            return this.f64c == m2Var.f64c;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public int compareTo(m2 m2Var) {
        return this.b.compareToIgnoreCase(m2Var.b);
    }

    public List b() {
        List listL = this.d.l();
        return (listL == null || listL.isEmpty()) ? Collections.singletonList(this.a) : listL;
    }

    public String c() {
        return this.a;
    }

    public v2 d() {
        return this.d;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f64c ? 1 : 0);
    }

    public m2(String str, String str2, boolean z, v2 v2Var) {
        this.a = str;
        this.b = str2;
        this.f64c = z;
        this.d = v2Var;
    }
}
