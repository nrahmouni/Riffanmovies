package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
final class zzexy implements zzelf {
    public final /* synthetic */ zzexz zza;

    public zzexy(zzexz zzexzVar) {
        this.zza = zzexzVar;
    }

    public final void zza() {
        zzexz zzexzVar = this.zza;
        synchronized (zzexzVar) {
            zzexzVar.zza = null;
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcoh zzcohVar = (zzcoh) obj;
        zzexz zzexzVar = this.zza;
        synchronized (zzexzVar) {
            zzcoh zzcohVar2 = zzexzVar.zza;
            if (zzcohVar2 != null) {
                zzcohVar2.zzb();
            }
            zzexzVar.zza = zzcohVar;
            zzcohVar.zzc(zzexzVar);
            zzexzVar.zzg.zzk(new zzcoi(zzcohVar, zzexzVar, zzexzVar.zzg, zzexzVar.zzi));
            zzcohVar.zzk();
        }
    }
}
