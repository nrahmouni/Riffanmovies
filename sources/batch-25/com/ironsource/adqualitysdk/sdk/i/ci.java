package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import com.vungle.ads.BannerAd;
import com.vungle.ads.BannerAdListener;
import com.vungle.ads.BannerAdSize;
import com.vungle.ads.BannerView;
import com.vungle.ads.BaseAd;
import com.vungle.ads.BaseAdListener;
import com.vungle.ads.BaseFullscreenAd;
import com.vungle.ads.BuildConfig;
import com.vungle.ads.FullscreenAd;
import com.vungle.ads.FullscreenAdListener;
import com.vungle.ads.InterstitialAd;
import com.vungle.ads.InterstitialAdListener;
import com.vungle.ads.RewardedAd;
import com.vungle.ads.RewardedAdListener;
import com.vungle.ads.VungleAds;
import com.vungle.ads.internal.AdInternal;
import com.vungle.ads.internal.model.AdAsset;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.AppNode;
import com.vungle.ads.internal.model.Placement;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.ui.AdActivity;
import com.vungle.ads.internal.ui.VungleActivity;
import com.vungle.ads.internal.ui.VungleWebClient;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ci extends bg {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f420 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f421 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f422 = 6;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f423 = {'A', 'd', 's', 'e', 't', 'P', 'a', 'y', 'l', 'o', 'p', 'N', 'B', 'n', 'r', 'L', 'i', 'c', 'm', '.', 'v', 'u', 'g', 'V', 'w', 'C', 'h', 'b', 'R', 'F', 'I', 'U', 'T', 'S', 'D', 'E'};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f424 = -8851093706496144865L;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ String m496(AdPayload.AdUnit adUnit) {
        int i = f420 + 11;
        f421 = i % 128;
        int i2 = i % 2;
        String strM502 = m502(adUnit);
        int i3 = f420 + 13;
        f421 = i3 % 128;
        if (!(i3 % 2 != 0)) {
            return strM502;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ AdPayload.TemplateSettings m498(AdPayload.AdUnit adUnit) {
        int i = f421 + 73;
        f420 = i % 128;
        int i2 = i % 2;
        AdPayload.TemplateSettings templateSettingsM505 = m505(adUnit);
        int i3 = f420 + 61;
        f421 = i3 % 128;
        int i4 = i3 % 2;
        return templateSettingsM505;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ String m507(AdPayload.CacheableReplacement cacheableReplacement) {
        int i = f420 + 51;
        f421 = i % 128;
        boolean z = i % 2 != 0;
        String strM503 = m503(cacheableReplacement);
        if (z) {
            int i2 = 41 / 0;
        }
        int i3 = f420 + 15;
        f421 = i3 % 128;
        int i4 = i3 % 2;
        return strM503;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ AdPayload.AdUnit m510(AdPayload adPayload) {
        int i = f420 + R$styleable.AppCompatTheme_windowActionModeOverlay;
        f421 = i % 128;
        if ((i % 2 != 0 ? (char) 16 : (char) 21) != 16) {
            return m501(adPayload);
        }
        m501(adPayload);
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:125:0x03e8 */
    /* JADX WARN: Code duplicated, block: B:55:0x01a2 */
    /* JADX WARN: Code duplicated, block: B:92:0x02ed */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m513(String str) {
        byte b;
        char c = 6;
        switch (str.hashCode()) {
            case -1836618638:
                if (!str.equals(m500("西\uf1f0ѳ께褾ﮋဌ냦ꅷ쌂㢿\ue868\ud9f3ꪞ", TextUtils.getOffsetBefore("", 0) + 1).intern())) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case -1791176561:
                if (!str.equals(m500("멹솦ㅊ佸먻쯘┚克鉠\uf34fන\u09c5", 1 - View.combineMeasuredStates(0, 0)).intern())) {
                    b = -1;
                } else {
                    int i = f420 + 61;
                    f421 = i % 128;
                    if ((i % 2 != 0 ? 'H' : (char) 2) == 2) {
                        b = c;
                    } else {
                        b = 75;
                    }
                }
                break;
            case -1560947009:
                if (!str.equals(m506((byte) (TextUtils.indexOf("", "", 0) + 37), "\u000f\u000b\u0013\u0014\u0015\u0016\u0010\u0013\t\u0002\u0012\u0007\u0002\u0003\u0012\r\u0007\f\u000f\u0001\u0011\u0014\u000f\u0004\u009c", 25 - TextUtils.getOffsetBefore("", 0)).intern())) {
                    b = -1;
                } else {
                    int i2 = f421 + 25;
                    f420 = i2 % 128;
                    b = i2 % 2 != 0 ? (byte) 10 : (byte) 47;
                }
                break;
            case -1494265129:
                if (!str.equals(m500("㩒墩ᣒ\ue992㨱務ಁ\uf7e1ቘ橇␆꼬櫆ϛ緊蚦䍂\udb49镎縪鯌\uf4d2꺙⦭\uf050豃옔ŵ죏ꗇῚ\uf881⅃組㜗퀿秗ᔗ䂯诛噧⺤頡损껳", 1 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern())) {
                    b = -1;
                } else {
                    b = 24;
                }
                break;
            case -1435839138:
                if (!str.equals(m500("㨜ꂰ띣⏍㩚\uaadaꌱ㷼ሓ鉈讫敱檁﯉툔䳼", 1 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern())) {
                    b = -1;
                } else {
                    b = 15;
                }
                break;
            case -1179107681:
                if (!str.equals(m500("\uea41榈⺼ꬭ\uea17揢㫬딗쉑孶ቇ\ued90뫊", 1 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern())) {
                    b = -1;
                } else {
                    b = 25;
                }
                break;
            case -609786639:
                if (!str.equals(m506((byte) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 88), "\u001b\u0004\u001e\f\r\u0002\u0004\u0002\u0001\u0002", TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 11).intern())) {
                    b = -1;
                } else {
                    b = 21;
                }
                break;
            case -498709917:
                c = 18;
                if (!str.equals(m500("䬩ߋ趢飕䭠ය駨蛭挧㔣녬\ude65ᮥ岵\ue8f5\uf7ec㈜萼\\\u0f6d\ueaaaꮰ㯩壶脠팲", 1 - (Process.myPid() >> 22)).intern())) {
                    b = -1;
                } else {
                    b = c;
                }
                break;
            case -498060603:
                c = 20;
                if (!str.equals(m506((byte) (69 - ExpandableListView.getPackedPositionChild(0L)), "\u0002\u000b\u000b\f\u0000\u0015\u0001\u000fº", 9 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern())) {
                    b = -1;
                } else {
                    b = c;
                }
                break;
            case -486531311:
                if ((str.equals(m500("\ue700\uf7f9䦗丩\ue74dﶴ巨倽켸씲畟\u0895랋겋ⳏ℈鸑琘", View.MeasureSpec.getMode(0) + 1).intern()) ? '8' : 'R') == 'R') {
                    b = -1;
                } else {
                    b = 19;
                }
                break;
            case -393802555:
                if (!str.equals(m506((byte) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 61), "\u001b\u0004\u001e\f\r\u0002\u0004\u0002\u0001\u0002\u0010\u0011\u0003\u0005\u0001\u000f\u0002\u000f", View.MeasureSpec.getMode(0) + 18).intern())) {
                    b = -1;
                } else {
                    int i3 = f421 + 31;
                    f420 = i3 % 128;
                    b = i3 % 2 != 0 ? (byte) 22 : (byte) 104;
                }
                break;
            case -43797322:
                if (!str.equals(m506((byte) (111 - Color.green(0)), "\u0018\u0007\u000e\u001d\u0000\t\u001a\t\u0004\u001b\u0004\t\t\u0007\u000f\u0005\u0015\u0000\u0010\u0001", 20 - ExpandableListView.getPackedPositionType(0L)).intern())) {
                    b = -1;
                } else {
                    b = 14;
                }
                break;
            case 307971376:
                if (!str.equals(m500("\uf1f7찏ꍒﻟ\uf1b5왱뜂\ue0ec\ud9eeﻦ龩롢ꅜ靱옞釯", (ViewConfiguration.getTapTimeout() >> 16) + 1).intern())) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            case 320151695:
                if (!str.equals(m506((byte) (33 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), "\u001f\f\u0005\u0004\u0014\b\n\u0016\n\u0016\u0007\t\u0001\u0002", KeyEvent.getDeadChar(0, 0) + 14).intern())) {
                    b = -1;
                } else {
                    int i4 = f421 + 55;
                    f420 = i4 % 128;
                    int i5 = i4 % 2;
                    b = 17;
                }
                break;
            case 324239304:
                if (!str.equals(m506((byte) (TextUtils.lastIndexOf("", '0') + 98), "\u0012\f\u0003\u0004\u0001\u0002\u0010\u0011\u0003\u0005\u0001\u000f\u0002\u000f", 14 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern())) {
                    b = -1;
                } else {
                    b = 12;
                }
                break;
            case 389759008:
                if (!str.equals(m500("ꬌ쨗䴠桴ꭍ쁬套癇茄\uf8e9燨⻃ﮕ酬", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern())) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case 484680813:
                if (!str.equals(m506((byte) (32 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), "\u0001\u0002\u0001\u0003\u0003\u0004\u0094", 7 - Color.green(0)).intern())) {
                    b = -1;
                } else {
                    int i6 = f420 + 59;
                    f421 = i6 % 128;
                    if (i6 % 2 == 0) {
                        b = 2;
                    } else {
                        b = 5;
                    }
                }
                break;
            case 870529955:
                if (!str.equals(m506((byte) (94 - (ViewConfiguration.getJumpTapTimeout() >> 16)), "\u0004\u0006\u000b\u0006\u0007\u0003Ã", (ViewConfiguration.getWindowTouchSlop() >> 8) + 7).intern())) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case 961844241:
                if (str.equals(m500("筎辅녆쁊笌藻ꔖ\ude79南뵬趪蛺⯓퓥", 1 - KeyEvent.keyCodeFromString("")).intern()) ? false : true) {
                    b = -1;
                } else {
                    int i7 = f420 + 43;
                    f421 = i7 % 128;
                    int i8 = i7 % 2;
                    b = 9;
                }
                break;
            case 989853769:
                if ((str.equals(m500("䚭䞉\uea96뱗䛎䷹ﻅꈤ溧畧홂\ufae9ᘹ\u1cfb辎퍣㾽쑩朊⯯\ue733\uebf2峝籨貯鍣㑐咰됰뫧\ued9e굓嶭手앗藢Ԥ\u0a00닡\ude1e⪈", -Process.getGidForName("")).intern()) ? (char) 1 : (char) 30) == 30) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case 1205766784:
                if (!str.equals(m506((byte) ((ViewConfiguration.getPressedStateDuration() >> 16) + 14), "\u0012\u0016\u0010\u0013\t\u0002\u0005\f\n\u0016\u0016\u000e\u0001\n", 14 - View.combineMeasuredStates(0, 0)).intern())) {
                    b = -1;
                } else {
                    b = 23;
                }
                break;
            case 1208038126:
                if ((str.equals(m500("璌蜺愔헶瓚赐畄쯌岜뗄巹鍊␖\udc6eю뫊ඝӇ\uecd2", -MotionEvent.axisFromString("")).intern()) ? (char) 14 : 'L') == 'L') {
                    b = -1;
                } else {
                    b = 27;
                }
                break;
            case 1442693170:
                if ((str.equals(m506((byte) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 47), "\u001b\u0017\u009b\u009b\u0005\u000e\u000f\u0002\u0001\u000f\u0001\u0002\u0010\u0011\u0003\u0005\u0001\u000f\u0002\u000f", TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 21).intern()) ? '&' : 'N') == 'N') {
                    b = -1;
                } else {
                    b = 16;
                }
                break;
            case 1505622627:
                if (!(str.equals(m506((byte) (96 - TextUtils.getCapsMode("", 0, 0)), "\u0012\fÎÎ\u0002\u000f\u0001\u0002\u0010\u0011\u0003\u0005\u0001\u000f\u0002\u000f", ExpandableListView.getPackedPositionChild(0L) + 17).intern()))) {
                    b = -1;
                } else {
                    int i9 = f421 + 25;
                    f420 = i9 % 128;
                    int i10 = i9 % 2;
                    b = 7;
                }
                break;
            case 1839869899:
                if (!str.equals(m506((byte) (121 - KeyEvent.normalizeMetaState(0)), "\u0001\u0002\u0000\u000b\b\t\n\u0007Ý", 9 - KeyEvent.getDeadChar(0, 0)).intern())) {
                    b = -1;
                } else {
                    int i11 = f420 + 73;
                    f421 = i11 % 128;
                    int i12 = i11 % 2;
                    b = 4;
                }
                break;
            case 1853648591:
                if (!str.equals(m500("㞇ꙁ㡏籫㟅갿Ⰲ打᾽钯ҙ㫞朌ﴵ崋\u135b亖▼떼\uebde", 1 - KeyEvent.getDeadChar(0, 0)).intern())) {
                    b = -1;
                } else {
                    b = 13;
                }
                break;
            case 1930966324:
                if (!str.equals(m500("\u0605槿鱋ퟝٓ掕蠛짧⸕嬁ꂰ酴嚔㊫螺룡缔\uea02ᆍ", 1 - View.resolveSizeAndState(0, 0, 0)).intern())) {
                    b = -1;
                } else {
                    b = 26;
                }
                break;
            case 1982630644:
                if (!str.equals(m506((byte) (11 - (ViewConfiguration.getTapTimeout() >> 16)), "\u0012\f\u0003\u0004\u0001\u0002", Gravity.getAbsoluteGravity(0, 0) + 6).intern())) {
                    b = -1;
                } else {
                    b = 11;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 1:
                return AdActivity.class;
            case 2:
                return AdAsset.class;
            case 3:
                return AdInternal.class;
            case 4:
                return AdPayload.class;
            case 5:
                return AppNode.class;
            case 6:
                return BannerAd.class;
            case 7:
                return BannerAdListener.class;
            case 8:
                return BannerAdSize.class;
            case 9:
            case 10:
                return BannerView.class;
            case 11:
                return BaseAd.class;
            case 12:
                return BaseAdListener.class;
            case 13:
                return BaseFullscreenAd.class;
            case 14:
                return AdPayload.CacheableReplacement.class;
            case 15:
                return FullscreenAd.class;
            case 16:
                return FullscreenAdListener.class;
            case 17:
                return InterstitialAd.class;
            case 18:
                return InterstitialAdListener.class;
            case 19:
                return MRAIDPresenter.class;
            case 20:
                return Placement.class;
            case 21:
                return RewardedAd.class;
            case 22:
                int i13 = f420 + 65;
                f421 = i13 % 128;
                int i14 = i13 % 2;
                return RewardedAdListener.class;
            case 23:
            case 24:
                return VungleActivity.class;
            case 25:
                return VungleAds.class;
            case 26:
                return VungleApiClient.class;
            case 27:
                return VungleWebClient.class;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ String m497(Placement placement) {
        int i = f420 + 41;
        f421 = i % 128;
        int i2 = i % 2;
        String strM504 = m504(placement);
        int i3 = f421 + 35;
        f420 = i3 % 128;
        int i4 = i3 % 2;
        return strM504;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ String m499(AppNode appNode) {
        int i = f420 + 73;
        f421 = i % 128;
        int i2 = i % 2;
        String strM508 = m508(appNode);
        int i3 = f420 + 41;
        f421 = i3 % 128;
        int i4 = i3 % 2;
        return strM508;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ boolean m509(Placement placement) {
        int i = f420 + 73;
        f421 = i % 128;
        if ((i % 2 != 0 ? (char) 15 : 'U') == 'U') {
            return m511(placement);
        }
        m511(placement);
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m515() {
        int i = f420 + R$styleable.AppCompatTheme_tooltipFrameBackground;
        f421 = i % 128;
        try {
            return !(i % 2 != 0) ? ﾇ().split(m500("쇓馿乕壪쇾", 1 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern())[0] : ﾇ().split(m500("쇓馿乕壪쇾", (ViewConfiguration.getWindowTouchSlop() / 71) + 1).intern())[1];
        } catch (Throwable unused) {
            return null;
        }
    }

    public ci(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Map<String, bg.b> m512() {
        HashMap map = new HashMap();
        map.put(m506((byte) (120 - TextUtils.indexOf("", "", 0)), "\u0015\u0004\u0005\u0001\u0007\u0001\u000e\u0011ì", (KeyEvent.getMaxKeyCode() >> 16) + 9).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.2
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m517(List<Object> list, ch chVar) {
                return ci.m510((AdPayload) list.get(0));
            }
        });
        map.put(m500("\ue4cfኮ첈烹\ue4a8ᣔ\ud8c2滥쳃⁅\uf07b㙄", 1 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.4
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m519(List<Object> list, ch chVar) {
                return ci.m499((AppNode) list.get(0));
            }
        });
        map.put(m506((byte) (MotionEvent.axisFromString("") + 67), "\u0015\u0004\u0001\u001c\u000b\f\u001b\u0002\t\u0018\t\u0002\u001b\u0004\u000b\t\u000b\f\u0000\u0015\u0001\u000f\u0001\"\u0014\u000e", TextUtils.getTrimmedLength("") + 26).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.5
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m520(List<Object> list, ch chVar) {
                return ci.m507((AdPayload.CacheableReplacement) list.get(0));
            }
        });
        map.put(m500("⢃呆郙쏾⣤帼蒓\udde0\u009e暰갓蕆砒༶\uf581", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.3
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m518(List<Object> list, ch chVar) {
                return ci.m496((AdPayload.AdUnit) list.get(0));
            }
        });
        map.put(m506((byte) (44 - TextUtils.indexOf((CharSequence) "", '0', 0)), "\u0015\u0004\u0005\u0000\t\u0007\u000f\u0005\u0015\u0000\u0010\u0001\u001f\u0000", TextUtils.getOffsetAfter("", 0) + 14).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.1
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m516(List<Object> list, ch chVar) {
                return ci.m497((Placement) list.get(0));
            }
        });
        map.put(m506((byte) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + R$styleable.AppCompatTheme_windowActionModeOverlay), "\u0015\u0004\u0002\"\u0000\u0015\u000b\t\n\u0000\t\u0003\u0004\u0005\n\u0016\u0010\u0013ê", 20 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.6
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m521(List<Object> list, ch chVar) {
                return ci.m498((AdPayload.AdUnit) list.get(0));
            }
        });
        map.put(m506((byte) (112 - (ViewConfiguration.getScrollBarSize() >> 8)), "\u000e\u0004\u001b\u0004\u001e\f\r\u0002\u0004\u0002\u0016\u0011\u0002\u0004ß", (ViewConfiguration.getWindowTouchSlop() >> 8) + 15).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.9
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m522(List<Object> list, ch chVar) {
                return Boolean.valueOf(ci.m509((Placement) list.get(0)));
            }
        });
        int i = f420 + R$styleable.AppCompatTheme_windowFixedHeightMinor;
        f421 = i % 128;
        if ((i % 2 != 0 ? 'a' : (char) 30) != 'a') {
            return map;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m514() {
        int i = f421 + 31;
        f420 = i % 128;
        int i2 = i % 2;
        try {
            String str = hr.ﻛ().ﾒ().ｋ(BuildConfig.class, m500("塊䎥鈒誔堔䧦虈钒灪煚꺆찐࢙ᣮ\uf740\ue5ef℔쀒", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern());
            int i3 = f420 + 43;
            f421 = i3 % 128;
            int i4 = i3 % 2;
            return str;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m508(AppNode appNode) {
        int i = f420 + 81;
        f421 = i % 128;
        char c = i % 2 != 0 ? (char) 14 : 'P';
        String appId = appNode.getAppId();
        if (c == 14) {
            int i2 = 49 / 0;
        }
        return appId;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static AdPayload.TemplateSettings m505(AdPayload.AdUnit adUnit) {
        int i = f420 + 53;
        f421 = i % 128;
        if (i % 2 == 0) {
            return adUnit.getTemplateSettings();
        }
        adUnit.getTemplateSettings();
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean m511(Placement placement) {
        int i = f420 + 1;
        f421 = i % 128;
        if (!(i % 2 == 0)) {
            placement.isRewardedVideo();
            throw null;
        }
        boolean zIsRewardedVideo = placement.isRewardedVideo();
        int i2 = f420 + R$styleable.AppCompatTheme_textAppearanceListItem;
        f421 = i2 % 128;
        if ((i2 % 2 != 0 ? '`' : ';') == ';') {
            return zIsRewardedVideo;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m506(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f423;
            char c = f422;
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

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m500(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.ﾒ) {
            char[] cArr2 = f.ﾒ(f424, cArr, i);
            f.ﾇ = 4;
            while (true) {
                int i2 = f.ﾇ;
                if (i2 < cArr2.length) {
                    f.ﻛ = i2 - 4;
                    int i3 = f.ﾇ;
                    cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f424));
                    f.ﾇ++;
                } else {
                    str2 = new String(cArr2, 4, cArr2.length - 4);
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static AdPayload.AdUnit m501(AdPayload adPayload) {
        int i = f421 + 7;
        f420 = i % 128;
        int i2 = i % 2;
        AdPayload.AdUnit adUnit = adPayload.adUnit();
        int i3 = f420 + 93;
        f421 = i3 % 128;
        int i4 = i3 % 2;
        return adUnit;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m503(AdPayload.CacheableReplacement cacheableReplacement) {
        int i = f421 + 51;
        f420 = i % 128;
        boolean z = i % 2 == 0;
        String url = cacheableReplacement.getUrl();
        if (z) {
            int i2 = 49 / 0;
        }
        return url;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m502(AdPayload.AdUnit adUnit) {
        int i = f421 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
        f420 = i % 128;
        if (i % 2 == 0) {
            adUnit.getCampaign();
            throw null;
        }
        String campaign = adUnit.getCampaign();
        int i2 = f420 + R$styleable.AppCompatTheme_windowFixedHeightMinor;
        f421 = i2 % 128;
        if ((i2 % 2 != 0 ? '!' : 'F') == 'F') {
            return campaign;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m504(Placement placement) {
        int i = f421 + 11;
        f420 = i % 128;
        int i2 = i % 2;
        String referenceId = placement.getReferenceId();
        int i3 = f421 + R$styleable.AppCompatTheme_windowActionModeOverlay;
        f420 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return referenceId;
        }
        int i4 = 80 / 0;
        return referenceId;
    }
}
