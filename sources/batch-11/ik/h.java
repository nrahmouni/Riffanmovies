package ik;

import io.bidmachine.media3.datasource.cache.CacheWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import tk.o;

/* JADX INFO: compiled from: ByteArrayBuffer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class h extends ik.a {
    public static final int n = Integer.getInteger("org.eclipse.jetty.io.ByteArrayBuffer.MAX_WRITE", CacheWriter.DEFAULT_BUFFER_SIZE_BYTES).intValue();
    public final byte[] m;

    /* JADX INFO: compiled from: ByteArrayBuffer.java */
    public static class a extends h implements d.a {
        public a(String str) {
            super(str);
        }

        public a(byte[] bArr, int i, int i2, int i3) {
            super(bArr, i, i2, i3);
        }

        @Override // ik.h
        public boolean equals(Object obj) {
            return (obj instanceof d) && I((d) obj);
        }
    }

    public h(int i, int i2, boolean z) {
        this(new byte[i], 0, 0, i2, z);
    }

    public boolean I(d dVar) {
        int i;
        if (dVar == this) {
            return true;
        }
        if (dVar == null || dVar.length() != length()) {
            return false;
        }
        int i2 = ((ik.a) this).e;
        if (i2 != 0 && (dVar instanceof ik.a) && (i = ((ik.a) dVar).e) != 0 && i2 != i) {
            return false;
        }
        int index = getIndex();
        int iP = dVar.P();
        byte[] bArrS = dVar.S();
        if (bArrS != null) {
            int iP2 = P();
            while (true) {
                int i3 = iP2 - 1;
                if (iP2 <= index) {
                    break;
                }
                byte b = this.m[i3];
                iP--;
                byte b2 = bArrS[iP];
                if (b != b2) {
                    if (97 <= b && b <= 122) {
                        b = (byte) ((b - 97) + 65);
                    }
                    if (97 <= b2 && b2 <= 122) {
                        b2 = (byte) ((b2 - 97) + 65);
                    }
                    if (b != b2) {
                        return false;
                    }
                }
                iP2 = i3;
            }
        } else {
            int iP3 = P();
            while (true) {
                int i5 = iP3 - 1;
                if (iP3 <= index) {
                    break;
                }
                byte b3 = this.m[i5];
                iP--;
                byte bN = dVar.N(iP);
                if (b3 != bN) {
                    if (97 <= b3 && b3 <= 122) {
                        b3 = (byte) ((b3 - 97) + 65);
                    }
                    if (97 <= bN && bN <= 122) {
                        bN = (byte) ((bN - 97) + 65);
                    }
                    if (b3 != bN) {
                        return false;
                    }
                }
                iP3 = i5;
            }
        }
        return true;
    }

    public int J(int i, byte[] bArr, int i2, int i3) {
        ((ik.a) this).e = 0;
        if (i + i3 > b0()) {
            i3 = b0() - i;
        }
        System.arraycopy(bArr, i2, this.m, i, i3);
        return i3;
    }

    public int a0(int i, d dVar) {
        int i2 = 0;
        ((ik.a) this).e = 0;
        int length = dVar.length();
        if (i + length > b0()) {
            length = b0() - i;
        }
        byte[] bArrS = dVar.S();
        if (bArrS != null) {
            System.arraycopy(bArrS, dVar.getIndex(), this.m, i, length);
        } else {
            int index = dVar.getIndex();
            while (i2 < length) {
                this.m[i] = dVar.N(index);
                i2++;
                i++;
                index++;
            }
        }
        return length;
    }

    public boolean equals(Object obj) {
        int i;
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof d)) {
            return false;
        }
        if (obj instanceof d.a) {
            return I((d) obj);
        }
        d dVar = (d) obj;
        if (dVar.length() != length()) {
            return false;
        }
        int i2 = ((ik.a) this).e;
        if (i2 != 0 && (obj instanceof ik.a) && (i = ((ik.a) obj).e) != 0 && i2 != i) {
            return false;
        }
        int index = getIndex();
        int iP = dVar.P();
        int iP2 = P();
        while (true) {
            int i3 = iP2 - 1;
            if (iP2 <= index) {
                return true;
            }
            iP--;
            if (this.m[i3] != dVar.N(iP)) {
                return false;
            }
            iP2 = i3;
        }
    }

    public h(byte[] bArr) {
        this(bArr, 0, bArr.length, 2);
    }

    public void E(int i, byte b) {
        this.m[i] = b;
    }

    public int F(int i, byte[] bArr, int i2, int i3) {
        if ((i + i3 > b0() && (i3 = b0() - i) == 0) || i3 < 0) {
            return -1;
        }
        System.arraycopy(this.m, i, bArr, i2, i3);
        return i3;
    }

    public int G(InputStream inputStream, int i) throws IOException {
        if (i < 0 || i > H()) {
            i = H();
        }
        int iP = P();
        int i2 = 0;
        int i3 = i;
        int i5 = 0;
        while (i2 < i) {
            i5 = inputStream.read(this.m, iP, i3);
            if (i5 < 0) {
                break;
            }
            if (i5 > 0) {
                iP += i5;
                i2 += i5;
                i3 -= i5;
                T(iP);
            }
            if (inputStream.available() <= 0) {
                break;
            }
        }
        if (i5 >= 0 || i2 != 0) {
            return i2;
        }
        return -1;
    }

    public int H() {
        return this.m.length - ((ik.a) this).d;
    }

    public byte N(int i) {
        return this.m[i];
    }

    public byte[] S() {
        return this.m;
    }

    public int b0() {
        return this.m.length;
    }

    public byte get() {
        byte[] bArr = this.m;
        int i = ((ik.a) this).c;
        ((ik.a) this).c = i + 1;
        return bArr[i];
    }

    public int hashCode() {
        if (((ik.a) this).e == 0 || ((ik.a) this).f != ((ik.a) this).c || ((ik.a) this).g != ((ik.a) this).d) {
            int index = getIndex();
            int iP = P();
            while (true) {
                int i = iP - 1;
                if (iP <= index) {
                    break;
                }
                byte b = this.m[i];
                if (97 <= b && b <= 122) {
                    b = (byte) ((b - 97) + 65);
                }
                ((ik.a) this).e = (((ik.a) this).e * 31) + b;
                iP = i;
            }
            if (((ik.a) this).e == 0) {
                ((ik.a) this).e = -1;
            }
            ((ik.a) this).f = ((ik.a) this).c;
            ((ik.a) this).g = ((ik.a) this).d;
        }
        return ((ik.a) this).e;
    }

    public h(byte[] bArr, int i, int i2) {
        this(bArr, i, i2, 2);
    }

    public void Y() {
        int index;
        if (!isReadOnly()) {
            if (c0() >= 0) {
                index = c0();
            } else {
                index = getIndex();
            }
            if (index > 0) {
                int iP = P() - index;
                if (iP > 0) {
                    byte[] bArr = this.m;
                    System.arraycopy(bArr, index, bArr, 0, iP);
                }
                if (c0() > 0) {
                    Q(c0() - index);
                }
                e0(getIndex() - index);
                T(P() - index);
                return;
            }
            return;
        }
        throw new IllegalStateException("READONLY");
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        int length = length();
        int i = n;
        if (i > 0 && length > i) {
            int index = getIndex();
            while (length > 0) {
                int i2 = n;
                if (length <= i2) {
                    i2 = length;
                }
                outputStream.write(this.m, index, i2);
                index += i2;
                length -= i2;
            }
        } else {
            outputStream.write(this.m, getIndex(), length);
        }
        if (!V()) {
            clear();
        }
    }

    public h(byte[] bArr, int i, int i2, int i3) {
        super(2, false);
        this.m = bArr;
        T(i2 + i);
        e0(i);
        ((ik.a) this).a = i3;
    }

    public h(byte[] bArr, int i, int i2, int i3, boolean z) {
        super(2, z);
        this.m = bArr;
        T(i2 + i);
        e0(i);
        ((ik.a) this).a = i3;
    }

    public h(int i) {
        this(new byte[i], 0, 0, 2);
        T(0);
    }

    public h(String str) {
        super(2, false);
        byte[] bArrC = o.c(str);
        this.m = bArrC;
        e0(0);
        T(bArrC.length);
        ((ik.a) this).a = 0;
        ((ik.a) this).i = str;
    }

    public h(String str, String str2) throws UnsupportedEncodingException {
        super(2, false);
        byte[] bytes = str.getBytes(str2);
        this.m = bytes;
        e0(0);
        T(bytes.length);
        ((ik.a) this).a = 0;
        ((ik.a) this).i = str;
    }
}
