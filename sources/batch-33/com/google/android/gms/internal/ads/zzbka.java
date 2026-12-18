package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzbka implements zzbkd {
    @Override // com.google.android.gms.internal.ads.zzbkd
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcfe zzcfeVar = (zzcfe) obj;
        if (map.keySet().contains("start")) {
            zzcfeVar.zzN().zzp();
        } else if (map.keySet().contains("stop")) {
            zzcfeVar.zzN().zzq();
        } else if (map.keySet().contains("cancel")) {
            zzcfeVar.zzN().zzo();
        }
    }
}
