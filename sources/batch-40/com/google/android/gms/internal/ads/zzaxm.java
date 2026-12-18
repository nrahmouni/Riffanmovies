package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzaxm extends zzayi {
    private final long zzh;

    public zzaxm(zzawv zzawvVar, String str, String str2, zzasr zzasrVar, long j, int i, int i2) {
        super(zzawvVar, "bz3lIaHWpCquphICM8d57wBZcB7vA3QBLpLSSF22FzCVTv7HI8nqsTojeybBUatg", "nJy2u10FH1OsIt1ONuXNmQ7d3Q3+he826LogUVDBAds=", zzasrVar, i, 25);
        this.zzh = j;
    }

    @Override // com.google.android.gms.internal.ads.zzayi
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        long jLongValue = ((Long) this.zze.invoke(null, new Object[0])).longValue();
        zzasr zzasrVar = this.zzd;
        synchronized (zzasrVar) {
            zzasrVar.zzr(jLongValue);
            long j = this.zzh;
            if (j != 0) {
                zzasrVar.zzR(jLongValue - j);
                zzasrVar.zzS(j);
            }
        }
    }
}
