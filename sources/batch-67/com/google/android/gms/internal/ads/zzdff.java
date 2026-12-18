package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzdff implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;
    private final zzhgh zzc;
    private final zzhgh zzd;

    public zzdff(zzdey zzdeyVar, zzhgh zzhghVar, zzhgh zzhghVar2, zzhgh zzhghVar3, zzhgh zzhghVar4) {
        this.zza = zzhghVar;
        this.zzb = zzhghVar2;
        this.zzc = zzhghVar3;
        this.zzd = zzhghVar4;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        final Context context = (Context) this.zza.zzb();
        final VersionInfoParcel versionInfoParcelZza = ((zzchu) this.zzb).zza();
        final zzfbt zzfbtVarZza = ((zzcrm) this.zzc).zza();
        final zzfco zzfcoVarZza = ((zzcvi) this.zzd).zza();
        return new zzddo(new zzcxf() { // from class: com.google.android.gms.internal.ads.zzdew
            public final void zzt() {
                com.google.android.gms.ads.internal.util.zzay zzayVarZzu = com.google.android.gms.ads.internal.zzv.zzu();
                Context context2 = context;
                zzfco zzfcoVar = zzfcoVarZza;
                zzayVarZzu.zzn(context2, versionInfoParcelZza.afmaVersion, zzfbtVarZza.zzC.toString(), zzfcoVar.zzf);
            }
        }, zzcad.zzg);
    }
}
