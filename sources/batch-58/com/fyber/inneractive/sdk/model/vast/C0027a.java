package com.fyber.inneractive.sdk.model.vast;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.model.vast.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class C0027a {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;

    public C0027a(String str, String str2, String str3) {
        String strTrim;
        String strTrim2;
        boolean z;
        if (str != null) {
            strTrim = str.trim();
        } else {
            strTrim = null;
        }
        this.a = strTrim;
        if (str2 != null) {
            strTrim2 = str2.trim();
        } else {
            strTrim2 = null;
        }
        this.b = strTrim2;
        String strTrim3 = str3 != null ? str3.trim() : null;
        this.c = strTrim3;
        if (!TextUtils.isEmpty(strTrim) && !TextUtils.isEmpty(strTrim2) && !TextUtils.isEmpty(strTrim3) && strTrim3.contains("[TIME]")) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
    }
}
