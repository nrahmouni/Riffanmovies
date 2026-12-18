package hk;

import io.bidmachine.iab.IabError;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import org.eclipse.jetty.util.MultiMap;
import org.eclipse.jetty.util.UrlEncoded;
import tk.s;

/* JADX INFO: compiled from: HttpURI.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class n {
    public static final byte[] p = new byte[0];
    public String c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f73e;
    public int f;
    public int g;
    public int h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f74i;
    public int j;
    public int k;
    public int l;
    public int m;
    public boolean a = false;
    public byte[] b = p;
    public boolean n = false;
    public final s o = new s(64);

    public n() {
    }

    public void a() {
        this.m = 0;
        this.l = 0;
        this.k = 0;
        this.j = 0;
        this.f74i = 0;
        this.g = 0;
        this.f = 0;
        this.f73e = 0;
        this.d = 0;
        this.b = p;
        this.c = "";
        this.n = false;
    }

    public void p(byte[] bArr, int i2, int i4) {
        this.c = null;
        q(bArr, i2, i4);
    }

    public final void q(byte[] bArr, int i2, int i4) {
        char c = 0;
        this.n = false;
        this.b = bArr;
        int i5 = i2 + i4;
        this.m = i5;
        this.d = i2;
        this.f73e = i2;
        this.f = i2;
        this.g = i2;
        this.h = -1;
        this.f74i = i2;
        this.j = i5;
        this.k = i5;
        this.l = i5;
        boolean z = true;
        int i7 = i2;
        int i8 = i7;
        while (i7 < i5) {
            byte[] bArr2 = this.b;
            char c2 = (char) (bArr2[i7] & 255);
            int i9 = i7 + 1;
            switch (c) {
                case 0:
                    if (c2 != '#') {
                        if (c2 == '*') {
                            this.f74i = i7;
                            i8 = i7;
                            i7 = i9;
                            c = '\n';
                        } else if (c2 == '/') {
                            i8 = i7;
                            i7 = i9;
                            c = 1;
                        } else if (c2 == ';') {
                            this.j = i7;
                            i8 = i7;
                            i7 = i9;
                            c = '\b';
                        } else if (c2 != '?') {
                            c = 2;
                        } else {
                            this.j = i7;
                            this.k = i7;
                            i8 = i7;
                            i7 = i9;
                            c = '\t';
                        }
                        z = true;
                    } else {
                        this.j = i7;
                        this.k = i7;
                        this.l = i7;
                    }
                    i8 = i7;
                    i7 = i9;
                    z = true;
                    break;
                case 1:
                    if ((this.a || this.d != this.f73e) && c2 == '/') {
                        this.f = i9;
                        int i10 = this.m;
                        this.g = i10;
                        this.f74i = i10;
                        i7 = i9;
                        c = 4;
                    } else {
                        if (c2 == ';' || c2 == '?' || c2 == '#') {
                            i7 = i9 - 1;
                        } else {
                            this.f = i8;
                            this.g = i8;
                            i7 = i9;
                        }
                        c = 7;
                    }
                    z = true;
                    break;
                case 2:
                    if (i4 > 6 && c2 == 't') {
                        int i11 = i2 + 3;
                        if (bArr2[i11] == 58) {
                            i9 = i2 + 4;
                            c2 = ':';
                            i7 = i11;
                        } else {
                            int i12 = i2 + 4;
                            if (bArr2[i12] == 58) {
                                i9 = i2 + 5;
                            } else {
                                i12 = i2 + 5;
                                if (bArr2[i12] == 58) {
                                    i9 = i2 + 6;
                                }
                            }
                            c2 = ':';
                            i7 = i12;
                        }
                    }
                    if (c2 != '#') {
                        if (c2 == '/') {
                            i7 = i9;
                        } else if (c2 == '?') {
                            this.j = i7;
                            this.k = i7;
                            i7 = i9;
                            c = '\t';
                            z = true;
                        } else if (c2 != ':') {
                            if (c2 == ';') {
                                this.j = i7;
                                i7 = i9;
                                c = '\b';
                            }
                            z = true;
                        } else {
                            int i13 = i9 + 1;
                            this.f73e = i9;
                            this.f74i = i9;
                            if (((char) (bArr2[i13] & 255)) == '/') {
                                i7 = i13;
                                i8 = i9;
                                c = 1;
                                z = true;
                            } else {
                                this.f = i9;
                                this.g = i9;
                                i7 = i13;
                                i8 = i9;
                            }
                        }
                        c = 7;
                        z = true;
                    } else {
                        this.j = i7;
                        this.k = i7;
                        this.l = i7;
                    }
                    i7 = i9;
                    z = true;
                    break;
                case 3:
                default:
                    i7 = i9;
                    z = true;
                    break;
                case 4:
                    if (c2 == '/') {
                        this.f74i = i7;
                        this.g = i7;
                        i8 = i7;
                        c = 7;
                    } else if (c2 == ':') {
                        this.g = i7;
                        c = 6;
                    } else if (c2 == '@') {
                        this.f = i9;
                    } else if (c2 == '[') {
                        c = 5;
                    }
                    i7 = i9;
                    break;
                case 5:
                    if (c2 == '/') {
                        throw new IllegalArgumentException("No closing ']' for " + tk.o.h(this.b, i2, i4, tk.q.a));
                    }
                    if (c2 == ']') {
                        c = 4;
                    }
                    i7 = i9;
                    break;
                    break;
                case IabError.ERROR_CODE_EXPIRED /* 6 */:
                    if (c2 == '/') {
                        this.f74i = i7;
                        if (this.g <= this.f73e) {
                            this.g = i7;
                        }
                        i8 = i7;
                        i7 = i9;
                        c = 7;
                    } else {
                        i7 = i9;
                        z = true;
                    }
                    break;
                case 7:
                    if (c2 == '#') {
                        this.j = i7;
                        this.k = i7;
                        this.l = i7;
                        i7 = i9;
                        z = true;
                    } else {
                        if (c2 == '%') {
                            this.n = z;
                        } else if (c2 == ';') {
                            this.j = i7;
                            c = '\b';
                        } else if (c2 == '?') {
                            this.j = i7;
                            this.k = i7;
                            c = '\t';
                        }
                        i7 = i9;
                    }
                    break;
                case '\b':
                    if (c2 == '#') {
                        this.k = i7;
                        this.l = i7;
                        i7 = i9;
                        z = true;
                    } else {
                        if (c2 == '?') {
                            this.k = i7;
                            c = '\t';
                        }
                        i7 = i9;
                    }
                    break;
                case '\t':
                    if (c2 == '#') {
                        this.l = i7;
                    }
                    i7 = i9;
                    z = true;
                    break;
                case '\n':
                    throw new IllegalArgumentException("only '*'");
            }
        }
        int i14 = this.g;
        int i15 = this.f74i;
        if (i14 < i15) {
            this.h = tk.p.f(this.b, i14 + 1, (i15 - i14) - 1, 10);
        }
    }

    public void r(byte[] bArr, int i2, int i4) {
        this.c = null;
        this.n = false;
        this.b = bArr;
        int i5 = i2 + i4;
        this.m = i5;
        this.d = i2;
        this.f73e = i2;
        this.f = i2;
        this.g = i5;
        this.h = -1;
        this.f74i = i5;
        this.j = i5;
        this.k = i5;
        this.l = i5;
        int i7 = i2;
        char c = 4;
        while (i7 < i5) {
            char c2 = (char) (this.b[i7] & 255);
            int i8 = i7 + 1;
            if (c == 4) {
                if (c2 == ':') {
                    this.g = i7;
                    break;
                } else if (c2 == '[') {
                    c = 5;
                }
            } else if (c != 5) {
                continue;
            } else {
                if (c2 == '/') {
                    throw new IllegalArgumentException("No closing ']' for " + tk.o.h(this.b, i2, i4, tk.q.a));
                }
                if (c2 == ']') {
                    c = 4;
                }
            }
            i7 = i8;
        }
        int i9 = this.g;
        int i10 = this.f74i;
        if (i9 >= i10) {
            throw new IllegalArgumentException("No port");
        }
        this.h = tk.p.f(this.b, i9 + 1, (i10 - i9) - 1, 10);
        this.f74i = i2;
    }

    public void b(MultiMap multiMap) {
        if (this.k == this.l) {
            return;
        }
        this.o.f();
        byte[] bArr = this.b;
        int i2 = this.k;
        UrlEncoded.decodeUtf8To(bArr, i2 + 1, (this.l - i2) - 1, multiMap, this.o);
    }

    public void c(MultiMap multiMap, String str) throws UnsupportedEncodingException {
        if (this.k == this.l) {
            return;
        }
        if (str == null || tk.o.d(str)) {
            byte[] bArr = this.b;
            int i2 = this.k;
            UrlEncoded.decodeUtf8To(bArr, i2 + 1, (this.l - i2) - 1, multiMap);
        } else {
            byte[] bArr2 = this.b;
            int i4 = this.k;
            UrlEncoded.decodeTo(tk.o.h(bArr2, i4 + 1, (this.l - i4) - 1, str), multiMap, str);
        }
    }

    public String d() {
        int i2 = this.f74i;
        int i4 = this.m;
        if (i2 == i4) {
            return null;
        }
        return s(i2, i4 - i2);
    }

    public String e() {
        int i2 = this.f74i;
        int i4 = this.j;
        if (i2 == i4) {
            return null;
        }
        int i5 = i4 - i2;
        boolean z = false;
        while (i2 < this.j) {
            byte b = this.b[i2];
            if (b == 37) {
                if (!z) {
                    this.o.f();
                    s sVar = this.o;
                    byte[] bArr = this.b;
                    int i7 = this.f74i;
                    sVar.b(bArr, i7, i2 - i7);
                    z = true;
                }
                int i8 = i2 + 2;
                int i9 = this.j;
                if (i8 >= i9) {
                    throw new IllegalArgumentException("Bad % encoding: " + this);
                }
                byte[] bArr2 = this.b;
                int i10 = i2 + 1;
                if (bArr2[i10] == 117) {
                    i2 += 5;
                    if (i2 >= i9) {
                        throw new IllegalArgumentException("Bad %u encoding: " + this);
                    }
                    try {
                        this.o.h().append(new String(Character.toChars(tk.p.f(bArr2, i8, 4, 16))));
                    } catch (Exception e3) {
                        throw new RuntimeException(e3);
                    }
                } else {
                    this.o.a((byte) (tk.p.f(bArr2, i10, 2, 16) & 255));
                    i2 = i8;
                }
            } else if (z) {
                this.o.a(b);
            }
            i2++;
        }
        return !z ? s(this.f74i, i5) : this.o.toString();
    }

    public String f(String str) {
        int i2 = this.f74i;
        int i4 = this.j;
        byte[] bArr = null;
        if (i2 == i4) {
            return null;
        }
        int i5 = i4 - i2;
        int length = 0;
        while (true) {
            int i7 = this.j;
            if (i2 >= i7) {
                if (bArr != null) {
                    return tk.o.h(bArr, 0, length, str);
                }
                byte[] bArr2 = this.b;
                int i8 = this.f74i;
                return tk.o.h(bArr2, i8, i7 - i8, str);
            }
            byte[] bArr3 = this.b;
            byte b = bArr3[i2];
            if (b == 37) {
                if (bArr == null) {
                    bArr = new byte[i5];
                    System.arraycopy(bArr3, this.f74i, bArr, 0, length);
                }
                int i9 = i2 + 2;
                int i10 = this.j;
                if (i9 >= i10) {
                    throw new IllegalArgumentException("Bad % encoding: " + this);
                }
                byte[] bArr4 = this.b;
                int i11 = i2 + 1;
                if (bArr4[i11] == 117) {
                    i2 += 5;
                    if (i2 >= i10) {
                        throw new IllegalArgumentException("Bad %u encoding: " + this);
                    }
                    try {
                        byte[] bytes = new String(Character.toChars(tk.p.f(bArr4, i9, 4, 16))).getBytes(str);
                        System.arraycopy(bytes, 0, bArr, length, bytes.length);
                        length += bytes.length;
                    } catch (Exception e3) {
                        throw new RuntimeException(e3);
                    }
                } else {
                    bArr[length] = (byte) (tk.p.f(bArr4, i11, 2, 16) & 255);
                    i2 = i9;
                    length++;
                }
            } else if (bArr == null) {
                length++;
            } else {
                bArr[length] = b;
                length++;
            }
            i2++;
        }
    }

    public String g() {
        int i2 = this.f;
        int i4 = this.g;
        if (i2 == i4) {
            return null;
        }
        return s(i2, i4 - i2);
    }

    public String h() {
        int i2 = this.f74i;
        int i4 = this.j;
        if (i2 == i4) {
            return null;
        }
        return s(i2, i4 - i2);
    }

    public String i() {
        int i2 = this.f74i;
        int i4 = this.k;
        if (i2 == i4) {
            return null;
        }
        return s(i2, i4 - i2);
    }

    public int j() {
        return this.h;
    }

    public String k() {
        int i2 = this.k;
        int i4 = this.l;
        if (i2 == i4) {
            return null;
        }
        return s(i2 + 1, (i4 - i2) - 1);
    }

    public String l(String str) {
        int i2 = this.k;
        int i4 = this.l;
        if (i2 == i4) {
            return null;
        }
        return tk.o.h(this.b, i2 + 1, (i4 - i2) - 1, str);
    }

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
        return s(i2, (i4 - i2) - 1);
    }

    public boolean n() {
        return this.l > this.k;
    }

    public final String s(int i2, int i4) {
        this.o.f();
        this.o.b(this.b, i2, i4);
        return this.o.toString();
    }

    public String toString() {
        if (this.c == null) {
            int i2 = this.d;
            this.c = s(i2, this.m - i2);
        }
        return this.c;
    }

    public void o(String str) {
        byte[] bytes = str.getBytes();
        q(bytes, 0, bytes.length);
        this.c = str;
    }

    public n(String str) {
        this.c = str;
        try {
            byte[] bytes = str.getBytes("UTF-8");
            p(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException e3) {
            throw new RuntimeException(e3.getMessage());
        }
    }

    public n(URI uri) {
        o(uri.toASCIIString());
    }
}
