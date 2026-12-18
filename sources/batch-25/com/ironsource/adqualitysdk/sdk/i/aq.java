package com.ironsource.adqualitysdk.sdk.i;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;
import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class aq extends as.AnonymousClass3 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f214 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f215 = 2075124712864497594L;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f216 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final String f217;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m204(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.ﾒ) {
            char[] cArr2 = f.ﾒ(f215, cArr, i);
            f.ﾇ = 4;
            while (true) {
                int i2 = f.ﾇ;
                if (i2 < cArr2.length) {
                    f.ﻛ = i2 - 4;
                    int i3 = f.ﾇ;
                    cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f215));
                    f.ﾇ++;
                } else {
                    str2 = new String(cArr2, 4, cArr2.length - 4);
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m205() {
        int i = f214 + R$styleable.AppCompatTheme_windowFixedHeightMinor;
        f216 = i % 128;
        int i2 = i % 2;
        String strOptString = m252().optString(m204("괤굎녋躘玃ಙ秄", View.resolveSizeAndState(0, 0, 0)).intern(), this.f217);
        int i3 = f214 + 3;
        f216 = i3 % 128;
        int i4 = i3 % 2;
        return strOptString;
    }

    public aq(au auVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(m204("᪕᫦泂ￒ㼍", KeyEvent.normalizeMetaState(0)).intern());
        sb.append(UUID.randomUUID().toString().replace(m204("\ue256\ue27b芮\udedf毄", ViewConfiguration.getTouchSlop() >> 8).intern(), ""));
        this.f217 = sb.toString();
        m253(auVar);
    }
}
