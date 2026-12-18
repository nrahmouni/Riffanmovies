package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class ba {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static int f109 = 0;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static char f112 = 13527;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static int f113 = 1;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f114;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static long f115;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private String f117;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f119;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f120;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f121;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f122;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String f123;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static char[] f111 = {20922, 6249, 49873, 59199, 44735, 29806, 14888, 49609, 38775, 23859, 'A', 18902, 37685, 56675, 9897, 28694, 47685, 938, 19945, 38673, 57520, 10989, 'M', 18903, 37655, 56677, 9897, 28701, 47689, 996, 19888, ' ', '-', 18847, 37705, 56635, 9957, 28759, 47617, 1011, 19901, 38767, 57561, 10891, 29813, 48679, 59573, 41254, 31723, 13773, 52821, 39140, 21155, 60230, 42243, 32732, 2155, 34961, 49488, 7057, 21996, 44633, 63677, 13048, 35613, 50514, 8090, 26666, 41593, 64723, 13979, 40939, 54868, 3215, 'F', 18899, 37645, 56698, 9901, 28702, 47628, 938, 19967, 38754, 57501, 10952, 29745, 48766, 2005, 20751, 39756, 58555, 12030, 30803, 49608, 3065, 21795, 40592, 59614, 12807, 31863, 50610, 3863, 22872};

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static long f110 = 8876893355069163954L;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private c f118 = c.f145;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private b f116 = b.f133;

    public enum b {
        f133,
        f136,
        f135,
        f134,
        f132,
        f130;


        /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
        private static int f126 = 1;

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static char f127;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private static char[] f128;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static int f131;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public static void m130() {
            f127 = (char) 5;
            f128 = new char[]{'N', 'O', 'E', 'W', 'R', '_', 'A', 'G', 'T', 'Q', 'U', 'I', 'D', 'S', 'P', 'K', 'V', 'L', 'Z', 'F', 'C', 'X', 'Y', '[', '\\'};
        }

        public static b valueOf(String str) {
            int i = f131 + 55;
            f126 = i % 128;
            int i2 = i % 2;
            b bVar = (b) Enum.valueOf(b.class, str);
            int i3 = f126 + 91;
            f131 = i3 % 128;
            if (i3 % 2 == 0) {
                return bVar;
            }
            throw null;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static b[] valuesCustom() {
            int i = f131 + 55;
            f126 = i % 128;
            int i2 = i % 2;
            b[] bVarArr = (b[]) values().clone();
            int i3 = f131 + 43;
            f126 = i3 % 128;
            int i4 = i3 % 2;
            return bVarArr;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static String m131(byte b, String str, int i) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (i.ﻏ) {
                char[] cArr2 = f128;
                char c = f127;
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

        static {
            m130();
            int i = f126 + 105;
            f131 = i % 128;
            int i2 = i % 2;
        }
    }

    public enum c {
        f145,
        f147,
        f148,
        f149,
        f146,
        f143;


        /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
        private static int f137 = 1;

        /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
        private static int f138;

        /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
        private static char f139;

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static char f140;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private static char f141;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static char f144;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public static void m132() {
            f141 = (char) 3580;
            f140 = (char) 18894;
            f139 = (char) 40909;
            f144 = (char) 9148;
        }

        public static c valueOf(String str) {
            int i = f137 + 45;
            f138 = i % 128;
            int i2 = i % 2;
            c cVar = (c) Enum.valueOf(c.class, str);
            int i3 = f138 + 3;
            f137 = i3 % 128;
            if (i3 % 2 != 0) {
                return cVar;
            }
            throw null;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static c[] valuesCustom() {
            int i = f137 + 61;
            f138 = i % 128;
            int i2 = i % 2;
            c[] cVarArr = (c[]) values().clone();
            int i3 = f137 + 63;
            f138 = i3 % 128;
            if (!(i3 % 2 != 0)) {
                return cVarArr;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static String m133(String str, int i) {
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
                            char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f141)) ^ ((c2 >>> 5) + f139)));
                            cArr3[1] = c3;
                            cArr3[0] = (char) (c2 - (((c3 >>> 5) + f140) ^ ((c3 + i3) ^ ((c3 << 4) + f144))));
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

        static {
            m132();
            int i = f137 + 9;
            f138 = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String m123() {
        StringBuilder sb = new StringBuilder();
        sb.append(m119((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 537516034, (char) (38749 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), "˭\u09d8尠窗", "勖愔亃瞮꒒みዡ搖\uf51e崢桵ꆰ藷쿩戜", "\u0000\u0000\u0000\u0000").intern());
        sb.append(this.f123);
        sb.append(m119(Color.green(0) + 1011439912, (char) View.MeasureSpec.makeMeasureSpec(0, 0), "⡏䥙娼ˌ", "㤭昕闋䉍虣箼ᱏ迳욦\ud81c\udbac", "\u0000\u0000\u0000\u0000").intern());
        String string = sb.toString();
        if (this.f119 != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(this.f119);
            sb2.append(m122((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 30, (char) View.MeasureSpec.getMode(0)).intern());
            string = sb2.toString();
            int i = f109 + 13;
            f113 = i % 128;
            int i2 = i % 2;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(string);
        sb3.append(m122((ViewConfiguration.getEdgeSlop() >> 16) + 14, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 32, (char) TextUtils.getOffsetBefore("", 0)).intern());
        String string2 = sb3.toString();
        int i3 = f113 + 35;
        f109 = i3 % 128;
        if (!(i3 % 2 != 0)) {
            return string2;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m125(c cVar) {
        int i = f113 + 17;
        f109 = i % 128;
        int i2 = i % 2;
        this.f118 = cVar;
        if (cVar != c.f143) {
            int i3 = f113 + 93;
            f109 = i3 % 128;
            if ((i3 % 2 != 0 ? '_' : ']') != ']') {
                this.f116 = b.f133;
                int i4 = 2 / 0;
            } else {
                this.f116 = b.f133;
            }
        }
        int i5 = AnonymousClass2.f124[cVar.ordinal()];
        if (i5 == 3 || i5 == 4 || i5 == 5) {
            m120();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x007b */
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m127(cn cnVar) {
        int i = f109 + 19;
        f113 = i % 128;
        int i2 = i % 2;
        cnVar.ﾒ();
        this.f123 = cnVar.ﻛ();
        this.f119 = cnVar.ﻐ();
        this.f121 = cnVar.ﮐ();
        if ((!m119(((Process.getThreadPriority(0) + 20) >> 6) + 1592379763, (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "現\ue9c9橞㈆", "潒僶鰰莐紋ꔆ稚", "\u0000\u0000\u0000\u0000").intern().equals(this.f121) ? '?' : (char) 5) == '?') {
            if (m119(ViewConfiguration.getPressedStateDuration() >> 16, (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), "鉢륋쩓羺", "蕣\udf01鵤샠愃䭿аﲮ", "\u0000\u0000\u0000\u0000").intern().equals(this.f121)) {
                this.f121 = m122(Color.rgb(0, 0, 0) + 16777219, 1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) (20980 - TextUtils.indexOf("", "", 0, 0))).intern();
                int i3 = f113 + 95;
                f109 = i3 % 128;
                int i4 = i3 % 2;
            }
        } else {
            this.f121 = m122(Color.rgb(0, 0, 0) + 16777219, 1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) (20980 - TextUtils.indexOf("", "", 0, 0))).intern();
            int i5 = f113 + 95;
            f109 = i5 % 128;
            int i6 = i5 % 2;
        }
        this.f120 = cnVar.ﱡ();
        this.f122 = cnVar.ﱟ();
        this.f117 = cnVar.ﻏ();
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m129() {
        int i = f113 + 97;
        f109 = i % 128;
        if (i % 2 == 0) {
            return m124(this.f116);
        }
        m124(this.f116);
        throw null;
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ba$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public static final /* synthetic */ int[] f124;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public static final /* synthetic */ int[] f125;

        static {
            int[] iArr = new int[b.valuesCustom().length];
            f125 = iArr;
            try {
                iArr[b.f130.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f125[b.f136.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f125[b.f135.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f125[b.f134.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f125[b.f132.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[c.valuesCustom().length];
            f124 = iArr2;
            try {
                iArr2[c.f147.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f124[c.f148.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f124[c.f149.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f124[c.f143.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f124[c.f146.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private String m117() {
        int i = f113 + 33;
        f109 = i % 128;
        int i2 = i % 2;
        String strName = this.f118.name();
        int i3 = f113 + 115;
        f109 = i3 % 128;
        int i4 = i3 % 2;
        return strName;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private String m118() {
        int i = f113;
        int i2 = i + 77;
        f109 = i2 % 128;
        int i3 = i2 % 2;
        if ((this.f120 != null ? '?' : 'Z') != '?') {
            return null;
        }
        int i4 = i + 15;
        f109 = i4 % 128;
        int i5 = i4 % 2;
        if (this.f122 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m119((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), "ᥪ矇\u0adc㒑", "ⅸ䖿잿콺៕댷\u2029逹ﷺⰵ\udb95⯑☑ᇯ䎾כֿ洋㗖\uea13퀀ᖺ⣚翨㣪", "\u0000\u0000\u0000\u0000").intern());
        sb.append(this.f120);
        sb.append(m122((ViewConfiguration.getJumpTapTimeout() >> 16) + 3, View.resolveSize(0, 0) + 71, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 40908)).intern());
        sb.append(this.f122);
        return sb.toString();
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String m121() {
        if (!(this.f123 != null)) {
            return null;
        }
        String strIntern = this.f121;
        if (strIntern == null) {
            return null;
        }
        if ((strIntern.equals(m122(3 - (Process.myPid() >> 22), TextUtils.lastIndexOf("", '0', 0) + 1, (char) (20980 - (ViewConfiguration.getScrollBarFadeDuration() >> 16))).intern()) ? ',' : 'K') == ',' && this.f118 != c.f146) {
            int i = f109 + 105;
            f113 = i % 128;
            int i2 = i % 2;
            strIntern = m122((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 11, (ViewConfiguration.getJumpTapTimeout() >> 16) + 46, (char) (59643 - (ViewConfiguration.getKeyRepeatDelay() >> 16))).intern();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f123);
        sb.append(m122(14 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 58 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) (34993 - Color.red(0))).intern());
        sb.append(strIntern);
        String string = sb.toString();
        int i3 = f109 + 13;
        f113 = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m122(int i, int i2, char c2) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f111[i2 + i3]) ^ (((long) i3) * f110)) ^ ((long) c2));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }

    public ba(String str) {
        this.f123 = str;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String m124(b bVar) {
        if (!(bVar == null)) {
            int i = AnonymousClass2.f125[bVar.ordinal()];
            if (i == 1) {
                return m119(Process.getGidForName("") + 1, (char) View.combineMeasuredStates(0, 0), "\ue9b5嚪\ue0fd\ue4ff", "篑蓚䜪怑\ue1b4甆촻㍎怊Ἤ尷⹕Ɒ씌呛퉋\uf78d\ue4cf競쐖銥裨", "\u0000\u0000\u0000\u0000").intern();
            }
            if (i == 2) {
                return String.format(m119(ViewConfiguration.getWindowTouchSlop() >> 8, (char) (ViewConfiguration.getLongPressTimeout() >> 16), "ꀆ廼ⶰᝆ", "㩊饵交扰칰품례璌\ue5ad\uf316뎋戧㙿\uf00fᇺ\u0ef0ᕁ掯ṣ〃ෆＸ\uf7de즛靚懊夀蒐촜뫪⭼읗\ufe6d\ue2b9隲氍ꄊ\ua4cd\uf0c7퐞\uf594濕\ueed5멓緀\u0604봈ෳ즉녷뀠ﭢঈ穌ᓵ嫡骟欙\ue1a0扂贻ᝋ", "\u0000\u0000\u0000\u0000").intern(), this.f123, this.f121, this.f117);
            }
            if (i == 3) {
                return String.format(m119(811298963 - (ViewConfiguration.getEdgeSlop() >> 16), (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 53744), "鍽孰\uf030泑", "⚱벽鬵ᄪ鉪㡥츲뫘␚抱최瀍隊蘕嚸ᓳꅃ難鱅聨꣤⪔䔪鈱ぽ沴\ued06沠绦\udd6f鏷껿䎥絒꠳搳㛳샹ꐉ樯\udf17쌑ᮿݏ璣测䑥\u0097\uf4bb﯅ꄙ⍾쿉\udb95盛", "\u0000\u0000\u0000\u0000").intern(), this.f123, this.f121);
            }
            if (i == 4) {
                return m122((ViewConfiguration.getEdgeSlop() >> 16) + 30, View.resolveSizeAndState(0, 0, 0) + 74, (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1)).intern();
            }
            if (i == 5) {
                String strIntern = m119((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1, (char) (38969 - View.MeasureSpec.getSize(0)), "ꟃ羗㧘쾘", "閍\u0f6e쐟Ⱂ븣維\ueddaᡝ\udc4c\uf238䗯喴ᇻ㶩⫆뙀\ud803蚻蘐३柯\ude1f冕ࢣઃ⼃", "\u0000\u0000\u0000\u0000").intern();
                int i2 = f109 + 21;
                f113 = i2 % 128;
                if (!(i2 % 2 == 0)) {
                    return strIntern;
                }
                throw null;
            }
        }
        int i3 = f113 + 65;
        f109 = i3 % 128;
        if ((i3 % 2 != 0 ? '6' : ' ') != '6') {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x013a, code lost:
    
        if ((r1 != com.ironsource.adqualitysdk.sdk.i.ba.c.f146) != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0141, code lost:
    
        if (r1 == com.ironsource.adqualitysdk.sdk.i.ba.c.f146) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0168, code lost:
    
        r1 = m124(r13.f116);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x016e, code lost:
    
        if (r1 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0170, code lost:
    
        r4 = new java.lang.StringBuilder();
        r4.append(m122(android.view.View.MeasureSpec.getMode(0) + 9, 22 - android.graphics.Color.alpha(0), (char) android.view.Gravity.getAbsoluteGravity(0, 0)).intern());
        r4.append(r1);
        r0.append(r4.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x019b, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.n.ﻐ(m122(13 - (android.view.ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (android.view.ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 9 - android.text.TextUtils.indexOf((java.lang.CharSequence) "", '0'), (char) (android.media.AudioTrack.getMinVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x01c2, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m120() {
        /*
            Method dump skipped, instruction units count: 451
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ba.m120():void");
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m126(b bVar) {
        int i = f113 + 109;
        f109 = i % 128;
        if (!(i % 2 != 0)) {
            this.f116 = bVar;
            m125(c.f143);
        } else {
            this.f116 = bVar;
            m125(c.f143);
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final boolean m128() {
        c cVar = this.f118;
        if (cVar != c.f147) {
            if ((cVar != c.f148 ? 'X' : 'G') != 'G') {
                int i = f109 + 47;
                f113 = i % 128;
                if (i % 2 == 0) {
                    c cVar2 = c.f145;
                    throw null;
                }
                if (cVar != c.f145) {
                    int i2 = f113 + 27;
                    f109 = i2 % 128;
                    if ((i2 % 2 != 0 ? '(' : (char) 1) != '(') {
                        return false;
                    }
                    throw null;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m119(int i, char c2, String str, String str2, String str3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (j.ﾒ) {
            char[] cArr4 = (char[]) cArr3.clone();
            char[] cArr5 = (char[]) cArr.clone();
            cArr4[0] = (char) (c2 ^ cArr4[0]);
            cArr5[2] = (char) (cArr5[2] + ((char) i));
            int length = cArr2.length;
            char[] cArr6 = new char[length];
            j.ﻐ = 0;
            while (true) {
                int i2 = j.ﻐ;
                if (i2 < length) {
                    int i3 = (i2 + 2) % 4;
                    int i4 = (i2 + 3) % 4;
                    int i5 = cArr4[i2 % 4] * 32718;
                    char c3 = cArr5[i3];
                    char c4 = (char) ((i5 + c3) % 65535);
                    j.ｋ = c4;
                    cArr5[i4] = (char) (((cArr4[i4] * 32718) + c3) / 65535);
                    cArr4[i4] = c4;
                    int i6 = j.ﻐ;
                    cArr6[i6] = (char) (((((long) (c4 ^ cArr2[i6])) ^ f115) ^ ((long) f114)) ^ ((long) f112));
                    j.ﻐ = i6 + 1;
                } else {
                    str4 = new String(cArr6);
                }
            }
        }
        return str4;
    }
}
