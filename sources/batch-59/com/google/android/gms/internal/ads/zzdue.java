package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzdue implements zzgcx {
    public final /* synthetic */ zzdug zza;

    public zzdue(zzdug zzdugVar) {
        this.zza = zzdugVar;
    }

    public final void zza(Throwable th) {
        synchronized (this) {
            zzdug zzdugVar = this.zza;
            zzdugVar.zzc = true;
            zzdugVar.zzv("com.google.android.gms.ads.MobileAds", false, "Internal Error.", (int) (com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - zzdugVar.zzd));
            zzdugVar.zze.zzd(new Exception());
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        final String str = (String) obj;
        synchronized (this) {
            zzdug zzdugVar = this.zza;
            zzdugVar.zzc = true;
            zzdugVar.zzv("com.google.android.gms.ads.MobileAds", true, "", (int) (com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - zzdugVar.zzd));
            zzdugVar.zzi.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdud
                @Override // java.lang.Runnable
                public final void run() {
                    zzdug.zzo(this.zza.zza, str);
                }
            });
        }
    }
}
