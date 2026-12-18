package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.mediation.MaxAdFormat;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class i3 {
    private a a;
    private String b;

    public enum a {
        AD_UNIT_ID,
        AD_FORMAT,
        AD
    }

    public a a() {
        return this.a;
    }

    public static i3 a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return new i3(a.AD_UNIT_ID, str);
    }

    public String b() {
        return this.b;
    }

    private i3(a aVar, String str) {
        this.a = aVar;
        this.b = str;
    }

    public static i3 a(MaxAdFormat maxAdFormat) {
        String label = maxAdFormat.getLabel();
        if (TextUtils.isEmpty(label)) {
            return null;
        }
        return new i3(a.AD_FORMAT, label);
    }

    public static i3 a(q2 q2Var) {
        String strO = q2Var.O();
        if (TextUtils.isEmpty(strO)) {
            return null;
        }
        return new i3(a.AD, strO);
    }
}
