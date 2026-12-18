package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
abstract class zzhbl {
    private static volatile int zza = 100;

    public abstract Object zza(Object obj);

    public abstract Object zzb();

    public abstract Object zzc(Object obj);

    public abstract void zzd(Object obj, int i, int i2);

    public abstract void zze(Object obj, int i, long j);

    public abstract void zzf(Object obj, int i, Object obj2);

    public abstract void zzg(Object obj, int i, zzgxn zzgxnVar);

    public abstract void zzh(Object obj, int i, long j);

    public abstract void zzi(Object obj);

    public abstract void zzj(Object obj, Object obj2);

    public final boolean zzk(Object obj, zzhat zzhatVar, int i) throws IOException {
        int iZzd = zzhatVar.zzd();
        int i2 = iZzd >>> 3;
        int i3 = iZzd & 7;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 == 5) {
                                zzd(obj, i2, zzhatVar.zzf());
                                return true;
                            }
                            throw new zzgzj("Protocol message tag had invalid wire type.");
                        }
                        if (i != 0) {
                            return false;
                        }
                        throw new zzgzk("Protocol message end-group tag did not match expected tag.");
                    }
                    Object objZzb = zzb();
                    int i4 = i2 << 3;
                    int i5 = i + 1;
                    if (i5 < zza) {
                        while (zzhatVar.zzc() != Integer.MAX_VALUE && zzk(objZzb, zzhatVar, i5)) {
                        }
                        if ((i4 | 4) == zzhatVar.zzd()) {
                            zzf(obj, i2, zzc(objZzb));
                            return true;
                        }
                        throw new zzgzk("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new zzgzk("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                zzg(obj, i2, zzhatVar.zzp());
                return true;
            }
            zze(obj, i2, zzhatVar.zzk());
            return true;
        }
        zzh(obj, i2, zzhatVar.zzl());
        return true;
    }
}
