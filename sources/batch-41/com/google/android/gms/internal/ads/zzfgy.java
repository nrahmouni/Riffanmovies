package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfgy implements zzddb, zzcwh, zzddf {
    private final zzfhm zza;
    private final zzfhb zzb;

    public final void zza() {
    }

    public final void zzi() {
    }

    public final void zzb() {
        if (((Boolean) zzbev.zzd.zze()).booleanValue()) {
            zzfhm zzfhmVar = this.zza;
            zzfhb zzfhbVar = this.zzb;
            zzfhbVar.zzg(true);
            zzfhmVar.zza(zzfhbVar);
        }
    }

    public final void zzj() {
        if (((Boolean) zzbev.zzd.zze()).booleanValue()) {
            this.zzb.zzi();
        }
    }

    public final void zzr(com.google.android.gms.ads.internal.client.zze zzeVar) {
        if (((Boolean) zzbev.zzd.zze()).booleanValue()) {
            zzfhm zzfhmVar = this.zza;
            zzfhb zzfhbVar = this.zzb;
            zzfhbVar.zzc(zzeVar.zza().toString());
            zzfhbVar.zzg(false);
            zzfhmVar.zza(zzfhbVar);
        }
    }

    public zzfgy(Context context, zzfhm zzfhmVar) {
        this.zza = zzfhmVar;
        this.zzb = zzfha.zza(context, 13);
    }
}
