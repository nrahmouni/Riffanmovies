package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfen implements zzfel {
    private final String zza;

    public zzfen(String str) {
        this.zza = str;
    }

    public final String toString() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfel
    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof zzfen) {
            return this.zza.equals(((zzfen) obj).zza);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfel
    public final int hashCode() {
        return this.zza.hashCode();
    }
}
