package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.android.material.button.MaterialButton;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import tv.superawesome.lib.samodelspace.saad.SAAd;
import tv.superawesome.lib.samodelspace.saad.SACreative;
import tv.superawesome.lib.samodelspace.saad.SACreativeFormat;
import tv.superawesome.lib.samodelspace.saad.SADetails;
import tv.superawesome.lib.samodelspace.saad.SAMedia;
import tv.superawesome.lib.samodelspace.saad.SAResponse;
import tv.superawesome.lib.samodelspace.vastad.SAVASTAd;
import tv.superawesome.lib.samodelspace.vastad.SAVASTMedia;
import tv.superawesome.lib.sawebplayer.SAWebPlayer;
import tv.superawesome.lib.sawebplayer.SAWebView;
import tv.superawesome.sdk.publisher.AwesomeAds;
import tv.superawesome.sdk.publisher.SABannerAd;
import tv.superawesome.sdk.publisher.SAEvent;
import tv.superawesome.sdk.publisher.SAInterface;
import tv.superawesome.sdk.publisher.SAInterstitialAd;
import tv.superawesome.sdk.publisher.SAVersion;
import tv.superawesome.sdk.publisher.SAVideoActivity;
import tv.superawesome.sdk.publisher.SAVideoAd;
import tv.superawesome.sdk.publisher.SAVideoClick;
import tv.superawesome.sdk.publisher.managed.AdViewJavaScriptBridge;
import tv.superawesome.sdk.publisher.managed.SACustomWebView;
import tv.superawesome.sdk.publisher.managed.SAManagedAdActivity;
import tv.superawesome.sdk.publisher.managed.SAManagedAdView;
import tv.superawesome.sdk.publisher.video.AdVideoPlayerControllerView;
import tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayer;
import tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayerController;
import tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayerControllerView;
import tv.superawesome.sdk.publisher.videoPlayer.VideoPlayerActivity;
import tv.superawesome.sdk.publisher.videoPlayer.VideoPlayerController;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cf extends bg {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f201 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f202 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f203 = 5209044412513079143L;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f204 = 42212;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f205 = 16085;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f206 = 56041;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f207 = 33343;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m191(SABannerAd sABannerAd, SAInterface sAInterface) {
        int i = f202 + 9;
        f201 = i % 128;
        int i2 = i % 2;
        m193(sABannerAd, sAInterface);
        int i3 = f202 + 17;
        f201 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static JSONObject m192(SAAd sAAd) {
        int i = f202 + 73;
        f201 = i % 128;
        if (i % 2 == 0) {
            return sAAd.writeToJson();
        }
        sAAd.writeToJson();
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Map<String, bg.b> m195() {
        HashMap map = new HashMap();
        map.put(m190("ꍁ᮫㜖㷻凖ꤢ瘰ᏸ渵沟酗ྸ\uddbe舶", 13 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.1
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m198(List<Object> list, ch chVar) {
                return cf.m189((SAAd) list.get(0));
            }
        });
        map.put(m194("伀풳硱鰢⇊䕶\ue924ໟ銮㘺寁ﾕ꣮͘첬偖\uf412᧔", TextUtils.getCapsMode("", 0, 0) + 39857).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.4
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m200(List<Object> list, ch chVar) {
                return cf.m187();
            }
        });
        map.put(m190("䓩䕖\udf12҅\u245a㈾侟狪깣⭇逍鱱湄匭侟狪⌧텫", (ViewConfiguration.getLongPressTimeout() >> 16) + 17).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cf.3
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m199(List<Object> list, ch chVar) {
                cf.m191((SABannerAd) list.get(0), (SAInterface) list.get(1));
                return null;
            }
        });
        int i = f202 + 25;
        f201 = i % 128;
        int i2 = i % 2;
        return map;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m197() {
        int i = f201 + 115;
        f202 = i % 128;
        int i2 = i % 2;
        try {
            String sDKVersionNumber = SAVersion.getSDKVersionNumber();
            int i3 = f202 + 23;
            f201 = i3 % 128;
            int i4 = i3 % 2;
            return sDKVersionNumber;
        } catch (Throwable unused) {
            return hr.ﻛ().ﾒ().ｋ(SAVersion.class, m190("ッ螳䧗櫖㚃伣瘣\u1fdc庡ퟧ琨穤", (ViewConfiguration.getKeyRepeatDelay() >> 16) + 12).intern());
        }
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static /* synthetic */ SAInterface m187() {
        int i = f201 + 35;
        f202 = i % 128;
        int i2 = i % 2;
        SAInterface sAInterfaceM188 = m188();
        int i3 = f202 + 57;
        f201 = i3 % 128;
        int i4 = i3 % 2;
        return sAInterfaceM188;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static SAInterface m188() {
        int i = f201 + 91;
        f202 = i % 128;
        int i2 = i % 2;
        SAInterface listener = SAVideoAd.getListener();
        int i3 = f202 + 35;
        f201 = i3 % 128;
        int i4 = i3 % 2;
        return listener;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ JSONObject m189(SAAd sAAd) {
        int i = f202 + 1;
        f201 = i % 128;
        int i2 = i % 2;
        JSONObject jSONObjectM192 = m192(sAAd);
        int i3 = f201 + 23;
        f202 = i3 % 128;
        int i4 = i3 % 2;
        return jSONObjectM192;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m193(SABannerAd sABannerAd, SAInterface sAInterface) {
        int i = f201 + 89;
        f202 = i % 128;
        boolean z = i % 2 != 0;
        sABannerAd.setListener(sAInterface);
        if (!z) {
            throw null;
        }
        int i2 = f202 + 1;
        f201 = i2 % 128;
        if (i2 % 2 == 0) {
        } else {
            throw null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:109:0x02fc */
    /* JADX WARN: Code duplicated, block: B:156:0x04a6 */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m196(String str) {
        byte b;
        switch (str.hashCode()) {
            case -1959951430:
                if (!str.equals(m190("钹ṫ\u0892鲢ḯ揹㎂ᛈㅫ횤兠멊ᔲ犭遀厤蘝佇륐\uee90梙毼篕\ufddf쯇⣷ؕꝝ", 26 - TextUtils.lastIndexOf("", '0')).intern())) {
                    b = -1;
                } else {
                    b = 16;
                }
                break;
            case -1855458488:
                if (!str.equals(m194("伮Ἤ\uef34뽔ྲྀ\udf99꾙翀쿮鸛渠㸪蹸幱⺟ﺠ仅ụ\ued01봬െ\udd74굏綕춺鷅淙㰁谸屚Ɽﲊ䲢Შ", (ViewConfiguration.getTouchSlop() >> 8) + 20509).intern())) {
                    b = -1;
                } else {
                    b = 10;
                }
                break;
            case -1788589794:
                if (!str.equals(m194("伦㼜꼏ὓ轾羋\uef97忟쿩븑⸂鹑\u0e61ﺝ溥\udec2仕㴚괠ᵎ赬綉", TextUtils.getCapsMode("", 0, 0) + 28703).intern())) {
                    b = -1;
                } else {
                    b = 21;
                }
                break;
            case -1718372116:
                if (!str.equals(m194("伴\uee91ౌꨴ짞枚蕙", 41399 - ((Process.getThreadPriority(0) + 20) >> 6)).intern())) {
                    b = -1;
                } else {
                    int i = f202 + 65;
                    f201 = i % 128;
                    int i2 = i % 2;
                    b = 35;
                }
                break;
            case -1711491530:
                if (!str.equals(m190("❮䟁헽ᶿ쭬\ue714\udf6f굸", 7 - (ViewConfiguration.getTouchSlop() >> 8)).intern())) {
                    b = -1;
                } else {
                    b = 31;
                }
                break;
            case -1305374924:
                if (!str.equals(m190("谱齂襨滚퐟덦鋬㺟䑠\ue0df㯟䝕㘽\ueec6⽗\u2d6b熂썸ഐནဎ◷\uf252霷逍鱱晽쇔బ欅䧋\uf700ꚺ䎎罖警旔줽❮䟁猆熖ꚺ䎎罖警⌊\ue10c⌊\ue10c뀵嵙汍ൕ凖ꤢ쏟뒠", 58 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern())) {
                    b = -1;
                } else {
                    b = 19;
                }
                break;
            case -1292741795:
                if (!str.equals(m194("伴譇쟳ȅ庰髖할ᆤ", 50273 - ExpandableListView.getPackedPositionGroup(0L)).intern())) {
                    b = -1;
                } else {
                    int i3 = f202 + 69;
                    f201 = i3 % 128;
                    int i4 = i3 % 2;
                    b = 25;
                }
                break;
            case -1246480821:
                if (!str.equals(m190("\u0892鲢ḯ揹㎂ᛈㅫ횤兠멊ũઞ뀵嵙汍ൕ凖ꤢ쏟뒠", Drawable.resolveOpacity(0, 0) + 19).intern())) {
                    b = -1;
                } else {
                    b = 13;
                }
                break;
            case -983382056:
                if (!str.equals(m190("\u0892鲢ḯ揹㎂ᛈㅫ횤兠멊ᔲ犭遀厤蘝佇륐\uee90梙毼⌧텫", 22 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern())) {
                    b = -1;
                } else {
                    int i5 = f202 + 7;
                    f201 = i5 % 128;
                    int i6 = i5 % 2;
                    b = 15;
                }
                break;
            case -926853969:
                if (!str.equals(m190("❮䟁딃벹峘䰈遀厤䓩䕖", 10 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern())) {
                    b = -1;
                } else {
                    b = 32;
                }
                break;
            case -877887884:
                if (!str.equals(m194("伮\ue70aὸ랲\uefeeد빕횖ໞꔍ\udd4c疜균엷簳鑦첥擣鬭㍪殞菂㨣剃誊⋓", View.MeasureSpec.getMode(0) + 43067).intern())) {
                    b = -1;
                } else {
                    b = 9;
                }
                break;
            case -844831949:
                if (!str.equals(m194("伮\uf85c⇔楄銶\uda29ι䳰\uf46e㷋敀꺺", 46957 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern())) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            case -499959157:
                if ((str.equals(m190("❮䟁ᰠ꿖湄匭倬ﳟ\uee3d䅏ༀঅ", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 10).intern()) ? '2' : '@') == '2') {
                    b = 33;
                } else {
                    b = -1;
                }
                break;
            case -279114759:
                if (!str.equals(m190("谱齂襨滚퐟덦鋬㺟䑠\ue0df㯟䝕㘽\ueec6⽗\u2d6b熂썸ഐནဎ◷\uf252霷逍鱱晽쇔బ欅祚ꍹḯ揹㎂ᛈㅫ횤兠멊బ欅\u0892鲢ḯ揹㎂ᛈㅫ횤兠멊ũઞ뀵嵙汍ൕ凖ꤢ쏟뒠", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 61).intern())) {
                    b = -1;
                } else {
                    b = 14;
                }
                break;
            case -258874416:
                if (!str.equals(m194("伴궝詇\ue73f엯⊥Ὢ簻嫛", TextUtils.lastIndexOf("", '0', 0) + 58044).intern())) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case 2537233:
                if (!str.equals(m194("伴臯튴⍘", 52937 - KeyEvent.keyCodeFromString("")).intern())) {
                    b = -1;
                } else {
                    b = 27;
                }
                break;
            case 102107741:
                if (str.equals(m190("❮䟁ᰠ꿖湄匭怒黦甩盄甩盄㾺猪钹ṫ", 16 - View.combineMeasuredStates(0, 0)).intern()) ? false : true) {
                    b = -1;
                } else {
                    int i7 = f201 + 3;
                    f202 = i7 % 128;
                    if (i7 % 2 != 0) {
                        b = 4;
                    } else {
                        b = 3;
                    }
                }
                break;
            case 347965699:
                if (!str.equals(m190("祔몆ꄒ먩疴\ue1f5冦ꋥ叱郛鋬㺟鱍띷쪫\uf4d5\uef2f榼Ḁ頖鋬㺟欳㧹뽬⥍祻ꄞ鋬㺟", 29 - Process.getGidForName("")).intern())) {
                    b = -1;
                } else {
                    b = 12;
                }
                break;
            case 511814123:
                if (!str.equals(m190("❮䟁뛼묰ʼ㰕쯇⣷ؕꝝ", 8 - TextUtils.lastIndexOf("", '0', 0, 0)).intern())) {
                    b = -1;
                } else {
                    b = 23;
                }
                break;
            case 562364207:
                if (!str.equals(m194("伮궬訴\ue8d4앶∙\u0099絀寮뢛锠\uf3aa큸컱⮟ࠠ曅䍥ꀁ麬צּ\ud9f4", 58013 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern())) {
                    b = -1;
                } else {
                    int i8 = f201 + 119;
                    f202 = i8 % 128;
                    b = (i8 % 2 != 0 ? 'G' : '=') == 'G' ? (byte) 11 : (byte) 119;
                }
                break;
            case 690451442:
                if (!str.equals(m194("伦㕪믣‵ꚦ⬝酛៙鱙ʷ蜮ඇ\uf3f9硛ﺩ挴\ue9b5濬푬嫈\udf34䖟쨭끡㛌뭒↨ꘚⱾ鋰", 31337 - (ViewConfiguration.getScrollBarSize() >> 8)).intern())) {
                    b = -1;
                } else {
                    b = 22;
                }
                break;
            case 816054202:
                if (!str.equals(m190("❮䟁봕䇙뽬⥍㘽\ueec6뛼묰ʼ㰕쯇⣷ؕꝝ", View.getDefaultSize(0, 0) + 15).intern())) {
                    b = -1;
                } else {
                    b = 20;
                }
                break;
            case 846064660:
                if (!str.equals(m190("❮䟁ⱬ\uf663斑䠗쑓ꁸ홭\uddfe", TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 10).intern())) {
                    b = -1;
                } else {
                    int i9 = f202 + 55;
                    f201 = i9 % 128;
                    b = i9 % 2 == 0 ? (byte) 30 : (byte) 94;
                }
                break;
            case 912139882:
                if (!str.equals(m190("❮䟁怶\uecbf댽ﺟ헽ᶿ쭬\ue714\udf6f굸", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 10).intern())) {
                    b = -1;
                } else {
                    int i10 = f202 + 111;
                    f201 = i10 % 128;
                    b = i10 % 2 == 0 ? (byte) 26 : (byte) 81;
                }
                break;
            case 947295484:
                if (!str.equals(m190("❮䟁\u0892鲢ḯ揹ꞤY뀵嵙汍ൕ凖ꤢ쏟뒠", ((byte) KeyEvent.getModifierMetaStateMask()) + 16).intern())) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case 1067523235:
                if (!str.equals(m194("伴塑懄ॣዕ㩕쏊\ueb43\uf4bb鰉ꖥ䴻嚐縘ތშ㡾쇴\ue940", (ViewConfiguration.getScrollBarSize() >> 8) + 6007).intern())) {
                    b = -1;
                } else {
                    b = 18;
                }
                break;
            case 1179812605:
                if (!str.equals(m190("谱齂襨滚퐟덦鋬㺟䑠\ue0df㯟䝕㘽\ueec6⽗\u2d6b熂썸ഐནဎ◷\uf252霷逍鱱晽쇔బ欅❮䟁ᰠ꿖湄匭怒黦甩盄甩盄㾺猪钹ṫ", 46 - KeyEvent.normalizeMetaState(0)).intern())) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case 1233891357:
                if (str.equals(m194("伴㪯ꐶ⾎餦ҫ踥禱\ue359滓", Color.blue(0) + 30089).intern())) {
                    b = 28;
                } else {
                    b = -1;
                }
                break;
            case 1635726011:
                if (!str.equals(m194("伴䊍呧昏禯୕ᴊႉ≓㐍잪\ud955", 3499 - TextUtils.getOffsetAfter("", 0)).intern())) {
                    b = -1;
                } else {
                    int i11 = f201 + 115;
                    f202 = i11 % 128;
                    if (i11 % 2 != 0) {
                        b = 2;
                    } else {
                        b = 3;
                    }
                }
                break;
            case 1852615901:
                if (!str.equals(m190("❮䟁偶揍죽雂鋬㺟钹ṫ", 10 - KeyEvent.keyCodeFromString("")).intern())) {
                    b = -1;
                } else {
                    int i12 = f201 + 3;
                    f202 = i12 % 128;
                    int i13 = i12 % 2;
                    b = 34;
                }
                break;
            case 1864912441:
                if (!str.equals(m190("❮䟁猆熖ꚺ䎎罖警⌊\ue10c\uf71c㇃쯇⣷ؕꝝ", 15 - Color.blue(0)).intern())) {
                    b = -1;
                } else {
                    b = 17;
                }
                break;
            case 1888267954:
                if ((str.equals(m194("伓綜⩓\ud8b3蔦돖恌⻎\udb6e觥뚀挛ᆔ\ude23貴뤊柄ᑞ싦輾밓檃\u171b얠\uf236ꃑ浝ᯝ젥\uf6cdꎠ倢Ắ쬮隸ꙏ哲ť쿽ﱵꤙ垛б㊱", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 12940).intern()) ? (char) 22 : (char) 1) == 22) {
                    b = 7;
                } else {
                    b = -1;
                }
                break;
            case 1968274797:
                if ((str.equals(m194("伦ཌྷ쾸踃乼\u0edb촬趭䷫\u0c51", 16478 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern()) ? 'H' : (char) 23) == 'H') {
                    int i14 = f202 + 57;
                    f201 = i14 % 128;
                    int i15 = i14 % 2;
                    b = 0;
                } else {
                    b = -1;
                }
                break;
            case 1976248583:
                if (!str.equals(m194("伮肘큜⇸熦䅅鋁\ue294㉎ϯ厘ꍖ\uf4c7쒛ᐪ旴떒蔰훠⚞", 53161 - TextUtils.indexOf("", "", 0, 0)).intern())) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case 2044807796:
                if ((str.equals(m194("伴⼅轢潼쾎꾩࿁\ueffb三⸹蹿溉캱껍\u0eec\ued1e", TextUtils.lastIndexOf("", '0', 0, 0) + 24612).intern()) ? '6' : '2') == '6') {
                    b = 29;
                } else {
                    b = -1;
                }
                break;
            case 2057982119:
                if ((str.equals(m190("❮䟁뛼묰ͼ\uf4b8ㅫ횤兠멊⌧텫", (KeyEvent.getMaxKeyCode() >> 16) + 11).intern()) ? '\t' : 'G') == 'G') {
                    b = -1;
                } else {
                    b = 24;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return AwesomeAds.class;
            case 1:
                return IVideoPlayer.Listener.class;
            case 2:
                return SAVideoClick.class;
            case 3:
                return SAVideoAd.class;
            case 4:
            case 5:
                return SAInterstitialAd.class;
            case 6:
            case 7:
                return SAVideoActivity.class;
            case 8:
                return IVideoPlayer.class;
            case 9:
                return IVideoPlayerControllerView.class;
            case 10:
                return IVideoPlayerControllerView.Listener.class;
            case 11:
                return IVideoPlayerController.class;
            case 12:
                return IVideoPlayerController.Listener.class;
            case 13:
            case 14:
                return VideoPlayerActivity.class;
            case 15:
                return VideoPlayerController.class;
            case MaterialButton.ICON_GRAVITY_TOP /* 16 */:
                return AdVideoPlayerControllerView.class;
            case 17:
                return SAManagedAdView.class;
            case 18:
            case 19:
                return SAManagedAdActivity.class;
            case 20:
                return SACustomWebView.class;
            case 21:
                return AdViewJavaScriptBridge.class;
            case 22:
                return AdViewJavaScriptBridge.Listener.class;
            case 23:
                return SAWebView.class;
            case 24:
                return SAWebPlayer.class;
            case 25:
                return SAVASTAd.class;
            case 26:
                return SAVASTMedia.class;
            case 27:
                return SAAd.class;
            case 28:
                return SACreative.class;
            case 29:
                return SACreativeFormat.class;
            case 30:
                return SADetails.class;
            case 31:
                return SAMedia.class;
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                return SAResponse.class;
            case 33:
                return SAInterface.class;
            case 34:
                return SABannerAd.class;
            case 35:
                return SAEvent.class;
            default:
                return null;
        }
    }

    public cf(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m194(String str, int i) {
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
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f203);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m190(String str, int i) {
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
                        char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f207)) ^ ((c2 >>> 5) + f206)));
                        cArr3[1] = c3;
                        cArr3[0] = (char) (c2 - (((c3 >>> 5) + f204) ^ ((c3 + i3) ^ ((c3 << 4) + f205))));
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
}
