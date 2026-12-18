package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzepd implements zzhfy {
    public static zzepd zza() {
        return zzepc.zza;
    }

    public final /* synthetic */ Object zzb() {
        Object arrayList = new ArrayList();
        zzbct zzbctVar = zzbdc.zzlX;
        if (!((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).isEmpty()) {
            arrayList = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).split(","));
        }
        zzhgg.zzb(arrayList);
        return arrayList;
    }
}
