package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgms extends zzgfa {
    private final zzgom zza;

    public zzgms(zzgom zzgomVar) {
        this.zza = zzgomVar;
    }

    public final int hashCode() {
        zzgom zzgomVar = this.zza;
        return Objects.hash(zzgomVar.zzc(), zzgomVar.zzd());
    }

    public final String toString() {
        String str;
        Object[] objArr = new Object[2];
        zzgom zzgomVar = this.zza;
        objArr[0] = zzgomVar.zzc().zzi();
        int iOrdinal = zzgomVar.zzc().zzg().ordinal();
        if (iOrdinal == 1) {
            str = "TINK";
        } else if (iOrdinal == 2) {
            str = "LEGACY";
        } else if (iOrdinal != 3) {
            str = iOrdinal != 4 ? "UNKNOWN" : "CRUNCHY";
        } else {
            str = "RAW";
        }
        objArr[1] = str;
        return String.format("(typeUrl=%s, outputPrefixType=%s)", objArr);
    }

    public final zzgom zzb() {
        return this.zza;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgms)) {
            return false;
        }
        zzgom zzgomVar = ((zzgms) obj).zza;
        zzgom zzgomVar2 = this.zza;
        return zzgomVar2.zzc().zzg().equals(zzgomVar.zzc().zzg()) && zzgomVar2.zzc().zzi().equals(zzgomVar.zzc().zzi()) && zzgomVar2.zzc().zzh().equals(zzgomVar.zzc().zzh());
    }

    @Override // com.google.android.gms.internal.ads.zzgfa
    public final boolean zza() {
        return this.zza.zzc().zzg() != zzgut.RAW;
    }
}
