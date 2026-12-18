package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.ironsource.adqualitysdk.sdk.ISAdQualityCustomMediationRevenue;
import com.ironsource.adqualitysdk.sdk.ISAdQualityMediationNetwork;
import com.ironsource.adqualitysdk.sdk.R;
import java.util.Collections;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class ak {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f4 = 1;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f5;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private final ax f9;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private boolean f10;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int[] f7 = {2094579259, -1379537717, -2085660492, 869151432, 903032347, 547164408, 1191891304, -87243759, -656985281, 1899473992, 2147099519, 1470694587, -1616454559, 1503493146, -1710259946, 1202049857, -1240026151, 974460477};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f8 = {'C', 25875, 51850, 12401, 38332, 64282, 24799, 50811, 11262, 37222, 63060, 23429, 49453, 9913, 35912, 61889, 22349, 48306, 8809, 34579, 60556, 21043, 47021, 7498, 33497, 59469, 19962, 45862, 6154, 32143, 58154, 18603, 44590, 5063, 31041, 57004, 17448, 43287, 3717, 29741, 55715, 16171, 42202, 2625, 28600, 54631, 14873, 40842, 1289, 27315, 53296, 13791, 39751, 244, 26156, 51984, 12437, 38422, 64419, 24873, 50890, 11329, 'C', 25875, 51850, 12401, 38332, 64282, 24799, 50811, 11262, 37222, 63060, 23429, 49453, 9913, 35912, 61889, 22349, 48306, 8809, 34579, 60556, 21043, 47021, 7498, 33497, 59469, 19962, 45862, 6154, 32143, 58154, 18603, 44590, 5063, 31041, 57004, 17448, 43273, 3737, 29742, 55712, 16173, 42182, 2642, 28669, 54638, 14940, 40847, 1284, 27378, 53296, 13775, 39768, 255, 26239, 52062, 12433, 38416, 64433, 24934, 50897, 11332, 37352, 63339, 23794, 49537, 10000, 36031, 62012, 22483, 48461, 8946, 34876, 60834, 21122, 47119, 7612, 33583, 59603, 19970, 45952, 6496, 32481, 58241, 18697, 44712, 5160, 31195, 57172, 17538, 43618, 4079, 29852, 55823, 16307, 42350, 2721, 28764, 54720, 15158, 41210, 1439, 27419, 53439, 13858, 39846, 337, 26306, 6483, 31783, 54196, 10515, 35994, 57961, 31203, 57168, 13017, 34881, 'a', 25858, 51860, 12346, 38311, 64332, 24773, 50800, 'u', 25884, 51853, 12322, 38321, 64347, 24776, 50797};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f6 = -7614355510583990926L;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ JSONObject m24(ak akVar, ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        int i = f4 + 17;
        f5 = i % 128;
        int i2 = i % 2;
        JSONObject jSONObjectM29 = m29(iSAdQualityCustomMediationRevenue);
        int i3 = f5 + 57;
        f4 = i3 % 128;
        int i4 = i3 % 2;
        return jSONObjectM29;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static JSONObject m29(ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        dk dkVar = new dk();
        dkVar.ﾇ(true);
        dkVar.ﻛ(Double.valueOf(iSAdQualityCustomMediationRevenue.getRevenue()));
        dkVar.ｋ(m27(iSAdQualityCustomMediationRevenue.getMediationNetwork()));
        dkVar.ﻐ(iSAdQualityCustomMediationRevenue.getPlacement());
        JSONObject jSONObject = dkVar.ﻛ();
        int i = f5 + 55;
        f4 = i % 128;
        int i2 = i % 2;
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ ax m30(ak akVar) {
        int i = f5 + 107;
        int i2 = i % 128;
        f4 = i2;
        int i3 = i % 2;
        ax axVar = akVar.f9;
        int i4 = i2 + 71;
        f5 = i4 % 128;
        if ((i4 % 2 != 0 ? 'O' : '>') != 'O') {
            return axVar;
        }
        int i5 = 64 / 0;
        return axVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private boolean m34(ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        if (iSAdQualityCustomMediationRevenue == null) {
            return false;
        }
        if (iSAdQualityCustomMediationRevenue.getRevenue() < 0.0d) {
            int i = f5 + 55;
            f4 = i % 128;
            int i2 = i % 2;
            n.ﻐ(m28(new int[]{1539288035, -2044068693, 1236177411, 584287002, -1806784742, -576803014, -594459417, 582118488, 605154402, 2130284189, 1653296393, 702607237, -1716675478, 254688898, 1590052673, -2103564681}, 33 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern(), m28(new int[]{707595153, -351969792, 674255082, -1186328441, -1908375730, -1822714859, 960298743, -1792339411, -1772820768, -1277632656, -499234418, 1363279653, -1198600496, 891201343, 280849393, 1207193725, 695862594, -337816098, 412596950, -640986931, 1590052673, -2103564681, 1978460924, -1091187760, 132651280, -2014947537, -1270087199, -952193824, -11379966, 827392690, 1575076592, -1107888948, -1101117365, 289872756}, Process.getGidForName("") + 68).intern());
            return false;
        }
        if (m25(iSAdQualityCustomMediationRevenue.getMediationNetwork())) {
            if (m32(iSAdQualityCustomMediationRevenue.getAdType())) {
                return true;
            }
            n.ﻐ(m28(new int[]{1539288035, -2044068693, 1236177411, 584287002, -1806784742, -576803014, -594459417, 582118488, 605154402, 2130284189, 1653296393, 702607237, -1716675478, 254688898, 1590052673, -2103564681}, (Process.myTid() >> 22) + 32).intern(), m31((KeyEvent.getMaxKeyCode() >> 16) + 108, 62 - (KeyEvent.getMaxKeyCode() >> 16), (char) (ViewConfiguration.getScrollBarSize() >> 8)).intern());
            return false;
        }
        int i3 = f5 + 15;
        f4 = i3 % 128;
        int i4 = i3 % 2;
        n.ﻐ(m28(new int[]{1539288035, -2044068693, 1236177411, 584287002, -1806784742, -576803014, -594459417, 582118488, 605154402, 2130284189, 1653296393, 702607237, -1716675478, 254688898, 1590052673, -2103564681}, 32 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), m31(TextUtils.indexOf("", "", 0) + 62, TextUtils.getOffsetBefore("", 0), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern());
        int i5 = f5 + 95;
        f4 = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean m25(ISAdQualityMediationNetwork iSAdQualityMediationNetwork) {
        if (iSAdQualityMediationNetwork == null) {
            return false;
        }
        int i = f4 + 39;
        f5 = i % 128;
        int i2 = i % 2;
        String strM27 = m27(iSAdQualityMediationNetwork);
        if (i2 != 0) {
            TextUtils.isEmpty(strM27);
            try {
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if ((!TextUtils.isEmpty(strM27) ? '\f' : '&') != '\f') {
            return false;
        }
        int i3 = f4 + 31;
        f5 = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ boolean m26(ak akVar) {
        int i = f4 + 43;
        int i2 = i % 128;
        f5 = i2;
        int i3 = i % 2;
        boolean z = akVar.f10;
        int i4 = i2 + 111;
        f4 = i4 % 128;
        if ((i4 % 2 == 0 ? 'L' : (char) 7) != 'L') {
            return z;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ boolean m33(ak akVar, boolean z) {
        int i = f4;
        int i2 = i + 55;
        f5 = i2 % 128;
        int i3 = i2 % 2;
        akVar.f10 = z;
        int i4 = i + R.styleable.AppCompatTheme_windowMinWidthMinor;
        f5 = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public ak(ax axVar) {
        this.f9 = axVar;
        ji.ｋ().ﻛ(new jf() { // from class: com.ironsource.adqualitysdk.sdk.i.ak.2
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ak.2.5

                    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                    private static int f12 = 0;

                    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                    private static int f13 = 1;

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    private static int[] f14 = {2021090716, -56670383, -916671756, -1963451209, 158197227, -1800375646, 1926547179, -1980354249, -251462498, -1354540345, -1236338105, -1196346869, 1579866417, 2002748715, -945706649, 1979894415, -1984455466, -698115778};

                    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                    private static String m36(int[] iArr, int i) {
                        String str;
                        synchronized (d.ﾇ) {
                            char[] cArr = new char[4];
                            char[] cArr2 = new char[iArr.length << 1];
                            int[] iArr2 = (int[]) f14.clone();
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

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    public final void m37() throws Exception {
                        int i = f13 + 103;
                        f12 = i % 128;
                        if (!(i % 2 == 0)) {
                            ak.m26(ak.this);
                            try {
                                throw null;
                            } catch (Throwable th) {
                                throw th;
                            }
                        } else if (ak.m26(ak.this)) {
                            ak.m30(ak.this).ﻐ(m36(new int[]{-638106459, 1934979984, -220688607, 956241831, -1919236838, -1986767602, -1739069842, 22791544, 1676545103, 662583075, 2142220737, -961711105}, (ViewConfiguration.getTapTimeout() >> 16) + 24).intern());
                            ak.m33(ak.this, false);
                            int i2 = f13 + 7;
                            f12 = i2 % 128;
                            int i3 = i2 % 2;
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m35(@NonNull final ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        int i = f4 + 123;
        f5 = i % 128;
        int i2 = i % 2;
        if (m34(iSAdQualityCustomMediationRevenue)) {
            s.ﻛ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ak.5

                /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
                private static int f16 = 0;

                /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
                private static int f17 = 1;

                /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                private static int f18 = 0;

                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                private static char f19 = 0;

                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                private static long f20 = 6566127689784953448L;

                /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                private static String m38(int i3, char c, String str, String str2, String str3) {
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
                        cArr5[2] = (char) (cArr5[2] + ((char) i3));
                        int length = cArr2.length;
                        char[] cArr6 = new char[length];
                        j.ﻐ = 0;
                        while (true) {
                            int i4 = j.ﻐ;
                            if (i4 < length) {
                                int i5 = (i4 + 2) % 4;
                                int i6 = (i4 + 3) % 4;
                                int i7 = cArr4[i4 % 4] * 32718;
                                char c2 = cArr5[i5];
                                char c3 = (char) ((i7 + c2) % 65535);
                                j.ｋ = c3;
                                cArr5[i6] = (char) (((cArr4[i6] * 32718) + c2) / 65535);
                                cArr4[i6] = c3;
                                int i8 = j.ﻐ;
                                cArr6[i8] = (char) (((((long) (c3 ^ cArr2[i8])) ^ f20) ^ ((long) f18)) ^ ((long) f19));
                                j.ﻐ = i8 + 1;
                            } else {
                                str4 = new String(cArr6);
                            }
                        }
                    }
                    return str4;
                }

                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m39() {
                    int i3 = f17 + 73;
                    f16 = i3 % 128;
                    int i4 = i3 % 2;
                    ak.m30(ak.this).ﻛ(m38(261718382 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) TextUtils.getTrimmedLength(""), "滴馁匏҆", "閇\ud9bf귡绠な崲娙莡哢ꨴ蟕쓕㒥줵\ud83e\u2450ꃘ\uf6ef枉풧△", "੨卽鉘嬟").intern(), Collections.singletonList(ak.m24(ak.this, iSAdQualityCustomMediationRevenue)));
                    ak.m33(ak.this, true);
                    int i5 = f17 + 85;
                    f16 = i5 % 128;
                    if ((i5 % 2 != 0 ? (char) 11 : '>') != 11) {
                    } else {
                        throw null;
                    }
                }
            }, as.ﻐ().ﺙ());
        }
        int i3 = f5 + 13;
        f4 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m27(ISAdQualityMediationNetwork iSAdQualityMediationNetwork) {
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.ADMOB) {
            int i = f5 + 109;
            f4 = i % 128;
            return (i % 2 == 0 ? m28(new int[]{-1416935936, -1870916322, -1599992611, -178358419}, (ViewConfiguration.getFadingEdgeLength() % 25) + 4) : m28(new int[]{-1416935936, -1870916322, -1599992611, -178358419}, 5 - (ViewConfiguration.getFadingEdgeLength() >> 16))).intern();
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.DT_FAIR_BID) {
            return m28(new int[]{-231184948, -2092786356, -983193274, -381664093}, (ViewConfiguration.getLongPressTimeout() >> 16) + 7).intern();
        }
        if (!(iSAdQualityMediationNetwork != ISAdQualityMediationNetwork.HELIUM)) {
            return m28(new int[]{-2015239621, -887947085, 549693568, 608918031}, 6 - View.resolveSize(0, 0)).intern();
        }
        if ((iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.LEVEL_PLAY ? '\\' : '3') != '\\') {
            if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.MAX) {
                return m31(Color.red(0) + 8, (ViewConfiguration.getTouchSlop() >> 8) + 180, (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)))).intern();
            }
            if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.UNITY) {
                String strIntern = m31(7 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), 189 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) Drawable.resolveOpacity(0, 0)).intern();
                int i2 = f4 + 71;
                f5 = i2 % 128;
                if (i2 % 2 == 0) {
                    return strIntern;
                }
                int i3 = 37 / 0;
                return strIntern;
            }
            if (!(iSAdQualityMediationNetwork != ISAdQualityMediationNetwork.SELF_MEDIATED)) {
                return m28(new int[]{-486545385, -1531874444, -64195124, -440541167, -824957293, -863121247}, TextUtils.getCapsMode("", 0, 0) + 12).intern();
            }
            if ((iSAdQualityMediationNetwork != ISAdQualityMediationNetwork.OTHER ? (char) 24 : '\b') == 24) {
                return "";
            }
            int i4 = f5 + 9;
            f4 = i4 % 128;
            return i4 % 2 == 0 ? m28(new int[]{1808733009, -542980471, 1721613191, -12525561}, 5 >>> (ViewConfiguration.getScrollDefaultDelay() >>> R.styleable.AppCompatTheme_windowMinWidthMinor)).intern() : m28(new int[]{1808733009, -542980471, 1721613191, -12525561}, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 5).intern();
        }
        return m31(10 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), View.getDefaultSize(0, 0) + 170, (char) (6432 - (ViewConfiguration.getDoubleTapTimeout() >> 16))).intern();
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static boolean m32(ISAdQualityAdType iSAdQualityAdType) {
        if ((iSAdQualityAdType != ISAdQualityAdType.INTERSTITIAL ? '-' : 'W') != '-') {
            return true;
        }
        int i = f4 + 61;
        f5 = i % 128;
        int i2 = i % 2;
        if (iSAdQualityAdType == ISAdQualityAdType.VIDEO) {
            return true;
        }
        int i3 = f4 + 27;
        f5 = i3 % 128;
        int i4 = i3 % 2;
        if ((iSAdQualityAdType != ISAdQualityAdType.REWARDED_VIDEO ? '&' : '<') != '&') {
            return true;
        }
        int i5 = f4 + 27;
        f5 = i5 % 128;
        int i6 = i5 % 2;
        return iSAdQualityAdType == ISAdQualityAdType.REWARDED;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m31(int i, int i2, char c) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f8[i2 + i3]) ^ (((long) i3) * f6)) ^ ((long) c));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m28(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f7.clone();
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
