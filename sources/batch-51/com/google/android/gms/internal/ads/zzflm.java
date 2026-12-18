package com.google.android.gms.internal.ads;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzflm extends TimerTask {
    public final /* synthetic */ Timer zza;
    public final /* synthetic */ zzflo zzb;
    public final /* synthetic */ zzcfv zzc;

    public zzflm(zzflo zzfloVar, zzcfv zzcfvVar, Timer timer) {
        this.zzc = zzcfvVar;
        this.zza = timer;
        this.zzb = zzfloVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.zzb.zzh();
        zzcfw.zzaI(this.zzc.zza, true);
        this.zza.cancel();
    }
}
