package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzaxt extends zzayi {
    private final zzavy zzh;
    private final long zzi;
    private final long zzj;

    public zzaxt(zzawv zzawvVar, String str, String str2, zzasr zzasrVar, int i, int i2, zzavy zzavyVar, long j, long j2) {
        super(zzawvVar, "Q2alXHIIp2vvtZN4ZNw4W3dXvS5FZxkSx8F3noC2XP6gq0/XB0ulYQV32h8ZSW0i", "bHzouddPHTqhUNsOeni/FRK++KVVMe5yU+yUqilZ/gg=", zzasrVar, i, 11);
        this.zzh = zzavyVar;
        this.zzi = j;
        this.zzj = j2;
    }

    @Override // com.google.android.gms.internal.ads.zzayi
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        zzavy zzavyVar = this.zzh;
        if (zzavyVar != null) {
            zzavw zzavwVar = new zzavw((String) this.zze.invoke(null, zzavyVar.zzb(), Long.valueOf(this.zzi), Long.valueOf(this.zzj)));
            zzasr zzasrVar = this.zzd;
            synchronized (zzasrVar) {
                zzasrVar.zzx(zzavwVar.zza.longValue());
                if (zzavwVar.zzb.longValue() >= 0) {
                    zzasrVar.zzO(zzavwVar.zzb.longValue());
                }
                if (zzavwVar.zzc.longValue() >= 0) {
                    zzasrVar.zzf(zzavwVar.zzc.longValue());
                }
            }
        }
    }
}
