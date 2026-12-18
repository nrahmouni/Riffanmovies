package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzghl extends zzgfo {
    private final int zza;
    private final zzghj zzb;

    public /* synthetic */ zzghl(int i, zzghj zzghjVar, zzghk zzghkVar) {
        this.zza = i;
        this.zzb = zzghjVar;
    }

    public static zzghi zzc() {
        return new zzghi(null);
    }

    public final boolean zza() {
        return this.zzb != zzghj.zzc;
    }

    public final int zzb() {
        return this.zza;
    }

    public final zzghj zzd() {
        return this.zzb;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzghl)) {
            return false;
        }
        zzghl zzghlVar = (zzghl) obj;
        return zzghlVar.zza == this.zza && zzghlVar.zzb == this.zzb;
    }

    public final int hashCode() {
        return Objects.hash(zzghl.class, Integer.valueOf(this.zza), this.zzb);
    }

    public final String toString() {
        return "AesGcmSiv Parameters (variant: " + String.valueOf(this.zzb) + ", " + this.zza + "-byte key)";
    }
}
