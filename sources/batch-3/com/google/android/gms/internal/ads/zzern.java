package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzern implements zzetu {
    private final zzgdm zza;
    private final zzdvb zzb;

    public zzern(zzgdm zzgdmVar, zzdvb zzdvbVar) {
        this.zza = zzgdmVar;
        this.zzb = zzdvbVar;
    }

    public final int zza() {
        return 23;
    }

    public static /* synthetic */ zzero zzc(zzern zzernVar) {
        zzdvb zzdvbVar = zzernVar.zzb;
        return new zzero(zzdvbVar.zzc(), zzdvbVar.zzr(), com.google.android.gms.ads.internal.zzv.zzu().zzl(), zzdvbVar.zzp(), zzdvbVar.zzs());
    }

    public final o5.i zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzerm
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzern.zzc(this.zza);
            }
        });
    }
}
