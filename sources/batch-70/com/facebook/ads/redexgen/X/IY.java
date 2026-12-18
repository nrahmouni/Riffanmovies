package com.facebook.ads.redexgen.X;

import com.facebook.ads.androidx.media3.common.DrmInitData;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class IY {
    public static String[] A0C = {"uuzqWXLhVU5h", "MCiAyNDofRMgV8twnC7AiCrYM6kNh0jg", "HJXujHHcElJRTDtcfeo3Sy7Hv18RGZgy", "Amjr7hMXQx0e32VF8yWASHBDx37PervK", "NgKcffCH0RNam7yPBBIvJezNpINfNkiL", "oMs9elp", "apSAFH841DSL3paVepKSIoWcAWyBkdVZ", "h51QMR"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public IP A04;
    public C0015Ip A05;
    public boolean A06;
    public final H1 A08;
    public final C0014Io A09 = new C0014Io();
    public final 4J A07 = new 4J();
    public final 4J A0B = new 4J(1);
    public final 4J A0A = new 4J();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=15; index=15
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public final int A04(int i, int i2) {
        4J r0;
        int length;
        C0013In c0013InA07 = A07();
        if (c0013InA07 == null) {
            return 0;
        }
        if (c0013InA07.A00 != 0) {
            r0 = this.A09.A0H;
            length = c0013InA07.A00;
        } else {
            byte[] bArr = (byte[]) 4a.A0f(c0013InA07.A04);
            this.A0A.A0j(bArr, bArr.length);
            r0 = this.A0A;
            length = bArr.length;
        }
        boolean zA06 = this.A09.A06(this.A01);
        boolean z = zA06 || i2 != 0;
        this.A0B.A0l()[0] = (byte) ((z ? 128 : 0) | length);
        this.A0B.A0f(0);
        this.A08.AI8(this.A0B, 1, 1);
        this.A08.AI8(r0, length, 1);
        if (!z) {
            return length + 1;
        }
        if (!zA06) {
            this.A07.A0d(8);
            byte[] bArrA0l = this.A07.A0l();
            bArrA0l[0] = 0;
            bArrA0l[1] = 1;
            bArrA0l[2] = (byte) ((i2 >> 8) & 255);
            bArrA0l[3] = (byte) (i2 & 255);
            bArrA0l[4] = (byte) ((i >> 24) & 255);
            bArrA0l[5] = (byte) ((i >> 16) & 255);
            bArrA0l[6] = (byte) ((i >> 8) & 255);
            bArrA0l[7] = (byte) (i & 255);
            this.A08.AI8(this.A07, 8, 1);
            return length + 1 + 8;
        }
        4J r6 = this.A09.A0H;
        int iA0M = r6.A0M();
        r6.A0g(-2);
        int i3 = (iA0M * 6) + 2;
        if (i2 != 0) {
            this.A07.A0d(i3);
            byte[] bArrA0l2 = this.A07.A0l();
            r6.A0k(bArrA0l2, 0, i3);
            int i4 = (((bArrA0l2[2] & 255) << 8) | (bArrA0l2[3] & 255)) + i2;
            bArrA0l2[2] = (byte) ((i4 >> 8) & 255);
            bArrA0l2[3] = (byte) (i4 & 255);
            r6 = this.A07;
        }
        this.A08.AI8(r6, i3, 1);
        return length + 1 + i3;
    }

    public IY(H1 h1, C0015Ip c0015Ip, IP ip) {
        this.A08 = h1;
        this.A05 = c0015Ip;
        this.A04 = ip;
        A0C(c0015Ip, ip);
    }

    public final int A02() {
        int i;
        if (!this.A06) {
            i = this.A05.A04[this.A01];
        } else {
            boolean[] zArr = this.A09.A0G;
            int flags = this.A01;
            i = zArr[flags] ? 1 : 0;
        }
        if (A07() == null) {
            return i;
        }
        String[] strArr = A0C;
        String str = strArr[3];
        String str2 = strArr[2];
        int iCharAt = str.charAt(20);
        int flags2 = str2.charAt(20);
        if (iCharAt != flags2) {
            throw new RuntimeException();
        }
        A0C[4] = "Hkeae3ogmEOju43arfP4ZrrsYFDfrpvf";
        return i | 1073741824;
    }

    public final int A03() {
        if (!this.A06) {
            return this.A05.A05[this.A01];
        }
        return this.A09.A0B[this.A01];
    }

    public final long A05() {
        if (!this.A06) {
            return this.A05.A06[this.A01];
        }
        return this.A09.A0E[this.A02];
    }

    public final long A06() {
        if (!this.A06) {
            return this.A05.A07[this.A01];
        }
        return this.A09.A00(this.A01);
    }

    public final C0013In A07() {
        C0013In c0013InA00;
        if (!this.A06) {
            return null;
        }
        int i = ((IP) 4a.A0f(this.A09.A06)).A02;
        if (this.A09.A07 != null) {
            c0013InA00 = this.A09.A07;
        } else {
            c0013InA00 = this.A05.A03.A00(i);
        }
        if (c0013InA00 == null || !c0013InA00.A03) {
            return null;
        }
        C0013In encryptionBox = c0013InA00;
        return encryptionBox;
    }

    public final void A08() {
        this.A09.A01();
        this.A01 = 0;
        this.A02 = 0;
        this.A00 = 0;
        this.A03 = 0;
        this.A06 = false;
    }

    public final void A09() {
        C0013In c0013InA07 = A07();
        if (c0013InA07 == null) {
            return;
        }
        4J r2 = this.A09.A0H;
        if (c0013InA07.A00 != 0) {
            r2.A0g(c0013InA07.A00);
        }
        if (this.A09.A06(this.A01)) {
            r2.A0g(r2.A0M() * 6);
        }
    }

    public final void A0A(long j) {
        for (int i = this.A01; i < searchIndex && this.A09.A00(i) <= j; i++) {
            if (this.A09.A0G[i]) {
                this.A03 = i;
            }
        }
    }

    public final void A0B(DrmInitData drmInitData) {
        C0013In encryptionBox = this.A05.A03.A00(((IP) 4a.A0f(this.A09.A06)).A02);
        this.A08.A6W(this.A05.A03.A07.A07().A0u(drmInitData.A01(encryptionBox != null ? encryptionBox.A02 : null)).A14());
    }

    public final void A0C(C0015Ip c0015Ip, IP ip) {
        this.A05 = c0015Ip;
        this.A04 = ip;
        this.A08.A6W(c0015Ip.A03.A07);
        A08();
    }

    public final boolean A0D() {
        this.A01++;
        if (!this.A06) {
            return false;
        }
        this.A00++;
        if (this.A00 != this.A09.A0C[this.A02]) {
            return true;
        }
        this.A02++;
        this.A00 = 0;
        return false;
    }
}
