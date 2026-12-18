package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzduf extends zzbme {
    public final /* synthetic */ Object zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ long zzc;
    public final /* synthetic */ zzfhb zzd;
    public final /* synthetic */ zzcai zze;
    public final /* synthetic */ zzdug zzf;

    public zzduf(zzdug zzdugVar, Object obj, String str, long j, zzfhb zzfhbVar, zzcai zzcaiVar) {
        this.zza = obj;
        this.zzb = str;
        this.zzc = j;
        this.zzd = zzfhbVar;
        this.zze = zzcaiVar;
        this.zzf = zzdugVar;
    }

    public final void zze(String str) {
        synchronized (this.zza) {
            zzdug zzdugVar = this.zzf;
            String str2 = this.zzb;
            zzdugVar.zzv(str2, false, str, (int) (com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - this.zzc));
            zzdugVar.zzl.zzb(str2, "error");
            zzdugVar.zzo.zzb(str2, "error");
            zzfhp zzfhpVar = zzdugVar.zzp;
            zzfhb zzfhbVar = this.zzd;
            zzfhbVar.zzc(str);
            zzfhbVar.zzg(false);
            zzfhpVar.zzc(zzfhbVar.zzm());
            this.zze.zzc(Boolean.FALSE);
        }
    }

    public final void zzf() {
        synchronized (this.zza) {
            zzdug zzdugVar = this.zzf;
            String str = this.zzb;
            zzdugVar.zzv(str, true, "", (int) (com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - this.zzc));
            zzdugVar.zzl.zzd(str);
            zzdugVar.zzo.zzd(str);
            zzfhp zzfhpVar = zzdugVar.zzp;
            zzfhb zzfhbVar = this.zzd;
            zzfhbVar.zzg(true);
            zzfhpVar.zzc(zzfhbVar.zzm());
            this.zze.zzc(Boolean.TRUE);
        }
    }
}
