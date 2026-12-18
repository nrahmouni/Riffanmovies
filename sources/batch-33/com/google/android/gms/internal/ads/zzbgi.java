package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzbgi extends zzayr implements zzbgk {
    @Override // com.google.android.gms.internal.ads.zzbgk
    public final void zzm(zzbhv zzbhvVar) throws RemoteException {
        throw null;
    }

    public zzbgi(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IMediaContent");
    }

    @Override // com.google.android.gms.internal.ads.zzbgk
    public final float zze() throws RemoteException {
        Parcel parcelZzda = zzda(2, zza());
        float f = parcelZzda.readFloat();
        parcelZzda.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.ads.zzbgk
    public final float zzf() throws RemoteException {
        Parcel parcelZzda = zzda(6, zza());
        float f = parcelZzda.readFloat();
        parcelZzda.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.ads.zzbgk
    public final float zzg() throws RemoteException {
        Parcel parcelZzda = zzda(5, zza());
        float f = parcelZzda.readFloat();
        parcelZzda.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.ads.zzbgk
    public final com.google.android.gms.ads.internal.client.zzed zzh() throws RemoteException {
        Parcel parcelZzda = zzda(7, zza());
        com.google.android.gms.ads.internal.client.zzed zzedVarZzb = com.google.android.gms.ads.internal.client.zzec.zzb(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return zzedVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbgk
    public final IObjectWrapper zzi() throws RemoteException {
        Parcel parcelZzda = zzda(4, zza());
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return iObjectWrapperAsInterface;
    }

    @Override // com.google.android.gms.internal.ads.zzbgk
    public final void zzj(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzayt.zzf(parcelZza, iObjectWrapper);
        zzdb(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbgk
    public final boolean zzk() throws RemoteException {
        Parcel parcelZzda = zzda(10, zza());
        boolean zZzg = zzayt.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbgk
    public final boolean zzl() throws RemoteException {
        Parcel parcelZzda = zzda(8, zza());
        boolean zZzg = zzayt.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }
}
