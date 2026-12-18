package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzaaa {
    public static final zzzt zza = new zzzt(2, -9223372036854775807L, null);
    public static final zzzt zzb = new zzzt(3, -9223372036854775807L, null);
    private final zzaai zzc = zzaag.zza(zzex.zzF("ExoPlayer:Loader:ProgressiveMediaPeriod"), new zzzr());

    @Nullable
    private zzzu zzd;

    @Nullable
    private IOException zze;

    public static zzzt zzb(boolean z, long j) {
        return new zzzt(z ? 1 : 0, j, null);
    }

    public final void zzh() {
        this.zze = null;
    }

    public final boolean zzk() {
        return this.zze != null;
    }

    public final boolean zzl() {
        return this.zzd != null;
    }

    public zzaaa(String str) {
    }

    public final void zzg() {
        zzzu zzzuVar = this.zzd;
        zzdd.zzb(zzzuVar);
        zzzuVar.zza(false);
    }

    public final void zzi(int i) throws IOException {
        IOException iOException = this.zze;
        if (iOException != null) {
            throw iOException;
        }
        zzzu zzzuVar = this.zzd;
        if (zzzuVar != null) {
            zzzuVar.zzb(i);
        }
    }

    public final void zzj(@Nullable zzzw zzzwVar) {
        zzzu zzzuVar = this.zzd;
        if (zzzuVar != null) {
            zzzuVar.zza(true);
        }
        zzaai zzaaiVar = this.zzc;
        zzaaiVar.execute(new zzzx(zzzwVar));
        zzaaiVar.zza();
    }

    public final long zza(zzzv zzzvVar, zzzs zzzsVar, int i) {
        Looper looperMyLooper = Looper.myLooper();
        zzdd.zzb(looperMyLooper);
        this.zze = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new zzzu(this, looperMyLooper, zzzvVar, zzzsVar, i, jElapsedRealtime).zzc(0L);
        return jElapsedRealtime;
    }
}
