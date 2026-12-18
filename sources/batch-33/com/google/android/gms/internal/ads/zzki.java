package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class zzki implements Runnable {
    public final /* synthetic */ zzkt zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ boolean zzc;

    public /* synthetic */ zzki(zzkt zzktVar, int i, boolean z) {
        this.zza = zzktVar;
        this.zzb = i;
        this.zzc = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkt.zzh(this.zza, this.zzb, this.zzc);
    }
}
