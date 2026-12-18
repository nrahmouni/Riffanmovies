package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ar extends as.AnonymousClass3 {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f218 = 1;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f219;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private final int f224 = (int) TimeUnit.SECONDS.toMillis(120L);

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int[] f222 = {184801126, -1639353577, -274655506, 1648228947, -1057480481, 1068008412, 123411374, -1006540659, -1715508370, -553615642, -2114135597, 8010784, 1319891523, -680565863, 1621223362, 1899910779, 1537152614, -2094689366};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f220 = 80902793371995309L;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f223 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f221 = (char) 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final List<String> m213() {
        List<String> listM302 = m251().m302();
        listM302.addAll(kc.ﻛ(m252(), m206(new int[]{-311205064, -1346332935}, Color.green(0) + 3).intern(), new ArrayList()));
        int i = f219 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
        f218 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
        return listM302;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final List<String> m214() {
        List<String> listM305 = m251().m305();
        listM305.addAll(kc.ﻛ(m252(), m207((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) - 1619279477, (char) (59130 - (ViewConfiguration.getScrollBarSize() >> 8)), "诮篁犯\uf5e6", "娊䀃\u0c53", "䲭瑆沩ğ").intern(), new ArrayList()));
        int i = f218 + 17;
        f219 = i % 128;
        int i2 = i % 2;
        return listM305;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final long m208() {
        JSONObject jSONObjectM252;
        int i;
        int packedPositionChild;
        int i2 = f219 + R$styleable.AppCompatTheme_toolbarStyle;
        f218 = i2 % 128;
        if (i2 % 2 == 0) {
            jSONObjectM252 = m252();
            i = (PointF.length(1.0f, 0.0f) > 1.0f ? 1 : (PointF.length(1.0f, 0.0f) == 1.0f ? 0 : -1));
            packedPositionChild = 38131 / ExpandableListView.getPackedPositionChild(0L);
        } else {
            jSONObjectM252 = m252();
            i = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
            packedPositionChild = 38131 - ExpandableListView.getPackedPositionChild(0L);
        }
        long jOptLong = jSONObjectM252.optLong(m207(i, (char) packedPositionChild, "蚾\ueb8d\uf429貔", "꾎盧", "䲭瑆沩ğ").intern(), 0L);
        int i3 = f219 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
        f218 = i3 % 128;
        int i4 = i3 % 2;
        return jOptLong;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final long m209() {
        int i = f218 + 27;
        f219 = i % 128;
        int i2 = i % 2;
        long jOptLong = m252().optLong(m207(1219151686 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (char) (56056 - View.resolveSizeAndState(0, 0, 0)), "䘠\uaac7\uf848䯚", "곒\uec9bï", "䲭瑆沩ğ").intern(), 0L);
        int i3 = f218 + 3;
        f219 = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 4 : (char) 25) == 25) {
            return jOptLong;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0045, code lost:
    
        if ((r0 == null) != true) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0065, code lost:
    
        if (r0 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x009f, code lost:
    
        return r0.optString(m207((-945719977) - android.widget.ExpandableListView.getPackedPositionChild(0), (char) (6401 - android.graphics.Color.alpha(0)), "壴ꅵǇน", "\ueddd", "䲭瑆沩ğ").intern(), m206(new int[]{-288167223, 1809715455, 749762090, -1856919781, 330684367, -511995380}, android.text.TextUtils.indexOf((java.lang.CharSequence) "", '0', 0, 0) + 10).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a0, code lost:
    
        r0 = m206(new int[]{-288167223, 1809715455, 749762090, -1856919781, 330684367, -511995380}, (-16777207) - android.graphics.Color.rgb(0, 0, 0)).intern();
        r1 = com.ironsource.adqualitysdk.sdk.i.ar.f219 + 75;
        com.ironsource.adqualitysdk.sdk.i.ar.f218 = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00bf, code lost:
    
        if ((r1 % 2) == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00c1, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00c3, code lost:
    
        throw null;
     */
    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m210() {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ar.m210():java.lang.String");
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final long m211() {
        JSONObject jSONObjectM252;
        String strM206;
        int i = f218 + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
        f219 = i % 128;
        if ((i % 2 != 0 ? 'J' : (char) 17) != 'J') {
            jSONObjectM252 = m252();
            strM206 = m206(new int[]{-1968164846, 1771119708}, TextUtils.getOffsetAfter("", 0) + 2);
        } else {
            jSONObjectM252 = m252();
            strM206 = m206(new int[]{-1968164846, 1771119708}, 5 / TextUtils.getOffsetAfter("", 1));
        }
        return jSONObjectM252.optLong(strM206.intern(), 0L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006c, code lost:
    
        if ((r0 != null ? 0 : 19) != 19) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a6, code lost:
    
        return r0.optString(m207((-2020579062) - android.graphics.ImageFormat.getBitsPerPixel(0), (char) ((android.view.ViewConfiguration.getMaximumFlingVelocity() >> 16) + 33912), "\u0b97適碇誄", "찿", "䲭瑆沩ğ").intern(), m206(new int[]{2064642512, -613354505, -92546326, -1347088344}, 6 - android.text.TextUtils.lastIndexOf("", '0')).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a7, code lost:
    
        r0 = m206(new int[]{2064642512, -613354505, -92546326, -1347088344}, android.text.TextUtils.getCapsMode("", 0, 0) + 7).intern();
        r1 = com.ironsource.adqualitysdk.sdk.i.ar.f218 + 89;
        com.ironsource.adqualitysdk.sdk.i.ar.f219 = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00c4, code lost:
    
        if ((r1 % 2) == 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00c8, code lost:
    
        r1 = 49 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c9, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cc, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0043, code lost:
    
        if ((r0 != null ? '\b' : 'b') != '\b') goto L17;
     */
    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m212() {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ar.m212():java.lang.String");
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final int m215() {
        int i = f219 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
        f218 = i % 128;
        int i2 = i % 2;
        int iOptInt = m252().optInt(m206(new int[]{-52602431, 1162499507}, 3 - TextUtils.getTrimmedLength("")).intern(), 9850);
        int i3 = f218 + 29;
        f219 = i3 % 128;
        int i4 = i3 % 2;
        return iOptInt;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final int m216() {
        int i = f219 + 41;
        f218 = i % 128;
        int i2 = i % 2;
        int iOptInt = m252().optInt(m207((ViewConfiguration.getScrollBarSize() >> 8) - 299405563, (char) (3125 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), "Հ❯㗮稌", "쭅倯\udbf1", "䲭瑆沩ğ").intern(), this.f224);
        int i3 = f219 + 65;
        f218 = i3 % 128;
        int i4 = i3 % 2;
        return iOptInt;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final int m217() {
        int i = f219 + 75;
        f218 = i % 128;
        int i2 = i % 2;
        int iOptInt = m252().optInt(m207(2132691028 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (56076 - View.MeasureSpec.makeMeasureSpec(0, 0)), "呖Ṉ౿맛", "뀺촐ᇝ", "䲭瑆沩ğ").intern(), 40);
        int i3 = f219 + 15;
        f218 = i3 % 128;
        if ((i3 % 2 == 0 ? 'S' : 'R') == 'R') {
            return iOptInt;
        }
        throw null;
    }

    public ar(au auVar) {
        m206(new int[]{2064642512, -613354505, -92546326, -1347088344}, ImageFormat.getBitsPerPixel(0) + 8).intern();
        m206(new int[]{-288167223, 1809715455, 749762090, -1856919781, 330684367, -511995380}, 9 - View.combineMeasuredStates(0, 0)).intern();
        m253(auVar);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m206(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f222.clone();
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

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m207(int i, char c, String str, String str2, String str3) {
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
                    cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f220) ^ ((long) f223)) ^ ((long) f221));
                    j.ﻐ = i6 + 1;
                } else {
                    str4 = new String(cArr6);
                }
            }
        }
        return str4;
    }
}
