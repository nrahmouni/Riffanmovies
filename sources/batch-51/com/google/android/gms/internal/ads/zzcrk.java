package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcrk {
    private final Executor zza;
    private final ScheduledExecutorService zzb;
    private final o5.i zzc;
    private volatile boolean zzd = true;

    public zzcrk(Executor executor, ScheduledExecutorService scheduledExecutorService, o5.i iVar) {
        this.zza = executor;
        this.zzb = scheduledExecutorService;
        this.zzc = iVar;
    }

    public final boolean zzf() {
        return this.zzd;
    }

    public static /* synthetic */ o5.i zza(zzcrk zzcrkVar, zzgcx zzgcxVar, o5.i iVar, zzcqv zzcqvVar) {
        if (zzcqvVar != null) {
            zzgcxVar.zzb(zzcqvVar);
        }
        return zzgdb.zzo(iVar, ((Long) zzbfp.zza.zze()).longValue(), TimeUnit.MILLISECONDS, zzcrkVar.zzb);
    }

    public static /* bridge */ /* synthetic */ void zzc(final zzcrk zzcrkVar, List list, final zzgcx zzgcxVar) {
        if (list == null || list.isEmpty()) {
            zzcrkVar.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcrf
                @Override // java.lang.Runnable
                public final void run() {
                    zzgcxVar.zza(new zzdwe(3));
                }
            });
            return;
        }
        o5.i iVarZzh = zzgdb.zzh(null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final o5.i iVar = (o5.i) it.next();
            zzgci zzgciVar = new zzgci() { // from class: com.google.android.gms.internal.ads.zzcrg
                public final o5.i zza(Object obj) {
                    zzgcxVar.zza((Throwable) obj);
                    return zzgdb.zzh(null);
                }
            };
            Executor executor = zzcrkVar.zza;
            iVarZzh = zzgdb.zzn(zzgdb.zzf(iVarZzh, Throwable.class, zzgciVar, executor), new zzgci() { // from class: com.google.android.gms.internal.ads.zzcrh
                public final o5.i zza(Object obj) {
                    return zzcrk.zza(this.zza, zzgcxVar, iVar, (zzcqv) obj);
                }
            }, executor);
        }
        zzgdb.zzr(iVarZzh, new zzcrj(zzcrkVar, zzgcxVar), zzcrkVar.zza);
    }

    public final void zze(zzgcx zzgcxVar) {
        zzgdb.zzr(this.zzc, new zzcri(this, zzgcxVar), this.zza);
    }
}
