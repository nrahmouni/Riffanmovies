package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
abstract class zzyp {
    public final int zza;
    public final zzbm zzb;
    public final int zzc;
    public final zzz zzd;

    public abstract int zzb();

    public abstract boolean zzc(zzyp zzypVar);

    public zzyp(int i, zzbm zzbmVar, int i2) {
        this.zza = i;
        this.zzb = zzbmVar;
        this.zzc = i2;
        this.zzd = zzbmVar.zzb(i2);
    }
}
