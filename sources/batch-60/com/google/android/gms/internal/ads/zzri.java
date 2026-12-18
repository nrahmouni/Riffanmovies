package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzri {

    @Nullable
    private Exception zza;
    private long zzb = -9223372036854775807L;
    private long zzc = -9223372036854775807L;

    public final void zza() {
        this.zza = null;
        this.zzb = -9223372036854775807L;
        this.zzc = -9223372036854775807L;
    }

    public final boolean zzc() {
        if (this.zza == null) {
            return false;
        }
        return zzro.zzK() || SystemClock.elapsedRealtime() < this.zzc;
    }

    public final void zzb(Exception exc) throws Exception {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zza == null) {
            this.zza = exc;
        }
        if (this.zzb == -9223372036854775807L && !zzro.zzK()) {
            this.zzb = 200 + jElapsedRealtime;
        }
        long j = this.zzb;
        if (j != -9223372036854775807L && jElapsedRealtime >= j) {
            Exception exc2 = this.zza;
            if (exc2 != exc) {
                exc2.addSuppressed(exc);
            }
            Exception exc3 = this.zza;
            zza();
            throw exc3;
        }
        this.zzc = jElapsedRealtime + 50;
    }
}
