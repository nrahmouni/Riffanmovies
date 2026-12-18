package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class dh extends cz implements ck {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static int f517 = 0;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static int f518 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static char f521 = 5;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private hn f522;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private hn f523;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static char[] f520 = {'g', 'e', 't', 'S', 'o', 'u', 'r', 'c', 'U', 'l', 's', 'E', 'n', 'd', 'C', 'a', 'i', 'v', 'T', 'y', 'p', 'I', 'm', 'V', 'J'};

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static char[] f519 = {'q', 225, 231, 217, 214, 226, 223, 225, 216, 222, 234, 234, '>', 'x', 'x', 'l', 'k', 's', 'm', 'o', 'h', 'n', 'u', 'o', '2', 'f', 'm', 'o', 'o', 'c', 'a', 'n', 'i', 'V', '^', 'Q', 168, 178, 164, 154, 171, 173, 172, 168, 161, 169, 152, 153, 170, 164, '8', 'r', 't', 'd', 'i', 'y', 'c', 'b', 'y', '{', 'l', 's', 127, '2', 'f', 'h', 'a', 'c', 'j', 'h', 'n', 'f', 'g', 's', 'A', 129, 135, 144, 143, '~', '|', 140, 128, 'z', 131, 129, 132, 'x', '{', 137, 137, '2', 'd', 'j', 's', 'r', 'a', '_', 'o', 'c', 'b', 'j', 'd', 'f', '_', 'e', 'l', 'l', '9', 'l', 'l', '^', 'V', 'i', 'n', 'a', 'c', 'o', '_', 'a', 'r', 's', 'j', 'd', '2', 'd', 'j', 's', 'r', 'a', '_', 'o', 'c', 'a', 'n', 'i', 'V', '^', 'l', 'f', '6', '_', 'a', 'r', 's', 'j', 'd', 'f', 'f', 'l', '\\', 'Y', 'i', 'S', 'R', 'i', 'k', '\\', 'c', 132, 273, 277, 278, 276, 259, 264, 281, 282, 273, 267, 254, 261, 280, 277, 273, 269, 275, 258, 257, 274, 'H', 143, 137, 132, 138, 'z', '=', 145, 167, 167, 162, 162, 'o', 213, 207, 214, 213, 213, 198, 194, 216, 218, 217, 213, 206, 214, 197};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final List<String> f525 = new ArrayList();

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private final List<String> f528 = new ArrayList();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private final List<String> f527 = new ArrayList();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private final List<String> f529 = new ArrayList();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private final List<String> f526 = new ArrayList();

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private JSONObject f524 = IronSourceVideoBridge.jsonObjectInit();

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private void m699(String str) {
        int i = f518 + 53;
        f517 = i % 128;
        try {
            if ((i % 2 != 0 ? '#' : '?') != '?') {
                this.f524.put(ik.Ⅽ, str);
                throw null;
            }
            this.f524.put(ik.Ⅽ, str);
            int i2 = f518 + R$styleable.AppCompatTheme_switchStyle;
            f517 = i2 % 128;
            if ((i2 % 2 != 0 ? '7' : (char) 20) != '7') {
            } else {
                throw null;
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private void m702(String str) {
        int i = f517 + 21;
        f518 = i % 128;
        try {
            if (i % 2 == 0) {
                this.f524.put(ik.丫, str);
                throw null;
            }
            this.f524.put(ik.丫, str);
            int i2 = f518 + R$styleable.AppCompatTheme_tooltipFrameBackground;
            f517 = i2 % 128;
            int i3 = i2 % 2;
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private String m703() {
        int i = f518 + 61;
        f517 = i % 128;
        if ((i % 2 != 0 ? 'V' : 'G') != 'G') {
            this.f524.optString(ik.ゥ);
            throw null;
        }
        String strOptString = this.f524.optString(ik.ゥ);
        int i2 = f517 + 83;
        f518 = i2 % 128;
        int i3 = i2 % 2;
        return strOptString;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private String m705() {
        int i = f517 + 41;
        f518 = i % 128;
        if (i % 2 != 0) {
            return this.f524.optString(ik.丫);
        }
        this.f524.optString(ik.丫);
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private hn m707() {
        int i = f517;
        int i2 = i + 79;
        f518 = i2 % 128;
        int i3 = i2 % 2;
        hn hnVar = this.f523;
        int i4 = i + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
        f518 = i4 % 128;
        if ((i4 % 2 == 0 ? 'C' : '!') != 'C') {
            return hnVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private hn m709() {
        int i = f517;
        int i2 = i + 9;
        f518 = i2 % 128;
        int i3 = i2 % 2;
        hn hnVar = this.f522;
        int i4 = i + 31;
        f518 = i4 % 128;
        if (!(i4 % 2 == 0)) {
            return hnVar;
        }
        int i5 = 63 / 0;
        return hnVar;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private List<String> m711() {
        int i = f517;
        int i2 = i + R$styleable.AppCompatTheme_textColorSearchUrl;
        f518 = i2 % 128;
        int i3 = i2 % 2;
        List<String> list = this.f527;
        int i4 = i + 59;
        f518 = i4 % 128;
        if ((i4 % 2 == 0 ? 'V' : '#') != 'V') {
            return list;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private List<String> m714() {
        int i = f518 + 95;
        f517 = i % 128;
        if (!(i % 2 != 0)) {
            return this.f526;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private List<String> m720() {
        int i = f517 + 1;
        f518 = i % 128;
        if (i % 2 != 0) {
            return this.f529;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private List<String> m725() {
        int i = f518 + 93;
        int i2 = i % 128;
        f517 = i2;
        int i3 = i % 2;
        List<String> list = this.f528;
        int i4 = i2 + 95;
        f518 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        return list;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private List<String> m730() {
        int i = f518 + 43;
        int i2 = i % 128;
        f517 = i2;
        int i3 = i % 2;
        List<String> list = this.f525;
        int i4 = i2 + R$styleable.AppCompatTheme_textAppearanceListItem;
        f518 = i4 % 128;
        if ((i4 % 2 == 0 ? '2' : 'N') == 'N') {
            return list;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private JSONObject m695() {
        int i = f518 + 39;
        f517 = i % 128;
        if ((i % 2 != 0 ? (char) 30 : (char) 28) != 30) {
            return this.f524;
        }
        int i2 = 26 / 0;
        return this.f524;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private String m696() {
        int i = f517 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
        f518 = i % 128;
        int i2 = i % 2;
        String strOptString = this.f524.optString(ik.っ);
        int i3 = f518 + 97;
        f517 = i3 % 128;
        int i4 = i3 % 2;
        return strOptString;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private String m697() {
        int i = f518 + 77;
        f517 = i % 128;
        int i2 = i % 2;
        String strOptString = this.f524.optString(ik.ヮ);
        int i3 = f518 + 21;
        f517 = i3 % 128;
        if (i3 % 2 == 0) {
            return strOptString;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private Object m700() {
        int i = f517 + 55;
        f518 = i % 128;
        if (i % 2 == 0) {
            this.f525.size();
            throw null;
        }
        Boolean boolValueOf = Boolean.valueOf((this.f525.size() <= 0 ? (char) 28 : 'b') != 28 || this.f528.size() > 0 || this.f526.size() > 0);
        int i2 = f517 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
        f518 = i2 % 128;
        if (i2 % 2 != 0) {
            return boolValueOf;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private void m704(String str) {
        int i = f517 + 31;
        f518 = i % 128;
        try {
            if (i % 2 == 0) {
                this.f524.put(ik.ヮ, str);
                throw null;
            }
            this.f524.put(ik.ヮ, str);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private void m706(String str) {
        int i = f518 + 25;
        f517 = i % 128;
        int i2 = i % 2;
        try {
            this.f524.put(ik.リ, str);
            int i3 = f518 + 67;
            f517 = i3 % 128;
            int i4 = i3 % 2;
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private void m708(String str) {
        int i = f517 + 21;
        f518 = i % 128;
        try {
            if (!(i % 2 != 0)) {
                this.f524.put(ik.ゥ, str);
                throw null;
            }
            this.f524.put(ik.ゥ, str);
            int i2 = f517 + 35;
            f518 = i2 % 128;
            if ((i2 % 2 == 0 ? 'G' : '6') == '6') {
            } else {
                throw null;
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private void m710(String str) {
        int i = f518 + 71;
        f517 = i % 128;
        try {
            if ((i % 2 != 0 ? 'V' : '0') != 'V') {
                this.f524.put(ik.っ, str);
            } else {
                this.f524.put(ik.っ, str);
                throw null;
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m712(String str) {
        int i = f517 + 57;
        f518 = i % 128;
        int i2 = i % 2;
        m723(str, this.f525);
        int i3 = f517 + 17;
        f518 = i3 % 128;
        if ((i3 % 2 == 0 ? '=' : 'G') == 'G') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m715(String str) {
        int i = f517 + 43;
        f518 = i % 128;
        int i2 = i % 2;
        m723(str, this.f528);
        int i3 = f517 + 11;
        f518 = i3 % 128;
        if ((i3 % 2 == 0 ? (char) 18 : (char) 31) != 18) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m722(String str) {
        int i = f518 + 61;
        f517 = i % 128;
        int i2 = i % 2;
        m723(str, this.f529);
        int i3 = f517 + 9;
        f518 = i3 % 128;
        if ((i3 % 2 == 0 ? (char) 7 : 'E') != 7) {
            return;
        }
        int i4 = 75 / 0;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m728(List<String> list) {
        int i = f518 + 3;
        f517 = i % 128;
        int i2 = i % 2;
        m717(list, this.f529);
        int i3 = f517 + R$styleable.AppCompatTheme_windowMinWidthMinor;
        f518 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m731(String str) {
        int i = f518 + 19;
        f517 = i % 128;
        if ((i % 2 != 0 ? (char) 5 : 'D') != 5) {
            m723(str, this.f527);
        } else {
            m723(str, this.f527);
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m713(List<String> list) {
        int i = f517 + 19;
        f518 = i % 128;
        int i2 = i % 2;
        m717(list, this.f525);
        int i3 = f518 + 89;
        f517 = i3 % 128;
        if ((i3 % 2 != 0 ? '!' : 'F') != 'F') {
            int i4 = 84 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m716(List<String> list) {
        int i = f517 + 77;
        f518 = i % 128;
        int i2 = i % 2;
        m717(list, this.f528);
        int i3 = f517 + 47;
        f518 = i3 % 128;
        if (i3 % 2 != 0) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m724(List<String> list) {
        int i = f518 + 5;
        f517 = i % 128;
        int i2 = i % 2;
        m717(list, this.f526);
        int i3 = f517 + R$styleable.AppCompatTheme_windowActionBar;
        f518 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m727(String str) {
        int i = f517 + R$styleable.AppCompatTheme_tooltipFrameBackground;
        f518 = i % 128;
        int i2 = i % 2;
        m723(str, this.f526);
        int i3 = f517 + 63;
        f518 = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m732(List<String> list) {
        int i = f518 + 29;
        f517 = i % 128;
        if ((i % 2 != 0 ? (char) 29 : 'N') != 29) {
            m717(list, this.f527);
        } else {
            m717(list, this.f527);
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m718(JSONObject jSONObject) {
        int i = f517 + 31;
        f518 = i % 128;
        boolean z = i % 2 == 0;
        this.f524 = kc.ｋ(jSONObject);
        if (z) {
            int i2 = 62 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m721(hn hnVar) {
        int i = f517 + 9;
        int i2 = i % 128;
        f518 = i2;
        if (!(i % 2 != 0)) {
            throw null;
        }
        if (hnVar != null) {
            int i3 = i2 + 53;
            f517 = i3 % 128;
            if ((i3 % 2 != 0 ? 'I' : (char) 22) == 'I') {
                this.f522 = hnVar;
                throw null;
            }
            this.f522 = hnVar;
        }
        int i4 = i2 + 93;
        f517 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m726(hn hnVar) {
        if (hnVar != null) {
            int i = f518 + 39;
            f517 = i % 128;
            boolean z = i % 2 == 0;
            this.f523 = hnVar;
            if (!z) {
                throw null;
            }
        }
        int i2 = f517 + R$styleable.AppCompatTheme_switchStyle;
        f518 = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m729(byte b, String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (i.ﻏ) {
            char[] cArr2 = f520;
            char c = f521;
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

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    private JSONObject m694() {
        char c;
        boolean z;
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        try {
            hn hnVar = this.f523;
            if (hnVar != null) {
                c = '$';
            } else {
                c = '*';
            }
            if (c == '$') {
                jSONObjectJsonObjectInit.put(ik.爫, hnVar.ﾇ());
            }
            hn hnVar2 = this.f522;
            if (hnVar2 != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                jSONObjectJsonObjectInit.put(ik.ヶ, hnVar2.ﾇ());
            }
            if (this.f525.size() > 0) {
                jSONObjectJsonObjectInit.put(ik.丫, new JSONArray((Collection) this.f525));
                int i = f517 + 51;
                f518 = i % 128;
                int i2 = i % 2;
            }
            if (this.f528.size() > 0) {
                jSONObjectJsonObjectInit.put(ik.ゥ, new JSONArray((Collection) this.f528));
            }
            if (this.f527.size() > 0) {
                jSONObjectJsonObjectInit.put(ik.っ, new JSONArray((Collection) this.f527));
            }
            if (this.f529.size() > 0) {
                jSONObjectJsonObjectInit.put(ik.ヮ, new JSONArray((Collection) this.f529));
            }
            if (this.f526.size() > 0) {
                jSONObjectJsonObjectInit.put(ik.リ, new JSONArray((Collection) this.f526));
            }
            if (this.f524.length() > 0) {
                jSONObjectJsonObjectInit.putOpt(ik.乁, this.f524.toString());
                int i3 = f517 + 99;
                f518 = i3 % 128;
                int i4 = i3 % 2;
            }
        } catch (JSONException unused) {
        }
        return jSONObjectJsonObjectInit;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m717(List<String> list, List<String> list2) {
        int i = f518 + 67;
        f517 = i % 128;
        if (i % 2 != 0) {
            try {
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!(list == null)) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                int i2 = f518 + 81;
                f517 = i2 % 128;
                if (i2 % 2 != 0) {
                    m723(it.next(), list2);
                    int i3 = 57 / 0;
                } else {
                    m723(it.next(), list2);
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:161:0x050b */
    /* JADX WARN: Code duplicated, block: B:7:0x0048 */
    @Override // com.ironsource.adqualitysdk.sdk.i.ck
    /* JADX INFO: renamed from: ﾇ */
    public final Object mo523(String str, List<Object> list, ch chVar) {
        byte b;
        switch (str.hashCode()) {
            case -1836320845:
                if (!str.equals(m729((byte) (TextUtils.lastIndexOf("", '0') + R$styleable.AppCompatTheme_viewInflaterClass), "\u0012\n\u0012\b\u0000\t\u0007\b\u0003\u0006\u0007\u0005", TextUtils.getOffsetAfter("", 0) + 12).intern())) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case -1833890347:
                if (!str.equals(m729((byte) (49 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), "\u0012\n\u000b\u0017\u0014\u0011\u0001\u0002\t\u0007\u009d", 11 - View.resolveSize(0, 0)).intern())) {
                    b = -1;
                } else {
                    b = 9;
                }
                break;
            case -1803337567:
                if (!str.equals(m729((byte) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 63), "\u000b\u0000\u0001\f\r\u000e\n\u0013\b\u000b\t\u0007\b\u0004\u0000\t\u0007\b¥", (ViewConfiguration.getPressedStateDuration() >> 16) + 19).intern())) {
                    b = -1;
                } else {
                    int i = f517 + 77;
                    f518 = i % 128;
                    b = i % 2 != 0 ? (byte) 27 : (byte) 43;
                }
                break;
            case -1712168770:
                if (!str.equals(m729((byte) ((Process.myPid() >> 22) + 38), "\u0012\n\u000b\u0017\t\u0002\r\u0007\u0007\u0005\u0099", (ViewConfiguration.getTouchSlop() >> 8) + 11).intern())) {
                    b = -1;
                } else {
                    int i2 = f517 + 39;
                    f518 = i2 % 128;
                    int i3 = i2 % 2;
                    b = 14;
                }
                break;
            case -1409157227:
                if (!str.equals(m729((byte) (54 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), "\u0001\u0002\u0003\u0004\u0000\t\u0007\b\u0003\u0006\u0007\u0005¨", Color.rgb(0, 0, 0) + 16777229).intern())) {
                    b = -1;
                } else {
                    int i4 = f517 + 5;
                    f518 = i4 % 128;
                    int i5 = i4 % 2;
                    b = 0;
                }
                break;
            case -1362450249:
                if (!str.equals(m719(true, new int[]{192, 15, R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle, 3}, "\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001").intern())) {
                    b = -1;
                } else {
                    b = 33;
                }
                break;
            case -1273813711:
                if (!str.equals(m719(true, new int[]{91, 17, 0, 0}, "\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000").intern())) {
                    b = -1;
                } else {
                    b = 23;
                }
                break;
            case -1249364341:
                if (!str.equals(m719(false, new int[]{180, 6, 30, 2}, "\u0001\u0001\u0001\u0000\u0001\u0000").intern())) {
                    b = -1;
                } else {
                    int i6 = f518 + 33;
                    f517 = i6 % 128;
                    b = i6 % 2 == 0 ? (byte) 31 : (byte) 60;
                }
                break;
            case -1245993915:
                if ((str.equals(m729((byte) (124 - (ViewConfiguration.getTapTimeout() >> 16)), "\u0001\u0002\u0001\u0016\u0014\u0011\u0001\u0002\t\u0007\b\u0004\u0000\t\u0007\bá", 18 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern()) ? (char) 16 : '\t') == 16) {
                    b = 22;
                } else {
                    b = -1;
                }
                break;
            case -1190960472:
                if (!(str.equals(m719(false, new int[]{159, 21, 167, 15}, "\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001").intern()) ? false : true)) {
                    b = 29;
                } else {
                    b = -1;
                }
                break;
            case -1099149698:
                if (!(str.equals(m729((byte) ((Process.myPid() >> 22) + 53), "\u0001\u0002\u0001\f\r\u000e\n\u0013\b\u000b\u000b\t\u0000\u0010\u0001\u0011\u0010\u0002\u0013\u000f\u0015\u0000", 22 - (Process.myTid() >> 22)).intern()))) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case -1091371232:
                if (!str.equals(m729((byte) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 33), "\u0012\n\u0012\b\u0000\t\u0007\b\u0003\u0006\u0007\u0005\u0094", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 13).intern())) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            case -1016025794:
                if (!str.equals(m729((byte) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + R$styleable.AppCompatTheme_windowMinWidthMinor), "\u0012\n\u000b\u0017\u0014\u0011\u0001\u0002\t\u0007\u0005\u000e", TextUtils.getCapsMode("", 0, 0) + 12).intern())) {
                    b = -1;
                } else {
                    b = 10;
                }
                break;
            case -924327250:
                if (!str.equals(m729((byte) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 88), "\u0012\n\u000e\f\r\u000e\n\u0013\b\u000b\t\u0007\u0005\u000e", 14 - View.getDefaultSize(0, 0)).intern())) {
                    b = -1;
                } else {
                    b = 12;
                }
                break;
            case -905814529:
                if (!str.equals(m719(false, new int[]{186, 6, 54, 3}, "\u0000\u0001\u0001\u0001\u0000\u0001").intern())) {
                    b = -1;
                } else {
                    b = 32;
                }
                break;
            case -890333697:
                if (!(str.equals(m719(true, new int[]{35, 15, 62, 0}, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000").intern()))) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case -887729623:
                if (!str.equals(m719(false, new int[]{0, 12, R$styleable.AppCompatTheme_windowFixedWidthMinor, 0}, "\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001").intern())) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case -869156349:
                if (!str.equals(m729((byte) (KeyEvent.normalizeMetaState(0) + R$styleable.AppCompatTheme_windowActionModeOverlay), "\u0003\u0000\u0014\u000e\u0002\u000e", 5 - TextUtils.lastIndexOf("", '0', 0, 0)).intern())) {
                    b = -1;
                } else {
                    b = 34;
                }
                break;
            case -747967915:
                if (!str.equals(m729((byte) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + R$styleable.AppCompatTheme_windowMinWidthMinor), "\u0012\n\u000b\u0017\t\u0002\r\u0007\u0007\u0005", 10 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern())) {
                    b = -1;
                } else {
                    b = 13;
                }
                break;
            case -333660891:
                if ((str.equals(m729((byte) (33 - (ViewConfiguration.getTouchSlop() >> 8)), "\u0001\u0002\u0003\u0016\u0012\u000b\u0002\u0000\t\u0007\b\u0004\u0000\t\u0007\b\u0086", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 17).intern()) ? (char) 24 : 'C') == 'C') {
                    b = -1;
                } else {
                    int i7 = f517 + R$styleable.AppCompatTheme_textAppearanceListItemSmall;
                    f518 = i7 % 128;
                    int i8 = i7 % 2;
                    b = 24;
                }
                break;
            case -259609707:
                if (!str.equals(m719(false, new int[]{140, 19, 0, 7}, "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001").intern())) {
                    b = -1;
                } else {
                    b = 28;
                }
                break;
            case -140869031:
                if (!str.equals(m729((byte) (Drawable.resolveOpacity(0, 0) + 83), "\u0001\u0002\u0003\u0004\u0000\t\u0007\b\u0003\u0006\u0007\u0005\u0004\u0000\u0006\u0007\u0006\u0002", (ViewConfiguration.getTouchSlop() >> 8) + 18).intern())) {
                    b = -1;
                } else {
                    b = 20;
                }
                break;
            case 20418827:
                if (!str.equals(m729((byte) (87 - View.combineMeasuredStates(0, 0)), "\u000b\u0000\u0004\f\u000b\u0006\u0011\u0000\u0011\u0012\u0003\u0010\u000f\u0018¼", (ViewConfiguration.getFadingEdgeLength() >> 16) + 15).intern())) {
                    b = -1;
                } else {
                    b = 17;
                }
                break;
            case 108267695:
                if (!str.equals(m719(false, new int[]{R$styleable.AppCompatTheme_textAppearanceSearchResultTitle, 16, 0, 0}, "\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000").intern())) {
                    b = -1;
                } else {
                    b = 25;
                }
                break;
            case 177098421:
                if (!(str.equals(m719(false, new int[]{63, 11, 4, 0}, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000").intern()))) {
                    b = -1;
                } else {
                    b = 15;
                }
                break;
            case 213978610:
                if (!str.equals(m729((byte) ((ViewConfiguration.getPressedStateDuration() >> 16) + 86), "\u000b\u0000\u0001\f\r\u000e\n\u0013\b\u000b\u000b\t\u0000\u0010\u0001\u0011\u0010\u0002\u0013\u000f\u0015\u0000", 22 - View.MeasureSpec.getSize(0)).intern())) {
                    b = -1;
                } else {
                    int i9 = f518 + R$styleable.AppCompatTheme_textColorSearchUrl;
                    f517 = i9 % 128;
                    b = i9 % 2 == 0 ? (byte) 18 : (byte) 47;
                }
                break;
            case 779164621:
                if (!str.equals(m729((byte) (84 - Color.argb(0, 0, 0, 0)), "\u000b\u0000\u0003\u0004\u0000\t\u0007\b\u0003\u0006\u0007\u0005\u0004\u0000\u0006\u0007\u0006\u0002", ((Process.getThreadPriority(0) + 20) >> 6) + 18).intern())) {
                    b = -1;
                } else {
                    int i10 = f517 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
                    f518 = i10 % 128;
                    b = i10 % 2 != 0 ? (byte) 19 : (byte) 81;
                }
                break;
            case 801466981:
                if ((str.equals(m719(false, new int[]{50, 13, 16, 0}, "\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000").intern()) ? '(' : 'F') == 'F') {
                    b = -1;
                } else {
                    b = 11;
                }
                break;
            case 1195083870:
                if (!str.equals(m729((byte) (104 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), "\u0012\n\u0012\u0003\u0012\u000b\u0002\u0000\t\u0007\u0005\u000e", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 12).intern())) {
                    b = -1;
                } else {
                    b = 16;
                }
                break;
            case 1323380041:
                if ((str.equals(m719(true, new int[]{12, 12, 9, 0}, "\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000").intern()) ? 'N' : ';') == 'N') {
                    b = 2;
                } else {
                    b = -1;
                }
                break;
            case 1340011123:
                if ((str.equals(m719(true, new int[]{24, 11, 0, 2}, "\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001").intern()) ? 'L' : 'H') == 'H') {
                    b = -1;
                } else {
                    int i11 = f518 + 75;
                    f517 = i11 % 128;
                    if (i11 % 2 == 0) {
                        b = 3;
                    } else {
                        b = 4;
                    }
                }
                break;
            case 1345250484:
                if ((str.equals(m729((byte) (56 - View.combineMeasuredStates(0, 0)), "\u000b\u0000\u0004\f\u000b\u0006\u0011\u0000\u0011\u0012\u0002\u0004\u0000\t\u0007\b\u0004\u0015\u000e\u0000¦", 21 - View.getDefaultSize(0, 0)).intern()) ? (char) 22 : '\f') == '\f') {
                    b = -1;
                } else {
                    b = 30;
                }
                break;
            case 1939710523:
                if (!str.equals(m719(true, new int[]{R$styleable.AppCompatTheme_windowMinWidthMajor, 16, 0, 0}, "\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000").intern())) {
                    b = -1;
                } else {
                    b = 26;
                }
                break;
            case 2108820561:
                if (!str.equals(m719(true, new int[]{74, 17, 29, 0}, "\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0000").intern())) {
                    b = -1;
                } else {
                    b = 21;
                }
                break;
            case 2109208793:
                if (!str.equals(m729((byte) (73 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), "\u0001\u0002\u0001\f\r\u000e\n\u0013\b\u000b\t\u0007\u0005\u000e", 14 - (Process.myTid() >> 22)).intern())) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return m730();
            case 1:
                return m725();
            case 2:
                return m714();
            case 3:
                return m720();
            case 4:
                List<String> listM711 = m711();
                int i12 = f517 + 91;
                f518 = i12 % 128;
                if (i12 % 2 != 0) {
                    return listM711;
                }
                try {
                    throw null;
                } catch (Throwable th) {
                    throw th;
                }
            case 5:
                return Integer.valueOf(m707().ﾇ());
            case 6:
                return Integer.valueOf(m709().ﾇ());
            case 7:
                m712((String) cz.m633(list, 0, String.class));
                return null;
            case 8:
                m713((List<String>) cz.m633(list, 0, List.class));
                return null;
            case 9:
                m715((String) cz.m633(list, 0, String.class));
                return null;
            case 10:
                m716((List<String>) cz.m633(list, 0, List.class));
                return null;
            case 11:
                m731((String) cz.m633(list, 0, String.class));
                return null;
            case 12:
                m732((List<String>) cz.m633(list, 0, List.class));
                return null;
            case 13:
                m722((String) cz.m633(list, 0, String.class));
                return null;
            case 14:
                m728((List<String>) cz.m633(list, 0, List.class));
                return null;
            case 15:
                m727((String) cz.m633(list, 0, String.class));
                return null;
            case 16:
                m724((List<String>) cz.m633(list, 0, List.class));
                return null;
            case 17:
                m726(hn.ﾇ(((Integer) cz.m633(list, 0, Integer.class)).intValue()));
                return null;
            case 18:
                m721(hn.ﾇ(((Integer) cz.m633(list, 0, Integer.class)).intValue()));
                return null;
            case 19:
                m702((String) cz.m633(list, 0, String.class));
                return null;
            case 20:
                String strM705 = m705();
                int i13 = f518 + 97;
                f517 = i13 % 128;
                int i14 = i13 % 2;
                return strM705;
            case 21:
                m708((String) cz.m633(list, 0, String.class));
                return null;
            case 22:
                return m703();
            case 23:
                m706((String) cz.m633(list, 0, String.class));
                return null;
            case 24:
                return m701();
            case 25:
                m704((String) cz.m633(list, 0, String.class));
                return null;
            case 26:
                return m697();
            case 27:
                m710((String) cz.m633(list, 0, String.class));
                return null;
            case 28:
                return m696();
            case 29:
                return m695();
            case 30:
                m718((JSONObject) cz.m633(list, 0, JSONObject.class));
                return null;
            case 31:
                return m698();
            case 32:
                m699((String) cz.m633(list, 0, String.class));
                return null;
            case 33:
                return m700();
            case 34:
                return m694();
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private String m698() {
        int i = f518 + 17;
        f517 = i % 128;
        if (i % 2 != 0) {
            this.f524.optString(ik.Ⅽ);
            throw null;
        }
        String strOptString = this.f524.optString(ik.Ⅽ);
        int i2 = f517 + R$styleable.AppCompatTheme_toolbarStyle;
        f518 = i2 % 128;
        if (i2 % 2 != 0) {
            return strOptString;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private String m701() {
        String strOptString;
        int i = f518 + 33;
        f517 = i % 128;
        if ((i % 2 != 0 ? 'A' : (char) 27) != 27) {
            strOptString = this.f524.optString(ik.リ);
            int i2 = 70 / 0;
        } else {
            strOptString = this.f524.optString(ik.リ);
        }
        int i3 = f518 + 75;
        f517 = i3 % 128;
        int i4 = i3 % 2;
        return strOptString;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static void m723(String str, List<String> list) {
        int i = f518 + 73;
        f517 = i % 128;
        if (i % 2 == 0) {
            if ((list != null) && !TextUtils.isEmpty(str)) {
                int i2 = f518 + 91;
                f517 = i2 % 128;
                int i3 = i2 % 2;
                if (list.contains(str)) {
                    return;
                }
                list.add(str);
                return;
            }
            return;
        }
        try {
            throw null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m719(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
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
            System.arraycopy(f519, i, cArr, 0, i2);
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
}
