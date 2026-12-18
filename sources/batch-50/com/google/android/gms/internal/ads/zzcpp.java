package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcpp implements zzcwl {

    @Nullable
    private final zzcfe zza;
    private final zzdsc zzb;
    private final zzfbt zzc;

    public zzcpp(@Nullable zzcfe zzcfeVar, zzdsc zzdscVar, zzfbt zzfbtVar) {
        this.zza = zzcfeVar;
        this.zzb = zzdscVar;
        this.zzc = zzfbtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcwl
    public final void zzs() {
        zzcfe zzcfeVar;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zznc)).booleanValue() || (zzcfeVar = this.zza) == null) {
            return;
        }
        String str = true != com.google.android.gms.ads.internal.util.zzac.zza(zzcfeVar.zzF()) ? "0" : "1";
        zzdsb zzdsbVarZza = this.zzb.zza();
        zzdsbVarZza.zzb("action", "hcp");
        zzdsbVarZza.zzb("hcp", str);
        zzdsbVarZza.zzc(this.zzc);
        zzdsbVarZza.zzj();
    }
}
