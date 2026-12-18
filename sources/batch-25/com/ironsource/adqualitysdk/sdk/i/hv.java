package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class hv extends hm {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private List<Class> f914 = new ArrayList();

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private List<Class> f915;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private Class f916;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private boolean f917;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private int f918;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private int f919;

    public static class a extends hm.c implements ck {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static long f920 = 1609200948675792367L;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static int f921 = 0;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static int[] f922 = {-129357110, 347140254, -552350281, 1622005726, 2062429550, 1505933401, 262872982, -1663125662, 1549923047, -1381309151, -607586045, -1276496287, 1959461654, 134699940, -1118718795, 629247644, -516180928, -1060319385};

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static int f923 = 1;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private hv f924 = new hv();

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private a m991(int i) {
            hv hvVar;
            int i2;
            int i3 = f921 + R$styleable.AppCompatTheme_toolbarStyle;
            f923 = i3 % 128;
            if (!(i3 % 2 == 0)) {
                hvVar = this.f924;
                i2 = i | hvVar.f911;
            } else {
                hvVar = this.f924;
                i2 = i ^ hvVar.f911;
            }
            hvVar.f911 = i2;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private a m995(Class cls) {
            int i = f921 + 61;
            f923 = i % 128;
            int i2 = i % 2;
            this.f924.f916 = cls;
            int i3 = f923 + 17;
            f921 = i3 % 128;
            int i4 = i3 % 2;
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private a m998(boolean z) {
            int i = f921 + 5;
            f923 = i % 128;
            if ((i % 2 == 0 ? (char) 30 : 'O') == 30) {
                this.f924.f917 = z;
                throw null;
            }
            this.f924.f917 = z;
            int i2 = f921 + 21;
            f923 = i2 % 128;
            int i3 = i2 % 2;
            return this;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private a m999(int i) {
            int i2 = f921 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
            f923 = i2 % 128;
            if ((i2 % 2 == 0 ? '@' : (char) 25) != '@') {
                this.f924.f919 = i;
            } else {
                this.f924.f919 = i;
                int i3 = 54 / 0;
            }
            int i4 = f923 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
            f921 = i4 % 128;
            int i5 = i4 % 2;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private a m1002(int i) {
            int i2 = f923 + 5;
            f921 = i2 % 128;
            int i3 = i2 % 2;
            this.f924.f918 = i;
            int i4 = f921 + 83;
            f923 = i4 % 128;
            if ((i4 % 2 == 0 ? (char) 4 : ' ') != 4) {
                return this;
            }
            int i5 = 17 / 0;
            return this;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private a m993(boolean z, int i) {
            int i2 = f923 + R$styleable.AppCompatTheme_windowActionModeOverlay;
            f921 = i2 % 128;
            if (i2 % 2 == 0) {
                hv hvVar = this.f924;
                hvVar.f910 = z;
                hvVar.f913 = i;
                return this;
            }
            hv hvVar2 = this.f924;
            hvVar2.f910 = z;
            hvVar2.f913 = i;
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private a m994(int i) {
            int i2 = f921;
            int i3 = i2 + 3;
            f923 = i3 % 128;
            if (i3 % 2 == 0) {
            }
            hv hvVar = this.f924;
            hvVar.f912 = i | hvVar.f912;
            int i4 = i2 + 47;
            f923 = i4 % 128;
            int i5 = i4 % 2;
            return this;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private a m1000(Class cls) {
            int i = f921 + 93;
            f923 = i % 128;
            if ((i % 2 == 0 ? 'M' : '<') != 'M') {
                this.f924.f914.add(cls);
                return this;
            }
            this.f924.f914.add(cls);
            throw null;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static String m1003(String str, int i) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (f.ﾒ) {
                char[] cArr2 = f.ﾒ(f920, cArr, i);
                f.ﾇ = 4;
                while (true) {
                    int i2 = f.ﾇ;
                    if (i2 < cArr2.length) {
                        f.ﻛ = i2 - 4;
                        int i3 = f.ﾇ;
                        cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f920));
                        f.ﾇ++;
                    } else {
                        str2 = new String(cArr2, 4, cArr2.length - 4);
                    }
                }
            }
            return str2;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private a m997() {
            int i = f923 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
            f921 = i % 128;
            int i2 = i % 2;
            this.f924.mo974();
            int i3 = f923 + 67;
            f921 = i3 % 128;
            int i4 = i3 % 2;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private hv m996() {
            int i = f923 + 3;
            int i2 = i % 128;
            f921 = i2;
            int i3 = i % 2;
            hv hvVar = this.f924;
            int i4 = i2 + 81;
            f923 = i4 % 128;
            if (!(i4 % 2 == 0)) {
                return hvVar;
            }
            throw null;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:58:0x019a */
        @Override // com.ironsource.adqualitysdk.sdk.i.ck
        /* JADX INFO: renamed from: ﾇ */
        public final Object mo523(String str, List<Object> list, ch chVar) {
            while (true) {
                byte b = 6;
                switch (str.hashCode()) {
                    case -2020212392:
                        if (!str.equals(m1001(new int[]{-1451578824, 966871152, -1908013335, 2002338196, -1526967386, 1030072268, 372716852, 1488389742, -1237865570, -1203789624, 758150187, 560748912}, 21 - KeyEvent.keyCodeFromString("")).intern())) {
                            b = -1;
                        } else {
                            b = 8;
                        }
                        break;
                    case -600792781:
                        if ((str.equals(m1001(new int[]{1822176764, 1760473398, -112994487, -1056501122, -954130463, -2080666272}, (Process.myTid() >> 22) + 11).intern()) ? (char) 15 : '=') == 15) {
                            b = 3;
                        } else {
                            b = -1;
                        }
                        break;
                    case 94094958:
                        if ((str.equals(m1003("峮\u187fᇣꬥ岌헥詔슄欶", 1 - (ViewConfiguration.getTouchSlop() >> 8)).intern()) ? (char) 18 : '6') == 18) {
                            int i = f921 + 65;
                            f923 = i % 128;
                            int i2 = i % 2;
                            b = 10;
                        } else {
                            b = -1;
                        }
                        break;
                    case 108404047:
                        if (!str.equals(m1003("㻭魌浴仓㺟囆\uf6d9❻थ", TextUtils.getCapsMode("", 0, 0) + 1).intern())) {
                            b = -1;
                        } else {
                            b = 9;
                        }
                        break;
                    case 132643084:
                        if (!str.equals(m1001(new int[]{383353315, -547878639, 971499826, -92307545, 333068520, -1163861904, -1393226612, 42552615, 558646799, -423177542, -1559586101, -1254452056}, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 21).intern())) {
                            b = -1;
                        } else {
                            int i3 = f921 + 1;
                            f923 = i3 % 128;
                            int i4 = i3 % 2;
                            b = 2;
                        }
                        break;
                    case 200590504:
                        if ((str.equals(m1001(new int[]{120753781, 445970534, 1037869801, 319758581, 697141864, -1919094288, -199293547, 34417559, -644067998, 465709798, -1633682041, 347127522}, 24 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern()) ? '\n' : '7') == '\n') {
                            b = 4;
                        } else {
                            b = -1;
                        }
                        break;
                    case 387034026:
                        if (!str.equals(m1001(new int[]{120753781, 445970534, 33419841, -236657098, -1426984929, 164572628, -702783677, 316973691, -838442385, -756127829}, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 18).intern())) {
                            b = -1;
                        } else {
                            int i5 = f921 + 59;
                            f923 = i5 % 128;
                            int i6 = i5 % 2;
                            b = 7;
                        }
                        break;
                    case 391966482:
                        if (!str.equals(m1003("\uddeb➯䷇߄\udd8a\uea24홽湄\uea38≠鸴ꘫ닺᪭䛣\udef2窋勣ຜᚫ\u0378謜㝼伝쬢", -ImageFormat.getBitsPerPixel(0)).intern())) {
                            b = -1;
                        } else {
                            b = 5;
                        }
                        break;
                    case 393987200:
                        if (!(str.equals(m1003("딗즨爬㳡땤Т\ue986啾苎챷ꇃ鴚\uda01\uf49b礃\ue5d4ቆ볟ㅑⶦ殎攙ࢆ", 1 - (ViewConfiguration.getScrollBarSize() >> 8)).intern()))) {
                            b = -1;
                        } else {
                            b = 0;
                        }
                        break;
                    case 1423210564:
                        if (!str.equals(m1001(new int[]{1991505032, -1832152035, 529951674, 1430736855, 1125841747, 2080763684, 361090099, -1358335423, -1946605511, -1291650922, 758150187, 560748912}, 21 - Color.blue(0)).intern())) {
                            b = -1;
                        } else {
                            int i7 = f921 + 45;
                            f923 = i7 % 128;
                            int i8 = i7 % 2;
                        }
                        break;
                    case 1773646829:
                        if ((str.equals(m1001(new int[]{1074844025, -1309268499, -1393226612, 42552615, 558646799, -423177542, 1683514304, -488126982, -1270631222, -1755738862}, 17 - TextUtils.indexOf((CharSequence) "", '0')).intern()) ? 'M' : '*') == 'M') {
                            b = 1;
                        } else {
                            b = -1;
                        }
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                        return m995((Class) cz.m633(list, 0, Class.class));
                    case 1:
                        return m992((List<Class>) cz.m633(list, 0, List.class));
                    case 2:
                        return m1002(((Integer) cz.m633(list, 0, Integer.class)).intValue());
                    case 3:
                        return m999(((Integer) cz.m633(list, 0, Integer.class)).intValue());
                    case 4:
                        return m998(((Boolean) cz.m633(list, 0, Boolean.class)).booleanValue());
                    case 5:
                        return m994(((Integer) cz.m633(list, 0, Integer.class)).intValue());
                    case 6:
                        return m991(((Integer) cz.m633(list, 0, Integer.class)).intValue());
                    case 7:
                        return m993(((Boolean) cz.m633(list, 0, Boolean.class)).booleanValue(), list.size() > 1 ? ((Integer) cz.m633(list, 1, Integer.class)).intValue() : -1);
                    case 8:
                        return m1000((Class) cz.m633(list, 0, Class.class));
                    case 9:
                        return m997();
                    case 10:
                        return m996();
                    default:
                        break;
                }
            }
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private a m992(List<Class> list) {
            int i = f921 + 5;
            f923 = i % 128;
            if ((i % 2 == 0 ? 'W' : '7') != 'W') {
                this.f924.f915 = list;
            } else {
                this.f924.f915 = list;
                int i2 = 20 / 0;
            }
            return this;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static String m1001(int[] iArr, int i) {
            String str;
            synchronized (d.ﾇ) {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f922.clone();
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

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public final int m985() {
        return this.f918;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final List<Class> m986() {
        return this.f915;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final int m987() {
        return this.f919;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final List<Class> m988() {
        return this.f914;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final boolean m989() {
        return this.f917;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final Class m990() {
        return this.f916;
    }

    public hv() {
        mo974();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.hm
    /* JADX INFO: renamed from: ﻐ */
    public final void mo974() {
        super.mo974();
        this.f916 = null;
        this.f919 = 0;
        this.f917 = true;
        this.f914.clear();
        this.f915 = null;
        this.f918 = -1;
    }
}
