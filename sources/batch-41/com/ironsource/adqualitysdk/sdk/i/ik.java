package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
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
import com.google.protobuf.ByteString;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ik {

    /* JADX INFO: renamed from: ᔱ, reason: contains not printable characters */
    private static int f233 = 0;

    /* JADX INFO: renamed from: ᔲ, reason: contains not printable characters */
    private static char[] f234 = null;

    /* JADX INFO: renamed from: ᔹ, reason: contains not printable characters */
    private static char[] f235 = null;

    /* JADX INFO: renamed from: ᔺ, reason: contains not printable characters */
    private static char f236 = 0;

    /* JADX INFO: renamed from: ᔽ, reason: contains not printable characters */
    private static int f237 = 1;

    /* JADX INFO: renamed from: ᕂ, reason: contains not printable characters */
    public static String f238;

    /* JADX INFO: renamed from: ᕃ, reason: contains not printable characters */
    public static String f239;

    /* JADX INFO: renamed from: ᕄ, reason: contains not printable characters */
    public static String f240;

    /* JADX INFO: renamed from: ᕆ, reason: contains not printable characters */
    public static String f241;

    /* JADX INFO: renamed from: ᖅ, reason: contains not printable characters */
    public static String f242;

    /* JADX INFO: renamed from: ᖩ, reason: contains not printable characters */
    public static String f243;

    /* JADX INFO: renamed from: ᖫ, reason: contains not printable characters */
    public static String f244;

    /* JADX INFO: renamed from: ᖭ, reason: contains not printable characters */
    public static String f245;

    /* JADX INFO: renamed from: ᖸ, reason: contains not printable characters */
    public static String f246;

    /* JADX INFO: renamed from: ᖺ, reason: contains not printable characters */
    public static String f247;

    /* JADX INFO: renamed from: ᗀ, reason: contains not printable characters */
    public static String f248;

    /* JADX INFO: renamed from: ᘥ, reason: contains not printable characters */
    public static String f249;

    /* JADX INFO: renamed from: ᵆ, reason: contains not printable characters */
    public static String f250;

    /* JADX INFO: renamed from: Ḟ, reason: contains not printable characters */
    public static String f251;

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static String f252;

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static String f253;

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static String f254;

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static String f255;

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static String f256;

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static String f257;

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static String f258;

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static String f259;

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static String f260;

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static String f261;

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static String f262;

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static String f263;

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static String f264;

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static String f265;

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static String f266;

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static String f267;

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static String f268;

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static String f269;

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static String f270;

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static String f271;

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static String f272;

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static String f273;

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static String f274;

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static String f275;

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static String f276;

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    public static String f277;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static String f278;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public static String f279;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public static String f280;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static String f281;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public static String f282;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static String f283;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static String f284;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static String f285;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static String f286;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static String f287;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static String f288;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static String f289;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static String f290;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static String f291;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String f292;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m221() {
        f234 = new char[]{'4', 'l', 'n', 'k', 'k', 'q', 'l', 'f', 'l', 'i', 'j', 151, 298, 297, 302, 'q', 223, 226, 233, 224, 218, 220, '2', 'f', 'o', 'm', 'b', '0', 'b', 'm', 'o', 'n', 'Z', 176, 177, 175, 164, '6', '`', 'c', 'o', 'i', 'g', 'k', 'g', '6', 'g', 'c', 'j', 'r', 'o', 135, 270, 262, 248, 255, 267, 267, '1', 'i', 'r', 's', 'o', 'o', 'n', 'h', 205, 205, 209, 204, 200, 201, '7', 'o', 'i', 'c', 'f', '4', 'f', 'e', 'l', 'q', 146, 289, 285, 285, 130, 262, 256, 258, 266, 256, 248, 251, '8', 'u', '}', 'o', 'g', 'p', 'p', 's', '{', 'y', 'p', '`', 'i', '$', 'D', 'R', 'k', 'b', 'X', 'k', 't', 'l', 'd', '2', 'i', 'q', 't', 'l', '[', 'c', 'k', 'R', 'D', 'V', '=', 131, '{', '{', 137, 135, 136, 130, '|', 'n', '\\', 260, 308, 291, 257, 264, 292, 293, 313, 303, 306, 308, 307, 293, 'j', 214, 212, 204, 204, 189, 191, 205, 129, 260, '`', 198, 187, 187, 206, 192, 185, 198, 198, 177, 186, 202, 198, 206, 152, 297, 299, '4', 'f', 'k', 'p'};
        f236 = (char) 6;
        f235 = new char[]{'i', 'n', 't', 'g', 'a', 'd', 'T', 'y', 'p', 'e', 'H', 's', 'h', 'w', 'v', 'o', 'u', 'r', 'l', 'c', 'P', 'm', 'J', 'U', 'k', 'q', 'A', 'S', 'C', 'b', 'j', 'D', 'x', 'z', '{', '|'};
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m219(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f235;
            char c = f236;
            char[] cArr3 = new char[i];
            if (i % 2 != 0) {
                i--;
                cArr3[i] = (char) (cArr[i] - b);
            }
            if (i > 1) {
                i.ﾒ = 0;
                while (true) {
                    int i2 = i.ﾒ;
                    if (i2 >= i) {
                        break;
                    }
                    i.ﾇ = cArr[i2];
                    i.ﻛ = cArr[i.ﾒ + 1];
                    if (i.ﾇ == i.ﻛ) {
                        cArr3[i.ﾒ] = (char) (i.ﾇ - b);
                        cArr3[i.ﾒ + 1] = (char) (i.ﻛ - b);
                    } else {
                        i.ｋ = i.ﾇ / c;
                        i.ﱟ = i.ﾇ % c;
                        i.ﻐ = i.ﻛ / c;
                        i.ﮐ = i.ﻛ % c;
                        if (i.ﱟ == i.ﮐ) {
                            i.ｋ = ((i.ｋ + c) - 1) % c;
                            i.ﻐ = ((i.ﻐ + c) - 1) % c;
                            int i3 = (i.ｋ * c) + i.ﱟ;
                            int i4 = (i.ﻐ * c) + i.ﮐ;
                            int i5 = i.ﾒ;
                            cArr3[i5] = cArr2[i3];
                            cArr3[i5 + 1] = cArr2[i4];
                        } else if (i.ｋ == i.ﻐ) {
                            i.ﱟ = ((i.ﱟ + c) - 1) % c;
                            i.ﮐ = ((i.ﮐ + c) - 1) % c;
                            int i6 = (i.ｋ * c) + i.ﱟ;
                            int i7 = (i.ﻐ * c) + i.ﮐ;
                            int i8 = i.ﾒ;
                            cArr3[i8] = cArr2[i6];
                            cArr3[i8 + 1] = cArr2[i7];
                        } else {
                            int i9 = (i.ｋ * c) + i.ﮐ;
                            int i10 = (i.ﻐ * c) + i.ﱟ;
                            int i11 = i.ﾒ;
                            cArr3[i11] = cArr2[i9];
                            cArr3[i11 + 1] = cArr2[i10];
                        }
                    }
                    i.ﾒ += 2;
                }
            }
            str2 = new String(cArr3);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m220(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (h.ﾒ) {
            int i = iArr[0];
            int i2 = iArr[1];
            int i3 = iArr[2];
            int i4 = iArr[3];
            char[] cArr = new char[i2];
            System.arraycopy(f234, i, cArr, 0, i2);
            if (bArr != null) {
                char[] cArr2 = new char[i2];
                h.ﾇ = 0;
                char c = 0;
                while (true) {
                    int i5 = h.ﾇ;
                    if (i5 >= i2) {
                        break;
                    }
                    if (bArr[i5] == 1) {
                        cArr2[i5] = (char) (((cArr[i5] << 1) + 1) - c);
                    } else {
                        cArr2[i5] = (char) ((cArr[i5] << 1) - c);
                    }
                    c = cArr2[i5];
                    h.ﾇ = i5 + 1;
                }
                cArr = cArr2;
            }
            if (i4 > 0) {
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr, 0, cArr3, 0, i2);
                int i6 = i2 - i4;
                System.arraycopy(cArr3, 0, cArr, i6, i4);
                System.arraycopy(cArr3, i4, cArr, 0, i6);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                h.ﾇ = 0;
                while (true) {
                    int i7 = h.ﾇ;
                    if (i7 >= i2) {
                        break;
                    }
                    cArr4[i7] = cArr[(i2 - i7) - 1];
                    h.ﾇ = i7 + 1;
                }
                cArr = cArr4;
            }
            if (i3 > 0) {
                h.ﾇ = 0;
                while (true) {
                    int i8 = h.ﾇ;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr[i8] = (char) (cArr[i8] - iArr[2]);
                    h.ﾇ = i8 + 1;
                }
            }
            str2 = new String(cArr);
        }
        return str2;
    }

    static {
        m221();
        f290 = m220(false, new int[]{0, 11, 0, 3}, "\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001").intern();
        f291 = m219((byte) (View.getDefaultSize(0, 0) + 81), "\u0001\u0002\u0003\u0004", TextUtils.lastIndexOf("", '0', 0, 0) + 5).intern();
        f292 = m220(true, new int[]{11, 4, 192, 0}, "\u0000\u0001\u0001\u0000").intern();
        f289 = m219((byte) (View.MeasureSpec.getMode(0) + 33), "\u0005\u0000\u0007\b\t\n", 5 - TextUtils.lastIndexOf("", '0', 0)).intern();
        f288 = m219((byte) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 105), "\u0005\u0000\u0010\n\u0006\u0011", 6 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern();
        f284 = m219((byte) (ExpandableListView.getPackedPositionType(0L) + 94), "\u0005\b", Color.rgb(0, 0, 0) + 16777218).intern();
        f283 = m219((byte) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 27), "\u000e\u000f\u0010\u0011\f\u0017", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 6).intern();
        f286 = m219((byte) (4 - View.getDefaultSize(0, 0)), "\u000f\u000b\u0000\u0001\u000f\u000b\u0014\u0001", TextUtils.getOffsetAfter("", 0) + 8).intern();
        f287 = m219((byte) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), "\u0013\u0019\u0014\u0015\u0005\u0010\u0003\u0016s", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 9).intern();
        f285 = m220(false, new int[]{15, 7, 118, 0}, "\u0001\u0000\u0000\u0000\u0000\u0000\u0000").intern();
        f281 = m219((byte) (48 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), "\u001b\u000f\u0000\u000e\u0011\u0003", Color.green(0) + 6).intern();
        f282 = m219((byte) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 51), "\r\u0003\u0017\n\u0017\u000e\u0015\u001b\u000e\b", 10 - TextUtils.indexOf("", "", 0, 0)).intern();
        f279 = m220(true, new int[]{22, 5, 0, 0}, "\u0000\u0001\u0001\u0000\u0001").intern();
        f280 = m220(false, new int[]{27, 5, 0, 0}, "\u0001\u0001\u0000\u0001\u0001").intern();
        f278 = m220(true, new int[]{32, 5, 66, 0}, "\u0001\u0000\u0001\u0000\u0001").intern();
        f274 = m219((byte) ((-16777145) - Color.rgb(0, 0, 0)), "\u0003\u000b\b\u0005\u001d\u0017³", Color.rgb(0, 0, 0) + 16777223).intern();
        f277 = m220(false, new int[]{37, 8, 0, 4}, "\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001").intern();
        f275 = m219((byte) (Color.alpha(0) + 9), "\u0014\u0013\u0001\u0012\u001d\u0012\f\u0017", View.MeasureSpec.makeMeasureSpec(0, 0) + 8).intern();
        f276 = m220(true, new int[]{45, 6, 0, 2}, "\u0000\u0001\u0000\u0001\u0001\u0000").intern();
        f273 = m219((byte) (ExpandableListView.getPackedPositionGroup(0L) + 24), "\u0014\u0001\f\b\b\t}", 6 - TextUtils.indexOf((CharSequence) "", '0')).intern();
        f270 = m219((byte) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 53), "\u0007\u0015\u0007\b\t\n", 7 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern();
        f272 = m219((byte) ((ViewConfiguration.getLongPressTimeout() >> 16) + 77), "\u0014\u0001\u0011\u0014\f\u0017À", 7 - (ViewConfiguration.getEdgeSlop() >> 16)).intern();
        f271 = m220(false, new int[]{51, 7, 156, 0}, "\u0001\u0001\u0001\u0000\u0001\u0000\u0001").intern();
        f268 = m219((byte) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 24), "\f\u0002\u0004\u0011\f\u0017\u008c", 7 - View.resolveSize(0, 0)).intern();
        f269 = m220(false, new int[]{58, 7, 0, 6}, "\u0001\u0000\u0000\u0001\u0000\u0001\u0000").intern();
        f266 = m220(true, new int[]{65, 7, 94, 0}, "\u0001\u0001\u0000\u0001\u0000\u0000\u0000").intern();
        f264 = m219((byte) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 88), "\u0007\u0015\u0011\f\u0017\u0006", 6 - (Process.myPid() >> 22)).intern();
        f265 = m219((byte) ((Process.myTid() >> 22) + 41), "\u0001\u0000\u0014\u0001\u009f", 5 - Color.blue(0)).intern();
        f267 = m220(true, new int[]{72, 5, 0, 0}, "\u0000\u0000\u0001\u0001\u0001").intern();
        f263 = m220(false, new int[]{77, 5, 0, 0}, "\u0001\u0001\u0001\u0001\u0000").intern();
        f259 = m219((byte) (39 - TextUtils.lastIndexOf("", '0', 0, 0)), "\u0001\u0000\u000f\u000b\u0099", 4 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern();
        f260 = m220(false, new int[]{82, 4, 187, 0}, "\u0000\u0001\u0001\u0001").intern();
        f262 = m219((byte) (124 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), "\u0001\u0000\u0005\u0000ñ", 5 - (ViewConfiguration.getEdgeSlop() >> 16)).intern();
        f261 = m219((byte) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 15), "\u0001\u0000\u0006\t", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 3).intern();
        f258 = m220(true, new int[]{86, 8, 149, 0}, "\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001").intern();
        f256 = m219((byte) (98 - (ViewConfiguration.getFadingEdgeLength() >> 16)), "\u0001\u0000\u0014\u0007\u0002\u0000\u0006\t", 8 - KeyEvent.normalizeMetaState(0)).intern();
        f257 = m219((byte) (KeyEvent.keyCodeFromString("") + 53), "\u0012\u0003\b\u001b\u0003\u001d\r\u0017¨", Color.alpha(0) + 9).intern();
        f253 = m220(false, new int[]{94, 13, 12, 11}, "\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001").intern();
        f255 = m220(false, new int[]{107, 10, 0, 0}, "\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001").intern();
        f254 = m220(true, new int[]{117, 11, 0, 10}, "\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000").intern();
        f250 = m219((byte) (23 - View.MeasureSpec.makeMeasureSpec(0, 0)), "\b\u001c\u0014\u0001\u001d\u0010\n\u0003\u0003\b{", 11 - TextUtils.indexOf("", "")).intern();
        f249 = m219((byte) (TextUtils.lastIndexOf("", '0', 0, 0) + 25), "\b\u001c\u0014\u0001\u001a\u0003\u0005\u0010\u0003\b|", Color.green(0) + 11).intern();
        f252 = m220(false, new int[]{ByteString.CONCATENATE_BY_COPY_SIZE, 11, 24, 9}, "\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001").intern();
        f251 = m220(true, new int[]{139, 13, 192, 5}, null).intern();
        f248 = m219((byte) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 114), "\b\u001c\u0014\u0001\u001c\u0003\u000f\b\u0003\u001d\u0003\u0005\u0003\b", Gravity.getAbsoluteGravity(0, 0) + 14).intern();
        f247 = m220(true, new int[]{152, 8, 98, 2}, "\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001").intern();
        f244 = m219((byte) (19 - ImageFormat.getBitsPerPixel(0)), "\u0011\u001b!\u0006\u0014\u0001\u0016\u0011\u0001\u0000", TextUtils.getOffsetBefore("", 0) + 10).intern();
        f245 = m220(false, new int[]{160, 2, 144, 2}, "\u0000\u0000").intern();
        f243 = m219((byte) (TextUtils.lastIndexOf("", '0') + 120), "\u0006\u0005í", (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 2).intern();
        f246 = m219((byte) (25 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), "\u0005\u0003\u0090", 4 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern();
        f239 = m220(false, new int[]{162, 14, 93, 0}, "\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000").intern();
        f240 = m219((byte) (96 - KeyEvent.getDeadChar(0, 0)), "\u001b\u000f\u0000\u0001\"\u0001\u0003\u0005", '8' - AndroidCharacter.getMirror('0')).intern();
        f238 = m220(false, new int[]{176, 3, 190, 0}, "\u0000\u0001\u0001").intern();
        f241 = m219((byte) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 99), "\u0006\u0014Æ", 3 - (Process.myTid() >> 22)).intern();
        f242 = m220(false, new int[]{179, 4, 0, 0}, "\u0001\u0000\u0001\u0001").intern();
        int i = f233 + 51;
        f237 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
    }
}
