package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class iu {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f304;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private long f305;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private b f306;

    public static class b {

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private String f307;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private int f308;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final int m238() {
            return this.f308;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final String m239() {
            return this.f307;
        }

        public b(int i, String str) {
            this.f308 = i;
            this.f307 = str;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final JSONObject m234() throws JSONException {
        return !TextUtils.isEmpty(this.f304) ? IronSourceVideoBridge.jsonObjectInit(this.f304) : IronSourceVideoBridge.jsonObjectInit();
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final long m235() {
        return this.f305;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String m236() {
        return this.f304;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final b m237() {
        return this.f306;
    }

    public iu(String str, int i, String str2, long j) {
        this.f304 = str;
        this.f305 = j;
        this.f306 = new b(i, str2);
    }
}
