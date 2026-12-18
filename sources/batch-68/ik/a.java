package ik;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import tk.p;

/* JADX INFO: compiled from: AbstractBuffer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class a implements d {
    public static final vk.c k = vk.b.a(a.class);
    public static final boolean l = Boolean.getBoolean("org.eclipse.jetty.io.AbstractBuffer.boundsChecking");
    public int a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public String i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public m f34j;

    public boolean I(d dVar) {
        int i;
        if (dVar == this) {
            return true;
        }
        if (dVar.length() != length()) {
            return false;
        }
        int i3 = this.e;
        if (i3 != 0 && (dVar instanceof a) && (i = ((a) dVar).e) != 0 && i3 != i) {
            return false;
        }
        int index = getIndex();
        int iP = dVar.P();
        byte[] bArrS = S();
        byte[] bArrS2 = dVar.S();
        if (bArrS != null && bArrS2 != null) {
            int iP2 = P();
            while (true) {
                int i4 = iP2 - 1;
                if (iP2 <= index) {
                    break;
                }
                byte b = bArrS[i4];
                iP--;
                byte b2 = bArrS2[iP];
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
                iP2 = i4;
            }
        } else {
            int iP3 = P();
            while (true) {
                int i5 = iP3 - 1;
                if (iP3 <= index) {
                    break;
                }
                byte bN = N(i5);
                iP--;
                byte bN2 = dVar.N(iP);
                if (bN != bN2) {
                    if (97 <= bN && bN <= 122) {
                        bN = (byte) ((bN - 97) + 65);
                    }
                    if (97 <= bN2 && bN2 <= 122) {
                        bN2 = (byte) ((bN2 - 97) + 65);
                    }
                    if (bN != bN2) {
                        return false;
                    }
                }
                iP3 = i5;
            }
        }
        return true;
    }

    public int J(int i, byte[] bArr, int i3, int i4) {
        int i5 = 0;
        this.e = 0;
        if (i + i4 > b0()) {
            i4 = b0() - i;
        }
        byte[] bArrS = S();
        if (bArrS != null) {
            System.arraycopy(bArr, i3, bArrS, i, i4);
        } else {
            while (i5 < i4) {
                E(i, bArr[i3]);
                i5++;
                i++;
                i3++;
            }
        }
        return i4;
    }

    public String M(Charset charset) {
        try {
            byte[] bArrS = S();
            return bArrS != null ? new String(bArrS, getIndex(), length(), charset) : new String(D(), 0, length(), charset);
        } catch (Exception e) {
            k.e(e);
            return new String(D(), 0, length());
        }
    }

    public int a0(int i, d dVar) {
        int i3 = 0;
        this.e = 0;
        int length = dVar.length();
        if (i + length > b0()) {
            length = b0() - i;
        }
        byte[] bArrS = dVar.S();
        byte[] bArrS2 = S();
        if (bArrS != null && bArrS2 != null) {
            System.arraycopy(bArrS, dVar.getIndex(), bArrS2, i, length);
        } else if (bArrS != null) {
            int index = dVar.getIndex();
            while (i3 < length) {
                E(i, bArrS[index]);
                i3++;
                i++;
                index++;
            }
        } else if (bArrS2 != null) {
            int index2 = dVar.getIndex();
            while (i3 < length) {
                bArrS2[i] = dVar.N(index2);
                i3++;
                i++;
                index2++;
            }
        } else {
            int index3 = dVar.getIndex();
            while (i3 < length) {
                E(i, dVar.N(index3));
                i3++;
                i++;
                index3++;
            }
        }
        return length;
    }

    public d buffer() {
        return this;
    }

    public void clear() {
        Q(-1);
        e0(0);
        T(0);
    }

    public boolean equals(Object obj) {
        int i;
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if ((this instanceof d.a) || (dVar instanceof d.a)) {
            return I(dVar);
        }
        if (dVar.length() != length()) {
            return false;
        }
        int i3 = this.e;
        if (i3 != 0 && (obj instanceof a) && (i = ((a) obj).e) != 0 && i3 != i) {
            return false;
        }
        int index = getIndex();
        int iP = dVar.P();
        int iP2 = P();
        while (true) {
            int i4 = iP2 - 1;
            if (iP2 <= index) {
                return true;
            }
            iP--;
            if (N(i4) != dVar.N(iP)) {
                return false;
            }
            iP2 = i4;
        }
    }

    public byte get() {
        int i = this.c;
        this.c = i + 1;
        return N(i);
    }

    public String toString() {
        if (!V()) {
            return new String(D(), 0, length());
        }
        if (this.i == null) {
            this.i = new String(D(), 0, length());
        }
        return this.i;
    }

    public d K(int i, int i3) {
        m mVar = this.f34j;
        if (mVar == null) {
            this.f34j = new m(this, -1, i, i + i3, isReadOnly() ? 1 : 2);
        } else {
            mVar.update(buffer());
            this.f34j.Q(-1);
            this.f34j.e0(0);
            this.f34j.T(i3 + i);
            this.f34j.e0(i);
        }
        return this.f34j;
    }

    public String L() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        sb.append(super.hashCode());
        sb.append(",");
        sb.append(buffer().hashCode());
        sb.append(",m=");
        sb.append(c0());
        sb.append(",g=");
        sb.append(getIndex());
        sb.append(",p=");
        sb.append(P());
        sb.append(",c=");
        sb.append(b0());
        sb.append("]={");
        if (c0() >= 0) {
            for (int iC0 = c0(); iC0 < getIndex(); iC0++) {
                p.g(N(iC0), sb);
            }
            sb.append("}{");
        }
        int i = 0;
        int index = getIndex();
        while (index < P()) {
            p.g(N(index), sb);
            int i3 = i + 1;
            if (i == 50 && P() - index > 20) {
                sb.append(" ... ");
                index = P() - 20;
            }
            index++;
            i = i3;
        }
        sb.append('}');
        return sb.toString();
    }

    public void O() {
        Q(this.c - 1);
    }

    public final int P() {
        return this.d;
    }

    public void Q(int i) {
        this.h = i;
    }

    public void T(int i) {
        this.d = i;
        this.e = 0;
    }

    public boolean V() {
        return this.a <= 0;
    }

    public int c0() {
        return this.h;
    }

    public boolean d0() {
        return this.b;
    }

    public void e0(int i) {
        this.c = i;
        this.e = 0;
    }

    public d get(int i) {
        int index = getIndex();
        d dVarK = K(index, i);
        e0(index + i);
        return dVarK;
    }

    public final int getIndex() {
        return this.c;
    }

    public boolean hasContent() {
        return this.d > this.c;
    }

    public int hashCode() {
        if (this.e == 0 || this.f != this.c || this.g != this.d) {
            int index = getIndex();
            byte[] bArrS = S();
            if (bArrS != null) {
                int iP = P();
                while (true) {
                    int i = iP - 1;
                    if (iP <= index) {
                        break;
                    }
                    byte b = bArrS[i];
                    if (97 <= b && b <= 122) {
                        b = (byte) ((b - 97) + 65);
                    }
                    this.e = (this.e * 31) + b;
                    iP = i;
                }
            } else {
                int iP2 = P();
                while (true) {
                    int i3 = iP2 - 1;
                    if (iP2 <= index) {
                        break;
                    }
                    byte bN = N(i3);
                    if (97 <= bN && bN <= 122) {
                        bN = (byte) ((bN - 97) + 65);
                    }
                    this.e = (this.e * 31) + bN;
                    iP2 = i3;
                }
            }
            if (this.e == 0) {
                this.e = -1;
            }
            this.f = this.c;
            this.g = this.d;
        }
        return this.e;
    }

    public boolean isReadOnly() {
        return this.a <= 1;
    }

    public int length() {
        return this.d - this.c;
    }

    public byte peek() {
        return N(this.c);
    }

    public a(int i, boolean z) {
        if (i == 0 && z) {
            throw new IllegalArgumentException("IMMUTABLE && VOLATILE");
        }
        Q(-1);
        this.a = i;
        this.b = z;
    }

    public byte[] D() {
        int length = length();
        byte[] bArr = new byte[length];
        byte[] bArrS = S();
        if (bArrS != null) {
            System.arraycopy(bArrS, getIndex(), bArr, 0, length);
        } else {
            F(getIndex(), bArr, 0, length());
        }
        return bArr;
    }

    public int G(InputStream inputStream, int i) throws IOException {
        byte[] bArrS = S();
        int iH = H();
        if (iH <= i) {
            i = iH;
        }
        if (bArrS != null) {
            int i3 = inputStream.read(bArrS, this.d, i);
            if (i3 > 0) {
                this.d += i3;
            }
            return i3;
        }
        int i4 = 1024;
        if (i <= 1024) {
            i4 = i;
        }
        byte[] bArr = new byte[i4];
        while (i > 0) {
            int i5 = inputStream.read(bArr, 0, i4);
            if (i5 < 0) {
                return -1;
            }
            b(bArr, 0, i5);
            i -= i5;
        }
        return 0;
    }

    public int H() {
        return b0() - this.d;
    }

    public int R(d dVar) {
        int iP = P();
        int iA0 = a0(iP, dVar);
        T(iP + iA0);
        return iA0;
    }

    public int U(byte[] bArr) {
        int iP = P();
        int iJ = J(iP, bArr, 0, bArr.length);
        T(iP + iJ);
        return iJ;
    }

    public int X(byte[] bArr, int i, int i3) {
        int index = getIndex();
        int length = length();
        if (length == 0) {
            return -1;
        }
        if (i3 > length) {
            i3 = length;
        }
        int iF = F(index, bArr, i, i3);
        if (iF > 0) {
            e0(index + iF);
        }
        return iF;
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
                byte[] bArrS = S();
                int iP = P() - index;
                if (iP > 0) {
                    if (bArrS != null) {
                        System.arraycopy(S(), index, S(), 0, iP);
                    } else {
                        a0(0, K(index, iP));
                    }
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

    public d Z() {
        return c((getIndex() - c0()) - 1);
    }

    public h a(int i) {
        d dVarBuffer = buffer();
        if (!(this instanceof d.a) && !(dVarBuffer instanceof d.a)) {
            return new h(D(), 0, length(), i);
        }
        return new h.a(D(), 0, length(), i);
    }

    public int b(byte[] bArr, int i, int i3) {
        int iP = P();
        int iJ = J(iP, bArr, i, i3);
        T(iP + iJ);
        return iJ;
    }

    public d c(int i) {
        if (c0() < 0) {
            return null;
        }
        d dVarK = K(c0(), i);
        Q(-1);
        return dVarK;
    }

    public d f0() {
        if (V()) {
            return this;
        }
        return a(0);
    }

    public void put(byte b) {
        int iP = P();
        E(iP, b);
        T(iP + 1);
    }

    public int skip(int i) {
        if (length() < i) {
            i = length();
        }
        e0(getIndex() + i);
        return i;
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        int i;
        byte[] bArrS = S();
        if (bArrS != null) {
            outputStream.write(bArrS, getIndex(), length());
        } else {
            int length = length();
            int i3 = 1024;
            if (length <= 1024) {
                i3 = length;
            }
            byte[] bArr = new byte[i3];
            int i4 = this.c;
            while (length > 0) {
                if (length > i3) {
                    i = i3;
                } else {
                    i = length;
                }
                int iF = F(i4, bArr, 0, i);
                outputStream.write(bArr, 0, iF);
                i4 += iF;
                length -= iF;
            }
        }
        clear();
    }

    public String toString(String str) {
        try {
            byte[] bArrS = S();
            if (bArrS != null) {
                return new String(bArrS, getIndex(), length(), str);
            }
            return new String(D(), 0, length(), str);
        } catch (Exception e) {
            k.e(e);
            return new String(D(), 0, length());
        }
    }
}
