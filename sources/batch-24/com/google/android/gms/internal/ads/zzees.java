package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
final class zzees implements zzdgg {
    public final /* synthetic */ zzcai zza;
    public final /* synthetic */ zzfbt zzb;
    public final /* synthetic */ zzeet zzc;

    public zzees(zzeet zzeetVar, zzcai zzcaiVar, zzfbt zzfbtVar) {
        this.zza = zzcaiVar;
        this.zzb = zzfbtVar;
        this.zzc = zzeetVar;
    }

    @Nullable
    public final zzfbt zza() {
        return this.zzb;
    }

    public final void zzb(boolean z, Context context, @Nullable zzcwe zzcweVar) {
        try {
            com.google.android.gms.ads.internal.zzv.zzj();
            com.google.android.gms.ads.internal.overlay.zzn.zza(context, (AdOverlayInfoParcel) this.zza.get(), true, this.zzc.zze);
        } catch (Exception unused) {
        }
    }
}
