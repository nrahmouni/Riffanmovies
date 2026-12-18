package io.bidmachine.media3.common.util;

import java.nio.charset.Charset;
import k5.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@UnstableApi
public final class ParsableBitArray {
    private int bitOffset;
    private int byteLimit;
    private int byteOffset;
    public byte[] data;

    public ParsableBitArray() {
        this.data = Util.EMPTY_BYTE_ARRAY;
    }

    public void putInt(int i2, int i4) {
        if (i4 < 32) {
            i2 &= (1 << i4) - 1;
        }
        int iMin = Math.min(8 - this.bitOffset, i4);
        int i5 = this.bitOffset;
        int i7 = (8 - i5) - iMin;
        byte[] bArr = this.data;
        int i8 = this.byteOffset;
        byte b = (byte) (((65280 >> i5) | ((1 << i7) - 1)) & bArr[i8]);
        bArr[i8] = b;
        int i9 = i4 - iMin;
        bArr[i8] = (byte) (b | ((i2 >>> i9) << i7));
        int i10 = i8 + 1;
        while (i9 > 8) {
            this.data[i10] = (byte) (i2 >>> (i9 - 8));
            i9 -= 8;
            i10++;
        }
        int i11 = 8 - i9;
        byte[] bArr2 = this.data;
        byte b2 = (byte) (bArr2[i10] & ((1 << i11) - 1));
        bArr2[i10] = b2;
        bArr2[i10] = (byte) (((i2 & ((1 << i9) - 1)) << i11) | b2);
        skipBits(i4);
        assertValidOffset();
    }

    public int readBits(int i2) {
        int i4;
        if (i2 == 0) {
            return 0;
        }
        this.bitOffset += i2;
        int i5 = 0;
        while (true) {
            i4 = this.bitOffset;
            if (i4 <= 8) {
                break;
            }
            int i7 = i4 - 8;
            this.bitOffset = i7;
            byte[] bArr = this.data;
            int i8 = this.byteOffset;
            this.byteOffset = i8 + 1;
            i5 |= (bArr[i8] & 255) << i7;
        }
        byte[] bArr2 = this.data;
        int i9 = this.byteOffset;
        int i10 = ((-1) >>> (32 - i2)) & (i5 | ((bArr2[i9] & 255) >> (8 - i4)));
        if (i4 == 8) {
            this.bitOffset = 0;
            this.byteOffset = i9 + 1;
        }
        assertValidOffset();
        return i10;
    }

    public String readBytesAsString(int i2) {
        return readBytesAsString(i2, c.c);
    }

    public void reset(byte[] bArr) {
        reset(bArr, bArr.length);
    }

    private void assertValidOffset() {
        int i2;
        int i4 = this.byteOffset;
        Assertions.checkState(i4 >= 0 && (i4 < (i2 = this.byteLimit) || (i4 == i2 && this.bitOffset == 0)));
    }

    public int bitsLeft() {
        return ((this.byteLimit - this.byteOffset) * 8) - this.bitOffset;
    }

    public void byteAlign() {
        if (this.bitOffset == 0) {
            return;
        }
        this.bitOffset = 0;
        this.byteOffset++;
        assertValidOffset();
    }

    public int getBytePosition() {
        Assertions.checkState(this.bitOffset == 0);
        return this.byteOffset;
    }

    public int getPosition() {
        return (this.byteOffset * 8) + this.bitOffset;
    }

    public boolean readBit() {
        boolean z = (this.data[this.byteOffset] & (128 >> this.bitOffset)) != 0;
        skipBit();
        return z;
    }

    public long readBitsToLong(int i2) {
        return i2 <= 32 ? Util.toUnsignedLong(readBits(i2)) : Util.toLong(readBits(i2 - 32), readBits(32));
    }

    public void readBytes(byte[] bArr, int i2, int i4) {
        Assertions.checkState(this.bitOffset == 0);
        System.arraycopy(this.data, this.byteOffset, bArr, i2, i4);
        this.byteOffset += i4;
        assertValidOffset();
    }

    public String readBytesAsString(int i2, Charset charset) {
        byte[] bArr = new byte[i2];
        readBytes(bArr, 0, i2);
        return new String(bArr, charset);
    }

    public void reset(ParsableByteArray parsableByteArray) {
        reset(parsableByteArray.getData(), parsableByteArray.limit());
        setPosition(parsableByteArray.getPosition() * 8);
    }

    public void setPosition(int i2) {
        int i4 = i2 / 8;
        this.byteOffset = i4;
        this.bitOffset = i2 - (i4 * 8);
        assertValidOffset();
    }

    public void skipBit() {
        int i2 = this.bitOffset + 1;
        this.bitOffset = i2;
        if (i2 == 8) {
            this.bitOffset = 0;
            this.byteOffset++;
        }
        assertValidOffset();
    }

    public void skipBits(int i2) {
        int i4 = i2 / 8;
        int i5 = this.byteOffset + i4;
        this.byteOffset = i5;
        int i7 = this.bitOffset + (i2 - (i4 * 8));
        this.bitOffset = i7;
        if (i7 > 7) {
            this.byteOffset = i5 + 1;
            this.bitOffset = i7 - 8;
        }
        assertValidOffset();
    }

    public void skipBytes(int i2) {
        Assertions.checkState(this.bitOffset == 0);
        this.byteOffset += i2;
        assertValidOffset();
    }

    public ParsableBitArray(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public ParsableBitArray(byte[] bArr, int i2) {
        this.data = bArr;
        this.byteLimit = i2;
    }

    public void reset(byte[] bArr, int i2) {
        this.data = bArr;
        this.byteOffset = 0;
        this.bitOffset = 0;
        this.byteLimit = i2;
    }

    public void readBits(byte[] bArr, int i2, int i4) {
        int i5 = (i4 >> 3) + i2;
        while (i2 < i5) {
            byte[] bArr2 = this.data;
            int i7 = this.byteOffset;
            int i8 = i7 + 1;
            this.byteOffset = i8;
            byte b = bArr2[i7];
            int i9 = this.bitOffset;
            byte b2 = (byte) (b << i9);
            bArr[i2] = b2;
            bArr[i2] = (byte) (((255 & bArr2[i8]) >> (8 - i9)) | b2);
            i2++;
        }
        int i10 = i4 & 7;
        if (i10 == 0) {
            return;
        }
        byte b3 = (byte) (bArr[i5] & (255 >> i10));
        bArr[i5] = b3;
        int i11 = this.bitOffset;
        if (i11 + i10 > 8) {
            byte[] bArr3 = this.data;
            int i12 = this.byteOffset;
            this.byteOffset = i12 + 1;
            bArr[i5] = (byte) (b3 | ((bArr3[i12] & 255) << i11));
            this.bitOffset = i11 - 8;
        }
        int i13 = this.bitOffset + i10;
        this.bitOffset = i13;
        byte[] bArr4 = this.data;
        int i14 = this.byteOffset;
        bArr[i5] = (byte) (((byte) (((255 & bArr4[i14]) >> (8 - i13)) << (8 - i10))) | bArr[i5]);
        if (i13 == 8) {
            this.bitOffset = 0;
            this.byteOffset = i14 + 1;
        }
        assertValidOffset();
    }
}
