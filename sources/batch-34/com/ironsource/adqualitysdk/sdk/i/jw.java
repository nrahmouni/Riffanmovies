package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import com.inmobi.commons.core.configs.RootConfig;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class jw {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f196 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f198 = 6;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f199 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f195 = {'p', 'n', 'v', 'c', 'C', 'o', 'u', 'l', 'd', '\'', 't', ' ', 'a', 'e', 'r', 's', 'i', 'f', 'j', '.', ':', 'm', 'q', 'y', 'k', 'S', 'T', 'b', 'E', 'x', 'w', 'z', '{', '|', '}', '~'};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f197 = {'Q', 185, 209, 195, 197, 207, 203, 208, 133, '|', '2', 129, 134, '2', 129, 'x', 128, '{', '2', 'v', '[', 'w', '~', 'v', 128, 135, 't', '2', 'v', 'v', 's', '2', 134, '9', 128, 'v', '~', 135, 129, 'U', 128, 129, '7', 'p', '7', 'o', 'm', 'o', 'p', 'k', 'q', 'Q', 'R', 't', 'q', 'u', 'o', 's', '|', 'y', 't', 'M', 'K', 'm', 'k', 'I', 'S', 'V', 'S', 'r', 'q', 'y', '{', 'b', ':', '6', '_', 'y', 'y', '{', 't', 'K', '0', 'W', 'w', 'z', 'w', 'N', 'P', 'z', 'S', 'K', 'r', 'p', 'p', 'P', 'T', 172, '.', 133, 172, 166, 127, 133, 167, 162, 160, 163, 163, 163, 130, '~', 162, 160, 162, 163, 158, 164, 132, 134, 168, 162, 127, 134, 137, 134, 165, 164, 172, 174, 149, 'e', 196, 224, 265, 272, 270, 270, 244, 203, 190, '!', 'Y', 'r', 'p', 'h', 'i', 'J', 'M', 'J', '@', 'b', 'd', 'B', '@', 'h', 'p', 'H', 'G', 'g', 'g', 'i', 'B', 'D', 'k', 'j', 'j', 'G', 'J', 'q', 'G', 'E', 'n', 'q', 'n', 'N', '\'', 'B', 'k', 'r', 'p', 'p', 'V', '-', 159, 315, 307, 304, 310, 278, 274, 307, 302, 303, 304, 308, 306, 299, 291, 297, 315, 307, 304, 294, 262, 277, 304, 308, 306, 299, 307, 276, 270, 272, '0'};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static boolean m221(Context context, String str) {
        int i = f199 + 101;
        f196 = i % 128;
        int i2 = i % 2;
        if ((context.checkCallingOrSelfPermission(str) == 0 ? (char) 26 : (char) 6) == 6) {
            return false;
        }
        int i3 = f196 + 121;
        f199 = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static String m224(Context context) {
        int i = f196 + 117;
        f199 = i % 128;
        try {
            String str = (!(i % 2 != 0) ? context.getPackageManager().getPackageInfo(context.getPackageName(), 1) : context.getPackageManager().getPackageInfo(context.getPackageName(), 0)).versionName;
            int i2 = f196 + 27;
            f199 = i2 % 128;
            int i3 = i2 % 2;
            return str;
        } catch (PackageManager.NameNotFoundException e) {
            String strIntern = m222(false, new int[]{0, 8, 97, 0}, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001").intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m222(true, new int[]{98, 33, 60, 0}, "\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000").intern());
            sb.append((String) context);
            sb.append(m222(false, new int[]{131, 10, 158, 9}, "\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000").intern());
            sb.append(e.getLocalizedMessage());
            n.ﱡ(strIntern, sb.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m220(Context context, JSONObject jSONObject) {
        int i = f196 + 97;
        f199 = i % 128;
        int i2 = i % 2;
        String strIntern = m222(false, new int[]{0, 8, 97, 0}, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001").intern();
        String packageName = context.getPackageName();
        try {
            jSONObject.put(m223((byte) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 90), "\u0001\u0002", 2 - View.resolveSizeAndState(0, 0, 0)).intern(), packageName);
        } catch (JSONException e) {
            n.ﻛ(strIntern, m222(true, new int[]{8, 34, 18, 32}, null).intern(), e);
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            jSONObject.put(m222(false, new int[]{42, 2, 12, 0}, "\u0001\u0001").intern(), packageManager.getInstallerPackageName(packageName));
        } catch (JSONException e2) {
            StringBuilder sb = new StringBuilder();
            sb.append(m222(true, new int[]{44, 52, 9, 30}, "\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000").intern());
            sb.append(e2.getLocalizedMessage());
            n.ﱡ(strIntern, sb.toString());
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
            jSONObject.put(m223((byte) (Drawable.resolveOpacity(0, 0) + 8), "\u0003\u0004", 1 - ((byte) KeyEvent.getModifierMetaStateMask())).intern(), Integer.toString(packageInfo.versionCode));
            jSONObject.put(m222(true, new int[]{96, 2, 58, 0}, "\u0000\u0000").intern(), packageInfo.versionName);
        } catch (PackageManager.NameNotFoundException e3) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m222(true, new int[]{98, 33, 60, 0}, "\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000").intern());
            sb2.append(packageName);
            sb2.append(m222(false, new int[]{131, 10, 158, 9}, "\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000").intern());
            sb2.append(e3.getLocalizedMessage());
            n.ﱡ(strIntern, sb2.toString());
        } catch (JSONException e4) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(m223((byte) (51 - TextUtils.lastIndexOf(RootConfig.DEFAULT_URL, '0', 0)), "\u0005\u0000\u0007\b\u0007\u0002\n\u000b\u0006\u0011\u0098\u0098\u0006\u0011¤¤\b\u0005\u000e\u000f\u0010\u0011\u0000\u0002\n\u0011\u0005\r\u000b\u0011\u000b\u0004\u0006\u0017\u0011\u0003\u0007\u0019\u0007\u0011¦¦\u0002\u0011\u0017\b", TextUtils.getTrimmedLength(RootConfig.DEFAULT_URL) + 46).intern());
            sb3.append(e4.getLocalizedMessage());
            n.ﱡ(strIntern, sb3.toString());
        }
        try {
            jSONObject.put(m223((byte) (74 - (Process.myTid() >> 22)), "\u0007\u0002", (ViewConfiguration.getFadingEdgeLength() >> 16) + 2).intern(), packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString());
            int i3 = f196 + 57;
            f199 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 68 / 0;
            }
        } catch (PackageManager.NameNotFoundException e5) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(m222(true, new int[]{98, 33, 60, 0}, "\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000").intern());
            sb4.append(packageName);
            sb4.append(m222(false, new int[]{131, 10, 158, 9}, "\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000").intern());
            sb4.append(e5.getLocalizedMessage());
            n.ﱡ(strIntern, sb4.toString());
        } catch (JSONException e6) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(m222(false, new int[]{141, 43, 0, 0}, "\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000").intern());
            sb5.append(e6.getLocalizedMessage());
            n.ﱡ(strIntern, sb5.toString());
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m222(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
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
            System.arraycopy(f197, i, cArr, 0, i2);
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
                    int i9 = h.ﾇ;
                    if (i9 >= i2) {
                        break;
                    }
                    cArr[i9] = (char) (cArr[i9] - iArr[2]);
                    h.ﾇ = i9 + 1;
                }
            }
            str2 = new String(cArr);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m223(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f195;
            char c = f198;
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
                            int i9 = i.ﾒ;
                            cArr3[i9] = cArr2[i6];
                            cArr3[i9 + 1] = cArr2[i7];
                        } else {
                            int i10 = (i.ｋ * c) + i.ﮐ;
                            int i11 = (i.ﻐ * c) + i.ﱟ;
                            int i12 = i.ﾒ;
                            cArr3[i12] = cArr2[i10];
                            cArr3[i12 + 1] = cArr2[i11];
                        }
                    }
                    i.ﾒ += 2;
                }
            }
            str2 = new String(cArr3);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static String m219() {
        int i = f196 + 65;
        f199 = i % 128;
        int i2 = i % 2;
        try {
            Class.forName(m222(true, new int[]{184, 30, 197, 9}, "\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0001").intern());
            String strIntern = m223((byte) (37 - Color.red(0)), "\u009a", Color.rgb(0, 0, 0) + 16777217).intern();
            int i3 = f199 + 77;
            f196 = i3 % 128;
            if (!(i3 % 2 != 0)) {
                return strIntern;
            }
            int i4 = 6 / 0;
            return strIntern;
        } catch (ClassNotFoundException unused) {
            try {
                Class.forName(m223((byte) (94 - ImageFormat.getBitsPerPixel(0)), "\u0004\u0000\u0016\u0014\u0011\u000f\u0000\u0002\u0011\u0003\b\f\u0001\u000f\u0012\r\n\u0014\f\u0012\n\r\u000b\u0016\u000e\t\u0019\u0012\u000e\t\u0019\u0012\r\u0011\r\u0014\u001d\u0001\u0003\u0017\u0006\r \u0014\u000f\u0000\u000f\u0019\u000f\u0000\u0019\u001d\u001c\u000b\u0013\u0007\u0010\u0011\u0000\u0002", (ViewConfiguration.getScrollFriction() > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (ViewConfiguration.getScrollFriction() == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)) + 59).intern());
                return m222(true, new int[]{214, 1, 0, 1}, "\u0001").intern();
            } catch (ClassNotFoundException unused2) {
                return m223((byte) (TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL, 0) + 38), "\u0094", (AudioTrack.getMinVolume() > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (AudioTrack.getMinVolume() == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)) + 1).intern();
            }
        }
    }
}
