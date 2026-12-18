package lk;

import nk.v;

/* JADX INFO: compiled from: UserAuthentication.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class l implements nk.d.h {
    public final String a;
    public final v b;

    public String getAuthMethod() {
        return this.a;
    }

    public v getUserIdentity() {
        return this.b;
    }

    public String toString() {
        return "{User," + getAuthMethod() + "," + this.b + "}";
    }

    public l(String str, v vVar) {
        this.a = str;
        this.b = vVar;
    }
}
