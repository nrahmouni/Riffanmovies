package com.bytedance.sdk.component.MY.IlO.MY;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class Bc extends tV {
    public final transient byte[][] Bc;
    public final transient int[] lEW;

    public Bc(IlO ilO, int i) {
        super(null);
        DmF.IlO(ilO.MY, 0L, i);
        Cc cc = ilO.IlO;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = cc.EO;
            int i6 = cc.MY;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            cc = cc.vCE;
        }
        this.Bc = new byte[i4][];
        this.lEW = new int[i4 * 2];
        Cc cc2 = ilO.IlO;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.Bc;
            bArr[i7] = cc2.IlO;
            int i8 = cc2.EO;
            int i9 = cc2.MY;
            i2 += i8 - i9;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.lEW;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            cc2.tV = true;
            i7++;
            cc2 = cc2.vCE;
        }
    }

    public String IlO() {
        return Cc().IlO();
    }

    public String MY() {
        return Cc().MY();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof tV) {
            tV tVVar = (tV) obj;
            if (tVVar.EO() == EO() && IlO(0, tVVar, 0, EO())) {
                return true;
            }
        }
        return false;
    }

    private tV Cc() {
        return new tV(tV());
    }

    private int MY(int i) {
        int iBinarySearch = Arrays.binarySearch(this.lEW, 0, this.Bc.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    public int EO() {
        return this.lEW[this.Bc.length - 1];
    }

    public tV IlO(int i, int i2) {
        return Cc().IlO(i, i2);
    }

    public int hashCode() {
        int i = ((tV) this).Cc;
        if (i != 0) {
            return i;
        }
        int length = this.Bc.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.Bc[i2];
            int[] iArr = this.lEW;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        ((tV) this).Cc = i3;
        return i3;
    }

    public byte[] tV() {
        int[] iArr = this.lEW;
        byte[][] bArr = this.Bc;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.lEW;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.Bc[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    public byte IlO(int i) {
        DmF.IlO(this.lEW[this.Bc.length - 1], i, 1L);
        int iMY = MY(i);
        int i2 = iMY == 0 ? 0 : this.lEW[iMY - 1];
        int[] iArr = this.lEW;
        byte[][] bArr = this.Bc;
        return bArr[iMY][(i - i2) + iArr[bArr.length + iMY]];
    }

    public String toString() {
        return Cc().toString();
    }

    public boolean IlO(int i, tV tVVar, int i2, int i3) {
        if (i < 0 || i > EO() - i3) {
            return false;
        }
        int iMY = MY(i);
        while (i3 > 0) {
            int i4 = iMY == 0 ? 0 : this.lEW[iMY - 1];
            int iMin = Math.min(i3, ((this.lEW[iMY] - i4) + i4) - i);
            int[] iArr = this.lEW;
            byte[][] bArr = this.Bc;
            if (!tVVar.IlO(i2, bArr[iMY], (i - i4) + iArr[bArr.length + iMY], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iMY++;
        }
        return true;
    }

    public boolean IlO(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > EO() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iMY = MY(i);
        while (i3 > 0) {
            int i4 = iMY == 0 ? 0 : this.lEW[iMY - 1];
            int iMin = Math.min(i3, ((this.lEW[iMY] - i4) + i4) - i);
            int[] iArr = this.lEW;
            byte[][] bArr2 = this.Bc;
            if (!DmF.IlO(bArr2[iMY], (i - i4) + iArr[bArr2.length + iMY], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iMY++;
        }
        return true;
    }
}
