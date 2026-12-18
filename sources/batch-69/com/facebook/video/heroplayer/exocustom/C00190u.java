package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.JC;
import com.facebook.ads.redexgen.X.JD;
import com.facebook.ads.redexgen.X.JE;
import com.facebook.ads.redexgen.X.kI;
import com.facebook.ads.redexgen.X.kM;
import com.facebook.ads.redexgen.X.nY;
import com.facebook.ads.redexgen.X.o2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0u, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C00190u extends AbstractC01867h {
    public static byte[] A0B;
    public static String[] A0C = {"StgEnyZrIiHukKZI2mjNBpxMfWWHoY2N", "pPiD", "4nUZoZtFS8Fi7y", "soUNpDdTYgeZzoXYzwhXpymROnExsdJX", "jQfRXI2O9AZyEok5vhLK2LNFq5CUiSFO", "NRbI1hfkyM6vnftXJILRzJXuHgspnZLF", "iSpRtaxsShIsoCeM", "S"};
    public int A00;
    public JD A02;
    public JE A03;
    public List<o2> A04;
    public List<o2> A05;
    public final int A06;
    public final boolean A09;
    public final JD[] A0A;
    public final C4J A08 = new C4J();
    public final C4I A07 = new C4I();
    public int A01 = -1;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0C;
            if (strArr[2].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            A0C[1] = "zpnW";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 124);
            i4++;
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=10; index=10
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    private void A03() {
        this.A02.A0C(this.A07.A04(4), this.A07.A04(2), this.A07.A04(2), this.A07.A0H(), this.A07.A0H(), this.A07.A04(3), this.A07.A04(3));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=7; index=7
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    private void A04() {
        int iA01 = JD.A01(this.A07.A04(2), this.A07.A04(2), this.A07.A04(2), this.A07.A04(2));
        int iA02 = JD.A01(this.A07.A04(2), this.A07.A04(2), this.A07.A04(2), this.A07.A04(2));
        this.A07.A09(2);
        this.A02.A0B(iA01, iA02, JD.A00(this.A07.A04(2), this.A07.A04(2), this.A07.A04(2)));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=13; index=14
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    private void A06() {
        int iA01 = JD.A01(this.A07.A04(2), this.A07.A04(2), this.A07.A04(2), this.A07.A04(2));
        int iA04 = this.A07.A04(2);
        int iA00 = JD.A00(this.A07.A04(2), this.A07.A04(2), this.A07.A04(2));
        if (this.A07.A0H()) {
            iA04 |= 4;
        }
        boolean zA0H = this.A07.A0H();
        int iA05 = this.A07.A04(2);
        int iA06 = this.A07.A04(2);
        int iA07 = this.A07.A04(2);
        this.A07.A09(8);
        this.A02.A0D(iA01, iA00, zA0H, iA04, iA05, iA06, iA07);
    }

    public static void A09() {
        A0B = new byte[]{3, 11, 86, 72, 84, 88, 72, 81, 70, 72, 3, 81, 88, 80, 69, 72, 85, 3, 22, 89, 107, 104, 104, 91, 100, 106, 51, -5, -14, 73, 58, 55, 64, -14, 52, 62, 65, 53, 61, 37, 59, 76, 55, -14, 59, 69, -14, 2, 32, 50, 4, -8, 58, 77, 76, -8, 59, 77, 74, 74, 61, 70, 76, -8, 65, 70, 60, 61, 80, -8, 65, 75, -8, 8, 42, 38, -4, -11, -3, 9, 42, 40, 52, 41, 42, 55, 19, 69, 66, 66, 53, 62, 68, 60, 73, -16, 69, 62, 67, 69, 64, 64, 63, 66, 68, 53, 52, -16, 19, 31, 29, 29, 17, 30, 20, 47, 21, 40, 36, 1, -16, 19, 63, 61, 61, 49, 62, 52, 10, -16, -42, 8, 5, 5, -8, 1, 7, -1, 12, -77, 8, 1, 6, 8, 3, 3, 2, 5, 7, -8, -9, -77, -42, -30, -32, -32, -44, -31, -41, -14, -29, -60, -55, -77, -42, 2, 0, 0, -12, 1, -9, -51, -77, -52, -4, -2, -53, -21, -40, -23, -21, -13, -19, -4, -88, -19, -10, -20, -19, -20, -88, -8, -6, -19, -11, -23, -4, -3, -6, -19, -12, 1, -61, -88, -5, -15, 2, -19, -88, -15, -5, -88, 22, 63, 52, 64, 70, 63, 69, 54, 67, 54, 53, -15, 21, 37, 39, 20, 20, 48, 33, 18, 20, 28, 22, 37, 48, 21, 18, 37, 18, -15, 51, 54, 55, 64, 67, 54, -15, 21, 37, 39, 20, 20, 48, 33, 18, 20, 28, 22, 37, 48, 36, 37, 18, 35, 37, 8, 45, 53, 32, 43, 40, 35, -33, 2, -17, -33, 34, 46, 44, 44, 32, 45, 35, -7, -33, 49, 86, 94, 73, 84, 81, 76, 8, 43, 25, 8, 75, 87, 85, 85, 73, 86, 76, 34, 8, -7, 30, 38, 17, 28, 25, 20, -48, -9, -30, -48, 19, 24, 17, 34, 17, 19, 36, 21, 34, -22, -48, -55, -18, -10, -31, -20, -23, -28, -96, -57, -77, -96, -29, -24, -31, -14, -31, -29, -12, -27, -14, -70, -96, -53, -16, -8, -29, -18, -21, -26, -94, -28, -29, -11, -25, -94, -27, -15, -17, -17, -29, -16, -26, -68, -94, -28, 9, 17, -4, 7, 4, -1, -69, 0, 19, 15, 0, 9, -1, 0, -1, -69, -2, 10, 8, 8, -4, 9, -1, -43, -69, -7, 30, 38, 17, 28, 25, 20, -48, 21, 40, 36, 21, 30, 20, 21, 20, -48, 35, 21, 34, 38, 25, 19, 21, -48, 30, 37, 29, 18, 21, 34, -22, -48, 42, 60, 72, 76, 60, 69, 58, 60, -9, 69, 76, 68, 57, 60, 73, -9, 59, 64, 74, 58, 70, 69, 75, 64, 69, 76, 64, 75, 80, 5, -9, 71, 73, 60, 77, 64, 70, 76, 74, 20, 66, 52, 65, 69, 56, 50, 52, 29, 68, 60, 49, 52, 65, -17, 56, 66, -17, 61, 62, 61, -4, 73, 52, 65, 62, -17, -9};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=20; index=20
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    private void A0E(int i) {
        JD jd = this.A0A[i];
        this.A07.A09(2);
        boolean zA0H = this.A07.A0H();
        boolean zA0H2 = this.A07.A0H();
        boolean zA0H3 = this.A07.A0H();
        int iA04 = this.A07.A04(3);
        boolean zA0H4 = this.A07.A0H();
        int iA05 = this.A07.A04(7);
        int iA06 = this.A07.A04(8);
        int iA07 = this.A07.A04(4);
        int iA08 = this.A07.A04(4);
        this.A07.A09(2);
        int iA09 = this.A07.A04(6);
        this.A07.A09(2);
        jd.A0F(zA0H, zA0H2, zA0H3, iA04, zA0H4, iA05, iA06, iA08, iA09, iA07, this.A07.A04(3), this.A07.A04(3));
    }

    static {
        A09();
    }

    public C00190u(int i, List<byte[]> initializationData) {
        this.A06 = i == -1 ? 1 : i;
        this.A09 = initializationData != null && C3U.A06(initializationData);
        this.A0A = new JD[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.A0A[i2] = new JD();
        }
        this.A02 = this.A0A[0];
    }

    private List<o2> A01() {
        JC jcA05;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i == 111) {
            A0C[6] = "prFtgZEgycD";
            if (i < 8) {
                if (!this.A0A[i].A0H() && this.A0A[i].A0I() && (jcA05 = this.A0A[i].A05()) != null) {
                    arrayList.add(jcA05);
                }
                i++;
            } else {
                Collections.sort(arrayList, JC.A01());
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    arrayList2.add(((JC) arrayList.get(i2)).A01);
                }
                return Collections.unmodifiableList(arrayList2);
            }
        }
        throw new RuntimeException();
    }

    private void A02() {
        if (this.A03 == null) {
            return;
        }
        A07();
        this.A03 = null;
    }

    private void A05() {
        this.A07.A09(4);
        int iA04 = this.A07.A04(4);
        this.A07.A09(2);
        int column = this.A07.A04(6);
        this.A02.A0A(iA04, column);
    }

    @RequiresNonNull({"currentDtvCcPacket"})
    private void A07() {
        int iA03;
        int i = this.A03.A00;
        int i2 = (this.A03.A01 * 2) - 1;
        String strA00 = A00(73, 13, 73);
        if (i != i2) {
            AnonymousClass44.A04(strA00, A00(173, 39, 12) + ((this.A03.A01 * 2) - 1) + A00(50, 23, 92) + this.A03.A00 + A00(0, 18, 103) + this.A03.A02 + A00(48, 2, 123));
        }
        boolean z = false;
        this.A07.A0E(this.A03.A03, this.A03.A00);
        while (this.A07.A01() > 0) {
            int iA04 = this.A07.A04(3);
            int command = this.A07.A04(5);
            if (iA04 == 7) {
                this.A07.A09(2);
                iA04 = this.A07.A04(6);
                if (iA04 < 7) {
                    AnonymousClass44.A07(strA00, A00(399, 33, 52) + iA04);
                }
            }
            if (command == 0) {
                if (iA04 == 0) {
                    break;
                }
                AnonymousClass44.A07(strA00, A00(472, 27, 83) + iA04 + A00(27, 21, 86));
                break;
            }
            int i3 = this.A06;
            int serviceNumber = A0C[5].charAt(13);
            if (serviceNumber == 102) {
                String[] strArr = A0C;
                strArr[2] = "MRR8KxsQlbp3Ig";
                strArr[7] = "Q";
                if (iA04 != i3) {
                    C4I c4i = this.A07;
                    int serviceNumber2 = A0C[0].charAt(19);
                    if (serviceNumber2 == 78) {
                        A0C[0] = "hkixqgWbeZd8Awyy7Q6N0KpGxYgVXqbw";
                        c4i.A0A(command);
                    }
                } else {
                    C4I c4i2 = this.A07;
                    int serviceNumber3 = A0C[6].length();
                    if (serviceNumber3 != 3) {
                        A0C[6] = "3dsCRaEhFxrSmzAmtZA59dB";
                        iA03 = c4i2.A03() + (command * 8);
                    } else {
                        A0C[1] = "SHH7";
                        iA03 = c4i2.A03() + (command * 6);
                    }
                    while (this.A07.A03() < iA03) {
                        int iA05 = this.A07.A04(8);
                        if (iA05 != 16) {
                            if (iA05 <= 31) {
                                A0A(iA05);
                            } else if (iA05 <= 127) {
                                A0F(iA05);
                                z = true;
                            } else if (iA05 <= 159) {
                                A0B(iA05);
                                z = true;
                            } else if (iA05 <= 255) {
                                A0G(iA05);
                                z = true;
                            } else {
                                AnonymousClass44.A07(strA00, A00(351, 22, 6) + iA05);
                            }
                        } else {
                            C4I c4i3 = this.A07;
                            int serviceNumber4 = A0C[5].charAt(13);
                            if (serviceNumber4 == 102) {
                                A0C[6] = "9u6P";
                                int iA06 = c4i3.A04(8);
                                if (iA06 <= 31) {
                                    A0C(iA06);
                                } else if (iA06 <= 127) {
                                    A0H(iA06);
                                    z = true;
                                } else if (iA06 <= 159) {
                                    A0D(iA06);
                                } else if (iA06 <= 255) {
                                    A0I(iA06);
                                    z = true;
                                } else {
                                    AnonymousClass44.A07(strA00, A00(373, 26, 31) + iA06);
                                }
                            }
                        }
                    }
                }
            }
            throw new RuntimeException();
        }
        if (z) {
            this.A04 = A01();
        }
    }

    private void A08() {
        for (int i = 0; i < 8; i++) {
            this.A0A[i].A08();
        }
    }

    private void A0A(int i) {
        switch (i) {
            case 0:
            case 14:
                return;
            case 3:
                this.A04 = A01();
                return;
            case 8:
                this.A02.A06();
                return;
            case 12:
                A08();
                return;
            case 13:
                JD jd = this.A02;
                if (A0C[1].length() == 4) {
                    A0C[4] = "FGYJlLquXUr7pMFj0Rb0j1D1hbYlwPR1";
                    jd.A09('\n');
                    return;
                }
                break;
            default:
                String strA00 = A00(73, 13, 73);
                if (i >= 17 && i <= 23) {
                    AnonymousClass44.A07(strA00, A00(86, 44, 84) + i);
                    this.A07.A09(8);
                    return;
                } else if (A0C[1].length() == 4) {
                    A0C[0] = "tIivKyJ4yVQrhz6naHsNX4hATBwVD1SZ";
                    if (i >= 24 && i <= 31) {
                        AnonymousClass44.A07(strA00, A00(130, 43, 23) + i);
                        this.A07.A09(16);
                        return;
                    } else {
                        AnonymousClass44.A07(strA00, A00(267, 20, 67) + i);
                        return;
                    }
                }
                break;
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Code duplicated, block: B:64:0x014f */
    private void A0B(int i) {
        switch (i) {
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i2 = i - 128;
                int window = this.A00;
                if (window == i2) {
                    return;
                }
                this.A00 = i2;
                this.A02 = this.A0A[i2];
                return;
            case 136:
                for (int i3 = 1; i3 <= 8; i3++) {
                    boolean zA0H = this.A07.A0H();
                    if (A0C[4].charAt(20) != 'R') {
                        A0C[4] = "wmiXxVCO1pDCphTe66oY7BPOwyAFxX93";
                        if (zA0H) {
                            int i4 = 8 - i3;
                            this.A0A[i4].A07();
                        }
                    } else {
                        A0C[3] = "RojSNoyJye4svFAgcf8I6qfTjBFYUXnP";
                        if (zA0H) {
                            int i5 = 8 - i3;
                            this.A0A[i5].A07();
                        }
                    }
                }
                return;
            case 137:
                for (int i6 = 1; i6 <= 8; i6++) {
                    if (this.A07.A0H()) {
                        int i7 = 8 - i6;
                        this.A0A[i7].A0E(true);
                    }
                }
                return;
            case 138:
                for (int i8 = 1; i8 <= 8; i8++) {
                    if (this.A07.A0H()) {
                        int i9 = 8 - i8;
                        this.A0A[i9].A0E(false);
                    }
                }
                return;
            case 139:
                for (int i10 = 1; i10 <= 8; i10++) {
                    if (this.A07.A0H()) {
                        int i11 = 8 - i10;
                        JD jd = this.A0A[i11];
                        jd.A0E(!jd.A0I());
                    }
                }
                return;
            case 140:
                for (int i12 = 1; i12 <= 8; i12++) {
                    if (this.A07.A0H()) {
                        int i13 = 8 - i12;
                        this.A0A[i13].A08();
                    }
                }
                return;
            case 141:
                C4I c4i = this.A07;
                if (A0C[3].charAt(1) == 'o') {
                    A0C[5] = "LOcI8geri01bbfSL3Un4ebrkDtb9fUkR";
                    c4i.A09(8);
                    return;
                }
                break;
            case 142:
                return;
            case 143:
                A08();
                return;
            case 144:
                boolean zA0G = this.A02.A0G();
                if (A0C[5].charAt(13) == 'f') {
                    A0C[6] = "3SE5mdYm5uC9wCg4PrUGVOVOhS7UyufG";
                    if (!zA0G) {
                        this.A07.A09(16);
                        return;
                    } else {
                        A03();
                        return;
                    }
                }
                break;
            case 145:
                if (!this.A02.A0G()) {
                    this.A07.A09(24);
                    return;
                } else {
                    A04();
                    return;
                }
            case 146:
                if (!this.A02.A0G()) {
                    this.A07.A09(16);
                    return;
                } else {
                    A05();
                    return;
                }
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                AnonymousClass44.A07(A00(73, 13, 73), A00(287, 20, 108) + i);
                return;
            case 151:
                if (!this.A02.A0G()) {
                    this.A07.A09(32);
                    return;
                } else {
                    A06();
                    return;
                }
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
                int i14 = i - 152;
                A0E(i14);
                int window2 = this.A00;
                if (window2 == i14) {
                    return;
                }
                this.A00 = i14;
                this.A02 = this.A0A[i14];
                return;
        }
        throw new RuntimeException();
    }

    private void A0C(int i) {
        if (i <= 7) {
            return;
        }
        if (i <= 15) {
            this.A07.A09(8);
        } else if (i <= 23) {
            this.A07.A09(16);
        } else {
            if (i > 31) {
                return;
            }
            this.A07.A09(24);
        }
    }

    private void A0D(int i) {
        if (i <= 135) {
            this.A07.A09(32);
            return;
        }
        if (i <= 143) {
            this.A07.A09(40);
        } else {
            if (i > 159) {
                return;
            }
            this.A07.A09(2);
            int length = this.A07.A04(6);
            this.A07.A09(length * 8);
        }
    }

    private void A0F(int i) {
        if (i == 127) {
            this.A02.A09((char) 9835);
        } else {
            this.A02.A09((char) (i & 255));
        }
    }

    private void A0G(int i) {
        this.A02.A09((char) (i & 255));
    }

    private void A0H(int i) {
        switch (i) {
            case 32:
                this.A02.A09(' ');
                return;
            case 33:
                this.A02.A09((char) 160);
                return;
            case 37:
                this.A02.A09((char) 8230);
                return;
            case 42:
                this.A02.A09((char) 352);
                return;
            case 44:
                this.A02.A09((char) 338);
                return;
            case 48:
                this.A02.A09((char) 9608);
                return;
            case 49:
                this.A02.A09((char) 8216);
                return;
            case 50:
                JD jd = this.A02;
                if (A0C[6].length() != 3) {
                    A0C[1] = "dnPp";
                    jd.A09((char) 8217);
                    return;
                }
                throw new RuntimeException();
            case 51:
                this.A02.A09((char) 8220);
                return;
            case 52:
                this.A02.A09((char) 8221);
                return;
            case 53:
                this.A02.A09((char) 8226);
                return;
            case 57:
                this.A02.A09((char) 8482);
                return;
            case 58:
                this.A02.A09((char) 353);
                return;
            case 60:
                this.A02.A09((char) 339);
                return;
            case 61:
                JD jd2 = this.A02;
                if (A0C[0].charAt(19) == 'N') {
                    A0C[6] = "g2xlw";
                    jd2.A09((char) 8480);
                    return;
                }
                break;
            case 63:
                this.A02.A09((char) 376);
                return;
            case 118:
                this.A02.A09((char) 8539);
                return;
            case 119:
                this.A02.A09((char) 8540);
                return;
            case 120:
                this.A02.A09((char) 8541);
                return;
            case 121:
                this.A02.A09((char) 8542);
                return;
            case 122:
                JD jd3 = this.A02;
                if (A0C[0].charAt(19) == 'N') {
                    String[] strArr = A0C;
                    strArr[2] = "AONnD2CR0STnJG";
                    strArr[7] = "K";
                    jd3.A09((char) 9474);
                    return;
                }
                break;
            case 123:
                this.A02.A09((char) 9488);
                return;
            case 124:
                this.A02.A09((char) 9492);
                return;
            case 125:
                this.A02.A09((char) 9472);
                return;
            case 126:
                this.A02.A09((char) 9496);
                return;
            case 127:
                this.A02.A09((char) 9484);
                return;
            default:
                AnonymousClass44.A07(A00(73, 13, 73), A00(307, 22, 52) + i);
                return;
        }
        throw new RuntimeException();
    }

    private void A0I(int i) {
        if (i == 160) {
            this.A02.A09((char) 13252);
            return;
        }
        AnonymousClass44.A07(A00(73, 13, 73), A00(329, 22, 4) + i);
        this.A02.A09('_');
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC01867h
    /* JADX INFO: renamed from: A0W */
    public final /* bridge */ /* synthetic */ C01887j A5j() throws kM {
        return super.A5j();
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC01867h
    /* JADX INFO: renamed from: A0X */
    public final /* bridge */ /* synthetic */ AbstractC01877i A5l() throws kM {
        return super.A5l();
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC01867h
    public final kI A0Z() {
        this.A05 = this.A04;
        return new kI((List) C3M.A01(this.A04));
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC01867h
    /* JADX INFO: renamed from: A0a */
    public final /* bridge */ /* synthetic */ void AGZ(C01887j c01887j) throws kM {
        super.AGZ(c01887j);
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC01867h
    public final void A0b(C01887j c01887j) {
        ByteBuffer byteBuffer = (ByteBuffer) C3M.A01(((nY) c01887j).A02);
        this.A08.A0j(byteBuffer.array(), byteBuffer.limit());
        while (true) {
            C4J c4j = this.A08;
            if (A0C[3].charAt(1) != 'o') {
                throw new RuntimeException();
            }
            A0C[5] = "2zTM8NXP9KhrrfnQUZAXf9x7h4oPwvMb";
            if (c4j.A07() >= 3) {
                C4J c4j2 = this.A08;
                if (A0C[6].length() == 3) {
                    throw new RuntimeException();
                }
                A0C[5] = "a4C0oLfpRPdUSfve8yJk6dKzwRXOoh8W";
                int iA0I = c4j2.A0I() & 7;
                int i = iA0I & 3;
                boolean z = (iA0I & 4) == 4;
                byte bA0I = (byte) this.A08.A0I();
                byte bA0I2 = (byte) this.A08.A0I();
                if (i == 2 || i == 3) {
                    if (z) {
                        String strA00 = A00(73, 13, 73);
                        if (i == 3) {
                            A02();
                            int i2 = (bA0I & 192) >> 6;
                            int ccType = this.A01;
                            if (ccType != -1 && i2 != (this.A01 + 1) % 4) {
                                A08();
                                AnonymousClass44.A07(strA00, A00(432, 40, 91) + this.A01 + A00(18, 9, 122) + i2);
                            }
                            this.A01 = i2;
                            int i3 = bA0I & 63;
                            if (i3 == 0) {
                                i3 = 64;
                            }
                            this.A03 = new JE(i2, i3);
                            byte[] inputBufferData = this.A03.A03;
                            JE je = this.A03;
                            int i4 = je.A00;
                            je.A00 = i4 + 1;
                            inputBufferData[i4] = bA0I2;
                        } else {
                            C3M.A07(i == 2);
                            if (this.A03 == null) {
                                AnonymousClass44.A05(strA00, A00(212, 55, 85));
                            } else {
                                byte[] inputBufferData2 = this.A03.A03;
                                String[] strArr = A0C;
                                if (strArr[2].length() == strArr[7].length()) {
                                    throw new RuntimeException();
                                }
                                A0C[4] = "YjvVjm4QPcLmngCUKURICEhYITyNXaIl";
                                JE je2 = this.A03;
                                int i5 = je2.A00;
                                je2.A00 = i5 + 1;
                                inputBufferData2[i5] = bA0I;
                                byte[] inputBufferData3 = this.A03.A03;
                                JE je3 = this.A03;
                                int i6 = je3.A00;
                                je3.A00 = i6 + 1;
                                inputBufferData3[i6] = bA0I2;
                            }
                        }
                        if (this.A03.A00 == (this.A03.A01 * 2) - 1) {
                            A02();
                        }
                    } else {
                        continue;
                    }
                }
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC01867h
    public final boolean A0d() {
        return this.A04 != this.A05;
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC01867h, com.facebook.video.heroplayer.exocustom.C5O
    public final /* bridge */ /* synthetic */ void AGr() {
        super.AGr();
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC01867h
    public final /* bridge */ /* synthetic */ void AIx(long j) {
        super.AIx(j);
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC01867h, com.facebook.video.heroplayer.exocustom.C5O
    public final void flush() {
        super.flush();
        this.A04 = null;
        this.A05 = null;
        this.A00 = 0;
        this.A02 = this.A0A[this.A00];
        A08();
        this.A03 = null;
    }
}
