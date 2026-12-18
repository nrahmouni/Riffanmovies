package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ok, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0163Ok implements ZY {
    public static byte[] A01;
    public final /* synthetic */ 6H A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 72);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-36, -38, -52, -39, -58, -55, -36, -51, -51, -52, -39, -52, -53, -58, -54, -45, -48, -54, -46, -58, -48, -56, -55, -58, -43, -56, -35, -48, -50, -56, -37, -48, -42, -43};
    }

    public C0163Ok(6H r1) {
        this.A00 = r1;
    }

    public final void AES(String str) {
        this.A00.A0C.setProgress(100);
        this.A00.A05 = false;
    }

    public final void AEU(String str) {
        this.A00.A05 = true;
        this.A00.A0B.setUrl(str);
        if (6H.A01(this.A00) > 1) {
            this.A00.A0H(A00(0, 34, 31));
        }
        6H.A02(this.A00);
    }

    public final void AEq(int i) {
        if (this.A00.A05) {
            this.A00.A0C.setProgress(i);
        }
    }

    public final void AEt(String str) {
        this.A00.A0B.setTitle(str);
    }

    public final void AEw() {
        this.A00.A0A.ACf(14);
    }
}
