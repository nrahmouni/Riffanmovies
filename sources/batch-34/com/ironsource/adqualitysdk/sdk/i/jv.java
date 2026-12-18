package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.inmobi.commons.core.configs.RootConfig;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class jv {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f192 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f193 = -4897670081812094941L;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f194 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static String m217(String str) {
        try {
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(new SecretKeySpec(m218("\u2063ꗉ⬍냾㛙밿Ǉ蜥൵鋷ᠯ鹉掴\ue928滯\uf4ed穼\uffc8䕢쭟働홑屢⇨ꝒⲚ닉㡗부̛襫ຩ鐇ᨁ", 34211 - View.combineMeasuredStates(0, 0)).intern().getBytes(m218("⁶蹜簳⪏颷", ExpandableListView.getPackedPositionGroup(0L) + 44587).intern()), mac.getAlgorithm()));
            String str2 = ic.ﾒ(mac.doFinal(str.replaceAll(m218("\u2003", 55603 - TextUtils.getOffsetAfter(RootConfig.DEFAULT_URL, 0)).intern(), RootConfig.DEFAULT_URL).replaceAll(m218("\u2029", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 28978).intern(), RootConfig.DEFAULT_URL).getBytes(m218("⁶蹜簳⪏颷", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 44587).intern())));
            int i = f194 + 125;
            f192 = i % 128;
            if (i % 2 == 0) {
                return str2;
            }
            throw null;
        } catch (Exception e) {
            String strIntern = m218("\u2062䇣\ue33dՔꚢ죞橴讼ⷸ", 25013 - View.getDefaultSize(0, 0)).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m218("\u2066퉊쑧\uf61d\ue83d骞財", 61979 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern());
            sb.append(e.getLocalizedMessage());
            n.ｋ(strIntern, sb.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m218(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.ﾇ) {
            g.ﾒ = i;
            char[] cArr2 = new char[cArr.length];
            g.ｋ = 0;
            while (true) {
                int i2 = g.ｋ;
                if (i2 < cArr.length) {
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f193);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }
}
