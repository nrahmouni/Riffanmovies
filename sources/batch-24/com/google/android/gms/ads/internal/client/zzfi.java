package com.google.android.gms.ads.internal.client;

import android.os.RemoteException;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
final class zzfi extends zzbp {
    public final /* synthetic */ zzfk zza;

    @Nullable
    public final String zze() throws RemoteException {
        return null;
    }

    @Nullable
    public final String zzf() throws RemoteException {
        return null;
    }

    public final void zzg(zzm zzmVar) throws RemoteException {
        zzh(zzmVar, 1);
    }

    public final boolean zzi() throws RemoteException {
        return false;
    }

    public /* synthetic */ zzfi(zzfk zzfkVar, zzfj zzfjVar) {
        this.zza = zzfkVar;
    }

    public final void zzh(zzm zzmVar, int i) throws RemoteException {
        com.google.android.gms.ads.internal.util.client.zzo.zzg("This app is using a lightweight version of the Google Mobile Ads SDK that requires the latest Google Play services to be installed, but Google Play services is either missing or out of date.");
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzfh(this));
    }
}
