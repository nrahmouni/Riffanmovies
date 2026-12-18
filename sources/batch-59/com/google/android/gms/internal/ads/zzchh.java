package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzchh implements zzhfy {
    private final zzchc zza;

    public zzchh(zzchc zzchcVar) {
        this.zza = zzchcVar;
    }

    public final WeakReference zza() {
        return zzc(this.zza);
    }

    public final /* synthetic */ Object zzb() {
        return zzc(this.zza);
    }

    public static WeakReference zzc(zzchc zzchcVar) {
        WeakReference weakReferenceZzg = zzchcVar.zzg();
        zzhgg.zzb(weakReferenceZzg);
        return weakReferenceZzg;
    }
}
