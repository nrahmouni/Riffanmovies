package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ogury.ad.OguryInterstitialAd;
import com.ogury.ad.OguryInterstitialAdListener;
import com.ogury.ad.OguryReward;
import com.ogury.ad.OguryRewardedAd;
import com.ogury.ad.OguryRewardedAdListener;
import com.ogury.ad.interstitial.ui.InterstitialActivity;
import com.ogury.sdk.Ogury;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class by extends bg {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f176 = 110;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f177 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f178 = -477283186974895620L;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f179;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m425(OguryRewardedAd oguryRewardedAd, OguryRewardedAdListener oguryRewardedAdListener) {
        int i = f177 + 67;
        f179 = i % 128;
        char c = i % 2 != 0 ? '^' : '9';
        m427(oguryRewardedAd, oguryRewardedAdListener);
        if (c != '^') {
            return;
        }
        int i2 = 76 / 0;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ void m426(OguryInterstitialAd oguryInterstitialAd, OguryInterstitialAdListener oguryInterstitialAdListener) {
        int i = f179 + 119;
        f177 = i % 128;
        boolean z = i % 2 != 0;
        m423(oguryInterstitialAd, oguryInterstitialAdListener);
        if (z) {
            return;
        }
        int i2 = 78 / 0;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Map<String, bg.b> m428() {
        HashMap map = new HashMap();
        map.put(m424(11 - TextUtils.lastIndexOf("", '0', 0), (ViewConfiguration.getWindowTouchSlop() >> 8) + 25, ImageFormat.getBitsPerPixel(0) + 215, "\ufff9\u0004\uffd9￼￤\u0001\u000b\f�\u0006�\n\u000b�\f￡\u0006\f�\n\u000b\f\u0001\f\u0001", false).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.by.5
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m432(List<Object> list, ch chVar) {
                by.m426((OguryInterstitialAd) list.get(0), (OguryInterstitialAdListener) list.get(1));
                return null;
            }
        });
        map.put(m422("滎醌溽쀕⬚徑⥛ࠗ挟袖\uaa37鞡\ue14a瀵묪⾢륺렌\uf337枀煺\ue055䭀뿦ऌ", (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.by.1
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m431(List<Object> list, ch chVar) {
                by.m425((OguryRewardedAd) list.get(0), (OguryRewardedAdListener) list.get(1));
                return null;
            }
        });
        int i = f177 + 49;
        f179 = i % 128;
        int i2 = i % 2;
        return map;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m422(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.ﾒ) {
            char[] cArr2 = f.ﾒ(f178, cArr, i);
            f.ﾇ = 4;
            while (true) {
                int i2 = f.ﾇ;
                if (i2 < cArr2.length) {
                    f.ﻛ = i2 - 4;
                    int i3 = f.ﾇ;
                    cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f178));
                    f.ﾇ++;
                } else {
                    str2 = new String(cArr2, 4, cArr2.length - 4);
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m427(OguryRewardedAd oguryRewardedAd, OguryRewardedAdListener oguryRewardedAdListener) {
        int i = f177 + 37;
        f179 = i % 128;
        char c = i % 2 != 0 ? (char) 31 : '$';
        oguryRewardedAd.setListener(oguryRewardedAdListener);
        if (c != 31) {
            return;
        }
        int i2 = 46 / 0;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m429(String str) {
        byte b = -1;
        switch (str.hashCode()) {
            case -1704786309:
                if ((str.equals(m424(5 - (ViewConfiguration.getScrollBarSize() >> 8), 19 - TextUtils.lastIndexOf("", '0'), TextUtils.lastIndexOf("", '0', 0, 0) + 217, "\b\ufffb\n\u0004\uffdf\u000f\n\uffff\f\uffff\n\ufff9ￗ\u0002\ufff7\uffff\n\uffff\n\t", true).intern()) ? 'I' : (char) 30) == 'I') {
                    int i = f177 + 41;
                    f179 = i % 128;
                    int i2 = i % 2;
                    b = 1;
                }
                break;
            case -734879533:
                if (str.equals(m424(11 - TextUtils.indexOf("", "", 0), 11 - Gravity.getAbsoluteGravity(0, 0), Drawable.resolveOpacity(0, 0) + 214, "\uffe7\uffff\r\n\u0011￪�\u000f\ufff9\n￼", false).intern())) {
                    int i3 = f179 + 55;
                    f177 = i3 % 128;
                    int i4 = i3 % 2;
                    b = 7;
                }
                break;
            case 76142724:
                if (str.equals(m424((ViewConfiguration.getWindowTouchSlop() >> 8) + 3, 5 - (Process.myPid() >> 22), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 216, "\u000b�￥\u000f\b", true).intern())) {
                    b = 2;
                }
                break;
            case 82913255:
                if (str.equals(m422("쿤閱쾫쐪公Ԗ衭ఔᥧ\uf2e1\uf090촀䁡琟셊田ᡝ밉襀㴵큈\ue44cㄽ\ue568\ua83dⱮ綠굑怪鑈ꄋ", ViewConfiguration.getMaximumFlingVelocity() >> 16).intern())) {
                    int i5 = f179 + 83;
                    f177 = i5 % 128;
                    int i6 = i5 % 2;
                    b = 4;
                }
                break;
            case 186993737:
                if ((str.equals(m422("㟰縢㞿⾹븄챂灹\ue79c\uf604ᶉ㧄ї롱龌⸵뱵\ue044垯春\uf44c⡙\u0fed\ude45Ⱅ倮쟫ᙓ", ViewConfiguration.getFadingEdgeLength() >> 16).intern()) ? 'P' : (char) 0) == 'P') {
                    int i7 = f177 + 99;
                    f179 = i7 % 128;
                    int i8 = i7 % 2;
                    b = 6;
                }
                break;
            case 1169123445:
                if (str.equals(m424(Color.alpha(0) + 5, MotionEvent.axisFromString("") + 16, Color.green(0) + 210, "\u0000\u0001\u0000\uffdd\u0000￫\u0003\u0011\u000e\u0015￮\u0001\u0013�\u000e", false).intern())) {
                    b = 5;
                }
                break;
            case 1789379091:
                if (str.equals(m424(16 - Color.argb(0, 0, 0, 0), (ViewConfiguration.getScrollBarSize() >> 8) + 19, (ViewConfiguration.getEdgeSlop() >> 16) + 213, "\ufffa\u0002\r\u0002\r\f\u000b\ufffe\r\u0007￢\u0012\u000b\u000e\u0000￨�ￚ\u0005", true).intern())) {
                    int i9 = f177 + 67;
                    f179 = i9 % 128;
                    int i10 = i9 % 2;
                    b = 3;
                }
                break;
            case 1866202823:
                if (str.equals(m424((ViewConfiguration.getScrollBarSize() >> 8) + 11, TextUtils.lastIndexOf("", '0', 0) + 50, 210 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), "\u0004￼\u0007ￜ\ufffe\u000f\u0004\u0011\u0004\u000f\u0014\ufffe\n\b\uffc9\n\u0002\u0010\r\u0014\uffc9￼\uffff\uffc9\u0004\t\u000f\u0000\r\u000e\u000f\u0004\u000f\u0004￼\u0007\uffc9\u0010\u0004\uffc9￤\t\u000f\u0000\r\u000e\u000f\u0004\u000f", false).intern())) {
                    b = 0;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
                return InterstitialActivity.class;
            case 2:
                return Ogury.class;
            case 3:
                return OguryInterstitialAd.class;
            case 4:
                return OguryInterstitialAdListener.class;
            case 5:
                return OguryRewardedAd.class;
            case 6:
                return OguryRewardedAdListener.class;
            case 7:
                return OguryReward.class;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m430() {
        int i = f177 + 21;
        f179 = i % 128;
        int i2 = i % 2;
        try {
            String sdkVersion = Ogury.getSdkVersion();
            int i3 = f177 + 61;
            f179 = i3 % 128;
            int i4 = i3 % 2;
            return sdkVersion;
        } catch (Throwable unused) {
            return null;
        }
    }

    public by(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m423(OguryInterstitialAd oguryInterstitialAd, OguryInterstitialAdListener oguryInterstitialAdListener) {
        int i = f179 + 53;
        f177 = i % 128;
        char c = i % 2 == 0 ? ']' : '%';
        oguryInterstitialAd.setListener(oguryInterstitialAdListener);
        if (c == '%') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m424(int i, int i2, int i3, String str, boolean z) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (b.ﻛ) {
            char[] cArr2 = new char[i2];
            b.ｋ = 0;
            while (true) {
                int i4 = b.ｋ;
                if (i4 >= i2) {
                    break;
                }
                b.ﻐ = cArr[i4];
                cArr2[b.ｋ] = (char) (b.ﻐ + i3);
                int i5 = b.ｋ;
                cArr2[i5] = (char) (cArr2[i5] - f176);
                b.ｋ = i5 + 1;
            }
            if (i > 0) {
                b.ﾇ = i;
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr2, 0, cArr3, 0, i2);
                int i6 = b.ﾇ;
                System.arraycopy(cArr3, 0, cArr2, i2 - i6, i6);
                int i7 = b.ﾇ;
                System.arraycopy(cArr3, i7, cArr2, 0, i2 - i7);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                b.ｋ = 0;
                while (true) {
                    int i8 = b.ｋ;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr4[i8] = cArr2[(i2 - i8) - 1];
                    b.ｋ = i8 + 1;
                }
                cArr2 = cArr4;
            }
            str2 = new String(cArr2);
        }
        return str2;
    }
}
