package com.ironsource.adqualitysdk.sdk.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.PointF;
import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class am {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f185 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f186 = 28484;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f187 = 24929;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f188 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f189 = 26745;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f190 = 11118;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Object m175(Context context) {
        int i = f185 + 97;
        f188 = i % 128;
        int i2 = i % 2;
        try {
            Object objInvoke = jz.m1020(m173(), m176("䞵줯暞隷ᰋ䉶\ue298麟䉻蓊⊱펷", 11 - (ViewConfiguration.getScrollBarSize() >> 8)).intern(), Arrays.asList(context)).invoke(null, context);
            int i3 = f188 + 49;
            f185 = i3 % 128;
            if ((i3 % 2 == 0 ? '(' : '\\') == '\\') {
                return objInvoke;
            }
            int i4 = 34 / 0;
            return objInvoke;
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static Class m173() {
        int i = f185 + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
        f188 = i % 128;
        Class clsM1018 = i % 2 == 0 ? jz.m1018(m176("ᘝ夣朽昆ᑺ\udd8eཬ䗠횡㝨ﰯ\ue09a鴦腌ؽᕤⱔ퓉❧〴誏頒▎봤ᘝ夣䰣\udbee\ufffe鰢⏕㌔\ue832먄⦠捗㾯⊗\udeb9㡑ﰯ\ue09a鴦腌趘ᆒⱔ퓉❧〴誏頒\udbfc⧏ᘝ夣䰣\udbee\ufffe鰢", Color.green(0) + 60).intern(), false) : jz.m1018(m176("ᘝ夣朽昆ᑺ\udd8eཬ䗠횡㝨ﰯ\ue09a鴦腌ؽᕤⱔ퓉❧〴誏頒▎봤ᘝ夣䰣\udbee\ufffe鰢⏕㌔\ue832먄⦠捗㾯⊗\udeb9㡑ﰯ\ue09a鴦腌趘ᆒⱔ퓉❧〴誏頒\udbfc⧏ᘝ夣䰣\udbee\ufffe鰢", 68 - Color.green(1)).intern(), true);
        int i2 = f185 + 51;
        f188 = i2 % 128;
        if (i2 % 2 == 0) {
            return clsM1018;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m174(Object obj, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        int i = f188 + 35;
        f185 = i % 128;
        int i2 = i % 2;
        try {
            jz.m1020(obj, m176("ഉ쯘醢醁辮臀\ufffe鰢㹃쐊ֿ毘ᮾ┃\ufffe鰢", 16 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), Arrays.asList(broadcastReceiver, intentFilter)).invoke(obj, broadcastReceiver, intentFilter);
            int i3 = f188 + 31;
            f185 = i3 % 128;
            int i4 = i3 % 2;
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m177(Object obj, BroadcastReceiver broadcastReceiver) {
        int i = f188 + R$styleable.AppCompatTheme_windowActionModeOverlay;
        f185 = i % 128;
        int i2 = i % 2;
        try {
            jz.m1020(obj, m176("꧕涽ഉ쯘醢醁辮臀\ufffe鰢㹃쐊ֿ毘ᮾ┃\ufffe鰢", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 18).intern(), Arrays.asList(broadcastReceiver)).invoke(obj, broadcastReceiver);
            int i3 = f188 + 3;
            f185 = i3 % 128;
            if (i3 % 2 != 0) {
                return;
            }
            int i4 = 77 / 0;
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m176(String str, int i) {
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
                        char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f186)) ^ ((c2 >>> 5) + f190)));
                        cArr3[1] = c3;
                        cArr3[0] = (char) (c2 - (((c3 >>> 5) + f187) ^ ((c3 + i3) ^ ((c3 << 4) + f189))));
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
