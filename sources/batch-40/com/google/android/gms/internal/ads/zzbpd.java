package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzbpd {
    private final zzbog zza;
    private o5.i zzb;

    public zzbpd(zzbog zzbogVar) {
        this.zza = zzbogVar;
    }

    private final void zzd() {
        if (this.zzb == null) {
            final zzcai zzcaiVar = new zzcai();
            this.zzb = zzcaiVar;
            this.zza.zzb(null).zzj(new zzcam() { // from class: com.google.android.gms.internal.ads.zzbpa
                public final void zza(Object obj) {
                    zzcaiVar.zzc((zzboh) obj);
                }
            }, new zzcak() { // from class: com.google.android.gms.internal.ads.zzbpb
                public final void zza() {
                    zzcaiVar.zzd(new zzboj("Cannot get Javascript Engine"));
                }
            });
        }
    }

    public final void zzc(final String str, final zzbkd zzbkdVar) {
        this.zzb = zzgdb.zzm(this.zzb, new zzfut() { // from class: com.google.android.gms.internal.ads.zzboz
            public final Object apply(Object obj) {
                zzboh zzbohVar = (zzboh) obj;
                zzbohVar.zzr(str, zzbkdVar);
                return zzbohVar;
            }
        }, zzcad.zzg);
    }

    public final zzbpg zza(String str, zzbon zzbonVar, zzbom zzbomVar) {
        zzd();
        return new zzbpg(this.zzb, "google.afma.activeView.handleUpdate", zzbonVar, zzbomVar);
    }

    public final void zzb(final String str, final zzbkd zzbkdVar) {
        zzd();
        this.zzb = zzgdb.zzn(this.zzb, new zzgci() { // from class: com.google.android.gms.internal.ads.zzbpc
            @Override // com.google.android.gms.internal.ads.zzgci
            public final o5.i zza(Object obj) {
                zzboh zzbohVar = (zzboh) obj;
                zzbohVar.zzq(str, zzbkdVar);
                return zzgdb.zzh(zzbohVar);
            }
        }, zzcad.zzg);
    }
}
