package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class zzeef implements zzede {
    private final zzcps zza;
    private final Context zzb;
    private final zzdpc zzc;
    private final zzfco zzd;
    private final Executor zze;
    private final zzfut zzf;
    private final zzdrw zzg;

    public zzeef(zzcps zzcpsVar, Context context, Executor executor, zzdpc zzdpcVar, zzfco zzfcoVar, zzfut zzfutVar, zzdrw zzdrwVar) {
        this.zzb = context;
        this.zza = zzcpsVar;
        this.zze = executor;
        this.zzc = zzdpcVar;
        this.zzd = zzfcoVar;
        this.zzf = zzfutVar;
        this.zzg = zzdrwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzede
    public final o5.i zza(final zzfcf zzfcfVar, final zzfbt zzfbtVar) {
        return zzgdb.zzn(zzgdb.zzh(null), new zzgci() { // from class: com.google.android.gms.internal.ads.zzeee
            public final o5.i zza(Object obj) {
                return zzeef.zzc(this.zza, zzfcfVar, zzfbtVar, obj);
            }
        }, this.zze);
    }

    public static /* synthetic */ o5.i zzc(final zzeef zzeefVar, zzfcf zzfcfVar, zzfbt zzfbtVar, Object obj) {
        zzbct zzbctVar = zzbdc.zzcr;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).booleanValue()) {
            zzeefVar.zzg.zza().putLong(zzdrk.zzB.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        Context context = zzeefVar.zzb;
        com.google.android.gms.ads.internal.client.zzr zzrVarZza = zzfcu.zza(context, zzfbtVar.zzu);
        final zzcfe zzcfeVarZza = zzeefVar.zzc.zza(zzrVarZza, zzfbtVar, zzfcfVar.zzb.zzb);
        zzcfeVarZza.zzac(zzfbtVar.zzW);
        View viewZza = (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzic)).booleanValue() && zzfbtVar.zzag) ? zzcqh.zza(context, zzcfeVarZza.zzF(), zzfbtVar) : new zzdpf(context, zzcfeVarZza.zzF(), (com.google.android.gms.ads.internal.util.zzau) zzeefVar.zzf.apply(zzfbtVar));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).booleanValue()) {
            zzeefVar.zzg.zza().putLong(zzdrk.zzC.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        final zzcoo zzcooVarZza = zzeefVar.zza.zza(new zzcrl(zzfcfVar, zzfbtVar, null), new zzcou(viewZza, zzcfeVarZza, new zzcqt() { // from class: com.google.android.gms.internal.ads.zzedz
            public final com.google.android.gms.ads.internal.client.zzed zza() {
                return zzcfeVarZza.zzq();
            }
        }, zzfcu.zzb(zzrVarZza)));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).booleanValue()) {
            zzeefVar.zzg.zza().putLong(zzdrk.zzD.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        zzdpb zzdpbVarZzi = zzcooVarZza.zzi();
        zzdrw zzdrwVar = zzeefVar.zzg;
        zzdpbVarZzi.zzi(zzcfeVarZza, false, null, zzdrwVar.zza());
        zzcwj zzcwjVarZzc = zzcooVarZza.zzc();
        zzcwl zzcwlVar = new zzcwl() { // from class: com.google.android.gms.internal.ads.zzeea
            public final void zzs() {
                zzcfe zzcfeVar = zzcfeVarZza;
                if (zzcfeVar.zzN() != null) {
                    zzcfeVar.zzN().zzs();
                }
            }
        };
        zzgdm zzgdmVar = zzcad.zzg;
        zzcwjVarZzc.zzo(zzcwlVar, zzgdmVar);
        zzfby zzfbyVar = zzfbtVar.zzs;
        String strZzb = zzfbyVar.zza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfx)).booleanValue() && zzcooVarZza.zzl().zze(true)) {
            strZzb = zzcgp.zzb(strZzb, new String[]{zzcgp.zza(zzfbtVar)});
        }
        zzcooVarZza.zzi();
        o5.i iVarZzj = zzdpb.zzj(zzcfeVarZza, zzfbyVar.zzb, strZzb, zzdrwVar.zza());
        if (zzfbtVar.zzM) {
            iVarZzj.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeeb
                @Override // java.lang.Runnable
                public final void run() {
                    zzcfeVarZza.zzah();
                }
            }, zzeefVar.zze);
        }
        iVarZzj.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeec
            @Override // java.lang.Runnable
            public final void run() {
                zzeef.zzd(this.zza, zzcfeVarZza);
            }
        }, zzeefVar.zze);
        return zzgdb.zzm(iVarZzj, new zzfut() { // from class: com.google.android.gms.internal.ads.zzeed
            public final Object apply(Object obj2) {
                return zzcooVarZza.zza();
            }
        }, zzgdmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzede
    public final boolean zzb(zzfcf zzfcfVar, zzfbt zzfbtVar) {
        zzfby zzfbyVar = zzfbtVar.zzs;
        return (zzfbyVar == null || zzfbyVar.zza == null) ? false : true;
    }

    public static /* synthetic */ void zzd(zzeef zzeefVar, zzcfe zzcfeVar) {
        zzcfeVar.zzab();
        zzfco zzfcoVar = zzeefVar.zzd;
        zzcgg zzcggVarZzq = zzcfeVar.zzq();
        com.google.android.gms.ads.internal.client.zzgc zzgcVar = zzfcoVar.zza;
        if (zzgcVar != null && zzcggVarZzq != null) {
            zzcggVarZzq.zzs(zzgcVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbt)).booleanValue() && !zzcfeVar.isAttachedToWindow()) {
            zzcfeVar.onPause();
            zzcfeVar.zzav(true);
        }
    }
}
