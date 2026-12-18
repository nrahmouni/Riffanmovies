package com.google.android.gms.internal.ads;

import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzeve implements zzetu {
    private final zzbzq zza;
    private final ScheduledExecutorService zzb;
    private final zzgdm zzc;

    public zzeve(String str, zzbbd zzbbdVar, zzbzq zzbzqVar, ScheduledExecutorService scheduledExecutorService, zzgdm zzgdmVar) {
        this.zza = zzbzqVar;
        this.zzb = scheduledExecutorService;
        this.zzc = zzgdmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzetu
    public final int zza() {
        return 43;
    }

    public static /* synthetic */ zzevf zzc(zzeve zzeveVar, Exception exc) {
        zzeveVar.zza.zzw(exc, "AppSetIdInfoGmscoreSignal");
        return new zzevf(null, -1);
    }

    @Override // com.google.android.gms.internal.ads.zzetu
    public final o5.i zzb() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdf)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdk)).booleanValue()) {
                o5.i iVarZza = zzfsa.zza(Tasks.forResult(null), null);
                zzgci zzgciVar = new zzgci() { // from class: com.google.android.gms.internal.ads.zzevc
                    public final o5.i zza(Object obj) {
                        AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
                        return appSetIdInfo == null ? zzgdb.zzh(new zzevf(null, -1)) : zzgdb.zzh(new zzevf(appSetIdInfo.getId(), appSetIdInfo.getScope()));
                    }
                };
                zzgdm zzgdmVar = this.zzc;
                o5.i iVarZzn = zzgdb.zzn(iVarZza, zzgciVar, zzgdmVar);
                if (((Boolean) zzbep.zza.zze()).booleanValue()) {
                    iVarZzn = zzgdb.zzo(iVarZzn, ((Long) zzbep.zzb.zze()).longValue(), TimeUnit.MILLISECONDS, this.zzb);
                }
                return zzgdb.zze(iVarZzn, Exception.class, new zzfut() { // from class: com.google.android.gms.internal.ads.zzevd
                    public final Object apply(Object obj) {
                        return zzeve.zzc(this.zza, (Exception) obj);
                    }
                }, zzgdmVar);
            }
        }
        return zzgdb.zzh(new zzevf(null, -1));
    }
}
