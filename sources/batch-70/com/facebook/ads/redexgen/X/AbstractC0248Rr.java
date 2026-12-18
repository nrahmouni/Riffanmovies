package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC0248Rr {
    public static byte[] A00;
    public static String[] A01 = {"T8", "", "As3hIStO2xNa0GSSHrkEVjQu", "DXoFAMJTZKDaTyX0if7pZrkyLA7XvGsC", "niDMG5wZxQy0H8acRFWa8hH2XuraMrTN", "878XRXnWNCNw6FCwqGtfz4QO6Hd03tfb", "ID5FT62NpqbpmPra08cWCCHJVsi2pDHC", "txdj"};
    public static final AtomicReference<C0246Rp> A02;
    public static final AtomicReference<String> A03;

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A01[7].length() != 4) {
                throw new RuntimeException();
            }
            A01[6] = "PcSdqCtN9qYKSfDsPVWrfTZjyuiu0dLa";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 86);
            i4++;
        }
    }

    public static void A05() {
        A00 = new byte[]{19, 27, 22, 17, 33, 40, 23, 36, 36, 27, 22, 23, 17, 15, 24, 15, 28, 19, 13, 43, 38, 40, 35, 33, 49, 56, 39, 52, 52, 43, 38, 39};
    }

    static {
        A05();
        A02 = new AtomicReference<>();
        A03 = new AtomicReference<>(A04(0, 0, 12));
    }

    public static C0246Rp A00() {
        C0246Rp advertisingIdInfo = A02.get();
        if (advertisingIdInfo == null) {
            return C0246Rp.A00();
        }
        return advertisingIdInfo;
    }

    public static C0246Rp A01(SQ sq, C0246Rp c0246Rp) {
        try {
            if (c0246Rp == null || TextUtils.isEmpty(c0246Rp.A03())) {
                return AbstractC0253Rx.A00(sq);
            }
        } catch (Throwable t) {
            sq.A08().AAy(A04(12, 7, 84), AbstractC0277Sv.A1Q, new C0278Sw(t));
        }
        return c0246Rp;
    }

    public static C0246Rp A02(SQ sq, C0246Rp c0246Rp, C0247Rq c0247Rq) {
        C0249Rs c0249RsA00 = null;
        try {
            if (U6.A06(sq) && (c0246Rp == null || TextUtils.isEmpty(c0246Rp.A03()))) {
                c0249RsA00 = AbstractC0250Rt.A00(sq.getContentResolver());
            }
        } catch (Throwable th) {
            sq.A08().AAy(A04(12, 7, 84), AbstractC0277Sv.A1S, new C0278Sw(th));
        }
        if (c0249RsA00 != null && c0249RsA00.A01 != null) {
            A03.set(c0249RsA00.A01);
            c0247Rq.A05(c0249RsA00.A01);
        }
        if (c0246Rp == null && c0249RsA00 != null && !TextUtils.isEmpty(c0249RsA00.A00)) {
            return new C0246Rp(c0249RsA00.A00, c0249RsA00.A02, EnumC0245Ro.A04);
        }
        return c0246Rp;
    }

    public static String A03() {
        String attributionId = A03.get();
        if (attributionId == null) {
            return A04(0, 0, 12);
        }
        return attributionId;
    }

    public static void A06(C0247Rq c0247Rq) {
        A02.set(c0247Rq.A02());
        A03.set(c0247Rq.A03());
    }

    public static void A07(SQ sq) {
        long jA01;
        C0246Rp advertisingIdInfo;
        try {
            C0247Rq c0247Rq = new C0247Rq(sq);
            A06(c0247Rq);
            if (A08()) {
                return;
            }
            C0246Rp advertisingIdInfo2 = A02.get();
            if (advertisingIdInfo2 != null && !TextUtils.isEmpty(advertisingIdInfo2.A03())) {
                jA01 = advertisingIdInfo2.A01();
            } else {
                jA01 = -1;
            }
            if (jA01 > 0 && System.currentTimeMillis() - jA01 < U6.A00(sq)) {
                return;
            }
            if (U6.A07(sq)) {
                advertisingIdInfo = A01(sq, A02(sq, null, c0247Rq));
            } else {
                advertisingIdInfo = A02(sq, A01(sq, null), c0247Rq);
            }
            if (advertisingIdInfo != null && !TextUtils.isEmpty(advertisingIdInfo.A03())) {
                A02.set(advertisingIdInfo);
                c0247Rq.A04(advertisingIdInfo);
            }
        } catch (Throwable t) {
            sq.A08().AAy(A04(12, 7, 84), AbstractC0277Sv.A1R, new C0278Sw(t));
        }
    }

    public static boolean A08() {
        boolean z = false;
        boolean updated = WS.A04();
        if (updated) {
            String strA04 = A04(0, 12, 92);
            boolean updated2 = WS.A05(strA04);
            if (updated2) {
                A03.set(WS.A01(strA04));
                z = true;
            }
        }
        boolean zA04 = WS.A04();
        if (A01[7].length() != 4) {
            throw new RuntimeException();
        }
        A01[6] = "Cpq5b7Aomj18wFHDN8BPNJlk9AiHAVMm";
        if (!zA04) {
            return z;
        }
        String strA05 = A04(19, 13, 108);
        boolean updated3 = WS.A05(strA05);
        if (updated3) {
            String strA01 = WS.A01(strA05);
            AtomicReference<C0246Rp> atomicReference = A02;
            if (strA01 == null) {
                if (A01[7].length() != 4) {
                    A01[7] = "Ywke";
                    strA01 = A04(0, 0, 2);
                } else {
                    A01[5] = "aB8iQRCNNWTx0AWcZvgXlT81SikGsrWB";
                    strA01 = A04(0, 0, 12);
                }
            }
            atomicReference.set(new C0246Rp(strA01, false, EnumC0245Ro.A03));
            return true;
        }
        return z;
    }
}
