package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzcix implements zzdtf {
    private final Long zza;
    private final String zzb;
    private final zzcij zzc;
    private final zzciz zzd;

    public zzcix(zzcij zzcijVar, zzciz zzcizVar, Long l, String str) {
        this.zzc = zzcijVar;
        this.zzd = zzcizVar;
        this.zza = l;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzdtf
    public final zzdtp zza() {
        zzciz zzcizVar = this.zzd;
        return zzdtq.zza(this.zza.longValue(), zzcizVar.zze, zzcizVar.zzc(), this.zzc, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzdtf
    public final zzdtt zzb() {
        zzciz zzcizVar = this.zzd;
        return zzdtu.zza(this.zza.longValue(), zzcizVar.zze, zzcizVar.zzc(), this.zzc, this.zzb);
    }
}
