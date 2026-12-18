package com.ironsource.adqualitysdk.sdk.i;

import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ev extends eo {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f769 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f770 = {337};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static boolean f771 = true;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f772 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static boolean f773 = true;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f774 = 277;

    @Override // com.ironsource.adqualitysdk.sdk.i.ef
    /* JADX INFO: renamed from: ﻐ */
    public final String mo876() {
        int i = f772 + 21;
        f769 = i % 128;
        return m899(null, null, (i % 2 == 0 ? ']' : (char) 27) != 27 ? (ExpandableListView.getPackedPositionForChild(1, 1) > 1L ? 1 : (ExpandableListView.getPackedPositionForChild(1, 1) == 1L ? 0 : -1)) * 41 : 126 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), "\u0081").intern();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m899(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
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
            char[] cArr2 = f770;
            int i2 = f774;
            if (f771) {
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
            if (f773) {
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

    @Override // com.ironsource.adqualitysdk.sdk.i.ek
    /* JADX INFO: renamed from: ﻛ */
    public final boolean mo886(int i) {
        int i2 = f769;
        int i3 = i2 + R$styleable.AppCompatTheme_windowActionModeOverlay;
        f772 = i3 % 128;
        int i4 = i3 % 2;
        if (!(i < 0)) {
            return false;
        }
        int i5 = i2 + 19;
        f772 = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i2 + 11;
        f772 = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    public ev(ee eeVar, ee eeVar2, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
    }
}
