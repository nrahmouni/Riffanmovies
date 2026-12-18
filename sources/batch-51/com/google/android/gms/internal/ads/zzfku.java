package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzfku implements Runnable {
    public final /* synthetic */ zzfkv zza;

    public zzfku(zzfkv zzfkvVar) {
        this.zza = zzfkvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfkv zzfkvVar = this.zza;
        if (zzfkvVar.zzp != null) {
            zzfkvVar.zzp.zzj(zzfkvVar.zzq.currentTimeMillis(), zzfkvVar.zzr, zzfkvVar.zze.zzd, zzfkvVar.zzD());
        }
    }
}
