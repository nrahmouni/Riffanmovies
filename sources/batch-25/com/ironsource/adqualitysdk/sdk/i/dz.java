package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class dz extends ee {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f675 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f676 = 47089;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f677;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f678;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f679;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f680;

    public final boolean equals(Object obj) {
        if (this == obj) {
            int i = f675 + R$styleable.AppCompatTheme_switchStyle;
            f679 = i % 128;
            int i2 = i % 2;
            return true;
        }
        if ((obj == null) || dz.class != obj.getClass()) {
            return false;
        }
        String str = this.f680;
        String str2 = ((dz) obj).f680;
        if (str != null) {
            return str.equals(str2);
        }
        if (!(str2 == null)) {
            return false;
        }
        int i3 = f679 + 11;
        f675 = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m859(int i, char c, String str, String str2, String str3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (j.ﾒ) {
            char[] cArr4 = (char[]) cArr3.clone();
            char[] cArr5 = (char[]) cArr.clone();
            cArr4[0] = (char) (c ^ cArr4[0]);
            cArr5[2] = (char) (cArr5[2] + ((char) i));
            int length = cArr2.length;
            char[] cArr6 = new char[length];
            j.ﻐ = 0;
            while (true) {
                int i2 = j.ﻐ;
                if (i2 < length) {
                    int i3 = (i2 + 2) % 4;
                    int i4 = (i2 + 3) % 4;
                    int i5 = cArr4[i2 % 4] * 32718;
                    char c2 = cArr5[i3];
                    char c3 = (char) ((i5 + c2) % 65535);
                    j.ｋ = c3;
                    cArr5[i4] = (char) (((cArr4[i4] * 32718) + c2) / 65535);
                    cArr4[i4] = c3;
                    int i6 = j.ﻐ;
                    cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f677) ^ ((long) f678)) ^ ((long) f676));
                    j.ﻐ = i6 + 1;
                } else {
                    str4 = new String(cArr6);
                }
            }
        }
        return str4;
    }

    public final int hashCode() {
        int i = f675 + 53;
        int i2 = i % 128;
        f679 = i2;
        int i3 = i % 2;
        String str = this.f680;
        if (!(str != null)) {
            return 0;
        }
        int i4 = i2 + 73;
        f675 = i4 % 128;
        if (i4 % 2 != 0) {
            return str.hashCode();
        }
        str.hashCode();
        throw null;
    }

    public final String toString() {
        int i = f675;
        int i2 = i + 65;
        f679 = i2 % 128;
        int i3 = i2 % 2;
        String str = this.f680;
        int i4 = i + 73;
        f679 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ee
    /* JADX INFO: renamed from: ｋ */
    public final du mo839(dr drVar, cp cpVar) {
        du duVar = new du(cpVar.ﻛ().ﾒ(kd.ｋ(this.f680, m859(TextUtils.getOffsetBefore("", 0), (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 16879), "捭ꔮ\uee30\uf341", "摻㽾땘톈䪯휓", "\u0000\u0000\u0000\u0000").intern())));
        int i = f679 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
        f675 = i % 128;
        int i2 = i % 2;
        return duVar;
    }

    public dz(String str, dm dmVar) {
        super(dmVar);
        this.f680 = dw.m840(str);
    }
}
