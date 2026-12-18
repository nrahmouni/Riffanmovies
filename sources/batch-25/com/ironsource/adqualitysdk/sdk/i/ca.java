package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;
import com.my.target.ads.BaseInterstitialAd;
import com.my.target.ads.InterstitialAd;
import com.my.target.ads.MyTargetView;
import com.my.target.ads.Reward;
import com.my.target.ads.RewardedAd;
import com.my.target.common.BaseAd;
import com.my.target.common.CustomParams;
import com.my.target.common.MyTargetActivity;
import com.my.target.common.MyTargetConfig;
import com.my.target.common.MyTargetManager;
import com.my.target.common.MyTargetVersion;
import com.my.target.common.models.AudioData;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ca extends bg {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f332 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f333 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f334 = {'T', 172, 171, 167, 172, 149, 145, 144, 143, 172, 144, 141, 's', 223, 218, 216, 219, 219, 203, 212, 224, 218, 224, 221, 206, 218, 215, '2', ']', 'e', 'l', 'f', 'l', 'i', 'Z', 'f', 'c', ']', 'n', 'l', 'n', 'r', '?', 130, 132, 129, 131, 'r', 'x', 143, 135, 136, 136, 135, 132, 'k', 'Q', 172, 172, 148, 155, 172, 166, 168, 161, 'R', 147, 151, 167, 166, 175, 175, 175, 180, 179, 172, 173, 178, 156, 152, 173, 171, 146, 152, 283, 279, 283, 288, 310, 305, 304, 311, 312, 307, 307, 307, 298, 'v', 229, 227, 227, 230, 237, 232, 212, 210, 204, 208, 224, 223, 232, 232, 232, 237, 236, 229, 230, 235, 213, 'u', 217, 217, 226, 226, 245, 243, 240, 242, 235, 'J', 160, 162, 143, 150, 159, 157, 157, 160, 167, 162, 142, 140, 134, 134, 152, 152, 159, 134, 261, 259, 259, 262, 269, 264, 244, 251, 264, 257, 249, 255, 262, 256, 262, 259, 244, 256, 253, 135, 263, 273, 287, 277, 273, 273, 279, 270, 262, 281, 279, 276};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f335 = -9112507224635534966L;

    /* JADX WARN: Code duplicated, block: B:65:0x01d8 */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m356(String str) {
        int i = f332 + 63;
        f333 = i % 128;
        int i2 = i % 2;
        byte b = -1;
        switch (str.hashCode()) {
            case -2103294848:
                if (str.equals(m352("\ue44d\ue40c튅썺炌\uea1d叼\udeeaꈊ蕳᧑邯桼", TextUtils.lastIndexOf("", '0', 0) + 1).intern())) {
                    int i3 = f332 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
                    f333 = i3 % 128;
                    int i4 = i3 % 2;
                    b = 9;
                }
                break;
            case -1850459313:
                if (str.equals(m352("菕莇\ue56f\uf480趎棫껭尔얏늹", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                    int i5 = f332 + 75;
                    f333 = i5 % 128;
                    int i6 = i5 % 2;
                    b = 13;
                }
                break;
            case -1766129765:
                if (str.equals(m354(true, new int[]{27, 15, 0, 10}, "\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001").intern())) {
                    b = 2;
                }
                break;
            case -1282477456:
                if (str.equals(m354(true, new int[]{12, 15, R$styleable.AppCompatTheme_viewInflaterClass, 0}, "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000").intern())) {
                    b = 1;
                }
                break;
            case -958537051:
                if ((str.equals(m354(true, new int[]{56, 9, 66, 0}, "\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001").intern()) ? '?' : 'H') != 'H') {
                    b = 7;
                }
                break;
            case -609786639:
                if (str.equals(m354(false, new int[]{R$styleable.AppCompatTheme_windowActionModeOverlay, 10, 135, 3}, "\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001").intern())) {
                    b = 14;
                }
                break;
            case -498709917:
                if (str.equals(m354(true, new int[]{97, 22, R$styleable.AppCompatTheme_windowFixedWidthMajor, 0}, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001").intern())) {
                    b = 12;
                }
                break;
            case -393802555:
                if (str.equals(m354(true, new int[]{129, 18, 52, 4}, "\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000").intern())) {
                    int i7 = f333 + 79;
                    f332 = i7 % 128;
                    int i8 = i7 % 2;
                    b = 15;
                }
                break;
            case 65555862:
                if (str.equals(m354(true, new int[]{147, 20, 154, 0}, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000").intern())) {
                    int i9 = f332 + 65;
                    f333 = i9 % 128;
                    int i10 = i9 % 2;
                    b = 19;
                }
                break;
            case 320151695:
                if (str.equals(m354(false, new int[]{83, 14, 197, 3}, "\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000").intern())) {
                    b = 11;
                }
                break;
            case 421929408:
                if ((str.equals(m354(true, new int[]{65, 18, 65, 0}, "\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001").intern()) ? '&' : '*') != '*') {
                    int i11 = f332 + 95;
                    f333 = i11 % 128;
                    int i12 = i11 % 2;
                    b = 10;
                }
                break;
            case 448638071:
                if (str.equals(m352("؞ٝ淮簑∆疭š䅇䁙㨱䭪༊証\uf055贏따", KeyEvent.getMaxKeyCode() >> 16).intern())) {
                    int i13 = f333 + R$styleable.AppCompatTheme_textAppearanceListItem;
                    f332 = i13 % 128;
                    b = i13 % 2 == 0 ? (byte) 16 : (byte) 21;
                }
                break;
            case 487251537:
                if (str.equals(m354(true, new int[]{42, 14, 25, 0}, "\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000").intern())) {
                    b = 5;
                }
                break;
            case 544598087:
                if ((str.equals(m352("ቕሶ\uec29﷌봶棠鹏屐吐믢퐤ቒ鹤熁ስꡫ쁙ࠅ䣙澙ઘ왮蛭▰䲳鰶㲓﯒뛄娡畕넋魯\u10ca덹眢⍼꺕\ue90bൊ敄", Process.myPid() >> 22).intern()) ? '*' : (char) 11) == '*') {
                    b = 4;
                }
                break;
            case 1125320581:
                if (str.equals(m352("ᰥᱬꪞ뭹孡斬研兕婨ﵨ㈼\u1f1e途", 1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern())) {
                    b = 8;
                }
                break;
            case 1146816194:
                if (str.equals(m352("ӏ҂콵\ude86齈負밈롟䊕颠\uf611\uf612裉勆ぉ䰹", 1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern())) {
                    int i14 = f333 + 89;
                    f332 = i14 % 128;
                    if (i14 % 2 == 0) {
                        b = 17;
                    } else {
                        b = 12;
                    }
                }
                break;
            case 1413638316:
                if (str.equals(m352("\u1cbbᳶؤៗ\udb71ㆾ\uf831Ձ嫡凱눨䬌邪鮝瑡\uf139캵\ue24f⺉㛑", TextUtils.getCapsMode("", 0, 0)).intern())) {
                    b = 3;
                }
                break;
            case 1955824356:
                if ((str.equals(m352("ἆ\u1f47뾄깪홓혯\uf514\ue2d8奔\ue853", ViewConfiguration.getTapTimeout() >> 16).intern()) ? (char) 14 : '\'') == 14) {
                    b = 18;
                }
                break;
            case 1982630644:
                if (str.equals(m352("㗌㖎㑕▾\udae4㞒旅ͩ玥掃", Color.green(0)).intern())) {
                    int i15 = f333 + 85;
                    f332 = i15 % 128;
                    b = i15 % 2 == 0 ? (byte) 6 : (byte) 102;
                }
                break;
            case 2040577055:
                if (str.equals(m352("奀复椳磀㗴勌ᚴ昳Ἒ㻦岭⡾핓\uf486髾鉄譑赖", ViewConfiguration.getKeyRepeatTimeout() >> 16).intern())) {
                    b = 0;
                }
                break;
        }
        switch (b) {
            case 0:
                return MyTargetConfig.class;
            case 1:
                return MyTargetManager.class;
            case 2:
                return MyTargetVersion.class;
            case 3:
            case 4:
                return MyTargetActivity.class;
            case 5:
                return MyTargetActivity.ActivityEngine.class;
            case 6:
                return BaseAd.class;
            case 7:
                return VideoData.class;
            case 8:
                return ImageData.class;
            case 9:
                return AudioData.class;
            case 10:
                return BaseInterstitialAd.class;
            case 11:
                return InterstitialAd.class;
            case 12:
                return InterstitialAd.InterstitialAdListener.class;
            case 13:
                return Reward.class;
            case 14:
                return RewardedAd.class;
            case 15:
                return RewardedAd.RewardedAdListener.class;
            case 16:
                return CustomParams.class;
            case 17:
                return MyTargetView.class;
            case 18:
                int i16 = f333 + R$styleable.AppCompatTheme_windowActionBar;
                f332 = i16 % 128;
                int i17 = i16 % 2;
                return MyTargetView.AdSize.class;
            case 19:
                return MyTargetView.MyTargetViewListener.class;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m357() {
        int i = f332 + 87;
        f333 = i % 128;
        int i2 = i % 2;
        try {
            String str = (String) MyTargetVersion.class.getDeclaredField(m352("눾뉨愆烉ࢱ嶛⯷楖\uf45f㛻懃", View.MeasureSpec.makeMeasureSpec(0, 0)).intern()).get(null);
            int i3 = f332 + 19;
            f333 = i3 % 128;
            if ((i3 % 2 == 0 ? (char) 24 : 'S') == 'S') {
                return str;
            }
            try {
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        } catch (Exception unused) {
            try {
                return hr.ﻛ().ﾒ().ｋ(MyTargetVersion.class, m354(false, new int[]{0, 12, 76, 11}, "\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000").intern());
            } catch (Exception unused2) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m351(Reward reward) {
        int i = f333 + 87;
        f332 = i % 128;
        int i2 = i % 2;
        String str = reward.type;
        int i3 = f332 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
        f333 = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ String m353(Reward reward) {
        int i = f332 + 95;
        f333 = i % 128;
        int i2 = i % 2;
        String strM351 = m351(reward);
        int i3 = f333 + R$styleable.AppCompatTheme_windowMinWidthMinor;
        f332 = i3 % 128;
        int i4 = i3 % 2;
        return strM351;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Map<String, bg.b> m355() {
        HashMap map = new HashMap();
        map.put(m354(false, new int[]{167, 13, 171, 5}, "\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001").intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.ca.2
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m358(List<Object> list, ch chVar) {
                return ca.m353((Reward) list.get(0));
            }
        });
        int i = f333 + R$styleable.AppCompatTheme_windowMinWidthMinor;
        f332 = i % 128;
        int i2 = i % 2;
        return map;
    }

    public ca(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m354(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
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
            System.arraycopy(f334, i, cArr, 0, i2);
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
    private static String m352(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.ﾒ) {
            char[] cArr2 = f.ﾒ(f335, cArr, i);
            f.ﾇ = 4;
            while (true) {
                int i2 = f.ﾇ;
                if (i2 < cArr2.length) {
                    f.ﻛ = i2 - 4;
                    int i3 = f.ﾇ;
                    cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f335));
                    f.ﾇ++;
                } else {
                    str2 = new String(cArr2, 4, cArr2.length - 4);
                }
            }
        }
        return str2;
    }
}
