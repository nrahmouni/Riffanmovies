package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
final class zzejv implements zzelf {
    public final /* synthetic */ zzejw zza;

    public zzejv(zzejw zzejwVar) {
        this.zza = zzejwVar;
    }

    public final void zza() {
        zzejw zzejwVar = this.zza;
        synchronized (zzejwVar) {
            zzejwVar.zzi = null;
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzejw zzejwVar = this.zza;
        zzcon zzconVar = (zzcon) obj;
        synchronized (zzejwVar) {
            if (zzejwVar.zzi != null) {
                zzejwVar.zzi.zzb();
            }
            zzejwVar.zzi = zzconVar;
            zzejwVar.zzi.zzk();
        }
    }
}
