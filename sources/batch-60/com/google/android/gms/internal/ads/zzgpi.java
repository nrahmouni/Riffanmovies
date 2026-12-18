package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgpi extends zzgqc {
    private final int zza;
    private final int zzb;
    private final zzgpg zzc;

    public /* synthetic */ zzgpi(int i, int i2, zzgpg zzgpgVar, zzgph zzgphVar) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = zzgpgVar;
    }

    public static zzgpf zze() {
        return new zzgpf(null);
    }

    @Override // com.google.android.gms.internal.ads.zzgfa
    public final boolean zza() {
        return this.zzc != zzgpg.zzd;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zza;
    }

    public final zzgpg zzf() {
        return this.zzc;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgpi)) {
            return false;
        }
        zzgpi zzgpiVar = (zzgpi) obj;
        return zzgpiVar.zza == this.zza && zzgpiVar.zzd() == zzd() && zzgpiVar.zzc == this.zzc;
    }

    public final int hashCode() {
        return Objects.hash(zzgpi.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), this.zzc);
    }

    public final String toString() {
        return "AES-CMAC Parameters (variant: " + String.valueOf(this.zzc) + ", " + this.zzb + "-byte tags, and " + this.zza + "-byte key)";
    }

    public final int zzd() {
        zzgpg zzgpgVar = this.zzc;
        if (zzgpgVar == zzgpg.zzd) {
            return this.zzb;
        }
        if (zzgpgVar == zzgpg.zza || zzgpgVar == zzgpg.zzb || zzgpgVar == zzgpg.zzc) {
            return this.zzb + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }
}
