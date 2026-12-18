package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzbbv implements BaseGmsClient.BaseOnConnectionFailedListener {
    public final /* synthetic */ zzcai zza;
    public final /* synthetic */ zzbbw zzb;

    public zzbbv(zzbbw zzbbwVar, zzcai zzcaiVar) {
        this.zza = zzcaiVar;
        this.zzb = zzbbwVar;
    }

    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        synchronized (this.zzb.zzd) {
            this.zza.zzd(new RuntimeException("Connection failed."));
        }
    }
}
