package ql;

import java.net.URI;

/* JADX INFO: compiled from: ModelDetails.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class h {
    public String a;
    public String b;
    public String c;
    public URI d;

    public h() {
    }

    public h(String str, String str2, String str3, URI uri) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = uri;
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.c;
    }

    public URI d() {
        return this.d;
    }

    public h(String str, String str2, String str3, String str4) throws IllegalArgumentException {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = URI.create(str4);
    }
}
