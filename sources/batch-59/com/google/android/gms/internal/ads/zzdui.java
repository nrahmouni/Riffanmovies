package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdui implements zzdcx {
    private final Bundle zza = new Bundle();

    public final void zza(String str) {
    }

    public final synchronized void zzb(String str, String str2) {
        this.zza.putInt(str, 3);
    }

    public final synchronized void zzc(String str) {
        this.zza.putInt(str, 1);
    }

    public final synchronized void zzd(String str) {
        this.zza.putInt(str, 2);
    }

    public final void zze() {
    }

    public final void zzf() {
    }

    public final synchronized Bundle zzg() {
        return new Bundle(this.zza);
    }

    @VisibleForTesting
    public zzdui() {
    }
}
