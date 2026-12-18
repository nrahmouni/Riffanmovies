package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdwv implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;
    private final zzhgh zzc;
    private final zzhgh zzd;

    public zzdwv(zzhgh zzhghVar, zzhgh zzhghVar2, zzhgh zzhghVar3, zzhgh zzhghVar4, zzhgh zzhghVar5) {
        this.zza = zzhghVar;
        this.zzb = zzhghVar2;
        this.zzc = zzhghVar3;
        this.zzd = zzhghVar4;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x004f */
    /* JADX WARN: Code duplicated, block: B:8:0x006d */
    /* JADX WARN: Code duplicated, block: B:9:0x0077 */
    public final /* synthetic */ Object zzb() {
        o5.i iVarZzb;
        final zzavs zzavsVar = (zzavs) this.zza.zzb();
        final Context contextZza = ((zzchg) this.zzb).zza();
        zzfco zzfcoVarZza = ((zzcvi) this.zzc).zza();
        long jLongValue = ((Long) this.zzd.zzb()).longValue();
        zzgdm zzgdmVarZzc = zzffm.zzc();
        int iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcV)).intValue();
        if (iIntValue != -1) {
            if (Integer.toString(iIntValue).equals(com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzb(com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzc(zzfcoVarZza.zzd)))) {
                if (com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis() - jLongValue < ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcX)).intValue()) {
                    iVarZzb = zzgdmVarZzc.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdwo
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return zzavsVar.zzc().zzg(contextZza);
                        }
                    });
                } else {
                    iVarZzb = zzgdmVarZzc.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdwp
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return zzavsVar.zzc().zzf(contextZza);
                        }
                    });
                }
            } else {
                iVarZzb = zzgdmVarZzc.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdwp
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return zzavsVar.zzc().zzf(contextZza);
                    }
                });
            }
        } else {
            if (com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis() - jLongValue < ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcX)).intValue()) {
                iVarZzb = zzgdmVarZzc.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdwo
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return zzavsVar.zzc().zzg(contextZza);
                    }
                });
            } else {
                iVarZzb = zzgdmVarZzc.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdwp
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return zzavsVar.zzc().zzf(contextZza);
                    }
                });
            }
        }
        zzhgg.zzb(iVarZzb);
        return iVarZzb;
    }
}
