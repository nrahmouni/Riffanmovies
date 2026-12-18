package com.ironsource.adqualitysdk.sdk.i;

import com.leaf.library.R$styleable;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class cz {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f482 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f483;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f484 = {16, '1', 'R', 'g', 'n', 'n', 'q', 'J', 'A', 'b', 'j', 's', 227, 232, 148, 148};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static <T> boolean m632(List<Object> list, int i, Class<T> cls) {
        int i2 = f483 + 31;
        f482 = i2 % 128;
        int i3 = i2 % 2;
        Object obj = list.get(i);
        if ((obj != null ? (char) 27 : '\n') != '\n') {
            int i4 = f483 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
            f482 = i4 % 128;
            boolean z = i4 % 2 == 0;
            Class<?> cls2 = obj.getClass();
            if (z) {
                cls.isAssignableFrom(cls2);
                throw null;
            }
            if (!cls.isAssignableFrom(cls2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static <T> T m633(List<Object> list, int i, Class<T> cls) {
        int i2 = f483 + 39;
        f482 = i2 % 128;
        int i3 = i2 % 2;
        T t = (T) list.get(i);
        if (t != null) {
            int i4 = f482 + 37;
            f483 = i4 % 128;
            int i5 = i4 % 2;
            if (!(cls.isAssignableFrom(t.getClass()))) {
                StringBuilder sb = new StringBuilder();
                sb.append(m631(false, new int[]{0, 12, 0, 1}, "\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001").intern());
                sb.append(t.getClass().getName());
                sb.append(m631(true, new int[]{12, 4, R$styleable.AppCompatTheme_viewInflaterClass, 3}, (String) null).intern());
                sb.append(cls.getName());
                throw new ClassCastException(sb.toString());
            }
        }
        int i6 = f483 + 59;
        f482 = i6 % 128;
        if (i6 % 2 != 0) {
            return t;
        }
        int i7 = 24 / 0;
        return t;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m631(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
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
            System.arraycopy(f484, i, cArr, 0, i2);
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

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static List<Object> m634(List<Object> list, int i) {
        List<Object> list2;
        ArrayList arrayList = new ArrayList();
        if (!(list.size() > i)) {
            return arrayList;
        }
        int i2 = f483 + 75;
        f482 = i2 % 128;
        if (i2 % 2 != 0) {
            if (!m632(list, i, List.class)) {
                return arrayList;
            }
        } else {
            int i3 = 39 / 0;
            if (!m632(list, i, List.class)) {
                return arrayList;
            }
        }
        int i4 = f482 + 81;
        f483 = i4 % 128;
        if (!(i4 % 2 == 0)) {
            list2 = (List) m633(list, i, List.class);
            int i5 = 67 / 0;
        } else {
            list2 = (List) m633(list, i, List.class);
        }
        return list2;
    }
}
