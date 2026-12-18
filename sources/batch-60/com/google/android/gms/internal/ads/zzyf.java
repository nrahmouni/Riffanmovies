package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzyf extends zzyp implements Comparable {
    private final int zze;
    private final int zzf;

    @Override // com.google.android.gms.internal.ads.zzyp
    public final int zzb() {
        return this.zze;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
    public final int compareTo(zzyf zzyfVar) {
        return Integer.compare(this.zzf, zzyfVar.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzyp
    public final /* bridge */ /* synthetic */ boolean zzc(zzyp zzypVar) {
        return false;
    }

    public zzyf(int i, zzbm zzbmVar, int i2, zzyi zzyiVar, int i3) {
        super(i, zzbmVar, i2);
        this.zze = zzmb.zza(i3, zzyiVar.zzR) ? 1 : 0;
        this.zzf = this.zzd.zza();
    }
}
