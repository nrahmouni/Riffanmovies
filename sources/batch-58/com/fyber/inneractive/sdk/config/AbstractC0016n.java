package com.fyber.inneractive.sdk.config;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.config.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class AbstractC0016n {
    public static void a(Context context, C0024w c0024w) {
        boolean z = false;
        String string = null;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            z = Settings.Secure.getInt(contentResolver, "limit_ad_tracking") != 0;
            if (!z) {
                string = Settings.Secure.getString(contentResolver, "advertising_id");
            }
        } catch (Settings.SettingNotFoundException unused) {
        }
        if (string != null) {
            synchronized (c0024w) {
                C0023v c0023v = c0024w.b;
                c0023v.a = string;
                c0023v.b = z;
                c0023v.c = true;
            }
        }
    }
}
