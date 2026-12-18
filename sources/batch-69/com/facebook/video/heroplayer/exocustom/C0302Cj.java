package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.mG;
import com.facebook.ads.redexgen.X.nY;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0302Cj {
    public static String[] A07 = {"1TUPUvqjuckMieKxy618dXqeho2I2nXO", "1tw", "Rv8BHxt03y9lIrpcW4kHhbfWsqmFKBVK", "r8Px", "D2vXeeTjlCXB4Odv", "hN", "uuD40", "TpLNmCJV5wG1YwTXf3toM93vl9iWeWk7"};
    public long A00;
    public mG A01;
    public mG A02;
    public mG A03;
    public final int A04;
    public final C4J A05 = new C4J(32);
    public final EO A06;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=19; index=23
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:204)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static mG A04(mG mGVar, nY nYVar, C0304Cl c0304Cl, C4J c4j) {
        int iA0M;
        long j = c0304Cl.A01;
        c4j.A0d(1);
        mG mGVarA03 = A03(mGVar, j, c4j.A0l(), 1);
        long j2 = j + 1;
        byte b = c4j.A0l()[0];
        boolean z = (b & 128) != 0;
        int i = b & 127;
        C5N c5n = nYVar.A05;
        if (c5n.A04 == null) {
            c5n.A04 = new byte[16];
        } else {
            Arrays.fill(c5n.A04, (byte) 0);
        }
        mG mGVarA04 = A03(mGVarA03, j2, c5n.A04, i);
        long j3 = j2 + ((long) i);
        if (z) {
            c4j.A0d(2);
            mGVarA04 = A03(mGVarA04, j3, c4j.A0l(), 2);
            j3 += 2;
            iA0M = c4j.A0M();
        } else {
            iA0M = 1;
            if (A07[7].charAt(5) == 'i') {
                throw new RuntimeException();
            }
            A07[7] = "Hpyz1f8ALnZx1iP9R6alck8MxH3P54oK";
        }
        int[] iArr = c5n.A06;
        if (iArr == null || iArr.length < iA0M) {
            iArr = new int[iA0M];
        }
        int[] iArr2 = c5n.A07;
        if (iArr2 == null || iArr2.length < iA0M) {
            iArr2 = new int[iA0M];
        }
        if (z) {
            int i2 = iA0M * 6;
            c4j.A0d(i2);
            mGVarA04 = A03(mGVarA04, j3, c4j.A0l(), i2);
            j3 += (long) i2;
            c4j.A0f(0);
            for (int i3 = 0; i3 < iA0M; i3++) {
                iArr[i3] = c4j.A0M();
                iArr2[i3] = c4j.A0L();
            }
        } else {
            iArr[0] = 0;
            iArr2[0] = c0304Cl.A00 - ((int) (j3 - c0304Cl.A01));
        }
        C0422Gz c0422Gz = (C0422Gz) AbstractC01014a.A0f(c0304Cl.A02);
        c5n.A02(iA0M, iArr, iArr2, c0422Gz.A03, c5n.A04, c0422Gz.A01, c0422Gz.A02, c0422Gz.A00);
        int i4 = (int) (j3 - c0304Cl.A01);
        c0304Cl.A01 += (long) i4;
        if (A07[0].charAt(1) == 'T') {
            A07[0] = "nTpP9ibfF3cbwjVbkTA4UIhNPpZui5fl";
            c0304Cl.A00 -= i4;
            return mGVarA04;
        }
        String[] strArr = A07;
        strArr[3] = "b8i1";
        strArr[6] = "bRWrT";
        c0304Cl.A00 -= i4;
        return mGVarA04;
    }

    public C0302Cj(EO eo) {
        this.A06 = eo;
        this.A04 = eo.A8A();
        this.A01 = new mG(0L, this.A04);
        this.A02 = this.A01;
        this.A03 = this.A01;
    }

    private int A00(int i) {
        if (this.A03.A03 == null) {
            this.A03.A03(this.A06.A41(), new mG(this.A03.A00, this.A04));
        }
        return Math.min(i, (int) (this.A03.A00 - this.A00));
    }

    public static mG A01(mG mGVar, long j) {
        while (j >= mGVar.A00) {
            mGVar = mGVar.A02;
        }
        return mGVar;
    }

    public static mG A02(mG mGVar, long j, ByteBuffer byteBuffer, int i) {
        mG mGVarA01 = A01(mGVar, j);
        while (i > 0) {
            int remaining = (int) (mGVarA01.A00 - j);
            int iMin = Math.min(i, remaining);
            byte[] bArr = mGVarA01.A03.A01;
            int remaining2 = mGVarA01.A00(j);
            byteBuffer.put(bArr, remaining2, iMin);
            i -= iMin;
            j += (long) iMin;
            if (j == mGVarA01.A00) {
                mGVarA01 = mGVarA01.A02;
            }
        }
        return mGVarA01;
    }

    public static mG A03(mG mGVar, long j, byte[] bArr, int i) {
        mG mGVarA01 = A01(mGVar, j);
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (mGVarA01.A00 - j));
            byte[] bArr2 = mGVarA01.A03.A01;
            int toCopy = mGVarA01.A00(j);
            int remaining = i - i2;
            System.arraycopy(bArr2, toCopy, bArr, remaining, iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == mGVarA01.A00) {
                mGVarA01 = mGVarA01.A02;
            }
        }
        return mGVarA01;
    }

    public static mG A05(mG mGVar, nY nYVar, C0304Cl c0304Cl, C4J c4j) {
        if (nYVar.A0E()) {
            mGVar = A04(mGVar, nYVar, c0304Cl, c4j);
        }
        if (nYVar.A03()) {
            c4j.A0d(4);
            mG mGVarA03 = A03(mGVar, c0304Cl.A01, c4j.A0l(), 4);
            int iA0L = c4j.A0L();
            c0304Cl.A01 += 4;
            c0304Cl.A00 -= 4;
            nYVar.A0C(iA0L);
            mG mGVarA02 = A02(mGVarA03, c0304Cl.A01, nYVar.A02, iA0L);
            c0304Cl.A01 += (long) iA0L;
            c0304Cl.A00 -= iA0L;
            nYVar.A0D(c0304Cl.A00);
            return A02(mGVarA02, c0304Cl.A01, nYVar.A03, c0304Cl.A00);
        }
        nYVar.A0C(c0304Cl.A00);
        return A02(mGVar, c0304Cl.A01, nYVar.A02, c0304Cl.A00);
    }

    private void A06(int i) {
        this.A00 += (long) i;
        if (this.A00 == this.A03.A00) {
            this.A03 = this.A03.A02;
        }
    }

    private void A07(mG mGVar) {
        if (mGVar.A03 == null) {
            return;
        }
        this.A06.AGu(mGVar);
        mGVar.A01();
    }

    public final int A08(AnonymousClass20 anonymousClass20, int i, boolean z) throws IOException {
        int i2 = anonymousClass20.read(this.A03.A03.A01, this.A03.A00(this.A00), A00(i));
        if (i2 == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        A06(i2);
        return i2;
    }

    public final long A09() {
        return this.A00;
    }

    public final void A0A() {
        A07(this.A01);
        this.A01.A02(0L, this.A04);
        this.A02 = this.A01;
        this.A03 = this.A01;
        this.A00 = 0L;
        this.A06.AJi();
    }

    public final void A0B() {
        this.A02 = this.A01;
    }

    public final void A0C(long j) {
        if (j == -1) {
            return;
        }
        while (j >= this.A01.A00) {
            this.A06.AGt(this.A01.A03);
            this.A01 = this.A01.A01();
        }
        long j2 = this.A02.A01;
        long j3 = this.A01.A01;
        String[] strArr = A07;
        if (strArr[3].length() == strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A07;
        strArr2[3] = "kTcq";
        strArr2[6] = "Dj6YZ";
        if (j2 < j3) {
            this.A02 = this.A01;
        }
    }

    public final void A0D(C4J c4j, int i) {
        while (i > 0) {
            int iA00 = A00(i);
            byte[] bArr = this.A03.A03.A01;
            int bytesAppended = this.A03.A00(this.A00);
            c4j.A0k(bArr, bytesAppended, iA00);
            i -= iA00;
            A06(iA00);
        }
    }

    public final void A0E(nY nYVar, C0304Cl c0304Cl) {
        A05(this.A02, nYVar, c0304Cl, this.A05);
    }

    public final void A0F(nY nYVar, C0304Cl c0304Cl) {
        this.A02 = A05(this.A02, nYVar, c0304Cl, this.A05);
    }
}
