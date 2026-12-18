package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzdtr extends zzbwz {
    public final /* synthetic */ zzdtt zza;

    public zzdtr(zzdtt zzdttVar) {
        this.zza = zzdttVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbxa
    public final void zze(int i) throws RemoteException {
        zzdtt zzdttVar = this.zza;
        zzdttVar.zzb.zzm(zzdttVar.zza, i);
    }

    @Override // com.google.android.gms.internal.ads.zzbxa
    public final void zzf(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        zzdtt zzdttVar = this.zza;
        zzdttVar.zzb.zzm(zzdttVar.zza, zzeVar.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbxa
    public final void zzg() throws RemoteException {
        zzdtt zzdttVar = this.zza;
        zzdttVar.zzb.zzp(zzdttVar.zza);
    }
}
