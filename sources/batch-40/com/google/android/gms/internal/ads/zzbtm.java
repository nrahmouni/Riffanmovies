package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzbtm extends zzayr implements zzbto {
    public zzbtm(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    @Override // com.google.android.gms.internal.ads.zzbto
    public final boolean zzH() throws RemoteException {
        Parcel parcelZzda = zzda(11, zza());
        boolean zZzg = zzayt.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbto
    public final void zzh(int i, int i2, Intent intent) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i);
        parcelZza.writeInt(i2);
        zzayt.zzd(parcelZza, intent);
        zzdb(12, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbto
    public final void zzi() throws RemoteException {
        zzdb(10, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbto
    public final void zzk(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzayt.zzf(parcelZza, iObjectWrapper);
        zzdb(13, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbto
    public final void zzl(Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        zzayt.zzd(parcelZza, bundle);
        zzdb(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbto
    public final void zzm() throws RemoteException {
        zzdb(8, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbto
    public final void zzo() throws RemoteException {
        zzdb(5, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbto
    public final void zzp(int i, String[] strArr, int[] iArr) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i);
        parcelZza.writeStringArray(strArr);
        parcelZza.writeIntArray(iArr);
        zzdb(15, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbto
    public final void zzq() throws RemoteException {
        zzdb(2, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbto
    public final void zzr() throws RemoteException {
        zzdb(4, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbto
    public final void zzs(Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        zzayt.zzd(parcelZza, bundle);
        Parcel parcelZzda = zzda(6, parcelZza);
        if (parcelZzda.readInt() != 0) {
            bundle.readFromParcel(parcelZzda);
        }
        parcelZzda.recycle();
    }

    @Override // com.google.android.gms.internal.ads.zzbto
    public final void zzt() throws RemoteException {
        zzdb(3, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbto
    public final void zzu() throws RemoteException {
        zzdb(7, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbto
    public final void zzv() throws RemoteException {
        zzdb(14, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbto
    public final void zzx() throws RemoteException {
        zzdb(9, zza());
    }
}
