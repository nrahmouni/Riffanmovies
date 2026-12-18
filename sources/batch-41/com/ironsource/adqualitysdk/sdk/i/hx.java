package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.protobuf.ByteString;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class hx<T> extends cz implements ck, ht<T> {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f191 = 0;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int[] f192 = {-1756802235, -1064028084, -750845654, -88022561, -986125088, -1378334124, 2030642054, -70982709, 1155652130, -1155944456, 322288988, -1509271477, -776707607, -514941796, -609881498, -1611498786, 870276461, 2009668450};

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f193 = 10;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f194 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Collection f195;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private Object f196;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private ht f197;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Map f198;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private Field f199;

    public hx(Field field, Object obj, ht htVar) {
        this.f199 = field;
        this.f196 = obj;
        this.f197 = htVar;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private boolean m174() {
        int i = f194;
        int i2 = i + 79;
        f191 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i2 % 2 != 0) {
            throw null;
        }
        if ((this.f195 != null ? (char) 6 : 'E') == 6) {
            return true;
        }
        int i3 = i + 41;
        f191 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i3 % 2 != 0 ? (char) 25 : (char) 16) != 25) {
            return false;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m176(T t) {
        int i = f194 + 55;
        f191 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        if ((m175() ? '\t' : ')') != ')') {
            int i3 = f194 + 79;
            f191 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i4 = i3 % 2;
            try {
                this.f199.set(this.f196, t);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private boolean m178() {
        if (!(this.f198 == null)) {
            int i = f194 + 27;
            f191 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i2 = i % 2;
            return true;
        }
        int i3 = f194 + 81;
        f191 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i4 = i3 % 2;
        return false;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private Object m169() {
        int i = f194 + 41;
        int i2 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        f191 = i2;
        int i3 = i % 2;
        Object obj = this.f196;
        int i4 = i2 + 79;
        f194 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i4 % 2 != 0) {
            return obj;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private ht m170() {
        int i = f194 + 57;
        f191 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i % 2 != 0 ? '2' : '_') != '2') {
            return this.f197;
        }
        int i2 = 95 / 0;
        return this.f197;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private Map m171() {
        int i = f191 + 109;
        f194 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i % 2 == 0 ? 'b' : '&') != 'b') {
            return this.f198;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private Collection m172() {
        int i = f191;
        int i2 = i + 105;
        f194 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i3 = i2 % 2;
        Collection collection = this.f195;
        int i4 = i + 99;
        f194 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i5 = i4 % 2;
        return collection;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m173(int i, int i2, int i3, String str, boolean z) {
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
                cArr2[i5] = (char) (cArr2[i5] - f193);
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

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private boolean m175() {
        int i = f194;
        int i2 = i + 53;
        int i3 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        f191 = i3;
        int i4 = i2 % 2;
        if (this.f199 != null) {
            int i5 = i + 59;
            f191 = i5 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i6 = i5 % 2;
            return true;
        }
        int i7 = i3 + 23;
        f194 = i7 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i8 = i7 % 2;
        return false;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m177(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f192.clone();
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

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        if ((m178()) != true) goto L17;
     */
    @Override // com.ironsource.adqualitysdk.sdk.i.ht
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final T mo134() {
        /*
            r4 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.hx.f191
            int r0 = r0 + 105
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.hx.f194 = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 == 0) goto L40
            boolean r0 = r4.m175()
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L17
            r0 = r3
            goto L18
        L17:
            r0 = r2
        L18:
            if (r0 == 0) goto L23
            java.lang.reflect.Field r0 = r4.f199     // Catch: java.lang.Exception -> L32
            java.lang.Object r2 = r4.f196     // Catch: java.lang.Exception -> L32
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Exception -> L32
            return r0
        L23:
            boolean r0 = r4.m174()
            if (r0 != 0) goto L33
            boolean r0 = r4.m178()
            if (r0 == 0) goto L30
            r2 = r3
        L30:
            if (r2 == r3) goto L33
        L32:
            return r1
        L33:
            java.lang.Object r0 = r4.f196
            int r1 = com.ironsource.adqualitysdk.sdk.i.hx.f191
            int r1 = r1 + 67
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.hx.f194 = r2
            int r1 = r1 % 2
            return r0
        L40:
            r4.m175()
            throw r1     // Catch: java.lang.Throwable -> L44
        L44:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hx.mo134():java.lang.Object");
    }

    public hx(Collection collection, Object obj, ht htVar) {
        this.f195 = collection;
        this.f196 = obj;
        this.f197 = htVar;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ht
    /* JADX INFO: renamed from: ﾇ */
    public final Field mo135() {
        int i = f191 + 67;
        int i2 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        f194 = i2;
        if ((i % 2 == 0 ? 'S' : '\'') != '\'') {
            throw null;
        }
        Field field = this.f199;
        int i3 = i2 + 119;
        f191 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i3 % 2 == 0) {
            return field;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final Object m179(String str, List<Object> list, ch chVar) {
        int i = f191 + 13;
        f194 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        byte b = 2;
        int i2 = i % 2;
        switch (str.hashCode()) {
            case -2039060844:
                b = !str.equals(m177(new int[]{-1856470131, 1665334258, -1789766053, 588603745, -1518782159, -1617830766, 1100275572, 1847435675}, ((Process.getThreadPriority(0) + 20) >> 6) + 13).intern()) ? (byte) -1 : (byte) 5;
                break;
            case -1661939189:
                b = !str.equals(m177(new int[]{-848309434, 319469, -1229980542, -973606584, -1146867756, 1511320323}, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 11).intern()) ? (byte) -1 : (byte) 9;
                break;
            case -1249356250:
                b = (str.equals(m177(new int[]{-755406165, -89422357, -742401634, 1965219871}, TextUtils.lastIndexOf("", '0') + 7).intern()) ? (char) 6 : 'F') == 6 ? (byte) 7 : (byte) -1;
                break;
            case 100472786:
                b = (str.equals(m173((ViewConfiguration.getJumpTapTimeout() >> 16) + 2, 6 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 111, "\u000e\u0004\u000b￼￨", true).intern()) ? '\\' : (char) 27) == 27 ? (byte) -1 : (byte) 6;
                break;
            case 429960040:
                b = !str.equals(m173(-MotionEvent.axisFromString(""), Gravity.getAbsoluteGravity(0, 0) + 12, 114 - TextUtils.getCapsMode("", 0, 0), "\u0001\u0006\u0007\u0001\f\ufffb�\u0004\u0004\u0007ￛ\u000b", true).intern()) ? (byte) -1 : (byte) 4;
                break;
            case 700591008:
                if (str.equals(m173((ViewConfiguration.getWindowTouchSlop() >> 8) + 7, View.resolveSize(0, 0) + 9, 114 - Color.red(0), "\f￨\ufff9\n�\u0006\f\uffff�", false).intern())) {
                    int i3 = f191 + 47;
                    f194 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
                    b = (i3 % 2 == 0 ? '\"' : '*') == '*' ? (byte) 8 : (byte) 119;
                } else {
                    b = -1;
                }
                break;
            case 1406685743:
                if (!str.equals(m177(new int[]{111853097, -1302632757, -288024374, 595061977}, TextUtils.lastIndexOf("", '0', 0, 0) + 9).intern())) {
                    b = -1;
                } else {
                    int i4 = f191 + 73;
                    f194 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
                    int i5 = i4 % 2;
                    b = 1;
                }
                break;
            case 1953253188:
                if (!(str.equals(m173(TextUtils.getOffsetBefore("", 0) + 1, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 7, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 110, "\u0000\u0003\u0001\u0010￢\u0005\u0001\b", false).intern()) ? false : true)) {
                    int i6 = f191 + 87;
                    f194 = i6 % ByteString.CONCATENATE_BY_COPY_SIZE;
                    if ((i6 % 2 == 0 ? 'X' : (char) 16) == 16) {
                        b = 3;
                    }
                } else {
                    b = -1;
                }
                break;
            case 1967798203:
                b = !(str.equals(m173((ViewConfiguration.getWindowTouchSlop() >> 8) + 3, TextUtils.indexOf("", "", 0, 0) + 8, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 113, "\r\ufffe\u0000\ufffe\u000e\u0005\ufffa\uffef", true).intern()) ? false : true) ? (byte) 0 : (byte) -1;
                break;
            case 2058833392:
                if (!str.equals(m177(new int[]{-9129617, 487998792, -115228640, -1091819963}, 6 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern())) {
                    b = -1;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return mo134();
            case 1:
                m176(cz.ﾇ(list, 0, Object.class));
                return null;
            case 2:
                return Boolean.valueOf(m175());
            case 3:
                return mo135();
            case 4:
                return Boolean.valueOf(m174());
            case 5:
                return m172();
            case 6:
                return Boolean.valueOf(m178());
            case 7:
                return m171();
            case 8:
                return m170();
            case 9:
                return m169();
            default:
                return null;
        }
    }

    public hx(Map map, Object obj, ht htVar) {
        this.f198 = map;
        this.f196 = obj;
        this.f197 = htVar;
    }
}
