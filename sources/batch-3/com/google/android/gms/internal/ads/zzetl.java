package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class zzetl implements zzett {
    private final boolean zza;

    public /* synthetic */ zzetl(boolean z, zzetm zzetmVar) {
        this.zza = z;
    }

    public final /* synthetic */ void zza(Object obj) {
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcut zzcutVar = (zzcut) obj;
        if (this.zza) {
            zzcutVar.zza.putBoolean("sdk_prefetch", true);
        }
    }
}
