package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdView;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.BuildConfig;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeAdView;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdListener;
import com.facebook.ads.internal.DisplayAdController;
import com.facebook.ads.internal.adapters.AdAdapter;
import com.facebook.ads.internal.dynamicloading.DynamicLoader;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.settings.AdSdkVersion;
import com.facebook.ads.internal.view.component.CircularProgressView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bn extends bg {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f3 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f4 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static short[] f5 = null;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f6 = 376809258;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f8 = -326310726;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f9 = 50;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static byte[] f7 = {-7, 24, -28, 17, 26, -24, 54, -56, 54, 83, -67, 82, -77, 98, 82, -6, 78, 66, 114, -126, -67, 65, 76, -68, 67, 67, -70, 121, -128, -65, 77, -59, -57, 21, -48, 54, 57, -56, 56, 50, 50, -59, 44, -36, 19, -15, 11, -11, 13, -3, -10, -31, 20, -33, 46, -10, -3, 7, -17, 14, 3, -3, 14, -19, 22, -18, -17, -108, 101, -67, -74, 76, -92, 69, 72, -74, 69, -90, 93, -91, -92, -56, -58, 62, -64, 56, -36, -17, 27, 52, -50, 53, -50, -62, -38, 36, -49, 56, -60, 49, -56, 34, -7, -34, 118, -62, -50, -2, 14, 49, -51, -64, 48, -49, -49, 54, -11, 12, 51, -63, 114, -98, 92, -90, 81, 92, 78, -116, -66, 92, -92, 66, 66, 66, -72, 70, -66, 78, 69, 82, -89, 108, -109, -96, 66, -70, 92, 92, 73, -89, 72, -72, 91, 85, -88, 80, -93, -90, 121, -123, 74, -82, -84, 73, -86, 82, 125, 71, 92, -83, -67, 90, 81, -107, 66, -76, 70, -69, 107, -108, -89, 69, -67, 91, 91, 68, -90, -87, 71, -88, 73, -104, 111, 69, 70, -105, 89, -96, 110, -67, -78, 67, -77, -71, -71, 78, -89, 103, -76, 69, -35, 42, 0, 3, -46, 28, -27, 43, -8, -9, 6, -10, -4, -4, 11, -30, 34, -15, 0, -69, 65, -65, 71, -73, -68, -85, 94, -107, 99, -67, 91, -67, 67, -73, -73, -69, 71, -80, -109, 99, -71, 68, 110, 98, 96, -111, 64, -118, -103, -97, 111, -112, -106, 86, -77, 108, -99, 21, 23, -59, 61, -14, 28, 19, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int[] f2 = {-430698963, -2003236910, -2029704512, 1951320306, -1215273134, 196410576, 649184828, -1146103415, 1169575746, -1044387006, -1033512969, 439963913, 1979789364, 1515421723, -1870450121, 1762292628, -1169026890, 1037321564};

    public class b extends WeakHashMap<View, WeakReference<Object>> implements hg<WeakHashMap<View, WeakReference<Object>>> {

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static int f19 = 0;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static int[] f20 = {-385886798, 745331598, 1831195489, 2045223183, -960637106, 295959003, -1232580144, -1952370024, 537905372, 127981140, 117572922, -1317577429, -1123801853, -1836623907, -1860457439, 872741355, -2144286434, 232608061};

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static int f21 = 1;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private ch f23;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private WeakReference<Object> m59(View view, WeakReference<Object> weakReference) {
            int i = f21 + 17;
            f19 = i % 128;
            int i2 = i % 2;
            bn.this.ﻛ(this, this.f23, m58(new int[]{879552831, 1518624264, -1886429358, -2104164823, 1673675908, -946979709, 84609426, -1772777691, -1823747821, -1098701446, 1269215863, 1813292483}, 23 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), new Object[]{view, weakReference});
            WeakReference<Object> weakReference2 = (WeakReference) super.put(view, weakReference);
            int i3 = f21 + 85;
            f19 = i3 % 128;
            if ((i3 % 2 != 0 ? (char) 18 : 'M') != 18) {
                return weakReference2;
            }
            throw null;
        }

        public b(WeakHashMap<View, WeakReference<Object>> weakHashMap, ch chVar) {
            super(weakHashMap);
            this.f23 = chVar;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static String m58(int[] iArr, int i) {
            String str;
            synchronized (d.ﾇ) {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f20.clone();
                d.ﻛ = 0;
                while (true) {
                    int i2 = d.ﻛ;
                    if (i2 < iArr.length) {
                        int i3 = iArr[i2];
                        char c = (char) (i3 >> 16);
                        cArr[0] = c;
                        char c2 = (char) i3;
                        cArr[1] = c2;
                        char c3 = (char) (iArr[i2 + 1] >> 16);
                        cArr[2] = c3;
                        char c4 = (char) iArr[i2 + 1];
                        cArr[3] = c4;
                        d.ﾒ = (c << 16) + c2;
                        d.ｋ = (c3 << 16) + c4;
                        d.ﾒ(iArr2);
                        for (int i4 = 0; i4 < 16; i4++) {
                            int i5 = d.ﾒ ^ iArr2[i4];
                            d.ﾒ = i5;
                            d.ｋ = d.ｋ(i5) ^ d.ｋ;
                            int i6 = d.ﾒ;
                            d.ﾒ = d.ｋ;
                            d.ｋ = i6;
                        }
                        int i7 = d.ﾒ;
                        d.ﾒ = d.ｋ;
                        d.ｋ = i7;
                        d.ｋ = i7 ^ iArr2[16];
                        d.ﾒ ^= iArr2[17];
                        int i8 = d.ﻛ;
                        int i9 = d.ﾒ;
                        cArr[0] = (char) (i9 >>> 16);
                        cArr[1] = (char) i9;
                        int i10 = d.ｋ;
                        cArr[2] = (char) (i10 >>> 16);
                        cArr[3] = (char) i10;
                        d.ﾒ(iArr2);
                        int i11 = d.ﻛ;
                        cArr2[i11 << 1] = cArr[0];
                        cArr2[(i11 << 1) + 1] = cArr[1];
                        cArr2[(i11 << 1) + 2] = cArr[2];
                        cArr2[(i11 << 1) + 3] = cArr[3];
                        d.ﻛ = i11 + 2;
                    } else {
                        str = new String(cArr2, 0, i);
                    }
                }
            }
            return str;
        }

        @Override // java.util.WeakHashMap, java.util.AbstractMap, java.util.Map
        public /* synthetic */ Object put(Object obj, Object obj2) {
            int i = f21 + 103;
            f19 = i % 128;
            int i2 = i % 2;
            WeakReference<Object> weakReferenceM59 = m59((View) obj, (WeakReference) obj2);
            int i3 = f19 + 7;
            f21 = i3 % 128;
            if (!(i3 % 2 == 0)) {
                return weakReferenceM59;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final /* synthetic */ Object m61() {
            int i = f19 + 71;
            f21 = i % 128;
            if ((i % 2 == 0 ? '7' : '+') == '7') {
                m60();
                throw null;
            }
            WeakHashMap<View, WeakReference<Object>> weakHashMapM60 = m60();
            int i2 = f19 + 39;
            f21 = i2 % 128;
            if (i2 % 2 != 0) {
                return weakHashMapM60;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private WeakHashMap<View, WeakReference<Object>> m60() {
            int i = f19 + 121;
            f21 = i % 128;
            if (!(i % 2 != 0)) {
                int i2 = 54 / 0;
            }
            return this;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ WeakHashMap m32(bn bnVar, WeakHashMap weakHashMap, ch chVar) {
        int i = f4 + 99;
        f3 = i % 128;
        int i2 = i % 2;
        WeakHashMap<View, WeakReference<Object>> weakHashMapM40 = bnVar.m40(weakHashMap, chVar);
        int i3 = f4 + 41;
        f3 = i3 % 128;
        int i4 = i3 % 2;
        return weakHashMapM40;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ void m37(AdView adView, AdListener adListener) {
        int i = f4 + 99;
        f3 = i % 128;
        int i2 = i % 2;
        m33(adView, adListener);
        int i3 = f4 + 31;
        f3 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ AdPlacementType m38(AdAdapter adAdapter) {
        int i = f3 + 99;
        f4 = i % 128;
        if ((i % 2 == 0 ? 'S' : (char) 5) == 5) {
            return m43(adAdapter);
        }
        m43(adAdapter);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ void m42(InterstitialAd interstitialAd, InterstitialAdListener interstitialAdListener) {
        int i = f3 + 13;
        f4 = i % 128;
        boolean z = i % 2 != 0;
        m45(interstitialAd, interstitialAdListener);
        if (!z) {
            throw null;
        }
        int i2 = f4 + 21;
        f3 = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ String m44(Ad ad) {
        int i = f4 + 107;
        f3 = i % 128;
        int i2 = i % 2;
        String strM41 = m41(ad);
        int i3 = f4 + 73;
        f3 = i3 % 128;
        if ((i3 % 2 != 0 ? 'K' : '\t') == '\t') {
            return strM41;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static /* synthetic */ DynamicLoader m26() {
        int i = f3 + 115;
        f4 = i % 128;
        if (!(i % 2 == 0)) {
            return m29();
        }
        m29();
        throw null;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static String m27() {
        int i = f4 + 43;
        f3 = i % 128;
        int i2 = i % 2;
        String strIntern = m34((byte) ((-32) - View.MeasureSpec.getMode(0)), (short) View.resolveSizeAndState(0, 0, 0), (-42) - ((Process.getThreadPriority(0) + 20) >> 6), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) - 376808991, 326310844 - View.combineMeasuredStates(0, 0)).intern();
        int i3 = f4 + 17;
        f3 = i3 % 128;
        int i4 = i3 % 2;
        return strIntern;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static String m28() {
        int i = f4 + 117;
        f3 = i % 128;
        int i2 = i % 2;
        String strIntern = m36(new int[]{1207198177, 625223037, -552261088, 1662369656, 468022935, -2056893454, -1948063090, -1876406516, -1333808309, 969285805, -1368876728, -628603570, -18120543, 158410549, -802175160, 400720799, 1263160242, 1604999795}, 34 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern();
        int i3 = f3 + 111;
        f4 = i3 % 128;
        int i4 = i3 % 2;
        return strIntern;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static DynamicLoader m29() {
        int i = f3 + 31;
        f4 = i % 128;
        if (!(i % 2 == 0)) {
            return DynamicLoaderFactory.getDynamicLoader();
        }
        int i2 = 99 / 0;
        return DynamicLoaderFactory.getDynamicLoader();
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static /* synthetic */ String m30() {
        int i = f4 + 99;
        f3 = i % 128;
        if (i % 2 == 0) {
            return m27();
        }
        m27();
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static /* synthetic */ String m31() {
        int i = f3 + 125;
        f4 = i % 128;
        int i2 = i % 2;
        String strM28 = m28();
        int i3 = f3 + 81;
        f4 = i3 % 128;
        if ((i3 % 2 == 0 ? '\b' : '?') == '?') {
            return strM28;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static void m33(AdView adView, AdListener adListener) {
        int i = f3 + 123;
        f4 = i % 128;
        boolean z = i % 2 == 0;
        adView.setAdListener(adListener);
        if (z) {
            int i2 = 19 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ String m39(AdView adView) {
        int i = f4 + 87;
        f3 = i % 128;
        boolean z = i % 2 != 0;
        String strM35 = m35(adView);
        if (z) {
            int i2 = 31 / 0;
        }
        int i3 = f3 + 117;
        f4 = i3 % 128;
        if ((i3 % 2 == 0 ? (char) 30 : (char) 29) != 30) {
            return strM35;
        }
        int i4 = 51 / 0;
        return strM35;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m41(Ad ad) {
        int i = f4 + 77;
        f3 = i % 128;
        int i2 = i % 2;
        String placementId = ad.getPlacementId();
        int i3 = f4 + 45;
        f3 = i3 % 128;
        int i4 = i3 % 2;
        return placementId;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Map<String, bg.b> m46() {
        HashMap map = new HashMap();
        map.put(m34((byte) ((ViewConfiguration.getWindowTouchSlop() >> 8) - 69), (short) (ViewConfiguration.getTouchSlop() >> 8), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 27, Color.argb(0, 0, 0, 0) - 376809071, Color.rgb(0, 0, 0) + 343088045).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.5
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m54(List<Object> list, ch chVar) {
                return bn.m39((AdView) list.get(0));
            }
        });
        map.put(m34((byte) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) - 2), (short) (ViewConfiguration.getTouchSlop() >> 8), (ViewConfiguration.getKeyRepeatDelay() >> 16) - 30, Color.red(0) - 376809048, (Process.myPid() >> 22) + 326310829).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.3
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m52(List<Object> list, ch chVar) {
                return bn.m44((Ad) list.get(0));
            }
        });
        map.put(m36(new int[]{-1861075117, 351407506, -1495300914, -1361763390, -2005380754, 131337817, -458278376, -1074906245}, (ViewConfiguration.getPressedStateDuration() >> 16) + 13).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.4
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m53(List<Object> list, ch chVar) {
                bn.m37((AdView) list.get(0), (AdListener) list.get(1));
                return null;
            }
        });
        map.put(m36(new int[]{-318815349, 1452408044, 916972031, 95267109, -1099077259, -233885232, 1610148717, 265292137, -271549054, -641244792, -1206054019, -1028182396, -630354702, 1158313358, -74295664, -1416545899, 515022916, -24728399, 556655568, 1109276888}, (-16777179) - Color.rgb(0, 0, 0)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.2
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m51(List<Object> list, ch chVar) {
                return bn.m30();
            }
        });
        map.put(m36(new int[]{-318815349, 1452408044, 916972031, 95267109, -1099077259, -233885232, 1610148717, 265292137, -271549054, -641244792, -1206054019, -1028182396, -1619139838, -1370766182, -1533346972, -1936936767, -467045401, -160544948, 1814198522, -784110289, -227085412, 991057580}, Color.red(0) + 42).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.1
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m49(List<Object> list, ch chVar) {
                return bn.m31();
            }
        });
        map.put(m34((byte) (ExpandableListView.getPackedPositionGroup(0L) - 74), (short) Color.green(0), TextUtils.lastIndexOf("", '0', 0) - 25, View.MeasureSpec.getSize(0) - 376809029, 326310840 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.6
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m55(List<Object> list, ch chVar) {
                bn.m42((InterstitialAd) list.get(0), (InterstitialAdListener) list.get(1));
                return null;
            }
        });
        map.put(m34((byte) (99 - View.resolveSizeAndState(0, 0, 0)), (short) ((-1) - ImageFormat.getBitsPerPixel(0)), (-34) - ((Process.getThreadPriority(0) + 20) >> 6), (-376809006) - TextUtils.getCapsMode("", 0, 0), 326310828 - Process.getGidForName("")).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.7
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m56(List<Object> list, ch chVar) {
                return bn.m26();
            }
        });
        map.put(m36(new int[]{1599751928, 1498067375, 898044856, -2021296126, -551133019, 1705189397, -145177279, -552826620}, AndroidCharacter.getMirror('0') - ' ').intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.10
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m50(List<Object> list, ch chVar) {
                return bn.m38((AdAdapter) list.get(0));
            }
        });
        map.put(m36(new int[]{1436340282, 1208694166, 1629176647, 850675859, -535135762, -1208643697, 302138615, 1270218642, -594155615, -1430388808, -1392522205, -1719649913, 91392489, -852233752}, ((byte) KeyEvent.getModifierMetaStateMask()) + 28).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.9
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m57(List<Object> list, ch chVar) {
                return bn.m32(bn.this, (WeakHashMap) list.get(0), chVar);
            }
        });
        int i = f4 + 87;
        f3 = i % 128;
        int i2 = i % 2;
        return map;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m48() {
        int i = f4 + 75;
        f3 = i % 128;
        try {
            if (!(i % 2 == 0)) {
                throw null;
            }
            String str = (String) hr.ﻛ().ｋ().ﻐ(AdSdkVersion.class, String.class).get(null);
            int i2 = f3 + 79;
            f4 = i2 % 128;
            int i3 = i2 % 2;
            return str;
        } catch (Throwable unused) {
            try {
                return (String) hr.ﻛ().ｋ().ﻐ(AdSdkVersion.class, String.class).get(null);
            } catch (Throwable unused2) {
                try {
                    return hr.ﻛ().ﾒ().ｋ(BuildConfig.class, m36(new int[]{-111118604, 1523175981, 1399725015, 857004947, -1801980406, 1287523742}, (ViewConfiguration.getEdgeSlop() >> 16) + 11).intern());
                } catch (Throwable unused3) {
                    return null;
                }
            }
        }
    }

    public bn(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m47(String str) {
        byte b2 = -1;
        switch (str.hashCode()) {
            case -2107186802:
                if (str.equals(m34((byte) (78 - MotionEvent.axisFromString("")), (short) (ViewConfiguration.getTouchSlop() >> 8), (-33) - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (-376809126) - TextUtils.indexOf((CharSequence) "", '0', 0), TextUtils.lastIndexOf("", '0', 0) + 326310805).intern())) {
                    b2 = 19;
                }
                break;
            case -1585374524:
                if (str.equals(m34((byte) (TextUtils.getOffsetBefore("", 0) - 4), (short) View.MeasureSpec.getMode(0), (-26) - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (-393586429) - Color.rgb(0, 0, 0), 326310808 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern())) {
                    b2 = 10;
                }
                break;
            case -1513928064:
                if (str.equals(m34((byte) (Color.blue(0) - 51), (short) (ViewConfiguration.getWindowTouchSlop() >> 8), View.getDefaultSize(0, 0) - 10, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) - 376809177, View.MeasureSpec.getMode(0) + 326310825).intern())) {
                    int i = f4 + 105;
                    f3 = i % 128;
                    b2 = i % 2 == 0 ? (byte) 13 : (byte) 26;
                }
                break;
            case -1256969519:
                if (str.equals(m34((byte) (91 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), (short) Color.green(0), (-30) - Color.red(0), KeyEvent.getDeadChar(0, 0) - 376809110, 326310793 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern())) {
                    int i2 = f3 + 101;
                    f4 = i2 % 128;
                    b2 = i2 % 2 != 0 ? (byte) 20 : (byte) 29;
                }
                break;
            case -501313640:
                if (str.equals(m36(new int[]{-1957626383, -895646532, -778658919, -735910158, -413366198, -1624509487, -1958040223, -511464692, 529982994, -1886488535}, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 20).intern())) {
                    b2 = 14;
                }
                break;
            case -498709917:
                if (str.equals(m36(new int[]{1794266056, -253162248, -1031426254, -1293251220, 755505342, 687853224, 34439735, 468154247, -207536341, 722315390, -1641493971, 172443992}, Color.blue(0) + 22).intern())) {
                    b2 = 8;
                }
                break;
            case -105717264:
                if ((str.equals(m34((byte) ((-73) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), (short) TextUtils.getCapsMode("", 0, 0), (ViewConfiguration.getLongPressTimeout() >> 16) + (-35), (ViewConfiguration.getScrollBarSize() >> 8) + (-376809191), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 326310808).intern()) ? 'J' : '#') != '#') {
                    b2 = 11;
                }
                break;
            case 2115:
                if ((str.equals(m34((byte) (MotionEvent.axisFromString("") + (-37)), (short) (ViewConfiguration.getPressedStateDuration() >> 16), (-48) - (ViewConfiguration.getFadingEdgeLength() >> 16), (-376809258) - View.MeasureSpec.getSize(0), 326310791 - View.MeasureSpec.getMode(0)).intern()) ? '$' : 'X') == '$') {
                    int i3 = f3 + 97;
                    f4 = i3 % 128;
                    int i4 = i3 % 2;
                    b2 = 0;
                }
                break;
            case 289409084:
                if (!(!str.equals(m34((byte) (48 - View.MeasureSpec.getMode(0)), (short) TextUtils.getOffsetAfter("", 0), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + (-35), (-376809227) - (KeyEvent.getMaxKeyCode() >> 16), TextUtils.indexOf((CharSequence) "", '0', 0) + 326310792).intern()))) {
                    b2 = 6;
                }
                break;
            case 320151695:
                if (str.equals(m36(new int[]{1794266056, -253162248, -1031426254, -1293251220, 755505342, 687853224, -294916232, 2076336191}, View.resolveSizeAndState(0, 0, 0) + 14).intern())) {
                    int i5 = f4 + 121;
                    f3 = i5 % 128;
                    int i6 = i5 % 2;
                    b2 = 9;
                }
                break;
            case 435867927:
                if (str.equals(m36(new int[]{1070273962, -1333744998, 734126091, 282529534, -1152172107, 903254042, 895788152, 1355495445, -698375942, -827259574, -458278376, -1074906245}, TextUtils.getTrimmedLength("") + 21).intern())) {
                    b2 = 22;
                }
                break;
            case 488344453:
                if (str.equals(m36(new int[]{-673173576, -252525684, 1138582503, 1795117259}, 7 - TextUtils.indexOf("", "", 0, 0)).intern())) {
                    b2 = 2;
                }
                break;
            case 535330969:
                if (str.equals(m36(new int[]{-1219586438, 556542129, -1014026188, -1643447991, 856117304, 1767053082, 1028656299, 256782432, 319271679, -1090116620, -1173820443, -2026519044}, 'G' - AndroidCharacter.getMirror('0')).intern())) {
                    b2 = 12;
                }
                break;
            case 553704929:
                if (str.equals(m36(new int[]{-266120197, 238602772, 518374967, 1292534138, 260731796, 907676804, 1316327792, 2094294667, 825317801, -230368705}, 18 - Process.getGidForName("")).intern())) {
                    int i7 = f3 + 41;
                    f4 = i7 % 128;
                    int i8 = i7 % 2;
                    b2 = 7;
                }
                break;
            case 1165508119:
                if (str.equals(m36(new int[]{34439735, 468154247, -207536341, 722315390, -1641493971, 172443992}, 10 - ExpandableListView.getPackedPositionGroup(0L)).intern())) {
                    int i9 = f3 + 103;
                    f4 = i9 % 128;
                    int i10 = i9 % 2;
                    b2 = 3;
                }
                break;
            case 1237162638:
                if ((str.equals(m34((byte) (72 - View.resolveSize(0, 0)), (short) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + (-1)), (-29) - ExpandableListView.getPackedPositionType(0L), (-376809092) - ImageFormat.getBitsPerPixel(0), 309533594 - Color.rgb(0, 0, 0)).intern()) ? '&' : 'M') != 'M') {
                    int i11 = f3 + 3;
                    f4 = i11 % 128;
                    b2 = i11 % 2 != 0 ? (byte) 21 : (byte) 34;
                }
                break;
            case 1476063628:
                if (str.equals(m34((byte) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 21), (short) Gravity.getAbsoluteGravity(0, 0), (ViewConfiguration.getPressedStateDuration() >> 16) - 41, (-376809257) - TextUtils.indexOf("", ""), 326310792 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern())) {
                    b2 = 1;
                }
                break;
            case 1838933446:
                if (str.equals(m34((byte) (81 - (Process.myTid() >> 22)), (short) (ViewConfiguration.getMaximumFlingVelocity() >> 16), (-35) - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (-376809138) - TextUtils.getTrimmedLength(""), Process.getGidForName("") + 326310805).intern())) {
                    b2 = 16;
                }
                break;
            case 1908493505:
                if (str.equals(m34((byte) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 65), (short) KeyEvent.normalizeMetaState(0), TextUtils.indexOf("", "", 0, 0) - 27, (-376809249) - (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 326310825).intern())) {
                    int i12 = f4 + 119;
                    f3 = i12 % 128;
                    if ((i12 % 2 != 0 ? 'H' : '^') == '^') {
                        b2 = 5;
                    } else {
                        b2 = 3;
                    }
                }
                break;
            case 1955913096:
                if (str.equals(m36(new int[]{-1252682658, -983719445, -634723484, -1471692406}, (-16777210) - Color.rgb(0, 0, 0)).intern())) {
                    b2 = 4;
                }
                break;
            case 2035065003:
                if (str.equals(m36(new int[]{-535135762, -1208643697, 302138615, 1270218642, 874044089, 478363808}, (ViewConfiguration.getScrollBarSize() >> 8) + 12).intern())) {
                    b2 = 15;
                }
                break;
            case 2035668095:
                if (str.equals(m36(new int[]{-535135762, -1208643697, 302138615, 1270218642, -1503733976, 156565274}, Color.alpha(0) + 12).intern())) {
                    int i13 = f4 + 1;
                    f3 = i13 % 128;
                    b2 = i13 % 2 == 0 ? (byte) 18 : (byte) 105;
                }
                break;
            case 2110329530:
                if (str.equals(m36(new int[]{-535135762, -1208643697, 302138615, 1270218642}, (ViewConfiguration.getLongPressTimeout() >> 16) + 8).intern())) {
                    b2 = 17;
                }
                break;
        }
        switch (b2) {
            case 0:
                return Ad.class;
            case 1:
                return AdAdapter.class;
            case 2:
                return AdError.class;
            case 3:
                return AdListener.class;
            case 4:
            case 5:
                return AdView.class;
            case 6:
                return AdPlacementType.class;
            case 7:
                return DisplayAdController.class;
            case 8:
                return InterstitialAdListener.class;
            case 9:
                return InterstitialAd.class;
            case 10:
                return RewardedVideoAdListener.class;
            case 11:
                return RewardedVideoAd.class;
            case 12:
            case 13:
                return AudienceNetworkActivity.class;
            case 14:
                return DynamicLoaderFactory.class;
            case 15:
                return NativeAdBase.class;
            case 16:
                return NativeBannerAd.class;
            case 17:
                return NativeAd.class;
            case 18:
                return NativeAdView.class;
            case 19:
                return NativeAdListener.class;
            case 20:
                int i14 = f3 + 111;
                f4 = i14 % 128;
                if (!(i14 % 2 == 0)) {
                    return CircularProgressView.class;
                }
                int i15 = 27 / 0;
                return CircularProgressView.class;
            case 21:
                return b.class;
            case 22:
                return am.ﻐ();
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m45(InterstitialAd interstitialAd, InterstitialAdListener interstitialAdListener) {
        int i = f4 + 121;
        f3 = i % 128;
        char c = i % 2 != 0 ? '!' : 'F';
        interstitialAd.setAdListener(interstitialAdListener);
        if (c != '!') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static AdPlacementType m43(AdAdapter adAdapter) {
        int i = f3 + 99;
        f4 = i % 128;
        int i2 = i % 2;
        AdPlacementType placementType = adAdapter.getPlacementType();
        int i3 = f4 + 21;
        f3 = i3 % 128;
        int i4 = i3 % 2;
        return placementType;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m35(AdView adView) {
        int i = f3 + 5;
        f4 = i % 128;
        int i2 = i % 2;
        String placementId = adView.getPlacementId();
        int i3 = f3 + 51;
        f4 = i3 % 128;
        int i4 = i3 % 2;
        return placementId;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m34(byte b2, short s, int i, int i2, int i3) {
        String string;
        synchronized (k.ﮐ) {
            StringBuilder sb = new StringBuilder();
            int i4 = f9;
            int i5 = i + i4;
            boolean z = i5 == -1;
            if (z) {
                byte[] bArr = f7;
                if (bArr != null) {
                    i5 = (byte) (bArr[f6 + i2] + i4);
                } else {
                    i5 = (short) (f5[f6 + i2] + i4);
                }
            }
            if (i5 > 0) {
                k.ｋ = ((i2 + i5) - 2) + f6 + (z ? 1 : 0);
                k.ﻐ = b2;
                char c = (char) (i3 + f8);
                k.ﾇ = c;
                sb.append(c);
                k.ﻛ = k.ﾇ;
                k.ﾒ = 1;
                while (k.ﾒ < i5) {
                    byte[] bArr2 = f7;
                    if (bArr2 != null) {
                        int i6 = k.ｋ;
                        k.ｋ = i6 - 1;
                        k.ﾇ = (char) (k.ﻛ + (((byte) (bArr2[i6] + s)) ^ k.ﻐ));
                    } else {
                        short[] sArr = f5;
                        int i7 = k.ｋ;
                        k.ｋ = i7 - 1;
                        k.ﾇ = (char) (k.ﻛ + (((short) (sArr[i7] + s)) ^ k.ﻐ));
                    }
                    sb.append(k.ﾇ);
                    k.ﻛ = k.ﾇ;
                    k.ﾒ++;
                }
            }
            string = sb.toString();
        }
        return string;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m36(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f2.clone();
            d.ﻛ = 0;
            while (true) {
                int i2 = d.ﻛ;
                if (i2 < iArr.length) {
                    int i3 = iArr[i2];
                    char c = (char) (i3 >> 16);
                    cArr[0] = c;
                    char c2 = (char) i3;
                    cArr[1] = c2;
                    char c3 = (char) (iArr[i2 + 1] >> 16);
                    cArr[2] = c3;
                    char c4 = (char) iArr[i2 + 1];
                    cArr[3] = c4;
                    d.ﾒ = (c << 16) + c2;
                    d.ｋ = (c3 << 16) + c4;
                    d.ﾒ(iArr2);
                    for (int i4 = 0; i4 < 16; i4++) {
                        int i5 = d.ﾒ ^ iArr2[i4];
                        d.ﾒ = i5;
                        d.ｋ = d.ｋ(i5) ^ d.ｋ;
                        int i6 = d.ﾒ;
                        d.ﾒ = d.ｋ;
                        d.ｋ = i6;
                    }
                    int i7 = d.ﾒ;
                    d.ﾒ = d.ｋ;
                    d.ｋ = i7;
                    d.ｋ = i7 ^ iArr2[16];
                    d.ﾒ ^= iArr2[17];
                    int i8 = d.ﻛ;
                    int i9 = d.ﾒ;
                    cArr[0] = (char) (i9 >>> 16);
                    cArr[1] = (char) i9;
                    int i10 = d.ｋ;
                    cArr[2] = (char) (i10 >>> 16);
                    cArr[3] = (char) i10;
                    d.ﾒ(iArr2);
                    int i11 = d.ﻛ;
                    cArr2[i11 << 1] = cArr[0];
                    cArr2[(i11 << 1) + 1] = cArr[1];
                    cArr2[(i11 << 1) + 2] = cArr[2];
                    cArr2[(i11 << 1) + 3] = cArr[3];
                    d.ﻛ = i11 + 2;
                } else {
                    str = new String(cArr2, 0, i);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private WeakHashMap<View, WeakReference<Object>> m40(WeakHashMap<View, WeakReference<Object>> weakHashMap, ch chVar) {
        b bVar = new b(weakHashMap, chVar);
        int i = f4 + 47;
        f3 = i % 128;
        int i2 = i % 2;
        return bVar;
    }
}
