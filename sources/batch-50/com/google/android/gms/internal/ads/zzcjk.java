package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzcjk implements com.google.android.gms.ads.nonagon.signalgeneration.zzab {
    private final zzcij zza;
    private zzcva zzb;
    private com.google.android.gms.ads.nonagon.signalgeneration.zzaz zzc;

    public /* synthetic */ zzcjk(zzcij zzcijVar, zzcjn zzcjnVar) {
        this.zza = zzcijVar;
    }

    public final /* bridge */ /* synthetic */ com.google.android.gms.ads.nonagon.signalgeneration.zzab zza(zzcva zzcvaVar) {
        this.zzb = zzcvaVar;
        return this;
    }

    public final /* bridge */ /* synthetic */ com.google.android.gms.ads.nonagon.signalgeneration.zzab zzb(com.google.android.gms.ads.nonagon.signalgeneration.zzaz zzazVar) {
        this.zzc = zzazVar;
        return this;
    }

    public final com.google.android.gms.ads.nonagon.signalgeneration.zzac zzc() {
        zzhgg.zzc(this.zzb, zzcva.class);
        zzhgg.zzc(this.zzc, com.google.android.gms.ads.nonagon.signalgeneration.zzaz.class);
        return new zzcjl(this.zza, this.zzc, new zzcsb(), new zzcuc(), new zzdsr(), this.zzb, null, null);
    }
}
