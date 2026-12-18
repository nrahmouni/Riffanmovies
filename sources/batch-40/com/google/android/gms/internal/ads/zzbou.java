package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzbou {

    @VisibleForTesting
    public static final com.google.android.gms.ads.internal.util.zzbd zza = new zzbos();

    @VisibleForTesting
    public static final com.google.android.gms.ads.internal.util.zzbd zzb = new zzbot();
    private final zzbog zzc;

    public final zzbok zza(String str, zzbon zzbonVar, zzbom zzbomVar) {
        return new zzboy(this.zzc, str, zzbonVar, zzbomVar);
    }

    public final zzbpd zzb() {
        return new zzbpd(this.zzc);
    }

    public zzbou(Context context, VersionInfoParcel versionInfoParcel, String str, zzfhp zzfhpVar) {
        this.zzc = new zzbog(context, versionInfoParcel, str, zza, zzb, zzfhpVar);
    }
}
