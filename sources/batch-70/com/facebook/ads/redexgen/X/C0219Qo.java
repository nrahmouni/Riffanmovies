package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0219Qo {
    public static byte[] A02;
    public static String[] A03 = {"TTkBeT", "dgqPpyxawDBTokVKz6usds7DGGljbLlG", "Om", "1", "lOfLhIubd0jJyTpTkNltmpZf14oHCLV9", "yX0qRkYxaN2cv8t3SuJSwpxSeia", "n9D4XHOOTGgVdLWa6Wuko3wZCERnKgc", "NKR9b6EIrIhl49GaATLNKeLdYiLud"};
    public final gb<AbstractC0211Qg, C0217Qm> A00 = new gb<>();
    public final OS<AbstractC0211Qg> A01 = new OS<>();

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 13);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        byte[] bArr = {78, 118, 112, 119, 35, 115, 113, 108, 117, 106, 103, 102, 35, 101, 111, 98, 100, 35, 83, 81, 70, 35, 108, 113, 35, 83, 76, 80, 87};
        if (A03[1].charAt(27) != 'j') {
            throw new RuntimeException();
        }
        A03[0] = "DMTuNl";
        A02 = bArr;
    }

    static {
        A02();
    }

    private QJ A00(AbstractC0211Qg abstractC0211Qg, int i) {
        C0217Qm c0217Qm;
        QJ info;
        int iA08 = this.A00.A08(abstractC0211Qg);
        if (iA08 >= 0 && (c0217Qm = (C0217Qm) this.A00.A0B(iA08)) != null) {
            int i2 = c0217Qm.A00;
            if (A03[2].length() != 2) {
                throw new RuntimeException();
            }
            A03[2] = "6x";
            if ((i2 & i) != 0) {
                int i3 = c0217Qm.A00;
                int index = ~i;
                c0217Qm.A00 = i3 & index;
                if (i == 4) {
                    info = c0217Qm.A02;
                } else if (i == 8) {
                    info = c0217Qm.A01;
                } else {
                    throw new IllegalArgumentException(A01(0, 29, 14));
                }
                int index2 = c0217Qm.A00;
                if ((index2 & 12) == 0) {
                    this.A00.A0A(iA08);
                    C0217Qm.A02(c0217Qm);
                }
                return info;
            }
        }
        return null;
    }

    public final QJ A03(AbstractC0211Qg abstractC0211Qg) {
        return A00(abstractC0211Qg, 8);
    }

    public final QJ A04(AbstractC0211Qg abstractC0211Qg) {
        return A00(abstractC0211Qg, 4);
    }

    public final AbstractC0211Qg A05(long j) {
        return this.A01.A08(j);
    }

    public final void A06() {
        this.A00.clear();
        this.A01.A09();
    }

    public final void A07() {
        C0217Qm.A01();
    }

    public final void A08(long j, AbstractC0211Qg abstractC0211Qg) {
        this.A01.A0B(j, abstractC0211Qg);
    }

    public final void A09(AbstractC0211Qg abstractC0211Qg) {
        C0217Qm c0217QmA00 = (C0217Qm) this.A00.get(abstractC0211Qg);
        if (c0217QmA00 == null) {
            c0217QmA00 = C0217Qm.A00();
            this.A00.put(abstractC0211Qg, c0217QmA00);
        }
        c0217QmA00.A00 |= 1;
    }

    public final void A0A(AbstractC0211Qg abstractC0211Qg) {
        C0217Qm c0217Qm = (C0217Qm) this.A00.get(abstractC0211Qg);
        if (c0217Qm == null) {
            return;
        }
        c0217Qm.A00 &= -2;
    }

    public final void A0B(AbstractC0211Qg abstractC0211Qg) {
        for (int iA06 = this.A01.A06() - 1; iA06 >= 0; iA06--) {
            if (abstractC0211Qg == this.A01.A07(iA06)) {
                this.A01.A0A(iA06);
                break;
            }
        }
        C0217Qm info = (C0217Qm) this.A00.remove(abstractC0211Qg);
        if (info != null) {
            C0217Qm.A02(info);
        }
    }

    public final void A0C(AbstractC0211Qg abstractC0211Qg) {
        A0A(abstractC0211Qg);
    }

    public final void A0D(AbstractC0211Qg abstractC0211Qg, QJ qj) {
        C0217Qm c0217QmA00 = (C0217Qm) this.A00.get(abstractC0211Qg);
        if (c0217QmA00 == null) {
            c0217QmA00 = C0217Qm.A00();
            this.A00.put(abstractC0211Qg, c0217QmA00);
        }
        c0217QmA00.A00 |= 2;
        c0217QmA00.A02 = qj;
    }

    public final void A0E(AbstractC0211Qg abstractC0211Qg, QJ qj) {
        C0217Qm c0217QmA00 = (C0217Qm) this.A00.get(abstractC0211Qg);
        if (c0217QmA00 == null) {
            c0217QmA00 = C0217Qm.A00();
            this.A00.put(abstractC0211Qg, c0217QmA00);
        }
        c0217QmA00.A01 = qj;
        c0217QmA00.A00 |= 8;
    }

    public final void A0F(AbstractC0211Qg abstractC0211Qg, QJ qj) {
        C0217Qm c0217QmA00 = (C0217Qm) this.A00.get(abstractC0211Qg);
        if (c0217QmA00 == null) {
            c0217QmA00 = C0217Qm.A00();
            this.A00.put(abstractC0211Qg, c0217QmA00);
        }
        c0217QmA00.A02 = qj;
        c0217QmA00.A00 |= 4;
    }

    public final void A0G(InterfaceC0218Qn interfaceC0218Qn) {
        for (int size = this.A00.size() - 1; size >= 0; size--) {
            AbstractC0211Qg abstractC0211Qg = (AbstractC0211Qg) this.A00.A09(size);
            C0217Qm c0217Qm = (C0217Qm) this.A00.A0A(size);
            if ((c0217Qm.A00 & 3) == 3) {
                interfaceC0218Qn.AJo(abstractC0211Qg);
            } else {
                int index = c0217Qm.A00;
                if ((index & 1) != 0) {
                    if (c0217Qm.A02 == null) {
                        interfaceC0218Qn.AJo(abstractC0211Qg);
                    } else {
                        interfaceC0218Qn.AGR(abstractC0211Qg, c0217Qm.A02, c0217Qm.A01);
                    }
                } else if ((c0217Qm.A00 & 14) == 14) {
                    interfaceC0218Qn.AGP(abstractC0211Qg, c0217Qm.A02, c0217Qm.A01);
                } else if ((c0217Qm.A00 & 12) == 12) {
                    interfaceC0218Qn.AGT(abstractC0211Qg, c0217Qm.A02, c0217Qm.A01);
                } else {
                    int index2 = c0217Qm.A00;
                    if ((index2 & 4) != 0) {
                        interfaceC0218Qn.AGR(abstractC0211Qg, c0217Qm.A02, null);
                    } else {
                        int index3 = c0217Qm.A00;
                        if ((index3 & 8) != 0) {
                            QJ qj = c0217Qm.A02;
                            if (A03[4].charAt(6) == 'y') {
                                throw new RuntimeException();
                            }
                            A03[7] = "pRTOxDzzIVV0VuKMKqyuKOShfW9n8";
                            interfaceC0218Qn.AGP(abstractC0211Qg, qj, c0217Qm.A01);
                        } else {
                            continue;
                        }
                    }
                }
            }
            C0217Qm.A02(c0217Qm);
        }
    }

    public final boolean A0H(AbstractC0211Qg abstractC0211Qg) {
        C0217Qm record = (C0217Qm) this.A00.get(abstractC0211Qg);
        return (record == null || (record.A00 & 1) == 0) ? false : true;
    }

    public final boolean A0I(AbstractC0211Qg abstractC0211Qg) {
        C0217Qm record = (C0217Qm) this.A00.get(abstractC0211Qg);
        return (record == null || (record.A00 & 4) == 0) ? false : true;
    }
}
