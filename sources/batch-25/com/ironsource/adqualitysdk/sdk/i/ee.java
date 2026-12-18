package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class ee {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f706 = 1;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f707 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f708 = 16001;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f709 = 10835;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f710 = 20394;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f711 = 34640;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private dm f712;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static String m871(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        int length = objArr.length;
        int i = f707 + 23;
        f706 = i % 128;
        int i2 = i % 2;
        int i3 = 0;
        boolean z = true;
        while (i3 < length) {
            int i4 = f706 + 59;
            f707 = i4 % 128;
            int i5 = i4 % 2;
            Object obj = objArr[i3];
            if (!z) {
                sb.append(m870("\u07b9\ueb43", 2 - TextUtils.indexOf("", "")).intern());
            }
            if ((obj instanceof String ? (char) 26 : '$') != '$') {
                sb.append(m870("歘\uee84", -MotionEvent.axisFromString("")).intern());
                sb.append(obj);
                sb.append(m870("歘\uee84", -Process.getGidForName("")).intern());
            } else {
                sb.append(obj);
                int i6 = f707 + 25;
                f706 = i6 % 128;
                int i7 = i6 % 2;
            }
            i3++;
            z = false;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: ｋ */
    public abstract du mo839(dr drVar, cp cpVar);

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final du m873(dr drVar, cp cpVar) {
        du duVarMo839;
        ee eeVar = this;
        while (true) {
            duVarMo839 = eeVar.mo839(drVar, cpVar);
            if (duVarMo839 == null) {
                break;
            }
            int i = f706 + 9;
            f707 = i % 128;
            if (i % 2 != 0) {
                boolean z = duVarMo839.m832() instanceof ee;
                throw null;
            }
            if (!(duVarMo839.m832() instanceof ee)) {
                break;
            }
            eeVar = (ee) duVarMo839.m832();
        }
        int i2 = f706 + 7;
        f707 = i2 % 128;
        int i3 = i2 % 2;
        return duVarMo839;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String m872() {
        int i = f707 + 95;
        f706 = i % 128;
        int i2 = i % 2;
        if (this.f712 == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m870("肕愹᱅䀷䘩짖Ḥ뚔矦ꢕ頜都", 10 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern());
        sb.append(this.f712);
        String string = sb.toString();
        int i3 = f706 + 63;
        f707 = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final int m874() {
        int i = f706 + 99;
        f707 = i % 128;
        if (!(i % 2 == 0)) {
            throw null;
        }
        dm dmVar = this.f712;
        if (dmVar == null) {
            return -1;
        }
        int iM784 = dmVar.m784();
        int i2 = f707 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
        f706 = i2 % 128;
        if (i2 % 2 != 0) {
            return iM784;
        }
        int i3 = 37 / 0;
        return iM784;
    }

    public ee(dm dmVar) {
        this.f712 = dmVar;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m870(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (m.ﾒ) {
            char[] cArr2 = new char[cArr.length];
            m.ﾇ = 0;
            char[] cArr3 = new char[2];
            while (true) {
                int i2 = m.ﾇ;
                if (i2 < cArr.length) {
                    cArr3[0] = cArr[i2];
                    cArr3[1] = cArr[i2 + 1];
                    int i3 = 58224;
                    for (int i4 = 0; i4 < 16; i4++) {
                        char c = cArr3[1];
                        char c2 = cArr3[0];
                        char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f710)) ^ ((c2 >>> 5) + f709)));
                        cArr3[1] = c3;
                        cArr3[0] = (char) (c2 - (((c3 >>> 5) + f711) ^ ((c3 + i3) ^ ((c3 << 4) + f708))));
                        i3 -= 40503;
                    }
                    int i5 = m.ﾇ;
                    cArr2[i5] = cArr3[0];
                    cArr2[i5 + 1] = cArr3[1];
                    m.ﾇ = i5 + 2;
                } else {
                    str2 = new String(cArr2, 0, i);
                }
            }
        }
        return str2;
    }
}
