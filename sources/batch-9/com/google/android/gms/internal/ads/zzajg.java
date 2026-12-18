package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzajg {
    public final zzajn zza;
    public final zzajq zzb;
    public final zzaez zzc;

    @Nullable
    public final zzafa zzd;
    public int zze;

    public zzajg(zzajn zzajnVar, zzajq zzajqVar, zzaez zzaezVar) {
        zzafa zzafaVar;
        this.zza = zzajnVar;
        this.zzb = zzajqVar;
        this.zzc = zzaezVar;
        if ("audio/true-hd".equals(zzajnVar.zzg.zzo)) {
            zzafaVar = new zzafa();
        } else {
            zzafaVar = null;
        }
        this.zzd = zzafaVar;
    }
}
