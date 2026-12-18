package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class zzbhg extends zzays implements zzbhh {
    public zzbhg() {
        super("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
    }

    public static zzbhh zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
        return iInterfaceQueryLocalInterface instanceof zzbhh ? (zzbhh) iInterfaceQueryLocalInterface : new zzbhf(iBinder);
    }

    public final boolean zzde(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                String string = parcel.readString();
                zzayt.zzc(parcel);
                String strZzj = zzj(string);
                parcel2.writeNoException();
                parcel2.writeString(strZzj);
                return true;
            case 2:
                String string2 = parcel.readString();
                zzayt.zzc(parcel);
                zzbgn zzbgnVarZzg = zzg(string2);
                parcel2.writeNoException();
                zzayt.zzf(parcel2, zzbgnVarZzg);
                return true;
            case 3:
                List<String> listZzk = zzk();
                parcel2.writeNoException();
                parcel2.writeStringList(listZzk);
                return true;
            case 4:
                String strZzi = zzi();
                parcel2.writeNoException();
                parcel2.writeString(strZzi);
                return true;
            case 5:
                String string3 = parcel.readString();
                zzayt.zzc(parcel);
                zzn(string3);
                parcel2.writeNoException();
                return true;
            case zzbch$zzaf$zza.zzf /* 6 */:
                zzo();
                parcel2.writeNoException();
                return true;
            case zzbch$zzaf$zza.zzg /* 7 */:
                com.google.android.gms.ads.internal.client.zzed zzedVarZze = zze();
                parcel2.writeNoException();
                zzayt.zzf(parcel2, zzedVarZze);
                return true;
            case zzbch$zzaf$zza.zzh /* 8 */:
                zzl();
                parcel2.writeNoException();
                return true;
            case zzbch$zzaf$zza.zzi /* 9 */:
                IObjectWrapper iObjectWrapperZzh = zzh();
                parcel2.writeNoException();
                zzayt.zzf(parcel2, iObjectWrapperZzh);
                return true;
            case zzbch$zzaf$zza.zzj /* 10 */:
                IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzayt.zzc(parcel);
                boolean zZzs = zzs(iObjectWrapperAsInterface);
                parcel2.writeNoException();
                parcel2.writeInt(zZzs ? 1 : 0);
                return true;
            case zzbch$zzaf$zza.zzk /* 11 */:
                parcel2.writeNoException();
                zzayt.zzf(parcel2, null);
                return true;
            case zzbch$zzaf$zza.zzl /* 12 */:
                boolean zZzq = zzq();
                parcel2.writeNoException();
                int i3 = zzayt.zza;
                parcel2.writeInt(zZzq ? 1 : 0);
                return true;
            case zzbch$zzaf$zza.zzm /* 13 */:
                boolean zZzt = zzt();
                parcel2.writeNoException();
                int i4 = zzayt.zza;
                parcel2.writeInt(zZzt ? 1 : 0);
                return true;
            case 14:
                IObjectWrapper iObjectWrapperAsInterface2 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzayt.zzc(parcel);
                zzp(iObjectWrapperAsInterface2);
                parcel2.writeNoException();
                return true;
            case 15:
                zzm();
                parcel2.writeNoException();
                return true;
            case 16:
                zzbgk zzbgkVarZzf = zzf();
                parcel2.writeNoException();
                zzayt.zzf(parcel2, zzbgkVarZzf);
                return true;
            case 17:
                IObjectWrapper iObjectWrapperAsInterface3 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzayt.zzc(parcel);
                boolean zZzr = zzr(iObjectWrapperAsInterface3);
                parcel2.writeNoException();
                parcel2.writeInt(zZzr ? 1 : 0);
                return true;
            default:
                return false;
        }
    }
}
