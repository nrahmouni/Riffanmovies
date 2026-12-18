package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzcig implements zzdgt {
    private final zzcij zza;
    private zzezo zzb;
    private zzeyr zzc;
    private zzdbp zzd;
    private zzcva zze;
    private zzdgp zzf;
    private zzcok zzg;

    public /* synthetic */ zzcig(zzcij zzcijVar, zzcjn zzcjnVar) {
        this.zza = zzcijVar;
    }

    public final /* synthetic */ zzcuw zza(@Nullable zzeyr zzeyrVar) {
        this.zzc = zzeyrVar;
        return this;
    }

    public final /* synthetic */ zzcuw zzb(@Nullable zzezo zzezoVar) {
        this.zzb = zzezoVar;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzdgt zzc(zzcok zzcokVar) {
        this.zzg = zzcokVar;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzdgt zzd(zzdgp zzdgpVar) {
        this.zzf = zzdgpVar;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzdgt zze(zzdbp zzdbpVar) {
        this.zzd = zzdbpVar;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzdgt zzf(zzcva zzcvaVar) {
        this.zze = zzcvaVar;
        return this;
    }

    /* JADX INFO: renamed from: zzg, reason: from bridge method before code generation */
    public final zzdgu zzh() {
        zzhgg.zzc(this.zzd, zzdbp.class);
        zzhgg.zzc(this.zze, zzcva.class);
        zzhgg.zzc(this.zzf, zzdgp.class);
        zzhgg.zzc(this.zzg, zzcok.class);
        return new zzcih(this.zza, this.zzg, this.zzf, new zzcsb(), new zzfdt(), new zzcuc(), new zzdsr(), this.zzd, this.zze, zzehe.zza(), null, this.zzb, this.zzc);
    }
}
