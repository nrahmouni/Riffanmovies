package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import com.inmobi.commons.core.configs.RootConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executors;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class ju {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f185 = 1;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f186 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f187 = -1197894392;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f188 = 38;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f189 = -1116802513;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static byte[] f190 = {-21, -17, 25, -13, 48, -23, -25, 17, -25, 0, -56, 1, -49, 84, -66, 65, -8, 17, 89, 89, -86, -66, -19, 21, 85, -87, 89, 83, -66, 82, 65, -65, -23, 2, -81, 81, -84, -127, 35, -33, -33, -38, -39, -53, -63, 56, -54, 34, 33, -5, 54, -37, 37, -50, 6, -44, -34, 5, -4, -7, -11, 9, -3, -34, 22, -3, 3, -22, 38, -14, -8, 17, -9, -5, -16, -3, -1, 18, 10, -15, -16, 13, 11, -7, 8, -9, 14, -18, -1, 14, 33, -44, 56, 45, 32, -17, 19, -31, -24, 23, 69, -81, -17, 19, -29, 18, -31, 17, 25, -24, 23, 82, -72, 21, -21, 22, 59, 110, -99, 109, 39, -54, 98, -111, 97, 105, -104, 103, 34, -33, -97, 99, -109, 117, -102, -107, 105, 37, -56, 101, -101, 102, 75, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static short[] f191;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m210(it itVar) {
        int i = f186 + 77;
        f185 = i % 128;
        try {
            if (!(i % 2 != 0)) {
                Executors.newSingleThreadExecutor().execute(itVar);
                throw null;
            }
            Executors.newSingleThreadExecutor().execute(itVar);
            int i2 = f186 + 59;
            f185 = i2 % 128;
            int i3 = i2 % 2;
        } catch (Throwable th) {
            kb.m280(m214((byte) (Color.alpha(0) - 20), (short) Color.red(0), TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0', 0) - 23, TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0', 0) + 1197894393, 1116802578 - View.MeasureSpec.getSize(0)).intern(), m214((byte) ((-85) - ImageFormat.getBitsPerPixel(0)), (short) (ViewConfiguration.getKeyRepeatDelay() >> 16), (-13) - TextUtils.lastIndexOf(RootConfig.DEFAULT_URL, '0', 0, 0), 1197894405 - TextUtils.getCapsMode(RootConfig.DEFAULT_URL, 0, 0), 1116802581 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern(), th, false);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static long m213() {
        int i = f186 + 59;
        f185 = i % 128;
        int i2 = i % 2;
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        int i3 = f185 + 111;
        f186 = i3 % 128;
        int i4 = i3 % 2;
        return timeInMillis;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static long m212() {
        int i = f186 + 93;
        f185 = i % 128;
        int i2 = i % 2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i3 = f186 + 95;
        f185 = i3 % 128;
        int i4 = i3 % 2;
        return jElapsedRealtime;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x024f */
    /* JADX WARN: Code duplicated, block: B:29:0x0252 */
    /* JADX WARN: Code duplicated, block: B:31:0x0255 */
    /* JADX WARN: Code duplicated, block: B:32:0x0256 */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static String m215(String str, String str2, String str3, String str4) {
        String string;
        int i;
        boolean z;
        Throwable th;
        CipherInputStream cipherInputStream;
        StringBuilder sb = new StringBuilder();
        boolean z2 = false;
        try {
            try {
                byte[] bArrDecode = Base64.decode(str.getBytes(), 0);
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrDecode, 16, bArrDecode.length);
                try {
                    byte[] bArrM211 = m211(str3);
                    byte[] bArrM212 = m211(str4);
                    Cipher cipher = Cipher.getInstance(m214((byte) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) - 38), (short) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), TextUtils.getTrimmedLength(RootConfig.DEFAULT_URL) - 18, TextUtils.lastIndexOf(RootConfig.DEFAULT_URL, '0') + 1197894431, Color.rgb(0, 0, 0) + 1133579794).intern());
                    cipher.init(2, SecretKeyFactory.getInstance(m214((byte) ((ViewConfiguration.getDoubleTapTimeout() >> 16) - 4), (short) KeyEvent.getDeadChar(0, 0), TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0') - 3, TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0', 0, 0) + 1197894450, 1116802593 - Color.green(0)).intern(), m214((byte) (32 - View.MeasureSpec.getSize(0)), (short) TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL), (-36) - (ViewConfiguration.getTouchSlop() >> 8), 1197894481 - TextUtils.lastIndexOf(RootConfig.DEFAULT_URL, '0', 0, 0), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1116802578).intern()).generateSecret(new PBEKeySpec(str2.toCharArray(), bArrM212, 1, 256)), new IvParameterSpec(bArrM211, 0, cipher.getBlockSize()));
                    cipherInputStream = new CipherInputStream(new ByteArrayInputStream(bArrCopyOfRange), cipher);
                    try {
                        m214((byte) ((-16777249) - Color.rgb(0, 0, 0)), (short) (ViewConfiguration.getPressedStateDuration() >> 16), (-33) - (ViewConfiguration.getDoubleTapTimeout() >> 16), Color.rgb(0, 0, 0) + 1214671699, (KeyEvent.getMaxKeyCode() >> 16) + 1116802598).intern();
                        byte[] bArr = new byte[8192];
                        for (int i2 = cipherInputStream.read(bArr); i2 >= 0; i2 = cipherInputStream.read(bArr)) {
                            sb.append(new String(bArr, 0, i2, m214((byte) ((-33) - TextUtils.getTrimmedLength(RootConfig.DEFAULT_URL)), (short) (ViewConfiguration.getMaximumFlingVelocity() >> 16), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) - 32, TextUtils.lastIndexOf(RootConfig.DEFAULT_URL, '0') + 1197894484, 1116802597 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern()));
                        }
                        cipherInputStream.close();
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            kb.m280(m214((byte) ((-21) - ExpandableListView.getPackedPositionChild(0L)), (short) View.getDefaultSize(0, 0), (-23) - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), TextUtils.lastIndexOf(RootConfig.DEFAULT_URL, '0') + 1197894393, 1116802579 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern(), m214((byte) (22 - Drawable.resolveOpacity(0, 0)), (short) KeyEvent.getDeadChar(0, 0), View.getDefaultSize(0, 0) - 15, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 1197894487, TextUtils.getTrimmedLength(RootConfig.DEFAULT_URL) + 1116802582).intern(), th, false);
                            if (cipherInputStream != null) {
                                cipherInputStream.close();
                                int i3 = f185 + 109;
                                f186 = i3 % 128;
                                int i4 = i3 % 2;
                            }
                            string = sb.toString();
                            i = f186 + 115;
                            f185 = i % 128;
                            if (i % 2 == 0) {
                                z = true;
                                z2 = true;
                            } else {
                                z = true;
                            }
                            if (z2 != z) {
                                return string;
                            }
                            throw null;
                        } catch (Throwable th3) {
                            if (cipherInputStream != null) {
                                try {
                                    cipherInputStream.close();
                                } catch (Throwable unused) {
                                }
                            }
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    cipherInputStream = null;
                }
            } catch (Throwable th5) {
                kb.m280(m214((byte) (ImageFormat.getBitsPerPixel(0) - 19), (short) ((-1) - TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0')), (ViewConfiguration.getScrollDefaultDelay() >> 16) - 24, 1197894392 - KeyEvent.keyCodeFromString(RootConfig.DEFAULT_URL), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 1116802578).intern(), m214((byte) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + IronSourceConstants.REWARDED_VIDEO_FETCH_AVAILABILITY_FALSE), (short) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), (-11) - (ViewConfiguration.getTouchSlop() >> 8), TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0', 0, 0) + 1197894510, (TypedValue.complexToFloat(0) > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (TypedValue.complexToFloat(0) == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)) + 1116802582).intern(), th5, false);
            }
        } catch (Throwable unused2) {
        }
        string = sb.toString();
        i = f186 + 115;
        f185 = i % 128;
        if (i % 2 == 0) {
            z = true;
            z2 = true;
        } else {
            z = true;
        }
        if (z2 != z) {
            return string;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static List m216(List list, List list2) {
        HashSet hashSet = new HashSet(list);
        if (!(list2 == null)) {
            int i = f185 + 77;
            f186 = i % 128;
            int i2 = i % 2;
            hashSet.addAll(list2);
            int i3 = f185 + 35;
            f186 = i3 % 128;
            int i4 = i3 % 2;
        }
        return new ArrayList(hashSet);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static byte[] m211(String str) {
        int i = f186 + 67;
        f185 = i % 128;
        int i2 = i % 2;
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                return bArr;
            }
            int i4 = f186 + 77;
            f185 = i4 % 128;
            int i5 = i4 % 2;
            bArr[i3 / 2] = (byte) ((Character.digit(str.charAt(i3), 16) << 4) + Character.digit(str.charAt(i3 + 1), 16));
            i3 += 2;
            int i6 = f186 + 15;
            f185 = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m214(byte b, short s, int i, int i2, int i3) {
        String string;
        synchronized (k.ﮐ) {
            StringBuilder sb = new StringBuilder();
            int i4 = f188;
            int i5 = i + i4;
            boolean z = i5 == -1;
            if (z) {
                byte[] bArr = f190;
                if (bArr != null) {
                    i5 = (byte) (bArr[f187 + i2] + i4);
                } else {
                    i5 = (short) (f191[f187 + i2] + i4);
                }
            }
            if (i5 > 0) {
                k.ｋ = ((i2 + i5) - 2) + f187 + (z ? 1 : 0);
                k.ﻐ = b;
                char c = (char) (i3 + f189);
                k.ﾇ = c;
                sb.append(c);
                k.ﻛ = k.ﾇ;
                k.ﾒ = 1;
                while (k.ﾒ < i5) {
                    byte[] bArr2 = f190;
                    if (bArr2 != null) {
                        int i6 = k.ｋ;
                        k.ｋ = i6 - 1;
                        k.ﾇ = (char) (k.ﻛ + (((byte) (bArr2[i6] + s)) ^ k.ﻐ));
                    } else {
                        short[] sArr = f191;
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
