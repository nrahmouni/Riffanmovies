package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class z extends x<View, Activity> {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static int f104 = 1;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static int f105 = 0;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f106 = 147;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private Class f110;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private is f112;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private jn f114;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private View.OnLayoutChangeListener f115;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final Map<WebView, ab> f111 = new WeakHashMap();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private final Map<View, z> f113 = new WeakHashMap();

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private final Map<View, View.OnLayoutChangeListener> f107 = new WeakHashMap();

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private e f109 = new e();

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private final List<View> f108 = new ArrayList();

    public class e {

        /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
        private static int f127 = 0;

        /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
        private static long f128 = 4658657169456397189L;

        /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
        private static int f129 = 1;

        /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
        private static int f130 = 92;

        /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
        private boolean f132;

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private boolean f136;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private boolean f137;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private boolean f138;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private boolean f139;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private boolean f140;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private boolean f141;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private String f142;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private String f143;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private String f144;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private String f145;

        /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
        private List<Integer> f135 = new ArrayList();

        /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
        private List<String> f134 = new ArrayList();

        /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
        private List<String> f131 = new ArrayList();

        /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
        private List<String> f133 = new ArrayList();

        public e() {
        }

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        public static /* synthetic */ boolean m146(e eVar) {
            int i = f127 + 39;
            int i2 = i % 128;
            f129 = i2;
            int i3 = i % 2;
            boolean z = eVar.f136;
            int i4 = i2 + 25;
            f127 = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        public static /* synthetic */ boolean m148(e eVar) {
            int i = f127;
            int i2 = i + 75;
            f129 = i2 % 128;
            char c = i2 % 2 == 0 ? '\\' : 'M';
            boolean z = eVar.f132;
            if (c == '\\') {
                int i3 = 99 / 0;
            }
            int i4 = i + 95;
            f129 = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public static /* synthetic */ List m152(e eVar) {
            int i = f127 + 75;
            int i2 = i % 128;
            f129 = i2;
            int i3 = i % 2;
            List<String> list = eVar.f134;
            int i4 = i2 + 23;
            f127 = i4 % 128;
            if (i4 % 2 == 0) {
                return list;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public static /* synthetic */ String m155(e eVar) {
            int i = f129 + 113;
            f127 = i % 128;
            char c = i % 2 != 0 ? 'L' : 'B';
            String str = eVar.f144;
            if (c != 'L') {
                return str;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public static /* synthetic */ boolean m159(e eVar) {
            int i = f127 + 107;
            int i2 = i % 128;
            f129 = i2;
            int i3 = i % 2;
            boolean z = eVar.f139;
            int i4 = i2 + 99;
            f127 = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public static /* synthetic */ List m163(e eVar) {
            int i = f129;
            int i2 = i + 41;
            f127 = i2 % 128;
            int i3 = i2 % 2;
            List<String> list = eVar.f131;
            int i4 = i + 101;
            f127 = i4 % 128;
            int i5 = i4 % 2;
            return list;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public static /* synthetic */ List m168(e eVar) {
            int i = f127;
            int i2 = i + 79;
            f129 = i2 % 128;
            int i3 = i2 % 2;
            List<Integer> list = eVar.f135;
            int i4 = i + 35;
            f129 = i4 % 128;
            int i5 = i4 % 2;
            return list;
        }

        /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
        public static /* synthetic */ boolean m137(e eVar) {
            int i = f127 + 71;
            f129 = i % 128;
            boolean z = i % 2 != 0;
            boolean z2 = eVar.f141;
            if (z) {
                return z2;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
        public static /* synthetic */ String m138(e eVar) {
            int i = f129 + 7;
            f127 = i % 128;
            boolean z = i % 2 != 0;
            String str = eVar.f143;
            if (!z) {
                return str;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
        public static /* synthetic */ boolean m139(e eVar) {
            int i = f127 + 51;
            int i2 = i % 128;
            f129 = i2;
            int i3 = i % 2;
            boolean z = eVar.f137;
            int i4 = i2 + 71;
            f127 = i4 % 128;
            if ((i4 % 2 != 0 ? 'L' : '6') == '6') {
                return z;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
        public static /* synthetic */ boolean m140(e eVar) {
            int i = f129;
            int i2 = i + 13;
            f127 = i2 % 128;
            int i3 = i2 % 2;
            boolean z = eVar.f140;
            int i4 = i + 41;
            f127 = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }

        /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
        public static /* synthetic */ List m141(e eVar) {
            int i = f127;
            int i2 = i + 19;
            f129 = i2 % 128;
            boolean z = i2 % 2 != 0;
            List<String> list = eVar.f133;
            if (!z) {
                throw null;
            }
            int i3 = i + 29;
            f129 = i3 % 128;
            int i4 = i3 % 2;
            return list;
        }

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        public static /* synthetic */ String m142(e eVar) {
            int i = f129 + 119;
            f127 = i % 128;
            boolean z = i % 2 != 0;
            String str = eVar.f142;
            if (z) {
                int i2 = 82 / 0;
            }
            return str;
        }

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        public static /* synthetic */ String m143(e eVar) {
            int i = f129 + 97;
            int i2 = i % 128;
            f127 = i2;
            boolean z = i % 2 != 0;
            String str = eVar.f145;
            if (z) {
                throw null;
            }
            int i3 = i2 + 15;
            f129 = i3 % 128;
            int i4 = i3 % 2;
            return str;
        }

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        public static /* synthetic */ boolean m144(e eVar) {
            int i = f129;
            int i2 = i + 101;
            f127 = i2 % 128;
            int i3 = i2 % 2;
            boolean z = eVar.f138;
            int i4 = i + 105;
            f127 = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private e m145(boolean z) {
            int i = f127 + 45;
            int i2 = i % 128;
            f129 = i2;
            int i3 = i % 2;
            this.f132 = z;
            int i4 = i2 + 7;
            f127 = i4 % 128;
            if (i4 % 2 == 0) {
                return this;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private e m147(boolean z) {
            int i = f127 + 19;
            f129 = i % 128;
            if ((i % 2 == 0 ? (char) 17 : '#') != 17) {
                this.f137 = z;
            } else {
                this.f137 = z;
                int i2 = 1 / 0;
            }
            return this;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private e m149(String str) {
            int i = f129 + 53;
            int i2 = i % 128;
            f127 = i2;
            int i3 = i % 2;
            this.f145 = str;
            int i4 = i2 + 115;
            f129 = i4 % 128;
            if ((i4 % 2 == 0 ? 'N' : '7') == '7') {
                return this;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private e m154(boolean z) {
            int i = f129 + 35;
            int i2 = i % 128;
            f127 = i2;
            if ((i % 2 != 0 ? 'F' : '>') == 'F') {
                this.f138 = z;
                throw null;
            }
            this.f138 = z;
            int i3 = i2 + 105;
            f129 = i3 % 128;
            int i4 = i3 % 2;
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private e m156(String str) {
            int i = f129;
            int i2 = i + 5;
            f127 = i2 % 128;
            int i3 = i2 % 2;
            this.f143 = str;
            int i4 = i + 125;
            f127 = i4 % 128;
            int i5 = i4 % 2;
            return this;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private e m160(String str) {
            int i = f129 + 107;
            int i2 = i % 128;
            f127 = i2;
            int i3 = i % 2;
            this.f144 = str;
            int i4 = i2 + 23;
            f129 = i4 % 128;
            int i5 = i4 % 2;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private e m164(String str) {
            int i = f129 + 69;
            f127 = i % 128;
            if (!(i % 2 == 0)) {
                this.f142 = str;
                int i2 = 30 / 0;
            } else {
                this.f142 = str;
            }
            return this;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private e m150(boolean z) {
            int i = f127 + 113;
            f129 = i % 128;
            if ((i % 2 == 0 ? (char) 3 : 'N') == 'N') {
                this.f141 = z;
                return this;
            }
            this.f141 = z;
            throw null;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private e m158(boolean z) {
            int i = f127;
            int i2 = i + 105;
            f129 = i2 % 128;
            if ((i2 % 2 == 0 ? 'B' : '&') != 'B') {
                this.f139 = z;
                int i3 = i + 25;
                f129 = i3 % 128;
                if ((i3 % 2 == 0 ? '^' : 'U') != '^') {
                    return this;
                }
                throw null;
            }
            this.f139 = z;
            throw null;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private e m162(boolean z) {
            int i = f129 + 123;
            f127 = i % 128;
            if (!(i % 2 != 0)) {
                this.f140 = z;
            } else {
                this.f140 = z;
                int i2 = 44 / 0;
            }
            return this;
        }

        public e(JSONObject jSONObject) {
            m160(jSONObject.optString(m151("汗氶爵腿쥀若舦㸜讒鍰\udb41\ueb5d뀞굀\ued5d앫ꘊ뼲＿", 1 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern()));
            m149(jSONObject.optString(m151("h\t⡼厝䂽㍛\uee19럡䆽䆒劯ⅿ\udc23羺撲\u0f6d쨱", 1 - View.combineMeasuredStates(0, 0)).intern()));
            m164(jSONObject.optString(m167("\b\u0004\uffff�\u000e\u0004\r￮\t￣", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 194, 10 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), false, 5 - TextUtils.getOffsetAfter("", 0)).intern()));
            m150(jSONObject.optBoolean(m151("ៃា魽\ue08bⰒ츹零\udb7d볡\uf286㸵\udc2b쮎첧ࠌ\uf23a\udd96\uded9ᩕ聞", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1).intern()));
            jSONObject.optBoolean(m151("쑦쐓둯쾙휱\uf20d⨗⁞胕\udd94씃\ue01eᠼ\ue3ad\uf301츇น\uf1c2\ue171뱻籘蟎", 1 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern());
            m156(jSONObject.optString(m151("\u0bfdஈꍙ\ud8ae롂ꛁ\ue59b伤퐞쪥꩜듔\ud7ad", TextUtils.getCapsMode("", 0, 0) + 1).intern()));
            m154(jSONObject.optBoolean(m167("\u0005\u0000\uffdd\u0001\u0012\u0005\u0010�￪\u000f", 240 - AndroidCharacter.getMirror('0'), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 9, true, 1 - View.resolveSize(0, 0)).intern()));
            m166(jSONObject.optBoolean(m167("\u0007\u0007￠\u0011\u0000\t\u000f\u000e\u0001\n\r\ufffe\u0000￮\u0000\t\uffffￜ", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 192, 18 - (ViewConfiguration.getFadingEdgeLength() >> 16), false, View.combineMeasuredStates(0, 0) + 8).intern()));
            m158(jSONObject.optBoolean(m151("㹡㸓뛍촭鵞鷡퀇樷\uef1b\udf27轀迎\ue22c", -ImageFormat.getBitsPerPixel(0)).intern()));
            m162(jSONObject.optBoolean(m167("\n\u000b\t\ufffb￠\ufff7\f\ufff7\t\ufff9\b\uffff\u0006", 198 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 13 - View.MeasureSpec.makeMeasureSpec(0, 0), false, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1).intern(), true));
            m147(jSONObject.optBoolean(m167("\u000e\f￣\ufffa\u000b\r\u0011\uffde\ufffe\f", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 194, Color.rgb(0, 0, 0) + 16777226, true, (ViewConfiguration.getFadingEdgeLength() >> 16) + 1).intern()));
            m145(jSONObject.optBoolean(m167("\f\n\ufffe\ufffb\uffff\f\u0002￮\b\u0003\ufffb\uffe7\b￩\r\u0011\uffff\u0003\ufff0\r\r\uffff�\t", 194 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 24 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), true, 2 - View.MeasureSpec.getMode(0)).intern(), true));
            m157(kc.ﾇ(jSONObject.optJSONArray(m167("�\u0001\u000e\u000b￼￡\u000f", (ViewConfiguration.getTouchSlop() >> 8) + 196, 8 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), true, (ViewConfiguration.getJumpTapTimeout() >> 16) + 3).intern())));
            m153(kc.ﾇ(jSONObject.optJSONArray(m151("梮棏謬\uf0ca담寣蛌䖊⤅\ue2dcꃠ䧏듣\udcf2雬柝ꋛ캊蒢ᖡ킌뢜", 1 - (Process.myPid() >> 22)).intern())));
            m165(kc.ﾇ(jSONObject.optJSONArray(m151("瓫璝\ueb33郟雤伔验憋㷬苾蓺崆ꢤ볰닖猩뺲", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern())));
            m161(kc.ﾇ(jSONObject.optJSONArray(m151("ꉇꈤꑬ\udf85삜칕䰠㟷벩춐튚\udc5e縀\uf38a\ue4a0\uf27b栋", 1 - (ViewConfiguration.getTouchSlop() >> 8)).intern())));
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private e m166(boolean z) {
            int i = f129 + 45;
            f127 = i % 128;
            if ((i % 2 != 0 ? (char) 23 : 'b') != 'b') {
                this.f136 = z;
                int i2 = 14 / 0;
            } else {
                this.f136 = z;
            }
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private e m153(List<String> list) {
            if ((list != null ? '9' : '-') == '9') {
                int i = f129 + 73;
                f127 = i % 128;
                boolean z = i % 2 != 0;
                this.f134 = list;
                if (z) {
                    throw null;
                }
            }
            int i2 = f127 + 1;
            f129 = i2 % 128;
            if (i2 % 2 != 0) {
                return this;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static String m151(String str, int i) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (f.f37) {
                char[] cArrM7 = f.m7(f128, cArr, i);
                f.f36 = 4;
                while (true) {
                    int i2 = f.f36;
                    if (i2 < cArrM7.length) {
                        f.f35 = i2 - 4;
                        int i3 = f.f36;
                        cArrM7[i3] = (char) (((long) (cArrM7[i3] ^ cArrM7[i3 % 4])) ^ (((long) f.f35) * f128));
                        f.f36++;
                    } else {
                        str2 = new String(cArrM7, 4, cArrM7.length - 4);
                    }
                }
            }
            return str2;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private e m161(List<String> list) {
            if (list != null) {
                int i = f127 + 67;
                f129 = i % 128;
                boolean z = i % 2 == 0;
                this.f133 = list;
                if (z) {
                    int i2 = 9 / 0;
                }
            }
            int i3 = f129 + 33;
            f127 = i3 % 128;
            if (i3 % 2 == 0) {
                return this;
            }
            int i4 = 65 / 0;
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private e m157(List<Integer> list) {
            int i = f127;
            int i2 = i + 7;
            f129 = i2 % 128;
            int i3 = i2 % 2;
            if ((list != null ? (char) 22 : '`') == 22) {
                this.f135 = list;
            }
            int i4 = i + 97;
            f129 = i4 % 128;
            if (!(i4 % 2 == 0)) {
                return this;
            }
            int i5 = 89 / 0;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private e m165(List<String> list) {
            int i = f127 + 85;
            int i2 = i % 128;
            f129 = i2;
            if ((i % 2 == 0 ? 'N' : (char) 26) != 26) {
                throw null;
            }
            if ((list != null ? 'K' : '4') != '4') {
                this.f131 = list;
            }
            int i3 = i2 + 105;
            f127 = i3 % 128;
            int i4 = i3 % 2;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static String m167(String str, int i, int i2, boolean z, int i3) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (b.f24) {
                char[] cArr2 = new char[i2];
                b.f25 = 0;
                while (true) {
                    int i4 = b.f25;
                    if (i4 >= i2) {
                        break;
                    }
                    b.f23 = cArr[i4];
                    cArr2[b.f25] = (char) (b.f23 + i);
                    int i5 = b.f25;
                    cArr2[i5] = (char) (cArr2[i5] - f130);
                    b.f25 = i5 + 1;
                }
                if (i3 > 0) {
                    b.f26 = i3;
                    char[] cArr3 = new char[i2];
                    System.arraycopy(cArr2, 0, cArr3, 0, i2);
                    int i6 = b.f26;
                    System.arraycopy(cArr3, 0, cArr2, i2 - i6, i6);
                    int i7 = b.f26;
                    System.arraycopy(cArr3, i7, cArr2, 0, i2 - i7);
                }
                if (z) {
                    char[] cArr4 = new char[i2];
                    b.f25 = 0;
                    while (true) {
                        int i8 = b.f25;
                        if (i8 >= i2) {
                            break;
                        }
                        cArr4[i8] = cArr2[(i2 - i8) - 1];
                        b.f25 = i8 + 1;
                    }
                    cArr2 = cArr4;
                }
                str2 = new String(cArr2);
            }
            return str2;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ e m111(z zVar) {
        int i = f105 + 47;
        f104 = i % 128;
        boolean z = i % 2 != 0;
        e eVar = zVar.f109;
        if (z) {
            return eVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static /* synthetic */ Class m115(z zVar) {
        int i = f104 + 43;
        f105 = i % 128;
        boolean z = i % 2 != 0;
        Class cls = zVar.f110;
        if (z) {
            int i2 = 6 / 0;
        }
        return cls;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ View.OnLayoutChangeListener m120(z zVar) {
        int i = f105;
        int i2 = i + 99;
        f104 = i2 % 128;
        int i3 = i2 % 2;
        View.OnLayoutChangeListener onLayoutChangeListener = zVar.f115;
        int i4 = i + 67;
        f104 = i4 % 128;
        int i5 = i4 % 2;
        return onLayoutChangeListener;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static /* synthetic */ List m126(z zVar) {
        int i = f105;
        int i2 = i + 91;
        f104 = i2 % 128;
        boolean z = i2 % 2 != 0;
        List<View> list = zVar.f108;
        if (!z) {
            throw null;
        }
        int i3 = i + 59;
        f104 = i3 % 128;
        if ((i3 % 2 == 0 ? (char) 24 : ':') == ':') {
            return list;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ String m129(Object obj) {
        int i = f105 + 5;
        f104 = i % 128;
        int i2 = i % 2;
        String strM125 = m125();
        int i3 = f105 + 41;
        f104 = i3 % 128;
        int i4 = i3 % 2;
        return strM125;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m116(List<View> list) {
        int i = f105 + 19;
        int i2 = i % 128;
        f104 = i2;
        int i3 = i % 2;
        int i4 = i2 + 81;
        f105 = i4 % 128;
        int i5 = i4 % 2;
        int i6 = 0;
        while (true) {
            if (i6 >= list.size()) {
                break;
            }
            int i7 = f105 + 89;
            f104 = i7 % 128;
            if (i7 % 2 == 0) {
                m113(list.get(i6), this.f109);
                i6 += 78;
            } else {
                m113(list.get(i6), this.f109);
                i6++;
            }
        }
        int i8 = f104 + 125;
        f105 = i8 % 128;
        if ((i8 % 2 != 0 ? ';' : '2') == '2') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ Map m117(z zVar) {
        int i = f104;
        int i2 = i + 103;
        f105 = i2 % 128;
        int i3 = i2 % 2;
        Map<View, View.OnLayoutChangeListener> map = zVar.f107;
        int i4 = i + 59;
        f105 = i4 % 128;
        if ((i4 % 2 != 0 ? '%' : (char) 27) == 27) {
            return map;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m125() {
        int i = f104 + 27;
        f105 = i % 128;
        if ((i % 2 != 0 ? (char) 7 : 'W') != 7) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m128(JSONObject jSONObject, is isVar) {
        this.f109 = new e(jSONObject);
        this.f112 = isVar;
        int i = f105 + 95;
        f104 = i % 128;
        if (i % 2 != 0) {
            return;
        }
        int i2 = 28 / 0;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m131(final View view) {
        Activity activity;
        try {
            if ((this.f110 == null ? (char) 24 : (char) 14) != 14) {
                this.f110 = Class.forName(e.m155(this.f109));
            }
            final Activity activity2 = ji.ｋ().ﾒ();
            if (activity2 == null) {
                return;
            }
            if ((!e.m152(this.f109).isEmpty()) && (activity = ke.ﾒ(view)) != null) {
                int i = f104 + 33;
                f105 = i % 128;
                if (i % 2 != 0) {
                    e.m152(this.f109).contains(activity.getClass().getName());
                    throw null;
                }
                if (e.m152(this.f109).contains(activity.getClass().getName())) {
                    return;
                }
            }
            s.m57(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.z.2
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final void m132() {
                    z.m126(z.this).clear();
                    z.m118(activity2, view, z.m115(z.this), e.m159(z.m111(z.this)), e.m168(z.m111(z.this)), e.m163(z.m111(z.this)), z.m126(z.this));
                    if (ke.ﾇ(view, z.m115(z.this), null, e.m168(z.m111(z.this)), e.m163(z.m111(z.this)))) {
                        z.m126(z.this).add(view);
                    }
                    final ArrayList arrayList = new ArrayList(z.m126(z.this));
                    if (e.m148(z.m111(z.this))) {
                        s.m55(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.z.2.3
                            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                            public final void m133() {
                                z.m119(z.this, arrayList);
                            }
                        });
                    } else {
                        z.m119(z.this, arrayList);
                    }
                }
            });
            int i2 = f104 + 87;
            f105 = i2 % 128;
            int i3 = i2 % 2;
        } catch (Throwable th) {
            String strIntern = m123("\u0002\u000f\ufff3\u0006\u0002\u0014\uffde\u0001\u0010￥\ufffe\u000b\u0001\t", AndroidCharacter.getMirror('0') + 198, 14 - KeyEvent.normalizeMetaState(0), false, 2 - Color.blue(0)).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m123("\uffc1\b\u0006\u0015\u0015\n\u000f\b\uffc1\u0004\r\u0002\u0014\u0014\uffc1￦\u0013\u0013\u0010\u0013", 242 - Color.alpha(0), Gravity.getAbsoluteGravity(0, 0) + 20, false, 16 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern());
            sb.append(e.m155(this.f109));
            sb.append(m123("￼￼\t", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 183, 3 - (ViewConfiguration.getDoubleTapTimeout() >> 16), false, KeyEvent.keyCodeFromString("") + 1).intern());
            sb.append(th.getLocalizedMessage());
            n.m34(strIntern, sb.toString());
        }
    }

    public z(JSONObject jSONObject, is isVar) {
        m128(jSONObject, isVar);
        m112();
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m118(Activity activity, View view, Class cls, boolean z, List list, List list2, List list3) {
        int i = f104 + 45;
        f105 = i % 128;
        int i2 = i % 2;
        m124(activity, view, cls, z, list, list2, list3);
        int i3 = f105 + 35;
        f104 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return;
        }
        int i4 = 55 / 0;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0022 */
    /* JADX WARN: Code duplicated, block: B:19:0x0028 */
    /* JADX WARN: Code duplicated, block: B:20:0x002a */
    /* JADX WARN: Code duplicated, block: B:22:0x002d */
    /* JADX WARN: Code duplicated, block: B:24:0x003b */
    /* JADX WARN: Code duplicated, block: B:25:0x003d */
    /* JADX WARN: Code duplicated, block: B:27:0x0040 */
    /* JADX WARN: Code duplicated, block: B:30:0x0056 */
    /* JADX WARN: Code duplicated, block: B:37:0x0082 */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean m127(View view, List<String> list) {
        boolean z;
        int i;
        char c;
        Iterator<String> it;
        String strM122;
        int i2 = f104 + 1;
        f105 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 34 / 0;
            if (list != null) {
                if (list.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    i = f105 + 55;
                    f104 = i % 128;
                    if (i % 2 == 0) {
                        c = 27;
                    } else {
                        c = 1;
                    }
                    if (c != 27) {
                        String name = view.getClass().getPackage().getName();
                        it = list.iterator();
                        while (it.hasNext()) {
                            int i4 = f104 + 29;
                            f105 = i4 % 128;
                            int i5 = i4 % 2;
                            strM122 = m122(it.next());
                            if (TextUtils.isEmpty(strM122) && name.startsWith(strM122)) {
                                int i6 = f104 + 91;
                                f105 = i6 % 128;
                                int i7 = i6 % 2;
                                return true;
                            }
                        }
                        return false;
                    }
                    view.getClass().getPackage().getName();
                    list.iterator();
                    throw null;
                }
            }
        } else {
            if (list != null) {
                if (list.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i = f105 + 55;
                    f104 = i % 128;
                    if (i % 2 == 0) {
                        c = 27;
                    } else {
                        c = 1;
                    }
                    if (c != 27) {
                        String name2 = view.getClass().getPackage().getName();
                        it = list.iterator();
                        while (it.hasNext()) {
                            int i8 = f104 + 29;
                            f105 = i8 % 128;
                            int i9 = i8 % 2;
                            strM122 = m122(it.next());
                            if (TextUtils.isEmpty(strM122)) {
                            }
                        }
                        return false;
                    }
                    view.getClass().getPackage().getName();
                    list.iterator();
                    throw null;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m112() {
        this.f115 = new View.OnLayoutChangeListener() { // from class: com.ironsource.adqualitysdk.sdk.i.z.3

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static long f122 = -6175835902017714688L;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static int f123 = 1;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static int f124;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static String m134(String str, int i) {
                String str2;
                Object charArray = str;
                if (str != null) {
                    charArray = str.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (g.f39) {
                    g.f40 = i;
                    char[] cArr2 = new char[cArr.length];
                    g.f38 = 0;
                    while (true) {
                        int i2 = g.f38;
                        if (i2 < cArr.length) {
                            cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.f40 * i2))) ^ f122);
                            g.f38++;
                        } else {
                            str2 = new String(cArr2);
                        }
                    }
                }
                return str2;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int i9 = f123 + 53;
                f124 = i9 % 128;
                try {
                    if (i9 % 2 != 0) {
                        z.this.m131(view);
                        throw null;
                    }
                    z.this.m131(view);
                    int i10 = f124 + 117;
                    f123 = i10 % 128;
                    if (!(i10 % 2 == 0)) {
                        return;
                    }
                    int i11 = 40 / 0;
                } catch (Throwable th) {
                    kb.ﾇ(m134("䙖斴ǟⷠ줵\uf535酝뵃墉ҫ\u20c6찓\ue839鑋", 9182 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern(), m134("䙅ࠡ\udad4겖缾솿鎛戫㒸蚄䥐ᯝ\ued85뱎\u0ee5킨ꍄ痀잾陈堒⪨﵇", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 20051).intern(), th, false);
                }
            }
        };
        this.f114 = new jn() { // from class: com.ironsource.adqualitysdk.sdk.i.z.5
            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final void m135(View view) {
                view.removeOnLayoutChangeListener(z.m120(z.this));
                z.m117(z.this).remove(view);
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final void m136(View view) {
                view.addOnLayoutChangeListener(z.m120(z.this));
                z.m117(z.this).put(view, z.m120(z.this));
            }
        };
        jj.ﻛ().ﻛ(this.f114);
        int i = f104 + 101;
        f105 = i % 128;
        if (i % 2 != 0) {
            int i2 = 89 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static /* synthetic */ void m119(z zVar, List list) {
        int i = f104 + 99;
        f105 = i % 128;
        char c = i % 2 != 0 ? (char) 19 : (char) 7;
        zVar.m116((List<View>) list);
        if (c == 7) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m130() {
        ﾇ((p) null);
        jj.ﻛ().ﾇ(this.f114);
        HashSet hashSet = new HashSet(this.f107.keySet());
        this.f107.clear();
        Iterator it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                return;
            }
            int i = f105 + 33;
            f104 = i % 128;
            int i2 = i % 2;
            ((View) it.next()).removeOnLayoutChangeListener(this.f115);
            int i3 = f105 + 29;
            f104 = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m113(View view, e eVar) {
        List listAsList;
        if ((m114(view) ? (char) 29 : '\b') != 29) {
            return;
        }
        if ((e.m144(eVar) ? '[' : (char) 25) != 25) {
            int i = f104 + 117;
            f105 = i % 128;
            int i2 = i % 2;
            if (this.f113.get(view) == null) {
                this.f113.put(view, this);
                ｋ(IronSourceVideoBridge.jsonObjectInit(), view, null);
                return;
            } else {
                if (e.m146(eVar)) {
                    ｋ(IronSourceVideoBridge.jsonObjectInit(), view, null);
                    int i3 = f104 + 95;
                    f105 = i3 % 128;
                    int i4 = i3 % 2;
                    return;
                }
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        ke.ﻛ(view, WebView.class, false, e.m159(eVar), e.m168(eVar), e.m163(eVar), arrayList);
        if (view instanceof WebView) {
            int i5 = f104 + 43;
            f105 = i5 % 128;
            int i6 = i5 % 2;
            arrayList.add((WebView) view);
            int i7 = f105 + 9;
            f104 = i7 % 128;
            int i8 = i7 % 2;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                return;
            }
            WebView webView = (WebView) it.next();
            if (this.f113.get(webView) == null && webView.getClass().getName().startsWith(e.m143(eVar))) {
                ac acVar = new ac();
                this.f111.put(webView, acVar);
                String strM142 = e.m142(eVar);
                if (TextUtils.isEmpty(e.m138(eVar))) {
                    int i9 = f104 + 121;
                    f105 = i9 % 128;
                    int i10 = i9 % 2;
                    listAsList = null;
                } else {
                    listAsList = Arrays.asList(e.m138(eVar).split(m123("\u0000", Drawable.resolveOpacity(0, 0) + 191, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1, true, -(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern()));
                }
                acVar.ｋ(strM142, listAsList, e.m140(eVar), e.m137(eVar), e.m139(eVar));
                acVar.ﾇ(m121());
                acVar.ｋ(webView);
                acVar.ﾇ(Integer.toHexString(webView.hashCode()));
                this.f113.put(webView, this);
            }
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static <E extends View> void m124(Activity activity, View view, Class<E> cls, boolean z, List<Integer> list, List<String> list2, List<E> list3) {
        int i = f105 + 93;
        int i2 = i % 128;
        f104 = i2;
        if (!(i % 2 != 0)) {
            throw null;
        }
        if ((view != null ? 'B' : '#') != 'B') {
            ke.ﾒ(activity, cls, z, list, list2, list3);
            int i3 = f104 + 7;
            f105 = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        int i5 = i2 + 71;
        f105 = i5 % 128;
        int i6 = i5 % 2;
        ke.ﻛ(view, cls, false, z, list, list2, list3);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private p<WebView, Activity> m121() {
        bb.e eVar = new bb.e() { // from class: com.ironsource.adqualitysdk.sdk.i.z.1
            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ｋ */
            public final /* bridge */ /* synthetic */ void mo14(JSONObject jSONObject, Object obj, Object obj2) {
                z.this.ｋ(jSONObject, (WebView) obj, (Activity) obj2);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ﾇ */
            public final /* bridge */ /* synthetic */ void mo18(JSONObject jSONObject, Object obj, Object obj2) {
                z.this.ﾇ(jSONObject, (WebView) obj, (Activity) obj2);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ﾒ */
            public final /* bridge */ /* synthetic */ void mo22(JSONObject jSONObject, Object obj, Object obj2) {
                z.this.ﾒ(jSONObject, (WebView) obj, (Activity) obj2);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ﻐ */
            public final /* bridge */ /* synthetic */ void mo9(JSONObject jSONObject, Object obj, Object obj2) {
                z.this.ﻐ(jSONObject, (WebView) obj, (Activity) obj2);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ﻛ */
            public final /* bridge */ /* synthetic */ void mo12(JSONObject jSONObject, Object obj, Object obj2) {
                z.this.ﻛ(jSONObject, (WebView) obj, (Activity) obj2);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ｋ */
            public final /* bridge */ /* synthetic */ void mo15(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                z.this.ｋ(jSONObject, (WebView) obj, obj2, (Activity) obj3);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ﾇ */
            public final /* bridge */ /* synthetic */ void mo19(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                z.this.ﾇ(jSONObject, (WebView) obj, obj2, (Activity) obj3);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ﾒ */
            public final /* bridge */ /* synthetic */ void mo23(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                z.this.ﾒ(jSONObject, (WebView) obj, obj2, (Activity) obj3);
            }
        };
        int i = f105 + 21;
        f104 = i % 128;
        int i2 = i % 2;
        return eVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m122(String str) {
        int i = f104 + 107;
        f105 = i % 128;
        int i2 = i % 2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int i3 = f105 + 91;
        f104 = i3 % 128;
        int i4 = i3 % 2;
        List listAsList = Arrays.asList(str.split(m123("\u0011\u000f￢", 223 - (Process.myPid() >> 22), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 3, false, 1 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern()));
        if (!(listAsList.size() <= 3)) {
            return TextUtils.join(m123("\u0000", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 193, 1 - View.MeasureSpec.makeMeasureSpec(0, 0), true, ExpandableListView.getPackedPositionGroup(0L) + 1).intern(), listAsList.subList(0, 3));
        }
        int i5 = f104 + 117;
        f105 = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m123(String str, int i, int i2, boolean z, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (b.f24) {
            char[] cArr2 = new char[i2];
            b.f25 = 0;
            while (true) {
                int i4 = b.f25;
                if (i4 >= i2) {
                    break;
                }
                b.f23 = cArr[i4];
                cArr2[b.f25] = (char) (b.f23 + i);
                int i5 = b.f25;
                cArr2[i5] = (char) (cArr2[i5] - f106);
                b.f25 = i5 + 1;
            }
            if (i3 > 0) {
                b.f26 = i3;
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr2, 0, cArr3, 0, i2);
                int i6 = b.f26;
                System.arraycopy(cArr3, 0, cArr2, i2 - i6, i6);
                int i7 = b.f26;
                System.arraycopy(cArr3, i7, cArr2, 0, i2 - i7);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                b.f25 = 0;
                while (true) {
                    int i8 = b.f25;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr4[i8] = cArr2[(i2 - i8) - 1];
                    b.f25 = i8 + 1;
                }
                cArr2 = cArr4;
            }
            str2 = new String(cArr2);
        }
        return str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0022, code lost:
    
        if ((r5.f112 == null ? '8' : 22) != 22) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
    
        r0 = r0 + 63;
        com.ironsource.adqualitysdk.sdk.i.z.f104 = r0 % 128;
        r0 = r0 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (m127(r6, com.ironsource.adqualitysdk.sdk.i.z.e.m141(r5.f109)) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
    
        if (r5.f112.ﾇ(r6) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0041, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0043, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0044, code lost:
    
        if (r6 == true) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0047, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0048, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
    
        if (r5.f112 == null) goto L15;
     */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m114(android.view.View r6) {
        /*
            r5 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.z.f105
            int r1 = r0 + 3
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.z.f104 = r2
            int r1 = r1 % 2
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L18
            com.ironsource.adqualitysdk.sdk.i.is r1 = r5.f112
            r4 = 14
            int r4 = r4 / r2
            if (r1 != 0) goto L2d
            goto L24
        L16:
            r6 = move-exception
            throw r6
        L18:
            com.ironsource.adqualitysdk.sdk.i.is r1 = r5.f112
            r4 = 22
            if (r1 != 0) goto L21
            r1 = 56
            goto L22
        L21:
            r1 = r4
        L22:
            if (r1 == r4) goto L2d
        L24:
            int r0 = r0 + 63
            int r6 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.z.f104 = r6
            int r0 = r0 % 2
            return r3
        L2d:
            com.ironsource.adqualitysdk.sdk.i.z$e r0 = r5.f109
            java.util.List r0 = com.ironsource.adqualitysdk.sdk.i.z.e.m141(r0)
            boolean r0 = m127(r6, r0)
            if (r0 == 0) goto L48
            com.ironsource.adqualitysdk.sdk.i.is r0 = r5.f112
            boolean r6 = r0.ﾇ(r6)
            if (r6 == 0) goto L43
            r6 = r3
            goto L44
        L43:
            r6 = r2
        L44:
            if (r6 == r3) goto L47
            goto L48
        L47:
            return r3
        L48:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.z.m114(android.view.View):boolean");
    }
}
