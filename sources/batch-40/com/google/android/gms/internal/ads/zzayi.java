package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class zzayi implements Callable {
    public final zzawv zza;
    public final String zzb;
    public final String zzc;
    public final zzasr zzd;
    public Method zze;
    public final int zzf;
    public final int zzg;

    public abstract void zza() throws IllegalAccessException, InvocationTargetException;

    public zzayi(zzawv zzawvVar, String str, String str2, zzasr zzasrVar, int i, int i2) {
        this.zza = zzawvVar;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = zzasrVar;
        this.zzf = i;
        this.zzg = i2;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        int i;
        try {
            long jNanoTime = System.nanoTime();
            zzawv zzawvVar = this.zza;
            Method methodZzi = zzawvVar.zzi(this.zzb, this.zzc);
            this.zze = methodZzi;
            if (methodZzi != null) {
                zza();
                zzavm zzavmVarZzd = zzawvVar.zzd();
                if (zzavmVarZzd != null && (i = this.zzf) != Integer.MIN_VALUE) {
                    zzavmVarZzd.zzc(this.zzg, i, (System.nanoTime() - jNanoTime) / 1000, null, null);
                    return null;
                }
                return null;
            }
            return null;
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }
}
