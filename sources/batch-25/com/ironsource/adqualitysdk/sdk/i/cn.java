package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class cn {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static char f443 = 12561;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static int f444 = 0;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static int f445 = 1;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static char f446 = 30183;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static char f447 = 57924;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static char f448 = 280;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private dl f449;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private List<cp> f450 = new ArrayList();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private de f451;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private bg f452;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private dj f453;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Context f454;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private az f455;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private synchronized List<cp> m535() {
        int i = f445 + 99;
        f444 = i % 128;
        int i2 = i % 2;
        if (this.f450 == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(this.f450);
        int i3 = f445 + 35;
        f444 = i3 % 128;
        int i4 = i3 % 2;
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0020 */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private synchronized void m537(dl dlVar) {
        int i = f444 + 19;
        int i2 = i % 128;
        f445 = i2;
        boolean z = true;
        if (i % 2 == 0) {
            int i3 = 49 / 0;
            if (!(dlVar == null)) {
                int i4 = i2 + 93;
                f444 = i4 % 128;
                int i5 = i4 % 2;
                this.f449 = dlVar;
            }
        } else {
            if (dlVar == null) {
                z = false;
            }
            if (z) {
                int i6 = i2 + 93;
                f444 = i6 % 128;
                int i7 = i6 % 2;
                this.f449 = dlVar;
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ List m542(cn cnVar) {
        int i = f444 + 23;
        int i2 = i % 128;
        f445 = i2;
        char c = i % 2 == 0 ? 'C' : 'D';
        List<cp> list = cnVar.f450;
        if (c == 'C') {
            throw null;
        }
        int i3 = i2 + 25;
        f444 = i3 % 128;
        int i4 = i3 % 2;
        return list;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public final synchronized dl m544() {
        dl dlVar;
        int i = f444;
        int i2 = i + 89;
        f445 = i2 % 128;
        int i3 = i2 % 2;
        dlVar = this.f449;
        int i4 = i + 23;
        f445 = i4 % 128;
        if ((i4 % 2 == 0 ? 'B' : '.') == 'B') {
            throw null;
        }
        return dlVar;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public final synchronized boolean m545() {
        boolean z;
        int i = f444 + 9;
        f445 = i % 128;
        int i2 = i % 2;
        z = this.f452.ﱟ();
        int i3 = f445 + 89;
        f444 = i3 % 128;
        int i4 = i3 % 2;
        return z;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m553() {
        String str;
        int i = f444 + R$styleable.AppCompatTheme_switchStyle;
        f445 = i % 128;
        if ((i % 2 == 0 ? 'X' : ']') != ']') {
            str = this.f453.ﻛ();
            int i2 = 57 / 0;
        } else {
            str = this.f453.ﻛ();
        }
        int i3 = f445 + 67;
        f444 = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 14 : '_') == '_') {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m555() {
        int i = f445 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
        f444 = i % 128;
        if (!(i % 2 == 0)) {
            this.f450.iterator();
            throw null;
        }
        Iterator<cp> it = this.f450.iterator();
        int i2 = f445 + 31;
        f444 = i2 % 128;
        int i3 = i2 % 2;
        while (true) {
            if ((it.hasNext() ? '=' : (char) 3) == 3) {
                s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cn.5
                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m558() {
                        cn.m542(cn.this).clear();
                    }
                });
                return;
            }
            it.next().ﭖ();
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private hs m541(dp dpVar) {
        int i = f444 + 95;
        int i2 = i % 128;
        f445 = i2;
        int i3 = i % 2;
        if (dpVar != null) {
            return new hs(dpVar, m541((dp) this.f453.ﮐ().get(dpVar.m802())));
        }
        int i4 = i2 + 83;
        f444 = i4 % 128;
        if ((i4 % 2 != 0 ? '6' : ':') != '6') {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public final Context m543() {
        int i = f444 + 49;
        int i2 = i % 128;
        f445 = i2;
        int i3 = i % 2;
        Context context = this.f454;
        int i4 = i2 + 31;
        f444 = i4 % 128;
        int i5 = i4 % 2;
        return context;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public final az m546() {
        int i = f444 + 49;
        int i2 = i % 128;
        f445 = i2;
        if ((i % 2 == 0 ? 'C' : 'T') != 'T') {
            throw null;
        }
        az azVar = this.f455;
        int i3 = i2 + R$styleable.AppCompatTheme_windowFixedHeightMinor;
        f444 = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 29 : '<') == '<') {
            return azVar;
        }
        int i4 = 94 / 0;
        return azVar;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final String m547() {
        int i = f444 + 43;
        f445 = i % 128;
        if ((i % 2 == 0 ? '%' : 'J') == 'J') {
            return this.f452.ﻐ();
        }
        this.f452.ﻐ();
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final String m548() {
        int i = f445 + 91;
        f444 = i % 128;
        if ((i % 2 != 0 ? (char) 5 : '*') == '*') {
            return this.f453.ﻐ();
        }
        this.f453.ﻐ();
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final String m549() {
        int i = f444 + 95;
        f445 = i % 128;
        if ((i % 2 == 0 ? '\n' : (char) 20) != '\n') {
            return this.f453.ﾇ();
        }
        this.f453.ﾇ();
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final String m550() {
        int i = f444 + 79;
        f445 = i % 128;
        if ((i % 2 == 0 ? 'M' : '&') == 'M') {
            this.f452.ﾇ();
            throw null;
        }
        String str = this.f452.ﾇ();
        int i2 = f444 + 7;
        f445 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m554(String str, List<Object> list) {
        int i = f445 + 97;
        f444 = i % 128;
        if (i % 2 != 0) {
            m535().iterator();
            throw null;
        }
        Iterator<cp> it = m535().iterator();
        int i2 = f444 + 3;
        f445 = i2 % 128;
        while (true) {
            int i3 = i2 % 2;
            if ((it.hasNext() ? '6' : '+') != '6') {
                return;
            }
            int i4 = f445 + 23;
            f444 = i4 % 128;
            if (!(i4 % 2 == 0)) {
                it.next().ﻛ(str, list);
                throw null;
            }
            it.next().ﻛ(str, list);
            i2 = f444 + 95;
            f445 = i2 % 128;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m556() {
        int i = f445 + 93;
        f444 = i % 128;
        if (i % 2 != 0) {
            this.f453.ﺙ();
            throw null;
        }
        dl dlVar = this.f453.ﺙ();
        if (dlVar != null) {
            m540(dlVar);
            if (this.f452.ﻏ()) {
                jp.ｋ(dlVar);
            }
        }
        this.f453.ﻏ().m818(m538("⬖╾貮࠲쭚䧷饊ꊡ㝟\uee38⡦혆", 13 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), this.f452);
        Iterator it = this.f453.ﮐ().keySet().iterator();
        int i2 = f445 + 93;
        f444 = i2 % 128;
        int i3 = i2 % 2;
        while (true) {
            if ((it.hasNext() ? (char) 2 : '1') == '1') {
                m539(this.f453, this.f452);
                return;
            }
            int i4 = f445 + R$styleable.AppCompatTheme_windowFixedHeightMinor;
            f444 = i4 % 128;
            if (i4 % 2 != 0) {
                ((dp) this.f453.ﮐ().get((String) it.next())).m805();
                throw null;
            }
            dp dpVar = (dp) this.f453.ﮐ().get((String) it.next());
            if (!dpVar.m805()) {
                m536(new cp(this, this.f451, this.f452, m541(dpVar), this.f453.ﻏ()));
            }
        }
    }

    public cn(Context context, dj djVar, az azVar, de deVar, bg bgVar) {
        this.f453 = djVar;
        this.f455 = azVar;
        this.f451 = deVar;
        this.f452 = bgVar;
        this.f454 = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final String m551() {
        char c;
        boolean z;
        String strM547 = m547();
        if (!TextUtils.isEmpty(strM547)) {
            int i = f444 + 61;
            f445 = i % 128;
            int i2 = i % 2;
            if (!m538("Ⴎ胓誶垓䴑씱陘奆", '7' - AndroidCharacter.getMirror('0')).intern().equals(strM547)) {
                c = 'G';
            } else {
                c = 24;
            }
            if (c != 24) {
                int i3 = f444 + R$styleable.AppCompatTheme_switchStyle;
                f445 = i3 % 128;
                if (i3 % 2 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (m538("ᦹ磏\udea9⯛궺눯籓̡", 9 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern().equals(strM547)) {
                        return null;
                    }
                } else if (m538("ᦹ磏\udea9⯛궺눯籓̡", 107 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern().equals(strM547)) {
                    return null;
                }
                return this.f453.ｋ(m547());
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m552() {
        int i = f444 + 63;
        f445 = i % 128;
        if (i % 2 == 0) {
            this.f453.ｋ();
            throw null;
        }
        String str = this.f453.ｋ();
        int i2 = f445 + R$styleable.AppCompatTheme_textColorSearchUrl;
        f444 = i2 % 128;
        if ((i2 % 2 != 0 ? 'a' : 'J') != 'a') {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m536(cp cpVar) {
        int i = f445 + 39;
        f444 = i % 128;
        int i2 = i % 2;
        this.f450.add(cpVar);
        int i3 = f444 + 93;
        f445 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m557() {
        int i = f445 + 11;
        f444 = i % 128;
        int i2 = i % 2;
        String str = this.f453.ﾒ();
        int i3 = f444 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
        f445 = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m540(dl dlVar) {
        int i = f444 + 59;
        f445 = i % 128;
        int i2 = i % 2;
        m537(dlVar);
        int i3 = f445 + 45;
        f444 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private synchronized void m539(dj djVar, bg bgVar) {
        int i = f445 + 89;
        f444 = i % 128;
        if ((i % 2 != 0 ? ',' : '3') != ',') {
            if (bgVar.ﱟ()) {
                Iterator<cp> it = m535().iterator();
                while (it.hasNext()) {
                    int i2 = f445 + 51;
                    f444 = i2 % 128;
                    if (!(i2 % 2 != 0)) {
                        cp next = it.next();
                        djVar.ﻏ().m822().m818(next.ﾒ().ﾒ(), next);
                    } else {
                        cp next2 = it.next();
                        djVar.ﻏ().m822().m818(next2.ﾒ().ﾒ(), next2);
                        int i3 = 79 / 0;
                    }
                    int i4 = f444 + 15;
                    f445 = i4 % 128;
                    int i5 = i4 % 2;
                }
            }
        } else {
            bgVar.ﱟ();
            throw null;
        }
        throw th;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m538(String str, int i) {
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
                        char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f447)) ^ ((c2 >>> 5) + f443)));
                        cArr3[1] = c3;
                        cArr3[0] = (char) (c2 - (((c3 >>> 5) + f446) ^ ((c3 + i3) ^ ((c3 << 4) + f448))));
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
