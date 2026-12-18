package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.google.protobuf.ByteString;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class gl extends gi {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f24 = 55043;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f25 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f26 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f27 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f28;

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﾇ */
    public final bg mo30() {
        bu buVar = new bu(mo28());
        int i = f26 + 57;
        f27 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        return buVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m35(int i, char c, String str, String str2, String str3) {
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
                    cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f25) ^ ((long) f28)) ^ ((long) f24));
                    j.ﻐ = i6 + 1;
                } else {
                    str4 = new String(cArr6);
                }
            }
        }
        return str4;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻐ */
    public final String mo27() {
        int i = f27 + 33;
        f26 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        return (i % 2 != 0 ? m35(1310322979 - KeyEvent.keyCodeFromString(""), (char) (18939 << (KeyEvent.getMaxKeyCode() << 88)), "⍵᧱㩎\uf853", "溧₷⚟矹杷쌍뗁멋వ鋉몄ᰆ新ﲻ髽\uf661봪跜\ue4a1並\udf3f晨탪⯄勹峏⦬杜ꚥ⤈慘ꩮ\uf219ꢭ״䳫崠\u1afa置ﰴ\udbbaဿ徳ྲྀ\udfe0䌎亶찑滥\ue81fⶭㅅ醙㜆즊", "\u0000\u0000\u0000\u0000") : m35(KeyEvent.keyCodeFromString("") + 1310322979, (char) ((KeyEvent.getMaxKeyCode() >> 16) + 21306), "⍵᧱㩎\uf853", "溧₷⚟矹杷쌍뗁멋వ鋉몄ᰆ新ﲻ髽\uf661봪跜\ue4a1並\udf3f晨탪⯄勹峏⦬杜ꚥ⤈慘ꩮ\uf219ꢭ״䳫崠\u1afa置ﰴ\udbbaဿ徳ྲྀ\udfe0䌎亶찑滥\ue81fⶭㅅ醙㜆즊", "\u0000\u0000\u0000\u0000")).intern();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ﻛ */
    public final String mo28() {
        int i = f27 + 87;
        f26 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        String strIntern = (!(i % 2 != 0) ? m35((-1602387105) - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), "彥綃\ue7a0婌", "䘯뽅녮烓颢\ud9bc鄀铦꒠孉ꆳ", "\u0000\u0000\u0000\u0000") : m35((-1602387105) >>> (ViewConfiguration.getPressedStateDuration() << 53), (char) (PointF.length(1.0f, 2.0f) > 1.0f ? 1 : (PointF.length(1.0f, 2.0f) == 1.0f ? 0 : -1)), "彥綃\ue7a0婌", "䘯뽅녮烓颢\ud9bc鄀铦꒠孉ꆳ", "\u0000\u0000\u0000\u0000")).intern();
        int i2 = f26 + 103;
        f27 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i3 = i2 % 2;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gi
    /* JADX INFO: renamed from: ｋ */
    public final Class mo29() {
        int i = f27 + 5;
        int i2 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        f26 = i2;
        int i3 = i % 2;
        int i4 = i2 + 57;
        f27 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i4 % 2 == 0 ? '=' : (char) 19) != '=') {
            return InneractiveAdManager.class;
        }
        throw null;
    }
}
