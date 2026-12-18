package sg.bigo.ads.common.m;

import sg.bigo.ads.common.utils.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a {
    private static final int[] a = {1, 3, 4, 2, 7, 9, 10};
    private static final int[] b = {2, 7, 9, 10};

    /* JADX WARN: Code duplicated, block: B:19:0x004d */
    /* JADX WARN: Code duplicated, block: B:21:0x0057 */
    /* JADX WARN: Code duplicated, block: B:23:0x005e */
    /* JADX WARN: Code duplicated, block: B:25:0x0064 */
    /* JADX WARN: Code duplicated, block: B:27:0x006b */
    /* JADX WARN: Code duplicated, block: B:29:0x0071 */
    /* JADX WARN: Code duplicated, block: B:32:0x0086 */
    /* JADX WARN: Code duplicated, block: B:34:0x008b */
    /* JADX WARN: Code duplicated, block: B:37:0x005c */
    /* JADX WARN: Code duplicated, block: B:38:0x007b */
    public static boolean a() {
        String strConcat;
        boolean z;
        String strD;
        int[] iArr;
        int length;
        int i;
        int i2;
        String strConcat2;
        boolean z2;
        if (!b()) {
            return true;
        }
        String strB = b.b();
        if (!q.a(strB)) {
            if (strB.length() < 11) {
                strConcat = "purposeConsents length < 11, so return false";
            } else {
                int[] iArr2 = a;
                int length2 = iArr2.length;
                int i3 = 0;
                while (true) {
                    if (i3 < length2) {
                        int i4 = iArr2[i3];
                        if (strB.charAt(i4 - 1) == '0') {
                            strConcat = "purposeConsents return false ,the checkBit is: ".concat(String.valueOf(i4));
                        } else {
                            i3++;
                        }
                    }
                }
            }
            sg.bigo.ads.common.t.a.a(0, 3, "GdprHelper", strConcat);
            z = false;
            if (z) {
                strD = b.d();
                if (q.a(strD)) {
                    sg.bigo.ads.common.t.a.a(0, 3, "GdprHelper", "purposeLegitimateInterests is empty, so return true");
                } else {
                    if (strD.length() < 11) {
                        strConcat2 = "purposeLegitimateInterests length < 11, so return false";
                    } else {
                        iArr = b;
                        length = iArr.length;
                        i = 0;
                        while (true) {
                            if (i < length) {
                                i2 = iArr[i];
                                if (strD.charAt(i2 - 1) == '0') {
                                    strConcat2 = "purposeLegitimateInterests return false ,the checkBit is: ".concat(String.valueOf(i2));
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                    sg.bigo.ads.common.t.a.a(0, 3, "GdprHelper", strConcat2);
                    z2 = false;
                    if (z2) {
                        return true;
                    }
                }
                z2 = true;
                if (z2) {
                    return true;
                }
            }
            return false;
        }
        sg.bigo.ads.common.t.a.a(0, 3, "GdprHelper", "purposeConsents is empty, so return true");
        z = true;
        if (z) {
            strD = b.d();
            if (q.a(strD)) {
                sg.bigo.ads.common.t.a.a(0, 3, "GdprHelper", "purposeLegitimateInterests is empty, so return true");
            } else {
                if (strD.length() < 11) {
                    strConcat2 = "purposeLegitimateInterests length < 11, so return false";
                } else {
                    iArr = b;
                    length = iArr.length;
                    i = 0;
                    while (true) {
                        if (i < length) {
                            i2 = iArr[i];
                            if (strD.charAt(i2 - 1) == '0') {
                                strConcat2 = "purposeLegitimateInterests return false ,the checkBit is: ".concat(String.valueOf(i2));
                            } else {
                                i++;
                            }
                        }
                    }
                }
                sg.bigo.ads.common.t.a.a(0, 3, "GdprHelper", strConcat2);
                z2 = false;
                if (z2) {
                    return true;
                }
            }
            z2 = true;
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public static boolean b() {
        return b.c() == 1;
    }
}
