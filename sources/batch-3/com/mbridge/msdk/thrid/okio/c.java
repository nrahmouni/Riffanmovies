package com.mbridge.msdk.thrid.okio;

import androidx.annotation.Nullable;
import com.google.android.material.progressindicator.BaseProgressIndicator;
import com.google.common.collect.MapMakerInternalMap;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: Buffer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c implements e, d, Cloneable, ByteChannel {
    private static final byte[] c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    @Nullable
    public o a;
    public long b;

    /* JADX INFO: compiled from: Buffer.java */
    public class a extends InputStream {
        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            c cVar = c.this;
            if (cVar.b > 0) {
                return cVar.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            }
            return -1;
        }

        public a() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(c.this.b, 2147483647L);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            return c.this.read(bArr, i, i2);
        }

        public String toString() {
            return c.this + ".inputStream()";
        }
    }

    public c a() {
        return this;
    }

    public f b(long j) throws EOFException {
        return new f(c(j));
    }

    public String c() throws EOFException {
        return d(Long.MAX_VALUE);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    public String d(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: " + j);
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jA = a((byte) 10, 0L, j2);
        if (jA != -1) {
            return h(jA);
        }
        if (j2 < size() && f(j2 - 1) == 13 && f(j2) == 10) {
            return h(j2);
        }
        c cVar = new c();
        a(cVar, 0L, Math.min(32L, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j) + " content=" + cVar.o().b() + (char) 8230);
    }

    public void e(long j) throws EOFException {
        if (this.b < j) {
            throw new EOFException();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        long j = this.b;
        if (j != cVar.b) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        o oVar = this.a;
        o oVar2 = cVar.a;
        int i = oVar.b;
        int i2 = oVar2.b;
        while (j2 < this.b) {
            long jMin = Math.min(oVar.c - i, oVar2.c - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (oVar.a[i] != oVar2.a[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == oVar.c) {
                oVar = oVar.f;
                i = oVar.b;
            }
            if (i2 == oVar2.c) {
                oVar2 = oVar2.f;
                i2 = oVar2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    public boolean f() {
        return this.b == 0;
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    public short g() {
        return u.a(readShort());
    }

    public long i() {
        int i;
        int i2;
        if (this.b == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i3 = 0;
        boolean z = false;
        long j = 0;
        do {
            o oVar = this.a;
            byte[] bArr = oVar.a;
            int i4 = oVar.b;
            int i5 = oVar.c;
            while (i4 < i5) {
                byte b = bArr[i4];
                if (b < 48 || b > 57) {
                    if (b >= 97 && b <= 102) {
                        i = b - 97;
                    } else {
                        if (b < 65 || b > 70) {
                            if (i3 != 0) {
                                z = true;
                                break;
                            }
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Integer.toHexString(b));
                        }
                        i = b - 65;
                    }
                    i2 = i + 10;
                } else {
                    i2 = b - 48;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    throw new NumberFormatException("Number too large: " + new c().a(j).writeByte((int) b).p());
                }
                j = (j << 4) | ((long) i2);
                i4++;
                i3++;
            }
            if (i4 == i5) {
                this.a = oVar.b();
                p.a(oVar);
            } else {
                oVar.b = i4;
            }
            if (z) {
                break;
            }
        } while (this.a != null);
        this.b -= (long) i3;
        return j;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public int read(byte[] bArr, int i, int i2) {
        u.a(bArr.length, i, i2);
        o oVar = this.a;
        if (oVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, oVar.c - oVar.b);
        System.arraycopy(oVar.a, oVar.b, bArr, i, iMin);
        int i3 = oVar.b + iMin;
        oVar.b = i3;
        this.b -= (long) iMin;
        if (i3 == oVar.c) {
            this.a = oVar.b();
            p.a(oVar);
        }
        return iMin;
    }

    public void readFully(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public c a(String str) {
        return a(str, 0, str.length());
    }

    public byte[] c(long j) throws EOFException {
        u.a(this.b, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            readFully(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
    }

    public int e() {
        return u.a(readInt());
    }

    public final byte f(long j) {
        u.a(this.b, j, 1L);
        long j2 = this.b;
        if (j2 - j > j) {
            o oVar = this.a;
            while (true) {
                int i = oVar.c;
                int i2 = oVar.b;
                long j3 = i - i2;
                if (j < j3) {
                    return oVar.a[i2 + ((int) j)];
                }
                j -= j3;
                oVar = oVar.f;
            }
        } else {
            long j4 = j - j2;
            o oVar2 = this.a.g;
            while (true) {
                int i3 = oVar2.c;
                int i4 = oVar2.b;
                j4 += (long) (i3 - i4);
                if (j4 >= 0) {
                    return oVar2.a[i4 + ((int) j4)];
                }
                oVar2 = oVar2.g;
            }
        }
    }

    public String g(long j) throws EOFException {
        return a(j, u.a);
    }

    public String h(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (f(j2) == 13) {
                String strG = g(j2);
                skip(2L);
                return strG;
            }
        }
        String strG2 = g(j);
        skip(1L);
        return strG2;
    }

    public int hashCode() {
        o oVar = this.a;
        if (oVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = oVar.c;
            for (int i3 = oVar.b; i3 < i2; i3++) {
                i = (i * 31) + oVar.a[i3];
            }
            oVar = oVar.f;
        } while (oVar != this.a);
        return i;
    }

    public InputStream j() {
        return new a();
    }

    public final void k() {
        try {
            skip(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX INFO: renamed from: l, reason: from bridge method before code generation */
    public c clone() {
        c cVar = new c();
        if (this.b == 0) {
            return cVar;
        }
        o oVarC = this.a.c();
        cVar.a = oVarC;
        oVarC.g = oVarC;
        oVarC.f = oVarC;
        for (o oVar = this.a.f; oVar != this.a; oVar = oVar.f) {
            cVar.a.g.a(oVar.c());
        }
        cVar.b = this.b;
        return cVar;
    }

    public final long m() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        o oVar = this.a.g;
        int i = oVar.c;
        return (i >= 8192 || !oVar.e) ? j : j - ((long) (i - oVar.b));
    }

    public byte[] n() {
        try {
            return c(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public f o() {
        return new f(n());
    }

    public String p() {
        try {
            return a(this.b, u.a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public final f q() {
        long j = this.b;
        if (j <= 2147483647L) {
            return a((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.b);
    }

    public byte readByte() {
        long j = this.b;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        o oVar = this.a;
        int i = oVar.b;
        int i2 = oVar.c;
        int i3 = i + 1;
        byte b = oVar.a[i];
        this.b = j - 1;
        if (i3 == i2) {
            this.a = oVar.b();
            p.a(oVar);
        } else {
            oVar.b = i3;
        }
        return b;
    }

    public int readInt() {
        long j = this.b;
        if (j < 4) {
            throw new IllegalStateException("size < 4: " + this.b);
        }
        o oVar = this.a;
        int i = oVar.b;
        int i2 = oVar.c;
        if (i2 - i < 4) {
            return ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        }
        byte[] bArr = oVar.a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        this.b = j - 4;
        if (i8 == i2) {
            this.a = oVar.b();
            p.a(oVar);
        } else {
            oVar.b = i8;
        }
        return i9;
    }

    public short readShort() {
        long j = this.b;
        if (j < 2) {
            throw new IllegalStateException("size < 2: " + this.b);
        }
        o oVar = this.a;
        int i = oVar.b;
        int i2 = oVar.c;
        if (i2 - i < 2) {
            return (short) (((readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        }
        byte[] bArr = oVar.a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        this.b = j - 2;
        if (i4 == i2) {
            this.a = oVar.b();
            p.a(oVar);
        } else {
            oVar.b = i4;
        }
        return (short) i5;
    }

    public final long size() {
        return this.b;
    }

    public void skip(long j) throws EOFException {
        while (j > 0) {
            o oVar = this.a;
            if (oVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, oVar.c - oVar.b);
            long j2 = iMin;
            this.b -= j2;
            j -= j2;
            o oVar2 = this.a;
            int i = oVar2.b + iMin;
            oVar2.b = i;
            if (i == oVar2.c) {
                this.a = oVar2.b();
                p.a(oVar2);
            }
        }
    }

    public final c a(c cVar, long j, long j2) {
        if (cVar != null) {
            u.a(this.b, j, j2);
            if (j2 == 0) {
                return this;
            }
            cVar.b += j2;
            o oVar = this.a;
            while (true) {
                long j3 = oVar.c - oVar.b;
                if (j < j3) {
                    break;
                }
                j -= j3;
                oVar = oVar.f;
            }
            while (j2 > 0) {
                o oVarC = oVar.c();
                int i = (int) (((long) oVarC.b) + j);
                oVarC.b = i;
                oVarC.c = Math.min(i + ((int) j2), oVarC.c);
                o oVar2 = cVar.a;
                if (oVar2 == null) {
                    oVarC.g = oVarC;
                    oVarC.f = oVarC;
                    cVar.a = oVarC;
                } else {
                    oVar2.g.a(oVarC);
                }
                j2 -= (long) (oVarC.c - oVarC.b);
                oVar = oVar.f;
                j = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    public o b(int i) {
        if (i >= 1 && i <= 8192) {
            o oVar = this.a;
            if (oVar == null) {
                o oVarA = p.a();
                this.a = oVarA;
                oVarA.g = oVarA;
                oVarA.f = oVarA;
                return oVarA;
            }
            o oVar2 = oVar.g;
            return (oVar2.c + i > 8192 || !oVar2.e) ? oVar2.a(p.a()) : oVar2;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
    public c writeShort(int i) {
        o oVarB = b(2);
        byte[] bArr = oVarB.a;
        int i2 = oVarB.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & BaseProgressIndicator.MAX_ALPHA);
        bArr[i3] = (byte) (i & BaseProgressIndicator.MAX_ALPHA);
        oVarB.c = i3 + 1;
        this.b += 2;
        return this;
    }

    public String toString() {
        return q().toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer != null) {
            int iRemaining = byteBuffer.remaining();
            int i = iRemaining;
            while (i > 0) {
                o oVarB = b(1);
                int iMin = Math.min(i, 8192 - oVarB.c);
                byteBuffer.get(oVarB.a, oVarB.c, iMin);
                i -= iMin;
                oVarB.c += iMin;
            }
            this.b += (long) iRemaining;
            return iRemaining;
        }
        throw new IllegalArgumentException("source == null");
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public c writeByte(int i) {
        o oVarB = b(1);
        byte[] bArr = oVarB.a;
        int i2 = oVarB.c;
        oVarB.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.b++;
        return this;
    }

    public long b(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j >= 0) {
            long j2 = this.b;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            cVar.a(this, j);
            return j;
        }
        throw new IllegalArgumentException("byteCount < 0: " + j);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        o oVar = this.a;
        if (oVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), oVar.c - oVar.b);
        byteBuffer.put(oVar.a, oVar.b, iMin);
        int i = oVar.b + iMin;
        oVar.b = i;
        this.b -= (long) iMin;
        if (i == oVar.c) {
            this.a = oVar.b();
            p.a(oVar);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public c writeInt(int i) {
        o oVarB = b(4);
        byte[] bArr = oVarB.a;
        int i2 = oVarB.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & BaseProgressIndicator.MAX_ALPHA);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & BaseProgressIndicator.MAX_ALPHA);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & BaseProgressIndicator.MAX_ALPHA);
        bArr[i5] = (byte) (i & BaseProgressIndicator.MAX_ALPHA);
        oVarB.c = i5 + 1;
        this.b += 4;
        return this;
    }

    public c f(int i) {
        if (i < 128) {
            writeByte(i);
        } else if (i < 2048) {
            writeByte((i >> 6) | 192);
            writeByte((i & 63) | 128);
        } else if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                writeByte(63);
            } else {
                writeByte((i >> 12) | 224);
                writeByte(((i >> 6) & 63) | 128);
                writeByte((i & 63) | 128);
            }
        } else if (i <= 1114111) {
            writeByte((i >> 18) | 240);
            writeByte(((i >> 12) & 63) | 128);
            writeByte(((i >> 6) & 63) | 128);
            writeByte((i & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    public t b() {
        return t.d;
    }

    public String a(long j, Charset charset) throws EOFException {
        u.a(this.b, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        if (j == 0) {
            return "";
        }
        o oVar = this.a;
        int i = oVar.b;
        if (((long) i) + j > oVar.c) {
            return new String(c(j), charset);
        }
        String str = new String(oVar.a, i, (int) j, charset);
        int i2 = (int) (((long) oVar.b) + j);
        oVar.b = i2;
        this.b -= j;
        if (i2 == oVar.c) {
            this.a = oVar.b();
            p.a(oVar);
        }
        return str;
    }

    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public c a(long j) {
        if (j == 0) {
            return writeByte(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        o oVarB = b(iNumberOfTrailingZeros);
        byte[] bArr = oVarB.a;
        int i = oVarB.c;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = c[(int) (15 & j)];
            j >>>= 4;
        }
        oVarB.c += iNumberOfTrailingZeros;
        this.b += (long) iNumberOfTrailingZeros;
        return this;
    }

    public c a(f fVar) {
        if (fVar != null) {
            fVar.a(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    public c a(String str, int i, int i2) {
        char cCharAt;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i);
        }
        if (i2 >= i) {
            if (i2 > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
            }
            while (i < i2) {
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 < 128) {
                    o oVarB = b(1);
                    byte[] bArr = oVarB.a;
                    int i3 = oVarB.c - i;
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
                    int i5 = oVarB.c;
                    int i6 = (i3 + i) - i5;
                    oVarB.c = i5 + i6;
                    this.b += (long) i6;
                } else {
                    if (cCharAt2 < 2048) {
                        writeByte((cCharAt2 >> 6) | 192);
                        writeByte((cCharAt2 & '?') | 128);
                    } else if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                        int i7 = i + 1;
                        char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                        if (cCharAt2 <= 56319 && cCharAt3 >= 56320 && cCharAt3 <= 57343) {
                            int i8 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + MapMakerInternalMap.MAX_SEGMENTS;
                            writeByte((i8 >> 18) | 240);
                            writeByte(((i8 >> 12) & 63) | 128);
                            writeByte(((i8 >> 6) & 63) | 128);
                            writeByte((i8 & 63) | 128);
                            i += 2;
                        } else {
                            writeByte(63);
                            i = i7;
                        }
                    } else {
                        writeByte((cCharAt2 >> '\f') | 224);
                        writeByte(((cCharAt2 >> 6) & 63) | 128);
                        writeByte((cCharAt2 & '?') | 128);
                    }
                    i++;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }

    public c a(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i);
        }
        if (i2 >= i) {
            if (i2 <= str.length()) {
                if (charset != null) {
                    if (charset.equals(u.a)) {
                        return a(str, i, i2);
                    }
                    byte[] bytes = str.substring(i, i2).getBytes(charset);
                    return write(bytes, 0, bytes.length);
                }
                throw new IllegalArgumentException("charset == null");
            }
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public c write(byte[] bArr) {
        if (bArr != null) {
            return write(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public c write(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            u.a(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                o oVarB = b(1);
                int iMin = Math.min(i3 - i, 8192 - oVarB.c);
                System.arraycopy(bArr, i, oVarB.a, oVarB.c, iMin);
                i += iMin;
                oVarB.c += iMin;
            }
            this.b += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    public long a(s sVar) throws IOException {
        if (sVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jB = sVar.b(this, 8192L);
            if (jB == -1) {
                return j;
            }
            j += jB;
        }
    }

    public void a(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (cVar != this) {
            u.a(cVar.b, 0L, j);
            while (j > 0) {
                o oVar = cVar.a;
                if (j < oVar.c - oVar.b) {
                    o oVar2 = this.a;
                    o oVar3 = oVar2 != null ? oVar2.g : null;
                    if (oVar3 != null && oVar3.e) {
                        if ((((long) oVar3.c) + j) - ((long) (oVar3.d ? 0 : oVar3.b)) <= 8192) {
                            oVar.a(oVar3, (int) j);
                            cVar.b -= j;
                            this.b += j;
                            return;
                        }
                    }
                    cVar.a = oVar.a((int) j);
                }
                o oVar4 = cVar.a;
                long j2 = oVar4.c - oVar4.b;
                cVar.a = oVar4.b();
                o oVar5 = this.a;
                if (oVar5 == null) {
                    this.a = oVar4;
                    oVar4.g = oVar4;
                    oVar4.f = oVar4;
                } else {
                    oVar5.g.a(oVar4).a();
                }
                cVar.b -= j2;
                this.b += j2;
                j -= j2;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    public long a(byte b) {
        return a(b, 0L, Long.MAX_VALUE);
    }

    public long a(byte b, long j, long j2) {
        o oVar;
        long j3 = 0;
        if (j >= 0 && j2 >= j) {
            long j4 = this.b;
            long j5 = j2 > j4 ? j4 : j2;
            if (j == j5 || (oVar = this.a) == null) {
                return -1L;
            }
            if (j4 - j < j) {
                while (j4 > j) {
                    oVar = oVar.g;
                    j4 -= (long) (oVar.c - oVar.b);
                }
            } else {
                while (true) {
                    long j6 = ((long) (oVar.c - oVar.b)) + j3;
                    if (j6 >= j) {
                        break;
                    }
                    oVar = oVar.f;
                    j3 = j6;
                }
                j4 = j3;
            }
            long j7 = j;
            while (j4 < j5) {
                byte[] bArr = oVar.a;
                int iMin = (int) Math.min(oVar.c, (((long) oVar.b) + j5) - j4);
                for (int i = (int) ((((long) oVar.b) + j7) - j4); i < iMin; i++) {
                    if (bArr[i] == b) {
                        return ((long) (i - oVar.b)) + j4;
                    }
                }
                j4 += (long) (oVar.c - oVar.b);
                oVar = oVar.f;
                j7 = j4;
            }
            return -1L;
        }
        throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.b), Long.valueOf(j), Long.valueOf(j2)));
    }

    public final f a(int i) {
        if (i == 0) {
            return f.e;
        }
        return new q(this, i);
    }
}
