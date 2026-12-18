package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzays;
import com.google.android.gms.internal.ads.zzayt;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class zzcd extends zzays implements zzce {
    public final boolean zzde(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            zzfv zzfvVar = (zzfv) zzayt.zza(parcel, zzfv.CREATOR);
            zzayt.zzc(parcel);
            zze(zzfvVar);
        } else {
            if (i != 2) {
                return false;
            }
            zzfv zzfvVar2 = (zzfv) zzayt.zza(parcel, zzfv.CREATOR);
            zzayt.zzc(parcel);
            zzf(zzfvVar2);
        }
        parcel2.writeNoException();
        return true;
    }

    public zzcd() {
        super("com.google.android.gms.ads.internal.client.IAdPreloadCallback");
    }
}
