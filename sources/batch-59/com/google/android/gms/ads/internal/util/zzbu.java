package com.google.android.gms.ads.internal.util;

import android.graphics.Bitmap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzbu {
    public final Map zza = new ConcurrentHashMap();

    public final Bitmap zza(Integer num) {
        return (Bitmap) this.zza.get(num);
    }

    public zzbu() {
        new AtomicInteger(0);
    }
}
