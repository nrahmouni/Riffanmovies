package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzeld {
    private final zzdix zza;
    private final zzekq zzb;
    private final zzcvu zzc;

    public final zzcvu zza() {
        return this.zzc;
    }

    public final zzcxf zzb() {
        return this.zzb;
    }

    public final zzekq zzd() {
        return this.zzb;
    }

    public final zzdgp zzc() {
        return new zzdgp(this.zza, this.zzb.zzg());
    }

    public final void zze(com.google.android.gms.ads.internal.client.zzbk zzbkVar) {
        this.zzb.zzj(zzbkVar);
    }

    public zzeld(zzdix zzdixVar, zzdsc zzdscVar) {
        this.zza = zzdixVar;
        final zzekq zzekqVar = new zzekq(zzdscVar);
        this.zzb = zzekqVar;
        final zzbmw zzbmwVarZzg = zzdixVar.zzg();
        this.zzc = new zzcvu() { // from class: com.google.android.gms.internal.ads.zzelc
            public final void zzdD(com.google.android.gms.ads.internal.client.zze zzeVar) {
                zzekqVar.zzdD(zzeVar);
                zzbmw zzbmwVar = zzbmwVarZzg;
                if (zzbmwVar != null) {
                    try {
                        zzbmwVar.zzf(zzeVar);
                    } catch (RemoteException e) {
                        com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e);
                    }
                }
                if (zzbmwVar != null) {
                    try {
                        zzbmwVar.zze(zzeVar.zza);
                    } catch (RemoteException e2) {
                        com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e2);
                    }
                }
            }
        };
    }
}
