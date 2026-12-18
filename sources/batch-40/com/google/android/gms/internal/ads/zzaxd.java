package com.google.android.gms.internal.ads;

import android.app.AppOpsManager;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzaxd implements AppOpsManager.OnOpActiveChangedListener {
    public final /* synthetic */ zzaxe zza;

    public zzaxd(zzaxe zzaxeVar) {
        this.zza = zzaxeVar;
    }

    @Override // android.app.AppOpsManager.OnOpActiveChangedListener
    public final void onOpActiveChanged(String str, int i, String str2, boolean z) {
        if (z) {
            zzaxe zzaxeVar = this.zza;
            zzaxeVar.zzb = System.currentTimeMillis();
            zzaxeVar.zze = true;
        } else {
            zzaxe zzaxeVar2 = this.zza;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (zzaxeVar2.zzc > 0 && jCurrentTimeMillis >= zzaxeVar2.zzc) {
                zzaxeVar2.zzd = jCurrentTimeMillis - zzaxeVar2.zzc;
            }
            zzaxeVar2.zze = false;
        }
    }
}
