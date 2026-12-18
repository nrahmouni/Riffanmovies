package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzesc implements zzetu {

    @Nullable
    private static String zza;
    private final zzgdm zzb;
    private final Context zzc;

    public zzesc(zzgdm zzgdmVar, Context context) {
        this.zzb = zzgdmVar;
        this.zzc = context;
    }

    public final int zza() {
        return 27;
    }

    public static /* synthetic */ zzesd zzc(zzesc zzescVar) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfu)).booleanValue()) {
            return new zzesd(null);
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfD)).booleanValue()) {
            return new zzesd(com.google.android.gms.ads.internal.zzv.zzC().zzf(zzescVar.zzc));
        }
        if (zza == null) {
            zza = com.google.android.gms.ads.internal.zzv.zzC().zzf(zzescVar.zzc);
        }
        return new zzesd(zza);
    }

    public final o5.i zzb() {
        return this.zzb.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzesb
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzesc.zzc(this.zza);
            }
        });
    }
}
