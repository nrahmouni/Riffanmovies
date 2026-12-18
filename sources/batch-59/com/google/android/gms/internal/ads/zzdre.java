package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdre implements zzfgt {
    private final Map zza;
    private final zzbca zzb;

    public zzdre(zzbca zzbcaVar, Map map) {
        this.zza = map;
        this.zzb = zzbcaVar;
    }

    public final void zzdE(zzfgm zzfgmVar, String str) {
    }

    public final void zzd(zzfgm zzfgmVar, String str) {
        Map map = this.zza;
        if (map.containsKey(zzfgmVar)) {
            this.zzb.zzc(((zzdrd) map.get(zzfgmVar)).zzb);
        }
    }

    public final void zzdF(zzfgm zzfgmVar, String str, Throwable th) {
        Map map = this.zza;
        if (map.containsKey(zzfgmVar)) {
            this.zzb.zzc(((zzdrd) map.get(zzfgmVar)).zzc);
        }
    }

    public final void zzdG(zzfgm zzfgmVar, String str) {
        Map map = this.zza;
        if (map.containsKey(zzfgmVar)) {
            this.zzb.zzc(((zzdrd) map.get(zzfgmVar)).zza);
        }
    }
}
