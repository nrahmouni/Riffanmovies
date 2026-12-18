package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzggf extends zzgfo {
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;
    private final zzggd zze;
    private final zzggc zzf;

    public /* synthetic */ zzggf(int i, int i2, int i3, int i4, zzggd zzggdVar, zzggc zzggcVar, zzgge zzggeVar) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = i4;
        this.zze = zzggdVar;
        this.zzf = zzggcVar;
    }

    public static zzggb zzf() {
        return new zzggb(null);
    }

    @Override // com.google.android.gms.internal.ads.zzgfa
    public final boolean zza() {
        return this.zze != zzggd.zzc;
    }

    public final int zzb() {
        return this.zza;
    }

    public final int zzc() {
        return this.zzb;
    }

    public final int zzd() {
        return this.zzc;
    }

    public final int zze() {
        return this.zzd;
    }

    public final zzggc zzg() {
        return this.zzf;
    }

    public final zzggd zzh() {
        return this.zze;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzggf)) {
            return false;
        }
        zzggf zzggfVar = (zzggf) obj;
        return zzggfVar.zza == this.zza && zzggfVar.zzb == this.zzb && zzggfVar.zzc == this.zzc && zzggfVar.zzd == this.zzd && zzggfVar.zze == this.zze && zzggfVar.zzf == this.zzf;
    }

    public final int hashCode() {
        return Objects.hash(zzggf.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(this.zzd), this.zze, this.zzf);
    }

    public final String toString() {
        zzggc zzggcVar = this.zzf;
        return "AesCtrHmacAead Parameters (variant: " + String.valueOf(this.zze) + ", hashType: " + String.valueOf(zzggcVar) + ", " + this.zzc + "-byte IV, and " + this.zzd + "-byte tags, and " + this.zza + "-byte AES key, and " + this.zzb + "-byte HMAC key)";
    }
}
