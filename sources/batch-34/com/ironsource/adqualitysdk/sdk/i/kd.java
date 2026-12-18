package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import com.inmobi.commons.core.configs.RootConfig;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class kd {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int[] f236 = {1132528989, 2100046207, 772621006, -1676773601, -1716838290, -2080332474, 853767237, 751506620, -426276183, -1502417308, 514087459, -18383282, -1766603228, -1108171582, 1414490676, -1944048013, -1066531493, 1796500921};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f237 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f238 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static String m304(String str) {
        if (str != null) {
            if (!s.ﾒ()) {
                if (!(!m310(str))) {
                    try {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.decode(str, 0));
                        GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                        new ByteArrayOutputStream();
                        byte[] bArr = new byte[8192];
                        int i = f238 + 7;
                        f237 = i % 128;
                        int i2 = i % 2;
                        int i3 = 0;
                        while (true) {
                            int i4 = gZIPInputStream.read(bArr, i3, 8192 - i3);
                            if ((i4 != -1 ? '%' : '\\') == '\\') {
                                gZIPInputStream.close();
                                byteArrayInputStream.close();
                                return new String(bArr, m309(new int[]{560130318, -1453844843, -1639978930, 1598181672}, 5 - (ViewConfiguration.getTapTimeout() >> 16)).intern());
                            }
                            i3 += i4;
                            int i5 = f237 + 19;
                            f238 = i5 % 128;
                            int i6 = i5 % 2;
                        }
                    } catch (Throwable unused) {
                        return null;
                    }
                }
            }
        }
        int i7 = f237 + 123;
        f238 = i7 % 128;
        int i9 = i7 % 2;
        return null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static List<String> m305(String str, String str2) {
        int i = f238 + 51;
        f237 = i % 128;
        int i2 = i % 2;
        List<String> listM306 = m306(str, str2, false);
        int i3 = f238 + 87;
        f237 = i3 % 128;
        int i4 = i3 % 2;
        return listM306;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static String m308(String str, String str2) {
        int i = f237 + 21;
        f238 = i % 128;
        int i2 = i % 2;
        String strSubstring = str.substring(0, str.length() - str2.length());
        int i3 = f237 + 1;
        f238 = i3 % 128;
        if (!(i3 % 2 == 0)) {
            return strSubstring;
        }
        int i4 = 30 / 0;
        return strSubstring;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static int m311(String str, String str2) {
        String[] strArrSplit = str.replaceAll(m309(new int[]{985409169, -359610529, 2060529772, 1743535469}, 7 - View.MeasureSpec.getMode(0)).intern(), RootConfig.DEFAULT_URL).split(m309(new int[]{-228065143, 445564217}, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 2).intern());
        String[] strArrSplit2 = str2.replaceAll(m309(new int[]{985409169, -359610529, 2060529772, 1743535469}, View.MeasureSpec.makeMeasureSpec(0, 0) + 7).intern(), RootConfig.DEFAULT_URL).split(m309(new int[]{-228065143, 445564217}, 1 - Process.getGidForName(RootConfig.DEFAULT_URL)).intern());
        int i = 0;
        while (i < strArrSplit.length) {
            int i2 = f238 + 117;
            f237 = i2 % 128;
            int i3 = i2 % 2;
            if (i >= strArrSplit2.length) {
                break;
            }
            if (!(strArrSplit[i].equals(strArrSplit2[i]))) {
                break;
            }
            int i4 = f237 + 25;
            int i5 = i4 % 128;
            f238 = i5;
            int i6 = i4 % 2;
            i++;
            int i7 = i5 + 11;
            f237 = i7 % 128;
            int i9 = i7 % 2;
        }
        if (i < strArrSplit.length && i < strArrSplit2.length) {
            int i10 = f238 + 55;
            f237 = i10 % 128;
            int i11 = i10 % 2;
            return Integer.signum(Integer.valueOf(strArrSplit[i]).compareTo(Integer.valueOf(strArrSplit2[i])));
        }
        int iSignum = Integer.signum(strArrSplit.length - strArrSplit2.length);
        int i12 = f238 + 31;
        f237 = i12 % 128;
        if ((i12 % 2 != 0 ? (char) 1 : 'a') != 1) {
            return iSignum;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static List<String> m306(String str, String str2, boolean z) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Pattern.compile(str2).matcher(str);
        while (true) {
            if (!(matcher.find())) {
                return arrayList;
            }
            if (matcher.groupCount() == 0) {
                int i = f237 + 63;
                f238 = i % 128;
                if (i % 2 == 0) {
                    arrayList.add(matcher.group());
                    throw null;
                }
                arrayList.add(matcher.group());
                if (z) {
                    return arrayList;
                }
            } else {
                for (int i2 = 1; i2 <= matcher.groupCount(); i2++) {
                    int i3 = f238 + 5;
                    f237 = i3 % 128;
                    int i4 = i3 % 2;
                    arrayList.add(matcher.group(i2));
                    if (z) {
                        return arrayList;
                    }
                }
                int i5 = f238 + 89;
                f237 = i5 % 128;
                int i6 = i5 % 2;
            }
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static boolean m310(String str) {
        if (!(s.ﾒ())) {
            try {
                new GZIPInputStream(new ByteArrayInputStream(Base64.decode(str, 0)));
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
        int i = f238 + 33;
        int i2 = i % 128;
        f237 = i2;
        int i3 = i % 2;
        int i4 = i2 + 85;
        f238 = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static boolean m316(String str) {
        int i = f238 + 71;
        f237 = i % 128;
        int i2 = i % 2;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        boolean zMatches = str.matches(m309(new int[]{-1656398929, 1521400588, -1725874605, 1404441267, 1359639015, -641560657, 1095001018, -1965658872}, (AudioTrack.getMinVolume() > StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 1 : (AudioTrack.getMinVolume() == StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD ? 0 : -1)) + 14).intern());
        int i3 = f237 + 55;
        f238 = i3 % 128;
        int i4 = i3 % 2;
        return zMatches;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m309(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f236.clone();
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
                    int i9 = d.ﻛ;
                    int i10 = d.ﾒ;
                    cArr[0] = (char) (i10 >>> 16);
                    cArr[1] = (char) i10;
                    int i11 = d.ｋ;
                    cArr[2] = (char) (i11 >>> 16);
                    cArr[3] = (char) i11;
                    d.ﾒ(iArr2);
                    int i12 = d.ﻛ;
                    cArr2[i12 << 1] = cArr[0];
                    cArr2[(i12 << 1) + 1] = cArr[1];
                    cArr2[(i12 << 1) + 2] = cArr[2];
                    cArr2[(i12 << 1) + 3] = cArr[3];
                    d.ﻛ = i12 + 2;
                } else {
                    str = new String(cArr2, 0, i);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static List<String> m315(String str, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            if (!(i < jSONArray.length())) {
                return arrayList;
            }
            int i2 = f238 + 1;
            f237 = i2 % 128;
            if ((i2 % 2 != 0 ? 'H' : '@') != '@') {
                arrayList.addAll(m306(str, jSONArray.optString(i), false));
                i += 67;
            } else {
                arrayList.addAll(m306(str, jSONArray.optString(i), false));
                i++;
            }
            int i3 = f237 + 95;
            f238 = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static boolean m307(String str, int i) {
        if ((!TextUtils.isEmpty(str) ? '\"' : 'L') == '\"' && str.length() > 0) {
            if (str.length() <= i) {
                int i2 = f237 + 47;
                f238 = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
        }
        int i4 = f237 + 23;
        f238 = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static String m314(String str, JSONArray jSONArray, boolean z) {
        int i = f238 + 73;
        f237 = i % 128;
        int i2 = i % 2;
        int i3 = 0;
        while (true) {
            if ((i3 < jSONArray.length() ? 'K' : (char) 3) != 'K') {
                return null;
            }
            int i4 = f237 + 119;
            f238 = i4 % 128;
            if ((i4 % 2 == 0 ? 'U' : '0') == '0') {
                String strM313 = m313(str, jSONArray.optString(i3), z);
                if (strM313 != null) {
                    int i5 = f237 + 69;
                    f238 = i5 % 128;
                    int i6 = i5 % 2;
                    return strM313;
                }
                i3++;
            } else {
                m313(str, jSONArray.optString(i3), z);
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static String m313(String str, String str2, boolean z) {
        if (!(!z)) {
            str2 = m312(str2);
        }
        List<String> listM306 = m306(str, str2, true);
        if (!(listM306.size() > 0)) {
            return null;
        }
        int i = f238 + 1;
        f237 = i % 128;
        int i2 = i % 2;
        String str3 = listM306.get(0);
        int i3 = f238 + 123;
        f237 = i3 % 128;
        int i4 = i3 % 2;
        return str3;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m312(String str) {
        int i = f237 + 25;
        f238 = i % 128;
        int i2 = i % 2;
        if ((!TextUtils.isEmpty(str) ? (char) 1 : 'I') != 'I') {
            if (!str.startsWith(m309(new int[]{-868200626, -230600055}, View.resolveSize(0, 0) + 1).intern())) {
                StringBuilder sb = new StringBuilder();
                sb.append(m309(new int[]{-1503753903, -986068475, -1279442120, -436675457}, 8 - Color.argb(0, 0, 0, 0)).intern());
                sb.append(str);
                str = sb.toString();
            }
            if (!str.endsWith(m309(new int[]{-696718996, 273500843}, View.resolveSize(0, 0) + 1).intern())) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(m309(new int[]{-397471083, -2042626781, 368099735, -712857515}, 7 - TextUtils.indexOf(RootConfig.DEFAULT_URL, RootConfig.DEFAULT_URL, 0, 0)).intern());
                str = sb2.toString();
                int i3 = f238 + 91;
                f237 = i3 % 128;
                int i4 = i3 % 2;
            }
        }
        int i5 = f237 + 123;
        f238 = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
        return str;
    }
}
