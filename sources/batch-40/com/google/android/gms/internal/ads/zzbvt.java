package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzbvt implements Callable {
    public final /* synthetic */ Context zza;
    public final /* synthetic */ zzbvv zzb;

    public zzbvt(zzbvv zzbvvVar, Context context) {
        this.zza = context;
        this.zzb = zzbvvVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0038 */
    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzbvs zzbvsVarZza;
        zzbvv zzbvvVar = this.zzb;
        WeakHashMap weakHashMap = zzbvvVar.zza;
        Context context = this.zza;
        zzbvu zzbvuVar = (zzbvu) weakHashMap.get(context);
        if (zzbvuVar != null) {
            if (zzbvuVar.zza + ((Long) zzber.zzd.zze()).longValue() < com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis()) {
                zzbvsVarZza = new zzbvr(context).zza();
            } else {
                zzbvsVarZza = new zzbvr(context, zzbvuVar.zzb).zza();
            }
        } else {
            zzbvsVarZza = new zzbvr(context).zza();
        }
        zzbvvVar.zza.put(context, new zzbvu(zzbvvVar, zzbvsVarZza));
        return zzbvsVarZza;
    }
}
