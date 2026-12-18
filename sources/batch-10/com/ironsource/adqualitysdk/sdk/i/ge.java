package com.ironsource.adqualitysdk.sdk.i;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ge extends gi {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f342 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f343 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f344 = 77;

    public static class a extends ge {

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static int f345 = 1;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static char[] f346 = {193, 205, 203, 140, 192, 215, 210, 195, 194, 191, 204, 209, 201, 206, 178, 159, 177};

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static boolean f347 = true;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static int f348 = 94;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static boolean f349 = true;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static int f350;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m314(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
            Object bytes = str2;
            if (str2 != null) {
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (o.ｋ) {
                char[] cArr2 = f346;
                int i2 = f348;
                if (f347) {
                    int length = bArr.length;
                    o.ﾇ = length;
                    char[] cArr3 = new char[length];
                    o.ﾒ = 0;
                    while (o.ﾒ < o.ﾇ) {
                        int i3 = o.ﾒ;
                        int i4 = o.ﾇ - 1;
                        int i5 = o.ﾒ;
                        cArr3[i3] = (char) (cArr2[bArr[i4 - i5] + i] - i2);
                        o.ﾒ = i5 + 1;
                    }
                    return new String(cArr3);
                }
                if (f349) {
                    int length2 = cArr.length;
                    o.ﾇ = length2;
                    char[] cArr4 = new char[length2];
                    o.ﾒ = 0;
                    while (o.ﾒ < o.ﾇ) {
                        int i6 = o.ﾒ;
                        int i7 = o.ﾇ - 1;
                        int i8 = o.ﾒ;
                        cArr4[i6] = (char) (cArr2[cArr[i7 - i8] - i] - i2);
                        o.ﾒ = i8 + 1;
                    }
                    return new String(cArr4);
                }
                int length3 = iArr.length;
                o.ﾇ = length3;
                char[] cArr5 = new char[length3];
                o.ﾒ = 0;
                while (o.ﾒ < o.ﾇ) {
                    int i9 = o.ﾒ;
                    int i10 = o.ﾇ - 1;
                    int i11 = o.ﾒ;
                    cArr5[i9] = (char) (cArr2[iArr[i10 - i11] - i] - i2);
                    o.ﾒ = i11 + 1;
                }
                return new String(cArr5);
            }
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final String m315() {
            int i = f345 + 87;
            f350 = i % 128;
            int i2 = i % 2;
            String strIntern = m314(null, null, 126 - MotionEvent.axisFromString(""), "\u008d\u0089\u0091\u0089\u0090\u008f\u008f\u0084\u008d\u0089\u008c\u0089\u008a\u008b\u0088\u008e\u0082\u0084\u008d\u0089\u008c\u0084\u0088\u0081\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern();
            int i3 = f350 + 65;
            f345 = i3 % 128;
            int i4 = i3 % 2;
            return strIntern;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final Class m316() {
            int i = f345 + 125;
            f350 = i % 128;
            if ((i % 2 != 0 ? (char) 7 : '\t') == '\t') {
                return TTAdSdk.class;
            }
            throw null;
        }
    }

    public static class c extends ge {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static long f351 = 4192567426532481436L;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static int f352 = 0;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static int f353 = 1;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m317(String str, int i) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (f.ﾒ) {
                char[] cArr2 = f.ﾒ(f351, cArr, i);
                f.ﾇ = 4;
                while (true) {
                    int i2 = f.ﾇ;
                    if (i2 < cArr2.length) {
                        f.ﻛ = i2 - 4;
                        int i3 = f.ﾇ;
                        cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f351));
                        f.ﾇ++;
                    } else {
                        str2 = new String(cArr2, 4, cArr2.length - 4);
                    }
                }
            }
            return str2;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final String m318() {
            int i = f352 + 81;
            f353 = i % 128;
            return m317("ᔄ죜ᕧ儯픊\ue65f䷉脳猖좩羃绨\ud980껁\ue629퐞☱О肤䶉貯ﮮ⫈⬭ᕑ兾핖肩珗좄翬纓\ud875글\ue67e퐃⛭֮肎䷩賚ﬀ⬶⭊ᔷ兄햬", !(i % 2 == 0) ? (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1 : (ViewConfiguration.getScrollFriction() > 1.0f ? 1 : (ViewConfiguration.getScrollFriction() == 1.0f ? 0 : -1)) * (-1)).intern();
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final Class m319() {
            int i = f353 + 61;
            int i2 = i % 128;
            f352 = i2;
            int i3 = i % 2;
            int i4 = i2 + 97;
            f353 = i4 % 128;
            int i5 = i4 % 2;
            return PAGSdk.class;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m311(int i, int i2, int i3, String str, boolean z) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (b.ﻛ) {
            char[] cArr2 = new char[i2];
            b.ｋ = 0;
            while (true) {
                int i4 = b.ｋ;
                if (i4 >= i2) {
                    break;
                }
                b.ﻐ = cArr[i4];
                cArr2[b.ｋ] = (char) (b.ﻐ + i3);
                int i5 = b.ｋ;
                cArr2[i5] = (char) (cArr2[i5] - f344);
                b.ｋ = i5 + 1;
            }
            if (i > 0) {
                b.ﾇ = i;
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr2, 0, cArr3, 0, i2);
                int i6 = b.ﾇ;
                System.arraycopy(cArr3, 0, cArr2, i2 - i6, i6);
                int i7 = b.ﾇ;
                System.arraycopy(cArr3, i7, cArr2, 0, i2 - i7);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                b.ｋ = 0;
                while (true) {
                    int i8 = b.ｋ;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr4[i8] = cArr2[(i2 - i8) - 1];
                    b.ｋ = i8 + 1;
                }
                cArr2 = cArr4;
            }
            str2 = new String(cArr2);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m312() {
        int i = f343 + 103;
        f342 = i % 128;
        String strIntern = ((i % 2 == 0 ? '.' : (char) 24) != 24 ? m311(34 << KeyEvent.keyCodeFromString(""), (ExpandableListView.getPackedPositionForChild(0, 0) > 1L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 1L ? 0 : -1)) + 28, 23794 << (ViewConfiguration.getMinimumFlingVelocity() * 11), "\f�￼\ufff9\u0006\ufffb�\ufffa\u0011", true) : m311(7 - KeyEvent.keyCodeFromString(""), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 10, 181 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), "\f�￼\ufff9\u0006\ufffb�\ufffa\u0011", false)).intern();
        int i2 = f343 + 67;
        f342 = i2 % 128;
        if (i2 % 2 != 0) {
            return strIntern;
        }
        int i3 = 29 / 0;
        return strIntern;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final bg m313() {
        bm bmVar = new bm(ﻛ());
        int i = f343 + 103;
        f342 = i % 128;
        if ((i % 2 == 0 ? '`' : (char) 19) == 19) {
            return bmVar;
        }
        throw null;
    }
}
