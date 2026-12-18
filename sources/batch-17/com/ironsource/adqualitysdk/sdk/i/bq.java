package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.fyber.FairBid;
import com.fyber.fairbid.ads.ImpressionData;
import com.fyber.fairbid.ads.Interstitial;
import com.fyber.fairbid.ads.PlacementType;
import com.fyber.fairbid.ads.Rewarded;
import com.fyber.fairbid.ads.ShowOptions;
import com.fyber.fairbid.ads.interstitial.InterstitialListener;
import com.fyber.fairbid.ads.rewarded.RewardedListener;
import com.fyber.fairbid.common.lifecycle.EventStream;
import com.fyber.fairbid.internal.Constants;
import com.fyber.fairbid.mediation.MediationManager;
import com.fyber.fairbid.mediation.abstr.CachedAd;
import com.fyber.fairbid.mediation.abstr.NetworkAdapter;
import com.fyber.fairbid.mediation.adapter.AdapterConfiguration;
import com.fyber.fairbid.mediation.adapter.AdapterPool;
import com.fyber.fairbid.mediation.config.MediationConfig;
import com.fyber.fairbid.sdk.placements.Placement;
import com.fyber.fairbid.sdk.placements.PlacementsHandler;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class bq extends bg {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f0 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f1 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static char f2 = 7;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f3 = {'M', 'e', 'd', 'i', 'a', 't', 'o', 'n', 'g', 'r', 'A', 's', 'C', 'f', 'P', 'l', 'c', 'm', 'H', 'T', 'y', 'p', 'S', 'h', 'w', 'O', '^', '[', '\\', ']', '+', '.', '$', 'I', 'D', 'R', 'k', 'V', 'u', 'v', 'E', 'L', 'N', 'Q', 'U', 'W', 'X', 'Y', 'Z'};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f4 = 8651;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f5 = 8824;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f6 = 65322;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f7 = 21129;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static String m6(ImpressionData impressionData) {
        int i = f1 + 59;
        f0 = i % 128;
        int i2 = i % 2;
        String variantId = impressionData.getVariantId();
        int i3 = f1 + 103;
        f0 = i3 % 128;
        if (i3 % 2 != 0) {
            return variantId;
        }
        int i4 = 91 / 0;
        return variantId;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static MediationManager m9() {
        int i = f1 + 31;
        f0 = i % 128;
        int i2 = i % 2;
        MediationManager companion = MediationManager.Companion.getInstance();
        int i3 = f1 + 75;
        f0 = i3 % 128;
        if (i3 % 2 != 0) {
            return companion;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static /* synthetic */ MediationManager m10() {
        int i = f1 + 55;
        f0 = i % 128;
        if ((i % 2 == 0 ? 'Z' : (char) 28) == 'Z') {
            m9();
            throw null;
        }
        MediationManager mediationManagerM9 = m9();
        int i2 = f1 + 47;
        f0 = i2 % 128;
        if ((i2 % 2 == 0 ? '^' : ',') == ',') {
            return mediationManagerM9;
        }
        int i3 = 41 / 0;
        return mediationManagerM9;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static /* synthetic */ String m14(ImpressionData impressionData) {
        int i = f1 + 17;
        f0 = i % 128;
        int i2 = i % 2;
        String strM1 = m1(impressionData);
        int i3 = f0 + 63;
        f1 = i3 % 128;
        int i4 = i3 % 2;
        return strM1;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ PlacementType m18(ImpressionData impressionData) {
        int i = f0 + 123;
        f1 = i % 128;
        int i2 = i % 2;
        PlacementType placementTypeM17 = m17(impressionData);
        int i3 = f0 + 7;
        f1 = i3 % 128;
        if ((i3 % 2 != 0 ? '\r' : '\'') != '\r') {
            return placementTypeM17;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ Constants.AdType m23(Placement placement) {
        int i = f0 + 103;
        f1 = i % 128;
        if ((i % 2 != 0 ? (char) 26 : ' ') == 26) {
            m41(placement);
            throw null;
        }
        Constants.AdType adTypeM41 = m41(placement);
        int i2 = f0 + 29;
        f1 = i2 % 128;
        int i3 = i2 % 2;
        return adTypeM41;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ String m31(ImpressionData impressionData) {
        int i = f0 + 37;
        f1 = i % 128;
        int i2 = i % 2;
        String strM4 = m4(impressionData);
        int i3 = f0 + 113;
        f1 = i3 % 128;
        int i4 = i3 % 2;
        return strM4;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ PlacementType m35(Constants.AdType adType) {
        int i = f1 + 43;
        f0 = i % 128;
        int i2 = i % 2;
        PlacementType placementTypeM29 = m29(adType);
        int i3 = f0 + 33;
        f1 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        return placementTypeM29;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ PlacementsHandler m42(MediationManager mediationManager) {
        int i = f1 + 125;
        f0 = i % 128;
        boolean z = i % 2 == 0;
        PlacementsHandler placementsHandlerM19 = m19(mediationManager);
        if (z) {
            int i2 = 94 / 0;
        }
        return placementsHandlerM19;
    }

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    private static String m0(ImpressionData impressionData) {
        int i = f1 + 3;
        f0 = i % 128;
        if ((i % 2 == 0 ? 'N' : (char) 27) == 'N') {
            impressionData.getCreativeId();
            throw null;
        }
        String creativeId = impressionData.getCreativeId();
        int i2 = f1 + 61;
        f0 = i2 % 128;
        int i3 = i2 % 2;
        return creativeId;
    }

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    private static String m1(ImpressionData impressionData) {
        int i = f0 + 117;
        f1 = i % 128;
        if ((i % 2 != 0 ? '`' : '\b') == '`') {
            impressionData.getAdvertiserDomain();
            throw null;
        }
        String advertiserDomain = impressionData.getAdvertiserDomain();
        int i2 = f1 + 95;
        f0 = i2 % 128;
        if ((i2 % 2 == 0 ? 'I' : 'R') == 'R') {
            return advertiserDomain;
        }
        throw null;
    }

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    private static String m2(ImpressionData impressionData) {
        int i = f1 + 125;
        f0 = i % 128;
        int i2 = i % 2;
        String campaignId = impressionData.getCampaignId();
        int i3 = f1 + 39;
        f0 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return campaignId;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static String m3(ImpressionData impressionData) {
        int i = f1 + 63;
        f0 = i % 128;
        if (!(i % 2 != 0)) {
            impressionData.getRenderingSdkVersion();
            throw null;
        }
        String renderingSdkVersion = impressionData.getRenderingSdkVersion();
        int i2 = f1 + 93;
        f0 = i2 % 128;
        int i3 = i2 % 2;
        return renderingSdkVersion;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static String m4(ImpressionData impressionData) {
        int i = f0 + 7;
        f1 = i % 128;
        char c = i % 2 != 0 ? '\n' : (char) 16;
        String renderingSdk = impressionData.getRenderingSdk();
        if (c == '\n') {
            int i2 = 80 / 0;
        }
        return renderingSdk;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static String m5(ImpressionData impressionData) {
        int i = f0 + 19;
        f1 = i % 128;
        int i2 = i % 2;
        String demandSource = impressionData.getDemandSource();
        int i3 = f1 + 81;
        f0 = i3 % 128;
        int i4 = i3 % 2;
        return demandSource;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static boolean m7() {
        int i = f1 + 21;
        f0 = i % 128;
        if ((i % 2 == 0 ? ';' : (char) 0) != ';') {
            return FairBid.assertStarted();
        }
        int i2 = 99 / 0;
        return FairBid.assertStarted();
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static double m8(ImpressionData impressionData) {
        int i = f1 + 101;
        f0 = i % 128;
        int i2 = i % 2;
        double netPayout = impressionData.getNetPayout();
        int i3 = f1 + 93;
        f0 = i3 % 128;
        if (i3 % 2 != 0) {
            return netPayout;
        }
        int i4 = 12 / 0;
        return netPayout;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static /* synthetic */ String m11(ImpressionData impressionData) {
        int i = f0 + 27;
        f1 = i % 128;
        int i2 = i % 2;
        String strM0 = m0(impressionData);
        int i3 = f0 + 71;
        f1 = i3 % 128;
        if ((i3 % 2 != 0 ? '\r' : 'P') != '\r') {
            return strM0;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static /* synthetic */ String m12(ImpressionData impressionData) {
        int i = f1 + 63;
        f0 = i % 128;
        int i2 = i % 2;
        String strM2 = m2(impressionData);
        int i3 = f0 + 83;
        f1 = i3 % 128;
        if (i3 % 2 == 0) {
            return strM2;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static /* synthetic */ boolean m15() {
        int i = f0 + 95;
        f1 = i % 128;
        int i2 = i % 2;
        boolean zM7 = m7();
        int i3 = f0 + 109;
        f1 = i3 % 128;
        int i4 = i3 % 2;
        return zM7;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static /* synthetic */ double m16(ImpressionData impressionData) {
        int i = f1 + 113;
        f0 = i % 128;
        if ((i % 2 == 0 ? 'S' : '3') != 'S') {
            return m8(impressionData);
        }
        m8(impressionData);
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static PlacementType m17(ImpressionData impressionData) {
        int i = f0 + 71;
        f1 = i % 128;
        int i2 = i % 2;
        PlacementType placementType = impressionData.getPlacementType();
        int i3 = f0 + 27;
        f1 = i3 % 128;
        int i4 = i3 % 2;
        return placementType;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ String m21(FairBid.AdsConfig adsConfig) {
        int i = f0 + 85;
        f1 = i % 128;
        char c = i % 2 != 0 ? (char) 15 : (char) 25;
        String strM37 = m37(adsConfig);
        if (c != 25) {
            int i2 = 19 / 0;
        }
        int i3 = f1 + 97;
        f0 = i3 % 128;
        int i4 = i3 % 2;
        return strM37;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ String m24(FairBid.AdsConfig adsConfig) {
        int i = f0 + 113;
        f1 = i % 128;
        if (!(i % 2 != 0)) {
            return m30(adsConfig);
        }
        m30(adsConfig);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m33(InterstitialListener interstitialListener) {
        int i = f0 + 101;
        f1 = i % 128;
        char c = i % 2 != 0 ? 'M' : '2';
        m22(interstitialListener);
        if (c != '2') {
            throw null;
        }
        int i2 = f1 + 49;
        f0 = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ Constants.AdType m36(String str) {
        int i = f0 + 87;
        f1 = i % 128;
        int i2 = i % 2;
        Constants.AdType adTypeM13 = m13(str);
        int i3 = f0 + 13;
        f1 = i3 % 128;
        int i4 = i3 % 2;
        return adTypeM13;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ String m43(ImpressionData impressionData) {
        int i = f0 + 31;
        f1 = i % 128;
        if (!(i % 2 == 0)) {
            m3(impressionData);
            throw null;
        }
        String strM3 = m3(impressionData);
        int i2 = f1 + 17;
        f0 = i2 % 128;
        int i3 = i2 % 2;
        return strM3;
    }

    public bq(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static Constants.AdType m13(String str) {
        byte b = -1;
        switch (str.hashCode()) {
            case -1372958932:
                if ((str.equals(m26("\udc59䗭䨊망綮䠳\uf89e\ue956\uf89e\ue956Ꝥ⯆", TextUtils.getTrimmedLength("") + 12).intern()) ? (char) 14 : ' ') != ' ') {
                    int i = f1 + 33;
                    f0 = i % 128;
                    b = i % 2 != 0 ? (byte) 2 : (byte) 5;
                }
                break;
            case 433141802:
                if ((str.equals(m26("™爫욇\uf770砲摋羦햆", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 6).intern()) ? '6' : 'F') != 'F') {
                    b = 0;
                }
                break;
            case 543046670:
                if ((str.equals(m26("轀툍뙮赾뾕륐햻츬", Color.rgb(0, 0, 0) + 16777224).intern()) ? '(' : '\"') != '\"') {
                    b = 3;
                }
                break;
            case 1951953708:
                if (str.equals(m26("캎‧\uebc6≣⸶玏", 6 - (Process.myTid() >> 22)).intern())) {
                    b = 1;
                }
                break;
        }
        if (b == 0) {
            return Constants.AdType.UNKNOWN;
        }
        if (b == 1) {
            return Constants.AdType.BANNER;
        }
        if (b == 2) {
            return Constants.AdType.INTERSTITIAL;
        }
        if (b == 3) {
            return Constants.AdType.REWARDED;
        }
        int i2 = f1 + 109;
        f0 = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static PlacementsHandler m19(MediationManager mediationManager) {
        int i = f1 + 85;
        f0 = i % 128;
        boolean z = i % 2 == 0;
        PlacementsHandler placementsHandler = mediationManager.getPlacementsHandler();
        if (z) {
            int i2 = 83 / 0;
        }
        return placementsHandler;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ String m25(ImpressionData impressionData) {
        int i = f0 + 101;
        f1 = i % 128;
        int i2 = i % 2;
        String strM5 = m5(impressionData);
        int i3 = f1 + 99;
        f0 = i3 % 128;
        int i4 = i3 % 2;
        return strM5;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ String m38(ImpressionData impressionData) {
        int i = f1 + 23;
        f0 = i % 128;
        int i2 = i % 2;
        String strM6 = m6(impressionData);
        int i3 = f0 + 23;
        f1 = i3 % 128;
        if (!(i3 % 2 != 0)) {
            return strM6;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m45(String str) {
        int i = f0 + 31;
        f1 = i % 128;
        byte b = 2;
        if (i % 2 == 0) {
            switch (str.hashCode()) {
                case -2041833493:
                    if (!str.equals(m20((byte) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 73), "\t\u0003\u0000\u0019\u0006\u0002\u0007\u0010¸¸µ", 11 - Color.blue(0)).intern())) {
                        b = -1;
                    } else {
                        int i2 = f1 + 49;
                        f0 = i2 % 128;
                        b = i2 % 2 != 0 ? (byte) 16 : (byte) 67;
                    }
                    break;
                case -1598046662:
                    b = !str.equals(m20((byte) (83 - TextUtils.lastIndexOf("", '0', 0)), "\u0001\u0002\u0003\u0004\u0005\u0006\u0004\u0000\b\r\u0000\r\n\u0006»", 15 - View.MeasureSpec.getSize(0)).intern()) ? (byte) -1 : (byte) 4;
                    break;
                case -1115843213:
                    b = (str.equals(m26("澏羷븵⁷≨즏ᶳ束\ud9b0ꙴ鎂₷從ࡡ", 14 - (ViewConfiguration.getTapTimeout() >> 16)).intern()) ? (char) 25 : (char) 18) == 18 ? (byte) -1 : (byte) 9;
                    break;
                case -847426041:
                    if (!(str.equals(m26("\ue776Ȍ橫덷\uea5e\ud995杨⚹\ud9b0ꙴ퇤뷰ﳃ虉왠봀\uf81b鎟\ud9b0ꙴ", Color.blue(0) + 20).intern()) ? false : true)) {
                        int i3 = f1 + 117;
                        f0 = i3 % 128;
                        b = i3 % 2 != 0 ? (byte) 17 : (byte) 41;
                    } else {
                        b = -1;
                    }
                    break;
                case -498060603:
                    if (!(str.equals(m20((byte) (59 - View.getDefaultSize(0, 0)), "\u000f\u0010\u0002\u0012\u0003\u000f\u0000\b¯", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 9).intern()) ? false : true)) {
                        int i4 = f0 + 7;
                        f1 = i4 % 128;
                        b = i4 % 2 == 0 ? (byte) 6 : (byte) 111;
                    } else {
                        b = -1;
                    }
                    break;
                case -368841467:
                    b = !str.equals(m20((byte) (ExpandableListView.getPackedPositionGroup(0L) + 46), "\u000b\u0005\u0017\u001e\u0002\u0003\t\u0003", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 8).intern()) ? (byte) -1 : (byte) 14;
                    break;
                case -174936018:
                    if (!str.equals(m26("乼䁳ꏯ蛍뎎닰ⷲ\ue3af", 8 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern())) {
                        b = -1;
                    } else {
                        int i5 = f1 + 119;
                        f0 = i5 % 128;
                        int i6 = i5 % 2;
                        b = 12;
                    }
                    break;
                case 99044255:
                    if (!str.equals(m20((byte) TextUtils.indexOf("", "", 0), "\u000f\u0010\u0002\u0012\u0003\u000f\u0000\b\f\u001a\u000e\u001be", 13 - (KeyEvent.getMaxKeyCode() >> 16)).intern())) {
                        b = -1;
                    } else {
                        int i7 = f0 + 117;
                        f1 = i7 % 128;
                        b = (i7 % 2 != 0 ? '\"' : 'I') == 'I' ? (byte) 11 : (byte) 58;
                    }
                    break;
                case 438795617:
                    b = !str.equals(m26("邍靽\ueb0cꃝ㹹୨䳂瘤Ꞥ攽寂\udb1e嘲럲", 14 - (Process.myPid() >> 22)).intern()) ? (byte) -1 : (byte) 15;
                    break;
                case 578208537:
                    b = !str.equals(m26("ꗫ캚Ʝ\ue282\uf8fdє냿뙒", 7 - TextUtils.getOffsetAfter("", 0)).intern()) ? (byte) -1 : (byte) 0;
                    break;
                case 769047372:
                    if ((str.equals(m26("ꎘ清\uea5e\ud995㺧찿\uf81b鎟\uf81b鎟䭓㖫", (ViewConfiguration.getScrollBarSize() >> 8) + 12).intern()) ? '%' : '.') == '.') {
                        b = -1;
                    } else {
                        int i8 = f0 + 11;
                        f1 = i8 % 128;
                        int i9 = i8 % 2;
                        b = 10;
                    }
                    break;
                case 806552769:
                    b = str.equals(m20((byte) (53 - (ViewConfiguration.getEdgeSlop() >> 16)), "\u0017\u0018\u0003\u001b\u001a\u0016\u0006\u0004\u0000\r¨", 10 - ((byte) KeyEvent.getModifierMetaStateMask())).intern()) ? (byte) 13 : (byte) -1;
                    break;
                case 1062384924:
                    b = !str.equals(m20((byte) (Color.red(0) + 107), "\u000f\u0010\u0002\u0012\u0003\u000f\u0000\b\u0004\f\u0019\u000b\t\u0000\u0016\bÝ", 18 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern()) ? (byte) -1 : (byte) 5;
                    break;
                case 1212533506:
                    if (!str.equals(m26("乼䁳ꏯ蛍뎎닰ⷲ\ue3af䁯䋘ി⢆䤐頲嘲럲", MotionEvent.axisFromString("") + 17).intern())) {
                        b = -1;
                    } else {
                        int i10 = f1 + 41;
                        f0 = i10 % 128;
                        int i11 = i10 % 2;
                        b = 8;
                    }
                    break;
                case 1297340448:
                    if (!str.equals(m26("ꎘ清\uea5e\ud995㺧찿\uf81b鎟\uf81b鎟䭓㖫䁯䋘ി⢆䤐頲嘲럲", 20 - (ViewConfiguration.getEdgeSlop() >> 16)).intern())) {
                        b = -1;
                    } else {
                        int i12 = f1 + 51;
                        f0 = i12 % 128;
                        b = i12 % 2 != 0 ? (byte) 7 : (byte) 63;
                    }
                    break;
                case 1775008410:
                    b = (str.equals(m26("迂齈䤐頲睡₈㌵❏矆퉈虢鐿", 10 - ExpandableListView.getPackedPositionChild(0L)).intern()) ? 'N' : '3') == '3' ? (byte) -1 : (byte) 18;
                    break;
                case 1884304309:
                    b = !str.equals(m20((byte) (7 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), "\u0001\u0002\u0003\u0004\u0005\u0006\u0004\u0000\u000e\u0007\u0000\u000b\u0001\u000b\u0002\b", 15 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern()) ? (byte) -1 : (byte) 1;
                    break;
                case 1955869213:
                    if ((str.equals(m26("\ue776Ȍᨾ깼ꭶ\ue93f", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 5).intern()) ? (char) 26 : (char) 27) != 26) {
                        b = -1;
                    }
                    break;
                case 1969669106:
                    if (!str.equals(m20((byte) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 3), "\t\u0003\f\r\u0000\r\n\u0006j", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 8).intern())) {
                        b = -1;
                    } else {
                        int i13 = f0 + 119;
                        f1 = i13 % 128;
                        int i14 = i13 % 2;
                        b = 3;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    return FairBid.class;
                case 1:
                    return MediationManager.class;
                case 2:
                    return Constants.AdType.class;
                case 3:
                    return FairBid.AdsConfig.class;
                case 4:
                    return MediationConfig.class;
                case 5:
                    return PlacementsHandler.class;
                case 6:
                    return Placement.class;
                case 7:
                    return InterstitialListener.class;
                case 8:
                    return RewardedListener.class;
                case 9:
                    return ImpressionData.class;
                case 10:
                    return Interstitial.class;
                case 11:
                    return PlacementType.class;
                case 12:
                    return Rewarded.class;
                case 13:
                    return ShowOptions.class;
                case 14:
                    return CachedAd.class;
                case 15:
                    return NetworkAdapter.class;
                case 16:
                    return AdapterPool.class;
                case 17:
                    return AdapterConfiguration.class;
                case 18:
                    return EventStream.class;
                default:
                    return null;
            }
        }
        str.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m46() {
        int i = f1 + 93;
        f0 = i % 128;
        try {
            return (String) (i % 2 == 0 ? FairBid.class.getDeclaredField(m26("嚽骺涴븈塎㛧綮䠳₺媯羦햆", (-16777205) >> Color.rgb(0, 1, 1)).intern()) : FairBid.class.getDeclaredField(m26("嚽骺涴븈塎㛧綮䠳₺媯羦햆", (-16777205) - Color.rgb(0, 0, 0)).intern())).get(null);
        } catch (Exception unused) {
            try {
                return hr.ﻛ().ﾒ().ｋ(FairBid.class, m20((byte) (KeyEvent.keyCodeFromString("") + 116), "\u001b\u0015\u001e\u0000\u001e\u001f\u0018\"\"\u0016\u001e\u0000\u001e\u001f\u0018\"\"\u0016\u001e\u0000\u001e\u001f\u0098", 23 - View.MeasureSpec.getSize(0)).intern());
            } catch (Exception unused2) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static void m22(InterstitialListener interstitialListener) {
        int i = f0 + 99;
        f1 = i % 128;
        char c = i % 2 != 0 ? 'U' : (char) 24;
        Interstitial.setInterstitialListener(interstitialListener);
        if (c != 24) {
            int i2 = 77 / 0;
        }
        int i3 = f1 + 109;
        f0 = i3 % 128;
        if ((i3 % 2 == 0 ? (char) 26 : 'N') != 26) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ void m28(RewardedListener rewardedListener) {
        int i = f0 + 81;
        f1 = i % 128;
        char c = i % 2 != 0 ? 'a' : '+';
        m34(rewardedListener);
        if (c != '+') {
            throw null;
        }
        int i2 = f1 + 23;
        f0 = i2 % 128;
        if ((i2 % 2 == 0 ? (char) 5 : ';') == ';') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ String m39(Placement placement) {
        int i = f1 + 45;
        f0 = i % 128;
        if (i % 2 == 0) {
            m32(placement);
            throw null;
        }
        String strM32 = m32(placement);
        int i2 = f1 + 71;
        f0 = i2 % 128;
        if (i2 % 2 != 0) {
            return strM32;
        }
        int i3 = 44 / 0;
        return strM32;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m20(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f3;
            char c = f2;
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
                            int i8 = i.ﾒ;
                            cArr3[i8] = cArr2[i6];
                            cArr3[i8 + 1] = cArr2[i7];
                        } else {
                            int i9 = (i.ｋ * c) + i.ﮐ;
                            int i10 = (i.ﻐ * c) + i.ﱟ;
                            int i11 = i.ﾒ;
                            cArr3[i11] = cArr2[i9];
                            cArr3[i11 + 1] = cArr2[i10];
                        }
                    }
                    i.ﾒ += 2;
                }
            }
            str2 = new String(cArr3);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ List m40(MediationConfig mediationConfig) {
        int i = f1 + 19;
        f0 = i % 128;
        if ((i % 2 == 0 ? '*' : (char) 19) == 19) {
            return m27(mediationConfig);
        }
        m27(mediationConfig);
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Map<String, bg.b> m44() {
        HashMap map = new HashMap();
        map.put(m26("౺⁖\ueb33짧ⷲ\ue3af喣\ue790\uf81b鎟\ud9b0ꙴ졩ꖥ㘄ᵀ౺⁖橇艹꿮獗從ࡡຟ鲋\uef3d꺓", 27 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.5
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m63(List<Object> list, ch chVar) {
                return bq.m10();
            }
        });
        map.put(m26("౺⁖ꆄ࠘嬸枙齡먞䷫\ue190硊᭭ᄣ⬝\ue663ꝫ\uf238\uea43ᨾ깼ꭶ\ue93f", Color.alpha(0) + 22).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.15
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m53(List<Object> list, ch chVar) {
                return bq.m35((Constants.AdType) list.get(0));
            }
        });
        map.put(m20((byte) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 27), "\u000f\b\f(\u000e\u0018\b\u0002\u008e\u008e\u0004\u0000\r\u001c\u0005\u0006\u0000\u0012\u0012\u0001\u000f\u0002\u000f\u0003\f\u0000\u0014\u000e\u0016\u0000", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 30).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.11
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m49(List<Object> list, ch chVar) {
                return bq.m18((ImpressionData) list.get(0));
            }
        });
        map.put(m26("౺⁖弒懠㣼ﴎ㞒惋ゎᵬﬅ薶⌷\udee2잤컡壥\u0590䤐頲ཱ喽\ue9e4朁䶼ʕ丏ꀣ䢆\udb67", (ViewConfiguration.getEdgeSlop() >> 16) + 29).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.19
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m57(List<Object> list, ch chVar) {
                return bq.m31((ImpressionData) list.get(0));
            }
        });
        map.put(m20((byte) (9 - Color.alpha(0)), "\u000f\b\f(\u000e\u0018\b\u0002||\u0004\u0000\r\u001c\u0005\u0006\u0000'\u0000\b\u0003\u0002\n\u0002\b\t\u0017\u0001%&\u0002\b\n\u0004\u0000\r", 36 - Color.alpha(0)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.17
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m55(List<Object> list, ch chVar) {
                return bq.m43((ImpressionData) list.get(0));
            }
        });
        map.put(m20((byte) (View.resolveSize(0, 0) + 62), "\u000f\b\f(\u000e\u0018\b\u0002±±\u0004\u0000\r\u001c\u0005\u0006\u0006 \u0003\u000f\u0000\u000b\u0001\u0017\u0003)\u0010\u0017£", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 29).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.18
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m56(List<Object> list, ch chVar) {
                return bq.m25((ImpressionData) list.get(0));
            }
        });
        map.put(m20((byte) (ExpandableListView.getPackedPositionChild(0L) + 36), "\u000f\b\f(\u000e\u0018\b\u0002\u0096\u0096\u0004\u0000\r\u001c\u0005\u0006\u0002'\u0002\u000b\u0004\u0005\f\u0000\u001e\u0005", 26 - KeyEvent.getDeadChar(0, 0)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.20
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m59(List<Object> list, ch chVar) {
                return bq.m38((ImpressionData) list.get(0));
            }
        });
        map.put(m26("౺⁖弒懠㣼ﴎ㞒惋ゎᵬﬅ薶⌷\udee2잤컡\ue5fc㦲ꩬ阃ꤥ泮楀\ue614졭㗾", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 27).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.16
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m54(List<Object> list, ch chVar) {
                return Double.valueOf(bq.m16((ImpressionData) list.get(0)));
            }
        });
        map.put(m20((byte) (6 - (ViewConfiguration.getTapTimeout() >> 16)), "\u000f\b\f(\u000e\u0018\b\u0002yy\u0004\u0000\r\u001c\u0005\u0006\u0005\u000b\b\u0002\u0005\u0006\u0004&\u0005\u001dj", 27 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.24
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m60(List<Object> list, ch chVar) {
                return bq.m11((ImpressionData) list.get(0));
            }
        });
        map.put(m26("౺⁖弒懠㣼ﴎ㞒惋ゎᵬﬅ薶⌷\udee2잤컡䖦卧蟫\uf7f0嘲럲\uf81b鎟옥喪霑ࠐ懵쩧\ud9c6기㥿侵", Drawable.resolveOpacity(0, 0) + 33).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.2
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m58(List<Object> list, ch chVar) {
                return bq.m14((ImpressionData) list.get(0));
            }
        });
        map.put(m20((byte) (5 - View.resolveSize(0, 0)), "\u000f\b\f(\u000e\u0018\b\u0002xx\u0004\u0000\r\u001c\u0005\u0006\u0005\u000b\u0003\u0012\u0019\u0000\u0001\n\f\u001ci", ((byte) KeyEvent.getModifierMetaStateMask()) + 28).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.4
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m62(List<Object> list, ch chVar) {
                return bq.m12((ImpressionData) list.get(0));
            }
        });
        map.put(m26("౺⁖ꆄ࠘ぇ≭ɾ묬", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 8).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.1
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m47(List<Object> list, ch chVar) {
                return bq.m24((FairBid.AdsConfig) list.get(0));
            }
        });
        map.put(m26("౺⁖睡₈컄൚㞒惋", TextUtils.indexOf("", "", 0, 0) + 8).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.3
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m61(List<Object> list, ch chVar) {
                return bq.m21((FairBid.AdsConfig) list.get(0));
            }
        });
        map.put(m20((byte) ((Process.myPid() >> 22) + 25), "\u000f\b\u0003\f\u0003\u0005\u001a\u0000\u0002\b\r\u0005\b\u0007\u0001\n%\n\u0005\u0006\u0004\u0000\b\f", (ViewConfiguration.getPressedStateDuration() >> 16) + 24).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.7
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m65(List<Object> list, ch chVar) {
                return bq.m40((MediationConfig) list.get(0));
            }
        });
        map.put(m26("౺⁖䇶岐硊᭭ᄣ⬝\ue663ꝫ\uf238\uea43\ue776Ȍᨾ깼ꭶ\ue93f", ((byte) KeyEvent.getModifierMetaStateMask()) + 19).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.8
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m66(List<Object> list, ch chVar) {
                return bq.m23((Placement) list.get(0));
            }
        });
        map.put(m26("౺⁖䇶岐硊᭭ᄣ⬝\ue663ꝫ\uf238\uea43땙Ⓥ\ue663ꝫ", 15 - TextUtils.lastIndexOf("", '0', 0, 0)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.10
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m48(List<Object> list, ch chVar) {
                return bq.m39((Placement) list.get(0));
            }
        });
        map.put(m26("౺⁖䇶岐硊᭭ᄣ⬝\ue663ꝫ\uf238\uea43\ueaa7팚⣞銥識\u177d嘲럲", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 20).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.6
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m64(List<Object> list, ch chVar) {
                return bq.m42((MediationManager) list.get(0));
            }
        });
        map.put(m20((byte) (Color.red(0) + 124), "\u000f\b\u0003\f\u0005\u0010\u000e\u001b\u0005$\n#é", 12 - TextUtils.lastIndexOf("", '0', 0)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.9
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m67(List<Object> list, ch chVar) {
                return bq.m36((String) list.get(0));
            }
        });
        map.put(m26("옥喪弒懠\uf238\uea43嘲럲ി⢆䓐⼑喣\ue790訔\uef54퀏ꪰ\uea5e\ud995邅뾠䃲ꦬ", Gravity.getAbsoluteGravity(0, 0) + 23).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.13
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m51(List<Object> list, ch chVar) {
                bq.m33((InterstitialListener) list.get(0));
                return null;
            }
        });
        map.put(m20((byte) (64 - (ViewConfiguration.getTapTimeout() >> 16)), "\b\u0004\u0000(\u0003\u0016\u0002\u000b\u0003\u0002\u0006%\u0004\n\u0006\u0002\b\u0000²", (ViewConfiguration.getTouchSlop() >> 8) + 19).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.12
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m50(List<Object> list, ch chVar) {
                bq.m28((RewardedListener) list.get(0));
                return null;
            }
        });
        map.put(m20((byte) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 119), "\u000b\u0012\b\u0004\f\u0002\u001a\u0001\u0002\u000b\u0006\u0002Ú", (ViewConfiguration.getKeyRepeatDelay() >> 16) + 13).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.14
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m52(List<Object> list, ch chVar) {
                return Boolean.valueOf(bq.m15());
            }
        });
        int i = f0 + 79;
        f1 = i % 128;
        if ((i % 2 != 0 ? (char) 3 : '*') == '*') {
            return map;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m37(FairBid.AdsConfig adsConfig) {
        int i = f0 + 67;
        f1 = i % 128;
        boolean z = i % 2 == 0;
        String str = adsConfig.store;
        if (z) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Constants.AdType m41(Placement placement) {
        int i = f1 + 91;
        f0 = i % 128;
        if (!(i % 2 != 0)) {
            placement.getAdType();
            throw null;
        }
        Constants.AdType adType = placement.getAdType();
        int i2 = f1 + 125;
        f0 = i2 % 128;
        int i3 = i2 % 2;
        return adType;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static List<AdapterConfiguration> m27(MediationConfig mediationConfig) {
        int i = f1 + 71;
        f0 = i % 128;
        if (!(i % 2 == 0)) {
            return mediationConfig.getAdapterConfigurations();
        }
        mediationConfig.getAdapterConfigurations();
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m26(String str, int i) {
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
                        char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f5)) ^ ((c2 >>> 5) + f4)));
                        cArr3[1] = c3;
                        cArr3[0] = (char) (c2 - (((c3 >>> 5) + f6) ^ ((c3 + i3) ^ ((c3 << 4) + f7))));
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

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static PlacementType m29(Constants.AdType adType) {
        int i = f1 + 53;
        f0 = i % 128;
        boolean z = i % 2 == 0;
        PlacementType placementType = adType.getPlacementType();
        if (z) {
            int i2 = 86 / 0;
        }
        return placementType;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m30(FairBid.AdsConfig adsConfig) {
        int i = f0 + 7;
        f1 = i % 128;
        int i2 = i % 2;
        String str = adsConfig.appId;
        int i3 = f1 + 95;
        f0 = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m32(Placement placement) {
        int i = f1 + 65;
        f0 = i % 128;
        if ((i % 2 == 0 ? 'N' : '*') == 'N') {
            placement.getName();
            throw null;
        }
        String name = placement.getName();
        int i2 = f1 + 103;
        f0 = i2 % 128;
        int i3 = i2 % 2;
        return name;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static void m34(RewardedListener rewardedListener) {
        int i = f0 + 5;
        f1 = i % 128;
        int i2 = i % 2;
        Rewarded.setRewardedListener(rewardedListener);
        int i3 = f1 + 61;
        f0 = i3 % 128;
        int i4 = i3 % 2;
    }
}
