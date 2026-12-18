package hk;

import java.io.UnsupportedEncodingException;
import org.eclipse.jetty.util.MultiMap;
import org.eclipse.jetty.util.UrlEncoded;

/* JADX INFO: compiled from: EncodedHttpURI.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class b extends n {
    public final String q;

    @Override // hk.n
    public void b(MultiMap multiMap) {
        int i2 = this.k;
        int i4 = this.l;
        if (i2 == i4) {
            return;
        }
        UrlEncoded.decodeTo(tk.o.h(this.b, i2 + 1, (i4 - i2) - 1, this.q), multiMap, this.q);
    }

    @Override // hk.n
    public void c(MultiMap multiMap, String str) throws UnsupportedEncodingException {
        int i2 = this.k;
        int i4 = this.l;
        if (i2 == i4) {
            return;
        }
        if (str == null) {
            str = this.q;
        }
        UrlEncoded.decodeTo(tk.o.h(this.b, i2 + 1, (i4 - i2) - 1, str), multiMap, str);
    }

    @Override // hk.n
    public String d() {
        int i2 = this.f74i;
        int i4 = this.m;
        if (i2 == i4) {
            return null;
        }
        return tk.o.h(this.b, i2, i4 - i2, this.q);
    }

    @Override // hk.n
    public String e() {
        int i2 = this.f74i;
        int i4 = this.j;
        if (i2 == i4) {
            return null;
        }
        return tk.q.e(this.b, i2, i4 - i2);
    }

    @Override // hk.n
    public String g() {
        int i2 = this.f;
        int i4 = this.g;
        if (i2 == i4) {
            return null;
        }
        return tk.o.h(this.b, i2, i4 - i2, this.q);
    }

    @Override // hk.n
    public String h() {
        int i2 = this.f74i;
        int i4 = this.j;
        if (i2 == i4) {
            return null;
        }
        return tk.o.h(this.b, i2, i4 - i2, this.q);
    }

    @Override // hk.n
    public String i() {
        int i2 = this.f74i;
        int i4 = this.k;
        if (i2 == i4) {
            return null;
        }
        return tk.o.h(this.b, i2, i4 - i2, this.q);
    }

    @Override // hk.n
    public int j() {
        int i2 = this.g;
        int i4 = this.f74i;
        if (i2 == i4) {
            return -1;
        }
        return tk.p.f(this.b, i2 + 1, (i4 - i2) - 1, 10);
    }

    @Override // hk.n
    public String k() {
        int i2 = this.k;
        int i4 = this.l;
        if (i2 == i4) {
            return null;
        }
        return tk.o.h(this.b, i2 + 1, (i4 - i2) - 1, this.q);
    }

    @Override // hk.n
    public String m() {
        int i2 = this.d;
        int i4 = this.f73e;
        if (i2 == i4) {
            return null;
        }
        int i5 = i4 - i2;
        if (i5 == 5) {
            byte[] bArr = this.b;
            if (bArr[i2] == 104 && bArr[i2 + 1] == 116 && bArr[i2 + 2] == 116 && bArr[i2 + 3] == 112) {
                return "http";
            }
        }
        if (i5 == 6) {
            byte[] bArr2 = this.b;
            if (bArr2[i2] == 104 && bArr2[i2 + 1] == 116 && bArr2[i2 + 2] == 116 && bArr2[i2 + 3] == 112 && bArr2[i2 + 4] == 115) {
                return "https";
            }
        }
        return tk.o.h(this.b, i2, (i4 - i2) - 1, this.q);
    }

    @Override // hk.n
    public boolean n() {
        return this.l > this.k;
    }

    @Override // hk.n
    public String toString() {
        if (this.c == null) {
            byte[] bArr = this.b;
            int i2 = this.d;
            this.c = tk.o.h(bArr, i2, this.m - i2, this.q);
        }
        return this.c;
    }

    public b(String str) {
        this.q = str;
    }
}
