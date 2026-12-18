package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzawt implements Runnable {
    public final /* synthetic */ int zza;
    public final /* synthetic */ zzawv zzb;

    public zzawt(zzawv zzawvVar, int i, boolean z) {
        this.zza = i;
        this.zzb = zzawvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzato zzatoVarZza;
        int i = this.zza;
        zzawv zzawvVar = this.zzb;
        if (i > 0) {
            try {
                Thread.sleep(i * 1000);
            } catch (InterruptedException unused) {
            }
        }
        try {
            Context context = zzawvVar.zza;
            zzatoVarZza = zzfoh.zza(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
        } catch (Throwable unused2) {
            zzatoVarZza = null;
        }
        zzawv zzawvVar2 = this.zzb;
        zzawvVar2.zzk = zzatoVarZza;
        int i2 = this.zza;
        if (i2 < 4) {
            if (zzatoVarZza != null && zzatoVarZza.zzaf() && !zzatoVarZza.zzg().equals("0000000000000000000000000000000000000000000000000000000000000000") && zzatoVarZza.zzag() && zzatoVarZza.zzf().zzg() && zzatoVarZza.zzf().zza() != -2) {
                return;
            }
            zzawvVar2.zzn(i2 + 1, true);
        }
    }
}
