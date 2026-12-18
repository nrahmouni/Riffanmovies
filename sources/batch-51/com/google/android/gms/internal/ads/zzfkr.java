package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzfkr implements Runnable {
    public final /* synthetic */ long zza;
    public final /* synthetic */ com.google.android.gms.ads.internal.client.zzea zzb;
    public final /* synthetic */ zzfkv zzc;

    public zzfkr(zzfkv zzfkvVar, long j, com.google.android.gms.ads.internal.client.zzea zzeaVar) {
        this.zza = j;
        this.zzb = zzeaVar;
        this.zzc = zzfkvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfkv zzfkvVar = this.zzc;
        if (zzfkvVar.zzp != null) {
            zzfkvVar.zzp.zzi(this.zza, zzfkv.zzO(this.zzb), zzfkvVar.zzr, zzfkvVar.zze.zzd, zzfkvVar.zzd(), zzfkvVar.zzD());
        }
    }
}
