package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzeyw implements zzezk {
    private final zzfeb zza;
    private final Executor zzb;
    private final zzgcx zzc = new zzeyu(this);

    public zzeyw(zzfeb zzfebVar, Executor executor) {
        this.zza = zzfebVar;
        this.zzb = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzezk
    public final /* bridge */ /* synthetic */ o5.i zzc(zzezl zzezlVar, zzezj zzezjVar, Object obj) {
        return zzb(zzezlVar, zzezjVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzezk
    public final /* bridge */ /* synthetic */ Object zzd() {
        return null;
    }

    public static /* synthetic */ o5.i zza(zzeyw zzeywVar, zzcux zzcuxVar, zzeze zzezeVar) {
        zzfeb zzfebVar = zzeywVar.zza;
        zzfel zzfelVar = zzezeVar.zzb;
        zzbvo zzbvoVar = zzezeVar.zza;
        zzfek zzfekVarZzb = zzfebVar.zzb(zzfelVar);
        if (zzfekVarZzb != null && zzbvoVar != null) {
            zzgdb.zzr(zzcuxVar.zzb().zzg(zzbvoVar), zzeywVar.zzc, zzeywVar.zzb);
        }
        return zzgdb.zzh(new zzeyv(zzfelVar, zzbvoVar, zzfekVarZzb));
    }

    public final o5.i zzb(zzezl zzezlVar, zzezj zzezjVar, final zzcux zzcuxVar) {
        zzfeb zzfebVar = this.zza;
        Executor executor = this.zzb;
        return (zzgcs) zzgdb.zze((zzgcs) zzgdb.zzn(zzgcs.zzw(new zzezg(zzfebVar, zzcuxVar, executor).zzc()), new zzgci() { // from class: com.google.android.gms.internal.ads.zzeys
            public final o5.i zza(Object obj) {
                return zzeyw.zza(this.zza, zzcuxVar, (zzeze) obj);
            }
        }, executor), Exception.class, new zzeyt(this), executor);
    }
}
