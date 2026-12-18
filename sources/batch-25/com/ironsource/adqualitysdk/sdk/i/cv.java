package com.ironsource.adqualitysdk.sdk.i;

import android.media.AudioTrack;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.leaf.library.R$styleable;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class cv extends cz {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f479 = 97;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f480 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f481 = 1;

    /* JADX WARN: Code duplicated, block: B:32:0x00bc */
    /* JADX WARN: Code duplicated, block: B:33:0x00d1 */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static Object m622(cp cpVar, List<Object> list) {
        boolean zBooleanValue;
        JSONObject jSONObject;
        String str = (String) cz.m633(list, 0, String.class);
        StringBuilder sb = new StringBuilder();
        sb.append(cpVar.ﺙ());
        sb.append(m623((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1, 154 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), "\u0000", false).intern());
        sb.append(Integer.toHexString(str.hashCode()));
        String string = sb.toString();
        Throwable th = (Throwable) cz.m633(list, 1, Throwable.class);
        if ((list.size() > 2 ? '@' : 'D') != 'D') {
            if ((cz.m632(list, 2, JSONObject.class) ? '*' : (char) 17) != '*') {
                zBooleanValue = cz.m632(list, 2, Boolean.class) ? false : true ? false : ((Boolean) cz.m633(list, 2, Boolean.class)).booleanValue();
                jSONObject = null;
            } else {
                JSONObject jSONObject2 = (JSONObject) cz.m633(list, 2, JSONObject.class);
                if (list.size() > 3) {
                    int i = f480 + 43;
                    f481 = i % 128;
                    if (i % 2 != 0) {
                        if ((cz.m632(list, 3, Boolean.class) ? (char) 14 : '5') != '5') {
                            int i2 = f481 + R$styleable.AppCompatTheme_textColorSearchUrl;
                            f480 = i2 % 128;
                            int i3 = i2 % 2;
                            zBooleanValue = ((Boolean) cz.m633(list, 3, Boolean.class)).booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                    } else if (cz.m632(list, 3, Boolean.class)) {
                        int i4 = f481 + R$styleable.AppCompatTheme_textColorSearchUrl;
                        f480 = i4 % 128;
                        int i5 = i4 % 2;
                        zBooleanValue = ((Boolean) cz.m633(list, 3, Boolean.class)).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                } else {
                    zBooleanValue = false;
                }
                jSONObject = jSONObject2;
            }
            kb.ﻛ(cpVar.ﺙ(), str, string, th, jSONObject, zBooleanValue);
        } else {
            kb.ﻛ(cpVar.ﺙ(), str, string, th, null, false);
        }
        int i6 = f481 + 13;
        f480 = i6 % 128;
        if (i6 % 2 == 0) {
            return null;
        }
        int i7 = 41 / 0;
        return null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m623(int i, int i2, int i3, String str, boolean z) {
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
                cArr2[i5] = (char) (cArr2[i5] - f479);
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
}
