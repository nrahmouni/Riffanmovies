package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzfka extends zzfkv {
    public zzfka(ClientApi clientApi, Context context, int i, zzbpo zzbpoVar, com.google.android.gms.ads.internal.client.zzfv zzfvVar, @Nullable com.google.android.gms.ads.internal.client.zzce zzceVar, ScheduledExecutorService scheduledExecutorService, zzfjy zzfjyVar, Clock clock) {
        super(clientApi, context, i, zzbpoVar, zzfvVar, zzceVar, scheduledExecutorService, zzfjyVar, clock);
    }

    public zzfka(String str, ClientApi clientApi, Context context, int i, zzbpo zzbpoVar, com.google.android.gms.ads.internal.client.zzfv zzfvVar, @Nullable com.google.android.gms.ads.internal.client.zzch zzchVar, ScheduledExecutorService scheduledExecutorService, zzfjy zzfjyVar, Clock clock) {
        super(str, clientApi, context, i, zzbpoVar, zzfvVar, zzchVar, scheduledExecutorService, zzfjyVar, clock);
    }

    @Override // com.google.android.gms.internal.ads.zzfkv
    @Nullable
    public final /* bridge */ /* synthetic */ com.google.android.gms.ads.internal.client.zzea zza(Object obj) {
        try {
            return ((com.google.android.gms.ads.internal.client.zzbx) obj).zzk();
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Failed to get response info for  the interstitial ad.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfkv
    public final o5.i zzb(Context context) {
        zzgdv zzgdvVarZze = zzgdv.zze();
        com.google.android.gms.ads.internal.client.zzbx zzbxVarZze = this.zza.zze(ObjectWrapper.wrap(context), new com.google.android.gms.ads.internal.client.zzr(), this.zze.zza, this.zzd, this.zzc);
        if (zzbxVarZze != null) {
            try {
                zzbxVarZze.zzy(this.zze.zzc, new zzfjz(this, zzgdvVarZze, zzbxVarZze));
            } catch (RemoteException e) {
                com.google.android.gms.ads.internal.util.client.zzo.zzk("Failed to load interstitial ad.", e);
                zzgdvVarZze.zzd(new zzfjs(1, "remote exception"));
            }
        } else {
            zzgdvVarZze.zzd(new zzfjs(1, "Failed to create an interstitial ad manager."));
        }
        return zzgdvVarZze;
    }
}
