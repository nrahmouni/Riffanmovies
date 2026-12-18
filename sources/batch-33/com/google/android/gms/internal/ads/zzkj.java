package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class zzkj implements Runnable {
    public final /* synthetic */ zzkt zza;
    public final /* synthetic */ zzlw zzb;

    public /* synthetic */ zzkj(zzkt zzktVar, zzlw zzlwVar) {
        this.zza = zzktVar;
        this.zzb = zzlwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkt.zzg(this.zza, this.zzb);
    }
}
