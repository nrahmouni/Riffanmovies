package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class bc {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f162 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static List<String> f163;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f164;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f165;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static Map<String, List<? extends gi>> f166;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f167;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static void m144() {
        f165 = -3797466717238892259L;
        f164 = 35;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static List<String> m146() {
        int i = f167;
        int i2 = i + 121;
        f162 = i2 % 128;
        int i3 = i2 % 2;
        List<String> list = f163;
        int i4 = i + 93;
        f162 = i4 % 128;
        if ((i4 % 2 == 0 ? '_' : 'N') == 'N') {
            return list;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static List<gi> m147() {
        List<gi> listAsList = Arrays.asList(new gc(), new fy(), new fw());
        int i = f162 + 111;
        f167 = i % 128;
        if ((i % 2 != 0 ? (char) 22 : (char) 30) != 22) {
            return listAsList;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static gi m148() {
        ga gaVar = new ga();
        int i = f167 + 113;
        f162 = i % 128;
        int i2 = i % 2;
        return gaVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static List<? extends gi> m150(gi... giVarArr) {
        int i = f162 + 15;
        f167 = i % 128;
        char c = i % 2 != 0 ? ',' : (char) 3;
        List<? extends gi> listAsList = Arrays.asList(giVarArr);
        if (c == ',') {
            int i2 = 39 / 0;
        }
        return listAsList;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m145(int i, int i2, int i3, String str, boolean z) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (b.ﻛ) {
            char[] cArr2 = new char[i2];
            b.ｋ = 0;
            while (true) {
                int i4 = b.ｋ;
                if (i4 >= i2) {
                    break;
                }
                b.ﻐ = cArr[i4];
                cArr2[b.ｋ] = (char) (b.ﻐ + i3);
                int i5 = b.ｋ;
                cArr2[i5] = (char) (cArr2[i5] - f164);
                b.ｋ = i5 + 1;
            }
            if (i > 0) {
                b.ﾇ = i;
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr2, 0, cArr3, 0, i2);
                int i6 = b.ﾇ;
                System.arraycopy(cArr3, 0, cArr2, i2 - i6, i6);
                int i7 = b.ﾇ;
                System.arraycopy(cArr3, i7, cArr2, 0, i2 - i7);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                b.ｋ = 0;
                while (true) {
                    int i8 = b.ｋ;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr4[i8] = cArr2[(i2 - i8) - 1];
                    b.ｋ = i8 + 1;
                }
                cArr2 = cArr4;
            }
            str2 = new String(cArr2);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m149(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.ﾒ) {
            char[] cArr2 = f.ﾒ(f165, cArr, i);
            f.ﾇ = 4;
            while (true) {
                int i2 = f.ﾇ;
                if (i2 < cArr2.length) {
                    f.ﻛ = i2 - 4;
                    int i3 = f.ﾇ;
                    cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f165));
                    f.ﾇ++;
                } else {
                    str2 = new String(cArr2, 4, cArr2.length - 4);
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static Map<String, List<gi>> m151() {
        ArrayList arrayList = new ArrayList(f166.keySet());
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int i = f167 + 25;
            f162 = i % 128;
            if ((i % 2 == 0 ? '[' : '_') != '_') {
                f166.get((String) it.next());
                throw null;
            }
            String str = (String) it.next();
            List<? extends gi> list = f166.get(str);
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator<? extends gi> it2 = list.iterator();
                int i2 = f162 + 1;
                f167 = i2 % 128;
                while (true) {
                    int i3 = i2 % 2;
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        int i4 = f167 + 53;
                        f162 = i4 % 128;
                        int i5 = i4 % 2;
                        gi next = it2.next();
                        if (m152(next)) {
                            int i6 = f162 + 73;
                            f167 = i6 % 128;
                            int i7 = i6 % 2;
                            arrayList2.add(next);
                            i2 = f167 + 23;
                            f162 = i2 % 128;
                        }
                    }
                }
                map.put(str, arrayList2);
            }
        }
        int i8 = f167 + 9;
        f162 = i8 % 128;
        int i9 = i8 % 2;
        return map;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m153() {
        int i = f162 + 67;
        f167 = i % 128;
        String strIntern = m149("뱭밬」葼懘奴嘗嫺ᡸ㷰\uf2bb빧\uf4fc艛鼶\ue586元昑㮎", (i % 2 != 0 ? 'A' : 'G') != 'A' ? 1 - (ViewConfiguration.getJumpTapTimeout() >> 16) : 0 >> (ViewConfiguration.getJumpTapTimeout() / 71)).intern();
        int i2 = f162 + 99;
        f167 = i2 % 128;
        int i3 = i2 % 2;
        return strIntern;
    }

    static {
        m144();
        f163 = Arrays.asList(m149("┢╣ꥤ\ueb43鱌쀝㤨Ꝉ脾꒔鶟䏢涮᬴\uf015\u181a젒ｮ", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1).intern(), m149("䂹䃸㿵\udebf巻嚌\u0cd4替\ue4a5㈅ꡣ艕࠵趺엎", 1 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), m149("䗒䖓磨诧鶲ᆑ妌ꚶ\ue1ce甘ﴻ䈜൞쪬邡᧻\ua8cd⻥㐇", -TextUtils.indexOf((CharSequence) "", '0')).intern());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(m145(3 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 5 - KeyEvent.keyCodeFromString(""), 125 - KeyEvent.normalizeMetaState(0), "\ufff3\n\uffe7\b\u0015", true).intern(), m150(new fx()));
        char c = '\n';
        linkedHashMap.put(m145((ViewConfiguration.getScrollBarSize() >> 8) + 7, TextUtils.lastIndexOf("", '0', 0) + 10, (KeyEvent.getMaxKeyCode() >> 16) + 135, "�\u0016\u000b\n\uffdd\f\u000f\uffdd\t", false).intern(), m150(new gb()));
        linkedHashMap.put(m149("ᘉᙈ恡櫘\ueae6ऌ뢒퇽눒涆ᰟ㕃", Color.alpha(0) + 1).intern(), m150(new fz()));
        linkedHashMap.put(m145(3 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 9 - Color.alpha(0), KeyEvent.keyCodeFromString("") + 132, "\u0002\u0004￡\u0018\u0013\u0004￣\u0000\r", false).intern(), m150(new ge.a(), new ge.c()));
        linkedHashMap.put(m149("邔郖蠅Ꟛ᭽\ue171疄\u2067㒁藷턜쓟\ud812㩥", (KeyEvent.getMaxKeyCode() >> 16) + 1).intern(), m150(new gg()));
        linkedHashMap.put(m149("㩱㨲狊嗛ꩥᮿ螀酀鹱缹⌚痁狪삻", View.combineMeasuredStates(0, 0) + 1).intern(), m150(new gf()));
        linkedHashMap.put(m149("瀁灇搁䖴㏩ൽ韭ࣛ퐗槿㍵\uec49", -MotionEvent.axisFromString("")).intern(), m150(new gh()));
        linkedHashMap.put(m145(4 - (ViewConfiguration.getJumpTapTimeout() >> 16), Color.red(0) + 7, View.resolveSize(0, 0) + 128, "\u0015\f\u0004￩\u0007\f￥", true).intern(), m150(new gd()));
        linkedHashMap.put(m149("ﾬ￪\uf022᠐皨饖쩜䶚宙\ufdd7", -MotionEvent.axisFromString("")).intern(), m150(new gm()));
        linkedHashMap.put(m149("ᾡῩ〱\uf32a\ue40b奕Ⅰ\udf2e뮘㷸", 1 - TextUtils.getOffsetAfter("", 0)).intern(), m150(new gk()));
        linkedHashMap.put(m149("뎮돧梋\udde7\uf3bfǸྐ좇ី敳", 1 - TextUtils.getOffsetAfter("", 0)).intern(), m150(new gj()));
        linkedHashMap.put(m149("壱墸Ꜻ蓘͈칉嚌㡺ﳷ\uaaca\uf215\udcf7ၰᕉ龟", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern(), m150(new gl()));
        linkedHashMap.put(m149("\udf0f\udf46薥䠗\uea43\uecca驂텺笨衛㻌㗺鞄㟅", ((Process.getThreadPriority(0) + 20) >> 6) + 1).intern(), m150(new gn()));
        linkedHashMap.put(m149("\ue27f\ue232鯍흤낖\uf2b1Է议", TextUtils.getOffsetBefore("", 0) + 1).intern(), m150(new go()));
        linkedHashMap.put(m149("毭殠귈ヱⲟ쒼\ue2a5ូ쿼ꀾ䘭\uf335⍩", Color.rgb(0, 0, 0) + 16777217).intern(), m150(new gp.b(), new gp.d()));
        linkedHashMap.put(m149("䟞䞓鸋⅝䰌\uf779\uf30b眴\ue3c9鏵", -TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern(), m150(new gq()));
        linkedHashMap.put(m149("⑩␤ᭋꁾﰄ爯爐윲聯ᚽ횵⎻", 1 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern(), m150(new gr()));
        linkedHashMap.put(m145((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 4, 141 - (Process.myPid() >> 22), "\u000f￥�\u000b\b", false).intern(), m150(new gw(), new gw.c()));
        linkedHashMap.put(m145(4 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 9 - TextUtils.indexOf("", "", 0), (Process.myPid() >> 22) + 136, "￩�\u0010￫\u0000\u0011\u0004\u000f￼", true).intern(), m150(new gs()));
        linkedHashMap.put(m149("েঔꪤ胸朷쏔劣封귇Ꝛ", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern(), m150(new gu()));
        linkedHashMap.put(m145(TextUtils.indexOf("", "") + 3, 12 - View.combineMeasuredStates(0, 0), 140 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), "\b\r￫�\u0005\u0007\u000b�\u000f\uffd9\n�", true).intern(), m150(new gt()));
        linkedHashMap.put(m145(3 - Color.green(0), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 6, 140 - View.MeasureSpec.getMode(0), "\u0001\u0006\u0010￫\ufff8\u0007", false).intern(), m150(new gv()));
        linkedHashMap.put(m145(View.resolveSize(0, 0) + 7, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 7, 138 - TextUtils.getOffsetAfter("", 0), "￭\ufffe\u0007￼\ufffe\u0007\r", false).intern(), m150(new gx()));
        linkedHashMap.put(m149("\u0b5b\u0b0e븡ქ룭흒슶菎꽖돱是杕", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern(), m150(new hb(), new hb.b()));
        linkedHashMap.put(m149("ἣή㌾ۓᣗ婖풇⏧묻㻊", (ViewConfiguration.getJumpTapTimeout() >> 16) + 1).intern(), m150(new gz.c(), new gz.e()));
        linkedHashMap.put(m149("뚆뛟쮵줾ᐾꋉ᭪⼍ኗ왜", (ViewConfiguration.getWindowTouchSlop() >> 8) + 1).intern(), m150(new ha()));
        f166 = Collections.unmodifiableMap(linkedHashMap);
        int i = f162 + 123;
        f167 = i % 128;
        if (i % 2 != 0) {
            c = 20;
        }
        if (c != 20) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static boolean m152(gi giVar) {
        int i = f167 + 7;
        f162 = i % 128;
        int i2 = i % 2;
        try {
            if (!Prode.ﻐ()) {
                Class.forName(giVar.ﻐ());
            } else {
                giVar.ｋ();
                int i3 = f167 + 119;
                f162 = i3 % 128;
                int i4 = i3 % 2;
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
