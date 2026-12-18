package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.protobuf.ByteString;
import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ij {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f230 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f231 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f232 = -687744399354335608L;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m215(String str, String str2) {
        int i = f230 + 77;
        f231 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        boolean z = i % 2 == 0;
        n.ﱡ(str, str2);
        if (!z) {
            throw null;
        }
        int i2 = f231 + 23;
        f230 = i2 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m218(String str, String str2) {
        int i = f230 + 103;
        f231 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        n.ｋ(str, str2);
        int i3 = f230 + 81;
        f231 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if ((i3 % 2 != 0 ? '(' : '\t') != '(') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m214(Context context) {
        SharedPreferences.Editor editorEdit;
        int iLastIndexOf;
        int i = f230 + 19;
        f231 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i2 = i % 2;
        SharedPreferences sharedPreferences = context.getSharedPreferences(m216("ﳈ飻ᐊﲻ阜\uf607쥵\uddf6䚍끽荑鏒袦穗䔸", TextUtils.getTrimmedLength("")).intern(), 0);
        String string = sharedPreferences.getString(m216("氕\ue9a3웍汦ꄗ蝄᮲\ueae2홙셪凓\ua4c8ᠰଅ韸ẽ䈔甿췘\ud88b蓼뻏", View.MeasureSpec.getMode(0)).intern(), null);
        if (TextUtils.isEmpty(string)) {
            int i3 = f231 + 13;
            f230 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
            if (i3 % 2 != 0) {
                string = UUID.randomUUID().toString();
                editorEdit = sharedPreferences.edit();
                iLastIndexOf = TextUtils.lastIndexOf("", '0', 0, 0) + 1;
            } else {
                string = UUID.randomUUID().toString();
                editorEdit = sharedPreferences.edit();
                iLastIndexOf = TextUtils.lastIndexOf("", '%', 1, 1) * 0;
            }
            editorEdit.putString(m216("氕\ue9a3웍汦ꄗ蝄᮲\ueae2홙셪凓\ua4c8ᠰଅ韸ẽ䈔甿췘\ud88b蓼뻏", iLastIndexOf).intern(), string).commit();
            int i4 = f231 + 95;
            f230 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
            int i5 = i4 % 2;
        }
        return string;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m216(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.ﾒ) {
            char[] cArr2 = f.ﾒ(f232, cArr, i);
            f.ﾇ = 4;
            while (true) {
                int i2 = f.ﾇ;
                if (i2 < cArr2.length) {
                    f.ﻛ = i2 - 4;
                    int i3 = f.ﾇ;
                    cArr2[i3] = (char) (((long) (cArr2[i3] ^ cArr2[i3 % 4])) ^ (((long) f.ﻛ) * f232));
                    f.ﾇ++;
                } else {
                    str2 = new String(cArr2, 4, cArr2.length - 4);
                }
            }
        }
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0056 */
    /* JADX WARN: Code duplicated, block: B:17:0x0066 */
    /* JADX WARN: Code duplicated, block: B:18:0x0076 */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static String m217(Context context) {
        String string;
        int i;
        String strIntern;
        int i2;
        int i3 = f231 + 37;
        f230 = i3 % ByteString.CONCATENATE_BY_COPY_SIZE;
        if (i3 % 2 == 0) {
            string = Settings.Secure.getString(context.getApplicationContext().getContentResolver(), m216("䃮줗䴧䂏\uf4b1꟱道뽛瑱\ue1d6\uda73\uf156㓇⮻", ViewConfiguration.getPressedStateDuration() >>> 8).intern());
            if ((string == null ? (char) 4 : '#') == 4) {
                i = f231 + 43;
                f230 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
                if (i % 2 == 0) {
                    strIntern = m216("﯌晴\u17eeﮅﶽ鑊쪵뙠䆩퉯肟\uf825迃ᠻ䛍䈆헙昋\u1cfb萡ጟ귱툟짗変\uebdd栎\u13f7ꝩㆿ⹛喗\ued49羗\ue47d龠⪿", ViewConfiguration.getScrollBarFadeDuration() >> 127).intern();
                    i2 = 1;
                } else {
                    strIntern = m216("﯌晴\u17eeﮅﶽ鑊쪵뙠䆩퉯肟\uf825迃ᠻ䛍䈆헙昋\u1cfb萡ጟ귱툟짗変\uebdd栎\u13f7ꝩㆿ⹛喗\ued49羗\ue47d龠⪿", ViewConfiguration.getScrollBarFadeDuration() >> 16).intern();
                    i2 = 0;
                }
                m218(strIntern, m216("ྰ蒕괩\u0ff3ឧ\uea72灌屓뗴걓㨾ቫ篐昻ﰜꠋ↳᠕ꙹ渞\ue77e폙棫⏰굙闹틆淪匴俳铙뾪ᤣƔ康疸\ude90뭺͜\u0b51蓵絏앸셫䪕㜹轙蜖\uf0b4\ue953", View.MeasureSpec.getMode(i2)).intern());
                string = m214(context);
            }
        } else {
            string = Settings.Secure.getString(context.getApplicationContext().getContentResolver(), m216("䃮줗䴧䂏\uf4b1꟱道뽛瑱\ue1d6\uda73\uf156㓇⮻", ViewConfiguration.getPressedStateDuration() >> 16).intern());
            if ((string == null ? 'E' : '$') != '$') {
                i = f231 + 43;
                f230 = i % ByteString.CONCATENATE_BY_COPY_SIZE;
                if (i % 2 == 0) {
                    strIntern = m216("﯌晴\u17eeﮅﶽ鑊쪵뙠䆩퉯肟\uf825迃ᠻ䛍䈆헙昋\u1cfb萡ጟ귱툟짗変\uebdd栎\u13f7ꝩㆿ⹛喗\ued49羗\ue47d龠⪿", ViewConfiguration.getScrollBarFadeDuration() >> 127).intern();
                    i2 = 1;
                } else {
                    strIntern = m216("﯌晴\u17eeﮅﶽ鑊쪵뙠䆩퉯肟\uf825迃ᠻ䛍䈆헙昋\u1cfb萡ጟ귱툟짗変\uebdd栎\u13f7ꝩㆿ⹛喗\ued49羗\ue47d龠⪿", ViewConfiguration.getScrollBarFadeDuration() >> 16).intern();
                    i2 = 0;
                }
                m218(strIntern, m216("ྰ蒕괩\u0ff3ឧ\uea72灌屓뗴걓㨾ቫ篐昻ﰜꠋ↳᠕ꙹ渞\ue77e폙棫⏰굙闹틆淪匴俳铙뾪ᤣƔ康疸\ude90뭺͜\u0b51蓵絏앸셫䪕㜹轙蜖\uf0b4\ue953", View.MeasureSpec.getMode(i2)).intern());
                string = m214(context);
            }
        }
        int i4 = f231 + 79;
        f230 = i4 % ByteString.CONCATENATE_BY_COPY_SIZE;
        int i5 = i4 % 2;
        return string;
    }
}
