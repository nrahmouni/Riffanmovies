package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.VideoView;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import com.inmobi.commons.core.configs.RootConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class jx {

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static int f200 = 0;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static int f201 = 1;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static Field f203;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static Field f207;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static Class f208;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static Field f209;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static Field f210;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Object f211;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int[] f205 = {-1923904062, 1352515179, -760308427, -1709564255, 302879637, 476994724, -2117450483, -641312175, 1768947303, 1127123419, 447320613, 611676961, 1929253129, 339476148, 1424911335, 1654046350, 1448923684, -811017972};

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static long f206 = 2420180939209451931L;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f202 = 0;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static char f204 = (char) 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static List<View> m229() {
        int i = f200 + 19;
        f201 = i % 128;
        int i2 = i % 2;
        int i3 = f201 + 23;
        f200 = i3 % 128;
        try {
            if (!(i3 % 2 == 0)) {
                throw null;
            }
            if ((f208 != null ? (char) 18 : 'X') == 18) {
                if (!(f211 != null)) {
                    Class<?> cls = Class.forName(m239(new int[]{555387842, -2013086787, -1425610566, -1386611521, 1237234858, 1950363136, -238519485, -102738963, 92223296, -2126077007, -243354794, 555987868, -1240001916, 1007430018, 291133235, 1930611849}, 'P' - AndroidCharacter.getMirror('0')).intern());
                    f208 = cls;
                    f211 = cls.getMethod(m239(new int[]{1778691217, -1468407431, -233598046, -795076234, -1468552969, 412712052}, 11 - View.MeasureSpec.getMode(0)).intern(), new Class[0]).invoke(null, new Object[0]);
                    int i4 = f200 + 17;
                    f201 = i4 % 128;
                    int i5 = i4 % 2;
                }
            } else {
                Class<?> cls2 = Class.forName(m239(new int[]{555387842, -2013086787, -1425610566, -1386611521, 1237234858, 1950363136, -238519485, -102738963, 92223296, -2126077007, -243354794, 555987868, -1240001916, 1007430018, 291133235, 1930611849}, 'P' - AndroidCharacter.getMirror('0')).intern());
                f208 = cls2;
                f211 = cls2.getMethod(m239(new int[]{1778691217, -1468407431, -233598046, -795076234, -1468552969, 412712052}, 11 - View.MeasureSpec.getMode(0)).intern(), new Class[0]).invoke(null, new Object[0]);
                int i6 = f200 + 17;
                f201 = i6 % 128;
                int i7 = i6 % 2;
            }
            return m236(f208, f211);
        } catch (Throwable th) {
            String strIntern = m227(ViewConfiguration.getKeyRepeatDelay() >> 16, (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1), "蕯圝ᩫ\uf5df", "셶ୡ輗ߧ瑿ߟz键肮躁롯\uf36f", "⦛헀㖽↖").intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m239(new int[]{-900831722, -1736110050, 1542342729, 609300590, -484840107, 786431277, 2131312034, 1493420663, 1574923121, -1608806561, -34301074, -1872324279, -368897939, 1818455703, 1237234858, 1950363136, 736630255, 1703946158}, 36 - (ViewConfiguration.getScrollFriction() > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (ViewConfiguration.getScrollFriction() == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1))).intern());
            sb.append(th.getLocalizedMessage());
            n.ﱡ(strIntern, sb.toString());
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static View.OnClickListener m232(View view) {
        try {
            Object objM226 = m226(view);
            if (objM226 == null) {
                return null;
            }
            Class<?> cls = objM226.getClass();
            synchronized (ju.class) {
                if (f209 == null) {
                    f209 = m228(cls, m239(new int[]{1136170089, 226630617, -367168446, -1546278135, -1448747092, -351468026, 1094552337, -1411966917}, KeyEvent.keyCodeFromString(RootConfig.DEFAULT_URL) + 16).intern());
                }
            }
            return (View.OnClickListener) f209.get(objM226);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m237(MediaPlayer mediaPlayer, hj.a aVar) {
        Field fieldM228;
        MediaPlayer.OnSeekCompleteListener onSeekCompleteListener;
        int i = f201 + 13;
        f200 = i % 128;
        try {
            if ((i % 2 != 0 ? 'D' : (char) 16) != 'D') {
                fieldM228 = m228(MediaPlayer.class, m239(new int[]{-1467473614, -1703507003, 1558417728, -1040949433, 1105852153, -567080721, -861949381, -1493733318, 1991901057, -832310979, -396467703, -432722303}, (TypedValue.complexToFloat(0) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (TypedValue.complexToFloat(0) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)) + 23).intern());
                onSeekCompleteListener = (MediaPlayer.OnSeekCompleteListener) fieldM228.get(mediaPlayer);
                if (!(onSeekCompleteListener instanceof hj)) {
                    fieldM228.set(mediaPlayer, new hj(onSeekCompleteListener, aVar));
                }
            } else {
                fieldM228 = m228(MediaPlayer.class, m239(new int[]{-1467473614, -1703507003, 1558417728, -1040949433, 1105852153, -567080721, -861949381, -1493733318, 1991901057, -832310979, -396467703, -432722303}, 92 % (TypedValue.complexToFloat(1) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (TypedValue.complexToFloat(1) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1))).intern());
                onSeekCompleteListener = (MediaPlayer.OnSeekCompleteListener) fieldM228.get(mediaPlayer);
                if (!(onSeekCompleteListener instanceof hj)) {
                    fieldM228.set(mediaPlayer, new hj(onSeekCompleteListener, aVar));
                }
            }
            int i2 = f200 + 93;
            f201 = i2 % 128;
            int i3 = i2 % 2;
        } catch (Exception e) {
            kb.m280(m227(ViewConfiguration.getJumpTapTimeout() >> 16, (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), "蕯圝ᩫ\uf5df", "셶ୡ輗ߧ瑿ߟz键肮躁롯\uf36f", "⦛헀㖽↖").intern(), m227((Process.getThreadPriority(0) + 20) >> 6, (char) Color.red(0), "\uddb5임搳蝐", "ﻬ蚈Ꝗ\ue482\ue14b磮들刿ԯⶢᄊ蘮삼㫲겒ꦾ聤膪ᓏ嬌ᡶ⸡㏶ꍖᾁ℻\u1c8e⳺뤓涿◈㠮昊妏蟻먿枺⠡", "⦛헀㖽↖").intern(), (Throwable) e, false);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static View.OnTouchListener m238(View view) {
        try {
            Object objM226 = m226(view);
            if (objM226 == null) {
                return null;
            }
            Class<?> cls = objM226.getClass();
            synchronized (ju.class) {
                if (f203 == null) {
                    f203 = m228(cls, m239(new int[]{-1998069456, 1337773769, 1665038695, -1241914322, -1448747092, -351468026, 1094552337, -1411966917}, KeyEvent.getDeadChar(0, 0) + 16).intern());
                }
            }
            return (View.OnTouchListener) f203.get(objM226);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m230(View view, hc.d dVar) {
        View.OnClickListener onClickListenerM232 = m232(view);
        if (!(onClickListenerM232 instanceof hc)) {
            view.setOnClickListener(new hc(onClickListenerM232, dVar));
            int i = f200 + 83;
            f201 = i % 128;
            int i2 = i % 2;
        }
        int i3 = f200 + 95;
        f201 = i3 % 128;
        if ((i3 % 2 == 0 ? 'b' : '?') != 'b') {
            return;
        }
        int i4 = 17 / 0;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m233(MediaPlayer mediaPlayer, hd.e eVar) {
        int i = f201 + 45;
        f200 = i % 128;
        int i2 = i % 2;
        try {
            Field fieldM228 = m228(MediaPlayer.class, m227((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1690403865, (char) (Color.red(0) + 4883), "᪓솄፤묓", "쩣\udbee洑\uf6f2᪽㚆緧Ḹ\uf0e7縵霚駁띪혥빥", "⦛헀㖽↖").intern());
            MediaPlayer.OnInfoListener onInfoListener = (MediaPlayer.OnInfoListener) fieldM228.get(mediaPlayer);
            if (onInfoListener instanceof hd) {
                return;
            }
            fieldM228.set(mediaPlayer, new hd(onInfoListener, eVar));
            int i3 = f201 + 5;
            f200 = i3 % 128;
            int i4 = i3 % 2;
        } catch (Exception e) {
            kb.m280(m227(KeyEvent.getMaxKeyCode() >> 16, (char) TextUtils.getOffsetAfter(RootConfig.DEFAULT_URL, 0), "蕯圝ᩫ\uf5df", "셶ୡ輗ߧ瑿ߟz键肮躁롯\uf36f", "⦛헀㖽↖").intern(), m239(new int[]{-338193475, -472757021, -1727675446, 111624720, 1630474755, 1614818785, -892682005, -678146655, 1953239672, 1934030154, -1803596905, -691560447, -253275399, -624747524, 1991901057, -832310979, -396467703, -432722303}, 35 - ((Process.getThreadPriority(0) + 20) >> 6)).intern(), (Throwable) e, false);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static List<View> m236(Class cls, Object obj) throws Exception {
        if ((f207 == null ? 'H' : (char) 19) == 'H') {
            int i = f201 + 35;
            f200 = i % 128;
            int i2 = i % 2;
            Field declaredField = cls.getDeclaredField(m227(TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0') + 1, (char) (5438 - AndroidCharacter.getMirror('0')), "瘄ᗳๅ鬕", "⛍Ꜧ웥냷쵾斑", "⦛헀㖽↖").intern());
            f207 = declaredField;
            declaredField.setAccessible(true);
        }
        Object obj2 = f207.get(obj);
        if (obj2 instanceof List ? false : true) {
            if (obj2 instanceof View[]) {
                return Arrays.asList((View[]) f207.get(obj));
            }
            ArrayList arrayList = new ArrayList();
            int i3 = f201 + 113;
            f200 = i3 % 128;
            int i4 = i3 % 2;
            return arrayList;
        }
        return (List) f207.get(obj);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m239(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f205.clone();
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
                    int i9 = d.ﻛ;
                    int i10 = d.ﾒ;
                    cArr[0] = (char) (i10 >>> 16);
                    cArr[1] = (char) i10;
                    int i11 = d.ｋ;
                    cArr[2] = (char) (i11 >>> 16);
                    cArr[3] = (char) i11;
                    d.ﾒ(iArr2);
                    int i12 = d.ﻛ;
                    cArr2[i12 << 1] = cArr[0];
                    cArr2[(i12 << 1) + 1] = cArr[1];
                    cArr2[(i12 << 1) + 2] = cArr[2];
                    cArr2[(i12 << 1) + 3] = cArr[3];
                    d.ﻛ = i12 + 2;
                } else {
                    str = new String(cArr2, 0, i);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static MediaPlayer m225(VideoView videoView) {
        Field fieldM228;
        int i = f200 + 115;
        f201 = i % 128;
        char c = 5;
        try {
            if (i % 2 != 0) {
                fieldM228 = m228(VideoView.class, m239(new int[]{-19716437, 1466371404, -2146731544, 875908546, 520464034, 835968042}, TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL) + 12).intern());
                if (fieldM228 == null) {
                    return null;
                }
            } else {
                fieldM228 = m228(VideoView.class, m239(new int[]{-19716437, 1466371404, -2146731544, 875908546, 520464034, 835968042}, IronSourceConstants.REWARDED_VIDEO_FETCH_AVAILABILITY_FALSE % TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL)).intern());
                if (fieldM228 == null) {
                    c = '_';
                }
                if (c == '_') {
                    return null;
                }
            }
            MediaPlayer mediaPlayer = (MediaPlayer) fieldM228.get(videoView);
            int i2 = f200 + 25;
            f201 = i2 % 128;
            if (i2 % 2 != 0) {
                return mediaPlayer;
            }
            try {
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        } catch (Exception e) {
            kb.m280(m227(View.combineMeasuredStates(0, 0), (char) (Process.myPid() >> 22), "蕯圝ᩫ\uf5df", "셶ୡ輗ߧ瑿ߟz键肮躁롯\uf36f", "⦛헀㖽↖").intern(), m239(new int[]{-338193475, -472757021, -1727675446, 111624720, -1071797832, -1740749983, -892639246, 1862697340, -778259287, 1026853203, 1919967807, 2040085846}, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 23).intern(), (Throwable) e, false);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m234(MediaPlayer mediaPlayer, he.a aVar) {
        int i = f200 + 23;
        f201 = i % 128;
        int i2 = i % 2;
        try {
            Field fieldM228 = m228(MediaPlayer.class, m239(new int[]{1136170089, 226630617, 1105852153, -567080721, -1440583948, 934742380, -1698051916, -496321564, 1867588837, 2111740736, 668844379, 1486729200}, Color.blue(0) + 21).intern());
            MediaPlayer.OnCompletionListener onCompletionListener = (MediaPlayer.OnCompletionListener) fieldM228.get(mediaPlayer);
            if (onCompletionListener instanceof he) {
                return;
            }
            fieldM228.set(mediaPlayer, new he(onCompletionListener, aVar));
            int i3 = f201 + 41;
            f200 = i3 % 128;
            int i4 = i3 % 2;
        } catch (Exception e) {
            kb.m280(m227(ViewConfiguration.getJumpTapTimeout() >> 16, (char) (ViewConfiguration.getLongPressTimeout() >> 16), "蕯圝ᩫ\uf5df", "셶ୡ輗ߧ瑿ߟz键肮躁롯\uf36f", "⦛헀㖽↖").intern(), m227(472391825 - TextUtils.getOffsetBefore(RootConfig.DEFAULT_URL, 0), (char) (((Process.getThreadPriority(0) + 20) >> 6) + 25909), "酖⠠㔜\uf765", "봄邢᳧池\uefb7↚솧雜㧢\udf82ꒂ\ue32fၸ蕩氀貏꽹볏\uf178놞帻璟﨨橨銘潱㇤\u05cd흜Ὁ밄\ue689괅嘦喆뾴\u038bᠦԌ∺踪", "⦛헀㖽↖").intern(), (Throwable) e, false);
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static Object m226(View view) {
        try {
            synchronized (ju.class) {
                if (f210 == null) {
                    f210 = m228(View.class, m239(new int[]{-2038419368, -677480854, 1867588837, 2111740736, 1983353245, -577017425, 516020469, 1922639966}, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 12).intern());
                }
            }
            return f210.get(view);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m235(MediaPlayer mediaPlayer, hf.c cVar) {
        int i = f200 + 37;
        f201 = i % 128;
        int i2 = i % 2;
        try {
            Field fieldM228 = m228(MediaPlayer.class, m227((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 199864813, (char) (42965 - (TypedValue.complexToFraction(0, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (TypedValue.complexToFraction(0, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD, StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1))), "ᐥᙎ헴膧", "鄰\ud974팈祽쩘緝\uf50b\udf92䪟闏굊ᬶ뺔Ⅷ⺆툔\ud848甸枿", "⦛헀㖽↖").intern());
            MediaPlayer.OnPreparedListener onPreparedListener = (MediaPlayer.OnPreparedListener) fieldM228.get(mediaPlayer);
            if (!(onPreparedListener instanceof hf)) {
                fieldM228.set(mediaPlayer, new hf(onPreparedListener, cVar));
            }
            int i3 = f201 + 41;
            f200 = i3 % 128;
            int i4 = i3 % 2;
        } catch (Exception e) {
            kb.m280(m227(TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL, 0, 0), (char) TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL, 0), "蕯圝ᩫ\uf5df", "셶ୡ輗ߧ瑿ߟz键肮躁롯\uf36f", "⦛헀㖽↖").intern(), m239(new int[]{-338193475, -472757021, -1727675446, 111624720, 1630474755, 1614818785, -892682005, -678146655, 1953239672, 1934030154, -310556463, -1551829289, -862212217, 1724229271, 1771150069, -1589732459, 1991901057, -832310979, -396467703, -432722303}, 39 - TextUtils.getOffsetBefore(RootConfig.DEFAULT_URL, 0)).intern(), (Throwable) e, false);
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static Field m228(Class cls, String str) {
        Field declaredField;
        int i = f200 + 69;
        f201 = i % 128;
        try {
            if ((i % 2 == 0 ? '-' : '\n') != '\n') {
                declaredField = cls.getDeclaredField(str);
            } else {
                declaredField = cls.getDeclaredField(str);
            }
            declaredField.setAccessible(true);
            int i2 = f200 + 39;
            f201 = i2 % 128;
            if ((i2 % 2 == 0 ? '(' : '^') != '(') {
                return declaredField;
            }
            throw null;
        } catch (Exception e) {
            kb.m280(m227(View.MeasureSpec.getSize(0), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), "蕯圝ᩫ\uf5df", "셶ୡ輗ߧ瑿ߟz键肮躁롯\uf36f", "⦛헀㖽↖").intern(), m227((-2045575255) - Gravity.getAbsoluteGravity(0, 0), (char) ExpandableListView.getPackedPositionType(0L), "ꤥዿ㖆䆪", "⥠\udd9c팔쌚簀톊┫䥅\ude1bܐ\ue033ഥ㑅\udfab펮芅\ud944輜綰\ud9f0꓅˹䆻젠賏", "⦛헀㖽↖").intern(), (Throwable) e, false);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m231(View view, hk.d dVar) {
        View.OnTouchListener onTouchListenerM238 = m238(view);
        if (!(onTouchListenerM238 instanceof hk)) {
            view.setOnTouchListener(new hk(onTouchListenerM238, dVar));
            int i = f201 + 59;
            f200 = i % 128;
            int i2 = i % 2;
        }
        int i3 = f200 + 45;
        f201 = i3 % 128;
        if (i3 % 2 != 0) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m227(int i, char c, String str, String str2, String str3) {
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
            cArr4[0] = (char) (c ^ cArr4[0]);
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
                    char c2 = cArr5[i3];
                    char c3 = (char) ((i5 + c2) % 65535);
                    j.ｋ = c3;
                    cArr5[i4] = (char) (((cArr4[i4] * 32718) + c2) / 65535);
                    cArr4[i4] = c3;
                    int i6 = j.ﻐ;
                    cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f206) ^ ((long) f202)) ^ ((long) f204));
                    j.ﻐ = i6 + 1;
                } else {
                    str4 = new String(cArr6);
                }
            }
        }
        return str4;
    }
}
