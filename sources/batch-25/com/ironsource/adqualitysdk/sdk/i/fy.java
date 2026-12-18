package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.leaf.library.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class fy extends gi {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f880 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f881;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f879 = {'c', 61908, 58139, 54559, 50821, 47317, 43533, 40051, 36267, 32764, 28987, 25467, 21671, 17946, 14356, 10644, 7124, 3354, 65363, 61568, 58096, 54334, 50790, 47028, 43515, 39719, 35989, 32407, 28679, 25163, 21377, 17803, 14121, 10601, 6841, 3327, 65055, 61544, 57783, 54031, 50523, 46742, 43247, 39437, 35957, 32170, 28667, 24889, 21369, 17599, 14079, 17900, 46162, 42634, 37071, 33545, 64843, 61341, 55797, 51249, 14964, 13488};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f882 = -6121103182133792325L;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m935() {
        int i = f880 + R$styleable.AppCompatTheme_windowFixedHeightMinor;
        f881 = i % 128;
        int i2 = i % 2;
        String strIntern = m934((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 51, Color.green(0), (char) ((-1) - ImageFormat.getBitsPerPixel(0))).intern();
        int i3 = f881 + 65;
        f880 = i3 % 128;
        int i4 = i3 % 2;
        return strIntern;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m934(int i, int i2, char c) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f879[i2 + i3]) ^ (((long) i3) * f882)) ^ ((long) c));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m936() {
        int i = f881 + R$styleable.AppCompatTheme_switchStyle;
        f880 = i % 128;
        int i2 = i % 2;
        String strIntern = m934(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 12, 50 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 17804)).intern();
        int i3 = f881 + 81;
        f880 = i3 % 128;
        int i4 = i3 % 2;
        return strIntern;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m937() {
        int i = f880;
        int i2 = i + 47;
        f881 = i2 % 128;
        int i3 = i2 % 2;
        int i4 = i + 25;
        f881 = i4 % 128;
        if (!(i4 % 2 != 0)) {
            return IronSourceAdQuality.class;
        }
        int i5 = 45 / 0;
        return IronSourceAdQuality.class;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final bg m938() {
        be beVar = new be(ﻛ());
        int i = f880 + 45;
        f881 = i % 128;
        if (i % 2 == 0) {
            return beVar;
        }
        int i2 = 88 / 0;
        return beVar;
    }
}
