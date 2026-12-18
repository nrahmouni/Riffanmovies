package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzcbb implements Runnable {
    public final /* synthetic */ zzcbd zza;

    public zzcbb(zzcbd zzcbdVar) {
        this.zza = zzcbdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcbd zzcbdVar = this.zza;
        if (zzcbdVar.zzr != null) {
            if (!zzcbdVar.zzs) {
                zzcbdVar.zzr.zzg();
                zzcbdVar.zzs = true;
            }
            zzcbdVar.zzr.zze();
        }
    }
}
