package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzavj implements Runnable {
    public final /* synthetic */ zzavk zza;

    public zzavj(zzavk zzavkVar) {
        this.zza = zzavkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzavk zzavkVar = this.zza;
        synchronized (zzavkVar.zzo) {
            if (zzavkVar.zzp) {
                return;
            }
            zzavkVar.zzp = true;
            try {
                zzavk.zzj(zzavkVar);
            } catch (Exception e) {
                this.zza.zzh.zzc(2023, -1L, e);
            }
            zzavk zzavkVar2 = this.zza;
            synchronized (zzavkVar2.zzo) {
                zzavkVar2.zzp = false;
            }
        }
    }
}
