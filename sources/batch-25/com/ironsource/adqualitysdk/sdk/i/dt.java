package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.leaf.library.R$styleable;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class dt {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static boolean f630 = true;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f631 = 0;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static boolean f632 = true;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f633 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f634 = {377, 394, 383, 395, 378, 391, 380, 401, 349, 312, 392, 385, 390, 389, 381, 396, 384, 357, 397, 388, 400, 379, 398};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f635 = 280;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String[] f636;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f637;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private fq f638;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m826() {
        int i = f633;
        int i2 = i + 25;
        f631 = i2 % 128;
        if (!(i2 % 2 == 0)) {
            throw null;
        }
        String str = this.f637;
        int i3 = i + 95;
        f631 = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m823(String str, int[] iArr, int i, String str2) throws UnsupportedEncodingException {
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
            char[] cArr2 = f634;
            int i2 = f635;
            if (f632) {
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
            if (f630) {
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

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final du m825(dr drVar, cp cpVar, List<Object> list) {
        dr drVar2 = new dr(m824(cpVar, list, Arrays.asList(this.f636)), drVar.m820());
        fq fqVar = this.f638;
        if (!(fqVar != null)) {
            String str = cpVar.ﺙ();
            StringBuilder sb = new StringBuilder();
            sb.append(m823(null, null, (ViewConfiguration.getLongPressTimeout() >> 16) + 127, "\u008a\u0087\u0086\u0091\u0090\u008f\u0092").intern());
            sb.append(this.f637);
            sb.append(m823(null, null, MotionEvent.axisFromString("") + 128, "\u0088\u0087\u0086\u0085\u008a\u0094\u0094\u0093\u008d\u008a\u0084\u0081\u0091\u008a").intern());
            cq.m569(str, sb.toString(), null);
            return null;
        }
        int i = f631 + 39;
        f633 = i % 128;
        int i2 = i % 2;
        du duVarMo908 = fqVar.mo908(drVar2, cpVar);
        int i3 = f633 + 57;
        f631 = i3 % 128;
        int i4 = i3 % 2;
        return duVarMo908;
    }

    public dt(String str, String str2, JSONObject jSONObject) {
        this.f637 = dw.m840(str2);
        List list = kc.ｋ(jSONObject.optJSONArray(m823(null, null, Color.alpha(0) + 127, "\u0084\u0083\u0082\u0081").intern()), new kc.b<String>() { // from class: com.ironsource.adqualitysdk.sdk.i.dt.1
            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final /* synthetic */ Object m827(JSONArray jSONArray, int i) {
                return dw.m840(jSONArray.optString(i));
            }
        });
        String[] strArr = new String[list.size()];
        this.f636 = strArr;
        list.toArray(strArr);
        try {
            this.f638 = new ds(str, str2).ｋ(dq.m811(str, str2, jSONObject.optString(m823(null, null, 128 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), "\u0088\u0087\u0086\u0085").intern())));
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder();
            sb.append(m823(null, null, View.MeasureSpec.getMode(0) + 127, "\u008a\u0087\u0086\u0091\u0090\u008f\u008e\u008a\u0083\u008d\u008c\u0084\u0082\u0081\u008b\u008a\u0082\u0086\u0082\u0082\u0089").intern());
            sb.append(this.f637);
            cq.m569(str, sb.toString(), th);
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private Map<String, Object> m824(cp cpVar, List<Object> list, List<String> list2) {
        boolean z;
        if (list.size() != list2.size()) {
            String str = cpVar.ﺙ();
            StringBuilder sb = new StringBuilder();
            sb.append(this.f637);
            sb.append(m823(null, null, KeyEvent.getDeadChar(0, 0) + 127, "\u008a\u0087\u008f\u0090\u0096\u008f\u008b\u0095\u008f\u008a\u0087\u0086\u0091\u0090\u008f\u008e\u008a").intern());
            sb.append(list2.size());
            sb.append(m823(null, null, 127 - View.MeasureSpec.getSize(0), "\u008a\u0087\u008f\u0097\u008c\u008f\u0096\u008f\u0082\u008a\u0090\u0093\u0085\u008a\u0084\u0090\u008d\u008f\u008e\u0093\u0083\u0082\u0081\u008a").intern());
            sb.append(list.size());
            cq.m569(str, sb.toString(), null);
            return null;
        }
        HashMap map = new HashMap();
        int i = f633 + 81;
        f631 = i % 128;
        int i2 = i % 2;
        int i3 = 0;
        while (true) {
            if (i3 < list.size()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                int i4 = f633 + R$styleable.AppCompatTheme_windowFixedWidthMinor;
                f631 = i4 % 128;
                int i5 = i4 % 2;
                map.put(list2.get(i3), list.get(i3));
                i3++;
            } else {
                return map;
            }
        }
    }
}
