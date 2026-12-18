package com.google.android.gms.internal.ads;

import android.os.Looper;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzlw {
    private final zzlv zza;
    private final zzlu zzb;
    private final zzbl zzc;
    private int zzd;

    @Nullable
    private Object zze;
    private final Looper zzf;
    private final int zzg;
    private boolean zzh;
    private boolean zzi;

    public zzlw(zzlu zzluVar, zzlv zzlvVar, zzbl zzblVar, int i, zzdj zzdjVar, Looper looper) {
        this.zzb = zzluVar;
        this.zza = zzlvVar;
        this.zzc = zzblVar;
        this.zzf = looper;
        this.zzg = i;
    }

    public final int zza() {
        return this.zzd;
    }

    public final Looper zzb() {
        return this.zzf;
    }

    public final zzlv zzc() {
        return this.zza;
    }

    @Nullable
    public final Object zzg() {
        return this.zze;
    }

    public final synchronized void zzh(boolean z) {
        this.zzi = z | this.zzi;
        notifyAll();
    }

    public final synchronized boolean zzi() {
        return false;
    }

    public final zzlw zzd() {
        zzdd.zzf(!this.zzh);
        this.zzh = true;
        this.zzb.zzo(this);
        return this;
    }

    public final zzlw zze(@Nullable Object obj) {
        zzdd.zzf(!this.zzh);
        this.zze = obj;
        return this;
    }

    public final zzlw zzf(int i) {
        zzdd.zzf(!this.zzh);
        this.zzd = i;
        return this;
    }
}
