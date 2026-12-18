package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class aw {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f292 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f293 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f295 = 2477149463289313586L;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private List<String> f296;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f297;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private b f298;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f294 = {22938, 32546, 4484, 14137, 23744, 25186, 35605, 2695, 11300, 18377, 31088, 36867, 'b', 9925, 19756, 29583, 39671, 'C', 9935, 19758, 29582, 39653, 49475, 59316, 3599, 13682, 23524, 33321, 43155, 53217, 63042, 7340, 17157, 27203, 37071, 46894, 56710, 1257, 11079};

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static long f291 = -5725047594273200480L;

    public enum b {
        f307,
        f305,
        f309,
        f308;


        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static int f300 = 0;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private static int f301 = 0;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static long f302 = 0;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static int f303 = 1;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static char f304;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public static void m325() {
            f302 = 0L;
            f300 = 0;
            f304 = (char) 34238;
        }

        public static b valueOf(String str) {
            int i = f301 + 37;
            f303 = i % 128;
            if ((i % 2 == 0 ? '\"' : ':') != '\"') {
                return (b) Enum.valueOf(b.class, str);
            }
            Enum.valueOf(b.class, str);
            throw null;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static b[] valuesCustom() {
            b[] bVarArr;
            int i = f301 + 87;
            f303 = i % 128;
            if (!(i % 2 != 0)) {
                bVarArr = (b[]) values().clone();
                int i2 = 71 / 0;
            } else {
                bVarArr = (b[]) values().clone();
            }
            int i3 = f303 + 27;
            f301 = i3 % 128;
            if ((i3 % 2 == 0 ? ',' : 'W') == ',') {
                return bVarArr;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static String m324(int i, char c, String str, String str2, String str3) {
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
                        cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f302) ^ ((long) f300)) ^ ((long) f304));
                        j.ﻐ = i6 + 1;
                    } else {
                        str4 = new String(cArr6);
                    }
                }
            }
            return str4;
        }

        static {
            m325();
            int i = f301 + R$styleable.AppCompatTheme_tooltipFrameBackground;
            f303 = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static List<String> m318(String str) {
        ArrayList arrayList = new ArrayList();
        if ((!TextUtils.isEmpty(str) ? '*' : (char) 6) != '*') {
            return arrayList;
        }
        int i = f292 + 61;
        f293 = i % 128;
        int i2 = i % 2;
        List<String> listAsList = Arrays.asList(str.split(m317("뤞", (ViewConfiguration.getEdgeSlop() >> 16) + 35671).intern()));
        int i3 = f293 + 51;
        f292 = i3 % 128;
        int i4 = i3 % 2;
        return listAsList;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static b m319(String str) {
        int i = f293 + 19;
        f292 = i % 128;
        int i2 = i % 2;
        byte b2 = -1;
        int iHashCode = str.hashCode();
        if (iHashCode == 92611485) {
            if (str.equals(m320(5 - (ViewConfiguration.getFadingEdgeLength() >> 16), 8 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) (2791 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)))).intern())) {
                int i3 = f293 + 47;
                f292 = i3 % 128;
                int i4 = i3 % 2;
                b2 = 1;
            }
        } else if (iHashCode == 93621297) {
            if ((str.equals(m320((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 4, 12 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) (KeyEvent.getMaxKeyCode() >> 16)).intern()) ? (char) 29 : 'S') == 29) {
                int i5 = f293 + 91;
                f292 = i5 % 128;
                b2 = i5 % 2 != 0 ? (byte) 4 : (byte) 2;
            }
        } else if (iHashCode == 96946943) {
            if (!(!str.equals(m320(Color.argb(0, 0, 0, 0) + 5, 2 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (View.getDefaultSize(0, 0) + 4577)).intern()))) {
                int i6 = f293 + 57;
                f292 = i6 % 128;
                int i7 = i6 % 2;
                b2 = 0;
            }
        }
        if (b2 != 0) {
            if (b2 != 1) {
                return b2 != 2 ? b.f307 : b.f309;
            }
            return b.f305;
        }
        b bVar = b.f308;
        int i8 = f293 + 67;
        f292 = i8 % 128;
        int i9 = i8 % 2;
        return bVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final boolean m323(String str) {
        try {
            int i = AnonymousClass2.f299[this.f298.ordinal()];
            if (i == 1) {
                int i2 = f292 + 97;
                f293 = i2 % 128;
                if (i2 % 2 != 0) {
                    return true;
                }
                int i3 = 24 / 0;
                return true;
            }
            if (i == 2) {
                return this.f296.contains(str);
            }
            if (i != 3) {
                if (i != 4) {
                }
                int i4 = f292 + 65;
                f293 = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!(this.f296.size() <= 0)) {
                if (kd.ﾇ(str, this.f296.get(0)) >= 0) {
                    return false;
                }
                int i6 = f292 + 7;
                f293 = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
            if (this.f296.size() > 0) {
                int i8 = f293 + 9;
                f292 = i8 % 128;
                int i9 = i8 % 2;
                if (kd.ﾇ(str, this.f296.get(0)) < 0) {
                    return false;
                }
                int i10 = f292 + 49;
                int i11 = i10 % 128;
                f293 = i11;
                int i12 = i10 % 2;
                int i13 = i11 + 11;
                f292 = i13 % 128;
                if (i13 % 2 == 0) {
                    return true;
                }
                throw null;
            }
            int i14 = f292 + 65;
            f293 = i14 % 128;
            int i15 = i14 % 2;
            return false;
        } catch (Exception e) {
            kb.ﾇ(m320(22 - (Process.myPid() >> 22), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 17, (char) View.MeasureSpec.makeMeasureSpec(0, 0)).intern(), m317("륷遡\ueb02숾᷄璷依ꚻ\uf01a쭨∐紶哋꿳蚘톙⭋ɰ崁됣迊\ue6e2", 10529 - (ViewConfiguration.getEdgeSlop() >> 16)).intern(), e, false);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.aw$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public static final /* synthetic */ int[] f299;

        static {
            int[] iArr = new int[b.valuesCustom().length];
            f299 = iArr;
            try {
                iArr[b.f307.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f299[b.f308.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f299[b.f309.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f299[b.f305.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String m322() {
        int i = f293 + 3;
        int i2 = i % 128;
        f292 = i2;
        int i3 = i % 2;
        String str = this.f297;
        int i4 = i2 + 97;
        f293 = i4 % 128;
        if (!(i4 % 2 == 0)) {
            return str;
        }
        throw null;
    }

    public aw(JSONObject jSONObject) {
        this.f298 = m319(jSONObject.optString(m317("륆\ud9f0破魦", (ViewConfiguration.getWindowTouchSlop() >> 8) + 24763).intern()));
        this.f296 = m318(jSONObject.optString(m320((ViewConfiguration.getWindowTouchSlop() >> 8) + 2, ExpandableListView.getPackedPositionType(0L), (char) ((ViewConfiguration.getTapTimeout() >> 16) + 23020)).intern()));
        this.f297 = m321(jSONObject.optString(m317("륀ᓶ\ue211놢࿙\udd79", Color.green(0) + 44449).intern()));
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m321(String str) {
        boolean z;
        boolean z2 = true;
        if (!TextUtils.isEmpty(str)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i = f292 + 67;
            f293 = i % 128;
            int i2 = i % 2;
            if (!str.equals(m317("륜媂绔ሑ", 58308 - TextUtils.lastIndexOf("", '0', 0, 0)).intern())) {
                return str;
            }
        }
        int i3 = f292 + 53;
        f293 = i3 % 128;
        if (i3 % 2 == 0) {
            z2 = false;
        }
        if (z2) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m317(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.ﾇ) {
            g.ﾒ = i;
            char[] cArr2 = new char[cArr.length];
            g.ｋ = 0;
            while (true) {
                int i2 = g.ｋ;
                if (i2 < cArr.length) {
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f295);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m320(int i, int i2, char c) {
        String str;
        synchronized (a.ﻛ) {
            char[] cArr = new char[i];
            a.ｋ = 0;
            while (true) {
                int i3 = a.ｋ;
                if (i3 < i) {
                    cArr[i3] = (char) ((((long) f294[i2 + i3]) ^ (((long) i3) * f291)) ^ ((long) c));
                    a.ｋ = i3 + 1;
                } else {
                    str = new String(cArr);
                }
            }
        }
        return str;
    }
}
