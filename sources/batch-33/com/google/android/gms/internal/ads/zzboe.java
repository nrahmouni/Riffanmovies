package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzboe implements zzcam {
    public final /* synthetic */ zzbof zza;

    public zzboe(zzbof zzbofVar) {
        this.zza = zzbofVar;
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        final zzbnb zzbnbVar = (zzbnb) obj;
        zzcad.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbod
            @Override // java.lang.Runnable
            public final void run() {
                zzbnb zzbnbVar2 = zzbnbVar;
                zzbnbVar2.zzr("/result", zzbkc.zzo);
                zzbnbVar2.zzc();
            }
        });
    }
}
