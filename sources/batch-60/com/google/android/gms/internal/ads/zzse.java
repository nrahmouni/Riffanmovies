package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzse implements zzsh {
    @Override // com.google.android.gms.internal.ads.zzsh
    public final int zza(zzz zzzVar) {
        return zzzVar.zzs != null ? 1 : 0;
    }

    @Override // com.google.android.gms.internal.ads.zzsh
    public final /* synthetic */ zzsg zzb(zzsc zzscVar, zzz zzzVar) {
        return zzsg.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzsh
    @Nullable
    public final zzsi zzc(@Nullable zzsc zzscVar, zzz zzzVar) {
        if (zzzVar.zzs == null) {
            return null;
        }
        return new zzsi(new zzsa(new zzsk(1), 6001));
    }
}
