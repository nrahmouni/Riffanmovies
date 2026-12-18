package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzfpz {

    @VisibleForTesting
    public final zzfqc zza;

    @VisibleForTesting
    public final boolean zzb;

    private zzfpz(zzfqc zzfqcVar) {
        this.zza = zzfqcVar;
        this.zzb = zzfqcVar != null;
    }

    public final zzfpx zza(byte[] bArr) {
        return new zzfpx(this, bArr, null);
    }

    public static zzfpz zzb(Context context, String str, String str2) {
        zzfqc zzfqaVar;
        try {
            try {
                try {
                    IBinder iBinderInstantiate = DynamiteModule.load(context, DynamiteModule.PREFER_REMOTE, "com.google.android.gms.ads.dynamite").instantiate("com.google.android.gms.gass.internal.clearcut.GassDynamiteClearcutLogger");
                    if (iBinderInstantiate == null) {
                        zzfqaVar = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderInstantiate.queryLocalInterface("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
                        zzfqaVar = iInterfaceQueryLocalInterface instanceof zzfqc ? (zzfqc) iInterfaceQueryLocalInterface : new zzfqa(iBinderInstantiate);
                    }
                    zzfqaVar.zze(ObjectWrapper.wrap(context), str, null);
                    Log.i("GASS", "GassClearcutLogger Initialized.");
                    return new zzfpz(zzfqaVar);
                } catch (RemoteException | zzfpb | NullPointerException | SecurityException unused) {
                    Log.d("GASS", "Cannot dynamite load clearcut");
                    return new zzfpz(new zzfqd());
                }
            } catch (Exception e) {
                throw new zzfpb(e);
            }
        } catch (Exception e2) {
            throw new zzfpb(e2);
        }
    }

    public static zzfpz zzc() {
        zzfqd zzfqdVar = new zzfqd();
        Log.d("GASS", "Clearcut logging disabled");
        return new zzfpz(zzfqdVar);
    }
}
