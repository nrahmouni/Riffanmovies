package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class zzbbr implements Runnable {
    public final /* synthetic */ zzbbu zza;
    public final /* synthetic */ zzbbl zzb;
    public final /* synthetic */ zzbbm zzc;
    public final /* synthetic */ zzcai zzd;

    public /* synthetic */ zzbbr(zzbbu zzbbuVar, zzbbl zzbblVar, zzbbm zzbbmVar, zzcai zzcaiVar) {
        this.zza = zzbbuVar;
        this.zzb = zzbblVar;
        this.zzc = zzbbmVar;
        this.zzd = zzcaiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbbu zzbbuVar = this.zza;
        zzbbl zzbblVar = this.zzb;
        zzcai zzcaiVar = this.zzd;
        try {
            zzbbo zzbboVarZzq = zzbblVar.zzq();
            boolean zZzp = zzbblVar.zzp();
            zzbbm zzbbmVar = this.zzc;
            zzbbj zzbbjVarZzg = zZzp ? zzbboVarZzq.zzg(zzbbmVar) : zzbboVarZzq.zzf(zzbbmVar);
            if (!zzbbjVarZzg.zze()) {
                zzcaiVar.zzd(new RuntimeException("No entry contents."));
                zzbbw.zze(zzbbuVar.zzc);
                return;
            }
            zzbbt zzbbtVar = new zzbbt(zzbbuVar, zzbbjVarZzg.zzc(), 1);
            int i = zzbbtVar.read();
            if (i == -1) {
                throw new IOException("Unable to read from cache.");
            }
            zzbbtVar.unread(i);
            zzcaiVar.zzc(zzbby.zzb(zzbbtVar, zzbbjVarZzg.zzd(), zzbbjVarZzg.zzg(), zzbbjVarZzg.zza(), zzbbjVarZzg.zzf()));
        } catch (RemoteException | IOException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Unable to obtain a cache service instance.", e);
            zzcaiVar.zzd(e);
            zzbbw.zze(zzbbuVar.zzc);
        }
    }
}
