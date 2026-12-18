package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzlx extends zzuv {
    private final zzbk zzc;

    public final zzbj zzd(int i, zzbj zzbjVar, boolean z) {
        zzbl zzblVar = ((zzuv) this).zzb;
        zzbj zzbjVarZzd = zzblVar.zzd(i, zzbjVar, z);
        if (zzblVar.zze(zzbjVarZzd.zzc, this.zzc, 0L).zzb()) {
            zzbjVarZzd.zzi(zzbjVar.zza, zzbjVar.zzb, zzbjVar.zzc, zzbjVar.zzd, 0L, zzb.zza, true);
        } else {
            zzbjVarZzd.zzf = true;
        }
        return zzbjVarZzd;
    }

    public zzlx(zzly zzlyVar, zzbl zzblVar) {
        super(zzblVar);
        this.zzc = new zzbk();
    }
}
