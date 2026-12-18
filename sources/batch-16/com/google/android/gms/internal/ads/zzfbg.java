package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzfbg implements zzelg {
    private final Context zza;
    private final Executor zzb;
    private final zzcgz zzc;
    private final zzfaw zzd;
    private final zzezk zze;
    private final zzfcg zzf;
    private final zzfhp zzg;
    private final zzfcm zzh;
    private o5.i zzi;

    public final boolean zza() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzdok zzk(zzezi zzeziVar) {
        zzdok zzdokVarZzh = this.zzc.zzh();
        zzcuy zzcuyVar = new zzcuy();
        zzcuyVar.zzf(this.zza);
        zzcuyVar.zzk(((zzfbe) zzeziVar).zza);
        zzcuyVar.zzj(this.zzf);
        zzdokVarZzh.zzd(zzcuyVar.zzl());
        zzdokVarZzh.zzc(new zzdbn().zzn());
        return zzdokVarZzh;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005f */
    public final boolean zzb(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzele zzeleVar, zzelf zzelfVar) throws RemoteException {
        zzfhm zzfhmVar;
        zzbwh zzbwhVar = new zzbwh(zzmVar, str);
        String str2 = zzbwhVar.zzb;
        if (str2 == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Ad unit ID should not be null for rewarded video ad.");
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfaz
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzd.zzdD(zzfdp.zzd(6, null, null));
                }
            });
        } else {
            o5.i iVar = this.zzi;
            if (iVar == null || iVar.isDone()) {
                if (((Boolean) zzbev.zzc.zze()).booleanValue()) {
                    zzezk zzezkVar = this.zze;
                    if (zzezkVar.zzd() != null) {
                        zzfhm zzfhmVarZzg = ((zzdol) zzezkVar.zzd()).zzg();
                        zzfhmVarZzg.zzi(5);
                        com.google.android.gms.ads.internal.client.zzm zzmVar2 = zzbwhVar.zza;
                        zzfhmVarZzg.zzb(zzmVar2.zzp);
                        zzfhmVarZzg.zzf(zzmVar2.zzm);
                        zzfhmVar = zzfhmVarZzg;
                    } else {
                        zzfhmVar = null;
                    }
                } else {
                    zzfhmVar = null;
                }
                Context context = this.zza;
                com.google.android.gms.ads.internal.client.zzm zzmVar3 = zzbwhVar.zza;
                boolean z = zzmVar3.zzf;
                zzfdl.zza(context, z);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzjg)).booleanValue() && z) {
                    this.zzc.zzk().zzo(true);
                }
                Bundle bundleZza = zzdrm.zza(new Pair[]{new Pair(zzdrk.zza.zza(), Long.valueOf(zzmVar3.zzz)), new Pair(zzdrk.zzb.zza(), Long.valueOf(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis()))});
                zzfcm zzfcmVar = this.zzh;
                zzfcmVar.zzt(str2);
                zzfcmVar.zzs(com.google.android.gms.ads.internal.client.zzr.zzd());
                zzfcmVar.zzH(zzmVar3);
                zzfcmVar.zzA(bundleZza);
                zzfco zzfcoVarZzJ = zzfcmVar.zzJ();
                zzfhb zzfhbVarZzb = zzfha.zzb(context, zzfhl.zzf(zzfcoVarZzJ), 5, zzmVar3);
                zzfbe zzfbeVar = new zzfbe(null);
                zzfbeVar.zza = zzfcoVarZzJ;
                o5.i iVarZzc = this.zze.zzc(new zzezl(zzfbeVar, null), new zzezj() { // from class: com.google.android.gms.internal.ads.zzfba
                    @Override // com.google.android.gms.internal.ads.zzezj
                    public final zzcuw zza(zzezi zzeziVar) {
                        return this.zza.zzk(zzeziVar);
                    }
                }, null);
                this.zzi = iVarZzc;
                zzgdb.zzr(iVarZzc, new zzfbd(this, zzelfVar, zzfhmVar, zzfhbVarZzb, zzfbeVar), this.zzb);
                return true;
            }
        }
        return false;
    }

    public final void zzj(int i) {
        this.zzh.zzp().zza(i);
    }

    public zzfbg(Context context, Executor executor, zzcgz zzcgzVar, zzezk zzezkVar, zzfaw zzfawVar, zzfcm zzfcmVar, zzfcg zzfcgVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzcgzVar;
        this.zze = zzezkVar;
        this.zzd = zzfawVar;
        this.zzh = zzfcmVar;
        this.zzf = zzfcgVar;
        this.zzg = zzcgzVar.zzy();
    }
}
