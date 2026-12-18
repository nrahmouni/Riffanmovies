package il;

import java.net.InetAddress;
import java.util.Arrays;

/* JADX INFO: compiled from: NetworkAddress.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class h {
    public InetAddress a;
    public int b;
    public byte[] c;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        return this.b == hVar.b && this.a.equals(hVar.a) && Arrays.equals(this.c, hVar.c);
    }

    public InetAddress a() {
        return this.a;
    }

    public byte[] b() {
        return this.c;
    }

    public int c() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.b) * 31;
        byte[] bArr = this.c;
        return iHashCode + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public h(InetAddress inetAddress, int i2, byte[] bArr) {
        this.a = inetAddress;
        this.b = i2;
        this.c = bArr;
    }
}
