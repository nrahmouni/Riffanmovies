package com.google.android.gms.internal.ads;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzapv extends Thread {
    private final BlockingQueue zza;
    private final zzapu zzb;
    private final zzapl zzc;
    private volatile boolean zzd = false;
    private final zzaps zze;

    public final void zza() {
        this.zzd = true;
        interrupt();
    }

    private void zzb() throws InterruptedException {
        zzaqb zzaqbVar = (zzaqb) this.zza.take();
        SystemClock.elapsedRealtime();
        zzaqbVar.zzt(3);
        try {
            try {
                zzaqbVar.zzm("network-queue-take");
                zzaqbVar.zzw();
                TrafficStats.setThreadStatsTag(zzaqbVar.zzc());
                zzapx zzapxVarZza = this.zzb.zza(zzaqbVar);
                zzaqbVar.zzm("network-http-complete");
                if (zzapxVarZza.zze && zzaqbVar.zzv()) {
                    zzaqbVar.zzp("not-modified");
                    zzaqbVar.zzr();
                } else {
                    zzaqh zzaqhVarZzh = zzaqbVar.zzh(zzapxVarZza);
                    zzaqbVar.zzm("network-parse-complete");
                    zzapk zzapkVar = zzaqhVarZzh.zzb;
                    if (zzapkVar != null) {
                        this.zzc.zzd(zzaqbVar.zzj(), zzapkVar);
                        zzaqbVar.zzm("network-cache-written");
                    }
                    zzaqbVar.zzq();
                    this.zze.zzb(zzaqbVar, zzaqhVarZzh, null);
                    zzaqbVar.zzs(zzaqhVarZzh);
                }
            } catch (zzaqk e) {
                SystemClock.elapsedRealtime();
                this.zze.zza(zzaqbVar, e);
                zzaqbVar.zzr();
            } catch (Exception e2) {
                zzaqn.zzc(e2, "Unhandled exception %s", e2.toString());
                zzaqk zzaqkVar = new zzaqk(e2);
                SystemClock.elapsedRealtime();
                this.zze.zza(zzaqbVar, zzaqkVar);
                zzaqbVar.zzr();
            }
        } finally {
            zzaqbVar.zzt(4);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                zzb();
            } catch (InterruptedException unused) {
                if (this.zzd) {
                    Thread.currentThread().interrupt();
                    return;
                }
                zzaqn.zzb("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }

    public zzapv(BlockingQueue blockingQueue, zzapu zzapuVar, zzapl zzaplVar, zzaps zzapsVar) {
        this.zza = blockingQueue;
        this.zzb = zzapuVar;
        this.zzc = zzaplVar;
        this.zze = zzapsVar;
    }
}
