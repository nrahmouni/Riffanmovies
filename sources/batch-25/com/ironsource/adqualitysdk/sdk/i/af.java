package com.ironsource.adqualitysdk.sdk.i;

import com.leaf.library.R$styleable;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class af implements Comparable<af> {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f51 = {'9', 's', 127, 249, 151, 300, 295, 296, '4', 'f', 'l'};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f52 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f53 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private jd f54;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static List<String> m47() {
        int i = f52 + 75;
        f53 = i % 128;
        int i2 = i % 2;
        List<String> listAsList = Arrays.asList(ik.Ῡ);
        int i3 = f52 + 97;
        f53 = i3 % 128;
        int i4 = i3 % 2;
        return listAsList;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final synchronized JSONObject m48() {
        JSONObject jSONObject;
        int i = f53 + 97;
        f52 = i % 128;
        if (!(i % 2 != 0)) {
            jSONObject = this.f54.ﾒ();
        } else {
            jSONObject = this.f54.ﾒ();
            int i2 = 31 / 0;
        }
        int i3 = f52 + 61;
        f53 = i3 % 128;
        int i4 = i3 % 2;
        return jSONObject;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized void m51(int i) {
        int i2 = f53 + 25;
        f52 = i2 % 128;
        int i3 = i2 % 2;
        if (!(this.f54.ﾒ() == null)) {
            int i4 = f53 + 73;
            f52 = i4 % 128;
            if ((i4 % 2 != 0 ? 'W' : '#') != '#') {
                kc.ﾒ(this.f54.ﾒ(), i, m47());
                throw null;
            }
            kc.ﾒ(this.f54.ﾒ(), i, m47());
        }
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private long m41() throws UnsupportedEncodingException {
        JSONObject jSONObjectM48;
        String strM44;
        int i = f52 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
        f53 = i % 128;
        if (i % 2 == 0) {
            jSONObjectM48 = m48();
            strM44 = m44(false, new int[]{0, 2, 0, 0}, "\u0001\u0001");
        } else {
            jSONObjectM48 = m48();
            strM44 = m44(true, new int[]{0, 2, 0, 0}, "\u0001\u0001");
        }
        long jOptLong = jSONObjectM48.optLong(strM44.intern());
        int i2 = f52 + R$styleable.AppCompatTheme_windowMinWidthMinor;
        f53 = i2 % 128;
        if (!(i2 % 2 == 0)) {
            return jOptLong;
        }
        int i3 = 40 / 0;
        return jOptLong;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private long m42() throws UnsupportedEncodingException {
        JSONObject jSONObjectM48;
        String strM44;
        int i = f52 + 41;
        f53 = i % 128;
        if (!(i % 2 == 0)) {
            jSONObjectM48 = m48();
            strM44 = m44(true, new int[]{2, 2, 144, 2}, "\u0000\u0001");
        } else {
            jSONObjectM48 = m48();
            strM44 = m44(false, new int[]{2, 2, 144, 2}, "\u0000\u0001");
        }
        long jOptInt = jSONObjectM48.optInt(strM44.intern());
        int i2 = f53 + 71;
        f52 = i2 % 128;
        int i3 = i2 % 2;
        return jOptInt;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private String m43() {
        int i = f52 + 31;
        f53 = i % 128;
        if (i % 2 == 0) {
            this.f54.ﻛ();
            throw null;
        }
        String str = this.f54.ﻛ();
        int i2 = f52 + 13;
        f53 = i2 % 128;
        int i3 = i2 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m44(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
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
            System.arraycopy(f51, i, cArr, 0, i2);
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

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private int m46(af afVar) throws UnsupportedEncodingException {
        long jM41 = m41();
        long jM42 = afVar.m41();
        if ((jM41 < jM42 ? (char) 22 : '\t') != '\t') {
            int i = f53 + 51;
            f52 = i % 128;
            int i2 = i % 2;
            return -1;
        }
        if ((jM41 == jM42 ? '=' : '!') != '!') {
            int i3 = f53 + 71;
            f52 = i3 % 128;
            int i4 = i3 % 2;
            return m45(afVar);
        }
        int i5 = f52 + 31;
        f53 = i5 % 128;
        int i6 = i5 % 2;
        return 1;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(af afVar) throws UnsupportedEncodingException {
        int i = f53 + 63;
        f52 = i % 128;
        af afVar2 = afVar;
        if (!(i % 2 != 0)) {
            return m46(afVar2);
        }
        m46(afVar2);
        throw null;
    }

    public final boolean equals(Object obj) {
        int i = f53 + 57;
        int i2 = i % 128;
        f52 = i2;
        int i3 = i % 2;
        if (this == obj) {
            int i4 = i2 + 45;
            f53 = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i2 + 7;
            f53 = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (obj == null || af.class != obj.getClass()) {
            return false;
        }
        boolean zEquals = m43().equals(((af) obj).m43());
        int i8 = f53 + 51;
        f52 = i8 % 128;
        if (i8 % 2 == 0) {
            return zEquals;
        }
        int i9 = 38 / 0;
        return zEquals;
    }

    public final String toString() {
        int i = f53 + R$styleable.AppCompatTheme_textColorSearchUrl;
        f52 = i % 128;
        int i2 = i % 2;
        String string = m48().toString();
        int i3 = f53 + 35;
        f52 = i3 % 128;
        if ((i3 % 2 != 0 ? 'U' : 'E') != 'U') {
            return string;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m49() {
        int i = f53 + 65;
        f52 = i % 128;
        int i2 = i % 2;
        String strOptString = m48().optString(m44(false, new int[]{4, 4, 190, 0}, "\u0000\u0000\u0001\u0001").intern());
        int i3 = f52 + 55;
        f53 = i3 % 128;
        if ((i3 % 2 == 0 ? (char) 24 : ')') == ')') {
            return strOptString;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m53() {
        int i = f53 + 7;
        f52 = i % 128;
        int i2 = i % 2;
        String strOptString = m48().optString(m44(false, new int[]{8, 3, 0, 2}, "\u0001\u0001\u0001").intern(), null);
        int i3 = f53 + 49;
        f52 = i3 % 128;
        if ((i3 % 2 != 0 ? 'J' : (char) 28) == 28) {
            return strOptString;
        }
        int i4 = 12 / 0;
        return strOptString;
    }

    public af(jd jdVar) {
        this.f54 = jdVar;
    }

    public final int hashCode() {
        char c;
        if (m48() != null) {
            c = 0;
        } else {
            c = 18;
        }
        if (c != 18) {
            int i = f53 + 3;
            f52 = i % 128;
            int i2 = i % 2;
            return m48().hashCode();
        }
        int i3 = f52 + 87;
        f53 = i3 % 128;
        int i4 = i3 % 2;
        return 0;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final jd m50() {
        int i = f53 + 27;
        int i2 = i % 128;
        f52 = i2;
        int i3 = i % 2;
        jd jdVar = this.f54;
        int i4 = i2 + 15;
        f53 = i4 % 128;
        if (!(i4 % 2 == 0)) {
            return jdVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m52(String str) throws UnsupportedEncodingException {
        JSONObject jSONObjectM48;
        String strM44;
        int i = f52 + 39;
        f53 = i % 128;
        try {
            if (i % 2 != 0) {
                jSONObjectM48 = m48();
                strM44 = m44(false, new int[]{8, 3, 0, 2}, "\u0001\u0001\u0001");
            } else {
                jSONObjectM48 = m48();
                strM44 = m44(true, new int[]{8, 3, 0, 2}, "\u0001\u0001\u0001");
            }
            jSONObjectM48.put(strM44.intern(), str);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private int m45(af afVar) throws UnsupportedEncodingException {
        int i = f53 + 47;
        f52 = i % 128;
        int i2 = i % 2;
        long jM42 = m42();
        long jM43 = afVar.m42();
        if (jM42 < jM43) {
            int i3 = f53 + 45;
            f52 = i3 % 128;
            int i4 = i3 % 2;
            return -1;
        }
        if (jM42 != jM43) {
            return 1;
        }
        int i5 = f52 + 3;
        f53 = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }
}
