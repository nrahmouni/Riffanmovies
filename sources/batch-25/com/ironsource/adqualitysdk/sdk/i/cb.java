package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;
import com.ogury.sdk.Ogury;
import io.presage.Presage;
import io.presage.common.AdConfig;
import io.presage.common.PresageSdk;
import io.presage.common.network.models.RewardItem;
import io.presage.interstitial.InterstitialActivity;
import io.presage.interstitial.PresageInterstitial;
import io.presage.interstitial.PresageInterstitialCallback;
import io.presage.interstitial.optinvideo.PresageOptinVideo;
import io.presage.interstitial.optinvideo.PresageOptinVideoCallback;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class cb extends bg {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f337 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f338;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f343 = {':', 'n', 'e', 'f', 'V', 'R', 'k', 'n', 'o', 'o', 'n', 'v', 'q', 'l', 'N', 'O', 'q', 'k', 'l', 'j', 'd', 'f', 'I', 'K', 'k', 'q', 'l', 'k', 'r', 's', 'n', 'n', 'n', 'e', 'f', 'M', ';', '[', 'q', 'l', 'k', 'r', 's', 'n', '<', 'v', 'n', 'o', 'o', 'n', 'k', 'R', 'V', 'f', 'e', 'n', 'n', 'n', 's', 'r', 'k', 'l', 'q', '[', '<', 'v', 'n', 'o', 'o', 'n', 'k', 'R', 'V', 'f', 'e', 'n', 'n', 'n', 's', 'r', 'k', 'l', 'q', '[', 'Y', '_', '0', 'j', 'l', 'k', 'a', 'Z', 'f', ')', '\\', 'f', 'd', 'j', 'l', 'k', 'a', ']', 'g', '7', 'Y', 'S', 'R', 'T', 'h', 'g', 'j', '9', 's', 'j', 'g', 'h', 'd', 'f', 'f', 'l', 'b', 'a', 'k', 'l', 'j', 'd', 'f', 'W', '[', '5', 'o', 'l', 'l', '^', '[', 'q', 'l', 'k', 'r', 's', 'n', 'n', 'n', 'e', 'f', 'W', 'R', 'f', 'l', 'g', 'a', 'b', '9', 'l', 'l', 'a', '_', 'r', 'n', 'k', 'b', '_', 'f', 'd', 'j', 'Y', 'R', 'f', 'l', 'g', 'a', 'b', 'g', '0'};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean f339 = true;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static boolean f341 = true;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f342 = 97;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f340 = {202, 208, 143, 209, 211, 198, 212, 194, 200, 207, 213, 205, 214, 170, 162, 196, 215, 218, 176, 177, 164, 195, 204, 183, 197, 179, 216, 206, 142, 199, 201, 165, 174};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static void m362(PresageInterstitial presageInterstitial, PresageInterstitialCallback presageInterstitialCallback) {
        int i = f337 + 95;
        f338 = i % 128;
        int i2 = i % 2;
        presageInterstitial.setInterstitialCallback(presageInterstitialCallback);
        int i3 = f338 + 61;
        f337 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ void m364(PresageInterstitial presageInterstitial, PresageInterstitialCallback presageInterstitialCallback) {
        int i = f338 + 99;
        f337 = i % 128;
        int i2 = i % 2;
        m362(presageInterstitial, presageInterstitialCallback);
        int i3 = f338 + 83;
        f337 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ void m366(PresageOptinVideo presageOptinVideo, PresageOptinVideoCallback presageOptinVideoCallback) {
        int i = f337 + 9;
        f338 = i % 128;
        char c = i % 2 != 0 ? (char) 24 : '\t';
        m365(presageOptinVideo, presageOptinVideoCallback);
        if (c != '\t') {
            throw null;
        }
        int i2 = f337 + 27;
        f338 = i2 % 128;
        if ((i2 % 2 != 0 ? 'L' : (char) 23) != 23) {
            int i3 = 46 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Class m368(String str) {
        int i = f338 + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
        f337 = i % 128;
        if (i % 2 == 0) {
            str.hashCode();
            throw null;
        }
        byte b = 3;
        switch (str.hashCode()) {
            case -2101347995:
                b = !str.equals(m361(true, new int[]{R$styleable.AppCompatTheme_textAppearanceListItem, 8, 0, 4}, "\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000").intern()) ? (byte) -1 : (byte) 12;
                break;
            case -1907784110:
                if (!str.equals(m363(null, null, 127 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), "\u0082\u0086\u0099\u0081\u0098\u008a\u0081\u008b\u0084\u0093\u0086\u0089\u0088\u0087\u0086\u0085\u0094").intern())) {
                    b = -1;
                } else {
                    int i2 = f337 + 33;
                    f338 = i2 % 128;
                    int i3 = i2 % 2;
                    b = 9;
                }
                break;
            case -1704786309:
                if (!str.equals(m361(true, new int[]{44, 20, 0, 20}, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001").intern())) {
                    b = -1;
                } else {
                    int i4 = f337 + 87;
                    f338 = i4 % 128;
                    if (i4 % 2 == 0) {
                        b = 1;
                    } else {
                        b = 0;
                    }
                }
                break;
            case -938422005:
                if (!str.equals(m361(true, new int[]{93, 10, 0, 8}, "\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001").intern())) {
                    b = -1;
                } else {
                    int i5 = f338 + 83;
                    f337 = i5 % 128;
                    int i6 = i5 % 2;
                    b = 6;
                }
                break;
            case -610604286:
                b = !str.equals(m363(null, null, (Process.myPid() >> 22) + 127, "\u009c\u0086\u008b\u008e\u0099\u0085\u0088\u009b\u0086\u009a").intern()) ? (byte) -1 : (byte) 11;
                break;
            case -126768170:
                if (!str.equals(m361(false, new int[]{0, 44, 0, 12}, "\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001").intern())) {
                    b = -1;
                } else {
                    int i7 = f337 + 95;
                    f338 = i7 % 128;
                    int i8 = i7 % 2;
                    b = 0;
                }
                break;
            case 76142724:
                b = str.equals(m363(null, null, Drawable.resolveOpacity(0, 0) + 127, "\u0092\u0085\u008d\u0089\u0093").intern()) ? false : true ? (byte) -1 : (byte) 4;
                break;
            case 698887547:
                b = (str.equals(m363(null, null, 127 - (ViewConfiguration.getWindowTouchSlop() >> 8), "\u008c\u0088\u0081\u008b\u0081\u008b\u0087\u0085\u0086\u008b\u008a\u008e\u0086\u0089\u0088\u0087\u0086\u0085\u0094").intern()) ? 'S' : '\"') == '\"' ? (byte) -1 : (byte) 7;
                break;
            case 1067648736:
                b = !str.equals(m363(null, null, (ViewConfiguration.getWindowTouchSlop() >> 8) + 127, "\u0097\u0090\u0088\u0096\u008c\u008c\u0088\u0095\u008c\u0088\u0081\u008b\u0081\u008b\u0087\u0085\u0086\u008b\u008a\u008e\u0086\u0089\u0088\u0087\u0086\u0085\u0094").intern()) ? (byte) -1 : (byte) 8;
                break;
            case 1346371759:
                b = str.equals(m361(true, new int[]{86, 7, 0, 5}, "\u0001\u0000\u0000\u0001\u0000\u0001\u0000").intern()) ? false : true ? (byte) -1 : (byte) 5;
                break;
            case 1871097647:
                if (!str.equals(m361(true, new int[]{64, 22, 0, 0}, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000").intern())) {
                    b = -1;
                } else {
                    int i9 = f338 + 77;
                    int i10 = i9 % 128;
                    f337 = i10;
                    int i11 = i9 % 2;
                    int i12 = i10 + R$styleable.AppCompatTheme_toolbarStyle;
                    f338 = i12 % 128;
                    int i13 = i12 % 2;
                }
                break;
            case 2109755994:
                if ((str.equals(m363(null, null, 127 - (ViewConfiguration.getTapTimeout() >> 16), "\u0092\u008b\u0081\u0091\u0081\u008b\u0090\u008f\u008c\u0088\u0081\u008b\u0081\u008b\u0087\u0085\u0086\u008b\u008a\u008e\u0083\u0081\u008d\u0083\u008c\u0088\u0081\u008b\u0081\u008b\u0087\u0085\u0086\u008b\u008a\u0081\u0083\u0086\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern()) ? '^' : '8') == '^') {
                    int i14 = f337 + 43;
                    f338 = i14 % 128;
                    if (i14 % 2 == 0) {
                        b = 2;
                    }
                } else {
                    b = -1;
                }
                break;
            case 2128976055:
                if (!str.equals(m363(null, null, 127 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), "\u0097\u0090\u0088\u0096\u008c\u008c\u0088\u0095\u0082\u0086\u0099\u0081\u0098\u008a\u0081\u008b\u0084\u0093\u0086\u0089\u0088\u0087\u0086\u0085\u0094").intern())) {
                    b = -1;
                } else {
                    int i15 = f338 + 43;
                    f337 = i15 % 128;
                    int i16 = i15 % 2;
                    b = 10;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 1:
                return InterstitialActivity.class;
            case 2:
            case 3:
                return io.presage.interstitial.ui.InterstitialActivity.class;
            case 4:
                return Ogury.class;
            case 5:
                int i17 = f338 + 49;
                f337 = i17 % 128;
                if (i17 % 2 != 0) {
                    return Presage.class;
                }
                throw null;
            case 6:
                return PresageSdk.class;
            case 7:
                return PresageInterstitial.class;
            case 8:
                return PresageInterstitialCallback.class;
            case 9:
                return PresageOptinVideo.class;
            case 10:
                return PresageOptinVideoCallback.class;
            case 11:
                return RewardItem.class;
            case 12:
                return AdConfig.class;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static /* synthetic */ Presage m359() {
        int i = f338 + 65;
        f337 = i % 128;
        if ((i % 2 == 0 ? 'W' : '6') == '6') {
            return m360();
        }
        m360();
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static Presage m360() {
        int i = f338 + 51;
        f337 = i % 128;
        if ((i % 2 == 0 ? '8' : '&') != '&') {
            Presage.getInstance();
            throw null;
        }
        Presage presage = Presage.getInstance();
        int i2 = f337 + R$styleable.AppCompatTheme_windowActionBar;
        f338 = i2 % 128;
        int i3 = i2 % 2;
        return presage;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m361(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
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
            System.arraycopy(f343, i, cArr, 0, i2);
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

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Map<String, bg.b> m367() {
        HashMap map = new HashMap();
        map.put(m361(false, new int[]{R$styleable.AppCompatTheme_textColorSearchUrl, 18, 0, 6}, "\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001").intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cb.1
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m371(List<Object> list, ch chVar) {
                return cb.m359();
            }
        });
        map.put(m361(false, new int[]{129, 23, 0, 1}, "\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000").intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cb.2
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m372(List<Object> list, ch chVar) {
                cb.m364((PresageInterstitial) list.get(0), (PresageInterstitialCallback) list.get(1));
                return null;
            }
        });
        map.put(m361(false, new int[]{152, 21, 0, 0}, "\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000").intern(), new bg.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cb.5
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final Object m373(List<Object> list, ch chVar) {
                cb.m366((PresageOptinVideo) list.get(0), (PresageOptinVideoCallback) list.get(1));
                return null;
            }
        });
        int i = f338 + R$styleable.AppCompatTheme_windowActionBar;
        f337 = i % 128;
        if ((i % 2 == 0 ? (char) 21 : '<') == '<') {
            return map;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m369() {
        int i = f338 + 7;
        f337 = i % 128;
        int i2 = i % 2;
        try {
            String str = (String) Class.forName(m363(null, null, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + R$styleable.AppCompatTheme_windowNoTitle, "\u0085\u0093\u0099\u008b\u008a\u0082¡\u0087\u0096\u008d\u0082 \u008b\u008d\u0088\u009f\u008d\u0099\u008a\u0081\u0085\u0086\u009f\u0090\u0088\u0098\u0083\u009e\u0081\u0083\u008a\u0082\u009c\u009c\u0082\u0090\u0083\u0086\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern()).getMethod(m361(false, new int[]{173, 1, 0, 1}, "\u0001").intern(), new Class[0]).invoke(null, new Object[0]);
            int i3 = f338 + 51;
            f337 = i3 % 128;
            int i4 = i3 % 2;
            return str;
        } catch (Exception unused) {
            try {
                return PresageSdk.getAdsSdkVersion();
            } catch (Throwable unused2) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m370() {
        int i = f337 + 77;
        f338 = i % 128;
        int i2 = i % 2;
        String str = ﾇ();
        if ((str != null ? '_' : (char) 14) == 14) {
            return null;
        }
        int i3 = f338 + 39;
        f337 = i3 % 128;
        return (i3 % 2 == 0 ? 'B' : 'O') != 'O' ? str.split(m363(null, null, (-16777089) >> Color.rgb(0, 1, 1), "\u009d").intern())[0] : str.split(m363(null, null, (-16777089) - Color.rgb(0, 0, 0), "\u009d").intern())[0];
    }

    public cb(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m365(PresageOptinVideo presageOptinVideo, PresageOptinVideoCallback presageOptinVideoCallback) {
        int i = f337 + 99;
        f338 = i % 128;
        boolean z = i % 2 == 0;
        presageOptinVideo.setOptinVideoCallback(presageOptinVideoCallback);
        if (!z) {
            throw null;
        }
        int i2 = f337 + 61;
        f338 = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m363(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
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
            char[] cArr2 = f340;
            int i2 = f342;
            if (f341) {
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
            if (f339) {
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
