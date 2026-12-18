package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzbyg extends zzbyn {
    public final zzhgh zza;
    public final zzhgh zzb;
    public final zzhgh zzc;
    public final zzhgh zzd;
    public final zzhgh zze;
    public final zzhgh zzf;
    public final zzhgh zzg;
    public final zzhgh zzh;
    private final Clock zzj;

    @Override // com.google.android.gms.internal.ads.zzbyn
    public final zzbyd zza() {
        return new zzbyd(this.zzj, (zzbyb) this.zzf.zzb());
    }

    public zzbyg(Context context, Clock clock, com.google.android.gms.ads.internal.util.zzg zzgVar, zzbym zzbymVar) {
        this.zzj = clock;
        zzhfy zzhfyVarZza = zzhfz.zza(context);
        this.zza = zzhfyVarZza;
        zzhfy zzhfyVarZza2 = zzhfz.zza(zzgVar);
        this.zzb = zzhfyVarZza2;
        this.zzc = zzhfx.zzc(new zzbya(zzhfyVarZza, zzhfyVarZza2));
        zzhfy zzhfyVarZza3 = zzhfz.zza(clock);
        this.zzd = zzhfyVarZza3;
        zzhfy zzhfyVarZza4 = zzhfz.zza(zzbymVar);
        this.zze = zzhfyVarZza4;
        zzhgh zzhghVarZzc = zzhfx.zzc(new zzbyc(zzhfyVarZza3, zzhfyVarZza2, zzhfyVarZza4));
        this.zzf = zzhghVarZzc;
        zzbye zzbyeVar = new zzbye(zzhfyVarZza3, zzhghVarZzc);
        this.zzg = zzbyeVar;
        this.zzh = zzhfx.zzc(new zzbys(zzhfyVarZza, zzbyeVar));
    }
}
