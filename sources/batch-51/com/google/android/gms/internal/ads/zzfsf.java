package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class zzfsf extends zzays implements zzfsg {
    public final boolean zzde(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        Bundle bundle = (Bundle) zzayt.zza(parcel, Bundle.CREATOR);
        zzayt.zzc(parcel);
        zzb(bundle);
        return true;
    }

    public zzfsf() {
        super("com.google.android.play.core.lmd.protocol.ILmdOverlayServiceListener");
    }
}
