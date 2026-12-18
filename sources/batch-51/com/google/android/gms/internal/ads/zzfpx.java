package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzfpx {
    public final /* synthetic */ zzfpz zza;
    private final byte[] zzb;
    private int zzc;
    private int zzd;

    public /* synthetic */ zzfpx(zzfpz zzfpzVar, byte[] bArr, zzfpy zzfpyVar) {
        this.zza = zzfpzVar;
        this.zzb = bArr;
    }

    public final zzfpx zza(int i) {
        this.zzd = i;
        return this;
    }

    public final zzfpx zzb(int i) {
        this.zzc = i;
        return this;
    }

    public final synchronized void zzc() {
        try {
            zzfpz zzfpzVar = this.zza;
            if (zzfpzVar.zzb) {
                zzfqc zzfqcVar = zzfpzVar.zza;
                zzfqcVar.zzj(this.zzb);
                zzfqcVar.zzi(this.zzc);
                zzfqcVar.zzg(this.zzd);
                zzfqcVar.zzh(null);
                zzfqcVar.zzf();
            }
        } catch (RemoteException e) {
            Log.d("GASS", "Clearcut log failed", e);
        }
    }
}
