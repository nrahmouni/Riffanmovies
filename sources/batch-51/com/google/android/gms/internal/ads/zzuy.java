package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzuy {
    private static final AtomicLong zza = new AtomicLong();

    public zzuy(long j, zzgo zzgoVar, Uri uri, Map map, long j2, long j3, long j4) {
    }

    public zzuy(long j, zzgo zzgoVar, long j2) {
        Uri uri = zzgoVar.zza;
        Collections.emptyMap();
    }

    public static long zza() {
        return zza.getAndIncrement();
    }
}
