package com.google.android.gms.internal.ads;

import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
final class zzegr implements zzgcx {
    public final /* synthetic */ long zza;
    public final /* synthetic */ zzfbw zzb;
    public final /* synthetic */ zzfbt zzc;
    public final /* synthetic */ String zzd;
    public final /* synthetic */ zzfjm zze;
    public final /* synthetic */ zzfcf zzf;
    public final /* synthetic */ zzegt zzg;

    public zzegr(zzegt zzegtVar, long j, zzfbw zzfbwVar, zzfbt zzfbtVar, String str, zzfjm zzfjmVar, zzfcf zzfcfVar) {
        this.zza = j;
        this.zzb = zzfbwVar;
        this.zzc = zzfbtVar;
        this.zzd = str;
        this.zze = zzfjmVar;
        this.zzf = zzfcfVar;
        this.zzg = zzegtVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0068 */
    /* JADX WARN: Code duplicated, block: B:33:0x0074 */
    /* JADX WARN: Code duplicated, block: B:37:0x0092 */
    /* JADX WARN: Code duplicated, block: B:40:0x00ad */
    /* JADX WARN: Code duplicated, block: B:42:0x00af */
    /* JADX WARN: Code duplicated, block: B:56:0x0062 */
    /* JADX WARN: Code duplicated, block: B:6:0x001a */
    public final void zza(Throwable th) {
        com.google.android.gms.ads.internal.client.zze zzeVarZzb;
        Integer numValueOf;
        int i;
        com.google.android.gms.ads.internal.client.zze zzeVarZza;
        int i2;
        com.google.android.gms.ads.internal.client.zze zzeVar;
        zzegt zzegtVar = this.zzg;
        long jElapsedRealtime = zzegtVar.zza.elapsedRealtime() - this.zza;
        int i3 = 6;
        if (!(th instanceof TimeoutException)) {
            if (th instanceof zzegb) {
                numValueOf = null;
                i3 = 3;
            } else if (th instanceof CancellationException) {
                i = 4;
            } else if (th instanceof zzfcv) {
                i = 5;
            } else if (th instanceof zzdwe) {
                i3 = zzfdp.zza(th).zza == 3 ? 1 : 6;
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbM)).booleanValue() && (th instanceof zzedi) && (zzeVarZzb = ((zzedi) th).zzb()) != null) {
                    numValueOf = Integer.valueOf(zzeVarZzb.zza);
                } else {
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
            synchronized (zzegtVar) {
                if (zzegtVar.zze) {
                    zzegtVar.zzb.zza(this.zzb, this.zzc, i3, th instanceof zzedi ? (zzedi) th : null, jElapsedRealtime);
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zziC)).booleanValue()) {
                    zzfjq zzfjqVar = zzegtVar.zzc;
                    zzfjm zzfjmVar = this.zze;
                    zzfcf zzfcfVar = this.zzf;
                    zzfbt zzfbtVar = this.zzc;
                    zzfjqVar.zze(zzfjmVar.zzd(zzfcfVar, zzfbtVar, zzfbtVar.zzn), zzfbtVar.zzax);
                }
                if (zzegtVar.zzg) {
                    return;
                }
                LinkedHashMap linkedHashMap = zzegtVar.zzd;
                zzfbt zzfbtVar2 = this.zzc;
                linkedHashMap.put(zzfbtVar2, new zzegs(this.zzd, zzfbtVar2.zzaf, i3, jElapsedRealtime, numValueOf));
                zzeVarZza = zzfdp.zza(th);
                i2 = zzeVarZza.zza;
                if ((i2 != 3 || i2 == 0) && (zzeVar = zzeVarZza.zzd) != null && !zzeVar.zzc.equals("com.google.android.gms.ads")) {
                }
                zzegtVar.zzf.zzf(zzfbtVar2, jElapsedRealtime, zzeVarZza);
            }
        }
        i = 2;
        i3 = i;
        numValueOf = null;
        synchronized (zzegtVar) {
            if (zzegtVar.zze) {
                zzegtVar.zzb.zza(this.zzb, this.zzc, i3, th instanceof zzedi ? (zzedi) th : null, jElapsedRealtime);
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zziC)).booleanValue()) {
                zzfjq zzfjqVar2 = zzegtVar.zzc;
                zzfjm zzfjmVar2 = this.zze;
                zzfcf zzfcfVar2 = this.zzf;
                zzfbt zzfbtVar3 = this.zzc;
                zzfjqVar2.zze(zzfjmVar2.zzd(zzfcfVar2, zzfbtVar3, zzfbtVar3.zzn), zzfbtVar3.zzax);
            }
            if (zzegtVar.zzg) {
                return;
            }
            LinkedHashMap linkedHashMap2 = zzegtVar.zzd;
            zzfbt zzfbtVar4 = this.zzc;
            linkedHashMap2.put(zzfbtVar4, new zzegs(this.zzd, zzfbtVar4.zzaf, i3, jElapsedRealtime, numValueOf));
            zzeVarZza = zzfdp.zza(th);
            i2 = zzeVarZza.zza;
            zzeVarZza = i2 != 3 ? zzfdp.zza(new zzedi(13, zzeVarZza.zzd)) : zzfdp.zza(new zzedi(13, zzeVarZza.zzd));
            zzegtVar.zzf.zzf(zzfbtVar4, jElapsedRealtime, zzeVarZza);
        }
    }

    public final void zzb(Object obj) {
        zzegt zzegtVar = this.zzg;
        long jElapsedRealtime = zzegtVar.zza.elapsedRealtime() - this.zza;
        synchronized (zzegtVar) {
            if (zzegtVar.zze) {
                zzegtVar.zzb.zza(this.zzb, this.zzc, 0, null, jElapsedRealtime);
            }
            if (zzegtVar.zzg) {
                return;
            }
            zzfbt zzfbtVar = this.zzc;
            if (zzegtVar.zzq(zzfbtVar)) {
                ((zzegs) zzegtVar.zzd.get(zzfbtVar)).zzd = jElapsedRealtime;
            } else {
                zzegtVar.zzd.put(zzfbtVar, new zzegs(this.zzd, zzfbtVar.zzaf, 0, jElapsedRealtime, null));
            }
            zzegtVar.zzf.zzg(zzfbtVar, jElapsedRealtime, null);
        }
    }
}
