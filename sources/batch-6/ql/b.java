package ql;

import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: DeviceDetails.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b {
    public static final Logger k = Logger.getLogger(b.class.getName());
    public final URL a;
    public final String b;
    public final g c;
    public final h d;
    public final String e;
    public final String f;
    public final URI g;
    public final ul.h[] h;
    public final ul.g i;
    public final ul.g j;

    public b(String str, g gVar, h hVar) {
        this(null, str, gVar, hVar, null, null, null);
    }

    public b(URL url, String str, g gVar, h hVar, String str2, String str3, URI uri) {
        this(url, str, gVar, hVar, str2, str3, uri, null, null);
    }

    public URL a() {
        return this.a;
    }

    public ul.g b() {
        return this.i;
    }

    public ul.h[] c() {
        return this.h;
    }

    public String d() {
        return this.b;
    }

    public g e() {
        return this.c;
    }

    public h f() {
        return this.d;
    }

    public URI g() {
        return this.g;
    }

    public ul.g h() {
        return this.j;
    }

    public String i() {
        return this.e;
    }

    public String j() {
        return this.f;
    }

    public List<il.k> k() {
        ArrayList arrayList = new ArrayList();
        if (j() != null) {
            if (j().length() != 12) {
                k.fine("UPnP specification violation, UPC must be 12 digits: " + j());
            } else {
                try {
                    Long.parseLong(j());
                } catch (NumberFormatException unused) {
                    k.fine("UPnP specification violation, UPC must be 12 digits all-numeric: " + j());
                }
            }
        }
        return arrayList;
    }

    public b(URL url, String str, g gVar, h hVar, String str2, String str3, URI uri, ul.h[] hVarArr, ul.g gVar2) {
        this(url, str, gVar, hVar, str2, str3, uri, hVarArr, gVar2, null);
    }

    public b(URL url, String str, g gVar, h hVar, String str2, String str3, URI uri, ul.h[] hVarArr, ul.g gVar2, ul.g gVar3) {
        this.a = url;
        this.b = str;
        this.c = gVar == null ? new g() : gVar;
        this.d = hVar == null ? new h() : hVar;
        this.e = str2;
        this.f = str3;
        this.g = uri;
        this.h = hVarArr == null ? new ul.h[0] : hVarArr;
        this.i = gVar2;
        this.j = gVar3;
    }
}
