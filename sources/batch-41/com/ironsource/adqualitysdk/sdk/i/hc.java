package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.protobuf.ByteString;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class hc extends gy<View.OnClickListener> implements View.OnClickListener {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f98 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f99 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f100 = -1214788315;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f101;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f102;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private d f103;

    public interface d {
        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        void m56(hc hcVar, View view);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m55(int i, char c, String str, String str2, String str3) {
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
                    cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f101) ^ ((long) f100)) ^ ((long) f99));
                    j.ﻐ = i6 + 1;
                } else {
                    str4 = new String(cArr6);
                }
            }
        }
        return str4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = f98 + 103;
        f102 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        try {
            if (!(i % 2 == 0)) {
                this.f103.m56(this, view);
                int i2 = 15 / 0;
            } else {
                this.f103.m56(this, view);
            }
        } catch (Throwable th) {
            kb.ﾇ(m55(ViewConfiguration.getScrollBarFadeDuration() >> 16, (char) (TextUtils.lastIndexOf("", '0') + 1), "\uda35\uf35d単酘", "菼璯舺訦类Χ솄鐈澳澂厤체緊\ud9a2㷌挩㨁鲱騕\ue589ル\udbd3貽十", "\u0000\u0000\u0000\u0000").intern(), m55(TextUtils.getCapsMode("", 0, 0), (char) ((-16748787) - Color.rgb(0, 0, 0)), "횫\uf645൧\ud96f", "휣荑蠕⮳㴯旎レ湻苫ꀤବ음\ue468膉ࠫ㠟憜ꧭ竎㢻쥎ᕾ榦쩄懇卽잚㦎", "\u0000\u0000\u0000\u0000").intern(), th, false);
        }
        if ((mo50() != null ? 'Y' : '\b') != '\b') {
            int i3 = f98 + 71;
            f102 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
            mo50().onClick(view);
            int i5 = f98 + 3;
            f102 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i6 = i5 % 2;
        }
    }

    public hc(View.OnClickListener onClickListener, d dVar) {
        super(onClickListener);
        this.f103 = dVar;
    }
}
