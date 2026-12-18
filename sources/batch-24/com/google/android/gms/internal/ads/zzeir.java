package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class zzeir implements com.google.android.gms.ads.internal.zzg {
    public final AtomicBoolean zza = new AtomicBoolean(false);
    private final zzcvp zzb;
    private final zzcwj zzc;
    private final zzddy zzd;
    private final zzddq zze;
    private final zzcni zzf;

    public final synchronized void zza(View view) {
        if (this.zza.compareAndSet(false, true)) {
            this.zzf.zzs();
            this.zze.zza(view);
        }
    }

    public final void zzb() {
        if (this.zza.get()) {
            this.zzb.onAdClicked();
        }
    }

    public final void zzc() {
        if (this.zza.get()) {
            this.zzc.zza();
            this.zzd.zza();
        }
    }

    public zzeir(zzcvp zzcvpVar, zzcwj zzcwjVar, zzddy zzddyVar, zzddq zzddqVar, zzcni zzcniVar) {
        this.zzb = zzcvpVar;
        this.zzc = zzcwjVar;
        this.zzd = zzddyVar;
        this.zze = zzddqVar;
        this.zzf = zzcniVar;
    }
}
