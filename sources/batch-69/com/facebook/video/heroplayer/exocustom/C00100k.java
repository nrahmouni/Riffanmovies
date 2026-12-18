package com.facebook.video.heroplayer.exocustom;

import android.text.TextUtils;
import com.facebook.ads.androidx.media3.extractor.text.webvtt.WebvttCssStyle;
import com.facebook.ads.redexgen.X.J7;
import com.facebook.ads.redexgen.X.Jv;
import com.facebook.ads.redexgen.X.K3;
import com.facebook.ads.redexgen.X.KB;
import com.facebook.ads.redexgen.X.KC;
import com.facebook.ads.redexgen.X.k3;
import com.facebook.ads.redexgen.X.kM;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0k, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C00100k extends AbstractC01897k {
    public static byte[] A02;
    public static String[] A03 = {"epLQ4LbruRQu4TauEDrO5bv5Gt", "lRHUrkH9gFGX2N51jXHSI4WiLesC2sz", "FQaGWX09aBSonO1KXWblQ89ZNSDo33Hs", "Tkmuz5Wj47OzYTdqGDI6w0S24YPshGEJ", "sgOZPElMCLLZtQnBcWUjhEzDIZNKx3Aa", "fl5M4MkFrWZTay9Eb0GxyqH", "d522uHqhkgB6wqoRNygeE3zqn3vb1GZ9", "ktGThckFXvstcJxcyByVYeW6HtIWaGJ1"};
    public final C4J A00;
    public final Jv A01;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 88);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{123, 26, 73, 78, 67, 86, 95, 26, 88, 86, 85, 89, 81, 26, 77, 91, 73, 26, 92, 85, 79, 84, 94, 26, 91, 92, 78, 95, 72, 26, 78, 82, 95, 26, 92, 83, 72, 73, 78, 26, 89, 79, 95, 20, 108, 109, 118, 103, 88, 95, 82, 71, 78, 53, 7, 0, 20, 22, 22, 38, 7, 1, 13, 6, 7, 16};
    }

    static {
        A02();
    }

    public C00100k() {
        super(A01(53, 13, 58));
        this.A00 = new C4J();
        this.A01 = new Jv();
    }

    public static int A00(C4J c4j) {
        int currentInputPosition = -1;
        int iA09 = 0;
        while (currentInputPosition == -1) {
            iA09 = c4j.A09();
            String strA0T = c4j.A0T();
            if (strA0T == null) {
                currentInputPosition = 0;
            } else if (A01(48, 5, 83).equals(strA0T)) {
                currentInputPosition = 2;
            } else if (strA0T.startsWith(A01(44, 4, 122))) {
                currentInputPosition = 1;
            } else {
                currentInputPosition = 3;
            }
        }
        c4j.A0f(iA09);
        return currentInputPosition;
    }

    public static void A03(C4J c4j) {
        while (!TextUtils.isEmpty(c4j.A0T())) {
        }
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC01897k
    public final J7 A0g(byte[] bArr, int i, boolean z) throws kM {
        K3 k3A0A;
        this.A00.A0j(bArr, i);
        ArrayList arrayList = new ArrayList();
        try {
            KC.A04(this.A00);
            while (!TextUtils.isEmpty(this.A00.A0T())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iA00 = A00(this.A00);
                if (iA00 == 0) {
                    return new k3(arrayList2);
                }
                String[] strArr = A03;
                if (strArr[3].charAt(29) != strArr[7].charAt(29)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A03;
                strArr2[5] = "xiLYwX29jkzhCedrUoNIffc";
                strArr2[0] = "YvTJvYd1hKFZiQGGAeLzXV3lAN";
                if (iA00 == 1) {
                    A03(this.A00);
                } else if (iA00 == 2) {
                    if (arrayList2.isEmpty()) {
                        this.A00.A0T();
                        List<WebvttCssStyle> definedStyles = this.A01.A0F(this.A00);
                        arrayList.addAll(definedStyles);
                    } else {
                        throw new kM(A01(0, 44, 98));
                    }
                } else if (iA00 == 3 && (k3A0A = KB.A0A(this.A00, arrayList)) != null) {
                    arrayList2.add(k3A0A);
                }
            }
        } catch (C00572i e) {
            throw new kM(e);
        }
    }
}
