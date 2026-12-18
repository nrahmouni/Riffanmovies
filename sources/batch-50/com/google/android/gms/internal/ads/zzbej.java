package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.MotionEvent;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbej {
    private MotionEvent zza = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
    private MotionEvent zzb = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
    private final ScheduledExecutorService zzc;

    public final o5.i zza() {
        return (zzgcs) zzgdb.zzo(zzgcs.zzw(zzgdb.zzh(null)), ((Long) zzbfb.zzc.zze()).longValue(), TimeUnit.MILLISECONDS, this.zzc);
    }

    public zzbej(Context context, ScheduledExecutorService scheduledExecutorService, zzbel zzbelVar, zzfhm zzfhmVar) {
        this.zzc = scheduledExecutorService;
    }

    public final void zzb(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 && motionEvent.getEventTime() > this.zza.getEventTime()) {
            this.zza = MotionEvent.obtain(motionEvent);
        } else if (motionEvent.getAction() == 0 && motionEvent.getEventTime() > this.zzb.getEventTime()) {
            this.zzb = MotionEvent.obtain(motionEvent);
        }
    }
}
