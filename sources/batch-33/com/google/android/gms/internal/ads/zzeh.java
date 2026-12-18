package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzeh {
    public final /* synthetic */ zzel zza;
    private final WeakReference zzb;
    private final Executor zzc;

    public zzeh(zzel zzelVar, zzzn zzznVar, Executor executor) {
        this.zza = zzelVar;
        this.zzb = new WeakReference(zzznVar);
        this.zzc = executor;
    }

    public static /* synthetic */ void zza(zzeh zzehVar) {
        zzzn zzznVar = (zzzn) zzehVar.zzb.get();
        if (zzznVar != null) {
            zzzp.zzi(zzznVar.zza, zzehVar.zza.zza());
        }
    }

    public final void zzb() {
        this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeg
            @Override // java.lang.Runnable
            public final void run() {
                zzeh.zza(this.zza);
            }
        });
    }

    public final boolean zzc() {
        return this.zzb.get() == null;
    }
}
