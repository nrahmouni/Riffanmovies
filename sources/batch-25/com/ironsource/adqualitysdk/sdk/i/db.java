package com.ironsource.adqualitysdk.sdk.i;

import java.io.UnsupportedEncodingException;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class db extends cz {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f488 = {'\"', '[', 'r', 'p', 'p', 'I', 'A', 'j', 'k', 'c', 'j', 'n', 'k', 'j', 'C', 'F', 'i', 'l', 'n', 'k', 'i', 'B', 'I', 's', 'q', 'n', 'g', 'a', 'g', 'h'};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f489 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f490 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final it m645(final cp cpVar, List<Object> list, final dr drVar) {
        final List<Object> listM634;
        try {
            if ((cz.m632(list, 0, it.class) ? '(' : (char) 17) != 17) {
                it itVar = (it) cz.m633(list, 0, it.class);
                int i = f489 + 59;
                f490 = i % 128;
                int i2 = i % 2;
                return itVar;
            }
            final dt dtVar = (dt) cz.m633(list, 0, dt.class);
            if (!(list.size() > 2)) {
                listM634 = cz.m634(list, 1);
            } else {
                int i3 = f489 + 9;
                f490 = i3 % 128;
                int i4 = i3 % 2;
                listM634 = cz.m634(list, 2);
            }
            return new it() { // from class: com.ironsource.adqualitysdk.sdk.i.db.2
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m649() {
                    listM634.add(0, this);
                    dtVar.m825(drVar, cpVar, listM634);
                    listM634.remove(0);
                }
            };
        } catch (Exception e) {
            cq.m569(cpVar.ﺙ(), m640(false, new int[]{0, 30, 0, 0}, "\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001").intern(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Object m648(cp cpVar, List<Object> list, dr drVar) {
        int i = f489 + 93;
        f490 = i % 128;
        if ((i % 2 == 0 ? 'A' : '*') == 'A') {
            s.ﾇ(m645(cpVar, list, drVar));
            throw null;
        }
        s.ﾇ(m645(cpVar, list, drVar));
        int i2 = f489 + 31;
        f490 = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final Object m642(cp cpVar, List<Object> list, dr drVar) {
        int i = f489 + 13;
        f490 = i % 128;
        if ((i % 2 == 0 ? '=' : '9') != '=') {
            s.ﻛ(m645(cpVar, list, drVar), m641(list));
            return null;
        }
        s.ﻛ(m645(cpVar, list, drVar), m641(list));
        int i2 = 53 / 0;
        return null;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final Object m643(cp cpVar, List<Object> list, dr drVar) {
        int i = f489 + 17;
        f490 = i % 128;
        int i2 = i % 2;
        s.ﾒ(m645(cpVar, list, drVar));
        int i3 = f489 + 11;
        f490 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final Object m644(cp cpVar, List<Object> list, dr drVar) {
        int i = f490 + 5;
        f489 = i % 128;
        if (!(i % 2 == 0)) {
            s.ｋ(m645(cpVar, list, drVar));
            int i2 = 58 / 0;
        } else {
            s.ｋ(m645(cpVar, list, drVar));
        }
        int i3 = f490 + 59;
        f489 = i3 % 128;
        if ((i3 % 2 == 0 ? (char) 3 : ';') == 3) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Object m646(cp cpVar, List<Object> list, dr drVar) {
        int i = f490 + 59;
        f489 = i % 128;
        if ((i % 2 != 0 ? 'c' : '0') == 'c') {
            s.ﻐ(m645(cpVar, list, drVar));
            throw null;
        }
        s.ﻐ(m645(cpVar, list, drVar));
        int i2 = f490 + 77;
        f489 = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final Object m647(cp cpVar, List<Object> list, dr drVar) {
        int i = f489 + 81;
        f490 = i % 128;
        int i2 = i % 2;
        s.ﻐ(m645(cpVar, list, drVar), m641(list));
        int i3 = f490 + 67;
        f489 = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d */
    /* JADX WARN: Code duplicated, block: B:19:0x0034 */
    /* JADX WARN: Code duplicated, block: B:21:0x0037 */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long m641(List<Object> list) {
        int iIntValue;
        long j = 0;
        if ((list.size() > 1 ? '4' : 'R') != 'R') {
            if (cz.m632(list, 1, Integer.class)) {
                iIntValue = ((Integer) cz.m633(list, 1, Integer.class)).intValue();
            } else {
                if (list.size() > 2) {
                    int i = f490 + 43;
                    f489 = i % 128;
                    int i2 = i % 2;
                    iIntValue = ((Integer) cz.m633(list, 2, Integer.class)).intValue();
                }
            }
            j = iIntValue;
        } else {
            if (list.size() > 2) {
                int i3 = f490 + 43;
                f489 = i3 % 128;
                int i4 = i3 % 2;
                iIntValue = ((Integer) cz.m633(list, 2, Integer.class)).intValue();
                j = iIntValue;
            }
        }
        int i5 = f489 + 95;
        f490 = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m640(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (h.ﾒ) {
            int i = iArr[0];
            int i2 = iArr[1];
            int i3 = iArr[2];
            int i4 = iArr[3];
            char[] cArr = new char[i2];
            System.arraycopy(f488, i, cArr, 0, i2);
            if (bArr != null) {
                char[] cArr2 = new char[i2];
                h.ﾇ = 0;
                char c = 0;
                while (true) {
                    int i5 = h.ﾇ;
                    if (i5 >= i2) {
                        break;
                    }
                    if (bArr[i5] == 1) {
                        cArr2[i5] = (char) (((cArr[i5] << 1) + 1) - c);
                    } else {
                        cArr2[i5] = (char) ((cArr[i5] << 1) - c);
                    }
                    c = cArr2[i5];
                    h.ﾇ = i5 + 1;
                }
                cArr = cArr2;
            }
            if (i4 > 0) {
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr, 0, cArr3, 0, i2);
                int i6 = i2 - i4;
                System.arraycopy(cArr3, 0, cArr, i6, i4);
                System.arraycopy(cArr3, i4, cArr, 0, i6);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                h.ﾇ = 0;
                while (true) {
                    int i7 = h.ﾇ;
                    if (i7 >= i2) {
                        break;
                    }
                    cArr4[i7] = cArr[(i2 - i7) - 1];
                    h.ﾇ = i7 + 1;
                }
                cArr = cArr4;
            }
            if (i3 > 0) {
                h.ﾇ = 0;
                while (true) {
                    int i8 = h.ﾇ;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr[i8] = (char) (cArr[i8] - iArr[2]);
                    h.ﾇ = i8 + 1;
                }
            }
            str2 = new String(cArr);
        }
        return str2;
    }
}
