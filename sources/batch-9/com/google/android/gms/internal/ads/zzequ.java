package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzequ implements zzetu {
    private final zzgdm zza;

    public zzequ(zzgdm zzgdmVar) {
        this.zza = zzgdmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzetu
    public final int zza() {
        return 20;
    }

    @Override // com.google.android.gms.internal.ads.zzetu
    public final o5.i zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzeqt
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new zzeqv(com.google.android.gms.ads.internal.zzv.zzu().zzb(), com.google.android.gms.ads.internal.zzv.zzu().zzm());
            }
        });
    }
}
