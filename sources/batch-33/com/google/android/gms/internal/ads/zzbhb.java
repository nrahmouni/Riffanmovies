package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class zzbhb extends zzays implements zzbhc {
    public zzbhb() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
    }

    public final boolean zzde(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 2:
                IObjectWrapper iObjectWrapperZzh = zzh();
                parcel2.writeNoException();
                zzayt.zzf(parcel2, iObjectWrapperZzh);
                return true;
            case 3:
                String strZzk = zzk();
                parcel2.writeNoException();
                parcel2.writeString(strZzk);
                return true;
            case 4:
                List listZzo = zzo();
                parcel2.writeNoException();
                parcel2.writeList(listZzo);
                return true;
            case 5:
                String strZzi = zzi();
                parcel2.writeNoException();
                parcel2.writeString(strZzi);
                return true;
            case zzbch$zzaf$zza.zzf /* 6 */:
                zzbgn zzbgnVarZzf = zzf();
                parcel2.writeNoException();
                zzayt.zzf(parcel2, zzbgnVarZzf);
                return true;
            case zzbch$zzaf$zza.zzg /* 7 */:
                String strZzj = zzj();
                parcel2.writeNoException();
                parcel2.writeString(strZzj);
                return true;
            case zzbch$zzaf$zza.zzh /* 8 */:
                double dZzb = zzb();
                parcel2.writeNoException();
                parcel2.writeDouble(dZzb);
                return true;
            case zzbch$zzaf$zza.zzi /* 9 */:
                String strZzn = zzn();
                parcel2.writeNoException();
                parcel2.writeString(strZzn);
                return true;
            case zzbch$zzaf$zza.zzj /* 10 */:
                String strZzm = zzm();
                parcel2.writeNoException();
                parcel2.writeString(strZzm);
                return true;
            case zzbch$zzaf$zza.zzk /* 11 */:
                Bundle bundleZzc = zzc();
                parcel2.writeNoException();
                zzayt.zze(parcel2, bundleZzc);
                return true;
            case zzbch$zzaf$zza.zzl /* 12 */:
                zzp();
                parcel2.writeNoException();
                return true;
            case zzbch$zzaf$zza.zzm /* 13 */:
                com.google.android.gms.ads.internal.client.zzed zzedVarZzd = zzd();
                parcel2.writeNoException();
                zzayt.zzf(parcel2, zzedVarZzd);
                return true;
            case 14:
                Bundle bundle = (Bundle) zzayt.zza(parcel, Bundle.CREATOR);
                zzayt.zzc(parcel);
                zzq(bundle);
                parcel2.writeNoException();
                return true;
            case 15:
                Bundle bundle2 = (Bundle) zzayt.zza(parcel, Bundle.CREATOR);
                zzayt.zzc(parcel);
                boolean zZzs = zzs(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(zZzs ? 1 : 0);
                return true;
            case 16:
                Bundle bundle3 = (Bundle) zzayt.zza(parcel, Bundle.CREATOR);
                zzayt.zzc(parcel);
                zzr(bundle3);
                parcel2.writeNoException();
                return true;
            case 17:
                zzbgg zzbggVarZze = zze();
                parcel2.writeNoException();
                zzayt.zzf(parcel2, zzbggVarZze);
                return true;
            case 18:
                IObjectWrapper iObjectWrapperZzg = zzg();
                parcel2.writeNoException();
                zzayt.zzf(parcel2, iObjectWrapperZzg);
                return true;
            case 19:
                String strZzl = zzl();
                parcel2.writeNoException();
                parcel2.writeString(strZzl);
                return true;
            default:
                return false;
        }
    }
}
