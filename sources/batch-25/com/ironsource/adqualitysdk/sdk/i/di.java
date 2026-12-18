package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.io.UnsupportedEncodingException;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class di extends cz implements ck {

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    private static int f530 = 1;

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    private static boolean f531 = true;

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    private static int f532 = 0;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static int f535 = 129;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static boolean f536 = true;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private String f537;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private String f538;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private String f539;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private String f540;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private String f541;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private String f542;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private String f543;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f544;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f545;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f546;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f547;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String f548;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static char[] f534 = {244, 230, 245, 194, 229, 202, 232, 196, 226, 238, 241, 234, 239, 213, 250, 243, 247, 200, 240, 246, 197, 195, 209, 228};

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    private static int[] f533 = {397840558, -848912179, -1161627843, -1440092716, 101894395, 1037589517, 946665512, -1717674113, -1294099560, 1802945914, 1337466841, 1785425051, -235973602, -422241588, 512745907, 959406423, -651906807, -29446400};

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private void m735(String str) {
        int i = f530 + 31;
        f532 = i % 128;
        char c = i % 2 != 0 ? '4' : '@';
        this.f538 = str;
        if (c == '@') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private void m737(String str) {
        int i = f532 + 21;
        int i2 = i % 128;
        f530 = i2;
        int i3 = i % 2;
        this.f537 = str;
        int i4 = i2 + 63;
        f532 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private void m739(String str) {
        int i = f530 + 61;
        f532 = i % 128;
        char c = i % 2 != 0 ? '[' : '\r';
        this.f543 = str;
        if (c != '\r') {
            int i2 = 33 / 0;
        }
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private String m740() {
        int i = f532;
        int i2 = i + 81;
        f530 = i2 % 128;
        int i3 = i2 % 2;
        String str = this.f543;
        int i4 = i + 89;
        f530 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private void m743(String str) {
        int i = f530 + R$styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
        int i2 = i % 128;
        f532 = i2;
        int i3 = i % 2;
        this.f541 = str;
        int i4 = i2 + R$styleable.AppCompatTheme_switchStyle;
        f530 = i4 % 128;
        if ((i4 % 2 == 0 ? '\n' : '<') == '<') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private void m745(String str) {
        int i = f532 + 71;
        int i2 = i % 128;
        f530 = i2;
        int i3 = i % 2;
        this.f539 = str;
        int i4 = i2 + 57;
        f532 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private String m746() {
        int i = f532 + 85;
        int i2 = i % 128;
        f530 = i2;
        int i3 = i % 2;
        String str = this.f539;
        int i4 = i2 + 75;
        f532 = i4 % 128;
        if (!(i4 % 2 != 0)) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m750(String str) {
        int i = f530;
        int i2 = i + 55;
        f532 = i2 % 128;
        int i3 = i2 % 2;
        this.f544 = str;
        int i4 = i + 61;
        f532 = i4 % 128;
        if (i4 % 2 == 0) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m752(String str) {
        int i = f530 + 9;
        int i2 = i % 128;
        f532 = i2;
        boolean z = i % 2 == 0;
        this.f546 = str;
        if (!z) {
            throw null;
        }
        int i3 = i2 + 21;
        f530 = i3 % 128;
        if (!(i3 % 2 == 0)) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m754(String str) {
        int i = f530;
        int i2 = i + R$styleable.AppCompatTheme_toolbarStyle;
        f532 = i2 % 128;
        int i3 = i2 % 2;
        this.f547 = str;
        int i4 = i + 85;
        f532 = i4 % 128;
        if ((i4 % 2 != 0 ? (char) 6 : 'K') == 'K') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m757(String str) {
        int i = f530 + 41;
        int i2 = i % 128;
        f532 = i2;
        int i3 = i % 2;
        this.f545 = str;
        int i4 = i2 + 1;
        f530 = i4 % 128;
        if ((i4 % 2 == 0 ? '\"' : '2') != '\"') {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String m758() {
        int i = f530 + 67;
        int i2 = i % 128;
        f532 = i2;
        int i3 = i % 2;
        String str = this.f547;
        int i4 = i2 + 55;
        f530 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private Object m733() {
        String str;
        int i = f530;
        int i2 = i + 73;
        f532 = i2 % 128;
        if (!(i2 % 2 != 0)) {
            str = this.f537;
        } else {
            str = this.f537;
            int i3 = 56 / 0;
        }
        int i4 = i + 63;
        f532 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private Object m734() {
        int i = f532 + 49;
        int i2 = i % 128;
        f530 = i2;
        int i3 = i % 2;
        String str = this.f538;
        int i4 = i2 + 37;
        f532 = i4 % 128;
        if ((i4 % 2 != 0 ? (char) 23 : 'Z') != 23) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private JSONObject m736() {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        try {
            jSONObjectJsonObjectInit.putOpt(ik.K, this.f545);
            jSONObjectJsonObjectInit.putOpt(ik.Ↄ, this.f547);
            jSONObjectJsonObjectInit.putOpt(ik.ト, this.f548);
            jSONObjectJsonObjectInit.putOpt(ik.へ, this.f546);
            jSONObjectJsonObjectInit.putOpt(ik.く, this.f539);
            jSONObjectJsonObjectInit.putOpt(ik.Ύ, this.f543);
            jSONObjectJsonObjectInit.putOpt(ik.Ⅽ, this.f540);
            jSONObjectJsonObjectInit.putOpt(ik.Ὺ, this.f541);
            jSONObjectJsonObjectInit.putOpt(ik.Ῠ, this.f542);
            int i = f530 + 37;
            f532 = i % 128;
            int i2 = i % 2;
        } catch (JSONException unused) {
        }
        return jSONObjectJsonObjectInit;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private String m738() {
        int i = f532 + 99;
        int i2 = i % 128;
        f530 = i2;
        int i3 = i % 2;
        String str = this.f540;
        int i4 = i2 + 73;
        f532 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private void m741(String str) {
        int i = f532 + 45;
        f530 = i % 128;
        boolean z = i % 2 == 0;
        this.f540 = str;
        if (!z) {
            return;
        }
        int i2 = 21 / 0;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private String m742() {
        int i = f532 + 15;
        f530 = i % 128;
        if (i % 2 != 0) {
            return this.f542;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private String m744() {
        int i = f532;
        int i2 = i + 3;
        f530 = i2 % 128;
        if ((i2 % 2 == 0 ? (char) 6 : '5') != '5') {
            throw null;
        }
        String str = this.f541;
        int i3 = i + 85;
        f530 = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private void m747(String str) {
        int i = f530 + 11;
        int i2 = i % 128;
        f532 = i2;
        int i3 = i % 2;
        this.f542 = str;
        int i4 = i2 + R$styleable.AppCompatTheme_tooltipFrameBackground;
        f530 = i4 % 128;
        if (i4 % 2 != 0) {
        } else {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Object m748() {
        int i = f530;
        int i2 = i + 73;
        f532 = i2 % 128;
        int i3 = i2 % 2;
        String str = this.f544;
        int i4 = i + R$styleable.AppCompatTheme_tooltipFrameBackground;
        f532 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String m751() {
        int i = f532;
        int i2 = i + 1;
        f530 = i2 % 128;
        int i3 = i2 % 2;
        String str = this.f546;
        int i4 = i + 11;
        f530 = i4 % 128;
        if ((i4 % 2 == 0 ? 'K' : ' ') == ' ') {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String m753() {
        int i = f532;
        int i2 = i + 33;
        f530 = i2 % 128;
        int i3 = i2 % 2;
        String str = this.f548;
        int i4 = i + 21;
        f530 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String m755() {
        int i = f530 + 11;
        f532 = i % 128;
        if ((i % 2 != 0 ? 'Y' : 'P') == 'P') {
            return this.f545;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m759(String str) {
        int i = f530 + 93;
        f532 = i % 128;
        boolean z = i % 2 != 0;
        this.f548 = str;
        if (!z) {
            return;
        }
        int i2 = 53 / 0;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m749(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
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
            char[] cArr2 = f534;
            int i2 = f535;
            if (f531) {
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
            if (f536) {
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:121:0x0378 */
    /* JADX WARN: Code duplicated, block: B:76:0x0236 */
    /* JADX WARN: Code duplicated, block: B:89:0x029a */
    @Override // com.ironsource.adqualitysdk.sdk.i.ck
    /* JADX INFO: renamed from: ﾇ */
    public final Object mo523(String str, List<Object> list, ch chVar) {
        char c = 20;
        byte b = 4;
        switch (str.hashCode()) {
            case -2118395364:
                if (!(str.equals(m756(new int[]{-873420173, 400624176, -947134727, -226909319, -1959547893, 373659894, 1180682315, 1222322753}, 15 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern()))) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case -2061646392:
                if (!str.equals(m756(new int[]{461325782, 506929187, 1805599014, -262086264, -1166170850, 1809721263}, 12 - Color.argb(0, 0, 0, 0)).intern())) {
                    b = -1;
                } else {
                    b = 12;
                }
                break;
            case -1670022962:
                if (!str.equals(m749(null, null, 127 - KeyEvent.keyCodeFromString(""), "\u0082\u0098\u008c\u0090\u0097\u0085\u008c\u0096\u0083\u0082\u0081").intern())) {
                    b = -1;
                } else {
                    int i = f530 + 35;
                    f532 = i % 128;
                    if ((i % 2 == 0 ? (byte) 44 : (byte) 4) == 44) {
                        b = c;
                    } else {
                        b = 19;
                    }
                }
                break;
            case -1616003519:
                if (str.equals(m749(null, null, View.combineMeasuredStates(0, 0) + 127, "\u0085\u0086\u008d\u0087\u008c\u0089\u008b\u008a\u0089\u0088\u0083\u0082\u0087").intern())) {
                    int i2 = f530 + 23;
                    f532 = i2 % 128;
                    int i3 = i2 % 2;
                    b = 3;
                } else {
                    b = -1;
                }
                break;
            case -1585083924:
                if (!str.equals(m756(new int[]{-1050643501, -385484475, -2136998993, 361159327, -1591683144, -81113869, 395546882, 1097352602}, (ViewConfiguration.getLongPressTimeout() >> 16) + 15).intern())) {
                    b = -1;
                }
                break;
            case -1581443134:
                if (!str.equals(m756(new int[]{1274375636, 1190635014, 394805557, -16095904, 1425663865, 946071185}, 11 - Drawable.resolveOpacity(0, 0)).intern())) {
                    b = -1;
                } else {
                    int i4 = f532 + 33;
                    f530 = i4 % 128;
                    int i5 = i4 % 2;
                    b = 21;
                }
                break;
            case -1448564938:
                if (str.equals(m756(new int[]{1872960804, -759305950, 878784034, -691517192, 1698479678, -1133337273, 1289711346, 1552930602}, (ViewConfiguration.getJumpTapTimeout() >> 16) + 16).intern())) {
                    b = 19;
                } else {
                    b = -1;
                }
                break;
            case -1295434132:
                if (!str.equals(m756(new int[]{2102241913, -2098393844, -18700257, -464139778, 765647368, 601575536, -2080983503, 1362187061}, (ViewConfiguration.getEdgeSlop() >> 16) + 14).intern())) {
                    b = -1;
                } else {
                    b = 22;
                }
                break;
            case -1207642840:
                if (!str.equals(m756(new int[]{-74643124, 1730628631, -947134727, -226909319, -1959547893, 373659894, 1180682315, 1222322753}, (ViewConfiguration.getFadingEdgeLength() >> 16) + 15).intern())) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case -1027873480:
                c = '\n';
                if (!str.equals(m756(new int[]{438085180, -545761096, -955011074, 1460087801, -150504466, 1948066976}, Gravity.getAbsoluteGravity(0, 0) + 10).intern())) {
                    b = -1;
                } else {
                    b = c;
                }
                break;
            case -869156349:
                if (!str.equals(m756(new int[]{390379083, 1592261478, -609342129, 1853932341}, 6 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern())) {
                    b = -1;
                } else {
                    b = 24;
                }
                break;
            case -841872307:
                if (!str.equals(m756(new int[]{-1050643501, -385484475, -2136998993, 361159327, 1504505939, -174965713, 1947922323, -2107505497}, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 13).intern())) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case -587837303:
                if (!str.equals(m756(new int[]{-1149480501, 300852659, 1991009349, -1309995733, -101391890, 888095249, 1963238311, 1350342555}, 16 - View.resolveSizeAndState(0, 0, 0)).intern())) {
                    b = -1;
                } else {
                    b = 16;
                }
                break;
            case -75693804:
                if (!(!str.equals(m749(null, null, 127 - View.combineMeasuredStates(0, 0), "\u0085\u0086\u0085\u0084\u0083\u0082\u0087").intern()))) {
                    int i6 = f532 + 93;
                    f530 = i6 % 128;
                    int i7 = i6 % 2;
                    b = 1;
                } else {
                    b = -1;
                }
                break;
            case 476302072:
                if (!(str.equals(m749(null, null, 127 - Drawable.resolveOpacity(0, 0), "\u008f\u0098\u008d\u0082\u0090\u0090\u0094\u0088\u0085\u008c\u0096\u0083\u0082\u0087").intern()) ? false : true)) {
                    b = 23;
                } else {
                    b = -1;
                }
                break;
            case 684328276:
                if (str.equals(m756(new int[]{-193855116, 1326022977, 1805599014, -262086264, -1166170850, 1809721263}, 12 - Gravity.getAbsoluteGravity(0, 0)).intern())) {
                    b = 13;
                } else {
                    b = -1;
                }
                break;
            case 1014959530:
                if (!str.equals(m749(null, null, 127 - (KeyEvent.getMaxKeyCode() >> 16), "\u0085\u0086\u008d\u0087\u008c\u0089\u008b\u008a\u0089\u0088\u008b\u0081\u0095\u0083\u0082\u0081").intern())) {
                    b = -1;
                } else {
                    int i8 = f532 + 61;
                    f530 = i8 % 128;
                    b = i8 % 2 != 0 ? (byte) 18 : (byte) 10;
                }
                break;
            case 1076166944:
                if (!str.equals(m749(null, null, 127 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), "\u0085\u0086\u0082\u0091\u008c\u0083\u0089\u0082\u0090\u0088\u0083\u0082\u0087").intern())) {
                    b = -1;
                } else {
                    b = 9;
                }
                break;
            case 1243605525:
                if (!str.equals(m749(null, null, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 128, "\u0085\u0086\u0082\u0091\u008c\u0083\u0089\u0082\u0090\u0088\u008b\u0081\u0095\u0083\u0082\u0087").intern())) {
                    b = -1;
                } else {
                    b = 17;
                }
                break;
            case 1330288580:
                if (!str.equals(m749(null, null, ((Process.getThreadPriority(0) + 20) >> 6) + 127, "\u0085\u0086\u008b\u0094\u0093\u0090\u0092\u0083\u0082\u0087").intern())) {
                    b = -1;
                } else {
                    b = 11;
                }
                break;
            case 1390601082:
                if (!str.equals(m756(new int[]{-1149480501, 300852659, -1039335724, -1486571671}, 7 - Process.getGidForName("")).intern())) {
                    b = -1;
                } else {
                    b = 14;
                }
                break;
            case 1799130848:
                if (!str.equals(m749(null, null, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + R$styleable.AppCompatTheme_windowNoTitle, "\u0082\u008b\u008f\u008e\u008d\u0087\u008c\u0089\u008b\u008a\u0089\u0088\u0083\u0082\u0087").intern())) {
                    b = -1;
                } else {
                    int i9 = f530 + 9;
                    f532 = i9 % 128;
                    int i10 = i9 % 2;
                    b = 5;
                }
                break;
            case 1850298156:
                if ((str.equals(m749(null, null, 126 - TextUtils.lastIndexOf("", '0'), "\u0085\u0086\u0082\u0091\u008c\u0083\u0089\u0082\u0090\u0088\u0083\u0082\u0081").intern()) ? '4' : 'Q') == 'Q') {
                    b = -1;
                } else {
                    int i11 = f532 + 5;
                    f530 = i11 % 128;
                    b = i11 % 2 != 0 ? (byte) 8 : (byte) 43;
                }
                break;
            case 1951713542:
                if (!str.equals(m756(new int[]{1872960804, -759305950, -1039335724, -1486571671}, 8 - View.getDefaultSize(0, 0)).intern())) {
                    b = -1;
                } else {
                    b = 15;
                }
                break;
            case 1984415776:
                if (!str.equals(m749(null, null, 126 - ExpandableListView.getPackedPositionChild(0L), "\u0085\u0086\u0085\u0084\u0083\u0082\u0081").intern())) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                m757((String) cz.m633(list, 0, String.class));
                return null;
            case 1:
                return m755();
            case 2:
                m759((String) cz.m633(list, 0, String.class));
                return null;
            case 3:
                return m753();
            case 4:
                m750((String) cz.m633(list, 0, String.class));
                return null;
            case 5:
                return m748();
            case 6:
                m754((String) cz.m633(list, 0, String.class));
                return null;
            case 7:
                return m758();
            case 8:
                m752((String) cz.m633(list, 0, String.class));
                return null;
            case 9:
                return m751();
            case 10:
                m745((String) cz.m633(list, 0, String.class));
                return null;
            case 11:
                return m746();
            case 12:
                m739((String) cz.m633(list, 0, String.class));
                return null;
            case 13:
                return m740();
            case 14:
                m741((String) cz.m633(list, 0, String.class));
                return null;
            case 15:
                return m738();
            case 16:
                m743((String) cz.m633(list, 0, String.class));
                return null;
            case 17:
                return m744();
            case 18:
                m747((String) cz.m633(list, 0, String.class));
                int i12 = f530 + 65;
                f532 = i12 % 128;
                int i13 = i12 % 2;
                return null;
            case 19:
                return m742();
            case 20:
                m735((String) cz.m633(list, 0, String.class));
                return null;
            case 21:
                return m734();
            case 22:
                m737((String) cz.m633(list, 0, String.class));
                return null;
            case 23:
                return m733();
            case 24:
                return m736();
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m756(int[] iArr, int i) {
        String str;
        synchronized (d.ﾇ) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[iArr.length << 1];
            int[] iArr2 = (int[]) f533.clone();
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
}
