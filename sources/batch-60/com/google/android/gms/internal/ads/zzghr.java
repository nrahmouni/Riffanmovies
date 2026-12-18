package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzghr extends zzgfo {
    private final zzghq zza;

    private zzghr(zzghq zzghqVar) {
        this.zza = zzghqVar;
    }

    public static zzghr zzc(zzghq zzghqVar) {
        return new zzghr(zzghqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgfa
    public final boolean zza() {
        return this.zza != zzghq.zzc;
    }

    public final zzghq zzb() {
        return this.zza;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzghr) && ((zzghr) obj).zza == this.zza;
    }

    public final int hashCode() {
        return Objects.hash(zzghr.class, this.zza);
    }

    public final String toString() {
        return "ChaCha20Poly1305 Parameters (variant: " + this.zza.toString() + ")";
    }
}
