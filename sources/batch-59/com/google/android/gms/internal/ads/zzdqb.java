package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdqb implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;
    private final zzhgh zzc;
    private final zzhgh zzd;
    private final zzhgh zze;

    public zzdqb(zzhgh zzhghVar, zzhgh zzhghVar2, zzhgh zzhghVar3, zzhgh zzhghVar4, zzhgh zzhghVar5) {
        this.zza = zzhghVar;
        this.zzb = zzhghVar2;
        this.zzc = zzhghVar3;
        this.zzd = zzhghVar4;
        this.zze = zzhghVar5;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Context contextZza = ((zzchg) this.zza).zza();
        final String strZza = ((zzdwz) this.zzb).zza();
        VersionInfoParcel versionInfoParcelZza = ((zzchu) this.zzc).zza();
        final zzbch$zza.zza zzaVar = (zzbch$zza.zza) this.zzd.zzb();
        final String str = (String) this.zze.zzb();
        zzbca zzbcaVar = new zzbca(new zzbcg(contextZza));
        zzbch.zzar.zza zzaVarZzd = zzbch.zzar.zzd();
        zzaVarZzd.zzg(versionInfoParcelZza.buddyApkVersion);
        zzaVarZzd.zzi(versionInfoParcelZza.clientJarVersion);
        zzaVarZzd.zzh(true != versionInfoParcelZza.isClientJar ? 2 : 0);
        final zzbch.zzar zzarVar = (zzbch.zzar) zzaVarZzd.zzbn();
        zzbcaVar.zzb(new zzbbz() { // from class: com.google.android.gms.internal.ads.zzdqa
            public final void zza(zzbch$zzt.zza zzaVar2) {
                zzbch$zza.zzb zzbVar = (zzbch$zza.zzb) zzaVar2.zze().zzbc();
                zzbVar.zzH(zzaVar);
                zzaVar2.zzG(zzbVar);
                zzbch$zzm.zza zzaVar3 = (zzbch$zzm.zza) zzaVar2.zzg().zzbc();
                zzaVar3.zzm(strZza);
                zzaVar3.zzw(zzarVar);
                zzaVar2.zzK(zzaVar3);
                zzaVar2.zzO(str);
            }
        });
        return zzbcaVar;
    }
}
