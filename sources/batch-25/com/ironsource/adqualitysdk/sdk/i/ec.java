package com.ironsource.adqualitysdk.sdk.i;

import com.leaf.library.R$styleable;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ec extends ee {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f695 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f696 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f697 = {'A', 128, 128, 'Y', 'Y', '|', '|', 132, '~', '{', 'z', 'S', 'U', '~', 129, '~', 'W', '[', '{', 'v', 128, '}', 'R', 'B', 'k', 'o', 16, '&', 'i', 16, '-', '-', '!', 'z'};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private Map<String, ee> f698;

    public final boolean equals(Object obj) {
        if (this == obj) {
            int i = f695 + R$styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
            f696 = i % 128;
            int i2 = i % 2;
            return true;
        }
        if (obj != null && ec.class == obj.getClass()) {
            ec ecVar = (ec) obj;
            Map<String, ee> map = this.f698;
            char c = map != null ? (char) 3 : '$';
            Map<String, ee> map2 = ecVar.f698;
            if (c != '$') {
                return map.equals(map2);
            }
            if (map2 == null) {
                int i3 = f695 + 85;
                int i4 = i3 % 128;
                f696 = i4;
                int i5 = i3 % 2;
                int i6 = i4 + 7;
                f695 = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m866(boolean z, int[] iArr, String str) throws UnsupportedEncodingException {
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
            System.arraycopy(f697, i, cArr, 0, i2);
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

    public final int hashCode() {
        int i = f696 + R$styleable.AppCompatTheme_switchStyle;
        int i2 = i % 128;
        f695 = i2;
        int i3 = i % 2;
        Map<String, ee> map = this.f698;
        if ((map != null ? (char) 30 : (char) 24) != 30) {
            return 0;
        }
        int i4 = i2 + 25;
        f696 = i4 % 128;
        int i5 = i4 % 2;
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m866(false, new int[]{25, 1, 100, 0}, "\u0001").intern());
        Iterator<String> it = this.f698.keySet().iterator();
        boolean z = true;
        while (true) {
            if ((it.hasNext() ? 'Y' : (char) 22) == 22) {
                sb.append(m866(true, new int[]{33, 1, R$styleable.AppCompatTheme_windowActionModeOverlay, 0}, "\u0000").intern());
                return sb.toString();
            }
            String next = it.next();
            if ((!z ? 'c' : (char) 11) == 'c') {
                int i = f696 + 57;
                f695 = i % 128;
                int i2 = i % 2;
                sb.append(m866(false, new int[]{26, 2, 0, 1}, "\u0000\u0000").intern());
                int i3 = f695 + 69;
                f696 = i3 % 128;
                int i4 = i3 % 2;
            }
            sb.append(m866(true, new int[]{28, 1, 176, 0}, "\u0000").intern());
            sb.append(next);
            sb.append(m866(true, new int[]{29, 4, 0, 4}, "\u0000\u0000\u0000\u0000").intern());
            sb.append(this.f698.get(next));
            z = false;
        }
    }

    public ec(Map<String, ee> map, dm dmVar) {
        super(dmVar);
        this.f698 = new HashMap();
        for (String str : map.keySet()) {
            this.f698.put(dw.m840(str), map.get(str));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ee
    /* JADX INFO: renamed from: ｋ */
    public final du mo839(dr drVar, cp cpVar) {
        boolean z;
        boolean z2;
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        Iterator<String> it = this.f698.keySet().iterator();
        while (true) {
            z = true;
            if (it.hasNext()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                break;
            }
            int i = f695 + 11;
            f696 = i % 128;
            int i2 = i % 2;
            String next = it.next();
            try {
                jSONObjectJsonObjectInit.put(next, this.f698.get(next).m873(drVar, cpVar).m832());
            } catch (JSONException e) {
                String str = cpVar.ﺙ();
                StringBuilder sb = new StringBuilder();
                sb.append(m866(false, new int[]{0, 25, 16, 23}, "\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001").intern());
                sb.append(m872());
                cq.m569(str, sb.toString(), e);
            }
        }
        du duVar = new du(jSONObjectJsonObjectInit);
        int i3 = f695 + 49;
        f696 = i3 % 128;
        if (i3 % 2 == 0) {
            z = false;
        }
        if (z) {
            return duVar;
        }
        throw null;
    }
}
