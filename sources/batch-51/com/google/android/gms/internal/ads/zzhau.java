package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzhau extends zzgxg {
    public final zzhaw zza;
    public zzgxi zzb = zzb();
    public final /* synthetic */ zzhay zzc;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb != null;
    }

    public zzhau(zzhay zzhayVar) {
        this.zzc = zzhayVar;
        this.zza = new zzhaw(zzhayVar, null);
    }

    private final zzgxi zzb() {
        zzhaw zzhawVar = this.zza;
        if (zzhawVar.hasNext()) {
            return zzhawVar.next().iterator();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzgxi
    public final byte zza() {
        zzgxi zzgxiVar = this.zzb;
        if (zzgxiVar == null) {
            throw new NoSuchElementException();
        }
        byte bZza = zzgxiVar.zza();
        if (!this.zzb.hasNext()) {
            this.zzb = zzb();
        }
        return bZza;
    }
}
