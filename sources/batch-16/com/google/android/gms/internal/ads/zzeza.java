package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzeza implements zzezk {
    private final zzezk zza;

    @Nullable
    private zzcux zzb;

    public zzeza(zzezk zzezkVar) {
        this.zza = zzezkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzezk
    @Nullable
    /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
    public final synchronized zzcux zzd() {
        return this.zzb;
    }

    public final synchronized o5.i zzb(zzezl zzezlVar, zzezj zzezjVar, @Nullable zzcux zzcuxVar) {
        zzbvo zzbvoVar;
        this.zzb = zzcuxVar;
        if (zzcuxVar == null || (zzbvoVar = zzezlVar.zza) == null) {
            return ((zzeyz) this.zza).zzb(zzezlVar, zzezjVar, zzcuxVar);
        }
        zzcrz zzcrzVarZzb = zzcuxVar.zzb();
        return zzcrzVarZzb.zzh(zzcrzVarZzb.zzj(zzgdb.zzh(zzbvoVar)));
    }

    @Override // com.google.android.gms.internal.ads.zzezk
    public final /* bridge */ /* synthetic */ o5.i zzc(zzezl zzezlVar, zzezj zzezjVar, @Nullable Object obj) {
        return zzb(zzezlVar, zzezjVar, null);
    }
}
