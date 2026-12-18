package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
final class zzeia implements zzdgg {
    public final /* synthetic */ zzedh zza;
    public final /* synthetic */ zzfbt zzb;

    public zzeia(zzeic zzeicVar, zzedh zzedhVar, zzfbt zzfbtVar) {
        this.zza = zzedhVar;
        this.zzb = zzfbtVar;
    }

    @Nullable
    public final zzfbt zza() {
        return this.zzb;
    }

    public final void zzb(boolean z, Context context, @Nullable zzcwe zzcweVar) throws zzdgf {
        try {
            zzfdm zzfdmVar = (zzfdm) this.zza.zzb;
            zzfdmVar.zzv(z);
            zzfdmVar.zzA();
        } catch (zzfcv e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Cannot show rewarded video.", e);
            throw new zzdgf(e.getCause());
        }
    }
}
