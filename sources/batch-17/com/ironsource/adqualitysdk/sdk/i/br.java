package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.inmobi.ads.AdContainer;
import com.inmobi.ads.AdUnit;
import com.inmobi.ads.InMobiAdRequest;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.NativeRecyclerViewAdapter;
import com.inmobi.ads.NativeVideoView;
import com.inmobi.ads.ViewableAd;
import com.inmobi.ads.listeners.BannerAdEventListener;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import com.inmobi.ads.listeners.NativeAdEventListener;
import com.inmobi.ads.listeners.VideoEventListener;
import com.inmobi.rendering.InMobiAdActivity;
import com.inmobi.sdk.InMobiSdk;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class br extends bg {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f29 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f30 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f31 = 61984;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f32 = 46699;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f33 = 31030;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f34 = 31721;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int[] f35 = {-879577190, -882164830, 1604227397, 995209873, 1725259638, -1017652698, 600555090, -1030020438, 1506254083, 1783816694, 1151367658, -1942719544, -748128709, 1519642252, 1312400548, 1938529242, 153260111, -1988002435};

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static Enum m68(String str) {
        byte b = -1;
        int iHashCode = str.hashCode();
        if (iHashCode != -2102692847) {
            if (iHashCode == -1357644918) {
                if ((str.equals(m73("빈뾜㹝\uecdb\uf764\ua7e5맳幐陼뎞ｃଥਉꆮ\ue784\ue2df빎\ue8df崚봐뤦곯", 22 - View.getDefaultSize(0, 0)).intern()) ? '6' : (char) 11) != 11) {
                    b = 1;
                }
            } else if (iHashCode == 235669401) {
                if (str.equals(m73("빈뾜㹝\uecdb\uf764\ua7e5맳幐陼뎞ｃଥਉꆮ\ue784\ue2df韃\ue275ˬ䡀ꇍ月颦蜆", 24 - View.MeasureSpec.getSize(0)).intern())) {
                    int i = f29 + 53;
                    f30 = i % 128;
                    int i2 = i % 2;
                    b = 0;
                }
            }
        } else if (str.equals(m75(new int[]{1797433126, -1114109642, 523570435, 1915880606, 711027446, 1162499658, 403964555, 392865803, -2040021889, 1733547599, 1519158691, -1900472330}, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 25).intern())) {
            b = 2;
        }
        if (b == 0) {
            return AdUnit.AdCreativeType.AD_CREATIVE_TYPE_UNSUPPORTED_OR_UNKNOWN;
        }
        if (b != 1) {
            if (b != 2) {
                return null;
            }
            return AdUnit.AdCreativeType.AD_CREATIVE_TYPE_DISPLAY;
        }
        AdUnit.AdCreativeType adCreativeType = AdUnit.AdCreativeType.AD_CREATIVE_TYPE_VIDEO;
        int i3 = f30 + 13;
        f29 = i3 % 128;
        if (i3 % 2 == 0) {
            return adCreativeType;
        }
        int i4 = 55 / 0;
        return adCreativeType;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0094 */
    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static Enum m72(String str) {
        byte b = -1;
        int iHashCode = str.hashCode();
        if (iHashCode == 556003820) {
            if ((str.equals(m75(new int[]{1577608695, -1835496182, -1137200615, -1133653985, 986085315, -1438685041, -1706879443, 944468558, -1667072425, -731932801, 1821196440, -1932097693}, 23 - View.MeasureSpec.getMode(0)).intern()) ? '+' : '\b') != '\b') {
                b = 0;
            }
        } else if (iHashCode == 556062505) {
            if ((str.equals(m75(new int[]{1577608695, -1835496182, -1137200615, -1133653985, 986085315, -1438685041, -1706879443, 944468558, -2130451404, -1001732823, -138042545, -14831812}, 22 - TextUtils.lastIndexOf("", '0', 0)).intern()) ? (char) 3 : ')') == 3) {
                int i = f30 + 37;
                f29 = i % 128;
                if (i % 2 != 0) {
                    b = 0;
                } else {
                    b = 1;
                }
            }
        } else if (iHashCode == 1382961856) {
            if ((str.equals(m75(new int[]{1577608695, -1835496182, -1137200615, -1133653985, 986085315, -1438685041, 1839803936, 894700136, -1949102803, 1265404475, 960598883, -914825055}, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 22).intern()) ? '\'' : '7') != '7') {
                b = 2;
            }
        }
        if (b == 0) {
            return AdUnit.AdMarkupType.AD_MARKUP_TYPE_INM_HTML;
        }
        if (b == 1) {
            return AdUnit.AdMarkupType.AD_MARKUP_TYPE_INM_JSON;
        }
        if (b == 2) {
            return AdUnit.AdMarkupType.AD_MARKUP_TYPE_UNKNOWN;
        }
        int i2 = f29 + 81;
        f30 = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ Object m77(AdContainer adContainer) {
        int i = f30 + 69;
        f29 = i % 128;
        if (!(i % 2 != 0)) {
            return m74(adContainer);
        }
        m74(adContainer);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x023b */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m79(String str) {
        int i = f29 + 25;
        f30 = i % 128;
        byte b = 2;
        if ((i % 2 == 0 ? '[' : 'K') != 'K') {
            str.hashCode();
            throw null;
        }
        switch (str.hashCode()) {
            case -2044438337:
                b = !str.equals(m73("\ue2f7訨윴䇩ᳶᫎ∽\udab0\ue30e㘓뒠ﮨ\ue4fd\ua4cc꿓註\ue727䣀癸䨩", 19 - ExpandableListView.getPackedPositionGroup(0L)).intern()) ? (byte) -1 : (byte) 7;
                break;
            case -1769689844:
                b = !str.equals(m75(new int[]{2124112703, 1179214698, -1852376542, 1778487121, -1832946988, 1260471895}, 9 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern()) ? (byte) -1 : (byte) 12;
                break;
            case -1716191362:
                b = !str.equals(m75(new int[]{-2136139609, -1373521654, 1033830119, -486120907, -198826673, -1345232758}, TextUtils.getOffsetBefore("", 0) + 11).intern()) ? (byte) -1 : (byte) 6;
                break;
            case -1405271692:
                if (!str.equals(m75(new int[]{-378588462, -1360349884, -1354357686, -2066276990, -1487222396, 833703350, -1062392303, 36453993, -509287195, -1927575254, -138218153, -671225248, -483875375, -1842205950}, 25 - Color.green(0)).intern())) {
                    b = -1;
                } else {
                    int i2 = f29 + 103;
                    f30 = i2 % 128;
                    b = (i2 % 2 == 0 ? '9' : (char) 7) == '9' ? (byte) 103 : (byte) 16;
                }
                break;
            case -1401317165:
                b = !str.equals(m73("멂ᄋ\ua7e1\ue4ba깊駞㓭\ue962ɿ諒宲逢떁ㄘ٩∉ᳶᫎ", 17 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern()) ? (byte) -1 : (byte) 20;
                break;
            case -1304544044:
                if (!str.equals(m75(new int[]{-378588462, -1360349884, -1985638432, -1643839544, 1171244331, -1280013788, -2139587480, -2031791793, -416741179, -1884826754, -483875375, -1842205950}, (-16777195) - Color.rgb(0, 0, 0)).intern())) {
                    b = -1;
                } else {
                    int i3 = f29 + 43;
                    f30 = i3 % 128;
                    b = i3 % 2 != 0 ? (byte) 19 : (byte) 72;
                }
                break;
            case -1062227179:
                if (!str.equals(m75(new int[]{-391925456, 673701452, 689481872, 1708802250, 1241670671, 70507637, 639298609, 2113889968, -1923115505, 1496610552, -505993376, 921485426, -962558371, 1456575494, 687134739, -1968224970, 1334210492, -420955023, -326964265, 401511982}, 36 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern())) {
                    b = -1;
                } else {
                    int i4 = f29 + 103;
                    f30 = i4 % 128;
                    if (i4 % 2 != 0) {
                        b = 1;
                    } else {
                        b = 0;
                    }
                }
                break;
            case -808014786:
                b = (str.equals(m73("濚䥭\ue4e2猧䙼袠夓閴\ue2f7訨䍷덊씎ᆨ锖\uf518", 16 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern()) ? '\\' : '\b') == '\\' ? (byte) 13 : (byte) -1;
                break;
            case -595852006:
                b = !str.equals(m75(new int[]{2124112703, 1179214698, -488533191, 1799397526, 181899115, -1041419219}, 12 - View.resolveSize(0, 0)).intern()) ? (byte) -1 : (byte) 10;
                break;
            case -560158238:
                if (!str.equals(m73("濚䥭\ue4e2猧䙼袠夓閴㍆㎩\udadc곹\uebbc\ueb3b腖ꈤ昊꾬", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 17).intern())) {
                    b = -1;
                }
                break;
            case -541364416:
                if (!str.equals(m73("濚䥭\ue4e2猧䙼袠夓閴㍆㎩\udadc곹\uebbc\ueb3b腖ꈤ", 16 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern())) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case -235933147:
                b = (str.equals(m75(new int[]{-398937052, -1623649208, -1990307001, -112687820, -98826422, -24827573}, TextUtils.getOffsetAfter("", 0) + 12).intern()) ? ']' : 'E') == ']' ? (byte) 5 : (byte) -1;
                break;
            case -204096109:
                b = !(str.equals(m75(new int[]{-391925456, 673701452, 689481872, 1708802250, 1222083231, -1948843300, 987164652, 2081438622, 639298609, 2113889968, -1923115505, 1496610552, -505993376, 921485426, -962558371, 1456575494, 687134739, -1968224970, 1334210492, -420955023, -326964265, 401511982}, 41 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern())) ? (byte) -1 : (byte) 3;
                break;
            case -93733047:
                b = (str.equals(m73("䒈쉭\udadc곹㓭\ue962멂ᄋ\ua7e1\ue4ba㛏ﲷ\ue727䣀듟ঞ", View.resolveSize(0, 0) + 15).intern()) ? 'W' : '<') == 'W' ? (byte) 4 : (byte) -1;
                break;
            case -32161126:
                if (!str.equals(m73("濚䥭\ue4e2猧䙼袠濚䥭䂬ꂁ♭鷮\udadc곹\udadc곹藆ၑ", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 17).intern())) {
                    b = -1;
                } else {
                    int i5 = f30 + 15;
                    f29 = i5 % 128;
                    b = i5 % 2 != 0 ? (byte) 26 : (byte) 11;
                }
                break;
            case 99044255:
                if (!str.equals(m75(new int[]{31414016, -1334975134, -740468090, 478851676, -905807584, -995308993, 349060477, -1020702958}, 13 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern())) {
                    b = -1;
                } else {
                    int i6 = f29 + 7;
                    f30 = i6 % 128;
                    int i7 = i6 % 2;
                    b = 8;
                }
                break;
            case 515339810:
                b = !str.equals(m73("멂ᄋකṇ狘쭲咬⒃夓閴", (ViewConfiguration.getFadingEdgeLength() >> 16) + 10).intern()) ? (byte) -1 : (byte) 14;
                break;
            case 957243679:
                b = !str.equals(m73("\uf114匘弰頷ᳶᫎ夓閴\u20ce遟٩∉쐹ප躀妽䂬ꂁ臎ҝ禍鮝", 22 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern()) ? (byte) -1 : (byte) 18;
                break;
            case 1228411167:
                b = !str.equals(m73("濚䥭䂬ꂁ♭鷮\udadc곹\udadc곹藆ၑ夓閴\u20ce遟٩∉쐹ප躀妽䂬ꂁ臎ҝ禍鮝", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 26).intern()) ? (byte) -1 : (byte) 17;
                break;
            case 1955888231:
                if (!str.equals(m75(new int[]{285880089, -1070842873, -1588675934, -1160200107}, 6 - Color.alpha(0)).intern())) {
                    b = -1;
                } else {
                    int i8 = f29 + 59;
                    f30 = i8 % 128;
                    b = i8 % 2 != 0 ? (byte) 15 : (byte) 68;
                }
                break;
            case 2035398868:
                if (!str.equals(m75(new int[]{1171244331, -1280013788, -905807584, -995308993, 349060477, -1020702958}, Color.green(0) + 9).intern())) {
                    b = -1;
                } else {
                    int i9 = f29 + 105;
                    f30 = i9 % 128;
                    int i10 = i9 % 2;
                    b = 9;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 1:
                return InMobiAdActivity.class;
            case 2:
            case 3:
                return com.inmobi.ads.rendering.InMobiAdActivity.class;
            case 4:
                return NativeVideoView.class;
            case 5:
                return AdUnit.AdMarkupType.class;
            case 6:
                return AdContainer.class;
            case 7:
                return AdContainer.RenderingProperties.class;
            case 8:
                return AdContainer.RenderingProperties.PlacementType.class;
            case 9:
                return AdContainer.EventType.class;
            case 10:
                return InMobiBanner.class;
            case 11:
                return InMobiInterstitial.class;
            case 12:
                return InMobiSdk.class;
            case 13:
                return InMobiAdRequest.class;
            case 14:
                return ViewableAd.class;
            case 15:
                return AdUnit.class;
            case 16:
                return NativeRecyclerViewAdapter.class;
            case 17:
                return InterstitialAdEventListener.class;
            case 18:
                return BannerAdEventListener.class;
            case 19:
                return NativeAdEventListener.class;
            case 20:
                return VideoEventListener.class;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static /* synthetic */ Enum m69(String str) {
        int i = f29 + 25;
        f30 = i % 128;
        int i2 = i % 2;
        Enum enumM68 = m68(str);
        int i3 = f29 + 49;
        f30 = i3 % 128;
        int i4 = i3 % 2;
        return enumM68;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static /* synthetic */ Enum m70(String str) {
        int i = f29 + 23;
        f30 = i % 128;
        if ((i % 2 == 0 ? '8' : '<') != '<') {
            m72(str);
            throw null;
        }
        Enum enumM72 = m72(str);
        int i2 = f30 + 13;
        f29 = i2 % 128;
        if ((i2 % 2 != 0 ? 'B' : '!') != 'B') {
            return enumM72;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static Enum m71(String str) {
        int i = f30 + 3;
        f29 = i % 128;
        if ((i % 2 != 0) == true) {
            str.hashCode();
            throw null;
        }
        int iHashCode = str.hashCode();
        ?? r5 = -1;
        r5 = -1;
        r5 = -1;
        if (iHashCode == -1097819034) {
            if (!(str.equals(m73("㗑ᨢ㥦\ue28a㻧幃\ue293᠙⥒嚔ਉꆮ\ue784\ue2df癕㻦\ue9a8焖斟顧\uf834ﲒ豚ቫ\u20fcᓇ", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 25).intern()) ? false : true)) {
                r5 = 1;
            }
        } else if (iHashCode == 1554700484 && str.equals(m73("㗑ᨢ㥦\ue28a㻧幃\ue293᠙⥒嚔ਉꆮ\ue784\ue2df鎦뽃뉗盨북მ䴒횱", 21 - KeyEvent.normalizeMetaState(0)).intern())) {
            int i2 = f29;
            int i3 = i2 + 61;
            f30 = i3 % 128;
            boolean z = i3 % 2 == 0;
            int i4 = i2 + 125;
            f30 = i4 % 128;
            int i5 = i4 % 2;
            r5 = z;
        }
        if (r5 == 0) {
            return AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE;
        }
        if (r5 != 1) {
            return null;
        }
        return AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m73(String str, int i) {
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
                        char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f32)) ^ ((c2 >>> 5) + f33)));
                        cArr3[1] = c3;
                        cArr3[0] = (char) (c2 - (((c3 >>> 5) + f31) ^ ((c3 + i3) ^ ((c3 << 4) + f34))));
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

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ Enum m76(String str) {
        int i = f30 + 119;
        f29 = i % 128;
        int i2 = i % 2;
        Enum enumM71 = m71(str);
        int i3 = f30 + 43;
        f29 = i3 % 128;
        if (i3 % 2 == 0) {
            return enumM71;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Map<String, bg.b> m78() {
        HashMap map = new HashMap();
        map.put(m73("㟒Yᣆ䔍\uef43\u1976쇚⺌럃汗ɿ諒攂沅\ue4fd\ua4cc\uaaf9ྵ効㐞", 20 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.br.4
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m83(List<Object> list, ch chVar) {
                return br.m76((String) list.get(0));
            }
        });
        map.put(m75(new int[]{-1325583658, -356988830, 456162400, 409521407, -1318122063, -185687930, -526888383, 567067927, -537793297, 882054680}, TextUtils.lastIndexOf("", '0', 0, 0) + 20).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.br.3
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m82(List<Object> list, ch chVar) {
                return br.m70((String) list.get(0));
            }
        });
        map.put(m73("㟒Yᖓ\udf8f\uf7d2睴ﺥ⚕㳒精鎓엙", (ViewConfiguration.getJumpTapTimeout() >> 16) + 12).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.br.1
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m81(List<Object> list, ch chVar) {
                return br.m77((AdContainer) list.get(0));
            }
        });
        map.put(m75(new int[]{-1325583658, -356988830, 26855587, 1481536955, -737267053, 2134533507, -1585324329, -1952181786, 349060477, -1020702958}, (ViewConfiguration.getJumpTapTimeout() >> 16) + 17).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.br.5
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m84(List<Object> list, ch chVar) {
                return br.m69((String) list.get(0));
            }
        });
        int i = f30 + 73;
        f29 = i % 128;
        if (i % 2 == 0) {
            return map;
        }
        int i2 = 90 / 0;
        return map;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m80() {
        int i = f29 + 83;
        f30 = i % 128;
        if (!(i % 2 == 0)) {
            return InMobiSdk.getVersion();
        }
        InMobiSdk.getVersion();
        throw null;
    }

    public br(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static Object m74(AdContainer adContainer) {
        int i = f29 + 45;
        f30 = i % 128;
        char c = i % 2 == 0 ? '\f' : (char) 17;
        Object dataModel = adContainer.getDataModel();
        if (c == '\f') {
            int i2 = 84 / 0;
        }
        int i3 = f30 + 93;
        f29 = i3 % 128;
        if ((i3 % 2 != 0 ? '/' : ']') == ']') {
            return dataModel;
        }
        int i4 = 23 / 0;
        return dataModel;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m75(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f35.clone();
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
}
