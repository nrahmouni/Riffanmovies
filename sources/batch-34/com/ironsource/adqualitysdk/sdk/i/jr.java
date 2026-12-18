package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.inmobi.commons.core.configs.RootConfig;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.io.UnsupportedEncodingException;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class jr {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f163 = 1;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static char[] f164 = {'6', 'g', 'k', 's', '4', 'f', 'l', ':', 'o', 'f', '1', 'l', ':', 'y', 243, 238, 233, 237, 'p', 217, 217, 225, 226, 217, 208, 209, 219, 223, 213, 213, 'l', 214, 219, 221, 223, 228, 224, '^', 177, 178, 184, '1', 'h', 'm', 'g', '`', 'i', 'n', 'k', 'k', 'd', 'h', 'j', 'b', '6', 'p', 'l', 'l', ' ', 'R', 'Z', 'c', 'k', 'f', 'j', 'n', 'v', 'e', '[', 'k', 's', 'm', 'l', 's', ']', 'V', 'i', 'i', 'k', 'i', 'j', 'q', 'p'};

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f165 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static char f166 = 716;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f167;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f168;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private ao f169;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Context f170;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private long f171;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public JSONObject m198(JSONObject jSONObject, boolean z, boolean z2, boolean z3) throws JSONException {
        JSONObject jSONObjectM295 = kc.m295(jSONObject == null ? IronSourceVideoBridge.jsonObjectInit() : jSONObject);
        jSONObjectM295.put(m196(ViewConfiguration.getScrollBarFadeDuration() >> 16, (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 64494), "\ue463呥\uee75뫻", "撛襽煎搚\uf3b6씐", "\u0000\u0000\u0000\u0000").intern(), this.f169.ﻛ());
        String str = this.f169.ﾇ();
        if (!TextUtils.isEmpty(str)) {
            jSONObjectM295.put(m196(View.getDefaultSize(0, 0), (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1311), "۔늄ẝ笅", "䛕멾鐼\u1fc5", "\u0000\u0000\u0000\u0000").intern(), str);
        }
        if (z2) {
            int i = f163 + 33;
            f165 = i % 128;
            int i2 = i % 2;
            if (!(this.f171 <= 0)) {
                jSONObjectM295.put(m197(false, new int[]{0, 4, 0, 0}, "\u0000\u0001\u0001\u0001").intern(), this.f171);
            }
            jSONObjectM295.put(m196(View.MeasureSpec.getMode(0) + 758450404, (char) (30109 - ((byte) KeyEvent.getModifierMetaStateMask())), "\ue411㔈鸭赵", "愎ܪづ呹빔", "\u0000\u0000\u0000\u0000").intern(), this.f169.ﻐ());
            jSONObjectM295.put(m197(true, new int[]{4, 3, 0, 2}, "\u0001\u0001\u0000").intern(), this.f169.ﻏ());
            jSONObjectM295.put(m197(false, new int[]{7, 3, 0, 0}, "\u0001\u0000\u0001").intern(), this.f169.ｋ());
            jSONObjectM295.put(m197(true, new int[]{10, 2, 0, 0}, "\u0001\u0000").intern(), this.f169.ﾒ());
            jSONObjectM295.put(m196(ViewConfiguration.getScrollDefaultDelay() >> 16, (char) (2405 - KeyEvent.keyCodeFromString(RootConfig.DEFAULT_URL)), "❠叠斄젉", "魇⥋", "\u0000\u0000\u0000\u0000").intern(), ((double) Calendar.getInstance().getTimeZone().getRawOffset()) / 3600000.0d);
            jSONObjectM295.put(m196(Drawable.resolveOpacity(0, 0) + 1296659128, (char) (18929 - TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0')), "렭䥲\uf24d㹉", "⽓\ue9c2ᰴ섘\ued52", "\u0000\u0000\u0000\u0000").intern(), IronSourceAdQuality.getSDKVersion());
            jSONObjectM295.put(m197(true, new int[]{12, 1, 0, 1}, "\u0000").intern(), jw.m219());
            jSONObjectM295.put(m197(false, new int[]{13, 5, 133, 0}, "\u0000\u0000\u0001\u0001\u0001").intern(), Build.MODEL);
            jSONObjectM295.put(m197(true, new int[]{18, 12, 110, 0}, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000").intern(), Build.MANUFACTURER);
            jSONObjectM295.put(m196((-1) - TextUtils.indexOf((CharSequence) RootConfig.DEFAULT_URL, '0'), (char) (ViewConfiguration.getPressedStateDuration() >> 16), "墘珄୷㏇", "\udc36뗼瘘㍉鏡岠㇙ꂆ", "\u0000\u0000\u0000\u0000").intern(), m197(false, new int[]{30, 7, 116, 1}, "\u0000\u0001\u0001\u0000\u0000\u0001\u0000").intern());
            jSONObjectM295.put(m196(1217061422 - MotionEvent.axisFromString(RootConfig.DEFAULT_URL), (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 26541), "⿵諢깈퉧", "昪貂玫", "\u0000\u0000\u0000\u0000").intern(), jy.m254());
            jw.m220(this.f170, jSONObjectM295);
            jy.m261(this.f170, jSONObjectM295);
            jy.m244(this.f170, jSONObjectM295, z3);
            jy.m256(jSONObjectM295);
            jy.m252(jSONObjectM295);
            jSONObjectM295.put(m197(true, new int[]{37, 4, 70, 0}, "\u0000\u0001\u0000\u0001").intern(), z);
            jy.m248(this.f170, jSONObjectM295);
            jy.m245(jSONObjectM295);
            try {
                JSONObject jSONObject2 = new JSONObject(this.f169.ﱡ());
                jSONObject2.remove(m197(true, new int[]{41, 13, 0, 0}, "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001").intern());
                if (jSONObject2.length() > 0) {
                    int i3 = f165 + 119;
                    f163 = i3 % 128;
                    int i4 = i3 % 2;
                    jSONObjectM295.putOpt(m197(false, new int[]{54, 4, 0, 4}, "\u0001\u0001\u0000\u0000").intern(), jSONObject2);
                }
            } catch (Exception e) {
                n.ﻛ(m197(false, new int[]{58, 25, 0, 0}, "\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001").intern(), m196(View.resolveSizeAndState(0, 0, 0), (char) ((Process.getThreadPriority(0) + 20) >> 6), "腨ꏲ\ua63b䲆", "\uf8c3灷麬\ueefaꎷ䶷݆ꠦ齿꧖⾪ｩ겤鬙䛍懕쟓έ醿\uf08c\uf5e6猧뿕瘴蘣晶곿룘㡗\u09b4㏉獣못Ḓنڌ", "\u0000\u0000\u0000\u0000").intern(), e);
            }
        }
        return jSONObjectM295;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final ao m199() {
        int i = f163 + 49;
        f165 = i % 128;
        if ((i % 2 != 0 ? (char) 14 : '\\') == '\\') {
            return this.f169;
        }
        throw null;
    }

    public jr(Context context, ao aoVar, long j) {
        this.f170 = context;
        this.f169 = aoVar;
        this.f171 = j;
        new gp(context);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m196(int i, char c, String str, String str2, String str3) {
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
                    cArr6[i6] = (char) (((((long) (c3 ^ cArr2[i6])) ^ f168) ^ ((long) f167)) ^ ((long) f166));
                    j.ﻐ = i6 + 1;
                } else {
                    str4 = new String(cArr6);
                }
            }
        }
        return str4;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m197(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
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
            System.arraycopy(f164, i, cArr, 0, i2);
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
