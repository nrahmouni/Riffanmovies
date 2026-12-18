package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzbbh implements BaseGmsClient.BaseOnConnectionFailedListener {
    public final /* synthetic */ zzbbi zza;

    public zzbbh(zzbbi zzbbiVar) {
        this.zza = zzbbiVar;
    }

    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        zzbbi zzbbiVar = this.zza;
        synchronized (zzbbiVar.zzc) {
            zzbbiVar.zzf = null;
            if (zzbbiVar.zzd != null) {
                zzbbiVar.zzd = null;
            }
            zzbbiVar.zzc.notifyAll();
        }
    }
}
