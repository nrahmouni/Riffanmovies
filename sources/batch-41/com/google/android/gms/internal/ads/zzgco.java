package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzgco extends zzgcb {
    private zzgcn zza;

    public zzgco(zzfya zzfyaVar, boolean z, Executor executor, Callable callable) {
        super(zzfyaVar, z, false);
        this.zza = new zzgcm(this, callable, executor);
        zzz();
    }

    @Override // com.google.android.gms.internal.ads.zzgcb
    public final void zzx(int i, Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.zzgbp
    public final void zzk() {
        zzgcn zzgcnVar = this.zza;
        if (zzgcnVar != null) {
            zzgcnVar.zzh();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgcb
    public final void zzy() {
        zzgcn zzgcnVar = this.zza;
        if (zzgcnVar != null) {
            zzgcnVar.zzf();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgcb
    public final void zzA(int i) {
        super.zzA(i);
        if (i == 1) {
            this.zza = null;
        }
    }
}
