package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzgha extends zzgfo {
    private final int zza;
    private final int zzb = 12;
    private final int zzc = 16;
    private final zzggy zzd;

    public /* synthetic */ zzgha(int i, int i2, int i3, zzggy zzggyVar, zzggz zzggzVar) {
        this.zza = i;
        this.zzd = zzggyVar;
    }

    public static zzggx zzc() {
        return new zzggx(null);
    }

    public final boolean zza() {
        return this.zzd != zzggy.zzc;
    }

    public final int zzb() {
        return this.zza;
    }

    public final zzggy zzd() {
        return this.zzd;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgha)) {
            return false;
        }
        zzgha zzghaVar = (zzgha) obj;
        return zzghaVar.zza == this.zza && zzghaVar.zzd == this.zzd;
    }

    public final int hashCode() {
        return Objects.hash(zzgha.class, Integer.valueOf(this.zza), 12, 16, this.zzd);
    }

    public final String toString() {
        return "AesGcm Parameters (variant: " + String.valueOf(this.zzd) + ", 12-byte IV, 16-byte tag, and " + this.zza + "-byte key)";
    }
}
