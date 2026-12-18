package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcsl implements zzcxf, com.google.android.gms.ads.internal.client.zza, zzcyt, zzcwl, zzcvr, zzdbf {
    private final Clock zza;
    private final zzbzj zzb;

    public zzcsl(Clock clock, zzbzj zzbzjVar) {
        this.zza = clock;
        this.zzb = zzbzjVar;
    }

    public final void zzb() {
    }

    public final void zzc() {
    }

    public final void zzdn(zzbvo zzbvoVar) {
    }

    public final void zzdu(zzbwa zzbwaVar, String str, String str2) {
    }

    public final void zze() {
    }

    public final void zzf() {
    }

    public final void zzh() {
    }

    public final void zzj(zzbch.zzb zzbVar) {
    }

    public final void zzl(boolean z) {
    }

    public final void zzn(boolean z) {
    }

    public final void onAdClicked() {
        this.zzb.zzd();
    }

    public final void zza() {
        this.zzb.zze();
    }

    public final void zzdo(zzfcf zzfcfVar) {
        this.zzb.zzk(this.zza.elapsedRealtime());
    }

    public final String zzg() {
        return this.zzb.zzc();
    }

    public final void zzi(zzbch.zzb zzbVar) {
        this.zzb.zzi();
    }

    public final void zzk(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        this.zzb.zzj(zzmVar);
    }

    public final void zzm(zzbch.zzb zzbVar) {
        this.zzb.zzg();
    }

    public final void zzs() {
        this.zzb.zzf();
    }

    public final void zzt() {
        this.zzb.zzh(true);
    }
}
