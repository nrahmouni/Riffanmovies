package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class dn {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f575 = 154;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f576 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f577;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private String f578;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f579;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private ISAdQualityAdType f580;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private List<String> f581;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private JSONObject f582;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String f583;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final List<String> m790() {
        List<String> list;
        int i = f576;
        int i2 = i + 53;
        f577 = i2 % 128;
        if (!(i2 % 2 == 0)) {
            list = this.f581;
            int i3 = 39 / 0;
        } else {
            list = this.f581;
        }
        int i4 = i + 51;
        f577 = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m785(int i, int i2, int i3, String str, boolean z) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (b.ﻛ) {
            char[] cArr2 = new char[i2];
            b.ｋ = 0;
            while (true) {
                int i4 = b.ｋ;
                if (i4 >= i2) {
                    break;
                }
                b.ﻐ = cArr[i4];
                cArr2[b.ｋ] = (char) (b.ﻐ + i3);
                int i5 = b.ｋ;
                cArr2[i5] = (char) (cArr2[i5] - f575);
                b.ｋ = i5 + 1;
            }
            if (i > 0) {
                b.ﾇ = i;
                char[] cArr3 = new char[i2];
                System.arraycopy(cArr2, 0, cArr3, 0, i2);
                int i6 = b.ﾇ;
                System.arraycopy(cArr3, 0, cArr2, i2 - i6, i6);
                int i7 = b.ﾇ;
                System.arraycopy(cArr3, i7, cArr2, 0, i2 - i7);
            }
            if (z) {
                char[] cArr4 = new char[i2];
                b.ｋ = 0;
                while (true) {
                    int i8 = b.ｋ;
                    if (i8 >= i2) {
                        break;
                    }
                    cArr4[i8] = cArr2[(i2 - i8) - 1];
                    b.ｋ = i8 + 1;
                }
                cArr2 = cArr4;
            }
            str2 = new String(cArr2);
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final String m786() {
        int i = f576 + 91;
        int i2 = i % 128;
        f577 = i2;
        if (!(i % 2 == 0)) {
            throw null;
        }
        String str = this.f578;
        int i3 = i2 + 55;
        f576 = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final ISAdQualityAdType m787() {
        int i = f577;
        int i2 = i + 83;
        f576 = i2 % 128;
        int i3 = i2 % 2;
        ISAdQualityAdType iSAdQualityAdType = this.f580;
        int i4 = i + 97;
        f576 = i4 % 128;
        if (!(i4 % 2 == 0)) {
            return iSAdQualityAdType;
        }
        int i5 = 27 / 0;
        return iSAdQualityAdType;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m788() {
        int i = f577;
        int i2 = i + 85;
        f576 = i2 % 128;
        int i3 = i2 % 2;
        String str = this.f579;
        int i4 = i + 15;
        f576 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String m789() {
        int i = f576 + 31;
        f577 = i % 128;
        if ((i % 2 != 0 ? '\\' : '-') == '-') {
            return this.f583;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final JSONObject m791() {
        int i = f576 + 29;
        f577 = i % 128;
        if ((i % 2 != 0 ? '9' : '$') != '9') {
            return this.f582;
        }
        throw null;
    }

    public dn(JSONObject jSONObject) {
        this.f580 = ISAdQualityAdType.UNKNOWN;
        this.f579 = dw.m840(jSONObject.optString(m785(-TextUtils.lastIndexOf("", '0', 0, 0), 4 - View.MeasureSpec.makeMeasureSpec(0, 0), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 266, "\ufff5\u0004\t\u0000", false).intern()));
        String strM840 = dw.m840(jSONObject.optString(m785(ExpandableListView.getPackedPositionGroup(0L) + 2, (Process.myPid() >> 22) + 6, 255 - TextUtils.lastIndexOf("", '0', 0, 0), "\ufffe\ufffb\uffff\n\u0013￮", true).intern()));
        if (!TextUtils.isEmpty(strM840)) {
            this.f580 = ISAdQualityAdType.fromInt(Integer.parseInt(strM840));
        }
        this.f582 = jSONObject.optJSONObject(m785(6 - Gravity.getAbsoluteGravity(0, 0), ExpandableListView.getPackedPositionGroup(0L) + 6, Color.argb(0, 0, 0, 0) + 261, "\b\u0002\ufff6\u0007\ufff6\u0005", true).intern());
        this.f581 = kc.ﻛ(jSONObject, m785(3 - TextUtils.getOffsetAfter("", 0), Gravity.getAbsoluteGravity(0, 0) + 10, TextUtils.getOffsetBefore("", 0) + 261, "\t\ufff8\ufff6\b\ufffa\ufffe\t\ufffe\u000b\ufffe", true).intern(), new ArrayList());
        this.f583 = dw.m840(jSONObject.optString(m785(View.resolveSize(0, 0) + 1, 11 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), Gravity.getAbsoluteGravity(0, 0) + 259, "\t\r\u0000￼\u000e\uffdd\u0000\u0003\u000b￼", false).intern()));
        this.f578 = dw.m840(jSONObject.optString(m785(1 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 14 - Color.alpha(0), 258 - View.getDefaultSize(0, 0), "\n\u000f�\ufffa￮\u0001�\u000f\u000b\uffdf�\f\f�", false).intern()));
    }
}
