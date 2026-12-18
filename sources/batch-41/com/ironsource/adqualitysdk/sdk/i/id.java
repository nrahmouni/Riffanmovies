package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class id {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f214;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private ii f215;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private Cif f216;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private Context f217;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m202(String str) {
        try {
            String str2 = this.f215.ﾒ(str);
            if (str2 == null || TextUtils.isEmpty(str2)) {
                return str2;
            }
            try {
                return this.f216.m209(str2);
            } catch (Cif.c unused) {
                return "";
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final int m199(String str) {
        try {
            return this.f215.ﾇ(str);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m200(String str) {
        try {
            this.f215.ﻛ(str);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final HashMap<String, String> m201(String str, int i) {
        try {
            HashMap map = this.f215.ﾇ(str, i);
            HashMap<String, String> map2 = new HashMap<>();
            for (String str2 : map.keySet()) {
                String str3 = (String) map.get(str2);
                if (str3 != null && !TextUtils.isEmpty(str3)) {
                    try {
                        map2.put(str2, this.f216.m209(str3));
                    } catch (Cif.c unused) {
                    }
                }
            }
            return map2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public id(Context context, String str, String str2) {
        this.f217 = context.getApplicationContext();
        this.f214 = str2;
        this.f215 = new ii(this.f217, str);
        this.f216 = new Cif(ib.f206, this.f217.getPackageName(), ij.m217(this.f217), this.f214);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m203(String str, String str2) {
        try {
            this.f215.ﻐ(str, this.f216.m208(str2));
        } catch (Throwable unused) {
        }
    }
}
