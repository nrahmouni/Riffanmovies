package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
final class zzeff implements zzdgg {
    public final /* synthetic */ zzedh zza;
    public final /* synthetic */ zzfbt zzb;
    public final /* synthetic */ zzefg zzc;

    public zzeff(zzefg zzefgVar, zzedh zzedhVar, zzfbt zzfbtVar) {
        this.zza = zzedhVar;
        this.zzb = zzfbtVar;
        this.zzc = zzefgVar;
    }

    @Nullable
    public final zzfbt zza() {
        return this.zzb;
    }

    public final void zzb(boolean z, Context context, @Nullable zzcwe zzcweVar) throws zzdgf {
        try {
            zzfdm zzfdmVar = (zzfdm) this.zza.zzb;
            zzfdmVar.zzv(z);
            if (this.zzc.zzc.clientJarVersion < ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzaU)).intValue()) {
                zzfdmVar.zzx();
            } else {
                zzfdmVar.zzy(context);
            }
        } catch (zzfcv e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Cannot show interstitial.");
            throw new zzdgf(e.getCause());
        }
    }
}
