package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class bg extends cz implements ck {

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static int f180 = 1;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static int f181 = 0;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f182 = 20;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static short[] f184 = null;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f185 = 1685001878;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f187 = 1237197900;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Map<String, b> f188;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f189;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f190;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String f191;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static byte[] f183 = {70, -65, 79, -72, -76, -74, 82, -66, -88, 94, -71, 78, -106, 107, -74, 75, -102, -121, 112, 106, -109, 99, -108, -104, -102, 126, -110, -124, 114, -107, 98, -70, 70, -97, -123, -105, 112, -84, 74, -118, 123, -2, -8, 11, 0, -14, 8, 22, 24, -21, -22, 22, -23, 18, -21, -70, 69, -20, -24, -89, 85, 28, -18, 29, -26, 17, -92, 15, -6, -31, 28, 17, 93, 87, -69, 125, 124, 120, -118, 56, 55, -56, -57, -120, 98, -53, -49, -128, 2, -75, -7, 30, -77, 77, -80, -99, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static long f186 = 6197488243105965917L;

    public interface b {
        /* JADX INFO: renamed from: ﾒ */
        Object mo105(List<Object> list, ch chVar);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static /* synthetic */ String m161(bg bgVar) {
        int i = f181 + 5;
        int i2 = i % 128;
        f180 = i2;
        int i3 = i % 2;
        String str = bgVar.f191;
        int i4 = i2 + 81;
        f181 = i4 % 128;
        if ((i4 % 2 != 0 ? 'L' : '\b') == '\b') {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static /* synthetic */ Class m162(bg bgVar, String str) {
        int i = f181 + 27;
        f180 = i % 128;
        if (i % 2 == 0) {
        }
        return bgVar.m160(str, false);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Class m168(String str) {
        try {
            if ((!Prode.ﻐ() ? '`' : 'U') != 'U') {
                int i = f180 + 55;
                f181 = i % 128;
                int i2 = i % 2;
                return m160(str, false);
            }
            Class clsMo103 = mo103(str);
            int i3 = f180 + 15;
            f181 = i3 % 128;
            int i4 = i3 % 2;
            return clsMo103;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public abstract Map<String, b> mo102();

    /* JADX INFO: renamed from: ｋ */
    public abstract Class mo103(String str);

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Class m173(String str) {
        int i = f181 + 47;
        f180 = i % 128;
        int i2 = i % 2;
        Class clsM160 = m160(str, true);
        int i3 = f180 + 35;
        f181 = i3 % 128;
        int i4 = i3 % 2;
        return clsM160;
    }

    /* JADX INFO: renamed from: ﾒ */
    public abstract String mo104();

    /* JADX INFO: renamed from: Ꮭ, reason: contains not printable characters */
    public static /* synthetic */ Object m159(List list, Class cls) {
        int i = f180 + 71;
        f181 = i % 128;
        if (i % 2 != 0) {
        }
        Object obj = cz.ﾇ(list, 0, cls);
        int i2 = f180 + 23;
        f181 = i2 % 128;
        if (!(i2 % 2 != 0)) {
            return obj;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m164(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.ﾒ) {
            char[] cArr2 = f.ﾒ(f186, cArr, i);
            f.ﾇ = 4;
            while (true) {
                int i2 = f.ﾇ;
                if (i2 < cArr2.length) {
                    f.ﻛ = i2 - 4;
                    int i3 = f.ﾇ;
                    cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f186));
                    f.ﾇ++;
                } else {
                    str2 = new String(cArr2, 4, cArr2.length - 4);
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﱟ */
    public boolean mo155() {
        int i = f180;
        int i2 = i + 105;
        f181 = i2 % 128;
        int i3 = i2 % 2;
        int i4 = i + 29;
        f181 = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final boolean m165() {
        if (!(this.f191 == null)) {
            int i = f180 + 17;
            f181 = i % 128;
            int i2 = i % 2;
            return true;
        }
        int i3 = f181 + 65;
        f180 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return false;
        }
        int i4 = 23 / 0;
        return false;
    }

    /* JADX INFO: renamed from: ﻏ */
    public boolean mo156() {
        int i = f181 + 7;
        f180 = i % 128;
        return (i % 2 == 0 ? '&' : ' ') == '&';
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final synchronized String m166() {
        if ((!TextUtils.isEmpty(this.f190) ? '6' : ')') == '6') {
            int i = f181 + 33;
            f180 = i % 128;
            int i2 = i % 2;
            if ((this.f190.equals(m163((byte) (1 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), (short) TextUtils.indexOf("", "", 0), (-13) - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (-1237197859) - KeyEvent.getDeadChar(0, 0), (-1685001809) - Drawable.resolveOpacity(0, 0)).intern()) ? '!' : '_') != '!') {
            }
        }
        this.f190 = mo104();
        int i3 = f180 + 33;
        f181 = i3 % 128;
        int i4 = i3 % 2;
        return this.f190;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public String mo172() {
        int i = f180 + 21;
        int i2 = i % 128;
        f181 = i2;
        if (i % 2 != 0) {
            throw null;
        }
        String str = this.f191;
        if (!(str != null)) {
            return m166();
        }
        int i3 = i2 + 121;
        f180 = i3 % 128;
        if (i3 % 2 != 0) {
            return str;
        }
        int i4 = 22 / 0;
        return str;
    }

    public bg(String str) {
        this.f189 = str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m170() {
        Map<String, b> mapMo102 = mo102();
        this.f188 = mapMo102;
        mapMo102.put(m163((byte) ((-70) - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), (short) TextUtils.getTrimmedLength(""), (ViewConfiguration.getWindowTouchSlop() >> 8) - 3, View.getDefaultSize(0, 0) - 1237197900, Drawable.resolveOpacity(0, 0) - 1685001763).intern(), new b() { // from class: com.ironsource.adqualitysdk.sdk.i.bg.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                bg.this.m167((String) bg.m159(list, String.class));
                return bg.m161(bg.this);
            }
        });
        this.f188.put(m163((byte) ((-106) - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), (short) View.getDefaultSize(0, 0), -(ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (-1237197884) - View.MeasureSpec.getSize(0), (ViewConfiguration.getScrollBarFadeDuration() >> 16) - 1685001773).intern(), new b() { // from class: com.ironsource.adqualitysdk.sdk.i.bg.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return Boolean.valueOf(bg.this.m165());
            }
        });
        this.f188.put(m163((byte) ((-123) - Color.green(0)), (short) View.combineMeasuredStates(0, 0), (-13) - ImageFormat.getBitsPerPixel(0), (-1237197866) - TextUtils.indexOf("", ""), Color.red(0) - 1685001775).intern(), new b() { // from class: com.ironsource.adqualitysdk.sdk.i.bg.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.b
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo105(List<Object> list, ch chVar) {
                return bg.m162(bg.this, (String) list.get(0));
            }
        });
        int i = f181 + 69;
        f180 = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m169(hg hgVar, ch chVar, String str, Object... objArr) {
        try {
            ArrayList arrayList = new ArrayList(Arrays.asList(objArr));
            arrayList.add(0, hgVar);
            chVar.ﾇ(str, arrayList);
            int i = f180 + 49;
            f181 = i % 128;
            if ((i % 2 != 0 ? (char) 27 : '>') != 27) {
                return;
            }
            int i2 = 56 / 0;
        } catch (Throwable th) {
            String str2 = this.f189;
            StringBuilder sb = new StringBuilder();
            sb.append(m163((byte) (TextUtils.getTrimmedLength("") - 80), (short) Gravity.getAbsoluteGravity(0, 0), (-11) - Color.red(0), (-1237197812) - TextUtils.indexOf("", ""), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1685001810).intern());
            sb.append(this);
            cq.ﻐ(str2, sb.toString(), th);
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m167(String str) {
        int i = f181 + 67;
        int i2 = i % 128;
        f180 = i2;
        int i3 = i % 2;
        this.f191 = str;
        int i4 = i2 + 33;
        f181 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final Object m171(String str, List<Object> list, ch chVar) {
        int i = f180 + 19;
        f181 = i % 128;
        int i2 = i % 2;
        b bVar = this.f188.get(str);
        try {
            if ((bVar != null ? 'E' : '5') != 'E') {
                String str2 = this.f189;
                StringBuilder sb = new StringBuilder();
                sb.append(m164("妉姌紏\ud8c2䙖\uda20阊뀮쒏㧾㒉향挄鼩儕盝膼˘ﾳ蠅ⰷ恃᰼ⷘ䪻쟋뤜你\ue954╮⟘\ue0f6េ袦䐃", 1 - (ViewConfiguration.getTouchSlop() >> 8)).intern());
                sb.append(str);
                sb.append(m163((byte) (TextUtils.indexOf("", "") - 23), (short) KeyEvent.getDeadChar(0, 0), (-16777213) - Color.rgb(0, 0, 0), (-1237197854) - Process.getGidForName(""), View.MeasureSpec.makeMeasureSpec(0, 0) - 1685001839).intern());
                cq.ﻐ(str2, sb.toString(), null);
                int i3 = f180 + 79;
                f181 = i3 % 128;
                int i4 = i3 % 2;
                return null;
            }
            int i5 = f180 + 77;
            f181 = i5 % 128;
            int i6 = i5 % 2;
            return bVar.mo105(list, chVar);
        } catch (Exception e) {
            String str3 = this.f189;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m164("妉姌紏\ud8c2䙖\uda20阊뀮쒏㧾㒉향挄鼩儕盝膼˘ﾳ蠅ⰷ恃᰼ⷘ䪻쟋뤜你\ue954╮⟘\ue0f6េ袦䐃", 1 - TextUtils.indexOf("", "", 0, 0)).intern());
            sb2.append(str);
            sb2.append(m164("竒竵䣁䦥¶", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern());
            cq.ﻐ(str3, sb2.toString(), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x01c1 */
    /* JADX WARN: Code duplicated, block: B:67:0x01c3 */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Class m160(String str, boolean z) {
        byte b2;
        try {
            if (str.contains(m164("쀔쀺䅚쵡喿", (Process.myTid() >> 22) + 1).intern())) {
                Class cls = jz.ｋ(str, z);
                int i = f180 + 103;
                f181 = i % 128;
                if (i % 2 == 0) {
                    return cls;
                }
                try {
                    throw null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            switch (str.hashCode()) {
                case -1325958191:
                    if (str.equals(m164("ཁ༥ڍ\uea95좪ꆿꑚ㻟鉙䈹", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern())) {
                        b2 = 2;
                    } else {
                        b2 = -1;
                    }
                    break;
                case 104431:
                    if (!str.equals(m164("ໜີ鯿焽ꏃ㳌㿳", -Process.getGidForName("")).intern())) {
                        b2 = -1;
                    } else {
                        b2 = 0;
                    }
                    break;
                case 3029738:
                    if (!str.equals(m163((byte) (28 - View.MeasureSpec.getSize(0)), (short) (ViewConfiguration.getEdgeSlop() >> 16), TextUtils.getTrimmedLength("") - 16, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) - 1237197830, TextUtils.lastIndexOf("", '0', 0) - 1685001779).intern())) {
                        b2 = -1;
                    } else {
                        b2 = 4;
                    }
                    break;
                case 3039496:
                    if (!str.equals(m163((byte) ((-84) - TextUtils.indexOf("", "")), (short) (ViewConfiguration.getPressedStateDuration() >> 16), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + (-16), (-1237197828) - ExpandableListView.getPackedPositionGroup(0L), (-1685001780) - KeyEvent.keyCodeFromString("")).intern())) {
                        b2 = -1;
                    } else {
                        int i2 = f180 + 75;
                        f181 = i2 % 128;
                        b2 = i2 % 2 == 0 ? (byte) 6 : (byte) 86;
                    }
                    break;
                case 3052374:
                    if (!str.equals(m164("\ueeeb\uee88跁訡컏⫴쓺㢪", ((Process.getThreadPriority(0) + 20) >> 6) + 1).intern())) {
                        b2 = -1;
                    } else {
                        b2 = 5;
                    }
                    break;
                case 3327612:
                    if ((str.equals(m164("㴀㵬㾓艱\ue0e1颡첥ᚑ", KeyEvent.keyCodeFromString("") + 1).intern()) ? 'W' : '4') == 'W') {
                        b2 = 1;
                    } else {
                        b2 = -1;
                    }
                    break;
                case 3625364:
                    if ((str.equals(m164("嵉崿桗\uf666胮콥뢵皝", -(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern()) ? 'Q' : '&') == 'Q') {
                        b2 = 7;
                    } else {
                        b2 = -1;
                    }
                    break;
                case 97526364:
                    if (!str.equals(m164("\uf54b\uf52dŒ䣯儺ꙣغꝌ桋", TextUtils.getCapsMode("", 0, 0) + 1).intern())) {
                        b2 = -1;
                    } else {
                        int i3 = f180 + 25;
                        f181 = i3 % 128;
                        if ((i3 % 2 != 0 ? ' ' : 'I') == 'I') {
                            b2 = 3;
                        } else {
                            b2 = 2;
                        }
                    }
                    break;
                case 109413500:
                    if (!str.equals(m163((byte) (TextUtils.getOffsetBefore("", 0) + 127), (short) TextUtils.getTrimmedLength(""), (-15) - Color.alpha(0), Drawable.resolveOpacity(0, 0) - 1237197825, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1685001764).intern())) {
                        b2 = -1;
                    } else {
                        b2 = 8;
                    }
                    break;
                default:
                    b2 = -1;
                    break;
            }
            switch (b2) {
                case 0:
                    return Integer.TYPE;
                case 1:
                    return Long.TYPE;
                case 2:
                    return Double.TYPE;
                case 3:
                    return Float.TYPE;
                case 4:
                    Class cls2 = Boolean.TYPE;
                    int i4 = f180 + 93;
                    f181 = i4 % 128;
                    if (i4 % 2 == 0) {
                        return cls2;
                    }
                    try {
                        throw null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                case 5:
                    return Character.TYPE;
                case 6:
                    return Byte.TYPE;
                case 7:
                    Class cls3 = Void.TYPE;
                    int i5 = f180 + 77;
                    f181 = i5 % 128;
                    int i6 = i5 % 2;
                    return cls3;
                case 8:
                    return Short.TYPE;
                default:
                    return mo103(str);
            }
        } catch (Throwable th3) {
            if (z) {
                String str2 = this.f189;
                StringBuilder sb = new StringBuilder();
                sb.append(m164("價傺暮ꗈ冓솟\ueb13ꟷ췾≟", (ViewConfiguration.getScrollBarSize() >> 8) + 1).intern());
                sb.append(str);
                sb.append(m163((byte) (ExpandableListView.getPackedPositionChild(0L) - 49), (short) TextUtils.indexOf("", ""), (-10) - Drawable.resolveOpacity(0, 0), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) - 1237197821, (ViewConfiguration.getMaximumFlingVelocity() >> 16) - 1685001846).intern());
                cq.ﻐ(str2, sb.toString(), th3);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m163(byte b2, short s, int i, int i2, int i3) {
        String string;
        synchronized (k.ﮐ) {
            StringBuilder sb = new StringBuilder();
            int i4 = f182;
            int i5 = i + i4;
            boolean z = i5 == -1;
            if (z) {
                byte[] bArr = f183;
                if (bArr != null) {
                    i5 = (byte) (bArr[f187 + i2] + i4);
                } else {
                    i5 = (short) (f184[f187 + i2] + i4);
                }
            }
            if (i5 > 0) {
                k.ｋ = ((i2 + i5) - 2) + f187 + (z ? 1 : 0);
                k.ﻐ = b2;
                char c = (char) (i3 + f185);
                k.ﾇ = c;
                sb.append(c);
                k.ﻛ = k.ﾇ;
                k.ﾒ = 1;
                while (k.ﾒ < i5) {
                    byte[] bArr2 = f183;
                    if (bArr2 != null) {
                        int i6 = k.ｋ;
                        k.ｋ = i6 - 1;
                        k.ﾇ = (char) (k.ﻛ + (((byte) (bArr2[i6] + s)) ^ k.ﻐ));
                    } else {
                        short[] sArr = f184;
                        int i7 = k.ｋ;
                        k.ｋ = i7 - 1;
                        k.ﾇ = (char) (k.ﻛ + (((short) (sArr[i7] + s)) ^ k.ﻐ));
                    }
                    sb.append(k.ﾇ);
                    k.ﻛ = k.ﾇ;
                    k.ﾒ++;
                }
            }
            string = sb.toString();
        }
        return string;
    }
}
