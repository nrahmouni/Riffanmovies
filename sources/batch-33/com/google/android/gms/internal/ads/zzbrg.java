package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class zzbrg extends zzays implements zzbrh {
    public final boolean zzde(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            zzbqd zzbqdVarZzb = zzbqc.zzb(parcel.readStrongBinder());
            zzayt.zzc(parcel);
            zzg(zzbqdVarZzb);
        } else if (i == 2) {
            String string = parcel.readString();
            zzayt.zzc(parcel);
            zze(string);
        } else {
            if (i != 3) {
                return false;
            }
            com.google.android.gms.ads.internal.client.zze zzeVar = (com.google.android.gms.ads.internal.client.zze) zzayt.zza(parcel, com.google.android.gms.ads.internal.client.zze.CREATOR);
            zzayt.zzc(parcel);
            zzf(zzeVar);
        }
        parcel2.writeNoException();
        return true;
    }

    public zzbrg() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
    }
}
