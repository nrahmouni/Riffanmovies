package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.DeadObjectException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzbbg implements BaseGmsClient.BaseConnectionCallbacks {
    public final /* synthetic */ zzbbi zza;

    public zzbbg(zzbbi zzbbiVar) {
        this.zza = zzbbiVar;
    }

    public final void onConnected(@Nullable Bundle bundle) {
        zzbbi zzbbiVar = this.zza;
        synchronized (zzbbiVar.zzc) {
            try {
                if (zzbbiVar.zzd != null) {
                    zzbbiVar.zzf = zzbbiVar.zzd.zzq();
                }
            } catch (DeadObjectException e) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzh("Unable to obtain a cache service instance.", e);
                zzbbi.zzh(this.zza);
            }
            this.zza.zzc.notifyAll();
        }
    }

    public final void onConnectionSuspended(int i) {
        zzbbi zzbbiVar = this.zza;
        synchronized (zzbbiVar.zzc) {
            zzbbiVar.zzf = null;
            zzbbiVar.zzc.notifyAll();
        }
    }
}
