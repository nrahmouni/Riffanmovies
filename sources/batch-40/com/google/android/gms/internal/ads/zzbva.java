package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzbva extends zzayr implements zzbvc {
    @Override // com.google.android.gms.internal.ads.zzbvc
    public final void zzi(zzbuy zzbuyVar, zzbvh zzbvhVar) throws RemoteException {
        throw null;
    }

    public zzbva(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    @Override // com.google.android.gms.internal.ads.zzbvc
    public final void zze(zzbvo zzbvoVar, zzbvg zzbvgVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzayt.zzd(parcelZza, zzbvoVar);
        zzayt.zzf(parcelZza, zzbvgVar);
        zzdb(6, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbvc
    public final void zzf(zzbvo zzbvoVar, zzbvg zzbvgVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzayt.zzd(parcelZza, zzbvoVar);
        zzayt.zzf(parcelZza, zzbvgVar);
        zzdb(5, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbvc
    public final void zzg(zzbvo zzbvoVar, zzbvg zzbvgVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzayt.zzd(parcelZza, zzbvoVar);
        zzayt.zzf(parcelZza, zzbvgVar);
        zzdb(4, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbvc
    public final void zzh(String str, zzbvg zzbvgVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzayt.zzf(parcelZza, zzbvgVar);
        zzdb(7, parcelZza);
    }
}
