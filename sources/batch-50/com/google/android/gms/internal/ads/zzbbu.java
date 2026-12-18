package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzbbu implements BaseGmsClient.BaseConnectionCallbacks {
    public static final /* synthetic */ int zzd = 0;
    public final /* synthetic */ zzbbm zza;
    public final /* synthetic */ zzcai zzb;
    public final /* synthetic */ zzbbw zzc;

    public zzbbu(zzbbw zzbbwVar, zzbbm zzbbmVar, zzcai zzcaiVar) {
        this.zza = zzbbmVar;
        this.zzb = zzcaiVar;
        this.zzc = zzbbwVar;
    }

    public final void onConnectionSuspended(int i) {
    }

    public final void onConnected(@Nullable Bundle bundle) {
        zzbbw zzbbwVar = this.zzc;
        synchronized (zzbbwVar.zzd) {
            if (zzbbwVar.zzb) {
                return;
            }
            zzbbwVar.zzb = true;
            zzbbl zzbblVar = zzbbwVar.zza;
            if (zzbblVar == null) {
                return;
            }
            zzgdm zzgdmVar = zzcad.zza;
            zzbbm zzbbmVar = this.zza;
            zzcai zzcaiVar = this.zzb;
            zzcaiVar.addListener(new zzbbs(zzcaiVar, zzgdmVar.zza(new zzbbr(this, zzbblVar, zzbbmVar, zzcaiVar))), zzcad.zzg);
        }
    }
}
