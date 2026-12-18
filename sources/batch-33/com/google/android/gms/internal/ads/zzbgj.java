package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class zzbgj extends zzays implements zzbgk {
    public zzbgj() {
        super("com.google.android.gms.ads.internal.formats.client.IMediaContent");
    }

    public final boolean zzde(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        zzbhv zzbhvVar;
        switch (i) {
            case 2:
                float fZze = zze();
                parcel2.writeNoException();
                parcel2.writeFloat(fZze);
                return true;
            case 3:
                IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzayt.zzc(parcel);
                zzj(iObjectWrapperAsInterface);
                parcel2.writeNoException();
                return true;
            case 4:
                IObjectWrapper iObjectWrapperZzi = zzi();
                parcel2.writeNoException();
                zzayt.zzf(parcel2, iObjectWrapperZzi);
                return true;
            case 5:
                float fZzg = zzg();
                parcel2.writeNoException();
                parcel2.writeFloat(fZzg);
                return true;
            case zzbch$zzaf$zza.zzf /* 6 */:
                float fZzf = zzf();
                parcel2.writeNoException();
                parcel2.writeFloat(fZzf);
                return true;
            case zzbch$zzaf$zza.zzg /* 7 */:
                com.google.android.gms.ads.internal.client.zzed zzedVarZzh = zzh();
                parcel2.writeNoException();
                zzayt.zzf(parcel2, zzedVarZzh);
                return true;
            case zzbch$zzaf$zza.zzh /* 8 */:
                boolean zZzl = zzl();
                parcel2.writeNoException();
                int i3 = zzayt.zza;
                parcel2.writeInt(zZzl ? 1 : 0);
                return true;
            case zzbch$zzaf$zza.zzi /* 9 */:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzbhvVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnMediaContentChangedListener");
                    if (iInterfaceQueryLocalInterface instanceof zzbhv) {
                        zzbhvVar = (zzbhv) iInterfaceQueryLocalInterface;
                    } else {
                        zzbhvVar = new zzbhv(strongBinder);
                    }
                }
                zzayt.zzc(parcel);
                zzm(zzbhvVar);
                parcel2.writeNoException();
                return true;
            case zzbch$zzaf$zza.zzj /* 10 */:
                boolean zZzk = zzk();
                parcel2.writeNoException();
                int i4 = zzayt.zza;
                parcel2.writeInt(zZzk ? 1 : 0);
                return true;
            default:
                return false;
        }
    }
}
