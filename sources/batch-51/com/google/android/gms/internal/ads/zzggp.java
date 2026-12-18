package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzggp extends zzgfo {
    private final int zza;
    private final int zzb;
    private final int zzc = 16;
    private final zzggn zzd;

    public /* synthetic */ zzggp(int i, int i2, int i3, zzggn zzggnVar, zzggo zzggoVar) {
        this.zza = i;
        this.zzb = i2;
        this.zzd = zzggnVar;
    }

    public static zzggm zzd() {
        return new zzggm(null);
    }

    public final boolean zza() {
        return this.zzd != zzggn.zzc;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zza;
    }

    public final zzggn zze() {
        return this.zzd;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzggp)) {
            return false;
        }
        zzggp zzggpVar = (zzggp) obj;
        return zzggpVar.zza == this.zza && zzggpVar.zzb == this.zzb && zzggpVar.zzd == this.zzd;
    }

    public final int hashCode() {
        return Objects.hash(zzggp.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), 16, this.zzd);
    }

    public final String toString() {
        return "AesEax Parameters (variant: " + String.valueOf(this.zzd) + ", " + this.zzb + "-byte IV, 16-byte tag, and " + this.zza + "-byte key)";
    }
}
