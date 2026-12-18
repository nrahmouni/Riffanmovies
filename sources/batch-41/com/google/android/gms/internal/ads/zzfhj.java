package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzfhj implements zzgcx {
    public final /* synthetic */ zzfhm zza;
    public final /* synthetic */ zzfhb zzb;
    public final /* synthetic */ boolean zzc;

    public zzfhj(zzfhm zzfhmVar, zzfhb zzfhbVar, boolean z) {
        this.zza = zzfhmVar;
        this.zzb = zzfhbVar;
        this.zzc = z;
    }

    public final void zza(Throwable th) {
        zzfhb zzfhbVar = this.zzb;
        if (zzfhbVar.zzk()) {
            zzfhm zzfhmVar = this.zza;
            zzfhbVar.zzh(th);
            zzfhbVar.zzg(false);
            zzfhmVar.zza(zzfhbVar);
            if (this.zzc) {
                zzfhmVar.zzh();
            }
        }
    }

    public final void zzb(Object obj) {
        zzfhb zzfhbVar = this.zzb;
        zzfhbVar.zzg(true);
        zzfhm zzfhmVar = this.zza;
        zzfhmVar.zza(zzfhbVar);
        if (this.zzc) {
            zzfhmVar.zzh();
        }
    }
}
