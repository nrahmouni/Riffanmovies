package ul;

import java.util.UUID;
import java.util.logging.Logger;

/* JADX INFO: compiled from: UDN.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class z {
    public static final Logger b = Logger.getLogger(z.class.getName());
    public String a;

    public z(String str) {
        this.a = str;
    }

    public static z b(String str) {
        if (str.startsWith("uuid:")) {
            str = str.substring(5);
        }
        return new z(str);
    }

    public String a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof z)) {
            return false;
        }
        return this.a.equals(((z) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "uuid:" + a();
    }

    public z(UUID uuid) {
        this.a = uuid.toString();
    }
}
