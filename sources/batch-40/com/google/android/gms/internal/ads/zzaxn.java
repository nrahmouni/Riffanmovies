package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzaxn implements Callable {
    private final zzawv zza;
    private final zzasr zzb;

    public zzaxn(zzawv zzawvVar, zzasr zzasrVar) {
        this.zza = zzawvVar;
        this.zzb = zzasrVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzawv zzawvVar = this.zza;
        if (zzawvVar.zzk() != null) {
            zzawvVar.zzk().get();
        }
        zzato zzatoVarZzc = zzawvVar.zzc();
        if (zzatoVarZzc == null) {
            return null;
        }
        try {
            zzasr zzasrVar = this.zzb;
            synchronized (zzasrVar) {
                try {
                    zzasrVar.zzaM(zzatoVarZzc.zzaV(), zzgyf.zza());
                } catch (Throwable th) {
                    throw th;
                }
            }
            return null;
        } catch (zzgzk | NullPointerException unused) {
            return null;
        }
    }
}
