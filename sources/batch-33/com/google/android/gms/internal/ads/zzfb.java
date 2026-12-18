package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzfb implements zzau {
    public final int zza;

    public zzfb(int i) {
        this.zza = i;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzfb) && this.zza == ((zzfb) obj).zza;
    }

    public final int hashCode() {
        return this.zza;
    }

    public final /* synthetic */ void zza(zzar zzarVar) {
    }

    public final String toString() {
        return "Mp4AlternateGroup: " + this.zza;
    }
}
