package com.ironsource.adqualitysdk.sdk.i;

import android.R;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class v extends w<Activity> implements jh {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static char f398 = 0;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static int f399 = 1;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static char f400;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static int f401;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static char f402;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static char f403;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String f404;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private boolean f405;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private e f406;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private boolean f407;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private boolean f408;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private Class f409;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private boolean f410;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private jh f411;

    public class e extends w.e {

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static int f440 = 1;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static int f442;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private boolean f444 = false;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private String f445;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private int f446;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private boolean f447;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private String f448;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private static int[] f441 = {-94124944, 976727494, 1731474252, -1526525249, -1590939251, -1987077971, -1189439085, 446393717, 838473903, 830317635, 893789095, 2129519560, -379001805, 1226087563, 355878119, -1163777740, 509679782, -306611102};

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static long f443 = 3681616240420167750L;

        public e(v vVar, JSONObject jSONObject) {
            m865(jSONObject.optString(m872(new int[]{456581925, 333010295, -800874963, 526911697, -1411356241, -2079777307, 140116442, 1300303633}, TextUtils.lastIndexOf("", '0', 0, 0) + 15).intern()));
            m867(jSONObject.optString(m869("⋪⊝簇\udc24菒瀰쌼邴ꎛﴟ䈁ᆙ₶縳석鍁ꇬￋ䁫ᑏ⛚磰읛镤ꟻ梨", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern()));
            m864(jSONObject.optInt(m872(new int[]{-206103785, -256930901, -425967560, -49619672, -643147075, 1145594547}, 9 - Color.blue(0)).intern(), -1));
            m863(jSONObject.optBoolean(m872(new int[]{-760978804, 259606547, 1434341283, 565787366, 2028595829, -329778709, -1281314267, -1587787302, 852642138, -409340621}, 17 - TextUtils.getOffsetAfter("", 0)).intern()));
            m862(jSONObject.optBoolean(m869("꒣꓂⽢轇嚹㛸ᙁ황◚깵靱坰꛲ⵒᑮ행➥겦锩劇ꂯ⮀ሬ", 1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern()));
            ｋ(jSONObject.optString(m869("锚镰㓔铡䟺ﻩܢṔᑋ뗑蘴齦靉㛣", Process.myPid() >> 22).intern()));
            ｋ(TextUtils.isEmpty(jSONObject.optString(m869("鶓鷦슇抳㎒䮁獲ꬃ᳹䎈\uf250⨂鿛", TextUtils.getCapsMode("", 0, 0)).intern())) ? null : Arrays.asList(jSONObject.optString(m869("鶓鷦슇抳㎒䮁獲ꬃ᳹䎈\uf250⨂鿛", ViewConfiguration.getTapTimeout() >> 16).intern()).split(m869("硆硪胜煻ḕ", ImageFormat.getBitsPerPixel(0) + 1).intern())));
            ｋ(jSONObject.optBoolean(m869("ꨀꩵ쁋恾◅\u0a61攬\ueae4⭽䅂\ue437毢ꡕ쉿朱\ue902⤻䎘", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1).intern()));
            ﾒ(jSONObject.optBoolean(m869("썽쌈全\uf15d䜁蚷ߨ是䈄큵蛄\ue72e섮卙ה旅䁁", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), true));
            ﻛ(!TextUtils.isEmpty(jSONObject.optString(m869("锚镰㓔铡䟺ﻩܢṔᑋ뗑蘴齦靉㛣", (Process.getThreadPriority(0) + 20) >> 6).intern())) || jSONObject.optBoolean(m869("ꀑꁤ\ue778䝍曐几☹녥Ⅼ晱Ꜣっꉄ\ue54c\u242f늎⌰撦ꕪ㖎", ViewConfiguration.getWindowTouchSlop() >> 8).intern()) || jSONObject.optBoolean(m872(new int[]{-1385728159, 894828185, 1202365761, 1127767880, -1839593392, -1600191352, 953546408, -126578760, -1818870947, -2110693073}, 18 - KeyEvent.getDeadChar(0, 0)).intern()));
            ﻐ(jSONObject.optBoolean(m869("ꀑꁤ\ue778䝍曐几☹녥Ⅼ晱Ꜣっꉄ\ue54c\u242f늎⌰撦ꕪ㖎", KeyEvent.getMaxKeyCode() >> 16).intern()));
            ﱡ(jSONObject.optBoolean(m872(new int[]{-1649939842, 731490116, -933750370, -1479160481, 163791369, -754909593}, 10 - TextUtils.getOffsetBefore("", 0)).intern()));
            ﾇ(jSONObject.optBoolean(m869("옩왜绳\udec6뻔Ꞔ︽䝛䝄\ufff4缄왇쑩糜ﰍ䒑䔄ﴪ絖쎷숬稗碑", (-1) - MotionEvent.axisFromString("")).intern()));
            ﱟ(jSONObject.optBoolean(m869("龜便ᆇ놴딦끶\uf5c6僐硹邚瓮퇹ﭱᎬ\uf7e9匀稡鉔皑퐉ﴛ", ViewConfiguration.getTouchSlop() >> 8).intern()));
            ﺙ(jSONObject.optBoolean(m869("忂徫ᓵ듞穥ታ㪙\uf2ee\udeb4闐뮮珪嶆", ViewConfiguration.getEdgeSlop() >> 16).intern()));
            ﻛ(kc.ﾇ(jSONObject.optJSONArray(m869("嵋崽௭ꯂ֔鲷䕽簒\udc20諈쑟ﴔ弜\u09da䝇翇\ude66", Process.getGidForName("") + 1).intern())));
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public static /* synthetic */ boolean m866(e eVar) {
            int i = f440;
            int i2 = i + 123;
            f442 = i2 % 128;
            int i3 = i2 % 2;
            boolean z = eVar.f444;
            int i4 = i + 39;
            f442 = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public static /* synthetic */ String m868(e eVar) {
            int i = f442 + 51;
            int i2 = i % 128;
            f440 = i2;
            int i3 = i % 2;
            String str = eVar.f448;
            int i4 = i2 + 111;
            f442 = i4 % 128;
            if ((i4 % 2 != 0 ? '.' : ']') != '.') {
                return str;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public static /* synthetic */ boolean m870(e eVar) {
            int i = f442 + 87;
            int i2 = i % 128;
            f440 = i2;
            int i3 = i % 2;
            boolean z = eVar.f447;
            int i4 = i2 + 73;
            f442 = i4 % 128;
            if (!(i4 % 2 != 0)) {
                return z;
            }
            int i5 = 22 / 0;
            return z;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public static /* synthetic */ int m871(e eVar) {
            int i = f440;
            int i2 = i + 125;
            f442 = i2 % 128;
            boolean z = i2 % 2 == 0;
            int i3 = eVar.f446;
            if (!z) {
                throw null;
            }
            int i4 = i + 87;
            f442 = i4 % 128;
            if ((i4 % 2 != 0 ? (char) 25 : 'D') == 'D') {
                return i3;
            }
            int i5 = 98 / 0;
            return i3;
        }

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private e m862(boolean z) {
            int i = f442;
            int i2 = i + 11;
            f440 = i2 % 128;
            int i3 = i2 % 2;
            this.f444 = z;
            int i4 = i + 73;
            f440 = i4 % 128;
            if (i4 % 2 != 0) {
                return this;
            }
            int i5 = 60 / 0;
            return this;
        }

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private e m863(boolean z) {
            int i = f440 + 33;
            int i2 = i % 128;
            f442 = i2;
            int i3 = i % 2;
            this.f447 = z;
            int i4 = i2 + 77;
            f440 = i4 % 128;
            int i5 = i4 % 2;
            return this;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private e m865(String str) {
            int i = f440 + 65;
            int i2 = i % 128;
            f442 = i2;
            if (!(i % 2 == 0)) {
                this.f445 = str;
                throw null;
            }
            this.f445 = str;
            int i3 = i2 + 41;
            f440 = i3 % 128;
            if ((i3 % 2 == 0 ? (char) 5 : 'a') != 5) {
                return this;
            }
            int i4 = 40 / 0;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private e m867(String str) {
            int i = f440 + 85;
            int i2 = i % 128;
            f442 = i2;
            int i3 = i % 2;
            this.f448 = str;
            int i4 = i2 + 59;
            f440 = i4 % 128;
            if ((i4 % 2 == 0 ? (char) 20 : 'G') != 20) {
                return this;
            }
            int i5 = 59 / 0;
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static String m869(String str, int i) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (f.ﾒ) {
                char[] cArr2 = f.ﾒ(f443, cArr, i);
                f.ﾇ = 4;
                while (true) {
                    int i2 = f.ﾇ;
                    if (i2 < cArr2.length) {
                        f.ﻛ = i2 - 4;
                        int i3 = f.ﾇ;
                        cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f443));
                        f.ﾇ++;
                    } else {
                        str2 = new String(cArr2, 4, cArr2.length - 4);
                    }
                }
            }
            return str2;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static String m872(int[] iArr, int i) {
            String str;
            synchronized (d.ﾇ) {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f441.clone();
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
        public static /* synthetic */ String m873(e eVar) {
            int i = f440;
            int i2 = i + 35;
            f442 = i2 % 128;
            int i3 = i2 % 2;
            String str = eVar.f445;
            int i4 = i + 73;
            f442 = i4 % 128;
            if (!(i4 % 2 != 0)) {
                return str;
            }
            int i5 = 49 / 0;
            return str;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private e m864(int i) {
            int i2 = f440 + 53;
            int i3 = i2 % 128;
            f442 = i3;
            if (i2 % 2 == 0) {
                this.f446 = i;
            } else {
                this.f446 = i;
                int i4 = 73 / 0;
            }
            int i5 = i3 + 67;
            f440 = i5 % 128;
            int i6 = i5 % 2;
            return this;
        }
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private jh m812() {
        int i = f401 + 101;
        int i2 = i % 128;
        f399 = i2;
        int i3 = i % 2;
        jh jhVar = this.f411;
        int i4 = i2 + 109;
        f401 = i4 % 128;
        int i5 = i4 % 2;
        return jhVar;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static void m814() {
        f400 = (char) 16736;
        f402 = (char) 10434;
        f398 = (char) 65313;
        f403 = (char) 1798;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ jh m816(v vVar) {
        int i = f399 + 3;
        f401 = i % 128;
        if ((i % 2 != 0 ? (char) 22 : (char) 5) != 22) {
            return vVar.m812();
        }
        vVar.m812();
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ boolean m818(v vVar) {
        int i = f401 + 65;
        f399 = i % 128;
        boolean z = i % 2 != 0;
        boolean z2 = vVar.f410;
        if (z) {
            return z2;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ Class m820(v vVar, Class cls) {
        int i = f399 + 99;
        f401 = i % 128;
        boolean z = i % 2 != 0;
        vVar.f409 = cls;
        if (!z) {
            return cls;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ View m842(Object obj) {
        int i = f401 + 39;
        f399 = i % 128;
        int i2 = i % 2;
        View viewM828 = m828((Activity) obj);
        int i3 = f401 + 33;
        f399 = i3 % 128;
        int i4 = i3 % 2;
        return viewM828;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ void m845(Object obj, List list) {
        int i = f401 + 5;
        f399 = i % 128;
        char c = i % 2 == 0 ? (char) 16 : (char) 11;
        m829((Activity) obj, (List<WebView>) list);
        if (c == 16) {
            throw null;
        }
        int i2 = f399 + 9;
        f401 = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static /* synthetic */ String m810() {
        int i = f401 + 97;
        f399 = i % 128;
        if (i % 2 != 0) {
            return f404;
        }
        int i2 = 82 / 0;
        return f404;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static /* synthetic */ boolean m811(v vVar) {
        int i = f401 + 9;
        int i2 = i % 128;
        f399 = i2;
        int i3 = i % 2;
        boolean z = vVar.f407;
        int i4 = i2 + 57;
        f401 = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static String m813(Activity activity) {
        int i = f399 + 61;
        f401 = i % 128;
        boolean z = i % 2 != 0;
        int iHashCode = activity.hashCode();
        if (!z) {
            return Integer.toHexString(iHashCode);
        }
        Integer.toHexString(iHashCode);
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ boolean m819(v vVar, boolean z) {
        int i = f399 + 21;
        int i2 = i % 128;
        f401 = i2;
        char c = i % 2 != 0 ? '0' : '4';
        vVar.f405 = z;
        if (c == '0') {
            int i3 = 21 / 0;
        }
        int i4 = i2 + 93;
        f399 = i4 % 128;
        if ((i4 % 2 == 0 ? 'E' : (char) 20) == 20) {
            return z;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ boolean m821(v vVar) {
        int i = f401;
        int i2 = i + 65;
        f399 = i2 % 128;
        char c = i2 % 2 == 0 ? '=' : '0';
        boolean z = vVar.f405;
        if (c != '0') {
            throw null;
        }
        int i3 = i + 93;
        f399 = i3 % 128;
        if ((i3 % 2 == 0 ? (char) 23 : '\r') != 23) {
            return z;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ e m823(v vVar) {
        int i = f399;
        int i2 = i + 21;
        f401 = i2 % 128;
        int i3 = i2 % 2;
        e eVar = vVar.f406;
        int i4 = i + 99;
        f401 = i4 % 128;
        if (i4 % 2 == 0) {
            return eVar;
        }
        int i5 = 29 / 0;
        return eVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ boolean m830(v vVar) {
        int i = f401 + 71;
        int i2 = i % 128;
        f399 = i2;
        int i3 = i % 2;
        boolean z = vVar.f408;
        int i4 = i2 + 111;
        f401 = i4 % 128;
        if ((i4 % 2 != 0 ? '<' : 'O') == 'O') {
            return z;
        }
        throw null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(final Activity activity, final Bundle bundle) {
        m826(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.v.4
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m855() {
                if (v.m831(v.this, activity)) {
                    v.m816(v.this).onActivityCreated(activity, bundle);
                    v.m827();
                    v.m817(v.this, false);
                    Bundle bundle2 = bundle;
                    if (bundle2 == null) {
                        v.m822(v.this, false);
                        return;
                    }
                    v.m822(v.this, bundle2.getBoolean(v.m810()));
                    if (v.m830(v.this)) {
                        v.m817(v.this, true);
                    }
                    v.m819(v.this, true);
                }
            }
        });
        int i = f399 + 105;
        f401 = i % 128;
        if ((i % 2 != 0 ? (char) 31 : (char) 21) != 21) {
            int i2 = 98 / 0;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(final Activity activity) {
        m826(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.v.3
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m853() {
                if (v.m831(v.this, activity)) {
                    s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.v.3.4
                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final void m854() {
                            v.m816(v.this).onActivityDestroyed(activity);
                        }
                    });
                    if (v.m818(v.this) && v.m830(v.this) && activity.isFinishing()) {
                        v.this.m834(activity);
                    }
                }
            }
        });
        int i = f399 + 19;
        f401 = i % 128;
        int i2 = i % 2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(final Activity activity) {
        s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.v.8
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m860() {
                if (v.m831(v.this, activity)) {
                    v.m816(v.this).onActivityPaused(activity);
                }
            }
        });
        int i = f399 + 93;
        f401 = i % 128;
        int i2 = i % 2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(final Activity activity) {
        m826(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.v.10
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m850() {
                if (v.m831(v.this, activity)) {
                    s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.v.10.1
                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final void m851() {
                            v.m816(v.this).onActivityResumed(activity);
                        }
                    });
                    v.m832(v.this, false);
                    v.m817(v.this, true);
                    if ((!v.m830(v.this) || v.m821(v.this)) && !activity.isFinishing()) {
                        v vVar = v.this;
                        Activity activity2 = activity;
                        vVar.m843(activity2, v.m824(activity2));
                    }
                    v.m819(v.this, false);
                }
            }
        });
        int i = f399 + 63;
        f401 = i % 128;
        if (i % 2 == 0) {
        } else {
            throw null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(final Activity activity, final Bundle bundle) {
        m826(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.v.9
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m861() {
                if (v.m831(v.this, activity)) {
                    v.m816(v.this).onActivitySaveInstanceState(activity, bundle);
                    Bundle bundle2 = bundle;
                    if (bundle2 != null) {
                        bundle2.putBoolean(v.m810(), v.m830(v.this));
                    }
                    v.m832(v.this, true);
                }
            }
        });
        int i = f399 + 45;
        f401 = i % 128;
        if ((i % 2 != 0 ? (char) 20 : '+') == '+') {
        } else {
            throw null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(final Activity activity) {
        s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.v.6
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m857() {
                if (v.m831(v.this, activity)) {
                    v.m816(v.this).onActivityStarted(activity);
                }
            }
        });
        int i = f401 + 85;
        f399 = i % 128;
        if ((i % 2 == 0 ? '\n' : 'U') != 'U') {
            int i2 = 17 / 0;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(final Activity activity) {
        m826(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.v.7
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m858() {
                if (v.m831(v.this, activity)) {
                    s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.v.7.3
                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final void m859() {
                            v.m816(v.this).onActivityStopped(activity);
                        }
                    });
                    if (v.m818(v.this) && !v.m811(v.this) && activity.isFinishing()) {
                        v.this.m834(activity);
                    }
                }
            }
        });
        int i = f401 + 69;
        f399 = i % 128;
        if (i % 2 != 0) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ void m835(Object obj) {
        int i = f401 + 117;
        f399 = i % 128;
        int i2 = i % 2;
        m834((Activity) obj);
        int i3 = f399 + 81;
        f401 = i3 % 128;
        int i4 = i3 % 2;
    }

    static {
        char c;
        m814();
        f404 = m825("悠\ue81d⻄叕斌ᩬ捝⯉湾䈐\ud7ab풆┕뫂颼廥훀혛៲㧡\ue2c9ꃑ\ude23躑놇栯鯓洌놇栯鯓洌总蔦뛓ﵷ\uf8c3蛾ꢚ藹", 39 - ExpandableListView.getPackedPositionType(0L)).intern();
        int i = f401 + 75;
        f399 = i % 128;
        if (i % 2 == 0) {
            c = 22;
        } else {
            c = '3';
        }
        if (c == '3') {
        } else {
            throw null;
        }
    }

    public v(JSONObject jSONObject, iq iqVar) {
        super(iqVar);
        this.f408 = false;
        this.f410 = false;
        this.f407 = false;
        this.f405 = false;
        m846(jSONObject);
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private boolean m815(Activity activity) {
        char c;
        boolean z;
        Class<?> cls = activity.getClass();
        if (this.f409 == null) {
            return false;
        }
        if (e.m870(this.f406)) {
            c = 18;
        } else {
            c = 'S';
        }
        if (c != 'S') {
            boolean zEquals = this.f409.equals(cls);
            int i = f401 + 27;
            f399 = i % 128;
            if (i % 2 != 0) {
                return zEquals;
            }
            throw null;
        }
        boolean zIsAssignableFrom = this.f409.isAssignableFrom(cls);
        int i2 = f399 + 71;
        f401 = i2 % 128;
        if (i2 % 2 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return zIsAssignableFrom;
        }
        int i3 = 23 / 0;
        return zIsAssignableFrom;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ boolean m822(v vVar, boolean z) {
        int i = f401;
        int i2 = i + 59;
        f399 = i2 % 128;
        int i3 = i2 % 2;
        vVar.f408 = z;
        int i4 = i + 45;
        f399 = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ String m824(Activity activity) {
        int i = f401 + 45;
        f399 = i % 128;
        int i2 = i % 2;
        String strM813 = m813(activity);
        int i3 = f401 + 7;
        f399 = i3 % 128;
        int i4 = i3 % 2;
        return strM813;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ boolean m831(v vVar, Activity activity) {
        int i = f401 + 11;
        f399 = i % 128;
        boolean z = i % 2 != 0;
        boolean zM815 = vVar.m815(activity);
        if (!z) {
            int i2 = 48 / 0;
        }
        int i3 = f399 + 39;
        f401 = i3 % 128;
        if ((i3 % 2 != 0 ? '/' : (char) 1) == 1) {
            return zM815;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ void m836(Object obj, String str) {
        int i = f399 + 121;
        f401 = i % 128;
        int i2 = i % 2;
        m843((Activity) obj, str);
        int i3 = f399 + 49;
        f401 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m839(jh jhVar) {
        int i = f399 + 83;
        f401 = i % 128;
        boolean z = i % 2 == 0;
        this.f411 = jhVar;
        if (z) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ boolean m817(v vVar, boolean z) {
        int i = f401;
        int i2 = i + 33;
        f399 = i2 % 128;
        boolean z2 = i2 % 2 == 0;
        vVar.f410 = z;
        if (z2) {
            throw null;
        }
        int i3 = i + 77;
        f399 = i3 % 128;
        if ((i3 % 2 == 0 ? 'J' : '$') == '$') {
            return z;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ boolean m827() {
        int i = f399 + 103;
        f401 = i % 128;
        int i2 = i % 2;
        return false;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ boolean m832(v vVar, boolean z) {
        int i = f399;
        int i2 = i + 21;
        f401 = i2 % 128;
        int i3 = i2 % 2;
        vVar.f407 = z;
        int i4 = i + 17;
        f401 = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        int i5 = 6 / 0;
        return z;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final p<WebView, Activity> m837() {
        int i = f399;
        int i2 = i + 95;
        f401 = i2 % 128;
        int i3 = i2 % 2;
        int i4 = i + 51;
        f401 = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m840() {
        int i = f399 + 79;
        f401 = i % 128;
        if (i % 2 != 0) {
            ji.ｋ().ﻛ(this);
            throw null;
        }
        ji.ｋ().ﻛ(this);
        int i2 = f399 + 103;
        f401 = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        if (com.ironsource.adqualitysdk.sdk.i.v.e.m866(r3.f406) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
    
        if ((com.ironsource.adqualitysdk.sdk.i.v.e.m866(r3.f406)) != true) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002f, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.s.ﾇ(r4);
        r4 = com.ironsource.adqualitysdk.sdk.i.v.f399 + 47;
        com.ironsource.adqualitysdk.sdk.i.v.f401 = r4 % 128;
        r4 = r4 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.s.ｋ(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m826(com.ironsource.adqualitysdk.sdk.i.it r4) {
        /*
            r3 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.v.f401
            int r0 = r0 + 83
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.v.f399 = r1
            int r0 = r0 % 2
            r1 = 78
            if (r0 != 0) goto L11
            r0 = 65
            goto L12
        L11:
            r0 = r1
        L12:
            r2 = 0
            if (r0 == r1) goto L23
            com.ironsource.adqualitysdk.sdk.i.v$e r0 = r3.f406
            boolean r0 = com.ironsource.adqualitysdk.sdk.i.v.e.m866(r0)
            r1 = 19
            int r1 = r1 / r2
            if (r0 == 0) goto L2f
            goto L3d
        L21:
            r4 = move-exception
            throw r4
        L23:
            com.ironsource.adqualitysdk.sdk.i.v$e r0 = r3.f406
            boolean r0 = com.ironsource.adqualitysdk.sdk.i.v.e.m866(r0)
            r1 = 1
            if (r0 == 0) goto L2d
            r2 = r1
        L2d:
            if (r2 == r1) goto L3d
        L2f:
            com.ironsource.adqualitysdk.sdk.i.s.ﾇ(r4)
            int r4 = com.ironsource.adqualitysdk.sdk.i.v.f399
            int r4 = r4 + 47
            int r0 = r4 % 128
            com.ironsource.adqualitysdk.sdk.i.v.f401 = r0
            int r4 = r4 % 2
            return
        L3d:
            com.ironsource.adqualitysdk.sdk.i.s.ｋ(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.v.m826(com.ironsource.adqualitysdk.sdk.i.it):void");
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m833() {
        int i = f401 + 31;
        f399 = i % 128;
        int i2 = i % 2;
        ﾇ((p) null);
        m839((jh) null);
        ji.ｋ().ﻐ(this);
        int i3 = f399 + 81;
        f401 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m838(final Activity activity) {
        s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.v.2
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m852() {
                if (v.m831(v.this, activity)) {
                    v.m816(v.this).ﻛ(activity);
                }
            }
        });
        int i = f399 + 7;
        f401 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m841(final Activity activity) {
        s.ﾒ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.v.5
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m856() {
                if (v.m831(v.this, activity)) {
                    v.m816(v.this).ｋ(activity);
                }
            }
        });
        int i = f401 + 115;
        f399 = i % 128;
        if (!(i % 2 == 0)) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m846(JSONObject jSONObject) {
        e eVar = new e(this, jSONObject);
        ｋ(eVar);
        this.f406 = eVar;
        s.ﻐ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.v.1

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static int f412 = 0;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static int f413 = 1;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static long f414 = 4990807707552663920L;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static String m847(String str, int i) {
                String str2;
                Object charArray = str;
                if (str != null) {
                    charArray = str.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (f.ﾒ) {
                    char[] cArr2 = f.ﾒ(f414, cArr, i);
                    f.ﾇ = 4;
                    while (true) {
                        int i2 = f.ﾇ;
                        if (i2 < cArr2.length) {
                            f.ﻛ = i2 - 4;
                            int i3 = f.ﾇ;
                            cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f414));
                            f.ﾇ++;
                        } else {
                            str2 = new String(cArr2, 4, cArr2.length - 4);
                        }
                    }
                }
                return str2;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void m848() {
                try {
                    v vVar = v.this;
                    v.m820(vVar, Class.forName(e.m873(v.m823(vVar))));
                    s.ｋ(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.v.1.3
                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final void m849() {
                            v.this.m840();
                        }
                    });
                    int i = f412 + 31;
                    f413 = i % 128;
                    int i2 = i % 2;
                } catch (ClassNotFoundException e2) {
                    String strIntern = m847("ᕷၵ塡臱ᔶ奦쫵巈チ缬\ue0b5莘庶蓡虉Ꙁ摙ꪡ尭찄舅", TextUtils.getOffsetAfter("", 0)).intern();
                    StringBuilder sb = new StringBuilder();
                    sb.append(m847("呰ᔬ剿鿏吵尮샭䏰燂稼\ueab3鶶ᾃ膨豺롱╙꿲嘸퉿쌄\uf533箿\uecfa\ue8c6፹ᶱګ뚃㻼❰ⅹ尐", ViewConfiguration.getMaximumDrawingCacheSize() >> 24).intern());
                    sb.append(e.m873(v.m823(v.this)));
                    sb.append(m847("蠒镛駙⎖蠨\udc0b", (-1) - TextUtils.indexOf((CharSequence) "", '0', 0)).intern());
                    sb.append(e2.getLocalizedMessage());
                    n.ｋ(strIntern, sb.toString());
                }
            }
        });
        int i = f399 + 71;
        f401 = i % 128;
        if ((i % 2 != 0 ? '8' : (char) 31) != 31) {
            int i2 = 95 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static View m828(Activity activity) {
        int i = f399 + 105;
        f401 = i % 128;
        int i2 = i % 2;
        View viewFindViewById = activity.findViewById(R.id.content);
        int i3 = f399 + 7;
        f401 = i3 % 128;
        if ((i3 % 2 != 0 ? '#' : ';') == ';') {
            return viewFindViewById;
        }
        int i4 = 92 / 0;
        return viewFindViewById;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m834(Activity activity) {
        boolean z;
        int i = f401 + 53;
        f399 = i % 128;
        if ((i % 2 == 0 ? '0' : '(') != '0') {
            super.ﻐ((Object) activity);
            z = false;
        } else {
            super.ﻐ((Object) activity);
            z = true;
        }
        this.f408 = z;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m829(Activity activity, List<WebView> list) {
        int i = f401 + 69;
        f399 = i % 128;
        int i2 = i % 2;
        ke.ﻐ(activity, WebView.class, e.m871(this.f406), e.m868(this.f406), false, false, null, ((w.e) this.f406).ﾇ, list);
        int i3 = f401 + 31;
        f399 = i3 % 128;
        if ((i3 % 2 == 0 ? '2' : '6') != '2') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m843(Activity activity, String str) {
        if (this.f408) {
            JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
            try {
                jSONObjectJsonObjectInit.put(ik.ᕃ, true);
                int i = f401 + 105;
                f399 = i % 128;
                int i2 = i % 2;
            } catch (JSONException e2) {
                String strIntern = m825("칡饓ᛡ\ueec8\uf1f8黇\ude23躑总蔦\udc61\uebf2䦔旻줧뿦㱶鋌", (ViewConfiguration.getPressedStateDuration() >> 16) + 17).intern();
                StringBuilder sb = new StringBuilder();
                sb.append(m825("\u0cf4\uea0f≳ꤙ㺛荋俊熘酋遛⑶櫆ᒺ㧂䕻\ue02aТ뽾㾁藘䦔旻쟤附䁅萡쎎㑄捝⯉㶲\ueba6", 33 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern());
                sb.append(e2.getLocalizedMessage());
                n.ｋ(strIntern, sb.toString());
            }
            super.ｋ(jSONObjectJsonObjectInit, activity, str);
            return;
        }
        int i3 = f399 + 125;
        f401 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        this.f408 = true;
        super.ﻐ(activity, str);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final ab m844() {
        ac acVar = new ac();
        int i = f399 + 89;
        f401 = i % 128;
        if ((i % 2 != 0 ? (char) 6 : 'X') != 6) {
            return acVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m825(String str, int i) {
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
                        char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + f400)) ^ ((c2 >>> 5) + f398)));
                        cArr3[1] = c3;
                        cArr3[0] = (char) (c2 - (((c3 >>> 5) + f402) ^ ((c3 + i3) ^ ((c3 << 4) + f403))));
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
