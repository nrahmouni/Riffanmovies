package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.do, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Cdo {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static char f584 = 27371;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f585 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f586;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f587;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f588;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private boolean f589;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private boolean f590;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f591;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m795() {
        String str;
        int i = f585 + 57;
        int i2 = i % 128;
        f586 = i2;
        if ((i % 2 != 0 ? 'b' : '\n') != '\n') {
            str = this.f591;
            int i3 = 50 / 0;
        } else {
            str = this.f591;
        }
        int i4 = i2 + R$styleable.AppCompatTheme_windowFixedHeightMinor;
        f585 = i4 % 128;
        if ((i4 % 2 == 0 ? (char) 21 : 'P') == 'P') {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m792(int i, char c, String str, String str2, String str3) {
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
                    cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f587) ^ ((long) f588)) ^ ((long) f584));
                    j.ﻐ = i6 + 1;
                } else {
                    str4 = new String(cArr6);
                }
            }
        }
        return str4;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final boolean m793() {
        int i = f586 + 9;
        f585 = i % 128;
        if (!(i % 2 == 0)) {
            return this.f590;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final boolean m794() {
        int i = f585 + 85;
        int i2 = i % 128;
        f586 = i2;
        int i3 = i % 2;
        boolean z = this.f589;
        int i4 = i2 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
        f585 = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public Cdo(JSONObject jSONObject) {
        this.f590 = jSONObject.optBoolean(m792(View.MeasureSpec.getSize(0), (char) Color.alpha(0), "ꣻऀꮖ齆", "말\uf888䰹䶱炕ۑ\uded6溼䬨씩", "\u0000\u0000\u0000\u0000").intern());
        this.f589 = jSONObject.optBoolean(m792((-369488159) - Color.green(0), (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), "\ue114﨎ᗩ쁮", "\ue3dd没\ud953Ӥ돵\ueadd쌊▵떻", "\u0000\u0000\u0000\u0000").intern());
        this.f591 = dw.m840(jSONObject.optString(m792(ViewConfiguration.getMinimumFlingVelocity() >> 16, (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 54390), "諟閁癁棔", "壆ꅈ묆了뺜筗", "\u0000\u0000\u0000\u0000").intern()));
    }
}
