package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzdau implements zzcyt {
    private int zza = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbr)).intValue();
    private int zzb = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzna)).intValue();

    public final synchronized int zzc() {
        return this.zza;
    }

    public final synchronized int zzd() {
        return this.zzb;
    }

    public final void zzdn(zzbvo zzbvoVar) {
    }

    public final synchronized void zzdo(zzfcf zzfcfVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbs)).booleanValue()) {
            try {
                zzfbw zzfbwVar = zzfcfVar.zzb.zzb;
                this.zza = zzfbwVar.zzc;
                this.zzb = zzfbwVar.zzd;
            } catch (NullPointerException unused) {
            }
        }
    }

    @VisibleForTesting
    public zzdau() {
    }
}
