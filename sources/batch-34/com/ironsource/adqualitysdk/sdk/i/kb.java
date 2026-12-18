package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.util.Log;
import com.inmobi.commons.core.configs.RootConfig;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class kb {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f228 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f229 = {29, 'V', 'o', 'j', 'e', 'j', 'l', 'T', 29, 'R', 'g', 'b', 'a', 'c', 'd', 'b', 'i', 'c', '{', '7', 'i', 'd', 'B', ' ', '$', 'E', 'b', 129, 281, 304, 302, 302, 263, 265, 302, 300, 300, 258, '7', 'q', 'l', 'f', 'l', 'i', 'j', 'n', 'l', 'n', 'N', '\'', 'D', 5};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static WeakReference<az> f230;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f231;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m274(String str, String str2, Throwable th, boolean z, boolean z2) {
        int i = f228 + 87;
        f231 = i % 128;
        try {
            if ((i % 2 != 0 ? 'V' : '/') != '/') {
                m283(str, str2, th, z, z2, false);
            } else {
                m283(str, str2, th, z, z2, false);
            }
            int i2 = f231 + 81;
            f228 = i2 % 128;
            if ((i2 % 2 == 0 ? 'P' : (char) 30) != 'P') {
                return;
            }
            int i3 = 15 / 0;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m278(az azVar) {
        f230 = new WeakReference<>(azVar);
        int i = f228 + 69;
        f231 = i % 128;
        if ((i % 2 != 0 ? '\b' : 'V') != '\b') {
            return;
        }
        int i2 = 59 / 0;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Throwable m281(Throwable th) {
        while (true) {
            if ((th.getCause() != null ? (char) 24 : '`') == '`') {
                int i = f231 + 105;
                f228 = i % 128;
                int i2 = i % 2;
                return th;
            }
            th = th.getCause();
            int i3 = f231 + 1;
            f228 = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static void m273(String str, String str2, String str3, Throwable th, JSONObject jSONObject, boolean z, boolean z2, boolean z3) {
        String string;
        int i = f231 + 79;
        f228 = i % 128;
        try {
            if ((i % 2 == 0 ? '+' : '>') == '+') {
                throw null;
            }
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str3);
                sb.append(m277(true, new int[]{18, 1, 189, 1}, "\u0001").intern());
                sb.append(str);
                string = sb.toString();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str2);
                sb2.append(m277(false, new int[]{19, 7, 0, 4}, "\u0001\u0001\u0001\u0001\u0000\u0000\u0001").intern());
                sb2.append(string);
                sb2.append(m277(false, new int[]{26, 1, 156, 0}, "\u0001").intern());
                n.ﻛ(str, sb2.toString(), th, z3);
            } else {
                string = str3;
            }
            az azVar = f230.get();
            if (!(azVar != null)) {
                return;
            }
            int i2 = f231 + 69;
            f228 = i2 % 128;
            if ((i2 % 2 == 0 ? 'N' : 'G') != 'N') {
                azVar.ﾇ(str, str2, string, Log.getStackTraceString(th), jSONObject, z2);
            } else {
                azVar.ﾇ(str, str2, string, Log.getStackTraceString(th), jSONObject, z2);
                throw null;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m275(String str, String str2, String str3, Throwable th, JSONObject jSONObject, boolean z) {
        int i = f231 + 109;
        f228 = i % 128;
        try {
            if ((i % 2 == 0 ? 'E' : '&') != '&') {
                m273(str, str2, str3, th, jSONObject, false, true, z);
            } else {
                m273(str, str2, str3, th, jSONObject, true, false, z);
            }
            int i2 = f231 + 41;
            f228 = i2 % 128;
            if ((i2 % 2 == 0 ? 'P' : '*') == '*') {
            } else {
                throw null;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m276(String str, String str2, String str3, Throwable th) {
        int i = f228 + 83;
        f231 = i % 128;
        int i2 = i % 2;
        try {
            m282(str, str2, str3, th, false);
            int i3 = f228 + 7;
            f231 = i3 % 128;
            int i4 = i3 % 2;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m280(String str, String str2, Throwable th, boolean z) {
        int i = f228 + 111;
        f231 = i % 128;
        int i2 = i % 2;
        try {
            m274(str, str2, th, z, false);
            int i3 = f231 + 23;
            f228 = i3 % 128;
            if ((i3 % 2 == 0 ? '4' : '!') == '!') {
            } else {
                throw null;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m279(String str, String str2, String str3, String str4) {
        String string;
        int i = f228 + 69;
        f231 = i % 128;
        int i2 = i % 2;
        try {
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str3);
            sb.append(m277(true, new int[]{18, 1, 189, 1}, "\u0001").intern());
            sb.append(str);
            String string2 = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m277(false, new int[]{27, 11, 190, 0}, "\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000").intern());
            sb2.append(string2);
            sb2.append(m277(false, new int[]{38, 13, 0, 11}, "\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001").intern());
            n.ﻐ(str, sb2.toString(), false);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(str2);
            if (str4 != null) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(m277(true, new int[]{51, 1, 0, 0}, "\u0000").intern());
                sb4.append(str4);
                string = sb4.toString();
            } else {
                string = RootConfig.DEFAULT_URL;
            }
            sb3.append(string);
            n.ﻐ(str, sb3.toString(), false);
            az azVar = f230.get();
            if (azVar != null) {
                int i3 = f228 + 27;
                f231 = i3 % 128;
                int i4 = i3 % 2;
                azVar.ﾒ(str, str2, string2, str4);
            }
            int i5 = f228 + 125;
            f231 = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m283(String str, String str2, Throwable th, boolean z, boolean z2, boolean z3) {
        try {
            if (!z) {
                n.ﻛ(str, str2, th, z3);
                int i = f231 + 43;
                f228 = i % 128;
                int i2 = i % 2;
            } else {
                int i3 = f231 + 65;
                f228 = i3 % 128;
                int i4 = i3 % 2;
                n.ﻐ(str, str2, z3);
                if ((th != null ? (char) 16 : 'R') == 16) {
                    n.ﻛ(str, m277(true, new int[]{0, 8, 0, 0}, "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001").intern(), th, z3);
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(m277(true, new int[]{8, 10, 0, 0}, "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000").intern());
            sb.append(str);
            m273(str, str2, sb.toString(), th, null, false, z2, z3);
            int i5 = f228 + 109;
            f231 = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m272(String str, String str2, String str3, String str4) {
        int i = f228 + 87;
        f231 = i % 128;
        try {
            if ((i % 2 != 0 ? (char) 15 : '+') != 15) {
                m279(str, str2, str3, str4);
            } else {
                m279(str, str2, str3, str4);
                throw null;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m282(String str, String str2, String str3, Throwable th, boolean z) {
        int i = f228 + 1;
        f231 = i % 128;
        int i2 = i % 2;
        try {
            m273(str, str2, str3, th, null, false, false, false);
            int i3 = f231 + 33;
            f228 = i3 % 128;
            int i4 = i3 % 2;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m277(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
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
            System.arraycopy(f229, i, cArr, 0, i2);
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
}
