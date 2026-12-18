package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import java.util.HashSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfdv implements zzcvu {
    private final HashSet zza = new HashSet();
    private final Context zzb;
    private final zzbzu zzc;

    public final synchronized void zzc(HashSet hashSet) {
        HashSet hashSet2 = this.zza;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
    }

    public final synchronized void zzdD(com.google.android.gms.ads.internal.client.zze zzeVar) {
        if (zzeVar.zza != 3) {
            this.zzc.zzl(this.zza);
        }
    }

    public final Bundle zzb() {
        return this.zzc.zzn(this.zzb, this);
    }

    public zzfdv(Context context, zzbzu zzbzuVar) {
        this.zzb = context;
        this.zzc = zzbzuVar;
    }
}
