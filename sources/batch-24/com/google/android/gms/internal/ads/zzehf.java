package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
final class zzehf implements zzdgg {
    public final /* synthetic */ zzedh zza;
    public final /* synthetic */ zzfbt zzb;

    public zzehf(zzehg zzehgVar, zzedh zzedhVar, zzfbt zzfbtVar) {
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
            zzfdmVar.zzz(context);
        } catch (zzfcv e) {
            throw new zzdgf(e.getCause());
        }
    }
}
