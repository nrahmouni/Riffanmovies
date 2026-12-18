package j6;

import com.google.zxing.NotFoundException;

/* JADX INFO: compiled from: Code128Reader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class c extends q {
    public static final int[][] a = {new int[]{2, 1, 2, 2, 2, 2}, new int[]{2, 2, 2, 1, 2, 2}, new int[]{2, 2, 2, 2, 2, 1}, new int[]{1, 2, 1, 2, 2, 3}, new int[]{1, 2, 1, 3, 2, 2}, new int[]{1, 3, 1, 2, 2, 2}, new int[]{1, 2, 2, 2, 1, 3}, new int[]{1, 2, 2, 3, 1, 2}, new int[]{1, 3, 2, 2, 1, 2}, new int[]{2, 2, 1, 2, 1, 3}, new int[]{2, 2, 1, 3, 1, 2}, new int[]{2, 3, 1, 2, 1, 2}, new int[]{1, 1, 2, 2, 3, 2}, new int[]{1, 2, 2, 1, 3, 2}, new int[]{1, 2, 2, 2, 3, 1}, new int[]{1, 1, 3, 2, 2, 2}, new int[]{1, 2, 3, 1, 2, 2}, new int[]{1, 2, 3, 2, 2, 1}, new int[]{2, 2, 3, 2, 1, 1}, new int[]{2, 2, 1, 1, 3, 2}, new int[]{2, 2, 1, 2, 3, 1}, new int[]{2, 1, 3, 2, 1, 2}, new int[]{2, 2, 3, 1, 1, 2}, new int[]{3, 1, 2, 1, 3, 1}, new int[]{3, 1, 1, 2, 2, 2}, new int[]{3, 2, 1, 1, 2, 2}, new int[]{3, 2, 1, 2, 2, 1}, new int[]{3, 1, 2, 2, 1, 2}, new int[]{3, 2, 2, 1, 1, 2}, new int[]{3, 2, 2, 2, 1, 1}, new int[]{2, 1, 2, 1, 2, 3}, new int[]{2, 1, 2, 3, 2, 1}, new int[]{2, 3, 2, 1, 2, 1}, new int[]{1, 1, 1, 3, 2, 3}, new int[]{1, 3, 1, 1, 2, 3}, new int[]{1, 3, 1, 3, 2, 1}, new int[]{1, 1, 2, 3, 1, 3}, new int[]{1, 3, 2, 1, 1, 3}, new int[]{1, 3, 2, 3, 1, 1}, new int[]{2, 1, 1, 3, 1, 3}, new int[]{2, 3, 1, 1, 1, 3}, new int[]{2, 3, 1, 3, 1, 1}, new int[]{1, 1, 2, 1, 3, 3}, new int[]{1, 1, 2, 3, 3, 1}, new int[]{1, 3, 2, 1, 3, 1}, new int[]{1, 1, 3, 1, 2, 3}, new int[]{1, 1, 3, 3, 2, 1}, new int[]{1, 3, 3, 1, 2, 1}, new int[]{3, 1, 3, 1, 2, 1}, new int[]{2, 1, 1, 3, 3, 1}, new int[]{2, 3, 1, 1, 3, 1}, new int[]{2, 1, 3, 1, 1, 3}, new int[]{2, 1, 3, 3, 1, 1}, new int[]{2, 1, 3, 1, 3, 1}, new int[]{3, 1, 1, 1, 2, 3}, new int[]{3, 1, 1, 3, 2, 1}, new int[]{3, 3, 1, 1, 2, 1}, new int[]{3, 1, 2, 1, 1, 3}, new int[]{3, 1, 2, 3, 1, 1}, new int[]{3, 3, 2, 1, 1, 1}, new int[]{3, 1, 4, 1, 1, 1}, new int[]{2, 2, 1, 4, 1, 1}, new int[]{4, 3, 1, 1, 1, 1}, new int[]{1, 1, 1, 2, 2, 4}, new int[]{1, 1, 1, 4, 2, 2}, new int[]{1, 2, 1, 1, 2, 4}, new int[]{1, 2, 1, 4, 2, 1}, new int[]{1, 4, 1, 1, 2, 2}, new int[]{1, 4, 1, 2, 2, 1}, new int[]{1, 1, 2, 2, 1, 4}, new int[]{1, 1, 2, 4, 1, 2}, new int[]{1, 2, 2, 1, 1, 4}, new int[]{1, 2, 2, 4, 1, 1}, new int[]{1, 4, 2, 1, 1, 2}, new int[]{1, 4, 2, 2, 1, 1}, new int[]{2, 4, 1, 2, 1, 1}, new int[]{2, 2, 1, 1, 1, 4}, new int[]{4, 1, 3, 1, 1, 1}, new int[]{2, 4, 1, 1, 1, 2}, new int[]{1, 3, 4, 1, 1, 1}, new int[]{1, 1, 1, 2, 4, 2}, new int[]{1, 2, 1, 1, 4, 2}, new int[]{1, 2, 1, 2, 4, 1}, new int[]{1, 1, 4, 2, 1, 2}, new int[]{1, 2, 4, 1, 1, 2}, new int[]{1, 2, 4, 2, 1, 1}, new int[]{4, 1, 1, 2, 1, 2}, new int[]{4, 2, 1, 1, 1, 2}, new int[]{4, 2, 1, 2, 1, 1}, new int[]{2, 1, 2, 1, 4, 1}, new int[]{2, 1, 4, 1, 2, 1}, new int[]{4, 1, 2, 1, 2, 1}, new int[]{1, 1, 1, 1, 4, 3}, new int[]{1, 1, 1, 3, 4, 1}, new int[]{1, 3, 1, 1, 4, 1}, new int[]{1, 1, 4, 1, 1, 3}, new int[]{1, 1, 4, 3, 1, 1}, new int[]{4, 1, 1, 1, 1, 3}, new int[]{4, 1, 1, 3, 1, 1}, new int[]{1, 1, 3, 1, 4, 1}, new int[]{1, 1, 4, 1, 3, 1}, new int[]{3, 1, 1, 1, 4, 1}, new int[]{4, 1, 1, 1, 3, 1}, new int[]{2, 1, 1, 4, 1, 2}, new int[]{2, 1, 1, 2, 1, 4}, new int[]{2, 1, 1, 2, 3, 2}, new int[]{2, 3, 3, 1, 1, 1, 2}};

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x015e */
    /* JADX WARN: Code duplicated, block: B:102:0x0164 */
    /* JADX WARN: Code duplicated, block: B:103:0x0168 */
    /* JADX WARN: Code duplicated, block: B:104:0x016e */
    /* JADX WARN: Code duplicated, block: B:106:0x0172 */
    /* JADX WARN: Code duplicated, block: B:107:0x0174 */
    /* JADX WARN: Code duplicated, block: B:111:0x017d */
    /* JADX WARN: Code duplicated, block: B:112:0x017f */
    /* JADX WARN: Code duplicated, block: B:113:0x0181 */
    /* JADX WARN: Code duplicated, block: B:139:0x008e */
    /* JADX WARN: Code duplicated, block: B:141:0x0182 */
    /* JADX WARN: Code duplicated, block: B:17:0x005a */
    /* JADX WARN: Code duplicated, block: B:19:0x006a */
    /* JADX WARN: Code duplicated, block: B:21:0x006e */
    /* JADX WARN: Code duplicated, block: B:24:0x0079 */
    /* JADX WARN: Code duplicated, block: B:26:0x0083 */
    /* JADX WARN: Code duplicated, block: B:28:0x008a */
    /* JADX WARN: Code duplicated, block: B:31:0x0093 */
    /* JADX WARN: Code duplicated, block: B:33:0x0097 */
    /* JADX WARN: Code duplicated, block: B:34:0x0099 */
    /* JADX WARN: Code duplicated, block: B:35:0x00a1 */
    /* JADX WARN: Code duplicated, block: B:36:0x00aa */
    /* JADX WARN: Code duplicated, block: B:37:0x00ac */
    /* JADX WARN: Code duplicated, block: B:38:0x00ae */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5 */
    /* JADX WARN: Code duplicated, block: B:40:0x00bc */
    /* JADX WARN: Code duplicated, block: B:41:0x00be */
    /* JADX WARN: Code duplicated, block: B:43:0x00c2 */
    /* JADX WARN: Code duplicated, block: B:45:0x00c7 */
    /* JADX WARN: Code duplicated, block: B:46:0x00c9 */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf */
    /* JADX WARN: Code duplicated, block: B:49:0x00d4 */
    /* JADX WARN: Code duplicated, block: B:50:0x00db */
    /* JADX WARN: Code duplicated, block: B:51:0x00dd */
    /* JADX WARN: Code duplicated, block: B:54:0x00e2 */
    /* JADX WARN: Code duplicated, block: B:56:0x00e5 */
    /* JADX WARN: Code duplicated, block: B:57:0x00e7 */
    /* JADX WARN: Code duplicated, block: B:59:0x00ee */
    /* JADX WARN: Code duplicated, block: B:60:0x00f0 */
    /* JADX WARN: Code duplicated, block: B:61:0x00f2 */
    /* JADX WARN: Code duplicated, block: B:62:0x00f9 */
    /* JADX WARN: Code duplicated, block: B:64:0x0104 */
    /* JADX WARN: Code duplicated, block: B:65:0x0106 */
    /* JADX WARN: Code duplicated, block: B:67:0x010a */
    /* JADX WARN: Code duplicated, block: B:69:0x010e */
    /* JADX WARN: Code duplicated, block: B:70:0x0110 */
    /* JADX WARN: Code duplicated, block: B:72:0x0116 */
    /* JADX WARN: Code duplicated, block: B:73:0x011a */
    /* JADX WARN: Code duplicated, block: B:74:0x0120 */
    /* JADX WARN: Code duplicated, block: B:75:0x0122 */
    /* JADX WARN: Code duplicated, block: B:76:0x0124 */
    /* JADX WARN: Code duplicated, block: B:77:0x0126 */
    /* JADX WARN: Code duplicated, block: B:79:0x012a */
    /* JADX WARN: Code duplicated, block: B:80:0x012c */
    /* JADX WARN: Code duplicated, block: B:81:0x012e */
    /* JADX WARN: Code duplicated, block: B:82:0x0131 */
    /* JADX WARN: Code duplicated, block: B:83:0x0137 */
    /* JADX WARN: Code duplicated, block: B:85:0x013b */
    /* JADX WARN: Code duplicated, block: B:88:0x0141 */
    /* JADX WARN: Code duplicated, block: B:90:0x0145 */
    /* JADX WARN: Code duplicated, block: B:92:0x0149 */
    /* JADX WARN: Code duplicated, block: B:94:0x0152 */
    /* JADX WARN: Code duplicated, block: B:95:0x0154 */
    /* JADX WARN: Code duplicated, block: B:97:0x0158 */
    /* JADX WARN: Code duplicated, block: B:99:0x015c */
    /*  JADX ERROR: kjvsq2 in pass: RegionMakerVisitor
        ny4cht.kjvsq2: Regions count limit reached at block B:31:0x0093
        	at eate3n.ngr4dr.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
        	at eate3n.ngr4dr.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
        */
    @Override // j6.q
    public w5.i b(int r25, a6.a r26, java.util.Map<com.google.zxing.DecodeHintType, ?> r27) throws com.google.zxing.NotFoundException, com.google.zxing.FormatException, com.google.zxing.ChecksumException {
        /*
            Method dump skipped, instruction units count: 626
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j6.c.b(int, a6.a, java.util.Map):w5.i");
    }

    public static int g(a6.a aVar, int[] iArr, int i) throws NotFoundException {
        q.e(aVar, i, iArr);
        float f = 0.25f;
        int i3 = -1;
        int i4 = 0;
        while (true) {
            int[][] iArr2 = a;
            if (i4 >= iArr2.length) {
                break;
            }
            float fD = q.d(iArr, iArr2[i4], 0.7f);
            if (fD < f) {
                i3 = i4;
                f = fD;
            }
            i4++;
        }
        if (i3 >= 0) {
            return i3;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int[] h(a6.a aVar) throws NotFoundException {
        int iL = aVar.l();
        int iJ = aVar.j(0);
        int[] iArr = new int[6];
        boolean z = false;
        int i = 0;
        int i3 = iJ;
        while (iJ < iL) {
            if (aVar.g(iJ) != z) {
                iArr[i] = iArr[i] + 1;
            } else {
                if (i == 5) {
                    float f = 0.25f;
                    int i4 = -1;
                    for (int i5 = 103; i5 <= 105; i5++) {
                        float fD = q.d(iArr, a[i5], 0.7f);
                        if (fD < f) {
                            i4 = i5;
                            f = fD;
                        }
                    }
                    if (i4 >= 0 && aVar.n(Math.max(0, i3 - ((iJ - i3) / 2)), i3, false)) {
                        return new int[]{i3, iJ, i4};
                    }
                    i3 += iArr[0] + iArr[1];
                    int i6 = i - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i6);
                    iArr[i6] = 0;
                    iArr[i] = 0;
                    i--;
                } else {
                    i++;
                }
                iArr[i] = 1;
                z = !z;
            }
            iJ++;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
