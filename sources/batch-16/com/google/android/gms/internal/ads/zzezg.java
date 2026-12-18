package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
final class zzezg {
    private final zzfeb zza;
    private final zzcux zzb;
    private final Executor zzc;
    private zzeze zzd;

    public zzezg(zzfeb zzfebVar, zzcux zzcuxVar, Executor executor) {
        this.zza = zzfebVar;
        this.zzb = zzcuxVar;
        this.zzc = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Deprecated
    public final zzfel zze() {
        zzfco zzfcoVarZzf = this.zzb.zzf();
        return this.zza.zzc(zzfcoVarZzf.zzd, zzfcoVarZzf.zzf, zzfcoVarZzf.zzj);
    }

    public final o5.i zzc() {
        o5.i iVarZzh;
        zzeze zzezeVar = this.zzd;
        if (zzezeVar != null) {
            return zzgdb.zzh(zzezeVar);
        }
        if (((Boolean) zzbfj.zza.zze()).booleanValue()) {
            zzgcs zzgcsVarZzw = zzgcs.zzw(this.zzb.zzb().zzf(this.zza.zza()));
            zzezd zzezdVar = new zzezd(this);
            Executor executor = this.zzc;
            iVarZzh = (zzgcs) zzgdb.zze((zzgcs) zzgdb.zzm(zzgcsVarZzw, zzezdVar, executor), zzdyp.class, new zzezc(this), executor);
        } else {
            zzeze zzezeVar2 = new zzeze(null, zze(), null);
            this.zzd = zzezeVar2;
            iVarZzh = zzgdb.zzh(zzezeVar2);
        }
        return zzgdb.zzm(iVarZzh, new zzfut() { // from class: com.google.android.gms.internal.ads.zzezb
            public final Object apply(Object obj) {
                return (zzeze) obj;
            }
        }, this.zzc);
    }
}
