package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdwg implements zzcyt, zzdei, zzcxf {
    private final Context zza;
    private final zzdsc zzb;

    public zzdwg(Context context, zzdsc zzdscVar) {
        this.zza = context;
        this.zzb = zzdscVar;
    }

    public final void zzdo(zzfcf zzfcfVar) {
    }

    public final void zzf(@Nullable String str) {
    }

    private final void zzd(final Context context) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeO)).booleanValue()) {
            zzcad.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdwf
                @Override // java.lang.Runnable
                public final void run() {
                    com.google.android.gms.ads.internal.zzv.zzf().zzd(context, this.zza.zzb);
                }
            });
        }
    }

    public final void zzdn(zzbvo zzbvoVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeQ)).booleanValue()) {
            zzd(this.zza);
        }
    }

    public final void zze(@Nullable com.google.android.gms.ads.nonagon.signalgeneration.zzbk zzbkVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeR)).booleanValue()) {
            zzd(this.zza);
        }
    }

    public final void zzt() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeS)).booleanValue()) {
            zzd(this.zza);
        }
    }
}
