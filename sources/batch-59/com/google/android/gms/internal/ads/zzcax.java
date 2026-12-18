package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzcax implements Runnable {
    public final /* synthetic */ String zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ zzcbd zzc;

    public zzcax(zzcbd zzcbdVar, String str, String str2) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzcbdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcbd zzcbdVar = this.zzc;
        if (zzcbdVar.zzr != null) {
            zzcbdVar.zzr.zzb(this.zza, this.zzb);
        }
    }
}
