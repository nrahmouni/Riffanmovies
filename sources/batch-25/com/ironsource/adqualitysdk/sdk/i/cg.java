package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import com.qq.e.ads.ADActivity;
import com.qq.e.ads.DialogActivity;
import com.qq.e.ads.LandscapeADActivity;
import com.qq.e.ads.LiteAbstractAD;
import com.qq.e.ads.PortraitADActivity;
import com.qq.e.ads.RewardvideoLandscapeADActivity;
import com.qq.e.ads.RewardvideoPortraitADActivity;
import com.qq.e.ads.banner2.UnifiedBannerADListener;
import com.qq.e.ads.banner2.UnifiedBannerView;
import com.qq.e.ads.interstitial2.UnifiedInterstitialAD;
import com.qq.e.ads.interstitial2.UnifiedInterstitialADListener;
import com.qq.e.ads.rewardvideo.RewardVideoAD;
import com.qq.e.ads.rewardvideo.RewardVideoADListener;
import com.qq.e.comm.adevent.ADEvent;
import com.qq.e.comm.adevent.ADListener;
import com.qq.e.comm.constants.LoadAdParams;
import com.qq.e.comm.managers.GDTAdSdk;
import com.qq.e.comm.managers.IGDTAdManager;
import com.qq.e.comm.managers.status.APPStatus;
import com.qq.e.comm.managers.status.SDKStatus;
import com.qq.e.comm.pi.ACTD;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class cg extends bg {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f407 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f408 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean f409 = true;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static boolean f411 = true;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f413 = 108;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f412 = {179, 176, 192, 173, 208, 191, 215, 207, 219, 217, 154, 221, 209, 205, 223, 224, 213, 226, 229, 184, 218, 220, 190, 227, 222, 188, 193, 210, 181, 216, 194, 174, 225, 211, 185, 177, 228};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f410 = -1208578363341381770L;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ Map m474(LiteAbstractAD liteAbstractAD) {
        int i = f407 + 73;
        f408 = i % 128;
        int i2 = i % 2;
        Map<String, Object> mapM483 = m483(liteAbstractAD);
        int i3 = f407 + 45;
        f408 = i3 % 128;
        if ((i3 % 2 != 0 ? 'T' : 'A') == 'A') {
            return mapM483;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ int m476(RewardVideoAD rewardVideoAD) {
        int i = f408 + 23;
        f407 = i % 128;
        int i2 = i % 2;
        int iM479 = m479(rewardVideoAD);
        int i3 = f407 + 95;
        f408 = i3 % 128;
        if ((i3 % 2 != 0 ? '8' : '+') != '8') {
            return iM479;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ Map m484(UnifiedInterstitialAD unifiedInterstitialAD) {
        int i = f408 + 11;
        f407 = i % 128;
        int i2 = i % 2;
        Map mapM478 = m478(unifiedInterstitialAD);
        int i3 = f407 + 87;
        f408 = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 17 : (char) 6) != 17) {
            return mapM478;
        }
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:111:0x034f */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m487(String str) {
        byte b = 0;
        switch (str.hashCode()) {
            case -1950656211:
                if (!(str.equals(m481(null, null, 127 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), "\u0093\u0090\u0091\u0092\u0091\u0090\u0088\u0084\u0082\u0084\u008d\u0096\u008e\u0088\u008f\u0085\u0095\u008e\u0094").intern()) ? false : true)) {
                    b = 5;
                } else {
                    b = -1;
                }
                break;
            case -1537668511:
                if (!str.equals(m477("弣㜵轅林ﾫ埲⸜蘄Ṱ\uf697仑⛫봙ᕋ\ued69䖡\uddcf뗪ర\ue460粶", 26668 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern())) {
                    b = -1;
                } else {
                    b = 13;
                }
                break;
            case -1192770783:
                if ((str.equals(m481(null, null, (KeyEvent.getMaxKeyCode() >> 16) + 127, "\u0093\u0090\u0091\u0092\u0091\u0090\u0088\u0084\u0082\u0084\u008d\u0096\u008e\u0088\u008f\u0085\u0095\u008e\u0094\u0089\u008d\u0085\u0091\u0092\u0085\u0099\u008e\u0098\u008d\u0097").intern()) ? 'O' : '\"') == '\"') {
                    b = -1;
                } else {
                    b = 9;
                }
                break;
            case -1125491209:
                if ((str.equals(m481(null, null, 127 - Color.alpha(0), "\u0099\u008d\u0095\u008d\u0090\u008f\u0091\u0094\u0082\u0084").intern()) ? 'K' : '9') == '9') {
                    b = -1;
                } else {
                    b = 25;
                }
                break;
            case -1040623465:
                if (!str.equals(m477("弲럾軕\ue5b9ﲝ퍴⩱Ĳ᠊烶䟊庴떎豢", (ViewConfiguration.getTouchSlop() >> 8) + 59617).intern())) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case -839956733:
                if (!str.equals(m477("弣齵\udfc5ṗ庫鴲\udd9c᷏屿鳍\udb5aᮼ娘骩\udae9ᥰ姑", 49261 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern())) {
                    b = -1;
                } else {
                    b = 18;
                }
                break;
            case -570955421:
                if (!str.equals(m477("弤\ue0ce₻悀ꁰ\ue043\u200e怔ꇺ\ue1d6↻慈ꅮ\ue103℉拶ꋒ\ue2be⊒扴ꉀ", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 49117).intern())) {
                    b = -1;
                } else {
                    b = 16;
                }
                break;
            case -427681737:
                if (!str.equals(m477("強ꍽꞭ꯭긯늓뛘", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 64591).intern())) {
                    b = -1;
                } else {
                    b = 20;
                }
                break;
            case -358530385:
                if (!str.equals(m477("强쩒疁\ue0f3ਛ땥⃤䨚\uf55c悴诵㔼", 38218 - ImageFormat.getBitsPerPixel(0)).intern())) {
                    b = -1;
                } else {
                    b = 17;
                }
                break;
            case -311779863:
                if (!str.equals(m481(null, null, ExpandableListView.getPackedPositionType(0L) + 127, "\u0093\u0090\u0091\u0092\u0091\u0090\u0088\u0084\u0082\u0084\u008d\u0096\u008e\u0088\u008f\u0085\u0095\u008e\u0094\u0089\u008d\u0085\u0091\u0092\u0085\u0099\u008e\u0098\u008d\u0097\u008b\u008f\u0085\u008e\u008b\u008d\u008b\u008c\u008c\u008b\u008a\u0089\u0088").intern())) {
                    b = -1;
                } else {
                    b = 10;
                }
                break;
            case -301299368:
                if (!str.equals(m477("強གྷ\uffd8까ề촷붵氏\udc9b賽筝⯉驛䪻㤬\ue98c堔", (ViewConfiguration.getTapTimeout() >> 16) + 20593).intern())) {
                    b = -1;
                } else {
                    int i = f407 + 93;
                    f408 = i % 128;
                    int i2 = i % 2;
                    b = 22;
                }
                break;
            case -287046183:
                if (!str.equals(m481(null, null, 127 - (ViewConfiguration.getPressedStateDuration() >> 16), "\u0093\u0090\u0091\u0092\u0091\u0090\u0088\u0084\u0082\u0084\u0090\u0091\u008e\u0099\u0090\u0099\u0089\u009a\u0089\u008d\u0085\u0091\u0092\u0085\u0099\u008e\u0098\u008d\u0097").intern())) {
                    b = -1;
                } else {
                    b = 11;
                }
                break;
            case -207731435:
                if (!str.equals(m477("引덄螡驏\uee73싖핶⦘㶰ၒ撰磺䬄徟눏虷髒\ued29솝헸⡆㲖\u10cc捬瞭䨗幭닏蔳馋\uede9", Color.rgb(0, 0, 0) + 16837725).intern())) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            case 2003474:
                if ((str.equals(m477("強蔊\ueb5c톏", 55871 - (Process.myPid() >> 22)).intern()) ? (char) 21 : '\f') == '\f') {
                    b = -1;
                } else {
                    b = 23;
                }
                break;
            case 167349330:
                if (!str.equals(m477("強棻ゥ\uf84e耦䧲ᆶ\ud960\ue14aꤞ", 14281 - (ViewConfiguration.getTouchSlop() >> 8)).intern())) {
                    b = -1;
                } else {
                    int i3 = f407 + 57;
                    f408 = i3 % 128;
                    int i4 = i3 % 2;
                    b = 1;
                }
                break;
            case 555831221:
                if (!str.equals(m481(null, null, Color.red(0) + 127, "\u0099\u008d\u0095\u008d\u0090\u008f\u0091\u0094\u0082\u0084\u0099\u008d\u0095\u0095\u008e \u0085\u008d\u0091\u009c\u0091\u0095\u009b").intern())) {
                    b = -1;
                } else {
                    b = 19;
                }
                break;
            case 796884557:
                if (!(str.equals(m477("弦뾌鸮ﺽ\udd50㷾ᱡ笑実먏髥沈\ud9fe㢎ᜦ瞤噒뛪", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 57493).intern()))) {
                    b = -1;
                } else {
                    int i5 = f408 + R$styleable.AppCompatTheme_windowFixedHeightMinor;
                    f407 = i5 % 128;
                    int i6 = i5 % 2;
                    b = 7;
                }
                break;
            case 814717722:
                if (!str.equals(m481(null, null, View.MeasureSpec.getMode(0) + 127, "\u0093\u0090\u0091\u0092\u0091\u0090\u0088\u0084\u0082\u0084\u008b\u008f\u0085\u008e\u008b\u008d\u008b\u008c\u008c\u008b\u008a\u0089\u0088").intern())) {
                    b = -1;
                } else {
                    int i7 = f407 + 49;
                    f408 = i7 % 128;
                    int i8 = i7 % 2;
                    b = 2;
                }
                break;
            case 937653587:
                if (!str.equals(m481(null, null, 127 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), "\u008f¡\u0090\u008e\u0090\u0086\u009a\u009a\u0084").intern())) {
                    b = -1;
                } else {
                    b = 21;
                }
                break;
            case 1265986405:
                if (!str.equals(m481(null, null, MotionEvent.axisFromString("") + 128, "\u0093\u0090\u0091\u0092\u0091\u0090\u0088\u0084\u0082\u0084\u008d\u0096\u008e\u0088\u008f\u0085\u0095\u008e\u0094\u008b\u008f\u0085\u008e\u008b\u008d\u008b\u008c\u008c\u008b\u008a\u0089\u0088").intern())) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case 1305853839:
                if (!str.equals(m481(null, null, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 128, "\u0082\u0084\u0089\u008d\u0085\u0091\u009f\u0085\u0099\u008e\u0098\u008d\u0097").intern())) {
                    b = -1;
                } else {
                    b = 15;
                }
                break;
            case 1336889139:
                if (!(str.equals(m477("强ᰘ\ud90c阆匫့촯訳䜼Ш셓빏筣㡩", 17159 - Drawable.resolveOpacity(0, 0)).intern()))) {
                    b = -1;
                } else {
                    b = 24;
                }
                break;
            case 1773421109:
                if (!str.equals(m481(null, null, 126 - TextUtils.indexOf((CharSequence) "", '0', 0), "\u0099\u008d\u0095\u008d\u0090\u008f\u0091\u0094\u0082\u0084\u009e\u008e\u0091\u0090\u0091\u0090\u008f\u0099\u008d\u0090\u0095\u009d\u0085\u008d\u0091\u009c\u0091\u0095\u009b").intern())) {
                    b = -1;
                } else {
                    int i9 = f407 + R$styleable.AppCompatTheme_switchStyle;
                    f408 = i9 % 128;
                    int i10 = i9 % 2;
                    b = 14;
                }
                break;
            case 1874129984:
                if (str.equals(m481(null, null, ExpandableListView.getPackedPositionType(0L) + 127, "\u0087\u0085\u0086\u0085\u0084\u0083\u0082\u0081").intern()) ? false : true) {
                    b = -1;
                }
                break;
            case 1958130193:
                if ((str.equals(m477("引阤쵡ӯ篳넶\ue836\udfb8ᚰ䰲荰漢ㆄ朽幅閒쳇ȉ祘낇\ue7db\udd13ᐭ䭢芞溺⼶晭嶨链쨹š碗꿯\ue52d\udc42᎖䫎耎\uf754⺊旊", 51517 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern()) ? 'B' : (char) 6) == 'B') {
                    b = 12;
                } else {
                    b = -1;
                }
                break;
            case 2111488863:
                if (!str.equals(m477("引ﱐᦉ뚃툣潪賮⧬䔐\ue286㿈嬦\uf834ᖇ닡칐殊裀\u2433䅜麡㯿坙\uf48fᇇ괣쩥", 41802 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern())) {
                    b = -1;
                } else {
                    int i11 = f408 + 7;
                    f407 = i11 % 128;
                    if (i11 % 2 != 0) {
                        b = 4;
                    } else {
                        b = 2;
                    }
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return GDTAdSdk.class;
            case 1:
            case 2:
                return ADActivity.class;
            case 3:
            case 4:
                return DialogActivity.class;
            case 5:
            case 6:
                return LandscapeADActivity.class;
            case 7:
            case 8:
                return PortraitADActivity.class;
            case 9:
            case 10:
                return RewardvideoLandscapeADActivity.class;
            case 11:
            case 12:
                return RewardvideoPortraitADActivity.class;
            case 13:
                return UnifiedInterstitialAD.class;
            case 14:
                return UnifiedInterstitialADListener.class;
            case 15:
                return RewardVideoAD.class;
            case 16:
                return RewardVideoADListener.class;
            case 17:
                return LoadAdParams.class;
            case 18:
                int i12 = f408 + R$styleable.AppCompatTheme_textAppearanceListItem;
                f407 = i12 % 128;
                if (i12 % 2 != 0) {
                    return UnifiedBannerView.class;
                }
                throw null;
            case 19:
                return UnifiedBannerADListener.class;
            case 20:
                return ADEvent.class;
            case 21:
                return APPStatus.class;
            case 22:
                return RewardVideoAD.ADListenerAdapter.class;
            case 23:
                return ACTD.class;
            case 24:
                return LiteAbstractAD.class;
            case 25:
                return ADListener.class;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static IGDTAdManager m472() {
        int i = f408 + 69;
        f407 = i % 128;
        if ((i % 2 == 0 ? ';' : '(') == '(') {
            return GDTAdSdk.getGDTAdManger();
        }
        GDTAdSdk.getGDTAdManger();
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static /* synthetic */ IGDTAdManager m473() {
        int i = f408 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
        f407 = i % 128;
        if (i % 2 == 0) {
            m472();
            throw null;
        }
        IGDTAdManager iGDTAdManagerM472 = m472();
        int i2 = f408 + 73;
        f407 = i2 % 128;
        if ((i2 % 2 != 0 ? (char) 17 : 'I') == 17) {
            return iGDTAdManagerM472;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ Map m475(RewardVideoAD rewardVideoAD) {
        int i = f407 + 65;
        f408 = i % 128;
        int i2 = i % 2;
        Map<String, String> mapM485 = m485(rewardVideoAD);
        int i3 = f407 + 11;
        f408 = i3 % 128;
        if ((i3 % 2 != 0 ? 'H' : 'K') == 'K') {
            return mapM485;
        }
        int i4 = 39 / 0;
        return mapM485;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ String m482(APPStatus aPPStatus) {
        int i = f408 + 91;
        f407 = i % 128;
        int i2 = i % 2;
        String strM480 = m480(aPPStatus);
        int i3 = f408 + 35;
        f407 = i3 % 128;
        int i4 = i3 % 2;
        return strM480;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Map<String, bg.b> m486() {
        HashMap map = new HashMap();
        map.put(m481(null, null, TextUtils.getCapsMode("", 0, 0) + 127, "\u0099\u008d¢\u0095\u008e£\u0085\u0084\u0083\u0082\u0081\u0090\u008d¢").intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cg.5
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m493(List<Object> list, ch chVar) {
                return cg.m473();
            }
        });
        map.put(m477("弑䜦潨ឨ㿒☏츁\uf661", TextUtils.lastIndexOf("", '0') + 6198).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cg.2
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m490(List<Object> list, ch chVar) {
                return cg.m482((APPStatus) list.get(0));
            }
        });
        map.put(m481(null, null, 127 - Color.blue(0), "\u0089\u009c\u0095\u009d\u008e\u0099\u0090¥¤\u0090\u008d¢").intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cg.1
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m489(List<Object> list, ch chVar) {
                return cg.m474((LiteAbstractAD) list.get(0));
            }
        });
        map.put(m477("弑潪㿰칏黷굜緁ో\udcda\ueb76뮨䨑᪣⤣轢", 12409 - KeyEvent.normalizeMetaState(0)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cg.3
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m491(List<Object> list, ch chVar) {
                return Integer.valueOf(cg.m476((RewardVideoAD) list.get(0)));
            }
        });
        map.put(m481(null, null, View.MeasureSpec.getMode(0) + 127, "\u008f\u0090¥¤\u0085\u008d\u0085\u0099\u008e\u0098\u008d\u0097\u0090\u008d¢").intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cg.4
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m492(List<Object> list, ch chVar) {
                return cg.m475((RewardVideoAD) list.get(0));
            }
        });
        map.put(m477("弑䋦擨۠⣌쫋\uecad躷낭功璍ᚅ㡣\uda66ﱼ鹨聞ꉇ", 7669 - View.resolveSizeAndState(0, 0, 0)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cg.9
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m494(List<Object> list, ch chVar) {
                return cg.m484((UnifiedInterstitialAD) list.get(0));
            }
        });
        int i = f407 + R$styleable.AppCompatTheme_windowActionModeOverlay;
        f408 = i % 128;
        int i2 = i % 2;
        return map;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m488() {
        int i = f407 + R$styleable.AppCompatTheme_toolbarStyle;
        f408 = i % 128;
        int i2 = i % 2;
        String integrationSDKVersion = SDKStatus.getIntegrationSDKVersion();
        int i3 = f407 + 23;
        f408 = i3 % 128;
        if (i3 % 2 == 0) {
            return integrationSDKVersion;
        }
        throw null;
    }

    public cg(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Map<String, Object> m483(LiteAbstractAD liteAbstractAD) {
        int i = f407 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
        f408 = i % 128;
        boolean z = i % 2 == 0;
        Map<String, Object> extraInfo = liteAbstractAD.getExtraInfo();
        if (!z) {
            int i2 = 97 / 0;
        }
        int i3 = f407 + 23;
        f408 = i3 % 128;
        int i4 = i3 % 2;
        return extraInfo;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Map<String, String> m485(RewardVideoAD rewardVideoAD) {
        int i = f408 + 39;
        f407 = i % 128;
        if ((i % 2 == 0 ? 'Q' : 'W') != 'Q') {
            return rewardVideoAD.getExts();
        }
        rewardVideoAD.getExts();
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static Map m478(UnifiedInterstitialAD unifiedInterstitialAD) {
        int i = f407 + 13;
        f408 = i % 128;
        int i2 = i % 2;
        Map ext = unifiedInterstitialAD.getExt();
        int i3 = f407 + 17;
        f408 = i3 % 128;
        int i4 = i3 % 2;
        return ext;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m477(String str, int i) {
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
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f410);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m480(APPStatus aPPStatus) {
        int i = f407 + 1;
        f408 = i % 128;
        int i2 = i % 2;
        String appid = aPPStatus.getAPPID();
        int i3 = f407 + 93;
        f408 = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 4 : '^') == '^') {
            return appid;
        }
        int i4 = 26 / 0;
        return appid;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int m479(RewardVideoAD rewardVideoAD) {
        int i = f407 + 45;
        f408 = i % 128;
        int i2 = i % 2;
        int rewardAdType = rewardVideoAD.getRewardAdType();
        int i3 = f408 + 35;
        f407 = i3 % 128;
        int i4 = i3 % 2;
        return rewardAdType;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m481(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (o.ｋ) {
            char[] cArr2 = f412;
            int i2 = f413;
            if (f411) {
                int length = bArr.length;
                o.ﾇ = length;
                char[] cArr3 = new char[length];
                o.ﾒ = 0;
                while (o.ﾒ < o.ﾇ) {
                    int i3 = o.ﾒ;
                    int i4 = o.ﾇ - 1;
                    int i5 = o.ﾒ;
                    cArr3[i3] = (char) (cArr2[bArr[i4 - i5] + i] - i2);
                    o.ﾒ = i5 + 1;
                }
                return new String(cArr3);
            }
            if (f409) {
                int length2 = cArr.length;
                o.ﾇ = length2;
                char[] cArr4 = new char[length2];
                o.ﾒ = 0;
                while (o.ﾒ < o.ﾇ) {
                    int i6 = o.ﾒ;
                    int i7 = o.ﾇ - 1;
                    int i8 = o.ﾒ;
                    cArr4[i6] = (char) (cArr2[cArr[i7 - i8] - i] - i2);
                    o.ﾒ = i8 + 1;
                }
                return new String(cArr4);
            }
            int length3 = iArr.length;
            o.ﾇ = length3;
            char[] cArr5 = new char[length3];
            o.ﾒ = 0;
            while (o.ﾒ < o.ﾇ) {
                int i9 = o.ﾒ;
                int i10 = o.ﾇ - 1;
                int i11 = o.ﾒ;
                cArr5[i9] = (char) (cArr2[iArr[i10 - i11] - i] - i2);
                o.ﾒ = i11 + 1;
            }
            return new String(cArr5);
        }
    }
}
