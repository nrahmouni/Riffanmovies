package il;

import java.net.InetAddress;
import java.net.URL;

/* JADX INFO: compiled from: Location.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class e {
    public final h a;
    public final String b;
    public final URL c;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.a.equals(eVar.a) && this.b.equals(eVar.b);
    }

    public static URL a(InetAddress inetAddress, int i2, String str) {
        try {
            return new URL("http", inetAddress.getHostAddress(), i2, str);
        } catch (Exception e3) {
            throw new IllegalArgumentException("Address, port, and URI can not be converted to URL", e3);
        }
    }

    public h b() {
        return this.a;
    }

    public URL c() {
        return this.c;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public e(h hVar, String str) {
        this.a = hVar;
        this.b = str;
        this.c = a(hVar.a(), hVar.c(), str);
    }
}
