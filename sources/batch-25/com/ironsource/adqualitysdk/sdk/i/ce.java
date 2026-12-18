package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import com.tapjoy.TJActionRequest;
import com.tapjoy.TJAdUnit;
import com.tapjoy.TJAdUnitActivity;
import com.tapjoy.TJAdUnitJSBridge;
import com.tapjoy.TJAwardCurrencyListener;
import com.tapjoy.TJContentActivity;
import com.tapjoy.TJCurrency;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementData;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementVideoListener;
import com.tapjoy.TJSplitWebView;
import com.tapjoy.TJVideoListener;
import com.tapjoy.TJWebView;
import com.tapjoy.Tapjoy;
import com.tapjoy.mraid.view.ActionHandler;
import com.tapjoy.mraid.view.Browser;
import com.tapjoy.mraid.view.MraidView;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ce extends bg {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f394 = 6;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f396 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f398 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f397 = {'T', 'J', 'A', 'd', 'U', 'n', 'i', 't', 'c', 'v', 'y', 'o', 'm', '.', 'a', 'p', 'j', 'C', 'e', 'P', 'l', 'D', 'B', 'r', 'w', 's', 'M', 'V', 'W', 'b', 'L', 'u', 'S', 'g', 'X', 'Y'};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int[] f395 = {-1832991700, -1271061845, -1256523278, -800769962, 2144407180, 1758547183, -17435220, -876523492, 833547339, -54632056, -545200866, -1000302033, 590793179, -1817785845, 927544906, -1422408457, -1403340660, 874454846};

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static String m444(TJPlacementData tJPlacementData) {
        int i = f398 + 65;
        f396 = i % 128;
        int i2 = i % 2;
        String httpResponse = tJPlacementData.getHttpResponse();
        int i3 = f398 + 37;
        f396 = i3 % 128;
        if ((i3 % 2 != 0 ? 'B' : (char) 19) == 19) {
            return httpResponse;
        }
        int i4 = 75 / 0;
        return httpResponse;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ void m447(TJPlacement tJPlacement, TJPlacementVideoListener tJPlacementVideoListener) {
        int i = f396 + 23;
        f398 = i % 128;
        boolean z = i % 2 != 0;
        m460(tJPlacement, tJPlacementVideoListener);
        if (z) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ String m448(TJPlacement tJPlacement) {
        int i = f396 + 81;
        f398 = i % 128;
        int i2 = i % 2;
        String strM450 = m450(tJPlacement);
        int i3 = f398 + 47;
        f396 = i3 % 128;
        int i4 = i3 % 2;
        return strM450;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ String m451(TJPlacementData tJPlacementData) {
        int i = f398 + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
        f396 = i % 128;
        int i2 = i % 2;
        String strM458 = m458(tJPlacementData);
        int i3 = f396 + 71;
        f398 = i3 % 128;
        int i4 = i3 % 2;
        return strM458;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ TJPlacementListener m453(TJPlacement tJPlacement) {
        int i = f398 + 57;
        f396 = i % 128;
        int i2 = i % 2;
        TJPlacementListener tJPlacementListenerM445 = m445(tJPlacement);
        int i3 = f398 + 21;
        f396 = i3 % 128;
        if (i3 % 2 == 0) {
            return tJPlacementListenerM445;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ TJPlacementVideoListener m457(TJPlacement tJPlacement) {
        int i = f396 + 95;
        f398 = i % 128;
        if ((i % 2 == 0 ? '!' : 'M') != 'M') {
            m443(tJPlacement);
            throw null;
        }
        TJPlacementVideoListener tJPlacementVideoListenerM443 = m443(tJPlacement);
        int i2 = f398 + 45;
        f396 = i2 % 128;
        if ((i2 % 2 != 0 ? (char) 25 : 'D') == 'D') {
            return tJPlacementVideoListenerM443;
        }
        int i3 = 55 / 0;
        return tJPlacementVideoListenerM443;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static TJPlacementVideoListener m443(TJPlacement tJPlacement) {
        int i = f398 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
        f396 = i % 128;
        int i2 = i % 2;
        TJPlacementVideoListener videoListener = tJPlacement.getVideoListener();
        int i3 = f398 + 69;
        f396 = i3 % 128;
        if (i3 % 2 == 0) {
            return videoListener;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m446(TJPlacementData tJPlacementData) {
        int i = f398 + 15;
        f396 = i % 128;
        int i2 = i % 2;
        String placementName = tJPlacementData.getPlacementName();
        int i3 = f396 + R$styleable.AppCompatTheme_windowActionModeOverlay;
        f398 = i3 % 128;
        if ((i3 % 2 == 0 ? '0' : '5') == '5') {
            return placementName;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ String m449(TJPlacementData tJPlacementData) {
        int i = f398 + 13;
        f396 = i % 128;
        int i2 = i % 2;
        String strM444 = m444(tJPlacementData);
        int i3 = f398 + R$styleable.AppCompatTheme_windowActionModeOverlay;
        f396 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        return strM444;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ String m452(TJSplitWebView tJSplitWebView) {
        int i = f398 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
        f396 = i % 128;
        if ((i % 2 != 0 ? '/' : 'P') != '/') {
            return m459(tJSplitWebView);
        }
        m459(tJSplitWebView);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ String m455(TJPlacementData tJPlacementData) {
        int i = f398 + 71;
        f396 = i % 128;
        int i2 = i % 2;
        String strM446 = m446(tJPlacementData);
        int i3 = f396 + 81;
        f398 = i3 % 128;
        int i4 = i3 % 2;
        return strM446;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m463() {
        int i = f396 + R$styleable.AppCompatTheme_textColorSearchUrl;
        f398 = i % 128;
        if ((i % 2 == 0 ? (char) 3 : (char) 30) != 30) {
            Tapjoy.getVersion();
            throw null;
        }
        String version = Tapjoy.getVersion();
        int i2 = f398 + 67;
        f396 = i2 % 128;
        if ((i2 % 2 != 0 ? (char) 1 : '\t') != 1) {
            return version;
        }
        int i3 = 58 / 0;
        return version;
    }

    public ce(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static TJPlacementListener m445(TJPlacement tJPlacement) {
        int i = f396 + R$styleable.AppCompatTheme_windowActionBar;
        f398 = i % 128;
        if ((i % 2 == 0 ? '[' : 'N') != 'N') {
            tJPlacement.getListener();
            throw null;
        }
        TJPlacementListener listener = tJPlacement.getListener();
        int i2 = f398 + 27;
        f396 = i2 % 128;
        if (!(i2 % 2 != 0)) {
            return listener;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m454(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f397;
            char c = f394;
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

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m458(TJPlacementData tJPlacementData) {
        int i = f398 + 39;
        f396 = i % 128;
        if (!(i % 2 != 0)) {
            return tJPlacementData.getUrl();
        }
        tJPlacementData.getUrl();
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Map<String, bg.b> m461() {
        HashMap map = new HashMap();
        map.put(m456(new int[]{459920644, -1422124477, -65989670, -112633383, -1408402046, -649397006, -1038326330, -248712669}, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 16).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.ce.2
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m465(List<Object> list, ch chVar) {
                return ce.m455((TJPlacementData) list.get(0));
            }
        });
        map.put(m454((byte) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + R$styleable.AppCompatTheme_windowMinWidthMajor), "\u001e\u0015\n\u0001\u0012\u0015", TextUtils.indexOf("", "") + 6).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.ce.5
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m468(List<Object> list, ch chVar) {
                return ce.m451((TJPlacementData) list.get(0));
            }
        });
        map.put(m456(new int[]{1313902396, -103693904, 270934848, 855532280, 808278591, 418902013, 444695141, 1214535014}, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 15).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.ce.1
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m464(List<Object> list, ch chVar) {
                return ce.m449((TJPlacementData) list.get(0));
            }
        });
        map.put(m456(new int[]{843312343, 66431621, 389096977, 175060994}, Gravity.getAbsoluteGravity(0, 0) + 7).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.ce.3
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m466(List<Object> list, ch chVar) {
                return ce.m448((TJPlacement) list.get(0));
            }
        });
        map.put(m454((byte) (55 - ImageFormat.getBitsPerPixel(0)), "\u001e\u0015\u0006\u001f\u0007\u0018\u0006\u0013\u0000\u0017ª", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 11).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.ce.4
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m467(List<Object> list, ch chVar) {
                return ce.m453((TJPlacement) list.get(0));
            }
        });
        map.put(m456(new int[]{-1493386152, 1708884378, -450822548, -504246282, 403891856, 466653388, 525083607, 2032251586}, (ViewConfiguration.getScrollBarSize() >> 8) + 16).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.ce.9
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m471(List<Object> list, ch chVar) {
                return ce.m457((TJPlacement) list.get(0));
            }
        });
        map.put(m456(new int[]{-1416007910, 396799033, -450822548, -504246282, 403891856, 466653388, 525083607, 2032251586}, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 16).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.ce.8
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m470(List<Object> list, ch chVar) {
                ce.m447((TJPlacement) list.get(0), (TJPlacementVideoListener) list.get(1));
                return null;
            }
        });
        map.put(m454((byte) ((ViewConfiguration.getTouchSlop() >> 8) + 53), "\u001e\u0015\u0006\u001f\r\u001a\n\u0001\u0012\u0015", 10 - KeyEvent.getDeadChar(0, 0)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.ce.6
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m469(List<Object> list, ch chVar) {
                return ce.m452((TJSplitWebView) list.get(0));
            }
        });
        int i = f396 + 49;
        f398 = i % 128;
        int i2 = i % 2;
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:122:0x040c */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m462(String str) {
        byte b = 8;
        switch (str.hashCode()) {
            case -1983375197:
                if (!(str.equals(m456(new int[]{1895640907, 1582639687, -932488073, -1580176607, 653126546, 369043319, -768176564, 1843854737}, 15 - TextUtils.getTrimmedLength("")).intern()))) {
                    b = -1;
                } else {
                    b = 22;
                }
                break;
            case -1687314074:
                if (!str.equals(m454((byte) (22 - View.resolveSize(0, 0)), "\t\u0006\r\u000e\b\r\u0010\u0011\u0006\u000b\u000e\r\u0014\u0011\t\u0000\u000f\u0007\f\u0018\u0019\f\u0017\u0012\u0006\u001d\u0018\u0013\u0088", 29 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern())) {
                    b = -1;
                }
                break;
            case -1640254126:
                if (!str.equals(m454((byte) (Gravity.getAbsoluteGravity(0, 0) + 90), "\u0001\u0002\u0017\u0011\u0001\u000b\u0017\u0000\b\u0001\t\b\u0007\n\u0007\bÓ", 17 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern())) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case -1628534628:
                if (!str.equals(m454((byte) (86 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), "\u001d\u0014\f\b\t!\f\u0018Í", 9 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern())) {
                    b = -1;
                } else {
                    b = 9;
                }
                break;
            case -1429063965:
                if (!(!str.equals(m454((byte) ((-16777201) - Color.rgb(0, 0, 0)), "\u0001\u0002\u0014\u0015\u0014\u000e\u0018\u0012\u0017\u0000\u0006\u001f\u0007\u0018\u0006\u0013\u0000\u0017\u0081", Process.getGidForName("") + 20).intern()))) {
                    b = 14;
                } else {
                    b = -1;
                }
                break;
            case -1414965228:
                if (!str.equals(m456(new int[]{-1145763308, 876688666, 2065241937, 1577075139, -153001796, -2102641413, -851377980, -1154928948}, ExpandableListView.getPackedPositionChild(0L) + 14).intern())) {
                    b = -1;
                } else {
                    int i = f396 + R$styleable.AppCompatTheme_windowActionBar;
                    f398 = i % 128;
                    int i2 = i % 2;
                    b = 5;
                }
                break;
            case -1147119309:
                if ((str.equals(m456(new int[]{-834335329, -1089798845, -2019559079, -839492386, -371749877, -1859473911, -309647495, -1832154683, 51977901, -567790860}, 20 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern()) ? '\n' : (char) 26) == 26) {
                    b = -1;
                } else {
                    int i3 = f396 + 25;
                    f398 = i3 % 128;
                    b = i3 % 2 != 0 ? (byte) 12 : (byte) 59;
                }
                break;
            case -872754855:
                if (!str.equals(m454((byte) (TextUtils.lastIndexOf("", '0', 0) + 13), "\u0001\u0002\u0014\u0015\u0014\u000e\u0018\u0012\u0017\u0000\t\u0013\r\bm", 15 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern())) {
                    b = -1;
                } else {
                    int i4 = f398 + 1;
                    f396 = i4 % 128;
                    int i5 = i4 % 2;
                    b = 4;
                }
                break;
            case -721136035:
                if ((str.equals(m454((byte) (121 - TextUtils.getOffsetBefore("", 0)), "\u0001\u0002\u0003\u0004\u0005\u0000\u0007\b", View.getDefaultSize(0, 0) + 8).intern()) ? 'b' : '\\') == '\\') {
                    b = -1;
                } else {
                    b = 13;
                }
                break;
            case -668579974:
                if (!(!str.equals(m456(new int[]{-834335329, -1089798845, -2019559079, -839492386, -921257082, 2140605159, 1492209953, -724820048, 1958793513, 1872976583, -493158211, 512040753, 556220718, 732874937, -1640319747, 1483958152}, 31 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern()))) {
                    int i6 = f398 + 35;
                    f396 = i6 % 128;
                    b = i6 % 2 == 0 ? (byte) 10 : (byte) 112;
                } else {
                    b = -1;
                }
                break;
            case -593336436:
                if (!str.equals(m454((byte) (122 - View.MeasureSpec.makeMeasureSpec(0, 0)), "\u0001\u0002\u0000\u001a\u0011\u0014\u0005\u000f#\u0013\u0012\u0013\u0002\u000b\u0006\"\u0007\u0018\u0006\u0013\u0000\u0017ì", 23 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern())) {
                    b = -1;
                } else {
                    b = 23;
                }
                break;
            case -217417742:
                if ((str.equals(m456(new int[]{-834335329, -1089798845, -2019559079, -839492386, -921257082, 2140605159, 1492209953, -724820048, 1958793513, 1872976583, -1476526266, 1522578057, -932488073, -1580176607, 85069739, 659308111, 1278469132, 1054418309}, ExpandableListView.getPackedPositionChild(0L) + 36).intern()) ? 'X' : 'Q') == 'X') {
                    b = 6;
                    int i7 = f396 + 79;
                    f398 = i7 % 128;
                    int i8 = i7 % 2;
                } else {
                    b = -1;
                }
                break;
            case 178410181:
                if (!str.equals(m456(new int[]{-834335329, -1089798845, -2019559079, -839492386, -371749877, -1859473911, 441590976, 1108781690, 513846871, -1206218122, -1261786698, -265166030, -620364763, 522463323}, 24 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern())) {
                    b = -1;
                } else {
                    b = 25;
                }
                break;
            case 206635148:
                if (!str.equals(m454((byte) (102 - (ViewConfiguration.getEdgeSlop() >> 16)), "\u0001\u0002\u0003\u0004\u0005\u0000\u0007\b\b\u000e\b\u0007\n\u0007\b\u000b", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 16).intern())) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case 268330895:
                if (!str.equals(m456(new int[]{-1539503622, 693361464, -837785870, -501562700, 1508187754, 292546442, -459505395, 1911132708}, 16 - TextUtils.getOffsetBefore("", 0)).intern())) {
                    b = -1;
                } else {
                    int i9 = f398 + 37;
                    f396 = i9 % 128;
                    b = i9 % 2 == 0 ? (byte) 19 : (byte) 72;
                }
                break;
            case 327820672:
                if (!str.equals(m456(new int[]{-1723430081, -235208914, -193177009, -496832962, 1938445209, 1065630825, -450822548, -504246282, 403891856, 466653388, 525083607, 2032251586}, 23 - TextUtils.lastIndexOf("", '0', 0, 0)).intern())) {
                    b = -1;
                } else {
                    int i10 = f398 + R$styleable.AppCompatTheme_windowMinWidthMinor;
                    f396 = i10 % 128;
                    b = i10 % 2 == 0 ? (byte) 18 : (byte) 65;
                }
                break;
            case 705136807:
                if (!str.equals(m454((byte) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + R$styleable.AppCompatTheme_toolbarStyle), "\u0001\u0002\r#ää\u0017\u0000\t\u000b", 10 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern())) {
                    b = -1;
                } else {
                    b = 20;
                }
                break;
            case 741045788:
                if (!str.equals(m454((byte) (View.resolveSize(0, 0) + 58), "\t\u0006\r\u000e\b\r\u0010\u0011\u0006\u000b\f\u0001\u0002\u0003\u0004\u0005\u0000\u000b\b\u0001\t\b\u0007\n\u0007\b³", 26 - ImageFormat.getBitsPerPixel(0)).intern())) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case 832039888:
                if ((str.equals(m454((byte) (50 - (ViewConfiguration.getEdgeSlop() >> 16)), "\u0001\u0002\u0003\u0004\u0005\u0000\u0007\b\u0018\u0016\u0018\u001c\f\u0018\u001e\u0000\u0007\u0018\u0006\u0013\u0000\u0017¤", ExpandableListView.getPackedPositionChild(0L) + 24).intern()) ? (char) 24 : '\'') == 24) {
                    b = 16;
                } else {
                    b = -1;
                }
                break;
            case 906946425:
                if (!str.equals(m456(new int[]{118132382, -596835296, -500272232, 316079474, 1717748346, 2103311115, 1798478896, 1935420994}, '?' - AndroidCharacter.getMirror('0')).intern())) {
                    b = -1;
                } else {
                    int i11 = f398 + 89;
                    f396 = i11 % 128;
                    int i12 = i11 % 2;
                    b = 15;
                }
                break;
            case 1317517621:
                if (!str.equals(m454((byte) (38 - (Process.myTid() >> 22)), "\u0001\u0002!\u000e\u0012\b\n\u0019\u0017\u0018\u0018\t\u0018\u001e", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 14).intern())) {
                    b = -1;
                } else {
                    b = 24;
                }
                break;
            case 1504750787:
                if (!str.equals(m454((byte) (98 - ExpandableListView.getPackedPositionChild(0L)), "\u0001\u0002\u0018\u0016\u0018\u001c\f\u0018Ú", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 9).intern())) {
                    b = -1;
                } else {
                    b = 11;
                }
                break;
            case 1519750415:
                if (!str.equals(m456(new int[]{-1723430081, -235208914, -193177009, -496832962, 968247477, -1687914238}, 11 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern())) {
                    b = -1;
                } else {
                    b = 21;
                }
                break;
            case 1815593736:
                if (!str.equals(m454((byte) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 70), "\u0017\u0012\u0006\u001d\u0018\u0013¸", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 7).intern())) {
                    b = -1;
                } else {
                    int i13 = f398 + 3;
                    f396 = i13 % 128;
                    int i14 = i13 % 2;
                    b = 7;
                }
                break;
            case 1891461874:
                if (!str.equals(m454((byte) (29 - TextUtils.getTrimmedLength("")), "\u0001\u0002\u0003\u0004\u0005\u0000\u0007\b\u0018\t\u0000\u0015\u0006#\u0007\u0018\u0006\u0013\u0000\u0017\u008f", 21 - View.resolveSize(0, 0)).intern())) {
                    b = -1;
                } else {
                    b = 17;
                }
                break;
            case 2041573826:
                if (!str.equals(m454((byte) (30 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), "\t\u0006\r\u000e\b\r\u0010\u0011\u0006\u000b\f\u0001\u0005\r\u0011\u000b\u0006\u0013\u0001\u000b\b\u000e\b\u0007\n\u0007\b\u000b", 28 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 1:
                return TJAdUnitActivity.class;
            case 2:
            case 3:
                return TJContentActivity.class;
            case 4:
                return TJPlacementData.class;
            case 5:
            case 6:
                return ActionHandler.class;
            case 7:
            case 8:
                return Browser.class;
            case 9:
            case 10:
                return MraidView.class;
            case 11:
            case 12:
                return TJWebView.class;
            case 13:
                return TJAdUnit.class;
            case 14:
                return TJPlacementListener.class;
            case 15:
                return TJVideoListener.class;
            case 16:
                return TJAdUnit.TJAdUnitWebViewListener.class;
            case 17:
                int i15 = f398 + 69;
                f396 = i15 % 128;
                int i16 = i15 % 2;
                return TJAdUnit.TJAdUnitVideoListener.class;
            case 18:
                return TJPlacementVideoListener.class;
            case 19:
                return TJAdUnitJSBridge.class;
            case 20:
                return TJCurrency.class;
            case 21:
                return TJPlacement.class;
            case 22:
                return TJActionRequest.class;
            case 23:
                return TJAwardCurrencyListener.class;
            case 24:
            case 25:
                return TJSplitWebView.class;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m460(TJPlacement tJPlacement, TJPlacementVideoListener tJPlacementVideoListener) {
        int i = f398 + 5;
        f396 = i % 128;
        char c = i % 2 != 0 ? 'L' : 'b';
        tJPlacement.setVideoListener(tJPlacementVideoListener);
        if (c != 'b') {
            throw null;
        }
        int i2 = f398 + 31;
        f396 = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m459(TJSplitWebView tJSplitWebView) {
        int i = f396 + 27;
        f398 = i % 128;
        if ((i % 2 == 0 ? '9' : (char) 4) != '9') {
            return tJSplitWebView.getLastUrl();
        }
        tJSplitWebView.getLastUrl();
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m456(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f395.clone();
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
    private static String m450(TJPlacement tJPlacement) {
        int i = f396 + 69;
        f398 = i % 128;
        if (i % 2 != 0) {
            return tJPlacement.getName();
        }
        tJPlacement.getName();
        throw null;
    }
}
