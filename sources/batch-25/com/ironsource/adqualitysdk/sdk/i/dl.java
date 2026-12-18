package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class dl {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f562 = 1;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static long f563 = 4877835772717127964L;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f564;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f565;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f566;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private boolean f567;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f568;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String f569;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final boolean m780() {
        int i = f564 + 71;
        int i2 = i % 128;
        f562 = i2;
        if ((i % 2 == 0 ? '4' : (char) 17) != 17) {
            throw null;
        }
        boolean z = this.f567;
        int i3 = i2 + 77;
        f564 = i3 % 128;
        if (i3 % 2 == 0) {
            return z;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m776(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.ﾇ) {
            g.ﾒ = i;
            char[] cArr2 = new char[cArr.length];
            g.ｋ = 0;
            while (true) {
                int i2 = g.ｋ;
                if (i2 < cArr.length) {
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f563);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m777() {
        String str;
        int i = f562 + 5;
        int i2 = i % 128;
        f564 = i2;
        if ((i % 2 != 0 ? '\r' : ':') != ':') {
            str = this.f565;
            int i3 = 43 / 0;
        } else {
            str = this.f565;
        }
        int i4 = i2 + 67;
        f562 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m778() {
        String str;
        int i = f562 + 43;
        int i2 = i % 128;
        f564 = i2;
        if (!(i % 2 != 0)) {
            str = this.f569;
        } else {
            str = this.f569;
            int i3 = 7 / 0;
        }
        int i4 = i2 + 41;
        f562 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String m779() {
        int i = f562 + 71;
        f564 = i % 128;
        if ((i % 2 != 0 ? 'N' : '\n') != 'N') {
            return this.f568;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m781() {
        int i = f564 + 1;
        f562 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
        return this.f566;
    }

    public dl(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f565 = jSONObject.optString(m776("奫精ᾛ댵풠框跜", 41843 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern());
            this.f568 = jSONObject.optString(m776("奿竔ḿ㎄ퟯ\ueb31", (ViewConfiguration.getLongPressTimeout() >> 16) + 9127).intern());
            this.f569 = jSONObject.optString(m776("她粓ኆ⢋캡", 9719 - Color.red(0)).intern());
            this.f566 = jSONObject.optString(m776("奫ხ쩐薯缩㚊\ue0e1", 18839 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern());
            this.f567 = jSONObject.optBoolean(m776("奩ᤲ\ud9c3顎堐ᢹ\udb40鯶宾ᨪ", 16477 - TextUtils.getTrimmedLength("")).intern());
        }
    }
}
