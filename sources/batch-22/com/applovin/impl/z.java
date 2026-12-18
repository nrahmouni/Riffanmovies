package com.applovin.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class z {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f105b;
    private final String c;
    private final String d;
    private final String e;
    private final int f;
    private final boolean g;

    public z(String str, int i) {
        this.e = str;
        this.f = i;
        String[] strArrSplit = str.split(",");
        boolean z = strArrSplit.length == 3 || strArrSplit.length == 4;
        this.g = z;
        if (z) {
            this.a = a(strArrSplit[0]);
            this.f105b = a(strArrSplit[1]);
            this.c = a(strArrSplit[2]);
            this.d = strArrSplit.length == 4 ? a(strArrSplit[3]) : "";
            return;
        }
        this.a = "";
        this.f105b = "";
        this.c = "";
        this.d = "";
    }

    public boolean a(Object obj) {
        return obj instanceof z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        if (!zVar.a(this)) {
            return false;
        }
        String strB = b();
        String strB2 = zVar.b();
        if (strB != null ? !strB.equals(strB2) : strB2 != null) {
            return false;
        }
        String strC = c();
        String strC2 = zVar.c();
        if (strC != null ? !strC.equals(strC2) : strC2 != null) {
            return false;
        }
        String strE = e();
        String strE2 = zVar.e();
        if (strE != null ? !strE.equals(strE2) : strE2 != null) {
            return false;
        }
        String strA = a();
        String strA2 = zVar.a();
        return strA != null ? strA.equals(strA2) : strA2 == null;
    }

    public String a() {
        return this.d;
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.f105b;
    }

    public String d() {
        return this.e;
    }

    public String e() {
        return this.c;
    }

    public int f() {
        return this.f;
    }

    public boolean g() {
        return this.a.equals("applovin.com");
    }

    public boolean h() {
        return this.g;
    }

    public String toString() {
        return "AppAdsTxtEntry(domainName=" + b() + ", publisherId=" + c() + ", relationship=" + e() + ", certificateAuthorityId=" + a() + ", rawValue=" + d() + ", rowNumber=" + f() + ", valid=" + h() + ")";
    }

    private String a(String str) {
        return str.replace((char) 173, ' ').trim();
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        String strB = b();
        int iHashCode4 = 43;
        if (strB == null) {
            iHashCode = 43;
        } else {
            iHashCode = strB.hashCode();
        }
        String strC = c();
        int i = (iHashCode + 59) * 59;
        if (strC == null) {
            iHashCode2 = 43;
        } else {
            iHashCode2 = strC.hashCode();
        }
        int i2 = i + iHashCode2;
        String strE = e();
        int i3 = i2 * 59;
        if (strE == null) {
            iHashCode3 = 43;
        } else {
            iHashCode3 = strE.hashCode();
        }
        int i4 = i3 + iHashCode3;
        String strA = a();
        int i5 = i4 * 59;
        if (strA != null) {
            iHashCode4 = strA.hashCode();
        }
        return i5 + iHashCode4;
    }

    public z(String str) {
        this(str, -1);
    }
}
