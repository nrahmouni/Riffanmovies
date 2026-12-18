package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.leaf.library.R$styleable;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class cr extends cz {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f467 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean f468 = true;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f469 = {'e', 136, 'u', 153, 133, 144, 141, 152, 157, 'w', 'h', 'o'};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f470 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static boolean f471 = true;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f472 = 36;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static dg m581() {
        dg dgVar = new dg();
        int i = f467 + 25;
        f470 = i % 128;
        if (i % 2 == 0) {
            return dgVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static String m583() {
        int i = f470 + 81;
        f467 = i % 128;
        if ((i % 2 == 0 ? ' ' : '`') == ' ') {
            IronSourceAdQuality.getSDKVersion();
            throw null;
        }
        String sDKVersion = IronSourceAdQuality.getSDKVersion();
        int i2 = f470 + 81;
        f467 = i2 % 128;
        if ((i2 % 2 == 0 ? ')' : (char) 28) == 28) {
            return sDKVersion;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static JSONObject m587() {
        int i = f467 + R$styleable.AppCompatTheme_textAppearanceListItem;
        f470 = i % 128;
        if ((i % 2 != 0 ? '>' : (char) 18) == '>') {
            kc.ｋ(as.m218().m252());
            throw null;
        }
        JSONObject jSONObject = kc.ｋ(as.m218().m252());
        int i2 = f467 + 43;
        f470 = i2 % 128;
        int i3 = i2 % 2;
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static Activity m588() {
        int i = f467 + 45;
        f470 = i % 128;
        if ((i % 2 != 0 ? '\t' : 'U') == 'U') {
            return ji.ｋ().ﾒ();
        }
        ji.ｋ().ﾒ();
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static JSONObject m593() {
        int i = f470 + 9;
        f467 = i % 128;
        if ((i % 2 == 0 ? '8' : 'H') != 'H') {
            ig igVarM574 = m574();
            kc.ｋ(igVarM574.ﾒ(), igVarM574.ﻐ(), igVarM574.ﾇ(), igVarM574.ｋ());
            throw null;
        }
        ig igVarM575 = m574();
        JSONObject jSONObject = kc.ｋ(igVarM575.ﾒ(), igVarM575.ﻐ(), igVarM575.ﾇ(), igVarM575.ｋ());
        int i2 = f470 + 21;
        f467 = i2 % 128;
        if (!(i2 % 2 == 0)) {
            return jSONObject;
        }
        int i3 = 24 / 0;
        return jSONObject;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static Object m596(cp cpVar, List<Object> list) {
        int i = f467 + 61;
        f470 = i % 128;
        int i2 = i % 2;
        cpVar.ﾇ((String) cz.m633(list, 0, String.class), (JSONObject) cz.m633(list, 1, JSONObject.class));
        int i3 = f470 + 29;
        f467 = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static Object m599(cp cpVar) {
        int i = f467 + R$styleable.AppCompatTheme_windowMinWidthMinor;
        f470 = i % 128;
        int i2 = i % 2;
        cn cnVar = cpVar.ﻐ();
        int i3 = f467 + 79;
        f470 = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 26 : (char) 20) == 20) {
            return cnVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Object m604(final cp cpVar, List<Object> list, final dr drVar) {
        final dt dtVar = (dt) cz.m633(list, 0, dt.class);
        if (dtVar != null) {
            cpVar.ﻐ(new in() { // from class: com.ironsource.adqualitysdk.sdk.i.cr.2
                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                public final JSONObject m605(String str, JSONObject jSONObject) {
                    return (JSONObject) dtVar.m825(drVar, cpVar, Arrays.asList(str, jSONObject)).m832();
                }
            });
            int i = f470 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
            f467 = i % 128;
            int i2 = i % 2;
        }
        int i3 = f470 + 87;
        f467 = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static JSONObject m573() {
        int i = f470 + 13;
        f467 = i % 128;
        int i2 = i % 2;
        JSONObject jSONObjectM202 = as.m218().mo230().m202();
        int i3 = f467 + R$styleable.AppCompatTheme_windowFixedHeightMinor;
        f470 = i3 % 128;
        if (!(i3 % 2 != 0)) {
            return jSONObjectM202;
        }
        int i4 = 58 / 0;
        return jSONObjectM202;
    }

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    private static ig m574() {
        int i = f467 + 37;
        f470 = i % 128;
        int i2 = i % 2;
        ig igVar = jg.ﻛ().ﻐ();
        int i3 = f470 + 57;
        f467 = i3 % 128;
        if ((i3 % 2 == 0 ? 'E' : 'Q') == 'Q') {
            return igVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static String m575() {
        int i = f467 + 71;
        f470 = i % 128;
        if (i % 2 != 0) {
            as.m218().mo230().m203();
            throw null;
        }
        String strM203 = as.m218().mo230().m203();
        int i2 = f467 + R$styleable.AppCompatTheme_switchStyle;
        f470 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        return strM203;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public static JSONObject m576() {
        int i = f467 + 51;
        f470 = i % 128;
        if ((i % 2 != 0 ? (char) 30 : 'A') != 30) {
            return as.m218().mo230().m252();
        }
        as.m218().mo230().m252();
        throw null;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public static double m577() {
        int i = f470 + 63;
        f467 = i % 128;
        int i2 = i % 2;
        double dMo235 = as.m218().mo235();
        int i3 = f467 + 71;
        f470 = i3 % 128;
        int i4 = i3 % 2;
        return dMo235;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static boolean m578() {
        int i = f470 + 13;
        f467 = i % 128;
        int i2 = i % 2;
        boolean zMo234 = as.m218().mo234();
        int i3 = f467 + 87;
        f470 = i3 % 128;
        if (i3 % 2 == 0) {
            return zMo234;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public static boolean m579() {
        int i = f467 + 41;
        f470 = i % 128;
        int i2 = i % 2;
        boolean zMo241 = as.m218().mo241();
        int i3 = f467 + R$styleable.AppCompatTheme_windowMinWidthMinor;
        f470 = i3 % 128;
        if (i3 % 2 == 0) {
            return zMo241;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static dk m580() {
        dk dkVar = new dk();
        int i = f467 + 3;
        f470 = i % 128;
        int i2 = i % 2;
        return dkVar;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static String m582(cp cpVar) {
        int i = f467 + 59;
        f470 = i % 128;
        int i2 = i % 2;
        String str = cpVar.ﾒ().ﾒ();
        int i3 = f470 + 17;
        f467 = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static String m584(cp cpVar) {
        int i = f467 + 55;
        f470 = i % 128;
        int i2 = i % 2;
        String strM552 = cpVar.ﻐ().m552();
        int i3 = f470 + 65;
        f467 = i3 % 128;
        int i4 = i3 % 2;
        return strM552;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static di m585() {
        di diVar = new di();
        int i = f470 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
        f467 = i % 128;
        int i2 = i % 2;
        return diVar;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static String m586(cp cpVar) {
        int i = f470 + 3;
        f467 = i % 128;
        char c = i % 2 == 0 ? '_' : (char) 11;
        cn cnVar = cpVar.ﻐ();
        if (c != 11) {
            cnVar.m557();
            throw null;
        }
        String strM557 = cnVar.m557();
        int i2 = f467 + 93;
        f470 = i2 % 128;
        if (i2 % 2 == 0) {
            return strM557;
        }
        int i3 = 73 / 0;
        return strM557;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static JSONObject m590(cp cpVar) {
        int i = f467 + 79;
        f470 = i % 128;
        int i2 = i % 2;
        JSONObject jSONObject = cpVar.ﻏ();
        int i3 = f467 + 75;
        f470 = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 28 : (char) 2) == 2) {
            return jSONObject;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static long m598() {
        int i = f467 + R$styleable.AppCompatTheme_windowFixedHeightMinor;
        f470 = i % 128;
        int i2 = i % 2;
        long j = m574().ﾇ();
        int i3 = f470 + 85;
        f467 = i3 % 128;
        int i4 = i3 % 2;
        return j;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static Object m589(List<Object> list) {
        int i = f470 + 1;
        f467 = i % 128;
        int i2 = i % 2;
        n.ﻛ(m592(null, null, Color.blue(0) + 127, "\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), (String) cz.m633(list, 0, String.class));
        int i3 = f470 + 85;
        f467 = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static dh m600() {
        dh dhVar = new dh();
        int i = f467 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
        f470 = i % 128;
        int i2 = i % 2;
        return dhVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static String m591(cp cpVar) {
        int i = f470 + 51;
        f467 = i % 128;
        int i2 = i % 2;
        String strM547 = cpVar.ﻐ().m547();
        int i3 = f467 + 61;
        f470 = i3 % 128;
        int i4 = i3 % 2;
        return strM547;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static Object m595(cp cpVar) {
        int i = f470 + R$styleable.AppCompatTheme_windowFixedHeightMinor;
        f467 = i % 128;
        int i2 = i % 2;
        Context context = cpVar.ｋ();
        int i3 = f470 + 71;
        f467 = i3 % 128;
        int i4 = i3 % 2;
        return context;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m601(cp cpVar) {
        int i = f467 + R$styleable.AppCompatTheme_windowMinWidthMinor;
        f470 = i % 128;
        int i2 = i % 2;
        String strM550 = cpVar.ﻐ().m550();
        int i3 = f470 + R$styleable.AppCompatTheme_windowFixedHeightMinor;
        f467 = i3 % 128;
        if ((i3 % 2 == 0 ? 'D' : (char) 23) != 'D') {
            return strM550;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static long m594() {
        int i = f467 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
        f470 = i % 128;
        int i2 = i % 2;
        long j = ju.ﾇ();
        int i3 = f467 + 53;
        f470 = i3 % 128;
        int i4 = i3 % 2;
        return j;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m602(List<Object> list) {
        int i = f467 + R$styleable.AppCompatTheme_windowActionBar;
        f470 = i % 128;
        if (i % 2 != 0) {
        }
        return ISAdQualityAdType.fromInt(((Integer) cz.m633(list, 0, Integer.class)).intValue()).name().toLowerCase();
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Object m603(List<Object> list) {
        String str;
        List<Object> listM634;
        ax axVar;
        int i = f467 + 55;
        f470 = i % 128;
        if ((i % 2 != 0 ? ';' : 'Y') != 'Y') {
            str = (String) cz.m633(list, 1, String.class);
            listM634 = cz.m634(list, 0);
            axVar = r.ﻛ().ﺙ();
            if (axVar == null) {
                return null;
            }
        } else {
            str = (String) cz.m633(list, 0, String.class);
            listM634 = cz.m634(list, 1);
            axVar = r.ﻛ().ﺙ();
            if (axVar == null) {
                return null;
            }
        }
        axVar.ﻛ(str, listM634);
        int i2 = f470 + 25;
        f467 = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static Object m597(List<Object> list) {
        int i = f470 + R$styleable.AppCompatTheme_windowMinWidthMinor;
        f467 = i % 128;
        if (i % 2 == 0) {
        }
        return as.m218().mo230().m201((String) cz.m633(list, 0, String.class));
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m592(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (o.ｋ) {
            char[] cArr2 = f469;
            int i2 = f472;
            if (f471) {
                int length = bArr.length;
                o.ﾇ = length;
                char[] cArr3 = new char[length];
                o.ﾒ = 0;
                while (o.ﾒ < o.ﾇ) {
                    int i3 = o.ﾒ;
                    int i4 = o.ﾇ - 1;
                    int i5 = o.ﾒ;
                    cArr3[i3] = (char) (cArr2[bArr[i4 - i5] + i] - i2);
                    o.ﾒ = i5 + 1;
                }
                return new String(cArr3);
            }
            if (f468) {
                int length2 = cArr.length;
                o.ﾇ = length2;
                char[] cArr4 = new char[length2];
                o.ﾒ = 0;
                while (o.ﾒ < o.ﾇ) {
                    int i6 = o.ﾒ;
                    int i7 = o.ﾇ - 1;
                    int i8 = o.ﾒ;
                    cArr4[i6] = (char) (cArr2[cArr[i7 - i8] - i] - i2);
                    o.ﾒ = i8 + 1;
                }
                return new String(cArr4);
            }
            int length3 = iArr.length;
            o.ﾇ = length3;
            char[] cArr5 = new char[length3];
            o.ﾒ = 0;
            while (o.ﾒ < o.ﾇ) {
                int i9 = o.ﾒ;
                int i10 = o.ﾇ - 1;
                int i11 = o.ﾒ;
                cArr5[i9] = (char) (cArr2[iArr[i10 - i11] - i] - i2);
                o.ﾒ = i11 + 1;
            }
            return new String(cArr5);
        }
    }
}
