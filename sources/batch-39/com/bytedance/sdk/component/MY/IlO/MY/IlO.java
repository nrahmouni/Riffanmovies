package com.bytedance.sdk.component.MY.IlO.MY;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class IlO implements EO, MY, Cloneable, ByteChannel {
    private static final byte[] EO = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    public Cc IlO;
    public long MY;

    public String EO() {
        try {
            return IlO(this.MY, DmF.IlO);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public boolean IlO() {
        return this.MY == 0;
    }

    public byte MY() {
        long j2 = this.MY;
        if (j2 == 0) {
            throw new IllegalStateException("size == 0");
        }
        Cc cc2 = this.IlO;
        int i = cc2.MY;
        int i2 = cc2.EO;
        int i3 = i + 1;
        byte b = cc2.IlO[i];
        this.MY = j2 - 1;
        if (i3 == i2) {
            this.IlO = cc2.MY();
            vCE.IlO(cc2);
        } else {
            cc2.MY = i3;
        }
        return b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IlO)) {
            return false;
        }
        IlO ilO = (IlO) obj;
        long j2 = this.MY;
        if (j2 != ilO.MY) {
            return false;
        }
        long j3 = 0;
        if (j2 == 0) {
            return true;
        }
        Cc cc2 = this.IlO;
        Cc cc3 = ilO.IlO;
        int i = cc2.MY;
        int i2 = cc3.MY;
        while (j3 < this.MY) {
            long jMin = Math.min(cc2.EO - i, cc3.EO - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (cc2.IlO[i] != cc3.IlO[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == cc2.EO) {
                cc2 = cc2.vCE;
                i = cc2.MY;
            }
            if (i2 == cc3.EO) {
                cc3 = cc3.vCE;
                i2 = cc3.MY;
            }
            j3 += jMin;
        }
        return true;
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    /* JADX INFO: renamed from: tV, reason: merged with bridge method [inline-methods] */
    public IlO clone() {
        IlO ilO = new IlO();
        if (this.MY == 0) {
            return ilO;
        }
        Cc ccIlO = this.IlO.IlO();
        ilO.IlO = ccIlO;
        ccIlO.Bc = ccIlO;
        ccIlO.vCE = ccIlO;
        Cc cc2 = this.IlO;
        while (true) {
            cc2 = cc2.vCE;
            if (cc2 == this.IlO) {
                ilO.MY = this.MY;
                return ilO;
            }
            ilO.IlO.Bc.IlO(cc2.IlO());
        }
    }

    public final tV Cc() {
        long j2 = this.MY;
        if (j2 <= 2147483647L) {
            return tV((int) j2);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.MY);
    }

    public String IlO(long j2, Charset charset) throws EOFException {
        DmF.IlO(this.MY, 0L, j2);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j2 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j2)));
        }
        if (j2 == 0) {
            return "";
        }
        Cc cc2 = this.IlO;
        int i = cc2.MY;
        if (((long) i) + j2 > cc2.EO) {
            return new String(IlO(j2), charset);
        }
        String str = new String(cc2.IlO, i, (int) j2, charset);
        int i2 = (int) (((long) cc2.MY) + j2);
        cc2.MY = i2;
        this.MY -= j2;
        if (i2 == cc2.EO) {
            this.IlO = cc2.MY();
            vCE.IlO(cc2);
        }
        return str;
    }

    public int hashCode() {
        Cc cc2 = this.IlO;
        if (cc2 == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = cc2.EO;
            for (int i3 = cc2.MY; i3 < i2; i3++) {
                i = (i * 31) + cc2.IlO[i3];
            }
            cc2 = cc2.vCE;
        } while (cc2 != this.IlO);
        return i;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        Cc cc2 = this.IlO;
        if (cc2 == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), cc2.EO - cc2.MY);
        byteBuffer.put(cc2.IlO, cc2.MY, iMin);
        int i = cc2.MY + iMin;
        cc2.MY = i;
        this.MY -= (long) iMin;
        if (i == cc2.EO) {
            this.IlO = cc2.MY();
            vCE.IlO(cc2);
        }
        return iMin;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            Cc ccEO = EO(1);
            int iMin = Math.min(i, 8192 - ccEO.EO);
            byteBuffer.get(ccEO.IlO, ccEO.EO, iMin);
            i -= iMin;
            ccEO.EO += iMin;
        }
        this.MY += (long) iRemaining;
        return iRemaining;
    }

    public Cc EO(int i) {
        if (i > 0 && i <= 8192) {
            Cc cc2 = this.IlO;
            if (cc2 == null) {
                Cc ccIlO = vCE.IlO();
                this.IlO = ccIlO;
                ccIlO.Bc = ccIlO;
                ccIlO.vCE = ccIlO;
                return ccIlO;
            }
            Cc cc3 = cc2.Bc;
            return (cc3.EO + i > 8192 || !cc3.Cc) ? cc3.IlO(vCE.IlO()) : cc3;
        }
        throw new IllegalArgumentException();
    }

    public String toString() {
        return Cc().toString();
    }

    public final tV tV(int i) {
        if (i == 0) {
            return tV.EO;
        }
        return new Bc(this, i);
    }

    public IlO MY(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j2 = i2;
            DmF.IlO(bArr.length, i, j2);
            int i3 = i2 + i;
            while (i < i3) {
                Cc ccEO = EO(1);
                int iMin = Math.min(i3 - i, 8192 - ccEO.EO);
                System.arraycopy(bArr, i, ccEO.IlO, ccEO.EO, iMin);
                i += iMin;
                ccEO.EO += iMin;
            }
            this.MY += j2;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    public byte[] IlO(long j2) throws EOFException {
        DmF.IlO(this.MY, 0L, j2);
        if (j2 <= 2147483647L) {
            byte[] bArr = new byte[(int) j2];
            IlO(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j2)));
    }

    public void IlO(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iIlO = IlO(bArr, i, bArr.length - i);
            if (iIlO == -1) {
                throw new EOFException();
            }
            i += iIlO;
        }
    }

    public IlO MY(int i) {
        Cc ccEO = EO(1);
        byte[] bArr = ccEO.IlO;
        int i2 = ccEO.EO;
        ccEO.EO = i2 + 1;
        bArr[i2] = (byte) i;
        this.MY++;
        return this;
    }

    public int IlO(byte[] bArr, int i, int i2) {
        DmF.IlO(bArr.length, i, i2);
        Cc cc2 = this.IlO;
        if (cc2 == null) {
            return -1;
        }
        int iMin = Math.min(i2, cc2.EO - cc2.MY);
        System.arraycopy(cc2.IlO, cc2.MY, bArr, i, iMin);
        int i3 = cc2.MY + iMin;
        cc2.MY = i3;
        this.MY -= (long) iMin;
        if (i3 == cc2.EO) {
            this.IlO = cc2.MY();
            vCE.IlO(cc2);
        }
        return iMin;
    }

    public IlO MY(long j2) {
        if (j2 == 0) {
            return MY(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j2)) / 4) + 1;
        Cc ccEO = EO(iNumberOfTrailingZeros);
        byte[] bArr = ccEO.IlO;
        int i = ccEO.EO;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = EO[(int) (15 & j2)];
            j2 >>>= 4;
        }
        ccEO.EO += iNumberOfTrailingZeros;
        this.MY += (long) iNumberOfTrailingZeros;
        return this;
    }

    public IlO IlO(String str) {
        return IlO(str, 0, str.length());
    }

    public IlO IlO(String str, int i, int i2) {
        char cCharAt;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 >= i) {
            if (i2 > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
            }
            while (i < i2) {
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 < 128) {
                    Cc ccEO = EO(1);
                    byte[] bArr = ccEO.IlO;
                    int i3 = ccEO.EO - i;
                    int iMin = Math.min(i2, 8192 - i3);
                    int i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt2;
                    while (true) {
                        i = i4;
                        if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                            break;
                        }
                        i4 = i + 1;
                        bArr[i + i3] = (byte) cCharAt;
                    }
                    int i5 = ccEO.EO;
                    int i6 = (i3 + i) - i5;
                    ccEO.EO = i5 + i6;
                    this.MY += (long) i6;
                } else {
                    if (cCharAt2 < 2048) {
                        MY((cCharAt2 >> 6) | 192);
                        MY((cCharAt2 & '?') | 128);
                    } else if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                        int i7 = i + 1;
                        char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                        if (cCharAt2 <= 56319 && cCharAt3 >= 56320 && cCharAt3 <= 57343) {
                            int i8 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                            MY((i8 >> 18) | 240);
                            MY(((i8 >> 12) & 63) | 128);
                            MY(((i8 >> 6) & 63) | 128);
                            MY((i8 & 63) | 128);
                            i += 2;
                        } else {
                            MY(63);
                            i = i7;
                        }
                    } else {
                        MY((cCharAt2 >> '\f') | 224);
                        MY(((cCharAt2 >> 6) & 63) | 128);
                        MY((cCharAt2 & '?') | 128);
                    }
                    i++;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }

    public IlO IlO(int i) {
        if (i < 128) {
            MY(i);
        } else if (i < 2048) {
            MY((i >> 6) | 192);
            MY((i & 63) | 128);
        } else if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                MY(63);
            } else {
                MY((i >> 12) | 224);
                MY(((i >> 6) & 63) | 128);
                MY((i & 63) | 128);
            }
        } else if (i <= 1114111) {
            MY((i >> 18) | 240);
            MY(((i >> 12) & 63) | 128);
            MY(((i >> 6) & 63) | 128);
            MY((i & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    public IlO IlO(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 >= i) {
            if (i2 > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
            }
            if (charset != null) {
                if (charset.equals(DmF.IlO)) {
                    return IlO(str, i, i2);
                }
                byte[] bytes = str.substring(i, i2).getBytes(charset);
                return MY(bytes, 0, bytes.length);
            }
            throw new IllegalArgumentException("charset == null");
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }
}
