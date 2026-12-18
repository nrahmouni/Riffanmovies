package io.bidmachine.media3.extractor;

import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@UnstableApi
public final class VorbisBitArray {
    private int bitOffset;
    private final int byteLimit;
    private int byteOffset;
    private final byte[] data;

    public void reset() {
        this.byteOffset = 0;
        this.bitOffset = 0;
    }

    private void assertValidOffset() {
        int i;
        int i2 = this.byteOffset;
        Assertions.checkState(i2 >= 0 && (i2 < (i = this.byteLimit) || (i2 == i && this.bitOffset == 0)));
    }

    public int bitsLeft() {
        return ((this.byteLimit - this.byteOffset) * 8) - this.bitOffset;
    }

    public int getPosition() {
        return (this.byteOffset * 8) + this.bitOffset;
    }

    public boolean readBit() {
        boolean z = (((this.data[this.byteOffset] & 255) >> this.bitOffset) & 1) == 1;
        skipBits(1);
        return z;
    }

    public int readBits(int i) {
        int i2 = this.byteOffset;
        int iMin = Math.min(i, 8 - this.bitOffset);
        int i3 = i2 + 1;
        int i5 = ((this.data[i2] & 255) >> this.bitOffset) & (255 >> (8 - iMin));
        while (iMin < i) {
            i5 |= (this.data[i3] & 255) << iMin;
            iMin += 8;
            i3++;
        }
        int i6 = i5 & ((-1) >>> (32 - i));
        skipBits(i);
        return i6;
    }

    public void setPosition(int i) {
        int i2 = i / 8;
        this.byteOffset = i2;
        this.bitOffset = i - (i2 * 8);
        assertValidOffset();
    }

    public void skipBits(int i) {
        int i2 = i / 8;
        int i3 = this.byteOffset + i2;
        this.byteOffset = i3;
        int i5 = this.bitOffset + (i - (i2 * 8));
        this.bitOffset = i5;
        if (i5 > 7) {
            this.byteOffset = i3 + 1;
            this.bitOffset = i5 - 8;
        }
        assertValidOffset();
    }

    public VorbisBitArray(byte[] bArr) {
        this.data = bArr;
        this.byteLimit = bArr.length;
    }
}
