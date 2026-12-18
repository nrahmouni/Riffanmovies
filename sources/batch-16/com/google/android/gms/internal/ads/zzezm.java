package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzezm implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;
    private final zzhgh zzc;

    public zzezm(zzhgh zzhghVar, zzhgh zzhghVar2, zzhgh zzhghVar3) {
        this.zza = zzhghVar;
        this.zzb = zzhghVar2;
        this.zzc = zzhghVar3;
    }

    /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
    public final zzezk zzb() {
        Context context = (Context) this.zza.zzb();
        zzfdx zzfdxVar = (zzfdx) this.zzb.zzb();
        zzfep zzfepVar = (zzfep) this.zzc.zzb();
        zzbzk zzbzkVarZzg = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzgv)).booleanValue() ? com.google.android.gms.ads.internal.zzv.zzp().zzi().zzg() : com.google.android.gms.ads.internal.zzv.zzp().zzi().zzh();
        boolean z = false;
        if (zzbzkVarZzg != null && zzbzkVarZzg.zzh()) {
            z = true;
        }
        if (((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzgL)).intValue() > 0) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzgu)).booleanValue() || z) {
                zzfeo zzfeoVarZza = zzfepVar.zza(zzfef.zzc, context, zzfdxVar, new zzeyo(new zzeyl()));
                zzeza zzezaVar = new zzeza(new zzeyz());
                zzfeb zzfebVar = zzfeoVarZza.zza;
                zzgdm zzgdmVar = zzcad.zza;
                return new zzeyq(zzezaVar, new zzeyw(zzfebVar, zzgdmVar), zzfeoVarZza.zzb, zzfebVar.zza().zzf, zzgdmVar);
            }
        }
        return new zzeyz();
    }
}
