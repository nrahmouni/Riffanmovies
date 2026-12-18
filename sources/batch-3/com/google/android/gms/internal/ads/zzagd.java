package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class zzagd {
    public final zzaez zza;

    public zzagd(zzaez zzaezVar) {
        this.zza = zzaezVar;
    }

    public abstract boolean zza(zzen zzenVar) throws zzaz;

    public abstract boolean zzb(zzen zzenVar, long j) throws zzaz;

    public final boolean zzf(zzen zzenVar, long j) throws zzaz {
        if (zza(zzenVar) && zzb(zzenVar, j)) {
            return true;
        }
        return false;
    }
}
