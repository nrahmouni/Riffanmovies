package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzeyz implements zzezk {

    @Nullable
    private zzcux zza;

    @Override // com.google.android.gms.internal.ads.zzezk
    @Nullable
    /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
    public final synchronized zzcux zzd() {
        return this.zza;
    }

    public final synchronized o5.i zzb(zzezl zzezlVar, zzezj zzezjVar, @Nullable zzcux zzcuxVar) {
        zzcrz zzcrzVarZzb;
        try {
            if (zzcuxVar != null) {
                this.zza = zzcuxVar;
            } else {
                this.zza = (zzcux) zzezjVar.zza(zzezlVar.zzb).zzh();
            }
            zzcrzVarZzb = this.zza.zzb();
        } catch (Throwable th) {
            throw th;
        }
        return zzcrzVarZzb.zzh(zzcrzVarZzb.zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzezk
    public final /* bridge */ /* synthetic */ o5.i zzc(zzezl zzezlVar, zzezj zzezjVar, @Nullable Object obj) {
        return zzb(zzezlVar, zzezjVar, null);
    }
}
