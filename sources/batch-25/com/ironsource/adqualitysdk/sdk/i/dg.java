package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.leaf.library.R$styleable;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class dg extends cz implements ck {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static int f503 = 0;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static int f504 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f512;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f513;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private hi f514;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String f516;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static char[] f508 = {'g', 35557, 5492, 40897, 10852, 46326, 16229, 51698, 21620, 57065, 26995, 62437, 32370, 2249, 37732, 'g', 35557, 5492, 40902, 10857, 46318, 16225, 51692, 21589, 57074, 26988, 'a', 35556, 5476, 40915, 10863, 46325, 16242, 51683, 21605, 57045, 26994, 62444, 'g', 35557, 5492, 40897, 10852, 46326, 16229, 51698, 21620, 57065, 26995, 62437, 32370, 2249, 37732, 7635, 43119, 13045, 48498, 18403, 53861, 43865, 8655, 48734, 13548, 33091, 8132, 37963, 25286, 65407, 30168, 49734, 22777, 54597, 41951, 14424, 46793, 847, 's', 35557, 5492, 40915, 10863, 46325, 16242, 51683, 21605, 57045, 26994, 62444, 32339, 2287, 37749, 7666, 43107, 13029, 'g', 35557, 5492, 40897, 10852, 46326, 16229, 51698, 21620, 57065, 26995, 62437, 32370, 2259, 37743, 7669, 43122, 13027, 48485, 18378, 53875, 23791, 59246, 61044, 25839, 64330, 29171, 50287, 23278};

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static long f509 = -3052281562068317568L;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static boolean f505 = true;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static boolean f506 = true;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f510 = 27;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static char[] f507 = {142, 128, 143, '\\', 127, 145, 141, 132, 'd', 130, 'o', 148, 139, '_', 'p', 135, 'a', 137, '|', 'n', 138, 144, '~', 131, 129};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private final JSONObject f515 = IronSourceVideoBridge.jsonObjectInit();

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private final List<String> f511 = new ArrayList();

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private String m674() {
        int i = f504 + 17;
        f503 = i % 128;
        int i2 = i % 2;
        String strOptString = this.f515.optString(ik.ﭴ);
        int i3 = f503 + 45;
        f504 = i3 % 128;
        if (i3 % 2 != 0) {
            return strOptString;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private String m676() {
        int i = f503 + 11;
        f504 = i % 128;
        int i2 = i % 2;
        String strOptString = this.f515.optString(ik.丫);
        int i3 = f503 + 33;
        f504 = i3 % 128;
        if ((i3 % 2 == 0 ? '7' : (char) 3) == 3) {
            return strOptString;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private String m678() {
        int i = f504 + 11;
        f503 = i % 128;
        if (!(i % 2 != 0)) {
            return this.f515.optString(ik.ﬤ);
        }
        this.f515.optString(ik.ﬤ);
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String m680() {
        int i = f504 + R$styleable.AppCompatTheme_toolbarStyle;
        int i2 = i % 128;
        f503 = i2;
        int i3 = i % 2;
        String str = this.f513;
        int i4 = i2 + 15;
        f504 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m685(String str) {
        int i = f503;
        int i2 = i + 31;
        f504 = i2 % 128;
        int i3 = i2 % 2;
        this.f513 = str;
        int i4 = i + R$styleable.AppCompatTheme_toolbarStyle;
        f504 = i4 % 128;
        if ((i4 % 2 == 0 ? ';' : 'N') != 'N') {
            int i5 = 34 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String m686() {
        int i = f504 + 71;
        int i2 = i % 128;
        f503 = i2;
        int i3 = i % 2;
        String str = this.f516;
        int i4 = i2 + 7;
        f504 = i4 % 128;
        if ((i4 % 2 == 0 ? ' ' : '=') != ' ') {
            return str;
        }
        int i5 = 29 / 0;
        return str;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private hi m688() {
        int i = f503;
        int i2 = i + R$styleable.AppCompatTheme_toolbarStyle;
        f504 = i2 % 128;
        int i3 = i2 % 2;
        hi hiVar = this.f514;
        int i4 = i + R$styleable.AppCompatTheme_textAppearanceListItem;
        f504 = i4 % 128;
        if (i4 % 2 != 0) {
            return hiVar;
        }
        int i5 = 99 / 0;
        return hiVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m692(hi hiVar) {
        int i = f504 + 85;
        f503 = i % 128;
        boolean z = i % 2 == 0;
        this.f514 = hiVar;
        if (z) {
        } else {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005f */
    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private Object m671() {
        boolean z = false;
        if (TextUtils.isEmpty(this.f513)) {
            int i = f504 + 57;
            f503 = i % 128;
            int i2 = i % 2;
            if (!TextUtils.isEmpty(this.f512)) {
                z = true;
            } else {
                if ((TextUtils.isEmpty(this.f516) ? '`' : '=') != '=') {
                    int i3 = f503 + 31;
                    f504 = i3 % 128;
                    if (i3 % 2 == 0) {
                        this.f511.size();
                        throw null;
                    }
                    if (!(this.f511.size() <= 0)) {
                        z = true;
                    } else {
                        int i4 = f504 + 37;
                        f503 = i4 % 128;
                        int i5 = i4 % 2;
                    }
                } else {
                    z = true;
                }
            }
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private JSONObject m672() {
        int i = f504 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
        int i2 = i % 128;
        f503 = i2;
        int i3 = i % 2;
        JSONObject jSONObject = this.f515;
        int i4 = i2 + 37;
        f504 = i4 % 128;
        int i5 = i4 % 2;
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private Object m673() {
        int i = f504 + 1;
        f503 = i % 128;
        int i2 = i % 2;
        String strOptString = this.f515.optString(ik.ףּ);
        int i3 = f504 + 51;
        f503 = i3 % 128;
        if (i3 % 2 == 0) {
            return strOptString;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private void m675(String str) {
        int i = f504 + 57;
        f503 = i % 128;
        int i2 = i % 2;
        try {
            this.f515.put(ik.ﬤ, str);
            int i3 = f504 + 53;
            f503 = i3 % 128;
            int i4 = i3 % 2;
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private void m677(String str) {
        int i = f504 + 17;
        f503 = i % 128;
        int i2 = i % 2;
        try {
            this.f515.put(ik.丫, str);
            int i3 = f504 + 73;
            f503 = i3 % 128;
            int i4 = i3 % 2;
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private void m679(String str) {
        int i = f503 + R$styleable.AppCompatTheme_textAppearanceListItem;
        f504 = i % 128;
        int i2 = i % 2;
        try {
            this.f515.put(ik.ףּ, str);
            int i3 = f503 + 45;
            f504 = i3 % 128;
            int i4 = i3 % 2;
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m683(List<String> list) {
        Iterator<String> it = list.iterator();
        int i = f504 + 47;
        f503 = i % 128;
        while (true) {
            int i2 = i % 2;
            if (!it.hasNext()) {
                return;
            }
            int i3 = f504 + 77;
            f503 = i3 % 128;
            if (i3 % 2 != 0) {
                m687(it.next());
                throw null;
            }
            m687(it.next());
            i = f504 + R$styleable.AppCompatTheme_tooltipFrameBackground;
            f503 = i % 128;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String m684() {
        int i = f503 + 33;
        f504 = i % 128;
        if (i % 2 != 0) {
            return this.f512;
        }
        int i2 = 79 / 0;
        return this.f512;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m687(String str) {
        int i = f504 + R$styleable.AppCompatTheme_toolbarStyle;
        f503 = i % 128;
        if (!(i % 2 == 0)) {
            TextUtils.isEmpty(str);
            try {
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        } else {
            if (TextUtils.isEmpty(str) || this.f511.contains(str)) {
                return;
            }
            this.f511.add(str);
            int i2 = f504 + 99;
            f503 = i2 % 128;
            int i3 = i2 % 2;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m689(String str) {
        int i = f504 + 5;
        int i2 = i % 128;
        f503 = i2;
        char c = i % 2 != 0 ? '&' : 'K';
        this.f512 = str;
        if (c == '&') {
            int i3 = 3 / 0;
        }
        int i4 = i2 + 25;
        f504 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m693(String str) {
        int i = f504 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
        f503 = i % 128;
        char c = i % 2 != 0 ? '^' : (char) 6;
        this.f516 = str;
        if (c == 6) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private List<String> m691() {
        int i = f503 + 1;
        int i2 = i % 128;
        f504 = i2;
        int i3 = i % 2;
        List<String> list = this.f511;
        int i4 = i2 + 49;
        f503 = i4 % 128;
        if ((i4 % 2 != 0 ? (char) 3 : 'Z') == 'Z') {
            return list;
        }
        int i5 = 31 / 0;
        return list;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x0154 */
    /* JADX WARN: Code duplicated, block: B:4:0x0028 */
    /* JADX WARN: Code duplicated, block: B:64:0x01f7 */
    /* JADX WARN: Code duplicated, block: B:98:0x033f */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01b8, code lost:
    
        if (r20.equals(m681(null, null, android.os.Process.getGidForName("") + 128, "\u0082\u0097\u0087\u0096\u0095\u0094\u0090\u0087\u008f\u0090\u0093\u0092\u0088\u0091\u0083\u0082\u008a").intern()) != false) goto L99;
     */
    @Override // com.ironsource.adqualitysdk.sdk.i.ck
    /* JADX INFO: renamed from: ﾇ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo523(java.lang.String r20, java.util.List<java.lang.Object> r21, com.ironsource.adqualitysdk.sdk.i.ch r22) {
        /*
            Method dump skipped, instruction units count: 1212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dg.mo523(java.lang.String, java.util.List, com.ironsource.adqualitysdk.sdk.i.ch):java.lang.Object");
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m690(int i, int i2, char c) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f508[i2 + i3]) ^ (((long) i3) * f509)) ^ ((long) c));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private JSONObject m670() {
        char c;
        boolean z;
        char c2;
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        try {
            String str = this.f513;
            if (str != null) {
                c = '(';
            } else {
                c = '@';
            }
            if (c == '(') {
                int i = f504 + 29;
                f503 = i % 128;
                int i2 = i % 2;
                if (this.f514 != null) {
                    c2 = 15;
                } else {
                    c2 = ',';
                }
                if (c2 != ',') {
                    jSONObjectJsonObjectInit.putOpt(ik.ﭴ, str);
                    jSONObjectJsonObjectInit.putOpt(ik.ﭸ, Integer.valueOf(this.f514.ﻐ()));
                    int i3 = f504 + 79;
                    f503 = i3 % 128;
                    int i4 = i3 % 2;
                }
            }
            jSONObjectJsonObjectInit.putOpt(ik.ﬤ, this.f512);
            jSONObjectJsonObjectInit.putOpt(ik.ףּ, this.f516);
            if (this.f511.size() > 0) {
                jSONObjectJsonObjectInit.putOpt(ik.丫, new JSONArray((Collection) this.f511));
            }
            if (this.f515.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                jSONObjectJsonObjectInit.putOpt(ik.ﭖ, this.f515.toString());
            }
        } catch (JSONException unused) {
        }
        return jSONObjectJsonObjectInit;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m682(String str) {
        int i = f503 + 55;
        f504 = i % 128;
        try {
            if (i % 2 == 0) {
                this.f515.put(ik.ﭴ, str);
                int i2 = 77 / 0;
            } else {
                this.f515.put(ik.ﭴ, str);
            }
            int i3 = f503 + 91;
            f504 = i3 % 128;
            if ((i3 % 2 == 0 ? (char) 20 : 'E') != 20) {
            } else {
                throw null;
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m681(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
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
            char[] cArr2 = f507;
            int i2 = f510;
            if (f506) {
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
            if (f505) {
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
}
