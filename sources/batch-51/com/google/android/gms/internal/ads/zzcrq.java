package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcrq implements com.google.android.gms.ads.internal.overlay.zzr {
    private final zzcwy zza;
    private final AtomicBoolean zzb = new AtomicBoolean(false);
    private final AtomicBoolean zzc = new AtomicBoolean(false);

    public final void zzdH() {
    }

    public final void zzdk() {
    }

    public final void zzdv() {
    }

    private final void zzh() {
        AtomicBoolean atomicBoolean = this.zzc;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        this.zza.zza();
    }

    public final void zzdt() {
        this.zza.zzc();
    }

    public final void zzdw(int i) {
        this.zzb.set(true);
        zzh();
    }

    public final boolean zzg() {
        return this.zzb.get();
    }

    public zzcrq(zzcwy zzcwyVar) {
        this.zza = zzcwyVar;
    }

    public final void zzds() {
        zzh();
    }
}
