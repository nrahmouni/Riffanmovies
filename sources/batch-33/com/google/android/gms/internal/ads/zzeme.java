package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzeme implements zzetu {
    private final o5.i zza;
    private final Executor zzb;
    private final ScheduledExecutorService zzc;

    public zzeme(o5.i iVar, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.zza = iVar;
        this.zzb = executor;
        this.zzc = scheduledExecutorService;
    }

    public final int zza() {
        return 6;
    }

    public final o5.i zzb() {
        zzgci zzgciVar = new zzgci() { // from class: com.google.android.gms.internal.ads.zzemc
            public final o5.i zza(Object obj) {
                return zzgdb.zzh(new zzemf((String) obj));
            }
        };
        o5.i iVar = this.zza;
        Executor executor = this.zzb;
        o5.i iVarZzn = zzgdb.zzn(iVar, zzgciVar, executor);
        zzbct zzbctVar = zzbdc.zzmI;
        if (((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).intValue() > 0) {
            iVarZzn = zzgdb.zzo(iVarZzn, ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).intValue(), TimeUnit.MILLISECONDS, this.zzc);
        }
        return zzgdb.zzf(iVarZzn, Throwable.class, new zzgci() { // from class: com.google.android.gms.internal.ads.zzemd
            public final o5.i zza(Object obj) {
                return ((Throwable) obj) instanceof TimeoutException ? zzgdb.zzh(new zzemf(Integer.toString(17))) : zzgdb.zzh(new zzemf(null));
            }
        }, executor);
    }
}
