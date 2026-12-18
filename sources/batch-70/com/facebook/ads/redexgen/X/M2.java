package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class M2 {
    public static String[] A0A = {"Zahrr4TzPnlvzL1ryUDBJHiLrNQrc0do", "gdtiLcJnOI63VIDKC4FZh", "mcKRdr7QIVfArpWMDov87T9yp6nn6XkX", "hh9PATM4XXQMpkTMp0yEe4VjsJayobMb", "DHsdxhl2jOmdOKqNSGjxb8rQV1nmB92A", "YMP8jok2HwiV", "9", "S"};
    public long A00;
    public long A01;
    public long A02;
    public final 56 A03;
    public final InterfaceC0091Ln A04;
    public final 7S A05;
    public final M1 A06;
    public final String A07;
    public final byte[] A08;
    public volatile boolean A09;

    public M2(7S r3, 56 r4, byte[] bArr, M1 m1) {
        this.A05 = r3;
        this.A04 = r3.A0E();
        this.A03 = r4;
        this.A08 = bArr == null ? new byte[131072] : bArr;
        this.A06 = m1;
        this.A07 = r3.A0F().A4d(r4);
        this.A02 = r4.A04;
    }

    private long A00() {
        if (this.A01 == -1) {
            return -1L;
        }
        return this.A01 - this.A03.A04;
    }

    private long A01(long j, long j2) throws IOException {
        boolean z = j + j2 == this.A01 || j2 == -1;
        long jAFy = -1;
        boolean z2 = false;
        if (j2 != -1) {
            try {
                jAFy = this.A05.AFy(this.A03.A04().A04(j).A03(j2).A09());
                z2 = true;
            } catch (IOException unused) {
                51.A00(this.A05);
            }
        }
        if (!z2) {
            A02();
            try {
                jAFy = this.A05.AFy(this.A03.A04().A04(j).A03(-1L).A09());
            } catch (IOException e) {
                51.A00(this.A05);
                throw e;
            }
        }
        int bytesRead = 0;
        if (A0A[3].charAt(20) != 'e') {
            throw new RuntimeException();
        }
        A0A[0] = "hZR9VwpKkwuUXqoAcu0MC0lnjZxabJfZ";
        try {
            if (z && jAFy != -1) {
                A04(j + jAFy);
            }
            int i = 0;
            while (i != -1) {
                A02();
                i = this.A05.read(this.A08, 0, this.A08.length);
                if (i != -1) {
                    A03(i);
                    bytesRead += i;
                }
            }
            if (z) {
                A04(((long) bytesRead) + j);
            }
            this.A05.close();
            long j3 = bytesRead;
            String[] strArr = A0A;
            if (strArr[5].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0A;
            strArr2[5] = "HblyszVHSCLV";
            strArr2[7] = "g";
            return j3;
        } catch (IOException e2) {
            51.A00(this.A05);
            throw e2;
        }
    }

    private void A02() throws InterruptedIOException {
        if (!this.A09) {
        } else {
            throw new InterruptedIOException();
        }
    }

    private void A03(long j) {
        this.A00 += j;
        if (this.A06 != null) {
            this.A06.AEp(A00(), this.A00, j);
        }
    }

    private void A04(long j) {
        if (this.A01 == j) {
            return;
        }
        this.A01 = j;
        if (this.A06 != null) {
            this.A06.AEp(A00(), this.A00, 0L);
        }
    }

    public final void A05() throws IOException {
        long nextRequestLength;
        A02();
        this.A00 = this.A04.A73(this.A07, this.A03.A04, this.A03.A03);
        if (this.A03.A03 != -1) {
            this.A01 = this.A03.A04 + this.A03.A03;
        } else {
            long jA00 = M7.A00(this.A04.A7K(this.A07));
            if (A0A[3].charAt(20) == 'e') {
                String[] strArr = A0A;
                strArr[4] = "d2NeaqM7PiJwxNK1Ah3bQ5GZkUsby9uw";
                strArr[2] = "tLvOBlFvjcFhEySGIYecGT7qbHBlIMmD";
                if (jA00 == -1) {
                    jA00 = -1;
                }
                this.A01 = jA00;
            }
            throw new RuntimeException();
        }
        if (this.A06 != null) {
            this.A06.AEp(A00(), this.A00, 0L);
        }
        while (true) {
            long j = this.A01;
            if (A0A[6].length() == 13) {
                break;
            }
            A0A[1] = "NGuGGBYtFkRF3XmDWlB70";
            if (j == -1 || this.A02 < this.A01) {
                A02();
                if (this.A01 == -1) {
                    nextRequestLength = Long.MAX_VALUE;
                } else {
                    long nextRequestLength2 = this.A01;
                    long blockLength = this.A02;
                    nextRequestLength = nextRequestLength2 - blockLength;
                }
                long jA74 = this.A04.A74(this.A07, this.A02, nextRequestLength);
                if (jA74 > 0) {
                    long blockLength2 = this.A02;
                    this.A02 = blockLength2 + jA74;
                } else {
                    long nextRequestLength3 = -jA74;
                    if (nextRequestLength3 == Long.MAX_VALUE) {
                        nextRequestLength3 = -1;
                    }
                    long j2 = this.A02;
                    long blockLength3 = this.A02;
                    this.A02 = j2 + A01(blockLength3, nextRequestLength3);
                }
            } else {
                return;
            }
        }
        throw new RuntimeException();
    }

    public final void A06() {
        this.A09 = true;
    }
}
