package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.io.IOException;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzeso implements zzetu {
    private final Context zza;
    private final zzgdm zzb;
    private final zzfco zzc;
    private final VersionInfoParcel zzd;

    public zzeso(Context context, zzgdm zzgdmVar, zzfco zzfcoVar, VersionInfoParcel versionInfoParcel) {
        this.zza = context;
        this.zzb = zzgdmVar;
        this.zzc = zzfcoVar;
        this.zzd = versionInfoParcel;
    }

    public final int zza() {
        return 53;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0042 */
    /* JADX WARN: Code duplicated, block: B:11:0x0044 */
    /* JADX WARN: Code duplicated, block: B:13:0x0056 */
    /* JADX WARN: Code duplicated, block: B:22:0x00bd */
    /* JADX WARN: Code duplicated, block: B:23:0x00bf */
    /* JADX WARN: Code duplicated, block: B:25:0x00d1 */
    /* JADX WARN: Code duplicated, block: B:27:0x00ef */
    /* JADX WARN: Code duplicated, block: B:29:0x011b */
    public static /* synthetic */ zzesp zzc(zzeso zzesoVar) {
        zzfrr zzfrrVar;
        boolean z;
        boolean zZze;
        zzfrw zzfrwVarZzi;
        zzfrs zzfrsVarZza;
        try {
            Context context = zzesoVar.zza;
            boolean zZza = zzesoVar.zzc.zza();
            zzfrr zzfrrVar2 = new zzfrr();
            zzfrr zzfrrVar3 = new zzfrr();
            boolean zZzd = true;
            if (zZza) {
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdq)).booleanValue()) {
                    return new zzesp(true);
                }
            }
            if (!zZza) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdm)).booleanValue()) {
                    zzfrrVar2 = zzfrv.zzj(context).zzh(((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdx)).longValue(), com.google.android.gms.ads.internal.zzv.zzp().zzi().zzN());
                } else if (zZza) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdo)).booleanValue()) {
                        zzfrrVar2 = zzfrv.zzj(context).zzh(((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdx)).longValue(), com.google.android.gms.ads.internal.zzv.zzp().zzi().zzN());
                    }
                }
            } else if (zZza) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdo)).booleanValue()) {
                    zzfrrVar2 = zzfrv.zzj(context).zzh(((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdx)).longValue(), com.google.android.gms.ads.internal.zzv.zzp().zzi().zzN());
                }
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdu)).booleanValue()) {
                if (zzesoVar.zzd.clientJarVersion < ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdt)).intValue()) {
                    zzfrw.zzi(context).zzj();
                }
            }
            if (!zZza) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdn)).booleanValue()) {
                    zzfrwVarZzi = zzfrw.zzi(context);
                    zzfrsVarZza = zzfrs.zza(context);
                    if (zzesoVar.zzd.clientJarVersion >= ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdt)).intValue()) {
                        zzfrrVar3 = zzfrwVarZzi.zzh(((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdy)).longValue(), com.google.android.gms.ads.internal.zzv.zzp().zzi().zzN());
                        zZzd = zzfrsVarZza.zzd();
                    }
                    zZze = zzfrsVarZza.zze();
                    zzfrrVar = zzfrrVar3;
                    z = zZzd;
                } else if (zZza) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdp)).booleanValue()) {
                        zzfrwVarZzi = zzfrw.zzi(context);
                        zzfrsVarZza = zzfrs.zza(context);
                        if (zzesoVar.zzd.clientJarVersion >= ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdt)).intValue()) {
                            zzfrrVar3 = zzfrwVarZzi.zzh(((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdy)).longValue(), com.google.android.gms.ads.internal.zzv.zzp().zzi().zzN());
                            zZzd = zzfrsVarZza.zzd();
                        }
                        zZze = zzfrsVarZza.zze();
                        zzfrrVar = zzfrrVar3;
                        z = zZzd;
                    } else {
                        zzfrrVar = zzfrrVar3;
                        z = true;
                        zZze = true;
                    }
                } else {
                    zzfrrVar = zzfrrVar3;
                    z = true;
                    zZze = true;
                }
            } else if (zZza) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdp)).booleanValue()) {
                    zzfrwVarZzi = zzfrw.zzi(context);
                    zzfrsVarZza = zzfrs.zza(context);
                    if (zzesoVar.zzd.clientJarVersion >= ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdt)).intValue()) {
                        zzfrrVar3 = zzfrwVarZzi.zzh(((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdy)).longValue(), com.google.android.gms.ads.internal.zzv.zzp().zzi().zzN());
                        zZzd = zzfrsVarZza.zzd();
                    }
                    zZze = zzfrsVarZza.zze();
                    zzfrrVar = zzfrrVar3;
                    z = zZzd;
                } else {
                    zzfrrVar = zzfrrVar3;
                    z = true;
                    zZze = true;
                }
            } else {
                zzfrrVar = zzfrrVar3;
                z = true;
                zZze = true;
            }
            return new zzesp(zzfrrVar2, zzfrrVar, z, zZze, zZza);
        } catch (IOException e) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "PerAppIdSignal");
            return new zzesp(zzesoVar.zzc.zza());
        }
    }

    public final o5.i zzb() {
        return this.zzb.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzesn
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzeso.zzc(this.zza);
            }
        });
    }
}
