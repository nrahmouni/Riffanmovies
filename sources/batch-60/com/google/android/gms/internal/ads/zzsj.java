package com.google.android.gms.internal.ads;

import android.os.Build;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzsj {
    public static final boolean zza;

    /* JADX WARN: Code duplicated, block: B:9:0x001f */
    static {
        boolean z = true;
        if ("Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            if (!"AFTM".equals(str) && !"AFTB".equals(str)) {
                z = false;
            }
        } else {
            z = false;
        }
        zza = z;
    }
}
