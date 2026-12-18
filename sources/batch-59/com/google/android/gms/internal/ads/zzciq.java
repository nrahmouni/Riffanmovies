package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzciq implements zzcpr {
    private final zzcij zza;
    private zzezo zzb;
    private zzeyr zzc;
    private zzdbp zzd;
    private zzcva zze;
    private zzeiz zzf;
    private zzcqn zzg;
    private zzehc zzh;
    private zzcok zzi;
    private zzdgp zzj;

    public /* synthetic */ zzciq(zzcij zzcijVar, zzcjn zzcjnVar) {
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

    public final /* bridge */ /* synthetic */ zzcpr zzc(zzcok zzcokVar) {
        this.zzi = zzcokVar;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzcpr zzd(zzdgp zzdgpVar) {
        this.zzj = zzdgpVar;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzcpr zze(zzeiz zzeizVar) {
        this.zzf = zzeizVar;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzcpr zzf(zzdbp zzdbpVar) {
        this.zzd = zzdbpVar;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzcpr zzg(zzcqn zzcqnVar) {
        this.zzg = zzcqnVar;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzcpr zzi(zzcva zzcvaVar) {
        this.zze = zzcvaVar;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzcpr zzj(zzehc zzehcVar) {
        this.zzh = zzehcVar;
        return this;
    }

    /* JADX INFO: renamed from: zzk, reason: from bridge method before code generation */
    public final zzcps zzh() {
        zzhgg.zzc(this.zzd, zzdbp.class);
        zzhgg.zzc(this.zze, zzcva.class);
        zzhgg.zzc(this.zzf, zzeiz.class);
        zzhgg.zzc(this.zzg, zzcqn.class);
        if (this.zzh == null) {
            this.zzh = zzehe.zza();
        }
        zzhgg.zzc(this.zzi, zzcok.class);
        zzhgg.zzc(this.zzj, zzdgp.class);
        return new zzcir(this.zza, this.zzi, this.zzj, new zzcsb(), new zzfdt(), new zzcuc(), new zzdsr(), this.zzd, this.zze, this.zzh, this.zzf, this.zzg, null, this.zzb, this.zzc);
    }
}
