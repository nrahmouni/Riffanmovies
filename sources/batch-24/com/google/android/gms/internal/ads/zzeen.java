package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
final class zzeen extends zzbra {
    public final /* synthetic */ zzeep zza;
    private final zzedh zzb;

    public /* synthetic */ zzeen(zzeep zzeepVar, zzedh zzedhVar, zzeeo zzeeoVar) {
        this.zza = zzeepVar;
        this.zzb = zzedhVar;
    }

    public final void zze(String str) throws RemoteException {
        ((zzeev) this.zzb.zzc).zzi(0, str);
    }

    public final void zzf(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        ((zzeev) this.zzb.zzc).zzh(zzeVar);
    }

    public final void zzh(zzbpx zzbpxVar) throws RemoteException {
        this.zza.zzd = zzbpxVar;
        ((zzeev) this.zzb.zzc).zzo();
    }

    public final void zzg(IObjectWrapper iObjectWrapper) throws RemoteException {
        this.zza.zzc = (View) ObjectWrapper.unwrap(iObjectWrapper);
        ((zzeev) this.zzb.zzc).zzo();
    }
}
