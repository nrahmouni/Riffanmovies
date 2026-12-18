package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzflu implements Runnable {
    public final /* synthetic */ zzflv zza;

    public zzflu(zzflv zzflvVar) {
        this.zza = zzflvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzflv zzflvVar = this.zza;
        float fZza = zzflv.zza(zzflvVar);
        if (((Float) zzflvVar.zzc.getAndSet(Float.valueOf(fZza))).floatValue() != fZza) {
            zzflvVar.zzd.zze(fZza);
        }
    }
}
