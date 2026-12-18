package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzva extends zzuv {
    public static final Object zzc = new Object();

    @Nullable
    private final Object zzd;

    @Nullable
    private final Object zze;

    public static zzva zzr(zzbl zzblVar, @Nullable Object obj, @Nullable Object obj2) {
        return new zzva(zzblVar, obj, obj2);
    }

    public final zzva zzp(zzbl zzblVar) {
        return new zzva(zzblVar, this.zzd, this.zze);
    }

    public static zzva zzq(zzap zzapVar) {
        return new zzva(new zzvb(zzapVar), zzbk.zza, zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzuv
    public final int zza(Object obj) {
        Object obj2;
        if (zzc.equals(obj) && (obj2 = this.zze) != null) {
            obj = obj2;
        }
        return this.zzb.zza(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzuv
    public final zzbj zzd(int i, zzbj zzbjVar, boolean z) {
        this.zzb.zzd(i, zzbjVar, z);
        if (Objects.equals(zzbjVar.zzb, this.zze) && z) {
            zzbjVar.zzb = zzc;
        }
        return zzbjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzuv
    public final zzbk zze(int i, zzbk zzbkVar, long j) {
        this.zzb.zze(i, zzbkVar, j);
        if (Objects.equals(zzbkVar.zzb, this.zzd)) {
            zzbkVar.zzb = zzbk.zza;
        }
        return zzbkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzuv
    public final Object zzf(int i) {
        Object objZzf = this.zzb.zzf(i);
        return Objects.equals(objZzf, this.zze) ? zzc : objZzf;
    }

    private zzva(zzbl zzblVar, @Nullable Object obj, @Nullable Object obj2) {
        super(zzblVar);
        this.zzd = obj;
        this.zze = obj2;
    }
}
