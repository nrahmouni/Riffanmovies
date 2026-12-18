package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
final class zzapz implements Runnable {
    public final /* synthetic */ String zza;
    public final /* synthetic */ long zzb;
    public final /* synthetic */ zzaqb zzc;

    public zzapz(zzaqb zzaqbVar, String str, long j) {
        this.zza = str;
        this.zzb = j;
        this.zzc = zzaqbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzaqb zzaqbVar = this.zzc;
        zzaqbVar.zza.zza(this.zza, this.zzb);
        zzaqbVar.zza.zzb(zzaqbVar.toString());
    }
}
