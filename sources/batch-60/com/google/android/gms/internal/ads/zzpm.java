package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzpm extends BroadcastReceiver {
    public final /* synthetic */ zzpo zza;

    public /* synthetic */ zzpm(zzpo zzpoVar, zzpn zzpnVar) {
        this.zza = zzpoVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (!isInitialStickyBroadcast()) {
            zzpo zzpoVar = this.zza;
            zzpoVar.zzj(zzpj.zzd(context, intent, zzpoVar.zzh, zzpoVar.zzg));
        }
    }
}
