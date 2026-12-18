package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.protobuf.ByteString;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class hp extends hm {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private int f164;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private List<Class> f165 = new ArrayList();

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private boolean f166;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private Class f167;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final Class m98() {
        return this.f167;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final boolean m99() {
        return this.f166;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final int m100() {
        return this.f164;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final List<Class> m101() {
        return this.f165;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m103(Class cls) {
        this.f167 = cls;
    }

    public static class e extends hm.c implements ck {

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static int f169 = 1;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static int f171;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private hp f172 = new hp();

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static char[] f170 = {'s', 15742, 31298, 46853, 62485, 12791, 28359, 44009, 59575, 9653, 25447, 41031, 56608, 's', 15728, 31327, 46881, 62506, 12782, 28359, 43985, 59580, 9600, 28274, 21375, 5206, 55586, 39438, 24558, 229, 50643, 34475, 19383, 3447, 52809, 45862, 29738, 14639, 64237, 49089, 24751, 'a', 15743, 31314, 46876, 62467, 12771, 28363, 43995, 59569, 9622, 25468, 41050, 56592, 6704, 22323, 38139, 53715, 3751, 19347, 35173, 50809, 37838, 44752, 59901, 9395, 26540, 41548, 64868, 14452, 31518, 46649, 61651, 13301, 20159, 35231, 50320, 1858, 17020, 40200, 55356, 6858, 21974, 62738, 51231, 36662, 16962, 366, 50318, 39818, 24242, 7658, 53479, 38431, 21805, 10327, 61277, 41591, 24981, 9378, 64473, 'a', 15743, 31314, 46853, 62485, 12791, 28359, 44009, 59575, 9658, 25449, 41031, 56619, 6701, 22303, 40499, 41791, 58372, 10613, 27225, 31407, 18339, 146, 52720, 36549};

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static long f168 = -4304465796164666085L;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private e m105(int i) {
            int i2 = f171 + 61;
            f169 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i3 = i2 % 2;
            this.f172.f164 = i;
            int i4 = f169 + 61;
            f171 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i5 = i4 % 2;
            return this;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private e m108() {
            int i = f169 + 63;
            f171 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            if (i % 2 == 0) {
                this.f172.m102();
            } else {
                this.f172.m102();
                int i2 = 96 / 0;
            }
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final e m111(Class cls) {
            int i = f171 + 55;
            f169 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            this.f172.f167 = cls;
            int i3 = f169 + 99;
            f171 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final e m114(int i) {
            hp hpVar;
            int i2;
            int i3 = f171 + 41;
            int i4 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            f169 = i4;
            if (!(i3 % 2 == 0)) {
                hpVar = this.f172;
                i2 = i | ((hm) hpVar).ﻛ;
            } else {
                hpVar = this.f172;
                i2 = i ^ ((hm) hpVar).ﻛ;
            }
            ((hm) hpVar).ﻛ = i2;
            int i5 = i4 + 93;
            f171 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i6 = i5 % 2;
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private e m106(boolean z) {
            int i = f171 + 17;
            f169 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            this.f172.f166 = z;
            int i3 = f169 + 79;
            f171 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if ((i3 % 2 != 0 ? '5' : (char) 25) == 25) {
                return this;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private e m109(Class cls) {
            int i = f169 + 9;
            f171 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            if (!(i % 2 != 0)) {
                this.f172.f165.add(cls);
                return this;
            }
            this.f172.f165.add(cls);
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final e m110(int i) {
            int i2 = f171;
            int i3 = i2 + 17;
            f169 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
            hp hpVar = this.f172;
            ((hm) hpVar).ﾇ = i | ((hm) hpVar).ﾇ;
            int i5 = i2 + 61;
            f169 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i6 = i5 % 2;
            return this;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:47:0x01bc */
        /* JADX WARN: Code duplicated, block: B:7:0x0052 */
        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final Object m113(String str, List<Object> list, ch chVar) {
            char c;
            int iIntValue;
            int i = f171 + 5;
            f169 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            byte b = 6;
            char c2 = 14;
            switch (str.hashCode()) {
                case -1347544616:
                    if (!str.equals(m104(18 - (ViewConfiguration.getWindowTouchSlop() >> 8), 23 - View.resolveSize(0, 0), (char) (28161 - Color.green(0))).intern())) {
                        b = -1;
                    } else {
                        int i3 = f171 + 67;
                        f169 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
                        int i4 = i3 % 2;
                        b = 2;
                    }
                    break;
                case -923635536:
                    if (!str.equals(m104(TextUtils.indexOf("", "", 0, 0) + 13, ExpandableListView.getPackedPositionType(0L), (char) (Process.getGidForName("") + 1)).intern())) {
                        b = -1;
                    } else {
                        int i5 = f171 + 1;
                        f169 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
                        int i6 = i5 % 2;
                        b = 0;
                    }
                    break;
                case -216533736:
                    if (!str.equals(m104((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 9, 13 - TextUtils.indexOf("", ""), (char) KeyEvent.keyCodeFromString("")).intern())) {
                        b = -1;
                    } else {
                        b = 1;
                    }
                    break;
                case 94094958:
                    if (!str.equals(m104((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 5, TextUtils.getOffsetAfter("", 0) + 121, (char) (31437 - (KeyEvent.getMaxKeyCode() >> 16))).intern())) {
                        b = -1;
                    } else {
                        int i7 = f169 + 53;
                        f171 = i7 % ByteString.CONCATENATE_BY_COPY_SIZE;
                        b = i7 % 2 == 0 ? (byte) 8 : (byte) 119;
                    }
                    break;
                case 108404047:
                    if ((str.equals(m104(5 - TextUtils.getOffsetBefore("", 0), TextUtils.lastIndexOf("", '0', 0) + 117, (char) (40513 - Drawable.resolveOpacity(0, 0))).intern()) ? 'J' : '\b') == 'J') {
                        b = 7;
                    } else {
                        b = -1;
                    }
                    break;
                case 387034026:
                    if (!str.equals(m104((ViewConfiguration.getJumpTapTimeout() >> 16) + 18, (ViewConfiguration.getTapTimeout() >> 16) + 83, (char) (Color.alpha(0) + 62817)).intern())) {
                        b = -1;
                    } else {
                        b = 5;
                    }
                    break;
                case 391966482:
                    if (!str.equals(m104(21 - TextUtils.indexOf("", "", 0), Color.green(0) + 41, (char) (ViewConfiguration.getTapTimeout() >> 16)).intern())) {
                        b = -1;
                    } else {
                        int i8 = f171 + 13;
                        f169 = i8 % ByteString.CONCATENATE_BY_COPY_SIZE;
                        if ((i8 % 2 == 0 ? (char) 25 : 'U') == 'U') {
                            b = 3;
                        } else {
                            b = 4;
                        }
                    }
                    break;
                case 1067445448:
                    if (!str.equals(m104(14 - Process.getGidForName(""), View.combineMeasuredStates(0, 0) + 101, (char) (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern())) {
                        b = -1;
                    }
                    break;
                case 1423210564:
                    if (!str.equals(m104((Process.myPid() >> 22) + 21, 62 - ((Process.getThreadPriority(0) + 20) >> 6), (char) (37806 - TextUtils.indexOf((CharSequence) "", '0', 0, 0))).intern())) {
                        b = -1;
                    } else {
                        b = 4;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    return m111((Class) cz.ﾇ(list, 0, Class.class));
                case 1:
                    return m105(((Integer) cz.ﾇ(list, 0, Integer.class)).intValue());
                case 2:
                    return m106(((Boolean) cz.ﾇ(list, 0, Boolean.class)).booleanValue());
                case 3:
                    return m110(((Integer) cz.ﾇ(list, 0, Integer.class)).intValue());
                case 4:
                    return m114(((Integer) cz.ﾇ(list, 0, Integer.class)).intValue());
                case 5:
                    boolean zBooleanValue = ((Boolean) cz.ﾇ(list, 0, Boolean.class)).booleanValue();
                    if (list.size() > 1) {
                        c = 4;
                    } else {
                        c = 4;
                        c2 = 4;
                    }
                    if (c2 != c) {
                        int i9 = f169 + 5;
                        f171 = i9 % ByteString.CONCATENATE_BY_COPY_SIZE;
                        int i10 = i9 % 2;
                        iIntValue = ((Integer) cz.ﾇ(list, 1, Integer.class)).intValue();
                    } else {
                        iIntValue = -1;
                    }
                    return m107(zBooleanValue, iIntValue);
                case 6:
                    return m109((Class) cz.ﾇ(list, 0, Class.class));
                case 7:
                    return m108();
                case 8:
                    return m112();
                default:
                    return null;
            }
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m104(int i, int i2, char c) {
            String str;
            synchronized (a.ﻛ) {
                char[] cArr = new char[i];
                a.ｋ = 0;
                while (true) {
                    int i3 = a.ｋ;
                    if (i3 < i) {
                        cArr[i3] = (char) ((((long) f170[i2 + i3]) ^ (((long) i3) * f168)) ^ ((long) c));
                        a.ｋ = i3 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            }
            return str;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private e m107(boolean z, int i) {
            int i2 = f169;
            int i3 = i2 + 103;
            f171 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
            hp hpVar = this.f172;
            ((hm) hpVar).ﻐ = z;
            ((hm) hpVar).ﾒ = i;
            int i5 = i2 + 59;
            f171 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i6 = i5 % 2;
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final hp m112() {
            int i = f169 + 103;
            int i2 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            f171 = i2;
            int i3 = i % 2;
            hp hpVar = this.f172;
            int i4 = i2 + 101;
            f169 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if (i4 % 2 == 0) {
                throw null;
            }
            return hpVar;
        }
    }

    public hp() {
        super.ﻐ();
        this.f167 = null;
        this.f164 = 0;
        this.f166 = true;
        this.f165.clear();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m102() {
        super.ﻐ();
        this.f167 = null;
        this.f164 = 0;
        this.f166 = true;
        this.f165.clear();
    }
}
