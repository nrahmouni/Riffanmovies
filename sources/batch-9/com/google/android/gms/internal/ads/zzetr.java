package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzetr implements zzetu {
    private final zzgdm zza;
    private final Context zzb;

    public zzetr(zzgdm zzgdmVar, Context context) {
        this.zza = zzgdmVar;
        this.zzb = context;
    }

    @Override // com.google.android.gms.internal.ads.zzetu
    public final int zza() {
        return 37;
    }

    public static /* synthetic */ zzetq zzc(zzetr zzetrVar) {
        return new zzetq(com.google.android.gms.ads.internal.util.zzad.zzb(zzetrVar.zzb, (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzgm)));
    }

    @Override // com.google.android.gms.internal.ads.zzetu
    public final o5.i zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzetp
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzetr.zzc(this.zza);
            }
        });
    }
}
