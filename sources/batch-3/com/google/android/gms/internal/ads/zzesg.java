package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzesg implements zzetu {
    private final zzetu zza;
    private final long zzb;
    private final ScheduledExecutorService zzc;

    public zzesg(zzetu zzetuVar, long j, ScheduledExecutorService scheduledExecutorService) {
        this.zza = zzetuVar;
        this.zzb = j;
        this.zzc = scheduledExecutorService;
    }

    public static /* synthetic */ o5.i zzc(zzesg zzesgVar, Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcx)).booleanValue()) {
            zzetu zzetuVar = zzesgVar.zza;
            com.google.android.gms.ads.internal.zzv.zzp().zzw(th, "OptionalSignalTimeout:" + zzetuVar.zza());
        }
        return zzgdb.zzh(null);
    }

    public final int zza() {
        return this.zza.zza();
    }

    public final o5.i zzb() {
        o5.i iVarZzb = this.zza.zzb();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcy)).booleanValue()) {
            timeUnit = TimeUnit.MICROSECONDS;
        }
        long j = this.zzb;
        if (j > 0) {
            iVarZzb = zzgdb.zzo(iVarZzb, j, timeUnit, this.zzc);
        }
        return zzgdb.zzf(iVarZzb, Throwable.class, new zzgci() { // from class: com.google.android.gms.internal.ads.zzesf
            public final o5.i zza(Object obj) {
                return zzesg.zzc(this.zza, (Throwable) obj);
            }
        }, zzcad.zzg);
    }
}
