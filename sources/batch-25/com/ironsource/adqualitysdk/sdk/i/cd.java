package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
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
import com.leaf.library.R$styleable;
import com.vungle.warren.AdActivity;
import com.vungle.warren.AdvertisementPresentationFactory;
import com.vungle.warren.PlayAdCallback;
import com.vungle.warren.Vungle;
import com.vungle.warren.VungleApiClient;
import com.vungle.warren.VungleBanner;
import com.vungle.warren.model.Advertisement;
import com.vungle.warren.model.Placement;
import com.vungle.warren.model.Report;
import com.vungle.warren.persistence.Repository;
import com.vungle.warren.ui.VungleActivity;
import com.vungle.warren.ui.VungleWebViewActivity;
import com.vungle.warren.ui.contract.AdContract;
import com.vungle.warren.ui.contract.LocalAdContract;
import com.vungle.warren.ui.contract.WebAdContract;
import com.vungle.warren.ui.presenter.LocalAdPresenter;
import com.vungle.warren.ui.presenter.MRAIDAdPresenter;
import com.vungle.warren.ui.view.LocalAdView;
import com.vungle.warren.ui.view.MRAIDAdView;
import com.vungle.warren.ui.view.VungleBannerView;
import com.vungle.warren.ui.view.VungleNativeView;
import com.vungle.warren.ui.view.VungleWebClient;
import com.vungle.warren.ui.view.WebViewAPI;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class cd extends bg {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f383 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f384 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f385 = 1302285000612553467L;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f386 = {';', 'V', 'u', 'n', 'g', 'l', 'e', 'A', 'c', 't', 'i', 'v', 'y', 'o', 'm', '.', 'w', 'a', 'r', 'W', 'b', 'P', 'd', 'C', 'k', 'R', 'p', 's', 'L', 'M', 'I', 'D', 'F', 'B', 'N', '<'};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f387 = 6;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f388;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static Map<String, String> m422(Advertisement advertisement) {
        int i = f383 + 61;
        f384 = i % 128;
        if ((i % 2 != 0 ? (char) 1 : ',') != 1) {
            return advertisement.getDownloadableUrls();
        }
        advertisement.getDownloadableUrls();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m423(Advertisement advertisement) {
        int i = f384 + 63;
        f383 = i % 128;
        int i2 = i % 2;
        String campaign = advertisement.getCampaign();
        int i3 = f384 + 53;
        f383 = i3 % 128;
        int i4 = i3 % 2;
        return campaign;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ Placement m427(Repository repository, String str) {
        int i = f384 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
        f383 = i % 128;
        if ((i % 2 == 0 ? ' ' : 'D') != ' ') {
            return m425(repository, str);
        }
        m425(repository, str);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ Map m430(Advertisement advertisement) {
        int i = f383 + 1;
        f384 = i % 128;
        int i2 = i % 2;
        Map<String, String> mapM422 = m422(advertisement);
        int i3 = f383 + 37;
        f384 = i3 % 128;
        if ((i3 % 2 != 0 ? '1' : 'F') != '1') {
            return mapM422;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ String m432(Advertisement advertisement) {
        int i = f384 + 65;
        f383 = i % 128;
        if (!(i % 2 != 0)) {
            m423(advertisement);
            throw null;
        }
        String strM423 = m423(advertisement);
        int i2 = f384 + 17;
        f383 = i2 % 128;
        if ((i2 % 2 == 0 ? 'E' : 'D') == 'D') {
            return strM423;
        }
        int i3 = 96 / 0;
        return strM423;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Map<String, bg.b> m434() {
        HashMap map = new HashMap();
        map.put(m429((byte) (TextUtils.getCapsMode("", 0, 0) + 28), "\u0000\n\u000f\u001b\u000b\u0017\t\u0007\f\b\t\u000f", (ViewConfiguration.getWindowTouchSlop() >> 8) + 12).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cd.1
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m438(List<Object> list, ch chVar) {
                return cd.m427((Repository) list.get(0), (String) list.get(1));
            }
        });
        map.put(m424("\ue3fcᾍ\ue395\uda07Ⱥ봅龸\ueaa5桳ㄏ\u0b8b皓\uf44dꔨ螠ʉ䁝奖", Drawable.resolveOpacity(0, 0) + 1).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cd.5
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m442(List<Object> list, ch chVar) {
                return Boolean.valueOf(cd.m431((Placement) list.get(0)));
            }
        });
        map.put(m424("렸鐤롟䪱鳞㚺༳瑮㎰몎鬲\ue871꾋⺒ᜋ鱞ᮘ", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cd.2
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m439(List<Object> list, ch chVar) {
                return cd.m428((Advertisement) list.get(0));
            }
        });
        map.put(m424("采\uf7f8醠诖ꘃ啦칔亱ᩊ\ud972婄튿虶䵌홶", TextUtils.indexOf("", "", 0) + 1).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cd.3
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m440(List<Object> list, ch chVar) {
                return cd.m432((Advertisement) list.get(0));
            }
        });
        map.put(m424("軑殠躶斱臋줾″楾Ւ䔰됽\uf57a饦턒㠛腣\u2d77\u2d73豮ഫꄓ륧ၤ", (ViewConfiguration.getTapTimeout() >> 16) + 1).intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cd.4
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m441(List<Object> list, ch chVar) {
                return cd.m430((Advertisement) list.get(0));
            }
        });
        int i = f384 + 81;
        f383 = i % 128;
        int i2 = i % 2;
        return map;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static String m420() {
        String str;
        int i = f383 + 17;
        f384 = i % 128;
        int i2 = i % 2;
        Class clsM421 = m421();
        hr.ﻛ().ｋ();
        try {
            Iterator it = hr.ﻛ().ｋ().ﾇ(clsM421, ho.ｋ().ﻛ(String.class).ﻛ(8).ﾒ(16).ｋ()).iterator();
            while (true) {
                if (it.hasNext()) {
                    str = (String) ((Field) it.next()).get(null);
                    if (!str.startsWith(m424("\uec25솰\uec73茄沯挾욜萹枥\uef32劧\u181fﮜ笙\udea5氈", 1 - TextUtils.indexOf("", "", 0, 0)).intern())) {
                        int i3 = f383 + R$styleable.AppCompatTheme_textAppearanceListItem;
                        f384 = i3 % 128;
                        if (i3 % 2 == 0) {
                            if (!(!str.startsWith(m424("䄂雲䅔灅\u187a㑼㗝\uf0ec쪂롰ꇣ法嚵ⱈⷯ", KeyEvent.getDeadChar(0, 0) + 1).intern()))) {
                                break;
                            }
                            int i4 = f384 + R$styleable.AppCompatTheme_textAppearanceListItem;
                            f383 = i4 % 128;
                            int i5 = i4 % 2;
                        } else {
                            if (str.startsWith(m424("䄂雲䅔灅\u187a㑼㗝\uf0ec쪂롰ꇣ法嚵ⱈⷯ", 1 << KeyEvent.getDeadChar(0, 1)).intern())) {
                                break;
                            }
                            int i6 = f384 + R$styleable.AppCompatTheme_textAppearanceListItem;
                            f383 = i6 % 128;
                            int i7 = i6 % 2;
                        }
                    } else {
                        break;
                    }
                }
                return null;
            }
            String str2 = str.split(m429((byte) (97 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), "\u009d", Color.argb(0, 0, 0, 0) + 1).intern())[0];
            int i8 = f383 + 9;
            f384 = i8 % 128;
            int i9 = i8 % 2;
            return str2;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static Class m421() {
        Class<VungleApiClient> cls;
        int i = f384 + 83;
        int i2 = i % 128;
        f383 = i2;
        if ((i % 2 == 0 ? '+' : (char) 1) != '+') {
            cls = VungleApiClient.class;
        } else {
            cls = VungleApiClient.class;
            int i3 = 68 / 0;
        }
        int i4 = i2 + 75;
        f384 = i4 % 128;
        int i5 = i4 % 2;
        return cls;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m424(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.ﾒ) {
            char[] cArr2 = f.ﾒ(f385, cArr, i);
            f.ﾇ = 4;
            while (true) {
                int i2 = f.ﾇ;
                if (i2 < cArr2.length) {
                    f.ﻛ = i2 - 4;
                    int i3 = f.ﾇ;
                    cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f385));
                    f.ﾇ++;
                } else {
                    str2 = new String(cArr2, 4, cArr2.length - 4);
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ String m428(Advertisement advertisement) {
        int i = f384 + 95;
        f383 = i % 128;
        if (i % 2 != 0) {
            return m426(advertisement);
        }
        m426(advertisement);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ boolean m431(Placement placement) {
        int i = f384 + 61;
        f383 = i % 128;
        char c = i % 2 == 0 ? (char) 24 : '3';
        boolean zM433 = m433(placement);
        if (c != '3') {
            int i2 = 84 / 0;
        }
        int i3 = f383 + 65;
        f384 = i3 % 128;
        int i4 = i3 % 2;
        return zM433;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m437() {
        int i = f383 + 53;
        f384 = i % 128;
        int i2 = i % 2;
        String str = ﾇ();
        if (str == null) {
            return null;
        }
        int i3 = f383 + 55;
        f384 = i3 % 128;
        String str2 = (i3 % 2 != 0 ? (char) 3 : '^') != 3 ? str.split(m424("鵥૪鵊\uf505縉", (ViewConfiguration.getLongPressTimeout() >> 16) + 1).intern())[1] : str.split(m424("鵥૪鵊\uf505縉", 0 % (ViewConfiguration.getLongPressTimeout() * 70)).intern())[1];
        int i4 = f384 + 5;
        f383 = i4 % 128;
        if (i4 % 2 != 0) {
            return str2;
        }
        throw null;
    }

    public cd(String str) {
        super(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:146:0x049f */
    /* JADX WARN: Code duplicated, block: B:52:0x01a7 */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m435(String str) {
        char c;
        int i = f384 + 97;
        f383 = i % 128;
        byte b = 2;
        int i2 = i % 2;
        char c2 = 21;
        switch (str.hashCode()) {
            case -2075872274:
                if (!str.equals(m429((byte) (26 - View.getDefaultSize(0, 0)), "\u0018\u001a\u0006\u001f\u0001\r\u0017\u0016\u0018\f\u0018\t\t\u000f\f\u0018", (KeyEvent.getMaxKeyCode() >> 16) + 16).intern())) {
                    b = -1;
                } else {
                    int i3 = f384 + 25;
                    f383 = i3 % 128;
                    if (i3 % 2 != 0) {
                        b = 17;
                    } else {
                        b = 9;
                    }
                }
                break;
            case -2012803321:
                if (!(str.equals(m429((byte) (TextUtils.indexOf("", "") + 58), "\u0007\u000e\u000f\u0010\b\u0005\u0004\u0005\u0000\u000b\u0010\u0011\f\u0017\u0018\f\t\u0015\u0004\b\u0011\t\u000b\u0007\u0011\u0010\u0002\u0003\u0004\u0005\u0000\u000b#\u0010\n\u000b\u0006\u0007\u0004\u0007\n\f", (-16777174) - Color.rgb(0, 0, 0)).intern()))) {
                    b = -1;
                } else {
                    b = 32;
                }
                break;
            case -1853707364:
                if (!str.equals(m429((byte) (48 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), "\u0007\u000e\u000f\u0010\b\u0005\u0004\u0005\u0000\u000b\u0010\u0011\f\u0017\u0018\f\t\u0015\u0004\b\u0011\t\u000b\u0007\u0011\u0010\u0002\u0003\u0004\u0005\u0000\u000b#\u000f\u009e\u009e\f\u0018\u0004\u0007\n\f", View.MeasureSpec.getSize(0) + 42).intern())) {
                    b = -1;
                } else {
                    b = 30;
                }
                break;
            case -1850654380:
                if (!str.equals(m424("ڳꍧۡ璠폞ǹㄦ㭀购跴", TextUtils.getTrimmedLength("") + 1).intern())) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            case -1836618638:
                if ((str.equals(m424("䲎㷻䳏竨搟齤㽟貍윖፵ꭼႫ嬢蝑", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern()) ? (char) 7 : '!') == '!') {
                    b = -1;
                } else {
                    b = 26;
                }
                break;
            case -1740904301:
                if (!str.equals(m424("料ᦩ旕┎⻦묽悛왶\uee19㜏\uf488婭爨ꌟ碷", (-16777215) - Color.rgb(0, 0, 0)).intern())) {
                    b = -1;
                } else {
                    b = 13;
                }
                break;
            case -1721428911:
                if (!str.equals(m429((byte) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 4), "\u0002\u0003\u0004\u0005\u0000\u000b", 6 - ExpandableListView.getPackedPositionType(0L)).intern())) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case -1057659822:
                if (!str.equals(m424("\udf55䆣\udf14ᶮꋬ\ue33c堮䩸哋漰찥홂죨יִ䀅ꉋ糥\u074c\uf466⸼\uf096鍭桦먹撬\u1f46ᱣؤ颫ꭅ邾鋡౭㞥ҷỽ聐䎖뢝\ueacf", (ViewConfiguration.getScrollBarSize() >> 8) + 1).intern())) {
                    b = -1;
                } else {
                    b = 25;
                }
                break;
            case -965507231:
                if (!str.equals(m429((byte) (84 - TextUtils.getTrimmedLength("")), "\u0012\u0007\u0013\u0002\u000b\u0007\r\n\u0012!", (ViewConfiguration.getWindowTouchSlop() >> 8) + 10).intern())) {
                    b = -1;
                } else {
                    b = 22;
                }
                break;
            case -899612152:
                if (!str.equals(m429((byte) (124 - Process.getGidForName("")), "\u0007\u000e\u000f\u0010\b\u0005\u0004\u0005\u0000\u000b\u0010\u0011\f\u0017\u0018\f\t\u0015\u0004\b\r\u0003\u0003\u0004\u0005\u0000\u0007\u0012\b\u0012\u0004\u0007\n\f\b\t\n\u000b\u0006\u000b\u0006\u000f", 42 - View.MeasureSpec.getMode(0)).intern())) {
                    b = -1;
                } else {
                    int i4 = f383 + 23;
                    f384 = i4 % 128;
                    int i5 = i4 % 2;
                    b = 4;
                }
                break;
            case -828205665:
                if (!str.equals(m424("﯀獖ﮍ馢ᦛ퇿\udc15\uf123灨巰䠤洐\uec71짠쐛", View.MeasureSpec.getSize(0) + 1).intern())) {
                    b = -1;
                } else {
                    int i6 = f383 + 19;
                    f384 = i6 % 128;
                    if (i6 % 2 == 0) {
                        b = 23;
                    } else {
                        b = 14;
                    }
                }
                break;
            case -747599243:
                if (str.equals(m424("\ue3a3쯀\ue3e2Ӡ喿楟䅕봡校\ue553핰℃\uf418照", 1 - (ViewConfiguration.getEdgeSlop() >> 16)).intern())) {
                    c = '\f';
                } else {
                    c = '\f';
                    c2 = '\f';
                }
                if (c2 == c) {
                    b = -1;
                } else {
                    int i7 = f383 + 31;
                    f384 = i7 % 128;
                    int i8 = i7 % 2;
                    b = 11;
                }
                break;
            case -498060603:
                if (!str.equals(m429((byte) (View.MeasureSpec.makeMeasureSpec(0, 0) + 1), "\u0017\u0003\u000e\u000b\b\f\t\u0000u", View.combineMeasuredStates(0, 0) + 9).intern())) {
                    b = -1;
                } else {
                    int i9 = f383 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
                    f384 = i9 % 128;
                    int i10 = i9 % 2;
                    b = 6;
                }
                break;
            case -350701718:
                if (!str.equals(m429((byte) (7 - MotionEvent.axisFromString("")), "\u0018\u0007\u0019\u000e\u001c\t\u0007\u000f\u0018\u0012", (ViewConfiguration.getTouchSlop() >> 8) + 10).intern())) {
                    b = -1;
                } else {
                    b = 10;
                }
                break;
            case -92732536:
                if (!(str.equals(m429((byte) (TextUtils.getOffsetBefore("", 0) + 30), "\u0007\u000e\u000f\u0010\b\u0005\u0004\u0005\u0000\u000b\u0010\u0011\f\u0017\u0018\f\t\u0015\u0002\u0003\u0004\u0005\u0000\u000b#\u000f\u008c\u008c\f\u0018", 30 - (ViewConfiguration.getTapTimeout() >> 16)).intern()) ? false : true)) {
                    b = 28;
                } else {
                    b = -1;
                }
                break;
            case 156342925:
                if (!str.equals(m429((byte) (View.MeasureSpec.makeMeasureSpec(0, 0) + 88), "\u0002\u0003\u0004\u0005\u0000\u000b#\u0010\n\u000b\u0006\u0007\u0004\u0007\n\f", 16 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern())) {
                    b = -1;
                } else {
                    b = 31;
                }
                break;
            case 315438882:
                if (!str.equals(m424("ⴎ쎁ⵘꕎ\ue31f意\ue0d6உꚎ\ued03瓮鞣㪸礼\uf8e5\ue3a4躜蕗䲑濝", 1 - TextUtils.getOffsetAfter("", 0)).intern())) {
                    b = -1;
                } else {
                    b = 29;
                }
                break;
            case 332396988:
                if (!str.equals(m429((byte) (29 - (ViewConfiguration.getJumpTapTimeout() >> 16)), "\u0012\u0007\u0013\b\u0013\u0004\u000b\u0007\u0094", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 9).intern())) {
                    b = -1;
                } else {
                    b = 20;
                }
                break;
            case 505165239:
                if (!str.equals(m429((byte) (KeyEvent.normalizeMetaState(0) + 63), "\u0002\u0003\u0004\u0005\u0000\u000b\u0012\u0007\u0013\u0002\u000b\u0007\r\n\t\n\u000b\u0006\u000b\n¸", ExpandableListView.getPackedPositionGroup(0L) + 21).intern())) {
                    b = -1;
                } else {
                    int i11 = f383 + 15;
                    f384 = i11 % 128;
                    int i12 = i11 % 2;
                    b = 3;
                }
                break;
            case 670892517:
                if (!str.equals(m424("ꪄ佑\uaac5\ue1c6\udc93\uedceꑆ㐇ℚ懂き\ua83d봹\uf5ef뱭\udc34ऴ", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 1).intern())) {
                    b = -1;
                } else {
                    int i13 = f383 + R$styleable.AppCompatTheme_textAppearanceListItem;
                    f384 = i13 % 128;
                    if (i13 % 2 == 0) {
                        b = 5;
                    }
                }
                break;
            case 746354589:
                if (!str.equals(m429((byte) (105 - Color.alpha(0)), "\u0019\u0010\u000b\u000e\u0003\u0017\u0018\f\u0018\t\t\u000f\f\u0018", View.resolveSize(0, 0) + 14).intern())) {
                    b = -1;
                } else {
                    int i14 = f384 + 69;
                    f383 = i14 % 128;
                    if (!(i14 % 2 != 0)) {
                        b = 11;
                    } else {
                        b = 15;
                    }
                }
                break;
            case 798818448:
                if (!str.equals(m424("ힲ䏭\ud7fe\u0b79鯒\ue179们獂尲浜\udaf2\uef6a쀝", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1).intern())) {
                    b = -1;
                } else {
                    b = 14;
                }
                break;
            case 1033471823:
                if (!str.equals(m429((byte) (View.resolveSizeAndState(0, 0, 0) + 34), "\u0007\u000e\u000f\u0010\b\u0005\u0004\u0005\u0000\u000b\u0010\u0011\f\u0017\u0018\f\t\u0015\u0004\b\r\u0003\u0003\u0004\u0005\u0000\u0007\b\t\n\u000b\u0006\u000b\n\u009b", 35 - Drawable.resolveOpacity(0, 0)).intern())) {
                    b = -1;
                }
                break;
            case 1110462460:
                if (!str.equals(m424("넆點녋쁇\uf0bb㱷藰᠃㪮끽ᇀ萊ꚻ⑪鷨\uf006ኧ", 1 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                    b = -1;
                } else {
                    b = 24;
                }
                break;
            case 1205766784:
                if ((str.equals(m429((byte) (4 - ExpandableListView.getPackedPositionType(0L)), "\u0002\u0003\u0004\u0005\u0000\u000b\b\t\n\u000b\u0006\u000b\u0006\u000f", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 13).intern()) ? (char) 18 : ' ') == ' ') {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case 1208038126:
                if (!str.equals(m424("む綢ブ㭘鍄\udf2c绀篒묀匠\ueaed\ue7fc✺윲曺鏤錡㭳튖", -TextUtils.indexOf((CharSequence) "", '0')).intern())) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case 1230133745:
                if (!(str.equals(m424("姵䘮妢鏼懈\ue4b0홨襸퉽梙䉬ᕰ乞ﲘ친慵穀ã", 1 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern()) ? false : true)) {
                    b = 21;
                } else {
                    b = -1;
                }
                break;
            case 1461477995:
                if (str.equals(m429((byte) (70 - Gravity.getAbsoluteGravity(0, 0)), "\n\u0013\u0006\u0007\u0015\u0006\t\u001c\b\f\t\u0000\u000f\u001b\u0018\f\u0018\t\t\u000f\u000f\u000b\u0007\u0010\u0002!\u000e\u000b\u0007\u000f\u0018\u0012", 32 - KeyEvent.normalizeMetaState(0)).intern()) ? false : true) {
                    b = -1;
                } else {
                    b = 19;
                }
                break;
            case 1611471226:
                if (!str.equals(m429((byte) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 40), "\u0019\u0010\u000b\u000e\u0001\u000b\u0017\u0016\u0018\f\u0018\t\t\u000f\f\u0018", TextUtils.indexOf("", "", 0, 0) + 16).intern())) {
                    b = -1;
                } else {
                    b = 16;
                }
                break;
            case 1731532800:
                if (!str.equals(m429((byte) (100 - View.MeasureSpec.getMode(0)), "\u0019\u0010\u000b\u000e\u0001\u000b\u0017\u0012\u000f\u0001\u0006\u0015\u000e\u000bØ", 15 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern())) {
                    b = -1;
                } else {
                    b = 12;
                }
                break;
            case 1766407901:
                if (!str.equals(m424("줾镟쥨ﮆ᥊㟑븞\uf1dc䊾믝⨦淶\ude88\u2fe2\ua62d᧱", -TextUtils.indexOf((CharSequence) "", '0')).intern())) {
                    b = -1;
                } else {
                    b = 27;
                }
                break;
            case 1777696764:
                if (str.equals(m429((byte) (KeyEvent.getDeadChar(0, 0) + 56), "\u0017\u0003\f\r\n\u0013\u001d\u0017¤¤\u0017\u000e\u0006\u001a", 14 - TextUtils.getTrimmedLength("")).intern()) ? false : true) {
                    b = -1;
                } else {
                    int i15 = f383 + 7;
                    f384 = i15 % 128;
                    int i16 = i15 % 2;
                    b = 9;
                }
                break;
            case 1861686093:
                if (!str.equals(m424("왕箼옔릘곧\ud923ﰭ䑹䷗唯栈\ud85b퇮섛\ue409걯旵㵵假†\ue991\ua97e챍됣綤╎롤ࠞ膍配㒃鳭ᕄලꂆყ饇", View.resolveSizeAndState(0, 0, 0) + 1).intern())) {
                    b = -1;
                } else {
                    b = 18;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return Vungle.class;
            case 1:
            case 2:
                return VungleActivity.class;
            case 3:
            case 4:
                return VungleWebViewActivity.class;
            case 5:
                return Advertisement.class;
            case 6:
                return Placement.class;
            case 7:
                return VungleWebClient.class;
            case 8:
                return Report.class;
            case 9:
                return PlayAdCallback.class;
            case 10:
                return Repository.class;
            case 11:
                return AdContract.class;
            case 12:
                return LocalAdContract.class;
            case 13:
                return LocalAdView.class;
            case 14:
                return LocalAdContract.LocalView.class;
            case 15:
                return LocalAdContract.LocalPresenter.class;
            case 16:
                return LocalAdPresenter.class;
            case 17:
                return MRAIDAdPresenter.class;
            case 18:
                return AdContract.AdvertisementPresenter.class;
            case 19:
                return AdvertisementPresentationFactory.class;
            case 20:
                return WebAdContract.WebAdView.class;
            case 21:
                return WebAdContract.WebAdPresenter.class;
            case 22:
                return WebViewAPI.class;
            case 23:
                return MRAIDAdView.class;
            case 24:
                return WebViewAPI.MRAIDDelegate.class;
            case 25:
                return AdContract.AdvertisementPresenter.EventListener.class;
            case 26:
                return AdActivity.class;
            case 27:
            case 28:
                return VungleBanner.class;
            case 29:
            case 30:
                return VungleBannerView.class;
            case 31:
            case 32:
                return VungleNativeView.class;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m436() {
        int i = f383;
        int i2 = i + 27;
        f384 = i2 % 128;
        int i3 = i2 % 2;
        if ((this.f388 == null ? 'a' : 'S') != 'S') {
            int i4 = i + 95;
            f384 = i4 % 128;
            if ((i4 % 2 != 0 ? (char) 0 : 'V') != 0) {
                String strM420 = m420();
                this.f388 = strM420;
                ﻐ(strM420);
            } else {
                String strM421 = m420();
                this.f388 = strM421;
                ﻐ(strM421);
                int i5 = 11 / 0;
            }
        }
        String str = this.f388;
        int i6 = f384 + 87;
        f383 = i6 % 128;
        if (i6 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean m433(Placement placement) {
        int i = f383 + 11;
        f384 = i % 128;
        int i2 = i % 2;
        boolean zIsIncentivized = placement.isIncentivized();
        int i3 = f383 + 15;
        f384 = i3 % 128;
        if (i3 % 2 == 0) {
            return zIsIncentivized;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m426(Advertisement advertisement) {
        int i = f384 + 41;
        f383 = i % 128;
        if (i % 2 != 0) {
            return advertisement.getAdMarketId();
        }
        advertisement.getAdMarketId();
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static Placement m425(Repository repository, String str) {
        int i = f384 + 69;
        f383 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
        Placement placement = (Placement) repository.load(str, Placement.class).get();
        int i2 = f384 + 85;
        f383 = i2 % 128;
        int i3 = i2 % 2;
        return placement;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m429(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f386;
            char c = f387;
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
}
