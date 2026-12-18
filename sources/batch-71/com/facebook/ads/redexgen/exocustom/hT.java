package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.72;
import com.facebook.ads.redexgen.X.MP;
import com.facebook.ads.redexgen.X.MX;
import com.facebook.ads.redexgen.X.V1;
import com.facebook.ads.redexgen.X.VF;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class hT implements MX {
    public static byte[] A02;
    public static String[] A03 = {"ebJtInVgM8lwtLsL8CqjQvfHZTFWXyTj", "MRT4Iz3aNiJEaKRUIrDApfghDq01n6sB", "qhIcWii6jOsLbVLe4G", "jd0Ec4CahT7YYBjB568owPC0gY4s3zOU", "RPiMcfQYBdHC0SSG6XvNc0NsjlYurq5U", "E74vSWGMqEH8Jt4WlgBEkdQ8nTEO7fKB", "DEVdv4rr1ByH9p4ezSF9ryFdFyWOGnGy", "23RYwIDt1nJrIBpc57"};
    public final /* synthetic */ 72 A00;
    public final /* synthetic */ Runnable A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 78);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{93, 15, 93, 88, 15, 15, 10, 13, 32, 3, 12, 12, 7, 16, 66, 11, 15, 18, 16, 7, 17, 17, 11, 13, 12, 66, 4, 11, 16, 7, 6, 28, 29, 49, 18, 29, 29, 22, 1, 63, 28, 20, 20, 26, 29, 20, 58, 30, 3, 1, 22, 0, 0, 26, 28, 29};
    }

    static {
        A01();
    }

    public hT(72 r1, Runnable runnable) {
        this.A00 = r1;
        this.A01 = runnable;
    }

    public final void ACb(InterfaceC0267id interfaceC0267id) {
        72.A02(this.A00).A0R().A4S();
        this.A00.A07.A0C();
    }

    public final void ACc(InterfaceC0267id interfaceC0267id, View view) {
        72.A02(this.A00).A0R().A4R(interfaceC0267id == this.A00.A00);
        if (interfaceC0267id != this.A00.A00) {
            return;
        }
        this.A00.A0H().removeCallbacks(this.A01);
        MP mp = this.A00.A01;
        72 r4 = this.A00;
        String[] strArr = A03;
        if (strArr[6].charAt(14) != strArr[5].charAt(14)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A03;
        strArr2[0] = "gfJNIdbF2FrCa8qL8kuytpSS0QUlrsrj";
        strArr2[1] = "KzSpIsxhAVssntgB7OlLodebxm4ynnXJ";
        r4.A01 = interfaceC0267id;
        72.A00(this.A00, view);
        if (!this.A00.A0C) {
            this.A00.A07.A0F(interfaceC0267id);
        } else {
            this.A00.A07.A0E(view);
            this.A00.A0Q(mp);
        }
    }

    public final void ACd(InterfaceC0267id interfaceC0267id) {
        VF.A05(A00(31, 25, 61), A00(8, 23, 44), A00(0, 8, 37));
        72.A02(this.A00).A0R().A4U();
        this.A00.A07.A0D();
        this.A00.A0O();
    }

    public final void ADj(InterfaceC0267id interfaceC0267id, V1 v1) {
        72.A02(this.A00).A0R().A4T(interfaceC0267id == this.A00.A00, v1.A03().getErrorCode());
        if (interfaceC0267id != this.A00.A00) {
            return;
        }
        this.A00.A0H().removeCallbacks(this.A01);
        this.A00.A0Q(interfaceC0267id);
        this.A00.ADB(v1);
    }
}
