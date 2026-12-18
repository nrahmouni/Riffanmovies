package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgib extends zzgfo {
    private final String zza;
    private final zzgia zzb;

    private zzgib(String str, zzgia zzgiaVar) {
        this.zza = str;
        this.zzb = zzgiaVar;
    }

    public static zzgib zzc(String str, zzgia zzgiaVar) {
        return new zzgib(str, zzgiaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgfa
    public final boolean zza() {
        return this.zzb != zzgia.zzb;
    }

    public final zzgia zzb() {
        return this.zzb;
    }

    public final String zzd() {
        return this.zza;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgib)) {
            return false;
        }
        zzgib zzgibVar = (zzgib) obj;
        return zzgibVar.zza.equals(this.zza) && zzgibVar.zzb.equals(this.zzb);
    }

    public final int hashCode() {
        return Objects.hash(zzgib.class, this.zza, this.zzb);
    }

    public final String toString() {
        return "LegacyKmsAead Parameters (keyUri: " + this.zza + ", variant: " + this.zzb.toString() + ")";
    }
}
