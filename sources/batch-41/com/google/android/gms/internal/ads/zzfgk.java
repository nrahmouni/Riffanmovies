package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class zzfgk {
    private static final o5.i zza = zzgdb.zzh(null);
    private final zzgdm zzb;
    private final ScheduledExecutorService zzc;
    private final zzfgl zzd;

    public zzfgk(zzgdm zzgdmVar, ScheduledExecutorService scheduledExecutorService, zzfgl zzfglVar) {
        this.zzb = zzgdmVar;
        this.zzc = scheduledExecutorService;
        this.zzd = zzfglVar;
    }

    public abstract String zzf(Object obj);

    public final zzfga zza(Object obj, o5.i... iVarArr) {
        return new zzfga(this, obj, Arrays.asList(iVarArr), null);
    }

    public final zzfgi zzb(Object obj, o5.i iVar) {
        return new zzfgi(this, obj, iVar, Collections.singletonList(iVar), iVar);
    }
}
