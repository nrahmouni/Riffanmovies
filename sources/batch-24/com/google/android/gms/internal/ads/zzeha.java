package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class zzeha implements zzgci {
    private final zzfgs zza;
    private final zzcvt zzb;
    private final zzfjm zzc;
    private final zzfjq zzd;
    private final Executor zze;
    private final ScheduledExecutorService zzf;
    private final zzcqy zzg;
    private final zzegt zzh;
    private final zzedj zzi;
    private final Context zzj;
    private final zzfhm zzk;
    private final zzegd zzl;
    private final zzdrw zzm;

    public zzeha(Context context, zzfgs zzfgsVar, zzegt zzegtVar, zzcvt zzcvtVar, zzfjm zzfjmVar, zzfjq zzfjqVar, zzcqy zzcqyVar, Executor executor, ScheduledExecutorService scheduledExecutorService, zzedj zzedjVar, zzfhm zzfhmVar, zzegd zzegdVar, zzdrw zzdrwVar) {
        this.zzj = context;
        this.zza = zzfgsVar;
        this.zzh = zzegtVar;
        this.zzb = zzcvtVar;
        this.zzc = zzfjmVar;
        this.zzd = zzfjqVar;
        this.zzg = zzcqyVar;
        this.zze = executor;
        this.zzf = scheduledExecutorService;
        this.zzi = zzedjVar;
        this.zzk = zzfhmVar;
        this.zzl = zzegdVar;
        this.zzm = zzdrwVar;
    }

    public static /* synthetic */ o5.i zzb(zzeha zzehaVar, zzfbt zzfbtVar, zzfcf zzfcfVar, zzede zzedeVar, Throwable th) {
        zzfhb zzfhbVarZza = zzfha.zza(zzehaVar.zzj, 12);
        zzfhbVarZza.zzd(zzfbtVar.zzE);
        zzfhbVarZza.zzi();
        o5.i iVarZzo = zzgdb.zzo(zzedeVar.zza(zzfcfVar, zzfbtVar), zzfbtVar.zzR, TimeUnit.MILLISECONDS, zzehaVar.zzf);
        zzehaVar.zzh.zzf(zzfcfVar, zzfbtVar, iVarZzo, zzehaVar.zzc);
        zzfhl.zza(iVarZzo, zzehaVar.zzk, zzfhbVarZza);
        return iVarZzo;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0057 */
    public static String zzc(zzfcf zzfcfVar) {
        String str = "No fill.";
        String str2 = true != ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfL)).booleanValue() ? "No ad config." : "No fill.";
        zzfbw zzfbwVar = zzfcfVar.zzb.zzb;
        int i = zzfbwVar.zzf;
        if (i == 0) {
            str = str2;
        } else if (i >= 200 && i < 300) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfK)).booleanValue()) {
                str = str2;
            }
        } else if (i < 300 || i >= 400) {
            str = "Received error HTTP response code: " + i;
        } else {
            str = "No location header to follow redirect or too many redirects.";
        }
        zzfbv zzfbvVar = zzfbwVar.zzj;
        return zzfbvVar != null ? zzfbvVar.zza() : str;
    }

    public final /* synthetic */ o5.i zza(Object obj) throws Exception {
        int i;
        Bundle bundle;
        final zzfcf zzfcfVar = (zzfcf) obj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzco)).booleanValue() && (bundle = zzfcfVar.zzb.zzd) != null) {
            this.zzm.zza().putAll(bundle);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcp)).booleanValue()) {
            this.zzm.zza().putLong(zzdrk.zzu.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        String strZzc = zzc(zzfcfVar);
        zzedj zzedjVar = this.zzi;
        zzfce zzfceVar = zzfcfVar.zzb;
        zzfbw zzfbwVar = zzfceVar.zzb;
        zzedjVar.zzi(zzfbwVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zziA)).booleanValue() && (i = zzfbwVar.zzf) != 0 && (i < 200 || i >= 300)) {
            return zzgdb.zzg(new zzegx(3, strZzc));
        }
        String str = zzfbwVar.zzq;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdP)).booleanValue() || TextUtils.isEmpty(str)) {
            for (zzfbt zzfbtVar : zzfceVar.zza) {
                zzedjVar.zzd(zzfbtVar);
                Iterator it = zzfbtVar.zza.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        zzedjVar.zzf(zzfbtVar, 0L, zzfdp.zzd(1, null, null));
                        break;
                    }
                    zzede zzedeVarZza = this.zzg.zza(zzfbtVar.zzb, (String) it.next());
                    if (zzedeVarZza != null && zzedeVarZza.zzb(zzfcfVar, zzfbtVar)) {
                        break;
                    }
                }
            }
        } else {
            zzedjVar.zzh(str, zzfceVar.zza);
        }
        zzcvt zzcvtVar = this.zzb;
        zzcmp zzcmpVar = new zzcmp(zzfcfVar, this.zzd, this.zzc);
        Executor executor = this.zze;
        zzcvtVar.zzo(zzcmpVar, executor);
        if (zzfbwVar.zzr > 1) {
            return this.zzl.zzb(zzfcfVar);
        }
        String strZzc2 = zzc(zzfcfVar);
        zzfgs zzfgsVar = this.zza;
        int i2 = 0;
        zzffy zzffyVarZza = zzfgc.zzc(zzgdb.zzg(new zzegx(3, strZzc2)), zzfgm.zzn, zzfgsVar).zza();
        final zzegt zzegtVar = this.zzh;
        zzegtVar.zzl();
        for (final zzfbt zzfbtVar2 : zzfceVar.zza) {
            for (String str2 : zzfbtVar2.zza) {
                final zzede zzedeVarZza2 = this.zzg.zza(zzfbtVar2.zzb, str2);
                if (zzedeVarZza2 != null && zzedeVarZza2.zzb(zzfcfVar, zzfbtVar2)) {
                    zzffyVarZza = zzfgsVar.zzb(zzfgm.zzo, zzffyVarZza).zzh("render-config-" + i2 + "-" + str2).zzc(Throwable.class, new zzgci() { // from class: com.google.android.gms.internal.ads.zzegy
                        public final o5.i zza(Object obj2) {
                            return zzeha.zzb(this.zza, zzfbtVar2, zzfcfVar, zzedeVarZza2, (Throwable) obj2);
                        }
                    }).zza();
                    break;
                }
            }
            i2++;
        }
        zzffyVarZza.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzegz
            @Override // java.lang.Runnable
            public final void run() {
                zzegtVar.zzj();
            }
        }, executor);
        return zzffyVarZza;
    }
}
