package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import com.inmobi.commons.core.configs.RootConfig;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class jt {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f181 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f182 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f183 = 6;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f184 = {'f', 's', 'a', 'u', 't', 'i', 'd', 'p', 'A', 'Q', 'l', 'y', 'S', 'D', 'K', 'E', 'v', 'e', 'n', 'G', 'r', 'o', ' ', 'g', '/', 'm', 'j', 'h', 'k', 'q', 'w', 'x', 'z', '{', '|', '}'};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static JSONObject m209(String str, ax axVar, boolean z, ao aoVar) {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        try {
            if (!(!z)) {
                jSONObjectJsonObjectInit.put(m208((byte) (TextUtils.lastIndexOf(RootConfig.DEFAULT_URL, '0', 0, 0) + 116), "\u0001\u0002", ImageFormat.getBitsPerPixel(0) + 3).intern(), true);
                int i = f182 + 105;
                f181 = i % 128;
                int i2 = i % 2;
            }
            if (aoVar.ﺙ()) {
                int i3 = f182 + 35;
                f181 = i3 % 128;
                if ((i3 % 2 == 0 ? '*' : '.') != '.') {
                    jSONObjectJsonObjectInit.put(m208((byte) (66 >> Process.getGidForName(RootConfig.DEFAULT_URL)), "\u0003\u0004\u0005\u0000 ", 5 - TextUtils.getOffsetBefore(RootConfig.DEFAULT_URL, 1)).intern(), false);
                } else {
                    jSONObjectJsonObjectInit.put(m208((byte) (59 - Process.getGidForName(RootConfig.DEFAULT_URL)), "\u0003\u0004\u0005\u0000 ", 5 - TextUtils.getOffsetBefore(RootConfig.DEFAULT_URL, 0)).intern(), true);
                }
            }
            jSONObjectJsonObjectInit.put(m208((byte) (Drawable.resolveOpacity(0, 0) + 94), "\t\u0001\u0000\u000b", TextUtils.lastIndexOf(RootConfig.DEFAULT_URL, '0', 0, 0) + 5).intern(), str);
        } catch (JSONException e) {
            n.ﻛ(m208((byte) (72 - (TypedValue.complexToFraction(0, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (TypedValue.complexToFraction(0, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1))), "\t\u0007\u000f\t\u0004\b\u0000\u0005\u0006\u0011\u000e\u000f\u0010\u0011\f\u0017\u0001\u0016\f\u0017\u000e\u0017\u0003\u0005\u0016\u0015", 26 - TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL)).intern(), m208((byte) ((Process.myTid() >> 22) + 118), "\u000e\u0015\u0015\u0016\u0015\u0017\u0000\b\u000b\u0000\u0013\u0012\u0012\u0004\u0002\u0017\u0002\u0005\u0017\u0004\u0013\u0000\u0005\u0003ââ\u001c\u0006\u0003\u0002\n\u001c\u0001\t\b\u0000\u0005\u0010\u001c\n\u0001\u001d\u0010\u0017\u0003\u0016\u0014\u001c\u0003\u0013ä", (KeyEvent.getMaxKeyCode() >> 16) + 51).intern(), e);
        }
        kc.m287(jSONObjectJsonObjectInit, axVar.ﾒ());
        kc.m287(jSONObjectJsonObjectInit, axVar.ｋ());
        int i4 = f182 + 71;
        f181 = i4 % 128;
        int i5 = i4 % 2;
        return jSONObjectJsonObjectInit;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m208(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f184;
            char c = f183;
            char[] cArr3 = new char[i];
            if (i % 2 != 0) {
                i--;
                cArr3[i] = (char) (cArr[i] - b);
            }
            if (i > 1) {
                i.ﾒ = 0;
                while (true) {
                    int i2 = i.ﾒ;
                    if (i2 >= i) {
                        break;
                    }
                    i.ﾇ = cArr[i2];
                    i.ﻛ = cArr[i.ﾒ + 1];
                    if (i.ﾇ == i.ﻛ) {
                        cArr3[i.ﾒ] = (char) (i.ﾇ - b);
                        cArr3[i.ﾒ + 1] = (char) (i.ﻛ - b);
                    } else {
                        i.ｋ = i.ﾇ / c;
                        i.ﱟ = i.ﾇ % c;
                        i.ﻐ = i.ﻛ / c;
                        i.ﮐ = i.ﻛ % c;
                        if (i.ﱟ == i.ﮐ) {
                            i.ｋ = ((i.ｋ + c) - 1) % c;
                            i.ﻐ = ((i.ﻐ + c) - 1) % c;
                            int i3 = (i.ｋ * c) + i.ﱟ;
                            int i4 = (i.ﻐ * c) + i.ﮐ;
                            int i5 = i.ﾒ;
                            cArr3[i5] = cArr2[i3];
                            cArr3[i5 + 1] = cArr2[i4];
                        } else if (i.ｋ == i.ﻐ) {
                            i.ﱟ = ((i.ﱟ + c) - 1) % c;
                            i.ﮐ = ((i.ﮐ + c) - 1) % c;
                            int i6 = (i.ｋ * c) + i.ﱟ;
                            int i7 = (i.ﻐ * c) + i.ﮐ;
                            int i9 = i.ﾒ;
                            cArr3[i9] = cArr2[i6];
                            cArr3[i9 + 1] = cArr2[i7];
                        } else {
                            int i10 = (i.ｋ * c) + i.ﮐ;
                            int i11 = (i.ﻐ * c) + i.ﱟ;
                            int i12 = i.ﾒ;
                            cArr3[i12] = cArr2[i10];
                            cArr3[i12 + 1] = cArr2[i11];
                        }
                    }
                    i.ﾒ += 2;
                }
            }
            str2 = new String(cArr3);
        }
        return str2;
    }
}
