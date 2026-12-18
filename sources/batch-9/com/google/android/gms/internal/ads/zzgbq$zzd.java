package com.google.android.gms.internal.ads;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzgbq$zzd extends zzgbq$zza {
    public static final Unsafe zza;
    public static final long zzb;
    public static final long zzc;
    public static final long zzd;
    public static final long zze;
    public static final long zzf;
    public static final /* synthetic */ int zzg = 0;

    private zzgbq$zzd() {
        throw null;
    }

    public /* synthetic */ zzgbq$zzd(zzgbu zzgbuVar) {
        super(null);
    }

    static {
        Unsafe unsafe;
        try {
            unsafe = Unsafe.getUnsafe();
        } catch (SecurityException unused) {
            try {
                unsafe = (Unsafe) AccessController.doPrivileged(new zzgbt());
            } catch (PrivilegedActionException e) {
                throw new RuntimeException("Could not initialize intrinsics", e.getCause());
            }
        }
        try {
            zzc = unsafe.objectFieldOffset(zzgbq.class.getDeclaredField("waitersField"));
            zzb = unsafe.objectFieldOffset(zzgbq.class.getDeclaredField("listenersField"));
            zzd = unsafe.objectFieldOffset(zzgbq.class.getDeclaredField("valueField"));
            zze = unsafe.objectFieldOffset(zzgbq$zze.class.getDeclaredField("thread"));
            zzf = unsafe.objectFieldOffset(zzgbq$zze.class.getDeclaredField("next"));
            zza = unsafe;
        } catch (NoSuchFieldException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final zzgbp.zzd zza(zzgbq zzgbqVar, zzgbp.zzd zzdVar) {
        zzgbp.zzd zzdVar2;
        do {
            zzdVar2 = zzgbqVar.listenersField;
            if (zzdVar == zzdVar2) {
                break;
            }
        } while (!zze(zzgbqVar, zzdVar2, zzdVar));
        return zzdVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final zzgbq$zze zzb(zzgbq zzgbqVar, zzgbq$zze zzgbq_zze) {
        zzgbq$zze zzgbq_zze2;
        do {
            zzgbq_zze2 = zzgbqVar.waitersField;
            if (zzgbq_zze == zzgbq_zze2) {
                break;
            }
        } while (!zzg(zzgbqVar, zzgbq_zze2, zzgbq_zze));
        return zzgbq_zze2;
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final void zzc(zzgbq$zze zzgbq_zze, zzgbq$zze zzgbq_zze2) {
        zza.putObject(zzgbq_zze, zzf, zzgbq_zze2);
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final void zzd(zzgbq$zze zzgbq_zze, Thread thread) {
        zza.putObject(zzgbq_zze, zze, thread);
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final boolean zze(zzgbq zzgbqVar, zzgbp.zzd zzdVar, zzgbp.zzd zzdVar2) {
        return zzgbs.zza(zza, zzgbqVar, zzb, zzdVar, zzdVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final boolean zzf(zzgbq zzgbqVar, Object obj, Object obj2) {
        return zzgbs.zza(zza, zzgbqVar, zzd, obj, obj2);
    }

    @Override // com.google.android.gms.internal.ads.zzgbq$zza
    public final boolean zzg(zzgbq zzgbqVar, zzgbq$zze zzgbq_zze, zzgbq$zze zzgbq_zze2) {
        return zzgbs.zza(zza, zzgbqVar, zzc, zzgbq_zze, zzgbq_zze2);
    }
}
