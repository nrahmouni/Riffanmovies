package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class zzeab {
    private final zzbvi zza;

    public zzeab(zzbvi zzbviVar) {
        this.zza = zzbviVar;
    }

    public final void zza() {
        o5.i iVarZza = this.zza.zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhU)).booleanValue()) {
            zzcag.zzb(iVarZza, "persistFlags");
        } else {
            zzcag.zza(iVarZza, "persistFlags");
        }
    }
}
