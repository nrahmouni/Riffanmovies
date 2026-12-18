package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzbbo extends zzayr {
    public zzbbo(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.cache.ICacheService");
    }

    public final long zze(zzbbm zzbbmVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzayt.zzd(parcelZza, zzbbmVar);
        Parcel parcelZzda = zzda(3, parcelZza);
        long j = parcelZzda.readLong();
        parcelZzda.recycle();
        return j;
    }

    public final zzbbj zzf(zzbbm zzbbmVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzayt.zzd(parcelZza, zzbbmVar);
        Parcel parcelZzda = zzda(1, parcelZza);
        zzbbj zzbbjVar = (zzbbj) zzayt.zza(parcelZzda, zzbbj.CREATOR);
        parcelZzda.recycle();
        return zzbbjVar;
    }

    public final zzbbj zzg(zzbbm zzbbmVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzayt.zzd(parcelZza, zzbbmVar);
        Parcel parcelZzda = zzda(2, parcelZza);
        zzbbj zzbbjVar = (zzbbj) zzayt.zza(parcelZzda, zzbbj.CREATOR);
        parcelZzda.recycle();
        return zzbbjVar;
    }
}
