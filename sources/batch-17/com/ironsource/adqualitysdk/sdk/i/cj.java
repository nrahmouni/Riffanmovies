package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import com.monetization.ads.base.model.reward.RewardData;
import com.yandex.mobile.ads.banner.BannerAdEventListener;
import com.yandex.mobile.ads.banner.BannerAdView;
import com.yandex.mobile.ads.common.AdActivity;
import com.yandex.mobile.ads.common.AdInfo;
import com.yandex.mobile.ads.common.AdRequest;
import com.yandex.mobile.ads.common.AdType;
import com.yandex.mobile.ads.common.ImpressionData;
import com.yandex.mobile.ads.common.MobileAds;
import com.yandex.mobile.ads.common.VideoController;
import com.yandex.mobile.ads.common.VideoEventListener;
import com.yandex.mobile.ads.interstitial.InterstitialAd;
import com.yandex.mobile.ads.interstitial.InterstitialAdEventListener;
import com.yandex.mobile.ads.rewarded.Reward;
import com.yandex.mobile.ads.rewarded.RewardedAd;
import com.yandex.mobile.ads.rewarded.RewardedAdEventListener;
import com.yandex.mobile.ads.video.playback.VideoAdPlaybackListener;
import com.yandex.mobile.ads.video.playback.model.MediaFile;
import com.yandex.mobile.ads.video.playback.model.VideoAd;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class cj extends bg {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f233 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f234 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f232 = {'4', 'o', 'o', 'n', 'k', 'R', 'R', 'R', ']', 'v', 168, 175, 172, 165, 178, 144, 182, 167, 132, '!', 'Q', 'g', 'n', 'i', 'k', 'Y', 'R', ']', '_', 'g', 'n', '2', 'k', 'd', '_', 'f', 'd', 'j', 'Y', 'Y', 'n', 'q', 's', 'p', 'm', 'l', 145, 281, 277, 285, 268, 262, 282, 287, 280, 277, 277, 279, 272, 267, 274, 272, 278, 262, 'o', 203, 197, 217, 222, 215, 212, 212, 214, 205, 198, 217, 215, 212, 214, 207, 207, 189, 189, 191, 200, 216, 212, 'm', 227, 234, 232, 238, 220, 214, 222, 226, 234, 241, 241, 229, 230, 235, 223, 222, 242, 247, 240, 237, 237, 239, '2', 'k', 'i', 'l', 'n', '[', 'Y', 'j', 'j', 'R', 'x', 225, 236, 251, 232, 242, 251, 245, 243, 249, ':', 'l', 'i', 'i', 'k', 'r', 'l', 'l', 'c', '[', 'n', 'l', 'i', 'k', 'd', 'd', 'R', 'R', 'T', ']', 'm', 'i', 'q', '`', 'Z', 'n', '4', 'e', 'S', 'W', 'j', 'h', ']', 'c', 'o', 'i', 'f', 'l', '`', 'Y', 'd', 184, 169, 171, 179, 170, 178, 141, 168, 133, 179, 169, 168, 173, 154};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f231 = 3618221875976612993L;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ AdInfo m556(RewardedAd rewardedAd) {
        int i = f234 + 49;
        f233 = i % 128;
        int i2 = i % 2;
        AdInfo adInfoM566 = m566(rewardedAd);
        int i3 = f234 + 19;
        f233 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        return adInfoM566;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ String m560(ImpressionData impressionData) {
        int i = f234 + 105;
        f233 = i % 128;
        int i2 = i % 2;
        String strM580 = m580(impressionData);
        int i3 = f233 + 77;
        f234 = i3 % 128;
        if ((i3 % 2 == 0 ? '-' : 'Y') == 'Y') {
            return strM580;
        }
        int i4 = 78 / 0;
        return strM580;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ String m567(AdInfo adInfo) {
        int i = f233 + 81;
        f234 = i % 128;
        int i2 = i % 2;
        String strM579 = m579(adInfo);
        int i3 = f233 + 43;
        f234 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return strM579;
        }
        int i4 = 67 / 0;
        return strM579;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ int m573(Reward reward) {
        int i = f233 + 15;
        f234 = i % 128;
        boolean z = i % 2 != 0;
        int iM555 = m555(reward);
        if (!z) {
            int i2 = 73 / 0;
        }
        int i3 = f233 + 123;
        f234 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return iM555;
        }
        int i4 = 95 / 0;
        return iM555;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ AdInfo m577(InterstitialAd interstitialAd) {
        int i = f233 + 33;
        f234 = i % 128;
        int i2 = i % 2;
        AdInfo adInfoM559 = m559(interstitialAd);
        int i3 = f233 + 41;
        f234 = i3 % 128;
        if ((i3 % 2 == 0 ? 'P' : 'X') != 'P') {
            return adInfoM559;
        }
        int i4 = 37 / 0;
        return adInfoM559;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ MediaFile m557(VideoAd videoAd) {
        int i = f233 + 119;
        f234 = i % 128;
        if ((i % 2 == 0 ? (char) 24 : (char) 21) == 24) {
            m578(videoAd);
            throw null;
        }
        MediaFile mediaFileM578 = m578(videoAd);
        int i2 = f233 + 1;
        f234 = i2 % 128;
        if ((i2 % 2 == 0 ? '(' : 'I') == 'I') {
            return mediaFileM578;
        }
        int i3 = 88 / 0;
        return mediaFileM578;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ void m564(BannerAdView bannerAdView, BannerAdEventListener bannerAdEventListener) {
        int i = f233 + 73;
        f234 = i % 128;
        boolean z = i % 2 == 0;
        m581(bannerAdView, bannerAdEventListener);
        if (z) {
            int i2 = 91 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ String m568(Reward reward) {
        int i = f233 + 33;
        f234 = i % 128;
        int i2 = i % 2;
        String strM561 = m561(reward);
        int i3 = f233 + 49;
        f234 = i3 % 128;
        int i4 = i3 % 2;
        return strM561;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ String m574(VideoAd videoAd) {
        int i = f233 + 95;
        f234 = i % 128;
        int i2 = i % 2;
        String strM570 = m570(videoAd);
        int i3 = f233 + 111;
        f234 = i3 % 128;
        if ((i3 % 2 == 0 ? '-' : '\'') == '\'') {
            return strM570;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ void m582(InterstitialAd interstitialAd, InterstitialAdEventListener interstitialAdEventListener) {
        int i = f234 + 13;
        f233 = i % 128;
        int i2 = i % 2;
        m572(interstitialAd, interstitialAdEventListener);
        int i3 = f233 + 119;
        f234 = i3 % 128;
        int i4 = i3 % 2;
    }

    public cj(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ String m558(MediaFile mediaFile) {
        int i = f234 + 47;
        f233 = i % 128;
        int i2 = i % 2;
        String strM569 = m569(mediaFile);
        int i3 = f233 + 9;
        f234 = i3 % 128;
        int i4 = i3 % 2;
        return strM569;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m571(VideoController videoController, VideoEventListener videoEventListener) {
        int i = f233 + 67;
        f234 = i % 128;
        int i2 = i % 2;
        m575(videoController, videoEventListener);
        int i3 = f234 + 69;
        f233 = i3 % 128;
        if ((i3 % 2 != 0 ? '[' : (char) 16) != '[') {
            return;
        }
        int i4 = 13 / 0;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ void m576(RewardedAd rewardedAd, RewardedAdEventListener rewardedAdEventListener) {
        int i = f233 + 15;
        f234 = i % 128;
        int i2 = i % 2;
        m565(rewardedAd, rewardedAdEventListener);
        int i3 = f233 + 45;
        f234 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Map<String, bg.b> m583() {
        HashMap map = new HashMap();
        map.put(m562("⳦峗첓籙\uec29ᰫ距㶍국\udd03䴛", 28723 - Color.alpha(0)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.4
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m593(List<Object> list, ch chVar) {
                return cj.m567((AdInfo) list.get(0));
            }
        });
        map.put(m563(true, new int[]{120, 10, 143, 8}, "\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001").intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.7
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m596(List<Object> list, ch chVar) {
                return cj.m560((ImpressionData) list.get(0));
            }
        });
        map.put(m562("Ⳳ꿿⫃ꖆ₄ꍢ㹆륓㐜뜄㏪軆\u09b1蒒ޒ艧ᵅ頯ᬉ韥ዯ", AndroidCharacter.getMirror('0') + 33515).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.8
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m597(List<Object> list, ch chVar) {
                cj.m571((VideoController) list.get(0), (VideoEventListener) list.get(1));
                return null;
            }
        });
        map.put(m562("⳦䤇\ue733ᵡ뭣톝侧\ue5d1ϫ렉혫䰩\uea51o뺊풠狸\ue8fcԑꌷ", TextUtils.indexOf("", "", 0, 0) + 26083).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.6
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m595(List<Object> list, ch chVar) {
                return cj.m577((InterstitialAd) list.get(0));
            }
        });
        map.put(m562("⳦䥩\ue7efᱴ뫐휷䶮\uea28\u008d봵\udb6e燡\uee68ӆꅃ", (ViewConfiguration.getLongPressTimeout() >> 16) + 25997).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.10
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m587(List<Object> list, ch chVar) {
                return Integer.valueOf(cj.m573((Reward) list.get(0)));
            }
        });
        map.put(m562("⳦ꃃ㒻袦ᱸ逵搊梨䷝솊啾⥜봰", 35879 - KeyEvent.keyCodeFromString("")).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.9
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m598(List<Object> list, ch chVar) {
                return cj.m568((Reward) list.get(0));
            }
        });
        map.put(m562("⳦ᶛ下뢮\ue918\udb8dК皊ꜝ醓숓ವ紑꾻頝쪖㬞", TextUtils.indexOf("", "", 0, 0) + 12671).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.14
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m589(List<Object> list, ch chVar) {
                return cj.m556((RewardedAd) list.get(0));
            }
        });
        map.put(m563(false, new int[]{TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 26, 0, 5}, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000").intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.15
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m590(List<Object> list, ch chVar) {
                cj.m576((RewardedAd) list.get(0), (RewardedAdEventListener) list.get(1));
                return null;
            }
        });
        map.put(m562("Ⳳ\uf7d5骗뵛䀫欀࿂튤\uf57a題ꌂ䟮檤ඝ큃ײַ鿵ꊅ䖅桇㌻ퟰ\ufafb鶏ꁪ䬼渞㋄햸\uf87e", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 56113).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.13
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m588(List<Object> list, ch chVar) {
                cj.m582((InterstitialAd) list.get(0), (InterstitialAdEventListener) list.get(1));
                return null;
            }
        });
        map.put(m563(false, new int[]{156, 15, 0, 9}, "\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001").intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.3
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m592(List<Object> list, ch chVar) {
                return cj.m558((MediaFile) list.get(0));
            }
        });
        map.put(m562("⳦㍁Ꮏ爸剼닜鄺\uf16d퇨〨Ⴞ烳坙랉韦\uf66c횸㔘ᕾ", Color.argb(0, 0, 0, 0) + 8101).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.2
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m591(List<Object> list, ch chVar) {
                return cj.m557((VideoAd) list.get(0));
            }
        });
        map.put(m563(true, new int[]{171, 14, 68, 3}, null).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.1
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m586(List<Object> list, ch chVar) {
                return cj.m574((VideoAd) list.get(0));
            }
        });
        map.put(m562("Ⳳٝ禇골蘄沈ⲹ߫礻걁蟟路ⱛށ竱갢蝝瑱ⷰݎ窐귂蜂𤋮", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 10937).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.5
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m594(List<Object> list, ch chVar) {
                cj.m564((BannerAdView) list.get(0), (BannerAdEventListener) list.get(1));
                return null;
            }
        });
        int i = f234 + 19;
        f233 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
        return map;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m585() {
        String libraryVersion;
        int i = f234 + 11;
        f233 = i % 128;
        if (!(i % 2 != 0)) {
            libraryVersion = MobileAds.getLibraryVersion();
        } else {
            libraryVersion = MobileAds.getLibraryVersion();
            int i2 = 97 / 0;
        }
        int i3 = f233 + 119;
        f234 = i3 % 128;
        int i4 = i3 % 2;
        return libraryVersion;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int m555(Reward reward) {
        int i = f233 + 63;
        f234 = i % 128;
        char c = i % 2 == 0 ? (char) 24 : (char) 7;
        int amount = reward.getAmount();
        if (c != 7) {
            int i2 = 12 / 0;
        }
        return amount;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m575(VideoController videoController, VideoEventListener videoEventListener) {
        int i = f233 + 51;
        f234 = i % 128;
        int i2 = i % 2;
        videoController.setVideoEventListener(videoEventListener);
        int i3 = f234 + 3;
        f233 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m579(AdInfo adInfo) {
        int i = f234 + 67;
        f233 = i % 128;
        int i2 = i % 2;
        String adUnitId = adInfo.getAdUnitId();
        int i3 = f233 + 121;
        f234 = i3 % 128;
        if ((i3 % 2 == 0 ? (char) 5 : 'c') != 5) {
            return adUnitId;
        }
        int i4 = 86 / 0;
        return adUnitId;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0056 */
    /* JADX WARN: Code duplicated, block: B:112:0x02ea */
    /* JADX WARN: Code duplicated, block: B:52:0x017f */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m584(String str) {
        byte b = 6;
        switch (str.hashCode()) {
            case -1850459313:
                if (!str.equals(m562("ⳓ䖁︼\u10cf襧∜", ExpandableListView.getPackedPositionChild(0L) + 26982).intern())) {
                    b = -1;
                } else {
                    int i = f233 + 55;
                    f234 = i % 128;
                    b = !(i % 2 == 0) ? (byte) 14 : (byte) 51;
                }
                break;
            case -1836618638:
                if (!str.equals(m563(true, new int[]{0, 10, 0, 8}, "\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001").intern())) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case -1666698098:
                if (!str.equals(m563(true, new int[]{10, 9, 67, 6}, null).intern())) {
                    b = -1;
                } else {
                    int i2 = f234 + 39;
                    f233 = i2 % 128;
                    int i3 = i2 % 2;
                }
                break;
            case -1401317165:
                if (!str.equals(m563(false, new int[]{46, 18, 172, 12}, "\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000").intern())) {
                    b = -1;
                } else {
                    int i4 = f233 + 85;
                    f234 = i4 % 128;
                    b = i4 % 2 != 0 ? (byte) 10 : (byte) 121;
                }
                break;
            case -1338246468:
                if (!str.equals(m562("Ⳣ㾭੪ᕦ懴䲯彽ꨰ뛼膢\uec31－쯊횄⅂ఀᣔ毜癖䄜귎룐謡韥\ue2a7쵤\ud82aⓢ㟻ɔ洺秲䒏均ꈕ軩馉\ue478\uf71a쏑⺎", TextUtils.indexOf((CharSequence) "", '0', 0) + 4932).intern())) {
                    b = -1;
                } else {
                    int i5 = f233 + 29;
                    f234 = i5 % 128;
                    b = i5 % 2 != 0 ? (byte) 8 : (byte) 31;
                }
                break;
            case -1139615429:
                if (!str.equals(m562("Ⳣˣ烶Ꚉ铌쪡㢡溾岌늌\ue02d홣Ѳ穊ꡞ鸮찴≲ည䘒뗶\uebbe\ud9fc࿅緔厩膼\uf7b0◃᮹䥣뽓\ued42썘ㅒ朰唼謔烙", 11789 - Color.argb(0, 0, 0, 0)).intern())) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case -1115843213:
                if ((str.equals(m562("Ⳉ髥䃣\u0ee8\uf4c0ꋟ棄훗鲦䪾ゟﺃ꒙ን", 46602 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern()) ? ']' : '\t') == ']') {
                    int i6 = f233 + 13;
                    f234 = i6 % 128;
                    if (!(i6 % 2 == 0)) {
                        b = 5;
                    } else {
                        b = 3;
                    }
                } else {
                    b = -1;
                }
                break;
            case -650052115:
                if (!str.equals(m563(false, new int[]{87, 23, 132, 0}, "\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001").intern())) {
                    b = -1;
                } else {
                    int i7 = f234 + 107;
                    f233 = i7 % 128;
                    b = i7 % 2 == 0 ? (byte) 17 : (byte) 55;
                }
                break;
            case -610771047:
                if (!str.equals(m563(true, new int[]{110, 10, 0, 6}, "\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001").intern())) {
                    b = -1;
                } else {
                    b = 20;
                }
                break;
            case -609786639:
                if ((str.equals(m562("ⳓ\u0a7f懀弱뚟\uede2쭆⋘᠘瞖", 9883 - View.resolveSize(0, 0)).intern()) ? 'O' : (char) 28) == 'O') {
                    b = 15;
                } else {
                    b = -1;
                }
                break;
            case -572702516:
                if ((str.equals(m562("Ⳁ䋌\uf081暟鑔ਹ렒\u2fed嶽", 28200 - ExpandableListView.getPackedPositionChild(0L)).intern()) ? (char) 24 : (char) 21) == 24) {
                    b = 3;
                } else {
                    b = -1;
                }
                break;
            case -564429827:
                if (!(str.equals(m563(false, new int[]{64, 23, 107, 9}, "\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001").intern()) ? false : true)) {
                    int i8 = f234 + 31;
                    f233 = i8 % 128;
                    int i9 = i8 % 2;
                    b = 16;
                } else {
                    b = -1;
                }
                break;
            case -150968480:
                if ((str.equals(m562("Ⳍ⤿❓㵹㮌ㆀ࿊Аȼ", 1499 - TextUtils.getOffsetAfter("", 0)).intern()) ? 'I' : (char) 6) == 6) {
                    b = -1;
                } else {
                    int i10 = f233 + 87;
                    f234 = i10 % 128;
                    int i11 = i10 % 2;
                    b = 18;
                }
                break;
            case 308060116:
                if (!str.equals(m563(false, new int[]{19, 12, 0, 0}, "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000").intern())) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case 320151695:
                if (!str.equals(m562("Ⳉ辜樓욽ꄿ᷍\uf847响㝭鏣亞⤜薤怲", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 41842).intern())) {
                    b = -1;
                } else {
                    b = 12;
                }
                break;
            case 871099991:
                if (!str.equals(m563(false, new int[]{31, 15, 0, 2}, "\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000").intern())) {
                    b = -1;
                } else {
                    b = 9;
                }
                break;
            case 957243679:
                if (!str.equals(m562("ⳃ牅醥㜀噰\uf5caᬞ멦\ud9ec缺麖㷸䍉\ue2acǮꝙ욥搑譵⫛䠗", 24229 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern())) {
                    b = -1;
                } else {
                    int i12 = f233 + 79;
                    f234 = i12 % 128;
                    int i13 = i12 % 2;
                    b = 11;
                }
                break;
            case 1228411167:
                if (!str.equals(m562("Ⳉ䱲\uedcfള꺇쿣潛袣⠝䥭\ueac2\u0a52ꮜ쬜摒藄┴䚂\ue7ffݪꂬ쀓憋苿≗䎱\ue301", ((Process.getThreadPriority(0) + 20) >> 6) + 24733).intern())) {
                    b = -1;
                } else {
                    b = 13;
                }
                break;
            case 1955530641:
                if (str.equals(m562("Ⳁᾢ䩆딺\ue1fbⲍ", 13127 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern()) ? false : true) {
                    b = -1;
                } else {
                    int i14 = f233 + 21;
                    f234 = i14 % 128;
                    if (i14 % 2 != 0) {
                        b = 2;
                    } else {
                        b = 4;
                    }
                }
                break;
            case 1955869213:
                if (!str.equals(m562("Ⳁ\uf15a鞫뗅娍硟", Process.getGidForName("") + 56768).intern())) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case 2117435870:
                if (!str.equals(m562("ⳗ秃蚳퍥硂蔗폧", 21803 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern())) {
                    b = -1;
                } else {
                    b = 19;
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
                return AdInfo.class;
            case 3:
                return AdRequest.class;
            case 4:
                return AdType.class;
            case 5:
                return ImpressionData.class;
            case 6:
                return MobileAds.class;
            case 7:
            case 8:
                return BannerAdView.class;
            case 9:
                return VideoController.class;
            case 10:
                return VideoEventListener.class;
            case 11:
                return BannerAdEventListener.class;
            case 12:
                return InterstitialAd.class;
            case 13:
                return InterstitialAdEventListener.class;
            case 14:
                return Reward.class;
            case 15:
                return RewardedAd.class;
            case 16:
                return RewardedAdEventListener.class;
            case 17:
                return VideoAdPlaybackListener.class;
            case 18:
                return MediaFile.class;
            case 19:
                return VideoAd.class;
            case 20:
                return RewardData.class;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m580(ImpressionData impressionData) {
        int i = f233 + 59;
        f234 = i % 128;
        char c = i % 2 == 0 ? 'X' : ' ';
        String rawData = impressionData.getRawData();
        if (c == 'X') {
            int i2 = 14 / 0;
        }
        return rawData;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static MediaFile m578(VideoAd videoAd) {
        int i = f233 + 87;
        f234 = i % 128;
        if (i % 2 != 0) {
            return videoAd.getMediaFile();
        }
        videoAd.getMediaFile();
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m581(BannerAdView bannerAdView, BannerAdEventListener bannerAdEventListener) {
        int i = f234 + 9;
        f233 = i % 128;
        char c = i % 2 != 0 ? '&' : 'G';
        bannerAdView.setBannerAdEventListener(bannerAdEventListener);
        if (c != '&') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static AdInfo m559(InterstitialAd interstitialAd) {
        int i = f234 + 115;
        f233 = i % 128;
        int i2 = i % 2;
        AdInfo info = interstitialAd.getInfo();
        int i3 = f233 + 75;
        f234 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return info;
        }
        int i4 = 59 / 0;
        return info;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m561(Reward reward) {
        int i = f233 + 67;
        f234 = i % 128;
        if (i % 2 == 0) {
            reward.getType();
            throw null;
        }
        String type = reward.getType();
        int i2 = f234 + 65;
        f233 = i2 % 128;
        int i3 = i2 % 2;
        return type;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m565(RewardedAd rewardedAd, RewardedAdEventListener rewardedAdEventListener) {
        int i = f234 + 35;
        f233 = i % 128;
        int i2 = i % 2;
        rewardedAd.setAdEventListener(rewardedAdEventListener);
        int i3 = f233 + 89;
        f234 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m563(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (h.ﾒ) {
            int i = iArr[0];
            int i2 = iArr[1];
            int i3 = iArr[2];
            int i4 = iArr[3];
            char[] cArr = new char[i2];
            System.arraycopy(f232, i, cArr, 0, i2);
            if (bArr != null) {
                char[] cArr2 = new char[i2];
                h.ﾇ = 0;
                char c = 0;
                while (true) {
                    int i5 = h.ﾇ;
                    if (i5 >= i2) {
                        break;
                    }
                    if (bArr[i5] == 1) {
                        cArr2[i5] = (char) (((cArr[i5] << 1) + 1) - c);
                    } else {
                        cArr2[i5] = (char) ((cArr[i5] << 1) - c);
                    }
                    c = cArr2[i5];
                    h.ﾇ = i5 + 1;
                }
                cArr = cArr2;
            }
            if (i4 > 0) {
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr, 0, cArr3, 0, i2);
                int i6 = i2 - i4;
                System.arraycopy(cArr3, 0, cArr, i6, i4);
                System.arraycopy(cArr3, i4, cArr, 0, i6);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                h.ﾇ = 0;
                while (true) {
                    int i7 = h.ﾇ;
                    if (i7 >= i2) {
                        break;
                    }
                    cArr4[i7] = cArr[(i2 - i7) - 1];
                    h.ﾇ = i7 + 1;
                }
                cArr = cArr4;
            }
            if (i3 > 0) {
                h.ﾇ = 0;
                while (true) {
                    int i8 = h.ﾇ;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr[i8] = (char) (cArr[i8] - iArr[2]);
                    h.ﾇ = i8 + 1;
                }
            }
            str2 = new String(cArr);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static AdInfo m566(RewardedAd rewardedAd) {
        int i = f233 + 15;
        f234 = i % 128;
        int i2 = i % 2;
        AdInfo info = rewardedAd.getInfo();
        int i3 = f233 + 3;
        f234 = i3 % 128;
        int i4 = i3 % 2;
        return info;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static void m572(InterstitialAd interstitialAd, InterstitialAdEventListener interstitialAdEventListener) {
        int i = f234 + 99;
        f233 = i % 128;
        boolean z = i % 2 == 0;
        interstitialAd.setAdEventListener(interstitialAdEventListener);
        if (!z) {
            throw null;
        }
        int i2 = f234 + 111;
        f233 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m569(MediaFile mediaFile) {
        int i = f233 + 19;
        f234 = i % 128;
        if ((i % 2 == 0 ? '\\' : 'D') == '\\') {
            mediaFile.getUrl();
            throw null;
        }
        String url = mediaFile.getUrl();
        int i2 = f233 + 23;
        f234 = i2 % 128;
        int i3 = i2 % 2;
        return url;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m570(VideoAd videoAd) {
        int i = f234 + 67;
        f233 = i % 128;
        int i2 = i % 2;
        String info = videoAd.getInfo();
        int i3 = f234 + 111;
        f233 = i3 % 128;
        if (!(i3 % 2 != 0)) {
            return info;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m562(String str, int i) {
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
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f231);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }
}
